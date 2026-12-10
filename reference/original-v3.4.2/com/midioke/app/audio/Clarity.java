package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.p000ui.layout.LayoutKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: Clarity.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0013\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u001a\n\u0002\u0010\u0017\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001bB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020\u0011J\u000e\u0010*\u001a\u00020%2\u0006\u0010+\u001a\u00020\u0005J\u0006\u0010,\u001a\u00020%J\u0010\u0010-\u001a\u00020%2\u0006\u0010.\u001a\u00020\u0011H\u0002J@\u0010J\u001a\u00020%2\u0006\u0010K\u001a\u0002002\u0006\u0010L\u001a\u00020\u00072\u0006\u0010M\u001a\u00020\u00072\u0006\u0010N\u001a\u00020\u00072\u0006\u0010O\u001a\u00020\u00072\u0006\u0010P\u001a\u00020\u00072\u0006\u0010Q\u001a\u00020\u0007H\u0002J0\u0010R\u001a\u00020%2\u0006\u0010K\u001a\u0002002\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00072\u0006\u0010U\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u0007H\u0002J(\u0010W\u001a\u00020%2\u0006\u0010K\u001a\u0002002\u0006\u0010S\u001a\u00020\u00072\u0006\u0010T\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u0007H\u0002J \u0010X\u001a\u00020%2\u0006\u0010K\u001a\u0002002\u0006\u0010S\u001a\u00020\u00072\u0006\u0010V\u001a\u00020\u0007H\u0002J\u0018\u0010Y\u001a\u00020%2\u0006\u0010Z\u001a\u0002062\u0006\u0010[\u001a\u000200H\u0002J\u0010\u0010\\\u001a\u00020\u00072\u0006\u0010]\u001a\u00020\u0007H\u0002J\u0016\u0010^\u001a\u00020%2\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u000200R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010 \u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b!\u0010\u0014R\u0011\u0010\"\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b#\u0010\u001bR\u001a\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u000e\u00105\u001a\u000206X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u000200X\u0082T¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u000200X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006c"}, m440d2 = {"Lcom/midioke/app/audio/Clarity;", "", "<init>", "()V", "DEFAULT_LEVEL", "", "MUD_HZ", "", "PRESENCE_HZ", "AIR_HZ", "RUMBLE_HZ", "MUD_MAX_DB", "PRESENCE_MAX_DB", "AIR_MAX_DB", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "", "enabledState", "getEnabledState", "()Z", "setEnabledState", "(Z)V", "enabledState$delegate", "Landroidx/compose/runtime/MutableState;", "levelState", "getLevelState", "()F", "setLevelState", "(F)V", "levelState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "enabled", "getEnabled", "level", "getLevel", "init", "", "ctx", "Landroid/content/Context;", "setEnabled", DebugKt.DEBUG_PROPERTY_VALUE_ON, "setLevel", "v", "reset", "publish", "save", "sampleRate", "", "getSampleRate", "()I", "setSampleRate", "(I)V", "params", "Lcom/midioke/app/audio/Clarity$Params;", "STAGES", "cur", "curRate", "b0", "", "b1", "b2", "a1", "a2", "zl1", "zl2", "zr1", "zr2", "act", "", "nAct", "pre", "KNEE", "FULL", "set", "k", "nb0", "nb1", "nb2", "na0", "na1", "na2", "peaking", "f", "db", "q", "fs", "highShelf", "highPass", "rebuild", TtmlNode.TAG_P, "rate", "limit", "x", "process", "pcm", "", "frames", "Params", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class Clarity {
    private static final double AIR_HZ = 9000.0d;
    private static final double AIR_MAX_DB = 3.0d;
    public static final float DEFAULT_LEVEL = 0.5f;
    private static final double FULL = 32767.0d;
    private static final double KNEE = 26000.0d;
    private static final double MUD_HZ = 300.0d;
    private static final double MUD_MAX_DB = -3.5d;
    private static final double PRESENCE_HZ = 3200.0d;
    private static final double PRESENCE_MAX_DB = 3.0d;
    private static final double RUMBLE_HZ = 28.0d;
    private static final int STAGES = 4;
    private static Params cur;
    private static int curRate;
    private static int nAct;
    private static SharedPreferences prefs;
    public static final Clarity INSTANCE = new Clarity();

    /* JADX INFO: renamed from: enabledState$delegate, reason: from kotlin metadata */
    private static final MutableState enabledState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    /* JADX INFO: renamed from: levelState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState levelState = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5f);
    private static volatile int sampleRate = OpusUtil.SAMPLE_RATE;
    private static volatile Params params = new Params(true, 0.5f);
    private static final double[] b0 = new double[4];
    private static final double[] b1 = new double[4];
    private static final double[] b2 = new double[4];
    private static final double[] a1 = new double[4];
    private static final double[] a2 = new double[4];
    private static final double[] zl1 = new double[4];
    private static final double[] zl2 = new double[4];
    private static final double[] zr1 = new double[4];
    private static final double[] zr2 = new double[4];
    private static final int[] act = new int[4];
    private static double pre = 1.0d;
    public static final int $stable = 8;

    private Clarity() {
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
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("midioke_clarity", 0);
        prefs = sharedPreferences;
        setEnabledState(sharedPreferences.getBoolean("enabled", true));
        setLevelState(RangesKt.coerceIn(sharedPreferences.getFloat("level", 0.5f), 0.0f, 1.0f));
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
        setLevelState(0.5f);
        publish(true);
    }

    /* JADX INFO: compiled from: Clarity.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/audio/Clarity$Params;", "", "enabled", "", "level", "", "<init>", "(ZF)V", "getEnabled", "()Z", "getLevel", "()F", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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

    private final void set(int k, double nb0, double nb1, double nb2, double na0, double na1, double na2) {
        b0[k] = nb0 / na0;
        b1[k] = nb1 / na0;
        b2[k] = nb2 / na0;
        a1[k] = na1 / na0;
        a2[k] = na2 / na0;
    }

    private final void peaking(int k, double f, double db, double q, double fs) {
        double dPow = Math.pow(10.0d, db / 40.0d);
        double d = (6.283185307179586d * f) / fs;
        double dCos = Math.cos(d);
        double dSin = Math.sin(d) / (2.0d * q);
        double d2 = 1;
        double d3 = dSin * dPow;
        double d4 = ((double) (-2)) * dCos;
        double d5 = dSin / dPow;
        set(k, d2 + d3, d4, d2 - d3, d2 + d5, d4, d2 - d5);
    }

    private final void highShelf(int k, double f, double db, double fs) {
        double dPow = Math.pow(10.0d, db / 40.0d);
        double d = (6.283185307179586d * f) / fs;
        double dCos = Math.cos(d);
        double dSqrt = Math.sqrt(dPow) * 2.0d * (Math.sin(d) / 2.0d) * Math.sqrt(2.0d);
        double d2 = 1;
        double d3 = dPow + d2;
        double d4 = dPow - d2;
        double d5 = d4 * dCos;
        double d6 = d3 + d5;
        double d7 = dCos * d3;
        double d8 = d3 - d5;
        set(k, dPow * (d6 + dSqrt), ((double) (-2)) * dPow * (d4 + d7), dPow * (d6 - dSqrt), d8 + dSqrt, ((double) 2) * (d4 - d7), d8 - dSqrt);
    }

    private final void highPass(int k, double f, double fs) {
        double d = (6.283185307179586d * f) / fs;
        double dCos = Math.cos(d);
        double dSin = Math.sin(d) / 1.4142d;
        double d2 = 1;
        double d3 = d2 + dCos;
        double d4 = d3 / ((double) 2);
        set(k, d4, -d3, d4, d2 + dSin, ((double) (-2)) * dCos, d2 - dSin);
    }

    private final void rebuild(Params p, int rate) {
        double d = rate;
        double level = p.getLevel();
        highPass(0, RUMBLE_HZ, d);
        int[] iArr = act;
        iArr[0] = 0;
        int i = 1;
        if (level > 0.01d) {
            peaking(1, 300.0d, level * MUD_MAX_DB, 0.9d, d);
            iArr[1] = 1;
            double d2 = d * 0.45d;
            int i2 = 2;
            if (PRESENCE_HZ < d2) {
                peaking(2, PRESENCE_HZ, level * 3.0d, 0.9d, d);
                iArr[2] = 2;
                i2 = 3;
            }
            if (AIR_HZ < d2) {
                highShelf(3, AIR_HZ, level * 3.0d, d);
                i = i2 + 1;
                iArr[i2] = 3;
            } else {
                i = i2;
            }
        }
        nAct = i;
        pre = Math.pow(10.0d, (-(level * 1.7999999999999998d)) / 20.0d);
        cur = p;
        curRate = rate;
    }

    private final double limit(double x) {
        double dAbs = Math.abs(x);
        if (dAbs <= KNEE) {
            return x;
        }
        double dTanh = (Math.tanh((dAbs - KNEE) / 6767.0d) * 6767.0d) + KNEE;
        return x < 0.0d ? -dTanh : dTanh;
    }

    public final void process(short[] pcm, int frames) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        Params params2 = params;
        if (!params2.getEnabled()) {
            cur = null;
            return;
        }
        int i = sampleRate;
        if (params2 != cur || i != curRate) {
            rebuild(params2, i);
        }
        int i2 = nAct;
        int iMin = Math.min(frames, pcm.length / 2);
        for (int i3 = 0; i3 < iMin; i3++) {
            int i4 = i3 * 2;
            double d = pcm[i4];
            double d2 = pre;
            double d3 = d * d2;
            int i5 = i4 + 1;
            double d4 = ((double) pcm[i5]) * d2;
            int i6 = 0;
            while (i6 < i2) {
                int i7 = act[i6];
                double[] dArr = b0;
                double d5 = dArr[i7] * d3;
                double[] dArr2 = zl1;
                double d6 = d5 + dArr2[i7];
                double[] dArr3 = b1;
                double d7 = dArr3[i7] * d3;
                double[] dArr4 = a1;
                double d8 = d7 - (dArr4[i7] * d6);
                double[] dArr5 = zl2;
                dArr2[i7] = d8 + dArr5[i7];
                double[] dArr6 = b2;
                double d9 = dArr6[i7] * d3;
                double[] dArr7 = a2;
                dArr5[i7] = d9 - (dArr7[i7] * d6);
                double d10 = dArr[i7] * d4;
                double[] dArr8 = zr1;
                double d11 = d10 + dArr8[i7];
                double d12 = (dArr3[i7] * d4) - (dArr4[i7] * d11);
                double[] dArr9 = zr2;
                dArr8[i7] = d12 + dArr9[i7];
                dArr9[i7] = (dArr6[i7] * d4) - (dArr7[i7] * d11);
                i6++;
                d3 = d6;
                d4 = d11;
            }
            pcm[i4] = (short) RangesKt.coerceIn((int) limit(d3), -32768, LayoutKt.LargeDimension);
            pcm[i5] = (short) RangesKt.coerceIn((int) limit(d4), -32768, LayoutKt.LargeDimension);
        }
    }
}
