package com.midioke.app.audio;

import java.io.File;
import java.util.Arrays;

/**
 * Time-aligned vocal PCM mixer based on the MidiOke v3.4.2 engine.
 * Supports exact-rate mixing and granular pitch-shifted synchronization.
 */
public final class VocalPcmMixer {
    public static final VocalPcmMixer INSTANCE = new VocalPcmMixer();
    private static final int FADE = 256;
    private static final float FULL = 32767.0f;
    private static final float KNEE = 26000.0f;
    private static final double SEARCH_SECONDS = 0.005d;
    private static final int SUBSAMPLE = 6;

    private static final Object lock = new Object();
    private static volatile boolean active;
    private static volatile boolean loading;
    private static volatile Pcm pcm;
    private static volatile int sampleRate = 48000;
    private static volatile float volume = 0.8f;
    private static volatile int offsetMs;
    private static volatile int trimStartMs;
    private static volatile int trimEndMs;
    private static volatile int semitones;
    private static volatile boolean resync = true;

    private static String loadedPath;
    private static long loadedStamp;
    private static long loadedLength;
    private static int token;
    private static Thread watcher;

    private static int builtRate;
    private static int grain;
    private static int hop;
    private static int refLength;
    private static int countdown;
    private static int fadeLeft;
    private static float[] window = new float[1];
    private static float[] grainLeft = new float[1];
    private static float[] grainRight = new float[1];
    private static float[] reference = new float[1];
    private static double previousCenter = Double.NaN;
    private static double lastEnd = Double.NaN;
    private static boolean lastExact = true;

    private VocalPcmMixer() {}

    private static final class Pcm {
        final short[] data;
        final int frames;
        final int rate;
        final int channels;
        Pcm(short[] data, int frames, int rate, int channels) {
            this.data = data;
            this.frames = frames;
            this.rate = rate;
            this.channels = channels;
        }
    }

    public int getSampleRate() { return sampleRate; }
    public void setSampleRate(int rate) {
        if (rate <= 0) throw new IllegalArgumentException("Sample rate must be positive");
        sampleRate = rate;
    }

    public void load(String path) {
        synchronized (lock) {
            File file = path == null ? null : new File(path);
            if (path == null || !file.isFile()) {
                dropLocked();
                return;
            }
            long stamp = file.lastModified();
            long length = file.length();
            if (path.equals(loadedPath) && stamp == loadedStamp && length == loadedLength
                    && (pcm != null || loading)) {
                resync = true;
                return;
            }
            boolean keepCurrent = path.equals(loadedPath) && pcm != null;
            int request = ++token;
            if (!keepCurrent) pcm = null;
            loadedPath = path;
            loadedStamp = stamp;
            loadedLength = length;
            loading = true;
            if (!keepCurrent) resync = true;

            Thread decoder = new Thread(() -> {
                DecodedPcm decoded = null;
                try { decoded = Mp3PcmDecoder.INSTANCE.decodeFile(path); }
                catch (Throwable ignored) { }
                synchronized (lock) {
                    if (request == token) {
                        if (decoded != null) {
                            pcm = new Pcm(decoded.getSamples(),
                                    decoded.getLength() / decoded.getChannels(),
                                    decoded.getSampleRate(), decoded.getChannels());
                            if (!keepCurrent) resync = true;
                        } else if (pcm == null) {
                            loadedPath = null;
                        }
                        loading = false;
                    }
                }
            }, "midiflux-vocal-decode");
            decoder.setDaemon(true);
            decoder.start();
            ensureWatcher();
        }
    }

