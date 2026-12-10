package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import org.fusesource.jansi.AnsiRenderer;

/* JADX INFO: compiled from: Mixer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0002\b&\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010P\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\bJ\u000e\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020cJ\u000e\u0010d\u001a\u00020a2\u0006\u0010e\u001a\u00020\u0005J\u000e\u0010f\u001a\u00020a2\u0006\u0010e\u001a\u00020\u0005J\u000e\u0010g\u001a\u00020a2\u0006\u0010e\u001a\u00020\u0005J\u000e\u0010h\u001a\u00020a2\u0006\u0010i\u001a\u00020%J\u0016\u0010j\u001a\u00020a2\u0006\u0010Q\u001a\u00020\b2\u0006\u0010e\u001a\u00020\u0005J\u0006\u0010k\u001a\u00020aJ\u0006\u0010l\u001a\u00020aJ\u0010\u0010m\u001a\u00020a2\u0006\u0010n\u001a\u00020%H\u0002J\u000e\u0010o\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020\bJ\u000e\u0010p\u001a\u00020a2\u0006\u0010q\u001a\u000203J\u000e\u0010r\u001a\u00020a2\u0006\u0010P\u001a\u00020\bJ\u000e\u0010s\u001a\u00020\u00052\u0006\u0010Q\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR+\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u0018\"\u0004\b\u001f\u0010\u001aR+\u0010!\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR+\u0010&\u001a\u00020%2\u0006\u0010\u0015\u001a\u00020%8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R+\u0010-\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00118B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u00104\u001a\u0002032\u0006\u0010\u0015\u001a\u0002038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010,\u001a\u0004\b5\u00106\"\u0004\b7\u00108R+\u0010;\u001a\u00020:2\u0006\u0010\u0015\u001a\u00020:8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b@\u0010,\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R+\u0010A\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0011\u0010H\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bI\u0010\u0018R\u0011\u0010J\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bK\u0010\u0018R\u0011\u0010L\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bM\u0010\u0018R\u0011\u0010N\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\bO\u0010(R\u0011\u0010R\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bS\u0010CR\u0011\u0010T\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\bU\u0010(R\u0011\u0010V\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\bW\u0010(R\u000e\u0010X\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006t"}, m440d2 = {"Lcom/midioke/app/audio/Mixer;", "", "<init>", "()V", "DEFAULT", "", "MAX", "CHANNELS", "", "ACC", "BASS", "DRUMS", "FAMILY", "", "", "[Ljava/lang/String;", "FAMILY_GAIN", "", "DRUM_GAIN", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "bassState", "getBassState", "()F", "setBassState", "(F)V", "bassState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "drumsState", "getDrumsState", "setDrumsState", "drumsState$delegate", "accState", "getAccState", "setAccState", "accState$delegate", "", "enhanceState", "getEnhanceState", "()Z", "setEnhanceState", "(Z)V", "enhanceState$delegate", "Landroidx/compose/runtime/MutableState;", "chanState", "getChanState", "()[F", "setChanState", "([F)V", "chanState$delegate", "", "programsState", "getProgramsState", "()[I", "setProgramsState", "([I)V", "programsState$delegate", "", "usedState", "getUsedState", "()[Z", "setUsedState", "([Z)V", "usedState$delegate", "guideState", "getGuideState", "()I", "setGuideState", "(I)V", "guideState$delegate", "Landroidx/compose/runtime/MutableIntState;", "bass", "getBass", "drums", "getDrums", "accompaniment", "getAccompaniment", "enhance", "getEnhance", "channel", "ch", "guideChannel", "getGuideChannel", "modified", "getModified", "channelsModified", "getChannelsModified", "fBass", "fDrums", "fAcc", "fEnhance", "fChan", "autoGain", "baseRole", "guide", "init", "", "ctx", "Landroid/content/Context;", "setBass", "v", "setDrums", "setAccompaniment", "setEnhance", DebugKt.DEBUG_PROPERTY_VALUE_ON, "setChannel", "reset", "resetChannels", "publish", "save", "channelLabel", "analyze", "eventData", "setGuide", "factor", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class Mixer {
    public static final int $stable;
    private static final int ACC = 0;
    private static final int BASS = 1;
    public static final int CHANNELS = 16;
    public static final float DEFAULT = 1.0f;
    private static final int DRUMS = 2;
    public static final float MAX = 1.5f;
    private static volatile float[] autoGain;
    private static final int[] baseRole;

    /* JADX INFO: renamed from: chanState$delegate, reason: from kotlin metadata */
    private static final MutableState chanState;
    private static volatile float fAcc;
    private static volatile float fBass;
    private static volatile float[] fChan;
    private static volatile float fDrums;
    private static volatile boolean fEnhance;
    private static volatile int guide;

    /* JADX INFO: renamed from: guideState$delegate, reason: from kotlin metadata */
    private static final MutableIntState guideState;
    private static SharedPreferences prefs;

    /* JADX INFO: renamed from: programsState$delegate, reason: from kotlin metadata */
    private static final MutableState programsState;

    /* JADX INFO: renamed from: usedState$delegate, reason: from kotlin metadata */
    private static final MutableState usedState;
    public static final Mixer INSTANCE = new Mixer();
    private static final String[] FAMILY = {"Piano", "Chromatic percussion", "Organ", "Guitar", "Bass", "Strings", "Ensemble", "Brass", "Reed", "Pipe", "Synth lead", "Synth pad", "Synth effects", "Ethnic", "Percussive", "Sound effects"};
    private static final float DRUM_GAIN = 0.95f;
    private static final float[] FAMILY_GAIN = {1.0f, 0.85f, 0.85f, DRUM_GAIN, 1.05f, 0.85f, 0.8f, 0.85f, 0.9f, 0.9f, 0.85f, 0.75f, 0.6f, 0.85f, 0.8f, 0.5f};

    /* JADX INFO: renamed from: bassState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState bassState = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);

    /* JADX INFO: renamed from: drumsState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState drumsState = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);

    /* JADX INFO: renamed from: accState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState accState = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);

    /* JADX INFO: renamed from: enhanceState$delegate, reason: from kotlin metadata */
    private static final MutableState enhanceState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);

    private Mixer() {
    }

    static {
        float[] fArr = new float[16];
        for (int i = 0; i < 16; i++) {
            fArr[i] = 1.0f;
        }
        chanState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(fArr, null, 2, null);
        int[] iArr = new int[16];
        for (int i2 = 0; i2 < 16; i2++) {
            iArr[i2] = -2;
        }
        programsState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(iArr, null, 2, null);
        usedState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new boolean[16], null, 2, null);
        guideState = SnapshotIntStateKt.mutableIntStateOf(-1);
        fBass = 1.0f;
        fDrums = 1.0f;
        fAcc = 1.0f;
        fEnhance = true;
        float[] fArr2 = new float[16];
        for (int i3 = 0; i3 < 16; i3++) {
            fArr2[i3] = 1.0f;
        }
        fChan = fArr2;
        float[] fArr3 = new float[16];
        for (int i4 = 0; i4 < 16; i4++) {
            fArr3[i4] = 1.0f;
        }
        autoGain = fArr3;
        baseRole = new int[16];
        guide = -1;
        $stable = 8;
    }

    private final float getBassState() {
        return bassState.getFloatValue();
    }

    private final void setBassState(float f) {
        bassState.setFloatValue(f);
    }

    private final float getDrumsState() {
        return drumsState.getFloatValue();
    }

    private final void setDrumsState(float f) {
        drumsState.setFloatValue(f);
    }

    private final float getAccState() {
        return accState.getFloatValue();
    }

    private final void setAccState(float f) {
        accState.setFloatValue(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getEnhanceState() {
        return ((Boolean) enhanceState.getValue()).booleanValue();
    }

    private final void setEnhanceState(boolean z) {
        enhanceState.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final float[] getChanState() {
        return (float[]) chanState.getValue();
    }

    private final void setChanState(float[] fArr) {
        chanState.setValue(fArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int[] getProgramsState() {
        return (int[]) programsState.getValue();
    }

    private final void setProgramsState(int[] iArr) {
        programsState.setValue(iArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean[] getUsedState() {
        return (boolean[]) usedState.getValue();
    }

    private final void setUsedState(boolean[] zArr) {
        usedState.setValue(zArr);
    }

    private final int getGuideState() {
        return guideState.getIntValue();
    }

    private final void setGuideState(int i) {
        guideState.setIntValue(i);
    }

    public final float getBass() {
        return getBassState();
    }

    public final float getDrums() {
        return getDrumsState();
    }

    public final float getAccompaniment() {
        return getAccState();
    }

    public final boolean getEnhance() {
        return getEnhanceState();
    }

    public final float channel(int ch) {
        if (ch < 0 || ch >= 16) {
            return 1.0f;
        }
        return getChanState()[ch];
    }

    public final int getGuideChannel() {
        return getGuideState();
    }

    public final boolean getModified() {
        return (getBassState() == 1.0f && getDrumsState() == 1.0f && getAccState() == 1.0f) ? false : true;
    }

    public final boolean getChannelsModified() {
        if (!getEnhanceState()) {
            return true;
        }
        for (float f : getChanState()) {
            if (!(f == 1.0f)) {
                return true;
            }
        }
        return false;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (prefs != null) {
            return;
        }
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("midioke_mixer", 0);
        prefs = sharedPreferences;
        setBassState(RangesKt.coerceIn(sharedPreferences.getFloat("bass", 1.0f), 0.0f, 1.5f));
        setDrumsState(RangesKt.coerceIn(sharedPreferences.getFloat("drums", 1.0f), 0.0f, 1.5f));
        setAccState(RangesKt.coerceIn(sharedPreferences.getFloat("acc", 1.0f), 0.0f, 1.5f));
        setEnhanceState(sharedPreferences.getBoolean("enhance", true));
        String string = sharedPreferences.getString("chan", "");
        List listSplit$default = StringsKt.split$default((CharSequence) (string != null ? string : ""), new String[]{AnsiRenderer.CODE_LIST_SEPARATOR}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Float floatOrNull = StringsKt.toFloatOrNull(StringsKt.trim((CharSequence) it.next()).toString());
            if (floatOrNull != null) {
                arrayList.add(floatOrNull);
            }
        }
        ArrayList arrayList2 = arrayList;
        float[] fArr = new float[16];
        for (int i = 0; i < 16; i++) {
            Float f = (Float) CollectionsKt.getOrNull(arrayList2, i);
            fArr[i] = f != null ? RangesKt.coerceIn(f.floatValue(), 0.0f, 1.5f) : 1.0f;
        }
        setChanState(fArr);
        publish(false);
    }

    public final void setBass(float v) {
        setBassState(RangesKt.coerceIn(v, 0.0f, 1.5f));
        publish(true);
    }

    public final void setDrums(float v) {
        setDrumsState(RangesKt.coerceIn(v, 0.0f, 1.5f));
        publish(true);
    }

    public final void setAccompaniment(float v) {
        setAccState(RangesKt.coerceIn(v, 0.0f, 1.5f));
        publish(true);
    }

    public final void setEnhance(boolean on) {
        setEnhanceState(on);
        publish(true);
    }

    public final void setChannel(int ch, float v) {
        if (ch < 0 || ch >= 16) {
            return;
        }
        float[] chanState2 = getChanState();
        float[] fArrCopyOf = Arrays.copyOf(chanState2, chanState2.length);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        fArrCopyOf[ch] = RangesKt.coerceIn(v, 0.0f, 1.5f);
        setChanState(fArrCopyOf);
        publish(true);
    }

    public final void reset() {
        setBassState(1.0f);
        setDrumsState(1.0f);
        setAccState(1.0f);
        publish(true);
    }

    public final void resetChannels() {
        setEnhanceState(true);
        float[] fArr = new float[16];
        for (int i = 0; i < 16; i++) {
            fArr[i] = 1.0f;
        }
        setChanState(fArr);
        publish(true);
    }

    private final void publish(boolean save) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutFloat;
        SharedPreferences.Editor editorPutFloat2;
        SharedPreferences.Editor editorPutFloat3;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorPutString;
        fBass = getBassState();
        fDrums = getDrumsState();
        fAcc = getAccState();
        fEnhance = getEnhanceState();
        float[] chanState2 = getChanState();
        float[] fArrCopyOf = Arrays.copyOf(chanState2, chanState2.length);
        Intrinsics.checkNotNullExpressionValue(fArrCopyOf, "copyOf(...)");
        fChan = fArrCopyOf;
        if (save) {
            SharedPreferences sharedPreferences = prefs;
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutFloat = editorEdit.putFloat("bass", getBassState())) != null && (editorPutFloat2 = editorPutFloat.putFloat("drums", getDrumsState())) != null && (editorPutFloat3 = editorPutFloat2.putFloat("acc", getAccState())) != null && (editorPutBoolean = editorPutFloat3.putBoolean("enhance", getEnhanceState())) != null && (editorPutString = editorPutBoolean.putString("chan", ArraysKt.joinToString$default(getChanState(), (CharSequence) AnsiRenderer.CODE_LIST_SEPARATOR, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null))) != null) {
                editorPutString.apply();
            }
            NativeSynth.INSTANCE.applyMixer();
        }
    }

    public final String channelLabel(int ch) {
        String str = "";
        if (ch < 0 || ch >= 16) {
            return "";
        }
        int i = getProgramsState()[ch];
        if (i != -2) {
            if (ch == 9) {
                str = "Drums";
            } else if (i < 0) {
                str = FAMILY[0];
            } else {
                str = FAMILY[RangesKt.coerceIn(i / 8, 0, 15)];
            }
        }
        StringBuilder sb = new StringBuilder("Ch " + (ch + 1));
        if (str.length() > 0) {
            sb.append(" · ").append(str);
        }
        if (getProgramsState()[ch] != -2 && !getUsedState()[ch]) {
            sb.append(" · not used");
        }
        if (ch == getGuideState()) {
            sb.append(" · melody");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void analyze(int[] eventData) {
        int i;
        float f;
        int i2;
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        int[] iArr = new int[16];
        for (int i3 = 0; i3 < 16; i3++) {
            iArr[i3] = -1;
        }
        boolean[] zArr = new boolean[16];
        for (int i4 : eventData) {
            int i5 = i4 >>> 24;
            int i6 = 15 & (i4 >> 16);
            if (i5 != 9) {
                if (i5 == 12 && iArr[i6] < 0) {
                    iArr[i6] = (i4 >> 8) & WorkQueueKt.MASK;
                }
            } else {
                zArr[i6] = true;
            }
        }
        float[] fArr = new float[16];
        for (int i7 = 0; i7 < 16; i7++) {
            fArr[i7] = 1.0f;
        }
        for (int i8 = 0; i8 < 16; i8++) {
            int[] iArr2 = baseRole;
            if (i8 == 9) {
                i = 2;
            } else {
                int i9 = iArr[i8];
                i = (32 > i9 || i9 >= 40) ? 0 : 1;
            }
            iArr2[i8] = i;
            if (i8 == 9) {
                f = DRUM_GAIN;
            } else if (i8 != 10 || 40 > (i2 = iArr[i8]) || i2 >= 48) {
                int i10 = iArr[i8];
                f = i10 < 0 ? 1.0f : FAMILY_GAIN[RangesKt.coerceIn(i10 / 8, 0, 15)];
            } else {
                f = 0.25f;
            }
            fArr[i8] = f;
        }
        autoGain = fArr;
        setProgramsState(iArr);
        setUsedState(zArr);
    }

    public final void setGuide(int channel) {
        if (channel < 0 || channel >= 16) {
            channel = -1;
        }
        guide = channel;
        setGuideState(guide);
    }

    public final float factor(int ch) {
        float f;
        if (ch < 0 || ch >= 16 || ch == guide) {
            return 1.0f;
        }
        int i = baseRole[ch];
        if (i == 1) {
            f = fBass;
        } else if (i == 2) {
            f = fDrums;
        } else {
            f = fAcc;
        }
        return f * fChan[ch] * (fEnhance ? autoGain[ch] : 1.0f);
    }
}
