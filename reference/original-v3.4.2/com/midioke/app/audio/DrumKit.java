package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: DrumKit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u00011B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*J\u000e\u0010+\u001a\u00020(2\u0006\u0010\u000e\u001a\u00020\u0005J\u000e\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\u0007J\u0006\u0010.\u001a\u00020(J\u0010\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00078B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001bR\u0011\u0010#\u001a\u00020$8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u00062"}, m440d2 = {"Lcom/midioke/app/audio/DrumKit;", "", "<init>", "()V", "DEFAULT_PROGRAM", "", "DEFAULT_RICHNESS", "", "KITS", "", "Lcom/midioke/app/audio/DrumKit$Kit;", "getKITS", "()Ljava/util/List;", "kitOf", "program", "prefs", "Landroid/content/SharedPreferences;", "<set-?>", "programState", "getProgramState", "()I", "setProgramState", "(I)V", "programState$delegate", "Landroidx/compose/runtime/MutableIntState;", "richnessState", "getRichnessState", "()F", "setRichnessState", "(F)V", "richnessState$delegate", "Landroidx/compose/runtime/MutableFloatState;", "getProgram", "richness", "getRichness", "modified", "", "getModified", "()Z", "init", "", "ctx", "Landroid/content/Context;", "select", "setRichness", "v", "reset", "publish", "save", "Kit", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class DrumKit {
    public static final int DEFAULT_PROGRAM = 8;
    public static final float DEFAULT_RICHNESS = 0.6f;
    private static SharedPreferences prefs;
    public static final DrumKit INSTANCE = new DrumKit();
    private static final List<Kit> KITS = CollectionsKt.listOf((Object[]) new Kit[]{new Kit(8, "Room", "A live room: the same kit with a bigger, airier, more natural space around it."), new Kit(0, "Standard", "The default General MIDI kit. Balanced and natural, right for almost every song."), new Kit(16, "Power", "Big, punchy rock drums with a heavy kick and a loud, fat snare."), new Kit(24, "Electronic", "Synthetic drum-machine sounds: tight electronic kick, snare and hats."), new Kit(25, "TR-808", "The classic Roland 808: deep boomy kick, snappy clap and snare, ticky hats."), new Kit(32, "Jazz", "Soft, warm acoustic kit with a mellow kick and a woody snare."), new Kit(40, "Brush", "Brushes instead of sticks: gentle swishes for ballads and slow songs."), new Kit(48, "Orchestra", "Concert percussion: timpani, orchestral cymbals and bass drum."), new Kit(56, "Sound FX", "Sound effects instead of drums. A fun special kit, not for normal songs.")});

    /* JADX INFO: renamed from: programState$delegate, reason: from kotlin metadata */
    private static final MutableIntState programState = SnapshotIntStateKt.mutableIntStateOf(8);

    /* JADX INFO: renamed from: richnessState$delegate, reason: from kotlin metadata */
    private static final MutableFloatState richnessState = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.6f);
    public static final int $stable = 8;

    private DrumKit() {
    }

    /* JADX INFO: compiled from: DrumKit.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, m440d2 = {"Lcom/midioke/app/audio/DrumKit$Kit;", "", "program", "", "label", "", "description", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getProgram", "()I", "getLabel", "()Ljava/lang/String;", "getDescription", "number", "getNumber", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    public static final class Kit {
        public static final int $stable = 0;
        private final String description;
        private final String label;
        private final int program;

        public Kit(int i, String label, String description) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(description, "description");
            this.program = i;
            this.label = label;
            this.description = description;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getProgram() {
            return this.program;
        }

        public final int getNumber() {
            return this.program + 1;
        }
    }

    public final List<Kit> getKITS() {
        return KITS;
    }

    public final Kit kitOf(int program) {
        Object next;
        Iterator<T> it = KITS.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Kit) next).getProgram() != program);
        Kit kit = (Kit) next;
        return kit == null ? (Kit) CollectionsKt.first((List) KITS) : kit;
    }

    private final int getProgramState() {
        return programState.getIntValue();
    }

    private final void setProgramState(int i) {
        programState.setIntValue(i);
    }

    private final float getRichnessState() {
        return richnessState.getFloatValue();
    }

    private final void setRichnessState(float f) {
        richnessState.setFloatValue(f);
    }

    public final int getProgram() {
        return getProgramState();
    }

    public final float getRichness() {
        return getRichnessState();
    }

    public final boolean getModified() {
        return getProgramState() != 8 || Math.abs(getRichnessState() - 0.6f) > 5.0E-4f;
    }

    public final void init(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (prefs != null) {
            return;
        }
        SharedPreferences sharedPreferences = ctx.getApplicationContext().getSharedPreferences("midioke_drumkit", 0);
        prefs = sharedPreferences;
        int i = 8;
        int i2 = sharedPreferences.getInt("program", 8);
        List<Kit> list = KITS;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Kit) it.next()).getProgram() == i2) {
                    i = i2;
                    break;
                }
            }
        }
        setProgramState(i);
        setRichnessState(RangesKt.coerceIn(sharedPreferences.getFloat("richness", 0.6f), 0.0f, 1.0f));
        publish(false);
    }

    public final void select(int program) {
        List<Kit> list = KITS;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Kit) it.next()).getProgram() == program) {
                setProgramState(program);
                publish(true);
                return;
            }
        }
    }

    public final void setRichness(float v) {
        setRichnessState(RangesKt.coerceIn(v, 0.0f, 1.0f));
        publish(true);
    }

    public final void reset() {
        setProgramState(8);
        setRichnessState(0.6f);
        publish(true);
    }

    private final void publish(boolean save) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        SharedPreferences.Editor editorPutFloat;
        try {
            NativeSynth.INSTANCE.setDrumKit(getProgramState());
            NativeSynth.INSTANCE.setDrumRichness(getRichnessState());
        } catch (Throwable unused) {
        }
        if (!save || (sharedPreferences = prefs) == null || (editorEdit = sharedPreferences.edit()) == null || (editorPutInt = editorEdit.putInt("program", getProgramState())) == null || (editorPutFloat = editorPutInt.putFloat("richness", getRichnessState())) == null) {
            return;
        }
        editorPutFloat.apply();
    }
}
