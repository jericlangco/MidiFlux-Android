package com.midioke.app.audio;

import androidx.compose.p000ui.layout.LayoutKt;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.midioke.protocol.Protocol;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: VocalPcmMixer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u000e\n\u0002\u0010\u0017\n\u0002\b\t\n\u0002\u0010\n\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001dB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\nJ\b\u0010\"\u001a\u00020 H\u0002J\b\u0010#\u001a\u00020 H\u0002J\u0006\u0010$\u001a\u00020 J\u000e\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020\fJ\u0006\u0010'\u001a\u00020 J\u0006\u0010(\u001a\u00020 J\u0006\u0010)\u001a\u00020 J\u000e\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0019J\u000e\u0010,\u001a\u00020 2\u0006\u0010+\u001a\u00020\u000fJ\u0016\u0010-\u001a\u00020 2\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000fJ\u000e\u00100\u001a\u00020 2\u0006\u00101\u001a\u00020\u000fJ\u0006\u00102\u001a\u00020\bJ\u0010\u0010G\u001a\u00020 2\u0006\u0010H\u001a\u00020\u000fH\u0002J\b\u0010I\u001a\u00020 H\u0002J&\u0010J\u001a\u00020 2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010.\u001a\u0002072\u0006\u0010/\u001a\u000207J8\u0010N\u001a\u00020 2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\u000f2\u0006\u0010.\u001a\u0002072\u0006\u0010O\u001a\u0002072\u0006\u0010P\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u0019H\u0002J(\u0010R\u001a\u00020 2\u0006\u0010K\u001a\u00020L2\u0006\u0010S\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u000f2\u0006\u0010Q\u001a\u00020\u0019H\u0002J\u0010\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u0019H\u0002J0\u0010X\u001a\u00020 2\u0006\u0010P\u001a\u00020\u00062\u0006\u0010Y\u001a\u0002072\u0006\u0010O\u001a\u0002072\u0006\u0010Z\u001a\u0002072\u0006\u0010[\u001a\u00020\u000fH\u0002J(\u0010\\\u001a\u0002072\u0006\u0010P\u001a\u00020\u00062\u0006\u0010]\u001a\u0002072\u0006\u0010^\u001a\u0002072\u0006\u0010_\u001a\u000207H\u0002J \u0010`\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u00062\u0006\u0010a\u001a\u0002072\u0006\u0010_\u001a\u000207H\u0002J\u0018\u0010b\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u00062\u0006\u0010c\u001a\u000207H\u0002R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020=X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u000207X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006e"}, m440d2 = {"Lcom/midioke/app/audio/VocalPcmMixer;", "", "<init>", "()V", "lock", "pcm", "Lcom/midioke/app/audio/VocalPcmMixer$Pcm;", "loading", "", "loadedPath", "", "loadedStamp", "", "loadedLen", "token", "", "watcher", "Ljava/lang/Thread;", "sampleRate", "getSampleRate", "()I", "setSampleRate", "(I)V", "active", "volume", "", "offsetMs", "trimStartMs", "trimEndMs", "semitones", "resync", "load", "", "path", "ensureWatcher", "dropLocked", Equalizer.DEFAULT_ID, "awaitReady", "timeoutMs", "play", "pause", "requestResync", "setVolume", "v", "setOffsetMs", "setTrim", "startMs", "endMs", "setTranspose", "semis", "isActive", "KNEE", "FULL", "SUB", "SEARCH_S", "", "FADE", "builtRate", "grain", "hop", "win", "", "gl", "gr", "ref", "refLen", Protocol.OPT_COUNTDOWN, "prevCenter", "lastEnd", "lastExact", "fadeLeft", "build", "rate", "clearGrains", "mix", "out", "", "frames", "mixExact", "msPerFrame", TtmlNode.TAG_P, "vol", "emit", "at", "n", "softClip", "", "x", "addGrain", "nowMs", "pitch", "outRate", "align", "nominal", "prev", "step", "score", TtmlNode.CENTER, "monoAt", "pos", "Pcm", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class VocalPcmMixer {
    private static final int FADE = 256;
    private static final float FULL = 32767.0f;
    private static final float KNEE = 26000.0f;
    private static final double SEARCH_S = 0.005d;
    private static final int SUB = 6;
    private static volatile boolean active;
    private static int builtRate;
    private static int countdown;
    private static int fadeLeft;
    private static int grain;
    private static int hop;
    private static long loadedLen;
    private static String loadedPath;
    private static long loadedStamp;
    private static volatile boolean loading;
    private static volatile int offsetMs;
    private static volatile Pcm pcm;
    private static int refLen;
    private static volatile int semitones;
    private static int token;
    private static volatile int trimEndMs;
    private static volatile int trimStartMs;
    private static Thread watcher;
    public static final VocalPcmMixer INSTANCE = new VocalPcmMixer();
    private static final Object lock = new Object();
    private static volatile int sampleRate = OpusUtil.SAMPLE_RATE;
    private static volatile float volume = 0.8f;
    private static volatile boolean resync = true;
    private static float[] win = new float[1];
    private static float[] gl = new float[1];
    private static float[] gr = new float[1];
    private static float[] ref = new float[1];
    private static double prevCenter = Double.NaN;
    private static double lastEnd = Double.NaN;
    private static boolean lastExact = true;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: VocalPcmMixer.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m440d2 = {"Lcom/midioke/app/audio/VocalPcmMixer$Pcm;", "", "data", "", "frames", "", "rate", "channels", "<init>", "([SIII)V", "getData", "()[S", "getFrames", "()I", "getRate", "getChannels", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class Pcm {
        private final int channels;
        private final short[] data;
        private final int frames;
        private final int rate;

        public Pcm(short[] data, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.frames = i;
            this.rate = i2;
            this.channels = i3;
        }

        public final int getChannels() {
            return this.channels;
        }

        public final short[] getData() {
            return this.data;
        }

        public final int getFrames() {
            return this.frames;
        }

        public final int getRate() {
            return this.rate;
        }
    }

    private VocalPcmMixer() {
    }

    public final int getSampleRate() {
        return sampleRate;
    }

    public final void setSampleRate(int i) {
        sampleRate = i;
    }

    public final void load(final String path) {
        synchronized (lock) {
            File file = path == null ? null : new File(path);
            if (path != null && file != null && file.isFile()) {
                long jLastModified = file.lastModified();
                long length = file.length();
                if (Intrinsics.areEqual(path, loadedPath) && jLastModified == loadedStamp && length == loadedLen && (pcm != null || loading)) {
                    resync = true;
                    return;
                }
                final boolean z = Intrinsics.areEqual(path, loadedPath) && pcm != null;
                VocalPcmMixer vocalPcmMixer = INSTANCE;
                final int i = token + 1;
                token = i;
                if (!z) {
                    pcm = null;
                }
                loadedPath = path;
                loadedStamp = jLastModified;
                loadedLen = length;
                loading = true;
                if (!z) {
                    resync = true;
                }
                Thread thread = new Thread(new Runnable() { // from class: com.midioke.app.audio.VocalPcmMixer$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        VocalPcmMixer.load$lambda$3$lambda$1(path, i, z);
                    }
                }, "midioke-vocal-decode");
                thread.setDaemon(true);
                thread.start();
                vocalPcmMixer.ensureWatcher();
                Unit unit = Unit.INSTANCE;
                return;
            }
            INSTANCE.dropLocked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void load$lambda$3$lambda$1(String str, int i, boolean z) {
        DecodedPcm decodedPcmDecodeFile;
        try {
            decodedPcmDecodeFile = Mp3PcmDecoder.INSTANCE.decodeFile(str);
        } catch (Throwable unused) {
            decodedPcmDecodeFile = null;
        }
        synchronized (lock) {
            if (i == token) {
                if (decodedPcmDecodeFile != null) {
                    pcm = new Pcm(decodedPcmDecodeFile.getSamples(), decodedPcmDecodeFile.getLength() / decodedPcmDecodeFile.getChannels(), decodedPcmDecodeFile.getSampleRate(), decodedPcmDecodeFile.getChannels());
                    if (!z) {
                        resync = true;
                    }
                } else if (pcm == null) {
                    loadedPath = null;
                }
                loading = false;
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final void ensureWatcher() {
        if (watcher != null) {
            return;
        }
        Thread thread = new Thread(new Runnable() { // from class: com.midioke.app.audio.VocalPcmMixer$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                VocalPcmMixer.ensureWatcher$lambda$5();
            }
        }, "midioke-vocal-watch");
        thread.setDaemon(true);
        thread.start();
        watcher = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureWatcher$lambda$5() {
        String str;
        long j;
        long j2;
        boolean z;
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(1000L);
                synchronized (lock) {
                    str = loadedPath;
                    j = loadedStamp;
                    j2 = loadedLen;
                    z = loading;
                    Unit unit = Unit.INSTANCE;
                }
                if (str != null && !z) {
                    File file = new File(str);
                    if (file.isFile() && (file.lastModified() != j || file.length() != j2)) {
                        INSTANCE.load(str);
                    }
                }
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    private final void dropLocked() {
        token++;
        pcm = null;
        loadedPath = null;
        loading = false;
        resync = true;
    }

    public final void clear() {
        synchronized (lock) {
            INSTANCE.dropLocked();
            active = false;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void awaitReady(long timeoutMs) {
        long jNanoTime = System.nanoTime() + (timeoutMs * 1000000);
        while (loading && System.nanoTime() < jNanoTime) {
            try {
                Thread.sleep(25L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public final void play() {
        resync = true;
        active = true;
    }

    public final void pause() {
        active = false;
    }

    public final void requestResync() {
        resync = true;
    }

    public final void setVolume(float v) {
        volume = RangesKt.coerceIn(v, 0.0f, 1.0f);
    }

    public final void setOffsetMs(int v) {
        int iCoerceIn = RangesKt.coerceIn(v, -1000, 1000);
        if (iCoerceIn != offsetMs) {
            offsetMs = iCoerceIn;
            resync = true;
        }
    }

    public final void setTrim(int startMs, int endMs) {
        int iCoerceAtLeast = RangesKt.coerceAtLeast(startMs, 0);
        int iCoerceAtLeast2 = RangesKt.coerceAtLeast(endMs, 0);
        if (iCoerceAtLeast == trimStartMs && iCoerceAtLeast2 == trimEndMs) {
            return;
        }
        trimStartMs = iCoerceAtLeast;
        trimEndMs = iCoerceAtLeast2;
        resync = true;
    }

    public final void setTranspose(int semis) {
        semitones = RangesKt.coerceIn(semis, -12, 12);
    }

    public final boolean isActive() {
        return active && pcm != null;
    }

    private final void build(int rate) {
        int i = ((int) (((double) rate) * 0.04d)) & (-2);
        grain = i;
        hop = i / 2;
        float[] fArr = new float[i];
        for (int i2 = 0; i2 < i; i2++) {
            fArr[i2] = (float) (0.5d - (Math.cos((((double) i2) * 6.283185307179586d) / ((double) grain)) * 0.5d));
        }
        win = fArr;
        int i3 = grain;
        gl = new float[i3];
        gr = new float[i3];
        int i4 = hop / 6;
        refLen = i4;
        ref = new float[i4 + 1];
        builtRate = rate;
        clearGrains();
    }

    private final void clearGrains() {
        Arrays.fill(gl, 0.0f);
        Arrays.fill(gr, 0.0f);
        countdown = 0;
        prevCenter = Double.NaN;
        lastEnd = Double.NaN;
    }

    public final void mix(short[] out, int frames, double startMs, double endMs) {
        boolean z;
        Intrinsics.checkNotNullParameter(out, "out");
        Pcm pcm2 = pcm;
        if (pcm2 != null && active && frames > 0 && endMs > 0.0d) {
            int i = sampleRate;
            if (i != builtRate) {
                build(i);
            }
            double d = (endMs - startMs) / ((double) frames);
            if (d <= 0.0d) {
                return;
            }
            boolean z2 = true;
            if (resync) {
                resync = false;
                z = true;
            } else {
                z = false;
            }
            if (!Double.isNaN(lastEnd) && Math.abs(startMs - lastEnd) > 60.0d) {
                z = true;
            }
            boolean z3 = semitones == 0 && Math.abs(((((double) i) * d) / 1000.0d) - 1.0d) < 0.002d;
            if (z3 != lastExact) {
                lastExact = z3;
            } else {
                z2 = z;
            }
            if (z2) {
                clearGrains();
                fadeLeft = z3 ? 256 : 0;
            }
            lastEnd = endMs;
            float f = volume;
            if (z3) {
                mixExact(out, frames, startMs, d, pcm2, f);
                return;
            }
            double dPow = Math.pow(2.0d, ((double) semitones) / 12.0d);
            int i2 = 0;
            while (i2 < frames) {
                if (countdown <= 0) {
                    addGrain(pcm2, startMs + (((double) i2) * d), d, dPow, i);
                    countdown = hop;
                }
                int iMin = Math.min(frames - i2, countdown);
                emit(out, i2, iMin, f);
                countdown -= iMin;
                i2 += iMin;
                f = f;
                pcm2 = pcm2;
                d = d;
            }
        }
    }

    private final void mixExact(short[] out, int frames, double startMs, double msPerFrame, Pcm p, float vol) {
        float f;
        int i;
        int i2;
        double d;
        int i3;
        int i4;
        int i5 = offsetMs;
        int i6 = trimStartMs;
        int i7 = trimEndMs;
        double d2 = i7 > i6 ? i7 - i6 : Double.POSITIVE_INFINITY;
        double rate = ((double) p.getRate()) / 1000.0d;
        int i8 = 0;
        while (i8 < frames) {
            int i9 = fadeLeft;
            if (i9 > 0) {
                f = vol * (1.0f - (i9 / 256.0f));
                fadeLeft = i9 - 1;
            } else {
                f = vol;
            }
            double d3 = (startMs + (((double) i8) * msPerFrame)) - ((double) i5);
            if (d3 < 0.0d) {
                i = i5;
                i2 = i6;
            } else {
                if (d3 >= d2 || (i4 = (i3 = (int) (d = (((double) i6) + d3) * rate)) + 1) >= p.getFrames()) {
                    return;
                }
                i = i5;
                i2 = i6;
                float f2 = (float) (d - ((double) i3));
                int i10 = i8 * 2;
                if (p.getChannels() == 1) {
                    short s = p.getData()[i3];
                    float f3 = (s + ((p.getData()[i4] - s) * f2)) * f;
                    out[i10] = softClip(out[i10] + f3);
                    int i11 = i10 + 1;
                    out[i11] = softClip(out[i11] + f3);
                } else {
                    int i12 = i3 * 2;
                    short s2 = p.getData()[i12];
                    short s3 = p.getData()[i12 + 2];
                    short s4 = p.getData()[i12 + 1];
                    short s5 = p.getData()[i12 + 3];
                    out[i10] = softClip(out[i10] + ((s2 + ((s3 - s2) * f2)) * f));
                    int i13 = i10 + 1;
                    out[i13] = softClip(out[i13] + ((s4 + ((s5 - s4) * f2)) * f));
                }
                i8++;
                i5 = i;
                i6 = i2;
                d2 = d2;
            }
            i8++;
            i5 = i;
            i6 = i2;
            d2 = d2;
        }
    }

    private final void emit(short[] out, int at, int n, float vol) {
        for (int i = 0; i < n; i++) {
            int i2 = (at + i) * 2;
            out[i2] = softClip(out[i2] + (gl[i] * vol));
            int i3 = i2 + 1;
            out[i3] = softClip(out[i3] + (gr[i] * vol));
        }
        float[] fArr = gl;
        System.arraycopy(fArr, n, fArr, 0, grain - n);
        float[] fArr2 = gr;
        System.arraycopy(fArr2, n, fArr2, 0, grain - n);
        float[] fArr3 = gl;
        int i4 = grain;
        Arrays.fill(fArr3, i4 - n, i4, 0.0f);
        float[] fArr4 = gr;
        int i5 = grain;
        Arrays.fill(fArr4, i5 - n, i5, 0.0f);
    }

    private final short softClip(float x) {
        float fAbs = Math.abs(x);
        if (fAbs > KNEE) {
            fAbs = (((float) Math.tanh((fAbs - KNEE) / 6767.0f)) * 6767.0f) + KNEE;
        }
        if (x < 0.0f) {
            fAbs = -fAbs;
        }
        return (short) RangesKt.coerceIn((int) fAbs, -32768, LayoutKt.LargeDimension);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00f6  */
    private final void addGrain(Pcm p, double nowMs, double msPerFrame, double pitch, int outRate) {
        double d = (nowMs + (((double) hop) * msPerFrame)) - ((double) offsetMs);
        int i = trimStartMs;
        int i2 = trimEndMs;
        double d2 = i2 > i ? i2 - i : Double.POSITIVE_INFINITY;
        double rate = ((((double) i) + d) * ((double) p.getRate())) / 1000.0d;
        double rate2 = (((double) p.getRate()) * pitch) / ((double) outRate);
        double d3 = prevCenter;
        double d4 = 0.0d;
        if (!Double.isNaN(d3) && rate > 0.0d && rate < p.getFrames() && Math.abs(((((double) hop) * rate2) + d3) - rate) > 1.0d) {
            rate = align(p, rate, d3, rate2);
        }
        int i3 = grain;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = hop;
            double d5 = (((double) (i4 - i5)) * msPerFrame) + d;
            if (d5 >= d4 && d5 < d2) {
                double d6 = (((double) (i4 - i5)) * rate2) + rate;
                if (d6 >= d4) {
                    int i6 = (int) d6;
                    int i7 = i6 + 1;
                    if (i7 >= p.getFrames()) {
                        break;
                    }
                    float f = (float) (d6 - ((double) i6));
                    float f2 = win[i4];
                    if (p.getChannels() == 1) {
                        short s = p.getData()[i6];
                        float f3 = (s + ((p.getData()[i7] - s) * f)) * f2;
                        float[] fArr = gl;
                        fArr[i4] = fArr[i4] + f3;
                        float[] fArr2 = gr;
                        fArr2[i4] = fArr2[i4] + f3;
                    } else {
                        int i8 = i6 * 2;
                        short s2 = p.getData()[i8];
                        short s3 = p.getData()[i8 + 2];
                        short s4 = p.getData()[i8 + 1];
                        short s5 = p.getData()[i8 + 3];
                        float[] fArr3 = gl;
                        fArr3[i4] = fArr3[i4] + ((s2 + ((s3 - s2) * f)) * f2);
                        float[] fArr4 = gr;
                        fArr4[i4] = fArr4[i4] + ((s4 + ((s5 - s4) * f)) * f2);
                    }
                }
            }
            i4++;
            d = d;
            d4 = 0.0d;
        }
        prevCenter = rate;
    }

    private final double align(Pcm p, double nominal, double prev, double step) {
        int i = refLen;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ref[i3] = monoAt(p, prev + (((double) (i3 * 6)) * step));
        }
        int rate = (int) (((double) p.getRate()) * SEARCH_S);
        float fScore = score(p, nominal, step);
        for (int i4 = 2; i4 <= rate; i4 += 2) {
            double d = i4;
            float fScore2 = score(p, nominal + d, step);
            if (fScore2 > fScore + 1.0E-6f) {
                i2 = i4;
                fScore = fScore2;
            }
            float fScore3 = score(p, nominal - d, step);
            if (fScore3 > 1.0E-6f + fScore) {
                i2 = -i4;
                fScore = fScore3;
            }
        }
        return nominal + ((double) i2);
    }

    private final float score(Pcm p, double center, double step) {
        int i = refLen;
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            float fMonoAt = monoAt(p, (((double) ((i2 * 6) - hop)) * step) + center);
            f += ref[i2] * fMonoAt;
            f2 += fMonoAt * fMonoAt;
        }
        return f / ((float) Math.sqrt(f2 + 1.0f));
    }

    private final float monoAt(Pcm p, double pos) {
        int i;
        if (pos < 0.0d || (i = (int) (pos + 0.5d)) >= p.getFrames()) {
            return 0.0f;
        }
        if (p.getChannels() == 1) {
            return p.getData()[i];
        }
        int i2 = i * 2;
        return (p.getData()[i2] + p.getData()[i2 + 1]) * 0.5f;
    }
}
