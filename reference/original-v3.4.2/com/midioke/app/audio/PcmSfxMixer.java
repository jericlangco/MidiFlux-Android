package com.midioke.app.audio;

import androidx.compose.p000ui.layout.LayoutKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PcmSfxMixer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u0013J.\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0013J\b\u0010\u001a\u001a\u00020\u000eH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m440d2 = {"Lcom/midioke/app/audio/PcmSfxMixer;", "", "<init>", "()V", "samples", "", "sourceRate", "", "sourceChannels", "volume", "", "sourceFrame", "", "replace", "", "sampleRate", "channels", Equalizer.DEFAULT_ID, "hasPending", "", "mixInto", "midi", "output", "frames", "outputRate", "includeMidi", "clearLocked", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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
                output[i10] = (short) RangesKt.coerceIn(output[i10] + MathKt.roundToInt(MathKt.roundToInt(((double) s) + (((double) (s2 - s)) * d2)) * this.volume), -32768, LayoutKt.LargeDimension);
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
