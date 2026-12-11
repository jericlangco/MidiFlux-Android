package com.midioke.app.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.media.AudioTimestamp;
import android.os.Process;

import com.midioke.app.midi.ParsedSong;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * MidiFlux streaming playback engine.
 *
 * It connects ParsedSong's packed MIDI event arrays to the recovered
 * libmidioke native synthesizer and streams stereo PCM through AudioTrack.
 * JNI-facing classes stay in their original com.midioke.app.audio package
 * so the recovered native symbols remain compatible.
 */
public final class SynthEngine implements AutoCloseable {
    public static final int SAMPLE_RATE = 44100;
    private static final int CHANNEL_COUNT = 2;
    private static final int FRAMES_PER_BLOCK = 512;
    private static final String SOUNDFONT_ASSET = "soundfonts/Classic_Karaoke.sf2";

    private final int sampleRate;
    private final Object stateLock = new Object();
    private final Object synthLock = new Object();
    private final NativeSynth synth = NativeSynth.INSTANCE;
    private final AtomicBoolean released = new AtomicBoolean(false);
    private final short[] pcm = new short[FRAMES_PER_BLOCK * CHANNEL_COUNT];

    private AudioTrack audioTrack;
    private final AudioTimestamp audioTimestamp = new AudioTimestamp();
    private volatile int trackRate;
    private volatile long totalFramesWritten;
    private volatile long trackStartNs;
    private volatile long halOffsetFrames;
    private volatile boolean halLearned;
    private Thread renderThread;
    private ParsedSong currentSong;
    private long durationMs;
    private volatile boolean playing;
    private volatile boolean trackPrimed;
    private volatile boolean renderThreadStarted;
    private volatile Runnable onEnded;
    private volatile float speed = 1.0f;
    // Match MidiOke v3.4.2's adaptive quality fallback for overloaded devices.
    private static final int LOAD_WINDOW_BLOCKS = 48;
    private static final double LOAD_LIMIT = 0.75d;
    private volatile boolean droppedByAuto;
    private volatile int autoDrops;
    private int loadWindowBlocks;
    private long loadWindowNanos;
    private int slowLoadWindows;
    private int lastUnderrunCount;

    public SynthEngine(Context context) throws IOException {
        if (context == null) throw new IllegalArgumentException("Context must not be null");
        Context app = context.getApplicationContext();
        AudioManager audioManager = (AudioManager) app.getSystemService(Context.AUDIO_SERVICE);
        int detectedRate = SAMPLE_RATE;
        if (audioManager != null) {
            String outputRate = audioManager.getProperty(AudioManager.PROPERTY_OUTPUT_SAMPLE_RATE);
            if (outputRate != null) {
                try {
                    int parsedRate = Integer.parseInt(outputRate);
                    if (parsedRate >= 8000 && parsedRate <= 96000) detectedRate = parsedRate;
                } catch (NumberFormatException ignored) {
                    // Keep the safe 44.1 kHz fallback.
                }
            }
        }
        sampleRate = detectedRate;
        trackRate = detectedRate;
        halOffsetFrames = ((long) detectedRate * 100L) / 1000L;
        Mixer.INSTANCE.init(app);
        File soundFont = installSoundFont(app);
        synchronized (synthLock) {
            synth.setup(sampleRate);
            if (!synth.loadSoundFont(soundFont.getAbsolutePath())) {
                throw new IOException("The native synthesizer could not load Classic_Karaoke.sf2");
            }
        }
    }

