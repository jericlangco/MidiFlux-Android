package com.midioke.app.audio;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PitchDetector.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u000f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m440d2 = {"Lcom/midioke/app/audio/PitchDetector;", "", "sampleRate", "", "windowSize", "<init>", "(II)V", "half", "yin", "", "maxTau", "minTau", "detect", "", "x", "threshold", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class PitchDetector {
    public static final int $stable = 8;
    private final int half;
    private final int maxTau;
    private final int minTau;
    private final int sampleRate;
    private final float[] yin;

    public PitchDetector(int i, int i2) {
        this.sampleRate = i;
        int i3 = i2 / 2;
        this.half = i3;
        this.yin = new float[i3];
        this.maxTau = Math.min(i3 - 1, i / 70);
        this.minTau = Math.max(2, i / 1100);
    }

    public /* synthetic */ PitchDetector(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 2048 : i2);
    }

    public static /* synthetic */ float detect$default(PitchDetector pitchDetector, float[] fArr, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.14f;
        }
        return pitchDetector.detect(fArr, f);
    }

    public final float detect(float[] x, float threshold) {
        int i;
        Intrinsics.checkNotNullParameter(x, "x");
        int i2 = this.maxTau;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                int i4 = this.half;
                float f = 0.0f;
                for (int i5 = 0; i5 < i4; i5++) {
                    float f2 = x[i5] - x[i5 + i3];
                    f += f2 * f2;
                }
                this.yin[i3] = f;
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        this.yin[0] = 1.0f;
        int i6 = this.maxTau;
        int i7 = 1;
        if (1 <= i6) {
            float f3 = 0.0f;
            while (true) {
                float[] fArr = this.yin;
                float f4 = fArr[i7];
                f3 += f4;
                fArr[i7] = f3 == 0.0f ? 1.0f : (f4 * i7) / f3;
                if (i7 == i6) {
                    break;
                }
                i7++;
            }
        }
        int i8 = this.minTau;
        while (i8 < this.maxTau) {
            if (this.yin[i8] < threshold) {
                while (true) {
                    i = i8 + 1;
                    if (i >= this.maxTau) {
                        break;
                    }
                    float[] fArr2 = this.yin;
                    if (fArr2[i] >= fArr2[i8]) {
                        break;
                    }
                    i8 = i;
                }
                float[] fArr3 = this.yin;
                float f5 = fArr3[i8 - 1];
                float f6 = fArr3[i8];
                float f7 = fArr3[i];
                float f8 = (((f6 * 2.0f) - f7) - f5) * 2.0f;
                float f9 = i8 + (f8 == 0.0f ? 0.0f : (f7 - f5) / f8);
                if (f9 > 0.0f) {
                    return this.sampleRate / f9;
                }
                return -1.0f;
            }
            i8++;
        }
        return -1.0f;
    }
}
