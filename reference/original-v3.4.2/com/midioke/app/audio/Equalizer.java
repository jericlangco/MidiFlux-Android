package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.p000ui.layout.LayoutKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.extractor.OpusUtil;
import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import org.fusesource.jansi.AnsiRenderer;

/* JADX INFO: compiled from: Equalizer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\t\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u0017\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002deB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u000206J\u000e\u00107\u001a\u0002042\u0006\u00108\u001a\u00020\u001aJ\u000e\u00109\u001a\u0002042\u0006\u0010:\u001a\u00020\tJ\u0016\u0010;\u001a\u0002042\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u0007J\u0006\u0010>\u001a\u000204J\u0010\u0010?\u001a\u0002042\u0006\u0010@\u001a\u00020\u001aH\u0002J\u0018\u0010[\u001a\u0002042\u0006\u0010\\\u001a\u00020G2\u0006\u0010]\u001a\u00020\u0005H\u0002J\u0010\u0010^\u001a\u00020X2\u0006\u0010_\u001a\u00020XH\u0002J\u0016\u0010`\u001a\u0002042\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR+\u0010\"\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\t8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010!\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R7\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010!\u001a\u0004\b)\u0010\u0012\"\u0004\b*\u0010+R\u0011\u0010-\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b.\u0010\u001dR\u0011\u0010/\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b0\u0010$R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00070\u00108F¢\u0006\u0006\u001a\u0004\b2\u0010\u0012R\u001a\u0010A\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u000e\u0010F\u001a\u00020GX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010H\u001a\u0004\u0018\u00010GX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020KX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020XX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020XX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020XX\u0082T¢\u0006\u0002\n\u0000¨\u0006f"}, m440d2 = {"Lcom/midioke/app/audio/Equalizer;", "", "<init>", "()V", "BANDS", "", "MAX_DB", "", "CUSTOM", "", "DEFAULT_ID", "FREQS", "", "getFREQS", "()[F", "LABELS", "", "getLABELS", "()Ljava/util/List;", "PRESETS", "Lcom/midioke/app/audio/Equalizer$Preset;", "getPRESETS", "DEFAULT_GAINS", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "", "enabledState", "getEnabledState", "()Z", "setEnabledState", "(Z)V", "enabledState$delegate", "Landroidx/compose/runtime/MutableState;", "presetState", "getPresetState", "()Ljava/lang/String;", "setPresetState", "(Ljava/lang/String;)V", "presetState$delegate", "gainsState", "getGainsState", "setGainsState", "(Ljava/util/List;)V", "gainsState$delegate", "enabled", "getEnabled", "presetId", "getPresetId", "gains", "getGains", "init", "", "ctx", "Landroid/content/Context;", "setEnabled", DebugKt.DEBUG_PROPERTY_VALUE_ON, "selectPreset", TtmlNode.ATTR_ID, "setBand", "index", "db", "reset", "publish", "save", "sampleRate", "getSampleRate", "()I", "setSampleRate", "(I)V", "params", "Lcom/midioke/app/audio/Equalizer$Params;", "cur", "curRate", "b0", "", "b1", "b2", "a1", "a2", "zl1", "zl2", "zr1", "zr2", "act", "", "nAct", "pre", "", "KNEE", "FULL", "rebuild", TtmlNode.TAG_P, "rate", "limit", "x", "process", "pcm", "", "frames", "Preset", "Params", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class Equalizer {
    public static final int $stable;
    public static final int BANDS = 10;
    public static final String CUSTOM = "custom";
    private static final List<Float> DEFAULT_GAINS;
    public static final String DEFAULT_ID = "clear";
    private static final double FULL = 32767.0d;
    private static final double KNEE = 26000.0d;
    public static final float MAX_DB = 12.0f;
    private static final List<Preset> PRESETS;
    private static final double[] a1;
    private static final double[] a2;
    private static final int[] act;
    private static final double[] b0;
    private static final double[] b1;
    private static final double[] b2;
    private static Params cur;
    private static int curRate;

    /* JADX INFO: renamed from: enabledState$delegate, reason: from kotlin metadata */
    private static final MutableState enabledState;

    /* JADX INFO: renamed from: gainsState$delegate, reason: from kotlin metadata */
    private static final MutableState gainsState;
    private static int nAct;
    private static volatile Params params;
    private static double pre;
    private static SharedPreferences prefs;

    /* JADX INFO: renamed from: presetState$delegate, reason: from kotlin metadata */
    private static final MutableState presetState;
    private static volatile int sampleRate;
    private static final double[] zl1;
    private static final double[] zl2;
    private static final double[] zr1;
    private static final double[] zr2;
    public static final Equalizer INSTANCE = new Equalizer();
    private static final float[] FREQS = {31.25f, 62.5f, 125.0f, 250.0f, 500.0f, 1000.0f, 2000.0f, 4000.0f, 8000.0f, 16000.0f};
    private static final List<String> LABELS = CollectionsKt.listOf((Object[]) new String[]{"31", "62", "125", "250", "500", "1k", "2k", "4k", "8k", "16k"});

    private Equalizer() {
    }

    static {
        Object next;
        Float fValueOf = Float.valueOf(2.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        Float fValueOf3 = Float.valueOf(-1.0f);
        Float fValueOf4 = Float.valueOf(0.0f);
        Float fValueOf5 = Float.valueOf(1.5f);
        Float fValueOf6 = Float.valueOf(3.0f);
        Float fValueOf7 = Float.valueOf(5.0f);
        Float[] fArr = {Float.valueOf(6.0f), fValueOf7, Float.valueOf(3.5f), fValueOf5, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4};
        Float fValueOf8 = Float.valueOf(-2.0f);
        Float[] fArr2 = {fValueOf6, fValueOf6, fValueOf, fValueOf2, fValueOf4, fValueOf3, fValueOf3, fValueOf8, fValueOf8, Float.valueOf(-3.0f)};
        Float fValueOf9 = Float.valueOf(4.0f);
        List<Preset> listListOf = CollectionsKt.listOf((Object[]) new Preset[]{new Preset(DEFAULT_ID, "Clear (default)", CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(2.5f), fValueOf, fValueOf2, Float.valueOf(-0.5f), fValueOf3, fValueOf4, fValueOf2, fValueOf, Float.valueOf(2.5f), fValueOf5})), new Preset("flat", "Flat", CollectionsKt.listOf((Object[]) new Float[]{fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4})), new Preset("vocal", "Vocal focus", CollectionsKt.listOf((Object[]) new Float[]{fValueOf3, fValueOf3, fValueOf4, fValueOf2, fValueOf, fValueOf6, fValueOf6, fValueOf, fValueOf2, fValueOf4})), new Preset("bass", "Bass boost", CollectionsKt.listOf((Object[]) fArr)), new Preset("warm", "Warm", CollectionsKt.listOf((Object[]) fArr2)), new Preset("bright", "Bright", CollectionsKt.listOf((Object[]) new Float[]{fValueOf3, fValueOf3, fValueOf4, fValueOf4, fValueOf4, fValueOf2, fValueOf, fValueOf9, fValueOf7, fValueOf7})), new Preset("party", "Party", CollectionsKt.listOf((Object[]) new Float[]{fValueOf7, fValueOf9, fValueOf, fValueOf4, fValueOf3, fValueOf4, fValueOf2, fValueOf6, fValueOf9, fValueOf6})), new Preset("treble", "Treble Booster", CollectionsKt.listOf((Object[]) new Float[]{fValueOf8, fValueOf8, fValueOf3, fValueOf4, fValueOf4, fValueOf2, fValueOf6, fValueOf7, Float.valueOf(6.0f), Float.valueOf(6.0f)})), new Preset("pop", "Pop", CollectionsKt.listOf((Object[]) new Float[]{fValueOf3, fValueOf2, fValueOf6, Float.valueOf(3.5f), fValueOf, fValueOf4, fValueOf3, fValueOf3, fValueOf2, fValueOf})), new Preset("hiphop", "Hip-Hop", CollectionsKt.listOf((Object[]) new Float[]{fValueOf7, Float.valueOf(4.5f), Float.valueOf(2.5f), fValueOf2, fValueOf3, fValueOf3, fValueOf2, fValueOf4, fValueOf5, fValueOf})), new Preset("rock", "Rock", CollectionsKt.listOf((Object[]) new Float[]{fValueOf9, fValueOf6, fValueOf, fValueOf3, fValueOf8, fValueOf3, fValueOf, Float.valueOf(3.5f), fValueOf9, fValueOf9})), new Preset("jazz", "Jazz", CollectionsKt.listOf((Object[]) new Float[]{fValueOf6, fValueOf, fValueOf2, fValueOf, Float.valueOf(-1.5f), Float.valueOf(-1.5f), fValueOf4, fValueOf2, fValueOf, fValueOf6})), new Preset("electronic", "Electronic", CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(4.5f), fValueOf9, fValueOf2, fValueOf4, fValueOf8, fValueOf, fValueOf4, fValueOf, fValueOf9, Float.valueOf(4.5f)})), new Preset("dance", "Dance", CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(5.5f), fValueOf7, fValueOf6, fValueOf4, fValueOf4, fValueOf5, fValueOf6, fValueOf6, fValueOf5, Float.valueOf(0.5f)})), new Preset("classical", "Classical", CollectionsKt.listOf((Object[]) new Float[]{fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, fValueOf4, Float.valueOf(-2.5f), Float.valueOf(-2.5f), Float.valueOf(-2.5f), Float.valueOf(-3.5f)}))});
        PRESETS = listListOf;
        Iterator<T> it = listListOf.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Preset) next).getId(), DEFAULT_ID));
        Preset preset = (Preset) next;
        if (preset == null) {
            preset = (Preset) CollectionsKt.first((List) PRESETS);
        }
        List<Float> gains = preset.getGains();
        DEFAULT_GAINS = gains;
        enabledState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
        presetState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(DEFAULT_ID, null, 2, null);
        gainsState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(gains, null, 2, null);
        sampleRate = OpusUtil.SAMPLE_RATE;
        params = new Params(true, CollectionsKt.toFloatArray(gains));
        b0 = new double[10];
        b1 = new double[10];
        b2 = new double[10];
        a1 = new double[10];
        a2 = new double[10];
        zl1 = new double[10];
        zl2 = new double[10];
        zr1 = new double[10];
        zr2 = new double[10];
        act = new int[10];
        pre = 1.0d;
        $stable = 8;
    }

    public final float[] getFREQS() {
        return FREQS;
    }

    public final List<String> getLABELS() {
        return LABELS;
    }

    /* JADX INFO: compiled from: Equalizer.kt */
    @Metadata(m439d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m440d2 = {"Lcom/midioke/app/audio/Equalizer$Preset;", "", TtmlNode.ATTR_ID, "", "label", "gains", "", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getLabel", "getGains", "()Ljava/util/List;", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    public static final class Preset {
        public static final int $stable = 8;
        private final List<Float> gains;
        private final String id;
        private final String label;

        public Preset(String id, String label, List<Float> gains) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(gains, "gains");
            this.id = id;
            this.label = label;
            this.gains = gains;
        }

        public final List<Float> getGains() {
            return this.gains;
        }

        public final String getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    public final List<Preset> getPRESETS() {
        return PRESETS;
    }

    /* JADX INFO: compiled from: Equalizer.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/audio/Equalizer$Params;", "", "enabled", "", "gains", "", "<init>", "(Z[F)V", "getEnabled", "()Z", "getGains", "()[F", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class Params {
        private final boolean enabled;
        private final float[] gains;

        public Params(boolean z, float[] gains) {
            Intrinsics.checkNotNullParameter(gains, "gains");
            this.enabled = z;
            this.gains = gains;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final float[] getGains() {
            return this.gains;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getEnabledState() {
        return ((Boolean) enabledState.getValue()).booleanValue();
    }

    private final void setEnabledState(boolean z) {
        enabledState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getPresetState() {
        return (String) presetState.getValue();
    }

    private final void setPresetState(String str) {
        presetState.setValue(str);
    }

    private final List<Float> getGainsState() {
        return (List) gainsState.getValue();
    }

    private final void setGainsState(List<Float> list) {
        gainsState.setValue(list);
    }

    public final boolean getEnabled() {
        return getEnabledState();
    }

    public final String getPresetId() {
        return getPresetState();
    }

    public final List<Float> getGains() {
        return getGainsState();
    }

    public final void init(Context ctx) {
        Object next;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (prefs != null) {
            return;
        }
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("midioke_equalizer", 0);
        prefs = sharedPreferences;
        setEnabledState(sharedPreferences.getBoolean("enabled", true));
        String string = sharedPreferences.getString("preset", DEFAULT_ID);
        if (string == null) {
            string = DEFAULT_ID;
        }
        String string2 = sharedPreferences.getString("gains", "");
        List listSplit$default = StringsKt.split$default((CharSequence) (string2 != null ? string2 : ""), new String[]{AnsiRenderer.CODE_LIST_SEPARATOR}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Float floatOrNull = StringsKt.toFloatOrNull(StringsKt.trim((CharSequence) it.next()).toString());
            if (floatOrNull != null) {
                arrayList.add(floatOrNull);
            }
        }
        ArrayList arrayList2 = arrayList;
        Iterator<T> it2 = PRESETS.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((Preset) next).getId(), string));
        Preset preset = (Preset) next;
        if (preset != null) {
            setPresetState(preset.getId());
            setGainsState(preset.getGains());
        } else if (Intrinsics.areEqual(string, "custom") && arrayList2.size() == 10) {
            setPresetState("custom");
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(Float.valueOf(RangesKt.coerceIn(((Number) it3.next()).floatValue(), -12.0f, 12.0f)));
            }
            setGainsState(arrayList4);
        } else {
            setPresetState(DEFAULT_ID);
            setGainsState(DEFAULT_GAINS);
        }
        publish(false);
    }

    public final void setEnabled(boolean on) {
        setEnabledState(on);
        publish(true);
    }

    public final void selectPreset(String id) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = PRESETS.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Preset) next).getId(), id));
        Preset preset = (Preset) next;
        if (preset == null) {
            return;
        }
        setPresetState(preset.getId());
        setGainsState(preset.getGains());
        publish(true);
    }

    public final void setBand(int index, float db) {
        if (index < 0 || index >= 10) {
            return;
        }
        List<Float> mutableList = CollectionsKt.toMutableList((Collection) getGainsState());
        mutableList.set(index, Float.valueOf(RangesKt.coerceIn(db, -12.0f, 12.0f)));
        setGainsState(mutableList);
        setPresetState("custom");
        publish(true);
    }

    public final void reset() {
        setPresetState(DEFAULT_ID);
        setGainsState(DEFAULT_GAINS);
        setEnabledState(true);
        publish(true);
    }

    private final void publish(boolean save) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        params = new Params(getEnabledState(), CollectionsKt.toFloatArray(getGainsState()));
        if (!save || (sharedPreferences = prefs) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutBoolean = editorEdit.putBoolean("enabled", getEnabledState())) == null || (editorPutString = editorPutBoolean.putString("preset", getPresetState())) == null || (editorPutString2 = editorPutString.putString("gains", CollectionsKt.joinToString$default(getGainsState(), AnsiRenderer.CODE_LIST_SEPARATOR, null, null, 0, null, null, 62, null))) == null) {
            return;
        }
        editorPutString2.apply();
    }

    public final int getSampleRate() {
        return sampleRate;
    }

    public final void setSampleRate(int i) {
        sampleRate = i;
    }

    private final void rebuild(Params p, int rate) {
        double d;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7 = rate;
        int i = 0;
        float f = 0.0f;
        int i2 = 0;
        while (i < 10) {
            float f2 = p.getGains()[i];
            double d8 = FREQS[i];
            if (Math.abs(f2) < 0.05f || d8 > 0.45d * d7) {
                d7 = d7;
                i = i;
                f = f;
                i2 = i2;
            } else {
                double dPow = Math.pow(10.0d, ((double) f2) / 40.0d);
                double d9 = (d8 * 6.283185307179586d) / d7;
                double dCos = Math.cos(d9);
                double dSin = Math.sin(d9);
                if (i == 0) {
                    double dSqrt = Math.sqrt(dPow) * 2.0d * (dSin / 2.0d) * Math.sqrt(2.0d);
                    double d10 = 1;
                    double d11 = dPow + d10;
                    double d12 = dPow - d10;
                    double d13 = d12 * dCos;
                    double d14 = d11 - d13;
                    d = (d14 + dSqrt) * dPow;
                    double d15 = dCos * d11;
                    double d16 = ((double) 2) * dPow * (d12 - d15);
                    double d17 = d11 + d13;
                    d2 = ((double) (-2)) * (d12 + d15);
                    d3 = dPow * (d14 - dSqrt);
                    d4 = d17 + dSqrt;
                    d5 = d17 - dSqrt;
                    d6 = d16;
                } else if (i != 9) {
                    double d18 = dSin / 2.4d;
                    double d19 = 1;
                    double d20 = d18 * dPow;
                    double d21 = d19 + d20;
                    d6 = ((double) (-2)) * dCos;
                    d3 = d19 - d20;
                    double d22 = d18 / dPow;
                    d4 = d19 + d22;
                    d5 = d19 - d22;
                    d = d21;
                    d2 = d6;
                } else {
                    double dSqrt2 = Math.sqrt(dPow) * 2.0d * (dSin / 2.0d) * Math.sqrt(2.0d);
                    double d23 = 1;
                    double d24 = dPow + d23;
                    double d25 = dPow - d23;
                    double d26 = d25 * dCos;
                    double d27 = d24 + d26;
                    double d28 = (d27 + dSqrt2) * dPow;
                    double d29 = dCos * d24;
                    double d30 = ((double) (-2)) * dPow * (d25 + d29);
                    double d31 = d24 - d26;
                    double d32 = d31 + dSqrt2;
                    double d33 = ((double) 2) * (d25 - d29);
                    d5 = d31 - dSqrt2;
                    d3 = dPow * (d27 - dSqrt2);
                    d4 = d32;
                    d6 = d30;
                    d = d28;
                    d2 = d33;
                }
                b0[i] = d / d4;
                b1[i] = d6 / d4;
                b2[i] = d3 / d4;
                a1[i] = d2 / d4;
                a2[i] = d5 / d4;
                i2++;
                act[i2] = i;
                f = f2 > f ? f2 : f;
            }
            i++;
            d7 = d7;
        }
        nAct = i2;
        pre = Math.pow(10.0d, (-(((double) f) * 0.75d)) / 20.0d);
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
        if (i2 == 0) {
            return;
        }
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
