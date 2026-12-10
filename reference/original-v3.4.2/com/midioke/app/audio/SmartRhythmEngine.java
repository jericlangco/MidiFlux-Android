package com.midioke.app.audio;

import androidx.core.app.NotificationCompat;
import androidx.core.location.LocationRequestCompat;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.midioke.app.midi.ParsedSong;
import com.midioke.app.midi.TimeSignature;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: SmartRhythmEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003789B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0015H\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u0010\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J>\u0010\"\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020!0%2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020+H\u0002J0\u0010,\u001a\u0004\u0018\u00010!2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u00052\f\u0010/\u001a\b\u0012\u0004\u0012\u00020!0\u0015H\u0002J&\u00100\u001a\u00020#2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00180%2\u0006\u00101\u001a\u00020!2\u0006\u00102\u001a\u00020\u0005H\u0002J \u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0005H\u0002J\u0010\u00106\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006:"}, m440d2 = {"Lcom/midioke/app/audio/SmartRhythmEngine;", "", "<init>", "()V", "DRUM_CHANNEL", "", "KICK", "SNARE", "CLOSED_HAT", "OPEN_HAT", "TAMBOURINE", "transform", "Lkotlin/Pair;", "", "song", "Lcom/midioke/app/midi/ParsedSong;", "genre", "Lcom/midioke/app/audio/SmartRhythmGenre;", "strategy", "Lcom/midioke/app/audio/SmartRhythmStrategy;", "pairDrumHits", "", "Lcom/midioke/app/audio/SmartRhythmEngine$Hit;", "events", "Lcom/midioke/app/audio/SmartRhythmEngine$Event;", "isDrumNote", "", NotificationCompat.CATEGORY_EVENT, "isImportantAccent", "hitCategory", "key", "categoryOf", "buildPattern", "Lcom/midioke/app/audio/SmartRhythmEngine$PatternHit;", "addPatternAt", "", "output", "", "bar", "offset", "", "beatsPerBar", "time", "", "nearestTarget", "sourceTime", "category", "targets", "addGeneratedHit", "hit", "requestedDurationMs", "pack", LinkHeader.Parameters.Type, "velocity", "eventPriority", "Event", "Hit", "PatternHit", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class SmartRhythmEngine {
    public static final int $stable = 0;
    private static final int CLOSED_HAT = 42;
    private static final int DRUM_CHANNEL = 9;
    public static final SmartRhythmEngine INSTANCE = new SmartRhythmEngine();
    private static final int KICK = 36;
    private static final int OPEN_HAT = 46;
    private static final int SNARE = 38;
    private static final int TAMBOURINE = 54;

    /* JADX INFO: compiled from: SmartRhythmEngine.kt */
    @Metadata(m441k = 3, m442mv = {2, 0, 0}, m444xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SmartRhythmStrategy.values().length];
            try {
                iArr[SmartRhythmStrategy.REPLACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SmartRhythmStrategy.ADAPT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SmartRhythmStrategy.HYBRID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SmartRhythmGenre.values().length];
            try {
                iArr2[SmartRhythmGenre.ORIGINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SmartRhythmGenre.DANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SmartRhythmGenre.DISCO.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SmartRhythmGenre.HIP_HOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final int hitCategory(int key) {
        if (key == 42 || key == 44 || key == 46) {
            return 2;
        }
        if (key == 49 || key == 55 || key == 57 || key == 51 || key == 52) {
            return 3;
        }
        switch (key) {
            case 35:
            case 36:
                return 0;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
            case 38:
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
            case 40:
                return 1;
            default:
                return 4;
        }
    }

    private final int pack(int type, int key, int velocity) {
        return (type << 24) | 589824 | ((key & WorkQueueKt.MASK) << 8) | (velocity & WorkQueueKt.MASK);
    }

    private SmartRhythmEngine() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SmartRhythmEngine.kt */
    @Metadata(m439d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J'\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\tR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0012\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u001e"}, m440d2 = {"Lcom/midioke/app/audio/SmartRhythmEngine$Event;", "", "time", "", "pack", "order", "<init>", "(III)V", "getTime", "()I", "getPack", "getOrder", LinkHeader.Parameters.Type, "getType", "channel", "getChannel", "key", "getKey", "velocity", "getVelocity", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    static final /* data */ class Event {
        private final int order;
        private final int pack;
        private final int time;

        public static /* synthetic */ Event copy$default(Event event, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = event.time;
            }
            if ((i4 & 2) != 0) {
                i2 = event.pack;
            }
            if ((i4 & 4) != 0) {
                i3 = event.order;
            }
            return event.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTime() {
            return this.time;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getPack() {
            return this.pack;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getOrder() {
            return this.order;
        }

        public final Event copy(int time, int pack, int order) {
            return new Event(time, pack, order);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            return this.time == event.time && this.pack == event.pack && this.order == event.order;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.time) * 31) + Integer.hashCode(this.pack)) * 31) + Integer.hashCode(this.order);
        }

        public String toString() {
            return "Event(time=" + this.time + ", pack=" + this.pack + ", order=" + this.order + ")";
        }

        public Event(int i, int i2, int i3) {
            this.time = i;
            this.pack = i2;
            this.order = i3;
        }

        public final int getOrder() {
            return this.order;
        }

        public final int getPack() {
            return this.pack;
        }

        public final int getTime() {
            return this.time;
        }

        public final int getType() {
            return this.pack >>> 24;
        }

        public final int getChannel() {
            return (this.pack >>> 16) & 255;
        }

        public final int getKey() {
            return (this.pack >>> 8) & WorkQueueKt.MASK;
        }

        public final int getVelocity() {
            return this.pack & WorkQueueKt.MASK;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SmartRhythmEngine.kt */
    @Metadata(m439d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m440d2 = {"Lcom/midioke/app/audio/SmartRhythmEngine$Hit;", "", DebugKt.DEBUG_PROPERTY_VALUE_ON, "Lcom/midioke/app/audio/SmartRhythmEngine$Event;", DebugKt.DEBUG_PROPERTY_VALUE_OFF, "<init>", "(Lcom/midioke/app/audio/SmartRhythmEngine$Event;Lcom/midioke/app/audio/SmartRhythmEngine$Event;)V", "getOn", "()Lcom/midioke/app/audio/SmartRhythmEngine$Event;", "getOff", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    static final /* data */ class Hit {
        private final Event off;
        private final Event on;

        public static /* synthetic */ Hit copy$default(Hit hit, Event event, Event event2, int i, Object obj) {
            if ((i & 1) != 0) {
                event = hit.on;
            }
            if ((i & 2) != 0) {
                event2 = hit.off;
            }
            return hit.copy(event, event2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Event getOn() {
            return this.on;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Event getOff() {
            return this.off;
        }

        public final Hit copy(Event on, Event off) {
            Intrinsics.checkNotNullParameter(on, "on");
            return new Hit(on, off);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hit)) {
                return false;
            }
            Hit hit = (Hit) other;
            return Intrinsics.areEqual(this.on, hit.on) && Intrinsics.areEqual(this.off, hit.off);
        }

        public int hashCode() {
            int iHashCode = this.on.hashCode() * 31;
            Event event = this.off;
            return iHashCode + (event == null ? 0 : event.hashCode());
        }

        public String toString() {
            return "Hit(on=" + this.on + ", off=" + this.off + ")";
        }

        public Hit(Event on, Event event) {
            Intrinsics.checkNotNullParameter(on, "on");
            this.on = on;
            this.off = event;
        }

        public final Event getOff() {
            return this.off;
        }

        public final Event getOn() {
            return this.on;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SmartRhythmEngine.kt */
    @Metadata(m439d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u0018"}, m440d2 = {"Lcom/midioke/app/audio/SmartRhythmEngine$PatternHit;", "", "time", "", "key", "velocity", "<init>", "(III)V", "getTime", "()I", "getKey", "getVelocity", "category", "getCategory", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    static final /* data */ class PatternHit {
        private final int key;
        private final int time;
        private final int velocity;

        public static /* synthetic */ PatternHit copy$default(PatternHit patternHit, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = patternHit.time;
            }
            if ((i4 & 2) != 0) {
                i2 = patternHit.key;
            }
            if ((i4 & 4) != 0) {
                i3 = patternHit.velocity;
            }
            return patternHit.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTime() {
            return this.time;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getVelocity() {
            return this.velocity;
        }

        public final PatternHit copy(int time, int key, int velocity) {
            return new PatternHit(time, key, velocity);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PatternHit)) {
                return false;
            }
            PatternHit patternHit = (PatternHit) other;
            return this.time == patternHit.time && this.key == patternHit.key && this.velocity == patternHit.velocity;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.time) * 31) + Integer.hashCode(this.key)) * 31) + Integer.hashCode(this.velocity);
        }

        public String toString() {
            return "PatternHit(time=" + this.time + ", key=" + this.key + ", velocity=" + this.velocity + ")";
        }

        public PatternHit(int i, int i2, int i3) {
            this.time = i;
            this.key = i2;
            this.velocity = i3;
        }

        public final int getKey() {
            return this.key;
        }

        public final int getTime() {
            return this.time;
        }

        public final int getVelocity() {
            return this.velocity;
        }

        public final int getCategory() {
            return SmartRhythmEngine.INSTANCE.categoryOf(this.key);
        }
    }

    public final Pair<int[], int[]> transform(ParsedSong song, SmartRhythmGenre genre, SmartRhythmStrategy strategy) {
        Intrinsics.checkNotNullParameter(song, "song");
        Intrinsics.checkNotNullParameter(genre, "genre");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (genre == SmartRhythmGenre.ORIGINAL || song.getEventData().length == 0) {
            return TuplesKt.m447to(song.getEventTimes(), song.getEventData());
        }
        IntRange indices = ArraysKt.getIndices(song.getEventData());
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(indices, 10));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            arrayList.add(new Event(song.getEventTimes()[iNextInt], song.getEventData()[iNextInt], iNextInt));
        }
        ArrayList arrayList2 = arrayList;
        List<Hit> listPairDrumHits = pairDrumHits(arrayList2);
        List<PatternHit> listBuildPattern = buildPattern(song, genre);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!isDrumNote((Event) obj)) {
                arrayList3.add(obj);
            }
        }
        ArrayList arrayList4 = new ArrayList(arrayList2.size() + (listBuildPattern.size() * 2));
        arrayList4.addAll(arrayList3);
        int i = WhenMappings.$EnumSwitchMapping$0[strategy.ordinal()];
        if (i == 1) {
            Iterator<T> it2 = listBuildPattern.iterator();
            while (it2.hasNext()) {
                INSTANCE.addGeneratedHit(arrayList4, (PatternHit) it2.next(), 90);
            }
        } else if (i == 2) {
            if (listPairDrumHits.isEmpty()) {
                Iterator<T> it3 = listBuildPattern.iterator();
                while (it3.hasNext()) {
                    INSTANCE.addGeneratedHit(arrayList4, (PatternHit) it3.next(), 90);
                }
            } else {
                for (Hit hit : listPairDrumHits) {
                    SmartRhythmEngine smartRhythmEngine = INSTANCE;
                    PatternHit patternHitNearestTarget = smartRhythmEngine.nearestTarget(song, hit.getOn().getTime(), smartRhythmEngine.hitCategory(hit.getOn().getKey()), listBuildPattern);
                    int time = patternHitNearestTarget != null ? patternHitNearestTarget.getTime() : hit.getOn().getTime();
                    Event off = hit.getOff();
                    smartRhythmEngine.addGeneratedHit(arrayList4, new PatternHit(time, hit.getOn().getKey(), hit.getOn().getVelocity()), off != null ? RangesKt.coerceIn(off.getTime() - hit.getOn().getTime(), 30, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) : 90);
                }
            }
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : listPairDrumHits) {
                if (INSTANCE.isImportantAccent(((Hit) obj2).getOn())) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList<Hit> arrayList6 = arrayList5;
            for (Hit hit2 : arrayList6) {
                arrayList4.add(hit2.getOn());
                Event off2 = hit2.getOff();
                if (off2 != null) {
                    arrayList4.add(off2);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            for (Object obj3 : listBuildPattern) {
                PatternHit patternHit = (PatternHit) obj3;
                if (!(arrayList6 instanceof Collection) || !arrayList6.isEmpty()) {
                    Iterator it4 = arrayList6.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            Hit hit3 = (Hit) it4.next();
                            if (INSTANCE.hitCategory(hit3.getOn().getKey()) == patternHit.getCategory() && Math.abs(hit3.getOn().getTime() - patternHit.getTime()) <= 70) {
                                break;
                            }
                        }
                    }
                }
                arrayList7.add(obj3);
            }
            Iterator it5 = arrayList7.iterator();
            while (it5.hasNext()) {
                INSTANCE.addGeneratedHit(arrayList4, (PatternHit) it5.next(), 88);
            }
        }
        final Comparator comparator = new Comparator() { // from class: com.midioke.app.audio.SmartRhythmEngine$transform$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((SmartRhythmEngine.Event) t).getTime()), Integer.valueOf(((SmartRhythmEngine.Event) t2).getTime()));
            }
        };
        final Comparator comparator2 = new Comparator() { // from class: com.midioke.app.audio.SmartRhythmEngine$transform$$inlined$thenBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator.compare(t, t2);
                if (iCompare != 0) {
                    return iCompare;
                }
                return ComparisonsKt.compareValues(Integer.valueOf(SmartRhythmEngine.INSTANCE.eventPriority((SmartRhythmEngine.Event) t)), Integer.valueOf(SmartRhythmEngine.INSTANCE.eventPriority((SmartRhythmEngine.Event) t2)));
            }
        };
        List listSortedWith = CollectionsKt.sortedWith(arrayList4, new Comparator() { // from class: com.midioke.app.audio.SmartRhythmEngine$transform$$inlined$thenBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                int iCompare = comparator2.compare(t, t2);
                return iCompare != 0 ? iCompare : ComparisonsKt.compareValues(Integer.valueOf(((SmartRhythmEngine.Event) t).getOrder()), Integer.valueOf(((SmartRhythmEngine.Event) t2).getOrder()));
            }
        });
        int size = listSortedWith.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = RangesKt.coerceAtLeast(((Event) listSortedWith.get(i2)).getTime(), 0);
        }
        int size2 = listSortedWith.size();
        int[] iArr2 = new int[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            iArr2[i3] = ((Event) listSortedWith.get(i3)).getPack();
        }
        return TuplesKt.m447to(iArr, iArr2);
    }

    private final List<Hit> pairDrumHits(List<Event> events) {
        ArrayList[] arrayListArr = new ArrayList[128];
        for (int i = 0; i < 128; i++) {
            arrayListArr[i] = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Event> it = events.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Event next = it.next();
            if (next.getChannel() == 9) {
                if (next.getType() == 9 && next.getVelocity() > 0) {
                    arrayListArr[next.getKey()].add(next);
                } else if (next.getType() == 8 || (next.getType() == 9 && next.getVelocity() == 0)) {
                    ArrayList arrayList2 = arrayListArr[next.getKey()];
                    Event event = arrayList2.isEmpty() ? null : (Event) arrayList2.remove(0);
                    if (event != null) {
                        arrayList.add(new Hit(event, next));
                    }
                }
            }
        }
        for (int i2 = 0; i2 < 128; i2++) {
            Iterator it2 = arrayListArr[i2].iterator();
            while (it2.hasNext()) {
                arrayList.add(new Hit((Event) it2.next(), null));
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.midioke.app.audio.SmartRhythmEngine$pairDrumHits$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((SmartRhythmEngine.Hit) t).getOn().getTime()), Integer.valueOf(((SmartRhythmEngine.Hit) t2).getOn().getTime()));
            }
        });
    }

    private final boolean isDrumNote(Event event) {
        return event.getChannel() == 9 && (event.getType() == 8 || event.getType() == 9);
    }

    private final boolean isImportantAccent(Event event) {
        return hitCategory(event.getKey()) != 2 || event.getVelocity() >= 96;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int categoryOf(int key) {
        return hitCategory(key);
    }

    private final List<PatternHit> buildPattern(ParsedSong song, SmartRhythmGenre genre) {
        if (genre == SmartRhythmGenre.ORIGINAL) {
            return CollectionsKt.emptyList();
        }
        double dCoerceAtLeast = RangesKt.coerceAtLeast(song.quarterBeatCount() - 1, 1);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        double d = 0.0d;
        while (d < dCoerceAtLeast && i < 20000) {
            TimeSignature timeSignatureTimeSignatureAt = song.timeSignatureAt(song.quarterBeatAt(d));
            double dCoerceIn = RangesKt.coerceIn((((double) timeSignatureTimeSignatureAt.getNumerator()) * 4.0d) / ((double) timeSignatureTimeSignatureAt.getDenominator()), 1.0d, 32.0d);
            double d2 = 0.0d;
            while (d2 < dCoerceIn) {
                double d3 = d + d2;
                if (d3 > 0.001d + dCoerceAtLeast) {
                    break;
                }
                long jQuarterBeatAt = song.quarterBeatAt(d3);
                if (jQuarterBeatAt >= 0 && jQuarterBeatAt < song.getDurationMs()) {
                    addPatternAt(arrayList, genre, i, d2, dCoerceIn, jQuarterBeatAt);
                }
                d2 += 0.5d;
                d = d;
                i = i;
            }
            d += dCoerceIn;
            i++;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            PatternHit patternHit = (PatternHit) obj;
            if (hashSet.add(TuplesKt.m447to(Integer.valueOf(patternHit.getTime()), Integer.valueOf(patternHit.getKey())))) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.midioke.app.audio.SmartRhythmEngine$buildPattern$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((SmartRhythmEngine.PatternHit) t).getTime()), Integer.valueOf(((SmartRhythmEngine.PatternHit) t2).getTime()));
            }
        });
    }

    private final void addPatternAt(List<PatternHit> output, SmartRhythmGenre genre, int bar, double offset, double beatsPerBar, long time) {
        int i;
        int iFloor = (int) Math.floor(offset);
        boolean z = Math.abs(offset - ((double) iFloor)) < 0.001d;
        boolean z2 = iFloor % 2 == 0;
        int i2 = z ? 88 : 60;
        int i3 = WhenMappings.$EnumSwitchMapping$1[genre.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                if (z && (iFloor == 0 || iFloor == 2)) {
                    output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 36, iFloor == 0 ? LocationRequestCompat.QUALITY_LOW_POWER : 94));
                }
                if (z && (iFloor == 1 || iFloor == 3)) {
                    output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 38, 96));
                }
                output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 42, i2));
                if (bar % 4 != 3 || z || iFloor != 2 || beatsPerBar < 3.0d) {
                    return;
                }
                output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 38, 48));
                return;
            }
            if (i3 == 3) {
                if (z) {
                    output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 36, iFloor == 0 ? LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY : 90));
                    if (iFloor == 1 || iFloor == 3) {
                        output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 38, 92));
                    }
                    output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 42, 74));
                    return;
                }
                output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 46, 78));
                if (bar % 2 == 1 && iFloor == ((int) beatsPerBar) - 1) {
                    output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), TAMBOURINE, 64));
                    return;
                }
                return;
            }
            if (i3 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (z && (iFloor == 0 || iFloor == 2)) {
                output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 36, iFloor == 0 ? LocationRequestCompat.QUALITY_LOW_POWER : 90));
            }
            if (z && (iFloor == 1 || iFloor == 3)) {
                output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 38, 98));
            }
            if (!z && bar % 2 == 1 && iFloor == 2 && beatsPerBar >= 3.0d) {
                output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), 36, 76));
            }
            if (z && z2) {
                i = 82;
            } else {
                i = z ? 66 : TAMBOURINE;
            }
            output.add(new PatternHit((int) RangesKt.coerceIn(time, 0L, 2147483647L), (z || bar % 4 != 3 || iFloor < 3) ? 42 : 46, i));
        }
    }

    private final PatternHit nearestTarget(ParsedSong song, int sourceTime, int category, List<PatternHit> targets) {
        Object next;
        Object next2 = null;
        if (targets.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : targets) {
            if (((PatternHit) obj).getCategory() == category) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            targets = arrayList2;
        }
        int iBeatMsAt = (int) (song.beatMsAt(sourceTime) * 1.5d);
        List<PatternHit> list = targets;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(((PatternHit) next).getTime() - sourceTime);
                do {
                    Object next3 = it.next();
                    int iAbs2 = Math.abs(((PatternHit) next3).getTime() - sourceTime);
                    if (iAbs > iAbs2) {
                        next = next3;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        PatternHit patternHit = (PatternHit) next;
        if (patternHit != null) {
            if (Math.abs(patternHit.getTime() - sourceTime) > iBeatMsAt) {
                patternHit = null;
            }
            if (patternHit != null) {
                return patternHit;
            }
        }
        Iterator it2 = list.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                int iAbs3 = Math.abs(((PatternHit) next2).getTime() - sourceTime);
                do {
                    Object next4 = it2.next();
                    int iAbs4 = Math.abs(((PatternHit) next4).getTime() - sourceTime);
                    if (iAbs3 > iAbs4) {
                        next2 = next4;
                        iAbs3 = iAbs4;
                    }
                } while (it2.hasNext());
            }
        }
        return (PatternHit) next2;
    }

    private final void addGeneratedHit(List<Event> output, PatternHit hit, int requestedDurationMs) {
        int iCoerceAtMost = (int) RangesKt.coerceAtMost(((long) hit.getTime()) + ((long) RangesKt.coerceIn(requestedDurationMs, 30, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION)), 2147483647L);
        output.add(new Event(hit.getTime(), pack(9, hit.getKey(), hit.getVelocity()), 2147483646));
        output.add(new Event(iCoerceAtMost, pack(8, hit.getKey(), 0), Integer.MAX_VALUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int eventPriority(Event event) {
        int type = event.getType();
        if (type != 8) {
            return type != 9 ? 1 : 2;
        }
        return 0;
    }
}
