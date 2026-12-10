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

/* JADX INFO: compiled from: Chorus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0014\n\u0002\b\n\n\u0002\u0010\u0017\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001EB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\tJ\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0005J\u0006\u0010$\u001a\u00020\u001dJ\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\tH\u0002J\u0006\u00100\u001a\u00020\u001dJ\u0010\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020*H\u0002J\b\u0010@\u001a\u00020\u001dH\u0002J\u0016\u0010A\u001a\u00020\u001d2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000208X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, m440d2 = {"Lcom/midioke/app/audio/Chorus;", "", "<init>", "()V", "DEFAULT_LEVEL", "", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "", "enabledState", "getEnabledState", "()Z", "setEnabledState", "(Z)V", "enabledState$delegate", "Landroidx/compose/runtime/MutableState;", "levelState", "getLevelState", "()F", "setLevelState", "(F)V", "levelState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "enabled", "getEnabled", "level", "getLevel", "init", "", "ctx", "Landroid/content/Context;", "setEnabled", DebugKt.DEBUG_PROPERTY_VALUE_ON, "setLevel", "v", "reset", "params", "Lcom/midioke/app/audio/Chorus$Params;", "publish", "save", "sampleRate", "", "getSampleRate", "()I", "setSampleRate", "(I)V", "flush", "clearTail", "BASE_MS", "DEPTH_MS", "RATE_L_HZ", "RATE_R_HZ", "TWO_PI", "builtRate", "bufL", "", "bufR", "mask", "w", "phL", "phR", "build", "rate", "clearBuffers", "process", "pcm", "", "frames", "Params", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class Chorus {
    private static final float BASE_MS = 14.0f;
    public static final float DEFAULT_LEVEL = 0.35f;
    private static final float DEPTH_MS = 3.5f;
    private static final float RATE_L_HZ = 0.55f;
    private static final float RATE_R_HZ = 0.71f;
    private static final float TWO_PI = 6.2831855f;
    private static int builtRate;
    private static volatile boolean flush;
    private static int mask;
    private static float phL;
    private static SharedPreferences prefs;
    private static int w;
    public static final Chorus INSTANCE = new Chorus();

    /* JADX INFO: renamed from: enabledState$delegate, reason: from kotlin metadata */
    private static final MutableState enabledState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: levelState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState levelState = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.35f);
    private static volatile Params params = new Params(true, 0.35f);
    private static volatile int sampleRate = OpusUtil.SAMPLE_RATE;
    private static float[] bufL = new float[1];
    private static float[] bufR = new float[1];
    private static float phR = 1.7f;
    public static final int $stable = 8;

    private Chorus() {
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
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("midioke_chorus", 0);
        prefs = sharedPreferences;
        setEnabledState(sharedPreferences.getBoolean("enabled", true));
        setLevelState(RangesKt.coerceIn(sharedPreferences.getFloat("level", 0.35f), 0.0f, 1.0f));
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
        setLevelState(0.35f);
        publish(true);
    }

    /* JADX INFO: compiled from: Chorus.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/audio/Chorus$Params;", "", "enabled", "", "level", "", "<init>", "(ZF)V", "getEnabled", "()Z", "getLevel", "()F", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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

    private final void build(int rate) {
        int i = 1;
        while (i < (rate / 20) + 8) {
            i <<= 1;
        }
        bufL = new float[i];
        bufR = new float[i];
        mask = i - 1;
        w = 0;
        builtRate = rate;
    }

    private final void clearBuffers() {
        Arrays.fill(bufL, 0.0f);
        Arrays.fill(bufR, 0.0f);
        w = 0;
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
        float level = params2.getLevel() * 0.6f;
        float level2 = 1.0f - (params2.getLevel() * 0.2f);
        float f = i2;
        float f2 = f / 1000.0f;
        float f3 = 3.4557521f / f;
        float f4 = 4.4610615f / f;
        int iMin = Math.min(frames, pcm.length / 2);
        while (i < iMin) {
            int i3 = i * 2;
            float f5 = pcm[i3] / 32768.0f;
            int i4 = i3 + 1;
            float f6 = pcm[i4] / 32768.0f;
            float[] fArr = bufL;
            int i5 = w;
            fArr[i5] = f5;
            bufR[i5] = f6;
            float fSin = ((((float) Math.sin(phL)) * DEPTH_MS) + BASE_MS) * f2;
            float fSin2 = (BASE_MS - (((float) Math.sin(phR)) * DEPTH_MS)) * f2;
            float f7 = f2;
            int iFloor = (int) Math.floor(fSin);
            float[] fArr2 = bufL;
            int i6 = w;
            int i7 = mask;
            float f8 = fArr2[(i6 - iFloor) & i7];
            float f9 = f8 + ((fArr2[((i6 - iFloor) - 1) & i7] - f8) * (fSin - iFloor));
            int iFloor2 = (int) Math.floor(fSin2);
            float[] fArr3 = bufR;
            int i8 = w;
            int i9 = mask;
            float f10 = fArr3[(i8 - iFloor2) & i9];
            float f11 = f10 + ((fArr3[((i8 - iFloor2) - 1) & i9] - f10) * (fSin2 - iFloor2));
            w = (i8 + 1) & i9;
            float f12 = phL + f3;
            phL = f12;
            if (f12 > TWO_PI) {
                phL = f12 - TWO_PI;
            }
            float f13 = phR + f4;
            phR = f13;
            if (f13 > TWO_PI) {
                phR = f13 - TWO_PI;
            }
            pcm[i3] = (short) RangesKt.coerceIn(((f5 * level2) + (f9 * level)) * 32767.0f, -32768.0f, 32767.0f);
            pcm[i4] = (short) RangesKt.coerceIn(((f6 * level2) + (f11 * level)) * 32767.0f, -32768.0f, 32767.0f);
            i++;
            f2 = f7;
        }
    }
}
