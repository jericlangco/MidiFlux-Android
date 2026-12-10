package com.midioke.app.audio;

import androidx.core.view.InputDeviceCompat;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SpectrumAnalyzer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\u0016\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0017J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010/\u001a\u00020\u0010H\u0002J\b\u00100\u001a\u00020\u0017H\u0002J\u0006\u00101\u001a\u00020\u0017J\u0010\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u0005H\u0002J&\u00104\u001a\u00020\u00172\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020\u00052\u0006\u00103\u001a\u00020\u0005J\u000e\u0010:\u001a\u00020\u00172\u0006\u0010;\u001a\u000206J\u0006\u0010<\u001a\u00020\u0017J\b\u0010=\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, m440d2 = {"Lcom/midioke/app/audio/SpectrumAnalyzer;", "", "<init>", "()V", "BANDS", "", "N", "HALF", "LOG2N", "RING", "DB_FLOOR", "", "DB_RANGE", "TILT_DB", "F_MIN", "value", "", "enabled", "getEnabled", "()Z", "users", "Ljava/util/concurrent/atomic/AtomicInteger;", "acquire", "", "release", "read", "dst", "", "live", "out", "window", "samples", "re", "im", "mag", "cosT", "sinT", "rev", "", "bandLo", "bandHi", "edgeRate", "ringBands", "ringAt", "", "pushed", "peakRef", "checkLive", "clearAll", "reset", "setupEdges", "sampleRate", "push", "endFrame", "", "pcm", "", "frames", "sync", "playedFrames", "idle", "fft", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class SpectrumAnalyzer {
    public static final int $stable;
    public static final int BANDS = 32;
    private static final float DB_FLOOR = -62.0f;
    private static final float DB_RANGE = 54.0f;
    private static final float F_MIN = 45.0f;
    private static final int HALF = 512;
    private static final int LOG2N = 10;
    private static final int N = 1024;
    private static final int RING = 128;
    private static final float TILT_DB = 14.0f;
    private static int edgeRate;
    private static volatile boolean enabled;
    private static boolean live;
    private static int pushed;
    public static final SpectrumAnalyzer INSTANCE = new SpectrumAnalyzer();
    private static final AtomicInteger users = new AtomicInteger(0);
    private static final float[] out = new float[32];
    private static final float[] window = new float[1024];
    private static final float[] samples = new float[1024];
    private static final float[] re = new float[1024];
    private static final float[] im = new float[1024];
    private static final float[] mag = new float[InputDeviceCompat.SOURCE_DPAD];
    private static final float[] cosT = new float[512];
    private static final float[] sinT = new float[512];
    private static final int[] rev = new int[1024];
    private static final float[] bandLo = new float[32];
    private static final float[] bandHi = new float[32];
    private static final float[] ringBands = new float[4096];
    private static final long[] ringAt = new long[128];
    private static float peakRef = 0.5f;

    private SpectrumAnalyzer() {
    }

    public final boolean getEnabled() {
        return enabled;
    }

    static {
        for (int i = 0; i < 1024; i++) {
            window[i] = (float) (0.5d - (Math.cos((((double) i) * 6.283185307179586d) / ((double) AnalyticsListener.EVENT_DRM_KEYS_LOADED)) * 0.5d));
        }
        for (int i2 = 0; i2 < 512; i2++) {
            double d = (((double) i2) * 6.283185307179586d) / ((double) 1024);
            cosT[i2] = (float) Math.cos(d);
            sinT[i2] = (float) Math.sin(d);
        }
        for (int i3 = 0; i3 < 1024; i3++) {
            int i4 = i3;
            int i5 = 0;
            for (int i6 = 0; i6 < 10; i6++) {
                i5 = (i5 << 1) | (i4 & 1);
                i4 >>= 1;
            }
            rev[i3] = i5;
        }
        $stable = 8;
    }

    public final void acquire() {
        if (users.getAndIncrement() == 0) {
            enabled = true;
        }
    }

    public final void release() {
        AtomicInteger atomicInteger = users;
        if (atomicInteger.decrementAndGet() <= 0) {
            atomicInteger.set(0);
            enabled = false;
        }
    }

    public final void read(float[] dst) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        System.arraycopy(out, 0, dst, 0, 32);
    }

    private final boolean checkLive() {
        if (!enabled) {
            live = false;
            return false;
        }
        if (!live) {
            live = true;
            clearAll();
        }
        return true;
    }

    private final void clearAll() {
        pushed = 0;
        peakRef = 0.5f;
        Arrays.fill(samples, 0.0f);
        Arrays.fill(out, 0.0f);
    }

    public final void reset() {
        clearAll();
    }

    private final void setupEdges(int sampleRate) {
        edgeRate = sampleRate;
        float f = sampleRate;
        float f2 = f / 1024.0f;
        float fMin = Math.min(14000.0f, f * 0.45f) / F_MIN;
        int i = 0;
        while (i < 32) {
            double d = fMin;
            bandLo[i] = (((float) Math.pow(d, i / 32.0f)) * F_MIN) / f2;
            int i2 = i + 1;
            bandHi[i] = (((float) Math.pow(d, i2 / 32.0f)) * F_MIN) / f2;
            i = i2;
        }
    }

    public final void push(long endFrame, short[] pcm, int frames, int sampleRate) {
        float f;
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        if (!checkLive() || frames <= 0 || sampleRate <= 0 || pcm.length < frames * 2) {
            return;
        }
        if (sampleRate != edgeRate) {
            setupEdges(sampleRate);
        }
        int iMin = Math.min(frames, 1024);
        float[] fArr = samples;
        int i = 1024 - iMin;
        System.arraycopy(fArr, iMin, fArr, 0, i);
        int i2 = frames - iMin;
        for (int i3 = 0; i3 < iMin; i3++) {
            int i4 = (i2 + i3) * 2;
            samples[i + i3] = (pcm[i4] + pcm[i4 + 1]) * 1.5258789E-5f;
        }
        for (int i5 = 0; i5 < 1024; i5++) {
            re[i5] = samples[i5] * window[i5];
            im[i5] = 0.0f;
        }
        fft();
        int iMin2 = Math.min(512, ((int) Math.ceil(bandHi[31])) + 1);
        if (iMin2 >= 0) {
            int i6 = 0;
            while (true) {
                float[] fArr2 = mag;
                float f2 = re[i6];
                float f3 = im[i6];
                fArr2[i6] = ((float) Math.sqrt((f2 * f2) + (f3 * f3))) * 0.00390625f;
                if (i6 == iMin2) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        int i7 = (pushed % 128) * 32;
        for (int i8 = 0; i8 < 32; i8++) {
            float f4 = bandLo[i8];
            float f5 = bandHi[i8];
            if (f5 - f4 < 1.0f) {
                float f6 = (f4 + f5) * 0.5f;
                int iMax = Math.max(1, (int) f6);
                float fCoerceIn = RangesKt.coerceIn(f6 - iMax, 0.0f, 1.0f);
                float[] fArr3 = mag;
                f = (fArr3[iMax] * (1.0f - fCoerceIn)) + (fArr3[Math.min(iMax + 1, iMin2)] * fCoerceIn);
            } else {
                int iMax2 = Math.max(1, (int) f4);
                int iMin3 = Math.min(iMin2, (int) Math.ceil(f5));
                if (iMax2 <= iMin3) {
                    float f7 = 0.0f;
                    while (true) {
                        float f8 = mag[iMax2];
                        if (f8 > f7) {
                            f7 = f8;
                        }
                        if (iMax2 == iMin3) {
                            break;
                        } else {
                            iMax2++;
                        }
                    }
                    f = f7;
                } else {
                    f = 0.0f;
                }
            }
            ringBands[i7 + i8] = RangesKt.coerceIn((((((float) Math.log10(f + 1.0E-7f)) * 20.0f) + ((i8 * TILT_DB) / 31)) - DB_FLOOR) / DB_RANGE, 0.0f, 1.0f);
        }
        long[] jArr = ringAt;
        int i9 = pushed;
        jArr[i9 % 128] = endFrame - ((long) (frames / 2));
        pushed = i9 + 1;
    }

    public final void sync(long playedFrames) {
        float f;
        if (checkLive()) {
            int i = pushed;
            int i2 = i - 1;
            int iMax = Math.max(0, i - 128);
            while (true) {
                if (i2 < iMax) {
                    i2 = -1;
                    break;
                } else if (ringAt[i2 % 128] <= playedFrames) {
                    break;
                } else {
                    i2--;
                }
            }
            int i3 = i2 >= 0 ? (i2 % 128) * 32 : -1;
            float fMax = 0.0f;
            if (i3 >= 0) {
                for (int i4 = 0; i4 < 32; i4++) {
                    fMax = Math.max(fMax, ringBands[i3 + i4]);
                }
            }
            float fMax2 = Math.max(fMax, peakRef * 0.9995f);
            peakRef = fMax2;
            float fCoerceAtMost = RangesKt.coerceAtMost(0.85f / Math.max(fMax2, 0.45f), 1.9f);
            for (int i5 = 0; i5 < 32; i5++) {
                float fCoerceIn = i3 >= 0 ? RangesKt.coerceIn(ringBands[i3 + i5] * fCoerceAtMost, 0.0f, 1.0f) : 0.0f;
                float[] fArr = out;
                float f2 = fArr[i5];
                if (fCoerceIn > f2) {
                    fCoerceIn -= f2;
                    f = 0.75f;
                } else {
                    f2 *= 0.88f;
                    f = 0.12f;
                }
                fArr[i5] = f2 + (fCoerceIn * f);
            }
        }
    }

    public final void idle() {
        if (checkLive()) {
            for (int i = 0; i < 32; i++) {
                float[] fArr = out;
                fArr[i] = fArr[i] * 0.94f;
            }
        }
    }

    private final void fft() {
        for (int i = 0; i < 1024; i++) {
            int i2 = rev[i];
            if (i2 > i) {
                float[] fArr = re;
                float f = fArr[i];
                fArr[i] = fArr[i2];
                fArr[i2] = f;
                float[] fArr2 = im;
                float f2 = fArr2[i];
                fArr2[i] = fArr2[i2];
                fArr2[i2] = f2;
            }
        }
        for (int i3 = 2; i3 <= 1024; i3 <<= 1) {
            int i4 = i3 >> 1;
            int i5 = 1024 / i3;
            for (int i6 = 0; i6 < 1024; i6 += i3) {
                int i7 = i6 + i4;
                int i8 = 0;
                for (int i9 = i6; i9 < i7; i9++) {
                    float f3 = cosT[i8];
                    float f4 = sinT[i8];
                    float[] fArr3 = re;
                    int i10 = i9 + i4;
                    float f5 = fArr3[i10];
                    float[] fArr4 = im;
                    float f6 = fArr4[i10];
                    float f7 = (f5 * f3) + (f6 * f4);
                    float f8 = (f6 * f3) - (f5 * f4);
                    fArr3[i10] = fArr3[i9] - f7;
                    fArr4[i10] = fArr4[i9] - f8;
                    fArr3[i9] = fArr3[i9] + f7;
                    fArr4[i9] = fArr4[i9] + f8;
                    i8 += i5;
                }
            }
        }
    }
}
