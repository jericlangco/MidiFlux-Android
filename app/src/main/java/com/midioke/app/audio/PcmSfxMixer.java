package com.midioke.app.audio;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PcmSfxMixer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PcmSfxMixer {
    public static final int $stable = 8;
    private short[] samples;
    private int sourceChannels;
    private double sourceFrame;
    private int sourceRate;
    private float volume;

    public final synchronized void replace(short[] samples, int sampleRate, int channels, float volume) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (8000 <= sampleRate && sampleRate < 192001 && 1 <= channels && channels < 3 && samples.length >= channels) {
            this.samples = samples;
            this.sourceRate = sampleRate;
            this.sourceChannels = channels;
            this.volume = RangesKt.coerceIn(volume, 0.0f, 1.0f);
            this.sourceFrame = 0.0d;
            return;
        }
        clearLocked();
    }

    public final synchronized void clear() {
        clearLocked();
    }

    public final synchronized boolean hasPending() {
        return this.samples != null;
    }

    public final synchronized void mixInto(short[] midi, short[] output, int frames, int outputRate, boolean includeMidi) {
        Intrinsics.checkNotNullParameter(midi, "midi");
        Intrinsics.checkNotNullParameter(output, "output");
        int i = frames * 2;
        int i2 = 0;
        if (includeMidi) {
            System.arraycopy(midi, 0, output, 0, i);
        } else {
            ArraysKt.fill(output, (short) 0, 0, i);
        }
        short[] sArr = this.samples;
        if (sArr == null) {
            return;
        }
        int length = sArr.length / this.sourceChannels;
        int i3 = 1;
        double dCoerceAtLeast = ((double) this.sourceRate) / ((double) RangesKt.coerceAtLeast(outputRate, 1));
        int i4 = 0;
        while (i4 < frames) {
            double d = this.sourceFrame;
            if (d >= length) {
                break;
            }
            int i5 = length - 1;
            int iCoerceAtMost = RangesKt.coerceAtMost((int) d, i5);
            int iCoerceAtMost2 = RangesKt.coerceAtMost(iCoerceAtMost + 1, i5);
            double d2 = this.sourceFrame - ((double) iCoerceAtMost);
            int i6 = i2;
            while (i6 < 2) {
                int i7 = this.sourceChannels;
                int i8 = i7 == i3 ? i2 : i6;
                short s = sArr[(iCoerceAtMost * i7) + i8];
                short s2 = sArr[(i7 * iCoerceAtMost2) + i8];
                int i9 = i4;
                int i10 = (i9 * 2) + i6;
                output[i10] = (short) RangesKt.coerceIn(output[i10] + MathKt.roundToInt(MathKt.roundToInt(((double) s) + (((double) (s2 - s)) * d2)) * this.volume), -32768, 32767);
                i6++;
                iCoerceAtMost = iCoerceAtMost;
                iCoerceAtMost2 = iCoerceAtMost2;
                i4 = i9;
                i2 = 0;
                i3 = 1;
            }
            this.sourceFrame += dCoerceAtLeast;
            i4++;
            i2 = 0;
            i3 = 1;
        }
        if (this.sourceFrame >= length) {
            clearLocked();
        }
    }

    private final void clearLocked() {
        this.samples = null;
        this.sourceRate = 0;
        this.sourceChannels = 0;
        this.volume = 0.0f;
        this.sourceFrame = 0.0d;
    }
}
