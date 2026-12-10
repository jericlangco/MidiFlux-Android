package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.extractor.OpusUtil;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: Reverb.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0014\n\u0002\b\u000f\n\u0002\u0010\u0017\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001QB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\tJ\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0005J\u0006\u0010$\u001a\u00020\u001dJ\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\tH\u0002J\u0006\u00100\u001a\u00020\u001dJ\u0010\u0010J\u001a\u00020\u001d2\u0006\u0010K\u001a\u00020*H\u0002J\b\u0010L\u001a\u00020\u001dH\u0002J\u0016\u0010M\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020*X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020*X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020*X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u000e¢\u0006\u0004\n\u0002\u0010@R\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u000e¢\u0006\u0004\n\u0002\u0010@R\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u000e¢\u0006\u0004\n\u0002\u0010@R\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020?0>X\u0082\u000e¢\u0006\u0004\n\u0002\u0010@R\u000e\u0010D\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020:X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, m440d2 = {"Lcom/midioke/app/audio/Reverb;", "", "<init>", "()V", "DEFAULT_LEVEL", "", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "", "enabledState", "getEnabledState", "()Z", "setEnabledState", "(Z)V", "enabledState$delegate", "Landroidx/compose/runtime/MutableState;", "levelState", "getLevelState", "()F", "setLevelState", "(F)V", "levelState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "enabled", "getEnabled", "level", "getLevel", "init", "", "ctx", "Landroid/content/Context;", "setEnabled", DebugKt.DEBUG_PROPERTY_VALUE_ON, "setLevel", "v", "reset", "params", "Lcom/midioke/app/audio/Reverb$Params;", "publish", "save", "sampleRate", "", "getSampleRate", "()I", "setSampleRate", "(I)V", "flush", "clearTail", "COMBS", "ALLPASS", "SPREAD", "FEEDBACK", "DAMP", "ALLPASS_FB", "INPUT_GAIN", "WET_SCALE", "COMB_T", "", "ALLPASS_T", "builtRate", "combL", "", "", "[[F", "combR", "apL", "apR", "combIdxL", "combIdxR", "combStoreL", "combStoreR", "apIdxL", "apIdxR", "build", "rate", "clearBuffers", "process", "pcm", "", "frames", "Params", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class Reverb {
    public static final int $stable;
    private static final int ALLPASS = 4;
    private static final float ALLPASS_FB = 0.5f;
    private static final int COMBS = 8;
    private static final float DAMP = 0.2f;
    public static final float DEFAULT_LEVEL = 0.3f;
    private static final float FEEDBACK = 0.84f;
    private static final float INPUT_GAIN = 0.015f;
    private static final int SPREAD = 23;
    private static final float WET_SCALE = 0.8f;
    private static final int[] apIdxL;
    private static final int[] apIdxR;
    private static float[][] apL;
    private static float[][] apR;
    private static int builtRate;
    private static final int[] combIdxL;
    private static final int[] combIdxR;
    private static float[][] combL;
    private static float[][] combR;
    private static final float[] combStoreL;
    private static final float[] combStoreR;
    private static volatile boolean flush;
    private static SharedPreferences prefs;
    public static final Reverb INSTANCE = new Reverb();

    /* JADX INFO: renamed from: enabledState$delegate, reason: from kotlin metadata */
    private static final MutableState enabledState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: levelState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState levelState = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.3f);
    private static volatile Params params = new Params(true, 0.3f);
    private static volatile int sampleRate = OpusUtil.SAMPLE_RATE;
    private static final int[] COMB_T = {1116, 1188, 1277, 1356, 1422, 1491, 1557, 1617};
    private static final int[] ALLPASS_T = {556, 441, 341, 225};

    private Reverb() {
    }

    static {
        float[][] fArr = new float[8][];
        for (int i = 0; i < 8; i++) {
            fArr[i] = new float[1];
        }
        combL = fArr;
        float[][] fArr2 = new float[8][];
        for (int i2 = 0; i2 < 8; i2++) {
            fArr2[i2] = new float[1];
        }
        combR = fArr2;
        float[][] fArr3 = new float[4][];
        for (int i3 = 0; i3 < 4; i3++) {
            fArr3[i3] = new float[1];
        }
        apL = fArr3;
        float[][] fArr4 = new float[4][];
        for (int i4 = 0; i4 < 4; i4++) {
            fArr4[i4] = new float[1];
        }
        apR = fArr4;
        combIdxL = new int[8];
        combIdxR = new int[8];
        combStoreL = new float[8];
        combStoreR = new float[8];
        apIdxL = new int[4];
        apIdxR = new int[4];
        $stable = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getEnabledState() {
        return ((Boolean) enabledState.getValue()).booleanValue();
    }

    private final void setEnabledState(boolean z) {
        enabledState.setValue(Boolean.valueOf(z));
    }

    private final float getLevelState() {
        return levelState.getFloatValue();
    }

    private final void setLevelState(float f) {
        levelState.setFloatValue(f);
    }

    public final boolean getEnabled() {
        return getEnabledState();
    }

    public final float getLevel() {
        return getLevelState();
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (prefs != null) {
            return;
        }
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("midioke_reverb", 0);
        prefs = sharedPreferences;
        setEnabledState(sharedPreferences.getBoolean("enabled", true));
        setLevelState(RangesKt.coerceIn(sharedPreferences.getFloat("level", 0.3f), 0.0f, 1.0f));
        publish(false);
    }

    public final void setEnabled(boolean on) {
        setEnabledState(on);
        publish(true);
    }

    public final void setLevel(float v) {
        setLevelState(RangesKt.coerceIn(v, 0.0f, 1.0f));
        publish(true);
    }

    public final void reset() {
        setEnabledState(true);
        setLevelState(0.3f);
        publish(true);
    }

    /* JADX INFO: compiled from: Reverb.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/audio/Reverb$Params;", "", "enabled", "", "level", "", "<init>", "(ZF)V", "getEnabled", "()Z", "getLevel", "()F", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class Params {
        private final boolean enabled;
        private final float level;

        public Params(boolean z, float f) {
            this.enabled = z;
            this.level = f;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final float getLevel() {
            return this.level;
        }
    }

    private final void publish(boolean save) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorPutFloat;
        params = new Params(getEnabledState(), getLevelState());
        if (!save || (sharedPreferences = prefs) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean("enabled", getEnabledState())) == null || (editorPutFloat = editorPutBoolean.putFloat("level", getLevelState())) == null) {
            return;
        }
        editorPutFloat.apply();
    }

    public final int getSampleRate() {
        return sampleRate;
    }

    public final void setSampleRate(int i) {
        sampleRate = i;
    }

    public final void clearTail() {
        flush = true;
    }

    private static final int build$size(float f, int i, int i2) {
        return Math.max(8, (int) ((i + i2) * f));
    }

    static /* synthetic */ int build$size$default(float f, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        return build$size(f, i, i2);
    }

    private final void build(int rate) {
        float f = rate / 44100.0f;
        float[][] fArr = new float[8][];
        for (int i = 0; i < 8; i++) {
            fArr[i] = new float[build$size$default(f, COMB_T[i], 0, 4, null)];
        }
        combL = fArr;
        float[][] fArr2 = new float[8][];
        for (int i2 = 0; i2 < 8; i2++) {
            fArr2[i2] = new float[build$size(f, COMB_T[i2], 23)];
        }
        combR = fArr2;
        float[][] fArr3 = new float[4][];
        for (int i3 = 0; i3 < 4; i3++) {
            fArr3[i3] = new float[build$size$default(f, ALLPASS_T[i3], 0, 4, null)];
        }
        apL = fArr3;
        float[][] fArr4 = new float[4][];
        for (int i4 = 0; i4 < 4; i4++) {
            fArr4[i4] = new float[build$size(f, ALLPASS_T[i4], 23)];
        }
        apR = fArr4;
        Arrays.fill(combIdxL, 0);
        Arrays.fill(combIdxR, 0);
        Arrays.fill(combStoreL, 0.0f);
        Arrays.fill(combStoreR, 0.0f);
        Arrays.fill(apIdxL, 0);
        Arrays.fill(apIdxR, 0);
        builtRate = rate;
    }

    private final void clearBuffers() {
        for (float[] fArr : combL) {
            Arrays.fill(fArr, 0.0f);
        }
        for (float[] fArr2 : combR) {
            Arrays.fill(fArr2, 0.0f);
        }
        for (float[] fArr3 : apL) {
            Arrays.fill(fArr3, 0.0f);
        }
        for (float[] fArr4 : apR) {
            Arrays.fill(fArr4, 0.0f);
        }
        Arrays.fill(combIdxL, 0);
        Arrays.fill(combIdxR, 0);
        Arrays.fill(combStoreL, 0.0f);
        Arrays.fill(combStoreR, 0.0f);
        Arrays.fill(apIdxL, 0);
        Arrays.fill(apIdxR, 0);
    }

    public final void process(short[] pcm, int frames) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        int i = 0;
        if (flush) {
            flush = false;
            clearBuffers();
        }
        Params params2 = params;
        if (!params2.getEnabled() || params2.getLevel() <= 0.001f) {
            return;
        }
        int i2 = sampleRate;
        if (i2 != builtRate) {
            build(i2);
        }
        float f = 0.8f;
        float level = params2.getLevel() * 0.8f;
        float level2 = 1.0f - (params2.getLevel() * 0.3f);
        int iMin = Math.min(frames, pcm.length / 2);
        int i3 = 0;
        while (i3 < iMin) {
            int i4 = i3 * 2;
            float f2 = pcm[i4] / 32768.0f;
            int i5 = i4 + 1;
            float f3 = pcm[i5] / 32768.0f;
            float f4 = (f2 + f3) * INPUT_GAIN;
            int i6 = i;
            float f5 = 0.0f;
            float f6 = 0.0f;
            while (i6 < 8) {
                float[] fArr = combL[i6];
                int[] iArr = combIdxL;
                int i7 = iArr[i6];
                float f7 = fArr[i7];
                float[] fArr2 = combStoreL;
                float f8 = (f7 * f) + (fArr2[i6] * 0.2f);
                if (Math.abs(f8) < 1.0E-18f) {
                    f8 = 0.0f;
                }
                fArr2[i6] = f8;
                fArr[i7] = f4 + (f8 * FEEDBACK);
                int i8 = i7 + 1;
                if (i8 >= fArr.length) {
                    i8 = 0;
                }
                iArr[i6] = i8;
                f5 += f7;
                float[] fArr3 = combR[i6];
                int[] iArr2 = combIdxR;
                int i9 = iArr2[i6];
                float f9 = fArr3[i9];
                float[] fArr4 = combStoreR;
                float f10 = (f9 * f) + (fArr4[i6] * 0.2f);
                if (Math.abs(f10) < 1.0E-18f) {
                    f10 = 0.0f;
                }
                fArr4[i6] = f10;
                fArr3[i9] = f4 + (f10 * FEEDBACK);
                int i10 = i9 + 1;
                if (i10 >= fArr3.length) {
                    i10 = 0;
                }
                iArr2[i6] = i10;
                f6 += f9;
                i6++;
                f = 0.8f;
            }
            for (int i11 = 0; i11 < 4; i11++) {
                float[] fArr5 = apL[i11];
                int[] iArr3 = apIdxL;
                int i12 = iArr3[i11];
                float f11 = fArr5[i12];
                fArr5[i12] = f5 + (f11 * 0.5f);
                f5 = f11 - f5;
                int i13 = i12 + 1;
                if (i13 >= fArr5.length) {
                    i13 = 0;
                }
                iArr3[i11] = i13;
                float[] fArr6 = apR[i11];
                int[] iArr4 = apIdxR;
                int i14 = iArr4[i11];
                float f12 = fArr6[i14];
                fArr6[i14] = f6 + (0.5f * f12);
                f6 = f12 - f6;
                int i15 = i14 + 1;
                if (i15 >= fArr6.length) {
                    i15 = 0;
                }
                iArr4[i11] = i15;
            }
            pcm[i4] = (short) RangesKt.coerceIn(((f2 * level2) + (f5 * level)) * 32767.0f, -32768.0f, 32767.0f);
            pcm[i5] = (short) RangesKt.coerceIn(((f3 * level2) + (f6 * level)) * 32767.0f, -32768.0f, 32767.0f);
            i3++;
            i = 0;
            f = 0.8f;
        }
    }
}