    private void ensureWatcher() {
        if (watcher != null) return;
        Thread thread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    Thread.sleep(1000L);
                    String path;
                    long stamp;
                    long length;
                    boolean busy;
                    synchronized (lock) {
                        path = loadedPath;
                        stamp = loadedStamp;
                        length = loadedLength;
                        busy = loading;
                    }
                    if (path != null && !busy) {
                        File file = new File(path);
                        if (file.isFile() && (file.lastModified() != stamp || file.length() != length)) {
                            load(path);
                        }
                    }
                } catch (InterruptedException stopped) {
                    return;
                }
            }
        }, "midiflux-vocal-watch");
        thread.setDaemon(true);
        thread.start();
        watcher = thread;
    }

    private void dropLocked() {
        token++;
        pcm = null;
        loadedPath = null;
        loading = false;
        resync = true;
    }

    public void clear() {
        synchronized (lock) {
            dropLocked();
            active = false;
        }
    }

    public void awaitReady(long timeoutMs) {
        long deadline = System.nanoTime() + timeoutMs * 1_000_000L;
        while (loading && System.nanoTime() < deadline) {
            try { Thread.sleep(25L); }
            catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public void play() { resync = true; active = true; }
    public void pause() { active = false; }
    public void requestResync() { resync = true; }
    public void setVolume(float value) { volume = clamp(value, 0.0f, 1.0f); }

    public void setOffsetMs(int value) {
        int safe = Math.max(-1000, Math.min(1000, value));
        if (safe != offsetMs) { offsetMs = safe; resync = true; }
    }

    public void setTrim(int startMs, int endMs) {
        int start = Math.max(0, startMs);
        int end = Math.max(0, endMs);
        if (start != trimStartMs || end != trimEndMs) {
            trimStartMs = start;
            trimEndMs = end;
            resync = true;
        }
    }

    public void setTranspose(int value) {
        semitones = Math.max(-12, Math.min(12, value));
        resync = true;
    }

    public boolean isActive() { return active && pcm != null; }

    private static void build(int rate) {
        grain = Math.max(2, ((int)(rate * 0.04d)) & -2);
        hop = grain / 2;
        window = new float[grain];
        for (int i = 0; i < grain; i++) {
            window[i] = (float)(0.5d - Math.cos(i * 2.0d * Math.PI / grain) * 0.5d);
        }
        grainLeft = new float[grain];
        grainRight = new float[grain];
        refLength = hop / SUBSAMPLE;
        reference = new float[refLength + 1];
        builtRate = rate;
        clearGrains();
    }

    private static void clearGrains() {
        Arrays.fill(grainLeft, 0.0f);
        Arrays.fill(grainRight, 0.0f);
        countdown = 0;
        previousCenter = Double.NaN;
        lastEnd = Double.NaN;
    }

    public void mix(short[] output, int frames, double startMs, double endMs) {
        Pcm source = pcm;
        if (output == null || source == null || !active || frames <= 0 || endMs <= 0.0d) return;
        int rate = sampleRate;
        if (rate != builtRate) build(rate);
        double msPerFrame = (endMs - startMs) / frames;
        if (msPerFrame <= 0.0d) return;

        boolean reset = resync;
        if (resync) resync = false;
        if (!Double.isNaN(lastEnd) && Math.abs(startMs - lastEnd) > 60.0d) reset = true;
        boolean exact = semitones == 0
                && Math.abs((rate * msPerFrame / 1000.0d) - 1.0d) < 0.002d;
        if (exact != lastExact) {
            lastExact = exact;
            reset = true;
        }
        if (reset) {
            clearGrains();
            fadeLeft = exact ? FADE : 0;
        }
        lastEnd = endMs;
        float vol = volume;
        if (exact) {
            mixExact(output, frames, startMs, msPerFrame, source, vol);
            return;
        }

        double pitch = Math.pow(2.0d, semitones / 12.0d);
        int at = 0;
        while (at < frames) {
            if (countdown <= 0) {
                addGrain(source, startMs + at * msPerFrame, msPerFrame, pitch, rate);
                countdown = hop;
            }
            int count = Math.min(frames - at, countdown);
            emit(output, at, count, vol);
            countdown -= count;
            at += count;
        }
    }

    private void mixExact(short[] out, int frames, double startMs, double msPerFrame, Pcm source, float vol) {
        int offset = offsetMs;
        int trimStart = trimStartMs;
        int trimEnd = trimEndMs;
        double trimDuration = trimEnd > trimStart ? trimEnd - trimStart : Double.POSITIVE_INFINITY;
        double sourceRate = source.rate / 1000.0d;
        for (int frame = 0; frame < frames; frame++) {
            float gain = vol;
            if (fadeLeft > 0) {
                gain *= 1.0f - (fadeLeft / (float) FADE);
                fadeLeft--;
            }
            double elapsed = startMs + frame * msPerFrame - offset;
            if (elapsed < 0.0d) continue;
            if (elapsed >= trimDuration) return;
            double sourcePosition = (trimStart + elapsed) * sourceRate;
            int index = (int) sourcePosition;
            int next = index + 1;
            if (next >= source.frames) return;
            float fraction = (float)(sourcePosition - index);
            int outIndex = frame * 2;
            if (source.channels == 1) {
                short a = source.data[index];
                float sample = (a + (source.data[next] - a) * fraction) * gain;
                out[outIndex] = softClip(out[outIndex] + sample);
                out[outIndex + 1] = softClip(out[outIndex + 1] + sample);
            } else {
                int src = index * 2;
                short l0 = source.data[src], l1 = source.data[src + 2];
                short r0 = source.data[src + 1], r1 = source.data[src + 3];
                out[outIndex] = softClip(out[outIndex] + (l0 + (l1 - l0) * fraction) * gain);
                out[outIndex + 1] = softClip(out[outIndex + 1] + (r0 + (r1 - r0) * fraction) * gain);
            }
        }
    }

    private void emit(short[] out, int at, int count, float vol) {
        for (int i = 0; i < count; i++) {
            int index = (at + i) * 2;
            out[index] = softClip(out[index] + grainLeft[i] * vol);
            out[index + 1] = softClip(out[index + 1] + grainRight[i] * vol);
        }
        System.arraycopy(grainLeft, count, grainLeft, 0, grain - count);
        System.arraycopy(grainRight, count, grainRight, 0, grain - count);
        Arrays.fill(grainLeft, grain - count, grain, 0.0f);
        Arrays.fill(grainRight, grain - count, grain, 0.0f);
    }

    private static short softClip(float sample) {
        float magnitude = Math.abs(sample);
        if (magnitude > KNEE) magnitude = (float)(Math.tanh((magnitude - KNEE) / 6767.0f) * 6767.0d) + KNEE;
        if (sample < 0.0f) magnitude = -magnitude;
        return (short)Math.max(-32768, Math.min(32767, (int)magnitude));
    }

    private void addGrain(Pcm source, double nowMs, double msPerFrame, double pitch, int outputRate) {
        double now = nowMs + hop * msPerFrame - offsetMs;
        int trimStart = trimStartMs;
        int trimEnd = trimEndMs;
        double trimDuration = trimEnd > trimStart ? trimEnd - trimStart : Double.POSITIVE_INFINITY;
        double center = (trimStart + now) * source.rate / 1000.0d;
        double step = source.rate * pitch / outputRate;
        if (!Double.isNaN(previousCenter) && center > 0 && center < source.frames
                && Math.abs(hop * step + previousCenter - center) > 1.0d) {
            center = align(source, center, previousCenter, step);
        }

        for (int i = 0; i < grain; i++) {
            double elapsed = (i - hop) * msPerFrame + now;
            if (elapsed < 0.0d || elapsed >= trimDuration) continue;
            double position = (i - hop) * step + center;
            if (position < 0.0d) continue;
            int index = (int)position;
            int next = index + 1;
            if (next >= source.frames) break;
            float fraction = (float)(position - index);
            float windowGain = window[i];
            if (source.channels == 1) {
                short a = source.data[index];
                float sample = (a + (source.data[next] - a) * fraction) * windowGain;
                grainLeft[i] += sample;
                grainRight[i] += sample;
            } else {
                int src = index * 2;
                grainLeft[i] += (source.data[src] + (source.data[src + 2] - source.data[src]) * fraction) * windowGain;
                grainRight[i] += (source.data[src + 1] + (source.data[src + 3] - source.data[src + 1]) * fraction) * windowGain;
            }
        }
        previousCenter = center;
    }

    private double align(Pcm source, double nominal, double previous, double step) {
        for (int i = 0; i < refLength; i++) {
            reference[i] = monoAt(source, previous + (i * SUBSAMPLE) * step);
        }
        int search = (int)(source.rate * SEARCH_SECONDS);
        float best = score(source, nominal, step);
        int shift = 0;
        for (int delta = 2; delta <= search; delta += 2) {
            float plus = score(source, nominal + delta, step);
            if (plus > best + 1.0E-6f) { shift = delta; best = plus; }
            float minus = score(source, nominal - delta, step);
            if (minus > best + 1.0E-6f) { shift = -delta; best = minus; }
        }
        return nominal + shift;
    }

    private float score(Pcm source, double center, double step) {
        float correlation = 0.0f;
        float energy = 0.0f;
        for (int i = 0; i < refLength; i++) {
            float sample = monoAt(source, ((i * SUBSAMPLE - hop) * step) + center);
            correlation += reference[i] * sample;
            energy += sample * sample;
        }
        return correlation / (float)Math.sqrt(energy + 1.0f);
    }

    private float monoAt(Pcm source, double position) {
        if (position < 0.0d) return 0.0f;
        int index = (int)(position + 0.5d);
        if (index >= source.frames) return 0.0f;
        if (source.channels == 1) return source.data[index];
        int offset = index * 2;
        return (source.data[offset] + source.data[offset + 1]) * 0.5f;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
