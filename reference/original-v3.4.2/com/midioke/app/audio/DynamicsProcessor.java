package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.media3.extractor.OpusUtil;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: DynamicsProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u0014\n\u0002\b\u001f\n\u0002\u0010\u0017\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001hB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\tJ\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010#\u001a\u00020\u0005J\u0006\u0010$\u001a\u00020\u001dJ\u0010\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020\tH\u0002J\u0006\u00101\u001a\u00020\u001dJ\u0006\u00102\u001a\u00020\u001dJ\u0018\u0010_\u001a\u00020\u00052\u0006\u0010W\u001a\u00020\u00052\u0006\u0010`\u001a\u00020*H\u0002J\u0010\u0010a\u001a\u00020\u001d2\u0006\u0010`\u001a\u00020*H\u0002J\u0010\u0010b\u001a\u00020\u001d2\u0006\u0010c\u001a\u00020\tH\u0002J\u0016\u0010d\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR+\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\fR\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0013R\u000e\u0010%\u001a\u00020&X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010/\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020*X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020FX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006i"}, m440d2 = {"Lcom/midioke/app/audio/DynamicsProcessor;", "", "<init>", "()V", "DEFAULT_LEVEL", "", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "", "enabledState", "getEnabledState", "()Z", "setEnabledState", "(Z)V", "enabledState$delegate", "Landroidx/compose/runtime/MutableState;", "levelState", "getLevelState", "()F", "setLevelState", "(F)V", "levelState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "enabled", "getEnabled", "level", "getLevel", "init", "", "ctx", "Landroid/content/Context;", "setEnabled", DebugKt.DEBUG_PROPERTY_VALUE_ON, "setLevel", "v", "reset", "params", "Lcom/midioke/app/audio/DynamicsProcessor$Params;", "publish", "save", "sampleRate", "", "getSampleRate", "()I", "setSampleRate", "(I)V", "fullReset", "softReset", "newSong", "clearTail", "CEILING", "SAFETY", "LOOKAHEAD_MS", "LIM_ATTACK_MS", "LIM_RELEASE_MS", "COMP_THRESH_DB", "COMP_KNEE_DB", "COMP_ATTACK_MS", "COMP_RELEASE_MS", "MAX_EXTRA_RATIO", "TARGET_DB", "GATE_DB", "AGC_MAX_DB", "AGC_BLOCK", "WARMUP_S", "GR_STEP_DB", "builtRate", "la", CmcdConfiguration.KEY_DEADLINE, "", "dr", "need", "pos", "compAtt", "compRel", "msSlow", "msFast", "aDownSlow", "aUpSlow", "aFast", "limAtt", "limRel", "warmFrames", "compGr", "compGrUsed", "compGrLin", "ms", "agcDb", "agcLin", "agcCount", "warm", "limGain", "winMin", "wasOn", "coef", "rate", "build", "clearAll", "agc", "process", "pcm", "", "frames", "Params", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class DynamicsProcessor {
    private static final int AGC_BLOCK = 64;
    private static final float AGC_MAX_DB = 12.0f;
    private static final float CEILING = 0.89f;
    private static final float COMP_ATTACK_MS = 10.0f;
    private static final float COMP_KNEE_DB = 6.0f;
    private static final float COMP_RELEASE_MS = 160.0f;
    private static final float COMP_THRESH_DB = -18.0f;
    public static final float DEFAULT_LEVEL = 0.6f;
    private static final float GATE_DB = -55.0f;
    private static final float GR_STEP_DB = 0.02f;
    private static final float LIM_ATTACK_MS = 0.4f;
    private static final float LIM_RELEASE_MS = 90.0f;
    private static final float LOOKAHEAD_MS = 1.5f;
    private static final float MAX_EXTRA_RATIO = 3.5f;
    private static final float SAFETY = 0.97f;
    private static final float TARGET_DB = -19.0f;
    private static final float WARMUP_S = 1.5f;
    private static float aDownSlow;
    private static float aFast;
    private static float aUpSlow;
    private static int agcCount;
    private static float agcDb;
    private static int builtRate;
    private static float compAtt;
    private static float compGr;
    private static float compGrUsed;
    private static float compRel;
    private static volatile boolean fullReset;
    private static float limAtt;
    private static float limRel;
    private static float ms;
    private static float msFast;
    private static float msSlow;
    private static int pos;
    private static SharedPreferences prefs;
    private static volatile boolean softReset;
    private static int warm;
    private static int warmFrames;
    private static boolean wasOn;
    public static final DynamicsProcessor INSTANCE = new DynamicsProcessor();

    /* JADX INFO: renamed from: enabledState$delegate, reason: from kotlin metadata */
    private static final MutableState enabledState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: levelState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState levelState = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.6f);
    private static volatile Params params = new Params(true, 0.6f);
    private static volatile int sampleRate = OpusUtil.SAMPLE_RATE;
    private static int la = 2;
    private static float[] dl = new float[2];
    private static float[] dr = new float[2];
    private static float[] need = new float[2];
    private static float compGrLin = 1.0f;
    private static float agcLin = 1.0f;
    private static float limGain = 1.0f;
    private static float winMin = 1.0f;
    public static final int $stable = 8;

    private DynamicsProcessor() {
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
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("midioke_dynamics", 0);
        prefs = sharedPreferences;
        setEnabledState(sharedPreferences.getBoolean("enabled", true));
        setLevelState(RangesKt.coerceIn(sharedPreferences.getFloat("level", 0.6f), 0.0f, 1.0f));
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
        setLevelState(0.6f);
        publish(true);
    }

    /* JADX INFO: compiled from: DynamicsProcessor.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/audio/DynamicsProcessor$Params;", "", "enabled", "", "level", "", "<init>", "(ZF)V", "getEnabled", "()Z", "getLevel", "()F", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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

    public final void newSong() {
        fullReset = true;
    }

    public final void clearTail() {
        softReset = true;
    }

    private final float coef(float ms2, int rate) {
        return (float) Math.exp((-1.0f) / ((ms2 * 0.001f) * rate));
    }

    private final void build(int rate) {
        float f = rate;
        float f2 = 1.5f * f;
        int iMax = Math.max(2, (int) (f2 / 1000.0f));
        la = iMax;
        dl = new float[iMax];
        dr = new float[iMax];
        float[] fArr = new float[iMax];
        for (int i = 0; i < iMax; i++) {
            fArr[i] = 1.0f;
        }
        need = fArr;
        compAtt = coef(COMP_ATTACK_MS, rate);
        compRel = coef(COMP_RELEASE_MS, rate);
        msSlow = coef(3000.0f, rate);
        msFast = coef(300.0f, rate);
        float f3 = -(64 / f);
        aDownSlow = (float) Math.exp(f3 / 0.9f);
        aUpSlow = (float) Math.exp(f3 / 3.0f);
        aFast = (float) Math.exp(f3 / 0.25f);
        limAtt = coef(0.4f, rate);
        limRel = coef(LIM_RELEASE_MS, rate);
        warmFrames = (int) f2;
        builtRate = rate;
        clearAll(true);
    }

    private final void clearAll(boolean agc) {
        Arrays.fill(dl, 0.0f);
        Arrays.fill(dr, 0.0f);
        Arrays.fill(need, 1.0f);
        winMin = 1.0f;
        pos = 0;
        compGr = 0.0f;
        compGrUsed = 0.0f;
        compGrLin = 1.0f;
        limGain = 1.0f;
        if (agc) {
            ms = 0.0f;
            agcDb = 0.0f;
            agcLin = 1.0f;
            agcCount = 0;
            warm = warmFrames;
        }
    }

    public final void process(short[] pcm, int frames) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        int i = sampleRate;
        if (i != builtRate) {
            build(i);
        }
        if (fullReset) {
            fullReset = false;
            softReset = false;
            clearAll(true);
        } else if (softReset) {
            softReset = false;
            clearAll(false);
        }
        Params params2 = params;
        if (!params2.getEnabled()) {
            wasOn = false;
            return;
        }
        if (!wasOn) {
            wasOn = true;
            clearAll(true);
        }
        float level = params2.getLevel();
        float f7 = (1.0f / ((MAX_EXTRA_RATIO * level) + 1.0f)) - 1.0f;
        float f8 = 12.0f;
        float f9 = level * 12.0f;
        int iMin = Math.min(frames, pcm.length / 2);
        int i2 = la;
        int i3 = 0;
        while (i3 < iMin) {
            int i4 = i3 * 2;
            float f10 = pcm[i4] * 3.0517578E-5f;
            int i5 = i4 + 1;
            float f11 = pcm[i5] * 3.0517578E-5f;
            float fLog10 = (((float) Math.log10(Math.max(Math.abs(f10), Math.abs(f11)) + 1.0E-9f)) * 20.0f) - COMP_THRESH_DB;
            if (fLog10 * 2.0f < -6.0f) {
                f = 0.0f;
            } else if (Math.abs(fLog10) * 2.0f <= COMP_KNEE_DB) {
                float f12 = fLog10 + 3.0f;
                f = ((f7 * f12) * f12) / f8;
            } else {
                f = fLog10 * f7;
            }
            float f13 = compGr;
            if (f < f13) {
                f2 = f13 - f;
                f3 = compAtt;
            } else {
                f2 = f13 - f;
                f3 = compRel;
            }
            float f14 = f + (f2 * f3);
            compGr = f14;
            if (f14 < -0.001f) {
                if (Math.abs(f14 - compGrUsed) > GR_STEP_DB) {
                    float f15 = compGr;
                    compGrUsed = f15;
                    compGrLin = (float) Math.pow(COMP_ATTACK_MS, f15 / 20.0f);
                }
                float f16 = compGrLin;
                f10 *= f16;
                f11 *= f16;
            } else {
                f7 = f7;
                i5 = i5;
            }
            float f17 = ((f10 * f10) + (f11 * f11)) * 0.5f;
            if (ms < 1.0E-12f && f17 > 1.0E-7f) {
                ms = f17;
            }
            float f18 = f17 + ((ms - f17) * (warm > 0 ? msFast : msSlow));
            ms = f18;
            int i6 = agcCount + 1;
            agcCount = i6;
            if (i6 >= 64) {
                agcCount = 0;
                float fLog11 = ((float) Math.log10(f18 + 1.0E-12f)) * COMP_ATTACK_MS;
                if (fLog11 > GATE_DB) {
                    float fCoerceIn = RangesKt.coerceIn(TARGET_DB - fLog11, -f9, f9);
                    if (warm > 0) {
                        f6 = aFast;
                    } else {
                        f6 = fCoerceIn < agcDb ? aDownSlow : aUpSlow;
                    }
                    float f19 = fCoerceIn + ((agcDb - fCoerceIn) * f6);
                    agcDb = f19;
                    agcLin = (float) Math.pow(COMP_ATTACK_MS, f19 / 20.0f);
                    int i7 = warm;
                    if (i7 > 0) {
                        warm = i7 - 64;
                    }
                }
            }
            float f20 = agcLin;
            float f21 = f10 * f20;
            float f22 = f11 * f20;
            float[] fArr = dl;
            int i8 = pos;
            fArr[i8] = f21;
            dr[i8] = f22;
            float fMax = Math.max(Math.abs(f21), Math.abs(f22));
            float f23 = fMax > CEILING ? CEILING / fMax : 1.0f;
            float[] fArr2 = need;
            int i9 = pos;
            float f24 = fArr2[i9];
            fArr2[i9] = f23;
            float f25 = winMin;
            if (f23 <= f25) {
                winMin = f23;
            } else if (f24 <= f25) {
                float f26 = 1.0f;
                for (int i10 = 0; i10 < i2; i10++) {
                    float f27 = need[i10];
                    if (f27 < f26) {
                        f26 = f27;
                    }
                }
                winMin = f26;
            }
            float f28 = winMin;
            float f29 = limGain;
            if (f28 < f29) {
                f4 = f29 - f28;
                f5 = limAtt;
            } else {
                f4 = f29 - f28;
                f5 = limRel;
            }
            float f30 = f28 + (f4 * f5);
            limGain = f30;
            int i11 = pos;
            int i12 = i11 + 1 >= i2 ? 0 : i11 + 1;
            float fCoerceIn2 = RangesKt.coerceIn(dl[i12] * f30, -0.97f, 0.97f);
            float fCoerceIn3 = RangesKt.coerceIn(dr[i12] * limGain, -0.97f, 0.97f);
            pos = i12;
            pcm[i4] = (short) (fCoerceIn2 * 32767.0f);
            pcm[i5] = (short) (fCoerceIn3 * 32767.0f);
            i3++;
            f7 = f7;
            f8 = 12.0f;
        }
    }
}
