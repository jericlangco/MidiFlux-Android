package com.midioke.app.audio;

import androidx.compose.p000ui.layout.LayoutKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: StereoBalance.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0007J\u0016\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m440d2 = {"Lcom/midioke/app/audio/StereoBalance;", "", "<init>", "()V", "enabled", "", "balance", "", "configure", "", "isEnabled", "value", "process", "samples", "", "frames", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class StereoBalance {
    private static volatile float balance;
    private static volatile boolean enabled;
    public static final StereoBalance INSTANCE = new StereoBalance();
    public static final int $stable = 8;

    private StereoBalance() {
    }

    public final void configure(boolean isEnabled, float value) {
        enabled = isEnabled;
        balance = RangesKt.coerceIn(value, -1.0f, 1.0f);
    }

    public final void process(short[] samples, int frames) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        if (enabled) {
            float f = balance;
            float f2 = f > 0.0f ? 1.0f - f : 1.0f;
            float f3 = f < 0.0f ? 1.0f + f : 1.0f;
            for (int i = 0; i < frames; i++) {
                int i2 = i * 2;
                samples[i2] = (short) RangesKt.coerceIn(MathKt.roundToInt(samples[i2] * f2), -32768, LayoutKt.LargeDimension);
                int i3 = i2 + 1;
                samples[i3] = (short) RangesKt.coerceIn(MathKt.roundToInt(samples[i3] * f3), -32768, LayoutKt.LargeDimension);
            }
        }
    }
}