    private static File installSoundFont(Context context) throws IOException {
        File directory = new File(context.getFilesDir(), "soundfonts");
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IOException("Could not create the SoundFont directory");
        }
        File target = new File(directory, "Classic_Karaoke.sf2");
        if (target.isFile() && target.length() > 0) return target;
        File temporary = new File(directory, "Classic_Karaoke.sf2.part");
        try (InputStream input = context.getAssets().open(SOUNDFONT_ASSET);
             FileOutputStream output = new FileOutputStream(temporary)) {
            byte[] buffer = new byte[32768];
            int count;
            while ((count = input.read(buffer)) != -1) output.write(buffer, 0, count);
            output.getFD().sync();
        } catch (IOException error) {
            temporary.delete();
            throw error;
        }
        if (!temporary.renameTo(target)) {
            if (!temporary.delete()) temporary.deleteOnExit();
            throw new IOException("Could not install the bundled SoundFont");
        }
        return target;
    }

    public void setOnEnded(Runnable callback) {
        onEnded = callback;
    }

    public void loadSong(ParsedSong song) {
        ensureNotReleased();
        if (song == null) throw new IllegalArgumentException("Parsed song must not be null");
        pause();
        synchronized (stateLock) {
            long nativeDuration;
            synchronized (synthLock) {
                // MidiOke restores high quality on a new song after an automatic
                // fallback, but limits repeated restore/drop cycles.
                if (droppedByAuto && autoDrops < 2) {
                    droppedByAuto = false;
                    try { synth.setHighQuality(true); } catch (Throwable ignored) { }
                }
                nativeDuration = synth.loadEvents(song.getEventTimes(), song.getEventData(), song.getDurationMs());
                // MidiOke sets the song's melody/guide channel after loading events.
                synth.setGuideChannel(song.getMelodyChannel());
            }
            loadWindowBlocks = 0;
            loadWindowNanos = 0L;
            slowLoadWindows = 0;
            AudioTrack currentTrack = audioTrack;
            if (currentTrack != null) {
                try { lastUnderrunCount = currentTrack.getUnderrunCount(); }
                catch (RuntimeException ignored) { lastUnderrunCount = 0; }
            }
            currentSong = song;
            durationMs = nativeDuration > 0L
                    ? nativeDuration : Math.max(0L, song.getDurationMs());
            if (audioTrack != null) {
                try {
                    audioTrack.pause();
                    audioTrack.flush();
                    totalFramesWritten = 0L;
                    trackPrimed = false;
                    halLearned = false;
                } catch (IllegalStateException ignored) {
                    // Track will be recreated on the next play request.
                }
            }
        }
    }

    public void play() {
        ensureNotReleased();
        synchronized (stateLock) {
            if (currentSong == null) throw new IllegalStateException("Load a MIDI song before playback");
            if (playing) return;
            ensureAudioTrack();
            if (trackPrimed) {
                audioTrack.play();
                trackStartNs = System.nanoTime();
            }
            playing = true;
            if (!renderThreadStarted) {
                renderThreadStarted = true;
                renderThread = new Thread(this::renderLoop, "MidiFlux-Audio");
                renderThread.start();
            }
            stateLock.notifyAll();
        }
    }

    public void pause() {
        synchronized (stateLock) {
            playing = false;
            if (audioTrack != null) {
                try {
                    audioTrack.pause();
                } catch (IllegalStateException ignored) {
                    // AudioTrack may already be stopped during teardown.
                }
            }
            stateLock.notifyAll();
        }
    }

    public void seekTo(long milliseconds) {
        ensureNotReleased();
        long target = Math.max(0L, Math.min(durationMs, milliseconds));
        synchronized (stateLock) {
            boolean resume = playing;
            playing = false;
            if (audioTrack != null) {
                try {
                    audioTrack.pause();
                    audioTrack.flush();
                    totalFramesWritten = 0L;
                    trackPrimed = false;
                    halLearned = false;
                } catch (IllegalStateException ignored) {
                    // The track is recreated by play() if necessary.
                }
            }
            synchronized (synthLock) {
                synth.seek(target);
            }
            if (resume && audioTrack != null) {
                playing = true;
                stateLock.notifyAll();
            }
        }
    }

    public void setSpeed(float value) {
        ensureNotReleased();
        float safe = Math.max(0.5f, Math.min(2.0f, value));
        synchronized (synthLock) {
            synth.setSpeed(safe);
        }
        speed = safe;
    }

    public float getSpeed() {
        return speed;
    }

    public void setTranspose(int semitones) {
        ensureNotReleased();
        synchronized (synthLock) {
            synth.setTranspose(Math.max(-24, Math.min(24, semitones)));
        }
    }

    public void setMasterGain(float gain) {
        ensureNotReleased();
        synchronized (synthLock) {
            synth.setMasterGain(Math.max(0.0f, Math.min(2.0f, gain)));
        }
    }

    public void setChannelGain(int channel, float gain) {
        ensureNotReleased();
        if (channel < 0 || channel > 15) return;
        synchronized (synthLock) {
            synth.setChannelGain(channel, Math.max(0.0f, Math.min(2.0f, gain)));
        }
    }

    public void loadVocalTrack(String path) {
        ensureNotReleased();
        synchronized (synthLock) { synth.loadVocalTrack(path); }
    }

    public void playVocalTrack() {
        ensureNotReleased();
        synchronized (synthLock) { synth.playVocalTrack(); }
    }

    public void pauseVocalTrack() {
        synchronized (synthLock) { synth.pauseVocalTrack(); }
    }

    public void clearVocalTrack() {
        synchronized (synthLock) { synth.clearVocalTrack(); }
    }

    public void setVocalVolume(float value) {
        ensureNotReleased();
        synchronized (synthLock) { synth.setVocalVolume(value); }
    }

    public void setVocalOffsetMs(int value) {
        ensureNotReleased();
        synchronized (synthLock) { synth.setVocalOffsetMs(value); }
    }

    public void setVocalTrim(int startMs, int endMs) {
        ensureNotReleased();
        synchronized (synthLock) { synth.setVocalTrim(startMs, endMs); }
    }

    public void setVocalTranspose(int semitones) {
        ensureNotReleased();
        synchronized (synthLock) { synth.setVocalTranspose(semitones); }
    }

    public void setStereoBalance(boolean enabled, float balance) {
        ensureNotReleased();
        StereoBalance.INSTANCE.configure(enabled, balance);
    }

    public void setGuideChannel(int channel) {
        ensureNotReleased();
        synchronized (synthLock) {
            synth.setGuideChannel(channel);
        }
    }

    public boolean isPlaying() {
        return playing;
    }

    public long getDurationMs() {
        return durationMs;
    }

    public long positionMs() {
        if (released.get()) return 0L;
        double generatedMs;
        synchronized (synthLock) {
            generatedMs = synth.positionMs();
        }
        AudioTrack track = audioTrack;
        if (track == null || track.getState() != AudioTrack.STATE_INITIALIZED) {
            return Math.max(0L, Math.min(durationMs, Math.round(generatedMs)));
        }
        long presented = presentedFrames(track, trackStartNs);
        long queued = Math.max(0L, totalFramesWritten - presented);
        double outputLagMs = (queued * 1000.0d) / Math.max(1, trackRate);
        double audibleMs = generatedMs - (outputLagMs * speed);
        return Math.max(0L, Math.min(durationMs, Math.round(audibleMs)));
    }

    // Use AudioTimestamp when available and learn the device's HAL/output offset,
    // following MidiOke v3.4.2. Fall back to the playback head when unavailable.
    private long presentedFrames(AudioTrack track, long notBeforeNs) {
        long rate = Math.max(1, trackRate);
        long playbackHead = ((long) track.getPlaybackHeadPosition()) & 0xffffffffL;
        try {
            if (track.getTimestamp(audioTimestamp)
                    && audioTimestamp.framePosition > 0
                    && audioTimestamp.nanoTime >= notBeforeNs) {
                long elapsedNs = System.nanoTime() - audioTimestamp.nanoTime;
                if (elapsedNs >= 0L && elapsedNs < 500000001L) {
                    long timestampFrames = audioTimestamp.framePosition
                            + ((elapsedNs * rate) / 1000000000L);
                    long difference = playbackHead - timestampFrames;
                    long lowerBound = -(rate / 25L);
                    long upperBound = (rate * 8L) / 10L;
                    if (difference <= upperBound && difference >= lowerBound) {
                        long measuredOffset = Math.max(0L, difference);
                        if (halLearned) {
                            measuredOffset = ((halOffsetFrames * 3L) + measuredOffset) / 4L;
                        }
                        halOffsetFrames = measuredOffset;
                        halLearned = true;
                        return Math.max(0L, timestampFrames);
                    }
                }
            }
        } catch (RuntimeException ignored) {
            // Use playback-head fallback on devices without timestamp support.
        }
        return Math.max(0L, playbackHead - halOffsetFrames);
    }

    private int mixerLatencyMs(AudioTrack track) {
        try {
            Object value = AudioTrack.class.getMethod("getLatency").invoke(track);
            int latency = value instanceof Integer ? (Integer) value : 0;
            int bufferMs = (track.getBufferSizeInFrames() * 1000) / Math.max(1, trackRate);
            return Math.min(600, Math.max(0, latency - bufferMs));
        } catch (Throwable ignored) {
            return 0;
        }
    }

    private void ensureAudioTrack() {
        if (audioTrack != null && audioTrack.getState() == AudioTrack.STATE_INITIALIZED) return;
        int minimum = AudioTrack.getMinBufferSize(sampleRate,
                AudioFormat.CHANNEL_OUT_STEREO, AudioFormat.ENCODING_PCM_16BIT);
        if (minimum <= 0) minimum = FRAMES_PER_BLOCK * CHANNEL_COUNT * 4;
        // Match MidiOke v3.4.2's larger streaming buffer target.
        int bufferBytes = Math.max(minimum * 4, (sampleRate / 4) * 4);
        audioTrack = new AudioTrack.Builder()
                .setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build())
                .setAudioFormat(new AudioFormat.Builder()
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_STEREO)
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .build())
                .setBufferSizeInBytes(bufferBytes)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .setPerformanceMode(AudioTrack.PERFORMANCE_MODE_LOW_LATENCY)
                .build();
        if (audioTrack.getState() != AudioTrack.STATE_INITIALIZED) {
            audioTrack.release();
            audioTrack = null;
            throw new IllegalStateException("Android could not initialize the audio output");
        }
        int actualRate = audioTrack.getSampleRate();
        if (actualRate < 8000 || actualRate > 192000) actualRate = sampleRate;
        trackRate = actualRate;
        totalFramesWritten = 0L;
        trackPrimed = false;
        // A rebuilt AudioTrack starts a fresh underrun/load measurement window.
        loadWindowBlocks = 0;
        loadWindowNanos = 0L;
        slowLoadWindows = 0;
        try { lastUnderrunCount = audioTrack.getUnderrunCount(); }
        catch (RuntimeException ignored) { lastUnderrunCount = 0; }
        if (!halLearned) {
            int latencyMs = mixerLatencyMs(audioTrack);
            halOffsetFrames = ((long) Math.max(latencyMs, 100) * actualRate) / 1000L;
        }
        // MidiOke v3.4.2 reconfigures the native synth for the negotiated
        // AudioTrack rate every time a track is built, even when unchanged.
        synchronized (synthLock) {
            synth.setup(actualRate);
            // MidiOke reapplies the current playback speed after rebuilding
            // the native output configuration.
            synth.setSpeed(speed);
        }
    }

    public int getSampleRate() {
        return sampleRate;
    }

    private void renderLoop() {
        Process.setThreadPriority(-19); // Match MidiOke v3.4.2's urgent audio thread priority.
        while (!released.get()) {
            synchronized (stateLock) {
                while (!playing && !released.get()) {
                    try {
                        stateLock.wait();
                    } catch (InterruptedException ignored) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
            if (released.get()) break;
            try {
                AudioTrack track = audioTrack;
                if (track == null || !playing) continue;
                if (!trackPrimed && !prefillAndStart(track)) {
                    if (!released.get()) pause();
                    continue;
                }
                long renderStartedNs = System.nanoTime();
                synchronized (synthLock) {
                    synth.render(pcm, FRAMES_PER_BLOCK);
                }
                long renderElapsedNs = Math.max(0L, System.nanoTime() - renderStartedNs);
                checkRenderLoad(track, renderElapsedNs);
                if (!writePcmBlock(track, pcm)) {
                    if (!released.get()) pause();
                    continue;
                }
                if (durationMs > 0 && positionMs() >= durationMs) {
                    pause();
                    Runnable callback = onEnded;
                    if (callback != null) callback.run();
                }
            } catch (IllegalStateException error) {
                pause();
            } catch (Throwable error) {
                pause();
            }
        }
    }

    /**
     * Match MidiOke's four-block prefill before starting AudioTrack. This
     * prevents the output track from beginning empty and immediately underrunning.
     */
    private boolean prefillAndStart(AudioTrack track) {
        for (int i = 0; i < 4 && playing && !released.get(); i++) {
            long startedNs = System.nanoTime();
            synchronized (synthLock) {
                synth.render(pcm, FRAMES_PER_BLOCK);
            }
            checkRenderLoad(track, Math.max(0L, System.nanoTime() - startedNs));
            if (!writePcmBlock(track, pcm)) return false;
        }
        if (!playing || released.get()) return false;
        try {
            track.play();
            trackStartNs = System.nanoTime();
            trackPrimed = true;
            return true;
        } catch (IllegalStateException error) {
            return false;
        }
    }

    private void checkRenderLoad(AudioTrack track, long renderElapsedNs) {
        loadWindowBlocks++;
        loadWindowNanos += renderElapsedNs;
        if (loadWindowBlocks < LOAD_WINDOW_BLOCKS) return;

        double averageRenderMs = (loadWindowNanos / 1_000_000.0d) / loadWindowBlocks;
        double blockDurationMs = (FRAMES_PER_BLOCK * 1000.0d) / Math.max(1, trackRate);
        int underruns;
        try {
            underruns = track.getUnderrunCount();
        } catch (RuntimeException ignored) {
            underruns = lastUnderrunCount;
        }
        boolean newUnderrun = underruns > lastUnderrunCount;
        lastUnderrunCount = underruns;
        loadWindowBlocks = 0;
        loadWindowNanos = 0L;

        if (averageRenderMs > blockDurationMs * LOAD_LIMIT) slowLoadWindows++;
        else slowLoadWindows = 0;

        if ((newUnderrun || slowLoadWindows >= 2) && !droppedByAuto) {
            synchronized (synthLock) {
                try {
                    if (synth.isHighQuality()) {
                        synth.setHighQuality(false);
                        droppedByAuto = true;
                        autoDrops++;
                    }
                } catch (Throwable ignored) {
                    // Keep playback alive if this native quality query is unavailable.
                }
            }
            slowLoadWindows = 0;
        }
    }

    private boolean writePcmBlock(AudioTrack track, short[] samples) {
        int offset = 0;
        while (offset < samples.length && playing && !released.get()) {
            int written = track.write(samples, offset, samples.length - offset,
                    AudioTrack.WRITE_BLOCKING);
            if (written < 0) return false;
            if (written == 0) {
                try {
                    Thread.sleep(2L);
                } catch (InterruptedException interrupted) {
                    if (released.get()) return false;
                    Thread.currentThread().interrupt();
                    return false;
                }
                continue;
            }
            offset += written;
            totalFramesWritten += written / CHANNEL_COUNT;
        }
        return offset == samples.length;
    }

    private void ensureNotReleased() {
        if (released.get()) throw new IllegalStateException("SynthEngine has been released");
    }

    @Override
    public void close() {
        release();
    }

    public void release() {
        if (!released.compareAndSet(false, true)) return;
        synchronized (stateLock) {
            playing = false;
            stateLock.notifyAll();
            if (audioTrack != null) {
                try {
                    audioTrack.pause();
                    audioTrack.flush();
                    audioTrack.release();
                } catch (IllegalStateException ignored) {
                    // Best-effort release during teardown.
                }
                audioTrack = null;
            }
        }
        Thread thread = renderThread;
        if (thread != null && thread != Thread.currentThread()) {
            thread.interrupt();
            try {
                thread.join(1500L);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
        }
        synchronized (synthLock) {
            synth.release();
        }
        currentSong = null;
    }
}
