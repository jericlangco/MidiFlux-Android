package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: SmartRhythm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u000e\u0010)\u001a\u00020&2\u0006\u0010\u001d\u001a\u00020\u0007J\u000e\u0010*\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010+\u001a\u00020&J\b\u0010,\u001a\u00020&H\u0002J2\u0010-\u001a\u0002H.\"\u0010\b\u0000\u0010.\u0018\u0001*\b\u0012\u0004\u0012\u0002H.0/2\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u0002H.H\u0082\b¢\u0006\u0002\u00103R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000f8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\nR\u0011\u0010\u001f\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b \u0010\u0012R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u00064"}, m440d2 = {"Lcom/midioke/app/audio/SmartRhythm;", "", "<init>", "()V", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "Lcom/midioke/app/audio/SmartRhythmGenre;", "genreState", "getGenreState", "()Lcom/midioke/app/audio/SmartRhythmGenre;", "setGenreState", "(Lcom/midioke/app/audio/SmartRhythmGenre;)V", "genreState$delegate", "Landroidx/compose/runtime/MutableState;", "Lcom/midioke/app/audio/SmartRhythmStrategy;", "strategyState", "getStrategyState", "()Lcom/midioke/app/audio/SmartRhythmStrategy;", "setStrategyState", "(Lcom/midioke/app/audio/SmartRhythmStrategy;)V", "strategyState$delegate", "_revision", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "revision", "Lkotlinx/coroutines/flow/StateFlow;", "getRevision", "()Lkotlinx/coroutines/flow/StateFlow;", "genre", "getGenre", "strategy", "getStrategy", "modified", "", "getModified", "()Z", "init", "", "context", "Landroid/content/Context;", "selectGenre", "selectStrategy", "reset", "save", "enumValueOrDefault", ExifInterface.GPS_DIRECTION_TRUE, "", "value", "", "fallback", "(Ljava/lang/String;Ljava/lang/Enum;)Ljava/lang/Enum;", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class SmartRhythm {
    public static final int $stable;
    private static final MutableStateFlow<Long> _revision;
    private static SharedPreferences prefs;
    private static final StateFlow<Long> revision;
    public static final SmartRhythm INSTANCE = new SmartRhythm();

    /* JADX INFO: renamed from: genreState$delegate, reason: from kotlin metadata */
    private static final MutableState genreState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SmartRhythmGenre.ORIGINAL, null, 2, null);

    /* JADX INFO: renamed from: strategyState$delegate, reason: from kotlin metadata */
    private static final MutableState strategyState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SmartRhythmStrategy.HYBRID, null, 2, null);

    private SmartRhythm() {
    }

    static {
        MutableStateFlow<Long> MutableStateFlow = StateFlowKt.MutableStateFlow(0L);
        _revision = MutableStateFlow;
        revision = FlowKt.asStateFlow(MutableStateFlow);
        $stable = 8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final SmartRhythmGenre getGenreState() {
        return (SmartRhythmGenre) genreState.getValue();
    }

    private final void setGenreState(SmartRhythmGenre smartRhythmGenre) {
        genreState.setValue(smartRhythmGenre);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final SmartRhythmStrategy getStrategyState() {
        return (SmartRhythmStrategy) strategyState.getValue();
    }

    private final void setStrategyState(SmartRhythmStrategy smartRhythmStrategy) {
        strategyState.setValue(smartRhythmStrategy);
    }

    public final StateFlow<Long> getRevision() {
        return revision;
    }

    public final SmartRhythmGenre getGenre() {
        return getGenreState();
    }

    public final SmartRhythmStrategy getStrategy() {
        return getStrategyState();
    }

    public final boolean getModified() {
        return (getGenreState() == SmartRhythmGenre.ORIGINAL && getStrategyState() == SmartRhythmStrategy.HYBRID) ? false : true;
    }

    public final void init(Context context) {
        SmartRhythmGenre smartRhythmGenre;
        Intrinsics.checkNotNullParameter(context, "context");
        if (prefs != null) {
            return;
        }
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("midioke_smart_rhythm", 0);
        prefs = sharedPreferences;
        SmartRhythmStrategy smartRhythmStrategy = null;
        String string = sharedPreferences.getString("genre", null);
        SmartRhythmGenre smartRhythmGenre2 = SmartRhythmGenre.ORIGINAL;
        SmartRhythmGenre[] smartRhythmGenreArrValues = SmartRhythmGenre.values();
        int length = smartRhythmGenreArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                smartRhythmGenre = null;
                break;
            }
            smartRhythmGenre = smartRhythmGenreArrValues[i];
            if (Intrinsics.areEqual(smartRhythmGenre.name(), string)) {
                break;
            } else {
                i++;
            }
        }
        SmartRhythmGenre smartRhythmGenre3 = smartRhythmGenre;
        if (smartRhythmGenre3 != null) {
            smartRhythmGenre2 = smartRhythmGenre3;
        }
        setGenreState(smartRhythmGenre2);
        String string2 = sharedPreferences.getString("strategy", null);
        SmartRhythmStrategy smartRhythmStrategy2 = SmartRhythmStrategy.HYBRID;
        for (SmartRhythmStrategy smartRhythmStrategy3 : SmartRhythmStrategy.values()) {
            if (Intrinsics.areEqual(smartRhythmStrategy3.name(), string2)) {
                smartRhythmStrategy = smartRhythmStrategy3;
                break;
            }
        }
        SmartRhythmStrategy smartRhythmStrategy4 = smartRhythmStrategy;
        if (smartRhythmStrategy4 != null) {
            smartRhythmStrategy2 = smartRhythmStrategy4;
        }
        setStrategyState(smartRhythmStrategy2);
    }

    public final void selectGenre(SmartRhythmGenre genre) {
        Intrinsics.checkNotNullParameter(genre, "genre");
        setGenreState(genre);
        save();
    }

    public final void selectStrategy(SmartRhythmStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        setStrategyState(strategy);
        save();
    }

    public final void reset() {
        setGenreState(SmartRhythmGenre.ORIGINAL);
        setStrategyState(SmartRhythmStrategy.HYBRID);
        save();
    }

    private final void save() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        SharedPreferences.Editor editorPutString2;
        SharedPreferences sharedPreferences = prefs;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutString = editorEdit.putString("genre", getGenreState().name())) != null && (editorPutString2 = editorPutString.putString("strategy", getStrategyState().name())) != null) {
            editorPutString2.apply();
        }
        MutableStateFlow<Long> mutableStateFlow = _revision;
        mutableStateFlow.setValue(Long.valueOf(mutableStateFlow.getValue().longValue() + 1));
    }

    private final /* synthetic */ <T extends Enum<T>> T enumValueOrDefault(String value, T fallback) {
        Intrinsics.reifiedOperationMarker(5, ExifInterface.GPS_DIRECTION_TRUE);
        Enum[] enumArr = new Enum[0];
        return fallback;
    }
}
