package com.midioke.app.midi;

import androidx.media3.exoplayer.upstream.CmcdData;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0013\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B±\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u0003J\u000e\u0010J\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u0003J\u0006\u0010K\u001a\u00020\rJ\u000e\u0010L\u001a\u00020\u00032\u0006\u0010M\u001a\u00020HJ \u0010N\u001a\u00020\u000f2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010O\u001a\u00020\r2\b\b\u0002\u0010P\u001a\u00020\u0003J \u0010Q\u001a\u00020\u000f2\u0006\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020H2\u0006\u0010T\u001a\u00020\u0003H\u0002J\u0017\u0010U\u001a\u0004\u0018\u00010\u00032\u0006\u0010V\u001a\u00020\rH\u0002¢\u0006\u0002\u0010WJ \u0010X\u001a\u00020\u00162\u0006\u0010V\u001a\u00020\r2\u0006\u0010Y\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u0003H\u0002J\u000e\u0010Z\u001a\b\u0012\u0004\u0012\u00020C0\bH\u0002J\u0010\u0010[\u001a\u00020\r2\u0006\u0010I\u001a\u00020\u0003H\u0002J\u0010\u0010\\\u001a\u0004\u0018\u00010\u000b2\u0006\u0010I\u001a\u00020\u0003J\u001c\u0010]\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010^\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010%R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010 R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0019\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u001a\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010%R\u0011\u00103\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b4\u0010,R\u0011\u00105\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0011\u00107\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u000e\u00109\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010:\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010 R\u0011\u0010<\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b=\u0010 R\u0011\u0010>\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b?\u0010 R\u0011\u0010@\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010 R!\u0010B\u001a\b\u0012\u0004\u0012\u00020C0\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bD\u0010%¨\u0006_"}, m440d2 = {"Lcom/midioke/app/midi/ParsedSong;", "", "durationMs", "", LinkHeader.Parameters.Title, "", "artist", "lyrics", "", "Lcom/midioke/app/midi/LyricLine;", "melody", "Lcom/midioke/app/midi/NoteSpan;", "melodyChannel", "", "tempoStartMs", "", "tempoBeatMs", "", "beatGrid", "syncInfo", "firstNoteMs", "timingReliable", "", "eventTimes", "", "eventData", "instrumentalCuesMs", "timeSignatures", "Lcom/midioke/app/midi/TimeSignature;", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;I[J[D[JLjava/lang/String;JZ[I[I[JLjava/util/List;)V", "getDurationMs", "()J", "getTitle", "()Ljava/lang/String;", "getArtist", "getLyrics", "()Ljava/util/List;", "getMelody", "getMelodyChannel", "()I", "getSyncInfo", "getFirstNoteMs", "getTimingReliable", "()Z", "getEventTimes", "()[I", "getEventData", "getInstrumentalCuesMs", "()[J", "getTimeSignatures", "hasMelody", "getHasMelody", "keyLow", "getKeyLow", "keyHigh", "getKeyHigh", "starts", "firstLyricMs", "getFirstLyricMs", "countdownLeadInMs", "getCountdownLeadInMs", "infoEndMs", "getInfoEndMs", "preRollMs", "getPreRollMs", "gaps", "Lcom/midioke/app/midi/LyricGap;", "getGaps", "gaps$delegate", "Lkotlin/Lazy;", "beatMsAt", "", "t", "timeSignatureAt", "quarterBeatCount", "quarterBeatAt", "index", "beatsBefore", "n", "minLeadMs", "countIn", "startMs", "beatMs", "notBefore", "cueBefore", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "(I)Ljava/lang/Long;", "isRealInstrumental", "prevEnd", "buildGaps", "lastStartedAtOrBefore", "activeNote", "notesNear", "slack", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class ParsedSong {
    public static final int $stable = 8;
    private final String artist;
    private final long[] beatGrid;
    private final long countdownLeadInMs;
    private final long durationMs;
    private final int[] eventData;
    private final int[] eventTimes;
    private final long firstLyricMs;
    private final long firstNoteMs;

    /* JADX INFO: renamed from: gaps$delegate, reason: from kotlin metadata */
    private final Lazy gaps;
    private final long infoEndMs;
    private final long[] instrumentalCuesMs;
    private final int keyHigh;
    private final int keyLow;
    private final List<LyricLine> lyrics;
    private final List<NoteSpan> melody;
    private final int melodyChannel;
    private final long preRollMs;
    private final long[] starts;
    private final String syncInfo;
    private final double[] tempoBeatMs;
    private final long[] tempoStartMs;
    private final List<TimeSignature> timeSignatures;
    private final boolean timingReliable;
    private final String title;

    public ParsedSong(long j, String str, String str2, List<LyricLine> lyrics, List<NoteSpan> melody, int i, long[] tempoStartMs, double[] tempoBeatMs, long[] beatGrid, String syncInfo, long j2, boolean z, int[] eventTimes, int[] eventData, long[] instrumentalCuesMs, List<TimeSignature> timeSignatures) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(lyrics, "lyrics");
        Intrinsics.checkNotNullParameter(melody, "melody");
        Intrinsics.checkNotNullParameter(tempoStartMs, "tempoStartMs");
        Intrinsics.checkNotNullParameter(tempoBeatMs, "tempoBeatMs");
        Intrinsics.checkNotNullParameter(beatGrid, "beatGrid");
        Intrinsics.checkNotNullParameter(syncInfo, "syncInfo");
        Intrinsics.checkNotNullParameter(eventTimes, "eventTimes");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        Intrinsics.checkNotNullParameter(instrumentalCuesMs, "instrumentalCuesMs");
        Intrinsics.checkNotNullParameter(timeSignatures, "timeSignatures");
        this.durationMs = j;
        this.title = str;
        this.artist = str2;
        this.lyrics = lyrics;
        this.melody = melody;
        this.melodyChannel = i;
        this.tempoStartMs = tempoStartMs;
        this.tempoBeatMs = tempoBeatMs;
        this.beatGrid = beatGrid;
        this.syncInfo = syncInfo;
        this.firstNoteMs = j2;
        this.timingReliable = z;
        this.eventTimes = eventTimes;
        this.eventData = eventData;
        this.instrumentalCuesMs = instrumentalCuesMs;
        this.timeSignatures = timeSignatures;
        Iterator<T> it = melody.iterator();
        Integer num = null;
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((NoteSpan) it.next()).getKey());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((NoteSpan) it.next()).getKey());
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        Integer num2 = numValueOf;
        this.keyLow = num2 != null ? num2.intValue() : 48;
        Iterator<T> it2 = this.melody.iterator();
        if (it2.hasNext()) {
            Integer numValueOf3 = Integer.valueOf(((NoteSpan) it2.next()).getKey());
            loop0: while (true) {
                num = numValueOf3;
                do {
                    if (!it2.hasNext()) {
                        break loop0;
                    } else {
                        numValueOf3 = Integer.valueOf(((NoteSpan) it2.next()).getKey());
                    }
                } while (num.compareTo(numValueOf3) >= 0);
            }
        }
        Integer num3 = num;
        this.keyHigh = num3 != null ? num3.intValue() : 72;
        int size = this.melody.size();
        long[] jArr = new long[size];
        for (int i2 = 0; i2 < size; i2++) {
            jArr[i2] = this.melody.get(i2).getStartMs();
        }
        this.starts = jArr;
        LyricLine lyricLine = (LyricLine) CollectionsKt.firstOrNull((List) this.lyrics);
        long startMs = lyricLine != null ? lyricLine.getStartMs() : -1L;
        this.firstLyricMs = startMs;
        long countdownLeadInMs = (startMs < 0 || !this.timingReliable) ? 0L : KaraokeTiming.INSTANCE.getCountdownLeadInMs();
        this.countdownLeadInMs = countdownLeadInMs;
        long j3 = startMs < 0 ? 5000L : startMs - countdownLeadInMs;
        this.infoEndMs = j3;
        this.preRollMs = startMs >= 0 ? Math.max(0L, KaraokeTiming.INSTANCE.getTitleMinMs() - j3) : 0L;
        this.gaps = LazyKt.lazy(new Function0() { // from class: com.midioke.app.midi.ParsedSong$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.buildGaps();
            }
        });
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getArtist() {
        return this.artist;
    }

    public final List<LyricLine> getLyrics() {
        return this.lyrics;
    }

    public final List<NoteSpan> getMelody() {
        return this.melody;
    }

    public final int getMelodyChannel() {
        return this.melodyChannel;
    }

    public /* synthetic */ ParsedSong(long j, String str, String str2, List list, List list2, int i, long[] jArr, double[] dArr, long[] jArr2, String str3, long j2, boolean z, int[] iArr, int[] iArr2, long[] jArr3, List list3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, str2, list, list2, i, (i2 & 64) != 0 ? new long[]{0} : jArr, (i2 & 128) != 0 ? new double[]{500.0d} : dArr, (i2 & 256) != 0 ? new long[0] : jArr2, (i2 & 512) != 0 ? "" : str3, (i2 & 1024) != 0 ? 0L : j2, (i2 & 2048) != 0 ? true : z, (i2 & 4096) != 0 ? new int[0] : iArr, (i2 & 8192) != 0 ? new int[0] : iArr2, (i2 & 16384) != 0 ? new long[0] : jArr3, (i2 & 32768) != 0 ? CollectionsKt.listOf(new TimeSignature(0L, 4, 4)) : list3);
    }

    public final String getSyncInfo() {
        return this.syncInfo;
    }

    public final long getFirstNoteMs() {
        return this.firstNoteMs;
    }

    public final boolean getTimingReliable() {
        return this.timingReliable;
    }

    public final int[] getEventTimes() {
        return this.eventTimes;
    }

    public final int[] getEventData() {
        return this.eventData;
    }

    public final long[] getInstrumentalCuesMs() {
        return this.instrumentalCuesMs;
    }

    public final List<TimeSignature> getTimeSignatures() {
        return this.timeSignatures;
    }

    public final boolean getHasMelody() {
        return !this.melody.isEmpty();
    }

    public final int getKeyLow() {
        return this.keyLow;
    }

    public final int getKeyHigh() {
        return this.keyHigh;
    }

    public final long getFirstLyricMs() {
        return this.firstLyricMs;
    }

    public final long getCountdownLeadInMs() {
        return this.countdownLeadInMs;
    }

    public final long getInfoEndMs() {
        return this.infoEndMs;
    }

    public final long getPreRollMs() {
        return this.preRollMs;
    }

    public final List<LyricGap> getGaps() {
        return (List) this.gaps.getValue();
    }

    public final double beatMsAt(long t) {
        int length = this.tempoStartMs.length;
        int i = -1;
        for (int i2 = 0; i2 < length && this.tempoStartMs[i2] <= t; i2++) {
            i = i2;
        }
        return RangesKt.coerceIn(this.tempoBeatMs[i >= 0 ? i : 0], 250.0d, 1500.0d);
    }

    public final TimeSignature timeSignatureAt(long t) {
        TimeSignature timeSignature = (TimeSignature) CollectionsKt.firstOrNull((List) this.timeSignatures);
        if (timeSignature == null) {
            timeSignature = new TimeSignature(0L, 4, 4);
        }
        for (TimeSignature timeSignature2 : this.timeSignatures) {
            if (timeSignature2.getStartMs() > t) {
                break;
            }
            timeSignature = timeSignature2;
        }
        return timeSignature;
    }

    public final int quarterBeatCount() {
        return this.beatGrid.length;
    }

    public final long quarterBeatAt(double index) {
        long[] jArr = this.beatGrid;
        if (jArr.length == 0) {
            return 0L;
        }
        double dCoerceIn = RangesKt.coerceIn(index, 0.0d, jArr.length - 1);
        int i = (int) dCoerceIn;
        double d = dCoerceIn - ((double) i);
        long[] jArr2 = this.beatGrid;
        int i2 = i + 1;
        long j = (i2 < 0 || i2 >= jArr2.length) ? jArr2[i] : jArr2[i2];
        long j2 = jArr2[i];
        return (long) (j2 + ((j - j2) * d));
    }

    public static /* synthetic */ long[] beatsBefore$default(ParsedSong parsedSong, long j, int i, long j2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j2 = 100;
        }
        return parsedSong.beatsBefore(j, i, j2);
    }

    public final long[] beatsBefore(long t, int n, long minLeadMs) {
        long[] jArr = this.beatGrid;
        if (jArr.length == 0 || n <= 0) {
            return new long[0];
        }
        long j = t - minLeadMs;
        int length = jArr.length - 1;
        int i = -1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            if (this.beatGrid[i3] <= j) {
                i2 = i3 + 1;
                i = i3;
            } else {
                length = i3 - 1;
            }
        }
        if (i < 0) {
            return new long[0];
        }
        return ArraysKt.copyOfRange(this.beatGrid, Math.max(0, (i - n) + 1), i + 1);
    }

    private final long[] countIn(long startMs, double beatMs, long notBefore) {
        long[] jArrBeatsBefore = beatsBefore(startMs, 4, (long) (beatMs * 0.25d));
        ArrayList arrayList = new ArrayList();
        for (long j : jArrBeatsBefore) {
            if (j >= notBefore) {
                arrayList.add(Long.valueOf(j));
            }
        }
        return CollectionsKt.toLongArray(arrayList);
    }

    private final Long cueBefore(int i) {
        if (this.instrumentalCuesMs.length == 0 || i < 1) {
            return null;
        }
        long startMs = this.lyrics.get(i - 1).getStartMs();
        long startMs2 = this.lyrics.get(i).getStartMs();
        for (long j : this.instrumentalCuesMs) {
            if (startMs <= j && j < startMs2) {
                return Long.valueOf(j);
            }
        }
        return null;
    }

    private final boolean isRealInstrumental(int i, long prevEnd, long startMs) {
        return i >= 2 && startMs - prevEnd >= 9000 && this.firstLyricMs >= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<LyricGap> buildGaps() {
        boolean z;
        int i;
        long[] jArrCountIn;
        boolean z2;
        long jLongValue;
        if (this.lyrics.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        boolean z3 = !(this.instrumentalCuesMs.length == 0);
        long startMs = ((LyricLine) CollectionsKt.first((List) this.lyrics)).getStartMs();
        int i2 = 4;
        if (this.countdownLeadInMs > 0) {
            long[] jArr = new long[4];
            int i3 = 0;
            while (i3 < 4) {
                jArr[i3] = startMs - ((this.countdownLeadInMs * ((long) (4 - i3))) / ((long) 4));
                i3++;
                z3 = z3;
            }
            z = z3;
            arrayList.add(new LyricGap(Math.min(0L, jArr[0]), startMs, 0, this.infoEndMs, false, jArr, true));
        } else {
            z = z3;
        }
        int size = this.lyrics.size();
        int i4 = 1;
        while (i4 < size) {
            long endMs = this.lyrics.get(i4 - 1).getEndMs();
            long startMs2 = this.lyrics.get(i4).getStartMs();
            double dBeatMsAt = beatMsAt(startMs2);
            boolean z4 = ((double) (startMs2 - endMs)) >= Math.max(5000.0d, (((double) i2) * dBeatMsAt) + 1000.0d);
            Long lCueBefore = cueBefore(i4);
            Long lValueOf = lCueBefore != null ? Long.valueOf(Math.max(lCueBefore.longValue(), endMs)) : null;
            boolean z5 = lValueOf != null && startMs2 - lValueOf.longValue() >= 800;
            if (z4 || z5) {
                if (z4 && this.timingReliable) {
                    i = 4;
                    jArrCountIn = countIn(startMs2, dBeatMsAt, endMs + 200);
                } else {
                    i = 4;
                    jArrCountIn = new long[0];
                }
                long[] jArr2 = jArrCountIn;
                if (z5) {
                    Intrinsics.checkNotNull(lValueOf);
                    jLongValue = lValueOf.longValue();
                    z2 = true;
                } else {
                    z2 = !z && isRealInstrumental(i4, endMs, startMs2);
                    jLongValue = 400 + endMs;
                }
                arrayList.add(new LyricGap(endMs, startMs2, i4, jLongValue, z2, jArr2, false, 64, null));
            } else {
                i = 4;
            }
            i4++;
            i2 = i;
        }
        long endMs2 = ((LyricLine) CollectionsKt.last((List) this.lyrics)).getEndMs();
        if (this.durationMs - endMs2 >= 3500) {
            arrayList.add(new LyricGap(endMs2, this.durationMs, -1, endMs2 + 500, false, new long[0], false, 64, null));
        }
        return arrayList;
    }

    private final int lastStartedAtOrBefore(long t) {
        int length = this.starts.length - 1;
        int i = 0;
        int i2 = -1;
        while (i <= length) {
            int i3 = (i + length) >>> 1;
            if (this.starts[i3] <= t) {
                i = i3 + 1;
                i2 = i3;
            } else {
                length = i3 - 1;
            }
        }
        return i2;
    }

    public final NoteSpan activeNote(long t) {
        int iLastStartedAtOrBefore = lastStartedAtOrBefore(t);
        for (int i = 0; iLastStartedAtOrBefore >= 0 && i < 8; i++) {
            NoteSpan noteSpan = this.melody.get(iLastStartedAtOrBefore);
            if (t <= noteSpan.getEndMs()) {
                return noteSpan;
            }
            iLastStartedAtOrBefore--;
        }
        return null;
    }

    public final List<NoteSpan> notesNear(long t, long slack) {
        int iLastStartedAtOrBefore = lastStartedAtOrBefore(t + slack);
        ArrayList arrayList = new ArrayList(3);
        for (int i = 0; iLastStartedAtOrBefore >= 0 && i < 10; i++) {
            NoteSpan noteSpan = this.melody.get(iLastStartedAtOrBefore);
            if (noteSpan.getEndMs() >= t - slack) {
                arrayList.add(noteSpan);
            }
            iLastStartedAtOrBefore--;
        }
        return arrayList;
    }
}
