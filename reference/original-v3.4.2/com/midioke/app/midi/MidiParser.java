package com.midioke.app.midi;

import androidx.compose.material3.MenuKt;
import androidx.media3.extractor.p003ts.PsExtractor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.ItemTouchHelper;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.scheduling.WorkQueueKt;
import net.lingala.zip4j.util.InternalZipConstants;
import org.fusesource.jansi.AnsiRenderer;
import org.slf4j.Marker;

/* JADX INFO: compiled from: MidiParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u000656789:B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\u0018\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015H\u0002J\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u001c\u001a\u00020\rJ\u0016\u0010\u001d\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002JD\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\r2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0*H\u0002J.\u0010+\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u001e\u0010,\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b0-0\u001fH\u0002JL\u0010.\u001a\u00020/2\f\u00100\u001a\b\u0012\u0004\u0012\u0002010\u001f2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b032\f\u00104\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0*H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, m440d2 = {"Lcom/midioke/app/midi/MidiParser;", "", "<init>", "()V", "MIN_LIFT", "", "MIN_QUALITY", "TAIL_MS", "", "CUE_WORDS", "", "", "isInstrumentalCue", "", "text", "CP1252", "Ljava/nio/charset/Charset;", "decode", "b", "", "findHeader", "", "d", "findTrack", "from", "parse", "Lcom/midioke/app/midi/ParsedSong;", "data", "withEvents", "lyricTimingReliable", "lines", "", "Lcom/midioke/app/midi/LyricLine;", "buildBeatGrid", "", "durationMs", "ppq", "smpte", "tempoStarts", "tempoBeats", "", "ms", "Lkotlin/Function1;", "buildLyrics", "src", "Lkotlin/Triple;", "pickMelody", "Lcom/midioke/app/midi/MidiParser$MelodyPick;", "notes", "Lcom/midioke/app/midi/MidiParser$Nt;", "names", "", "lyrics", "Ev", "Nt", "Raw", "Cm", "MelodyPick", "Reader", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class MidiParser {
    public static final int $stable;
    private static final Charset CP1252;
    private static final double MIN_LIFT = 0.1d;
    private static final double MIN_QUALITY = 0.35d;
    private static final long TAIL_MS = 1000;
    public static final MidiParser INSTANCE = new MidiParser();
    private static final Set<String> CUE_WORDS = SetsKt.setOf((Object[]) new String[]{"instrumental", "instrumentalbreak", "interlude"});

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.midioke.app.midi.MidiParser$Ev */
    /* JADX INFO: compiled from: MidiParser.kt */
    @Metadata(m439d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, m440d2 = {"Lcom/midioke/app/midi/MidiParser$Ev;", "", "tick", "", LinkHeader.Parameters.Type, "", "data", "", "track", "<init>", "(JI[BI)V", "getTick", "()J", "getType", "()I", "getData", "()[B", "getTrack", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    static final class C2958Ev {
        private final byte[] data;
        private final long tick;
        private final int track;
        private final int type;

        public C2958Ev(long j, int i, byte[] data, int i2) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.tick = j;
            this.type = i;
            this.data = data;
            this.track = i2;
        }

        public final byte[] getData() {
            return this.data;
        }

        public final long getTick() {
            return this.tick;
        }

        public final int getTrack() {
            return this.track;
        }

        public final int getType() {
            return this.type;
        }
    }

    private MidiParser() {
    }

    /* JADX INFO: renamed from: com.midioke.app.midi.MidiParser$Nt */
    /* JADX INFO: compiled from: MidiParser.kt */
    @Metadata(m439d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m440d2 = {"Lcom/midioke/app/midi/MidiParser$Nt;", "", "track", "", "ch", "key", DebugKt.DEBUG_PROPERTY_VALUE_ON, "", DebugKt.DEBUG_PROPERTY_VALUE_OFF, "<init>", "(IIIJJ)V", "getTrack", "()I", "getCh", "getKey", "getOn", "()J", "getOff", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class C2959Nt {
        private final int ch;
        private final int key;
        private final long off;
        private final long on;
        private final int track;

        public C2959Nt(int i, int i2, int i3, long j, long j2) {
            this.track = i;
            this.ch = i2;
            this.key = i3;
            this.on = j;
            this.off = j2;
        }

        public final int getCh() {
            return this.ch;
        }

        public final int getKey() {
            return this.key;
        }

        public final long getOff() {
            return this.off;
        }

        public final long getOn() {
            return this.on;
        }

        public final int getTrack() {
            return this.track;
        }
    }

    /* JADX INFO: compiled from: MidiParser.kt */
    @Metadata(m439d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m440d2 = {"Lcom/midioke/app/midi/MidiParser$Raw;", "", "ms", "", "text", "", "brk", "", "<init>", "(JLjava/lang/String;Z)V", "getMs", "()J", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "getBrk", "()Z", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class Raw {
        private final boolean brk;
        private final long ms;
        private String text;

        public Raw(long j, String text, boolean z) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.ms = j;
            this.text = text;
            this.brk = z;
        }

        public final boolean getBrk() {
            return this.brk;
        }

        public final long getMs() {
            return this.ms;
        }

        public final String getText() {
            return this.text;
        }

        public final void setText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.text = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.midioke.app.midi.MidiParser$Cm */
    /* JADX INFO: compiled from: MidiParser.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/midi/MidiParser$Cm;", "", "tick", "", "pack", "", "<init>", "(JI)V", "getTick", "()J", "getPack", "()I", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    static final class C2957Cm {
        private final int pack;
        private final long tick;

        public C2957Cm(long j, int i) {
            this.tick = j;
            this.pack = i;
        }

        public final int getPack() {
            return this.pack;
        }

        public final long getTick() {
            return this.tick;
        }
    }

    /* JADX INFO: compiled from: MidiParser.kt */
    @Metadata(m439d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B7\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006\u0014"}, m440d2 = {"Lcom/midioke/app/midi/MidiParser$MelodyPick;", "", "notes", "", "Lcom/midioke/app/midi/NoteSpan;", "channel", "", "info", "", "alignedLyrics", "Lcom/midioke/app/midi/LyricLine;", "<init>", "(Ljava/util/List;ILjava/lang/String;Ljava/util/List;)V", "getNotes", "()Ljava/util/List;", "getChannel", "()I", "getInfo", "()Ljava/lang/String;", "getAlignedLyrics", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class MelodyPick {
        private final List<LyricLine> alignedLyrics;
        private final int channel;
        private final String info;
        private final List<NoteSpan> notes;

        public MelodyPick(List<NoteSpan> notes, int i, String info, List<LyricLine> list) {
            Intrinsics.checkNotNullParameter(notes, "notes");
            Intrinsics.checkNotNullParameter(info, "info");
            this.notes = notes;
            this.channel = i;
            this.info = info;
            this.alignedLyrics = list;
        }

        public /* synthetic */ MelodyPick(List list, int i, String str, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, i, str, (i2 & 8) != 0 ? null : list2);
        }

        public final List<NoteSpan> getNotes() {
            return this.notes;
        }

        public final int getChannel() {
            return this.channel;
        }

        public final String getInfo() {
            return this.info;
        }

        public final List<LyricLine> getAlignedLyrics() {
            return this.alignedLyrics;
        }
    }

    static {
        Charset charsetForName;
        try {
            charsetForName = Charset.forName("windows-1252");
        } catch (Exception unused) {
            charsetForName = Charsets.ISO_8859_1;
        }
        CP1252 = charsetForName;
        $stable = 8;
    }

    private final boolean isInstrumentalCue(String text) throws IOException {
        Set<String> set = CUE_WORDS;
        String str = text;
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isLetter(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return set.contains(lowerCase);
    }

    /* JADX INFO: compiled from: MidiParser.kt */
    @Metadata(m439d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u000e\u001a\u00020\u0005J\u0006\u0010\u000f\u001a\u00020\u0005J\u0006\u0010\u0010\u001a\u00020\u0005J\u0006\u0010\u0011\u001a\u00020\u0005J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, m440d2 = {"Lcom/midioke/app/midi/MidiParser$Reader;", "", "d", "", TtmlNode.TAG_P, "", "<init>", "([BI)V", "getD", "()[B", "getP", "()I", "setP", "(I)V", "u8", "u16", "i32", "vlq", "bytes", "n", "skip", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class Reader {
        private final byte[] d;
        private int p;

        public Reader(byte[] d, int i) {
            Intrinsics.checkNotNullParameter(d, "d");
            this.d = d;
            this.p = i;
        }

        public final byte[] getD() {
            return this.d;
        }

        public final int getP() {
            return this.p;
        }

        public final void setP(int i) {
            this.p = i;
        }

        /* JADX INFO: renamed from: u8 */
        public final int m405u8() {
            byte[] bArr = this.d;
            int i = this.p;
            this.p = i + 1;
            return bArr[i] & 255;
        }

        public final int u16() {
            return (m405u8() << 8) | m405u8();
        }

        public final int i32() {
            return (u16() << 16) | u16();
        }

        public final int vlq() {
            int i = 0;
            for (int i2 = 0; i2 < 4; i2++) {
                int iM405u8 = m405u8();
                i = (i << 7) | (iM405u8 & WorkQueueKt.MASK);
                if ((iM405u8 & 128) == 0) {
                    return i;
                }
            }
            return i;
        }

        public final byte[] bytes(int n) {
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(this.d, this.p, Math.min(this.p + n, this.d.length));
            this.p += n;
            return bArrCopyOfRange;
        }

        public final void skip(int n) {
            if (n > 0) {
                this.p += n;
            }
        }
    }

    private final String decode(byte[] b) {
        String str = new String(b, Charsets.UTF_8);
        return StringsKt.contains$default((CharSequence) str, (char) 65533, false, 2, (Object) null) ? new String(b, CP1252) : str;
    }

    private final int findHeader(byte[] d) {
        int length = d.length - 4;
        if (length < 0) {
            return -1;
        }
        int i = 0;
        while (true) {
            if (d[i] == 77 && d[i + 1] == 84 && d[i + 2] == 104 && d[i + 3] == 100) {
                return i;
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }

    private final int findTrack(byte[] d, int from) {
        for (int iMax = Math.max(0, from); iMax + 4 <= d.length; iMax++) {
            if (d[iMax] == 77 && d[iMax + 1] == 84 && d[iMax + 2] == 114 && d[iMax + 3] == 107) {
                return iMax;
            }
        }
        return -1;
    }

    public static /* synthetic */ ParsedSong parse$default(MidiParser midiParser, byte[] bArr, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return midiParser.parse(bArr, z);
    }

    /* JADX WARN: Code duplicated, block: B:121:0x02d7 A[Catch: Exception -> 0x02f3, TRY_LEAVE, TryCatch #3 {Exception -> 0x02f3, blocks: (B:118:0x0274, B:119:0x028f, B:120:0x02b3, B:121:0x02d7), top: B:360:0x0274 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x030d A[LOOP:2: B:127:0x0307->B:129:0x030d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0358  */
    /* JADX WARN: Code duplicated, block: B:134:0x035e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0364  */
    /* JADX WARN: Code duplicated, block: B:150:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:158:0x0425 A[LOOP:4: B:157:0x0423->B:158:0x0425, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:161:0x044a A[LOOP:5: B:160:0x0448->B:161:0x044a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:164:0x0479  */
    /* JADX WARN: Code duplicated, block: B:166:0x0484  */
    /* JADX WARN: Code duplicated, block: B:168:0x048d A[LOOP:28: B:167:0x048b->B:168:0x048d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:170:0x049a  */
    /* JADX WARN: Code duplicated, block: B:172:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:174:0x04b2 A[LOOP:27: B:173:0x04b0->B:174:0x04b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:179:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:181:0x0531  */
    /* JADX WARN: Code duplicated, block: B:182:0x053b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0564  */
    /* JADX WARN: Code duplicated, block: B:193:0x0591 A[LOOP:8: B:191:0x058b->B:193:0x0591, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:197:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:203:0x05e5  */
    /* JADX WARN: Code duplicated, block: B:205:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:210:0x0618 A[LOOP:11: B:208:0x0612->B:210:0x0618, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:214:0x064b  */
    /* JADX WARN: Code duplicated, block: B:220:0x0683  */
    /* JADX WARN: Code duplicated, block: B:226:0x06ad  */
    /* JADX WARN: Code duplicated, block: B:233:0x06ee A[LOOP:15: B:231:0x06e8->B:233:0x06ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:236:0x072a  */
    /* JADX WARN: Code duplicated, block: B:237:0x072d  */
    /* JADX WARN: Code duplicated, block: B:240:0x073e  */
    /* JADX WARN: Code duplicated, block: B:249:0x077c  */
    /* JADX WARN: Code duplicated, block: B:251:0x0791  */
    /* JADX WARN: Code duplicated, block: B:255:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:256:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:259:0x07be  */
    /* JADX WARN: Code duplicated, block: B:262:0x07de  */
    /* JADX WARN: Code duplicated, block: B:267:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:268:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:272:0x0804  */
    /* JADX WARN: Code duplicated, block: B:282:0x0845 A[LOOP:16: B:280:0x083f->B:282:0x0845, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:285:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:286:0x08af  */
    /* JADX WARN: Code duplicated, block: B:291:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:293:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:295:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:297:0x08ef  */
    /* JADX WARN: Code duplicated, block: B:298:0x08f4  */
    /* JADX WARN: Code duplicated, block: B:301:0x0904  */
    /* JADX WARN: Code duplicated, block: B:302:0x0907  */
    /* JADX WARN: Code duplicated, block: B:306:0x091e  */
    /* JADX WARN: Code duplicated, block: B:311:0x0939  */
    /* JADX WARN: Code duplicated, block: B:312:0x094c  */
    /* JADX WARN: Code duplicated, block: B:315:0x0956  */
    /* JADX WARN: Code duplicated, block: B:316:0x095b  */
    /* JADX WARN: Code duplicated, block: B:319:0x0965  */
    /* JADX WARN: Code duplicated, block: B:320:0x0969  */
    /* JADX WARN: Code duplicated, block: B:323:0x0983  */
    /* JADX WARN: Code duplicated, block: B:324:0x0986  */
    /* JADX WARN: Code duplicated, block: B:328:0x099d  */
    /* JADX WARN: Code duplicated, block: B:333:0x09b8  */
    /* JADX WARN: Code duplicated, block: B:334:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:346:0x0a62  */
    /* JADX WARN: Code duplicated, block: B:358:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x0572 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:391:0x055e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x05d0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x05cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:0x05b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:0x05fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:0x065a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x0645 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:409:0x0691 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:0x067d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:414:0x06c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:415:0x06c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:423:0x09b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:424:? A[LOOP:19: B:325:0x0996->B:424:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:425:? A[LOOP:20: B:326:0x0997->B:425:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:426:0x0935 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:427:? A[LOOP:21: B:303:0x0917->B:427:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:428:? A[LOOP:22: B:304:0x0918->B:428:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:439:0x079b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101  */
    /* JADX WARN: Code duplicated, block: B:47:0x0104  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Code duplicated, block: B:67:0x014e A[Catch: Exception -> 0x02f2, TryCatch #4 {Exception -> 0x02f2, blocks: (B:66:0x013e, B:67:0x014e, B:69:0x0156, B:71:0x016e, B:80:0x01a3, B:82:0x01b0, B:92:0x01e0, B:95:0x01e8, B:94:0x01e4, B:96:0x01ec, B:97:0x01f4, B:101:0x0204, B:112:0x021c, B:113:0x022f, B:114:0x0242, B:116:0x0257), top: B:362:0x013e }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0185  */
    /* JADX WARN: Code duplicated, block: B:75:0x018c  */
    /* JADX WARN: Code duplicated, block: B:78:0x019a A[Catch: Exception -> 0x01ca, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ca, blocks: (B:76:0x0190, B:78:0x019a), top: B:356:0x0190 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ce  */
    public final ParsedSong parse(byte[] data, boolean withEvents) {
        long j;
        Iterator it;
        int size;
        double[] dArr;
        int i;
        double[] dArr2;
        int size2;
        int i2;
        ArrayList arrayList;
        int size3;
        long[] jArr;
        int i3;
        long[] jArr2;
        int size4;
        double[] dArr3;
        int i4;
        double[] dArr4;
        long j2;
        ArrayList arrayListArrayListOf;
        double[] dArr5;
        long j3;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Iterator it2;
        ArrayList arrayList5;
        Iterator it3;
        String str;
        ArrayList arrayList6;
        ArrayList arrayList7;
        Iterator it4;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        Iterator it5;
        ArrayList arrayList13;
        ArrayList arrayList14;
        Long l;
        LinkedHashMap linkedHashMap;
        Iterator it6;
        Object next;
        int size5;
        Object next2;
        int size6;
        Map.Entry entry;
        Integer num;
        ArrayList arrayList15;
        Integer numValueOf;
        Object obj;
        C2958Ev c2958Ev;
        ArrayList arrayList16;
        Long l2;
        List<LyricLine> listBuildLyrics;
        MelodyPick melodyPickPickMelody;
        List<LyricLine> alignedLyrics;
        List<LyricLine> list;
        String info;
        Iterator it7;
        Long lValueOf;
        Long l3;
        Long l4;
        long j4;
        LyricLine lyricLine;
        long endMs;
        long jMax;
        long j5;
        Iterator it8;
        Long lValueOf2;
        Long l5;
        Long l6;
        long j6;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        MidiParser midiParser;
        Object next3;
        TimeSignature timeSignature;
        ArrayList arrayList17;
        long[] jArr3;
        int i5;
        HashMap map;
        ArrayList arrayList18;
        boolean z;
        int i6;
        int iM405u8;
        byte[] bArrBytes;
        int i7;
        int i8;
        byte[] data2 = data;
        Intrinsics.checkNotNullParameter(data2, "data");
        int iFindHeader = findHeader(data);
        if (iFindHeader < 0) {
            return null;
        }
        Reader reader = new Reader(data2, iFindHeader + 4);
        int iI32 = reader.i32();
        reader.u16();
        reader.u16();
        int iU16 = reader.u16();
        boolean z2 = (32768 & iU16) != 0;
        int iCoerceAtLeast = z2 ? 1 : RangesKt.coerceAtLeast(iU16, 1);
        double dCoerceAtLeast = z2 ? 1000.0d / ((double) RangesKt.coerceAtLeast((256 - (iU16 >> 8)) * (iU16 & 255), 1)) : 0.0d;
        ArrayList arrayList19 = new ArrayList();
        ArrayList arrayList20 = new ArrayList();
        ArrayList arrayList21 = new ArrayList();
        ArrayList arrayList22 = new ArrayList();
        ArrayList arrayList23 = new ArrayList();
        HashMap map2 = new HashMap();
        int iMax = iFindHeader + 8 + Math.max(iI32, 6);
        int i9 = 0;
        long j7 = 0;
        while (true) {
            int iFindTrack = findTrack(data2, iMax);
            if (iFindTrack >= 0) {
                reader.setP(iFindTrack + 4);
                if (reader.getP() + 4 <= data2.length) {
                    int iI33 = reader.i32();
                    int length = (iI33 < 0 || ((long) reader.getP()) + ((long) iI33) > ((long) data2.length)) ? data2.length : reader.getP() + iI33;
                    Ref.LongRef longRef = new Ref.LongRef();
                    HashMap map3 = new HashMap();
                    int i10 = 0;
                    while (true) {
                        try {
                            if (reader.getP() < length) {
                                int i11 = i10;
                                longRef.element += (long) reader.vlq();
                                int iM405u9 = reader.m405u8();
                                if (iM405u9 < 128) {
                                    reader.setP(reader.getP() - 1);
                                    iM405u9 = i11;
                                } else {
                                    if (iM405u9 >= 240) {
                                        i6 = i11;
                                    }
                                    if (iM405u9 == 255) {
                                        try {
                                            iM405u8 = reader.m405u8();
                                            bArrBytes = reader.bytes(reader.vlq());
                                            if (iM405u8 == 1) {
                                                i5 = length;
                                                map = map3;
                                                arrayList21.add(new C2958Ev(longRef.element, iM405u8, bArrBytes, i9));
                                            } else if (iM405u8 != 3) {
                                                i5 = length;
                                                map = map3;
                                                try {
                                                    if (!map2.containsKey(Integer.valueOf(i9))) {
                                                        map2.put(Integer.valueOf(i9), decode(bArrBytes));
                                                    }
                                                } catch (Exception unused) {
                                                    arrayList18 = arrayList20;
                                                    z = false;
                                                    Set setEntrySet = map.entrySet();
                                                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                                                    for (Object obj2 : CollectionsKt.toList(setEntrySet)) {
                                                        Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                                                        Map.Entry entry2 = (Map.Entry) obj2;
                                                        Object key = entry2.getKey();
                                                        Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
                                                        Integer num2 = (Integer) key;
                                                        Object value = entry2.getValue();
                                                        Intrinsics.checkNotNullExpressionValue(value, "component2(...)");
                                                        arrayList22.add(new C2959Nt(i9, num2.intValue() >> 8, num2.intValue() & 255, ((Long) value).longValue(), longRef.element));
                                                    }
                                                    if (longRef.element > j7) {
                                                        j7 = longRef.element;
                                                    }
                                                    if (z) {
                                                        iMax = reader.getP();
                                                    } else {
                                                        iMax = i5;
                                                    }
                                                    i9++;
                                                    data2 = data;
                                                    arrayList20 = arrayList18;
                                                }
                                            } else if (iM405u8 != 5) {
                                                i5 = length;
                                                map = map3;
                                                arrayList21.add(new C2958Ev(longRef.element, iM405u8, bArrBytes, i9));
                                            } else if (iM405u8 != 47) {
                                                i5 = length;
                                                map = map3;
                                                arrayList18 = arrayList20;
                                                z = true;
                                            } else if (iM405u8 != 81) {
                                                i5 = length;
                                                map = map3;
                                                if (bArrBytes.length == 3 && (i7 = ((bArrBytes[0] & 255) << 16) | ((bArrBytes[1] & 255) << 8) | (bArrBytes[2] & 255)) > 0) {
                                                    arrayList19.add(new long[]{longRef.element, i7});
                                                }
                                            } else if (iM405u8 != 88 && bArrBytes.length >= 2) {
                                                i8 = bArrBytes[0] & 255;
                                                int i12 = bArrBytes[1] & 255;
                                                if (1 <= i8 || i8 >= 33 || i12 < 0 || i12 >= 8) {
                                                    i5 = length;
                                                    map = map3;
                                                } else {
                                                    i5 = length;
                                                    map = map3;
                                                    try {
                                                        arrayList20.add(new long[]{longRef.element, i8, 1 << i12});
                                                    } catch (Exception unused2) {
                                                    }
                                                }
                                            } else {
                                                i5 = length;
                                                map = map3;
                                            }
                                        } catch (Exception unused3) {
                                            i5 = length;
                                            map = map3;
                                        }
                                    } else {
                                        i5 = length;
                                        map = map3;
                                        if (iM405u9 != 240 || iM405u9 == 247) {
                                            arrayList18 = arrayList20;
                                            reader.skip(reader.vlq());
                                        } else if (iM405u9 >= 241) {
                                            switch (iM405u9) {
                                                case 241:
                                                case 243:
                                                    reader.skip(1);
                                                    Unit unit = Unit.INSTANCE;
                                                    break;
                                                case 242:
                                                    reader.skip(2);
                                                    Unit unit2 = Unit.INSTANCE;
                                                    break;
                                                default:
                                                    Unit unit3 = Unit.INSTANCE;
                                                    break;
                                            }
                                        } else {
                                            int i13 = iM405u9 & PsExtractor.VIDEO_STREAM_MASK;
                                            int i14 = iM405u9 & 15;
                                            int iM405u10 = reader.m405u8();
                                            int iM405u11 = (i13 == 192 || i13 == 208) ? 0 : reader.m405u8();
                                            if (i13 == 128) {
                                                arrayList18 = arrayList20;
                                                parse$close(map, arrayList22, i9, i14, iM405u10, longRef.element);
                                                parse$emit(withEvents, arrayList23, longRef, 8, i14, iM405u10, iM405u11);
                                            } else if (i13 != 144) {
                                                if (i13 == 176) {
                                                    parse$emit(withEvents, arrayList23, longRef, 11, i14, iM405u10, iM405u11);
                                                } else if (i13 == 192) {
                                                    parse$emit(withEvents, arrayList23, longRef, 12, i14, iM405u10, 0);
                                                } else if (i13 == 224) {
                                                    parse$emit(withEvents, arrayList23, longRef, 14, i14, iM405u10, iM405u11);
                                                }
                                            } else if (iM405u11 > 0) {
                                                parse$close(map, arrayList22, i9, i14, iM405u10, longRef.element);
                                                arrayList18 = arrayList20;
                                                try {
                                                    map.put(Integer.valueOf((i14 << 8) | iM405u10), Long.valueOf(longRef.element));
                                                    parse$emit(withEvents, arrayList23, longRef, 9, i14, iM405u10, iM405u11);
                                                } catch (Exception unused4) {
                                                }
                                            } else {
                                                arrayList18 = arrayList20;
                                                parse$close(map, arrayList22, i9, i14, iM405u10, longRef.element);
                                                parse$emit(withEvents, arrayList23, longRef, 8, i14, iM405u10, 0);
                                            }
                                        }
                                        arrayList20 = arrayList18;
                                        i10 = i6;
                                        map3 = map;
                                        length = i5;
                                    }
                                    arrayList18 = arrayList20;
                                    arrayList20 = arrayList18;
                                    i10 = i6;
                                    map3 = map;
                                    length = i5;
                                }
                                i6 = iM405u9;
                                if (iM405u9 == 255) {
                                    iM405u8 = reader.m405u8();
                                    bArrBytes = reader.bytes(reader.vlq());
                                    if (iM405u8 == 1) {
                                        i5 = length;
                                        map = map3;
                                        arrayList21.add(new C2958Ev(longRef.element, iM405u8, bArrBytes, i9));
                                    } else if (iM405u8 != 3) {
                                        i5 = length;
                                        map = map3;
                                        if (!map2.containsKey(Integer.valueOf(i9))) {
                                            map2.put(Integer.valueOf(i9), decode(bArrBytes));
                                        }
                                    } else if (iM405u8 != 5) {
                                        i5 = length;
                                        map = map3;
                                        arrayList21.add(new C2958Ev(longRef.element, iM405u8, bArrBytes, i9));
                                    } else if (iM405u8 != 47) {
                                        i5 = length;
                                        map = map3;
                                        arrayList18 = arrayList20;
                                        z = true;
                                    } else if (iM405u8 != 81) {
                                        i5 = length;
                                        map = map3;
                                        if (bArrBytes.length == 3) {
                                            arrayList19.add(new long[]{longRef.element, i7});
                                        }
                                    } else if (iM405u8 != 88) {
                                        i5 = length;
                                        map = map3;
                                    } else {
                                        i8 = bArrBytes[0] & 255;
                                        int i15 = bArrBytes[1] & 255;
                                        if (1 <= i8) {
                                            i5 = length;
                                            map = map3;
                                        } else {
                                            i5 = length;
                                            map = map3;
                                        }
                                    }
                                } else {
                                    i5 = length;
                                    map = map3;
                                    if (iM405u9 != 240) {
                                        arrayList18 = arrayList20;
                                        reader.skip(reader.vlq());
                                    } else {
                                        arrayList18 = arrayList20;
                                        reader.skip(reader.vlq());
                                    }
                                    arrayList20 = arrayList18;
                                    i10 = i6;
                                    map3 = map;
                                    length = i5;
                                }
                                arrayList18 = arrayList20;
                                arrayList20 = arrayList18;
                                i10 = i6;
                                map3 = map;
                                length = i5;
                            } else {
                                i5 = length;
                                map = map3;
                                arrayList18 = arrayList20;
                                z = false;
                            }
                        } catch (Exception unused5) {
                        }
                        Set setEntrySet2 = map.entrySet();
                        Intrinsics.checkNotNullExpressionValue(setEntrySet2, "<get-entries>(...)");
                        while (r7.hasNext()) {
                            Intrinsics.checkNotNullExpressionValue(obj2, "next(...)");
                            Map.Entry entry3 = (Map.Entry) obj2;
                            Object key2 = entry3.getKey();
                            Intrinsics.checkNotNullExpressionValue(key2, "component1(...)");
                            Integer num3 = (Integer) key2;
                            Object value2 = entry3.getValue();
                            Intrinsics.checkNotNullExpressionValue(value2, "component2(...)");
                            arrayList22.add(new C2959Nt(i9, num3.intValue() >> 8, num3.intValue() & 255, ((Long) value2).longValue(), longRef.element));
                        }
                        if (longRef.element > j7) {
                            j7 = longRef.element;
                        }
                        if (z) {
                            iMax = reader.getP();
                        } else {
                            iMax = i5;
                        }
                        i9++;
                        data2 = data;
                        arrayList20 = arrayList18;
                    }
                }
            }
        }
        ArrayList arrayList24 = arrayList20;
        ArrayList arrayList25 = arrayList19;
        if (arrayList25.size() > 1) {
            CollectionsKt.sortWith(arrayList25, new Comparator() { // from class: com.midioke.app.midi.MidiParser$parse$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((long[]) t)[0]), Long.valueOf(((long[]) t2)[0]));
                }
            });
        }
        ArrayList arrayList26 = new ArrayList();
        ArrayList arrayList27 = new ArrayList();
        if (arrayList19.isEmpty()) {
            j = 0;
        } else {
            j = 0;
            if (((long[]) arrayList19.get(0))[0] > 0) {
            }
            it = arrayList19.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Object next4 = it.next();
                Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                jArr3 = (long[]) next4;
                if (!(!arrayList26.isEmpty()) && ((Number) CollectionsKt.last((List) arrayList26)).longValue() == jArr3[0]) {
                    arrayList27.set(CollectionsKt.getLastIndex(arrayList27), Long.valueOf(jArr3[1]));
                    Unit unit4 = Unit.INSTANCE;
                } else {
                    arrayList26.add(Long.valueOf(jArr3[0]));
                    Boolean.valueOf(arrayList27.add(Long.valueOf(jArr3[1])));
                }
            }
            size = arrayList26.size();
            dArr = new double[size];
            for (i = 0; i < size; i++) {
                dArr[i] = ((Number) arrayList27.get(i)).doubleValue() / (((double) iCoerceAtLeast) * 1000.0d);
            }
            dArr2 = new double[arrayList26.size()];
            size2 = arrayList26.size();
            i2 = 1;
            while (i2 < size2) {
                int i16 = i2 - 1;
                double d = dArr2[i16];
                long jLongValue = ((Number) arrayList26.get(i2)).longValue();
                Object obj3 = arrayList26.get(i16);
                Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                dArr2[i2] = d + ((jLongValue - ((Number) obj3).longValue()) * dArr[i16]);
                i2++;
                arrayList22 = arrayList22;
            }
            arrayList = arrayList22;
            if (z2) {
                jArr = new long[]{0};
            } else {
                size3 = arrayList26.size();
                jArr = new long[size3];
                for (i3 = 0; i3 < size3; i3++) {
                    jArr[i3] = MathKt.roundToLong(dArr2[i3]);
                }
            }
            jArr2 = jArr;
            if (z2) {
                dArr4 = new double[]{500.0d};
            } else {
                size4 = arrayList26.size();
                dArr3 = new double[size4];
                for (i4 = 0; i4 < size4; i4++) {
                    dArr3[i4] = ((Number) arrayList27.get(i4)).doubleValue() / 1000.0d;
                }
                dArr4 = dArr3;
            }
            j2 = 0;
            arrayListArrayListOf = CollectionsKt.arrayListOf(new TimeSignature(0L, 4, 4));
            for (long[] jArr4 : CollectionsKt.sortedWith(arrayList24, new Comparator() { // from class: com.midioke.app.midi.MidiParser$parse$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((long[]) t)[0]), Long.valueOf(((long[]) t2)[0]));
                }
            })) {
                long j8 = j2;
                ArrayList arrayList28 = arrayList21;
                double[] dArr6 = dArr;
                timeSignature = new TimeSignature(parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr, jArr4[0]), (int) jArr4[1], (int) jArr4[2]);
                arrayList17 = arrayListArrayListOf;
                if (((TimeSignature) CollectionsKt.last((List) arrayList17)).getStartMs() == timeSignature.getStartMs()) {
                    arrayListArrayListOf.set(CollectionsKt.getLastIndex(arrayList17), timeSignature);
                    Unit unit5 = Unit.INSTANCE;
                } else {
                    Boolean.valueOf(arrayListArrayListOf.add(timeSignature));
                }
                j2 = j8;
                arrayList21 = arrayList28;
                dArr = dArr6;
            }
            dArr5 = dArr;
            j3 = j2;
            arrayList2 = arrayList21;
            arrayList3 = new ArrayList();
            for (Object obj4 : arrayList2) {
                if (((C2958Ev) obj4).getType() == 1) {
                    arrayList3.add(obj4);
                }
            }
            ArrayList arrayList29 = arrayList3;
            arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList29, 10));
            it2 = arrayList29.iterator();
            while (it2.hasNext()) {
                arrayList4.add(INSTANCE.decode(((C2958Ev) it2.next()).getData()));
            }
            arrayList5 = new ArrayList();
            it3 = arrayList4.iterator();
            while (true) {
                str = "@";
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (StringsKt.startsWith$default((String) next3, "@", false, 2, (Object) null)) {
                        arrayList5.add(next3);
                    }
                } else {
                    arrayList6 = new ArrayList();
                    for (Object obj5 : arrayList5) {
                        if (StringsKt.startsWith$default((String) obj5, "@T", false, 2, (Object) null)) {
                            arrayList6.add(obj5);
                        }
                    }
                    ArrayList arrayList30 = arrayList6;
                    arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList30, 10));
                    it4 = arrayList30.iterator();
                    while (it4.hasNext()) {
                        String strSubstring = ((String) it4.next()).substring(2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        arrayList7.add(StringsKt.trim((CharSequence) strSubstring).toString());
                    }
                    arrayList8 = new ArrayList();
                    for (Object obj6 : arrayList7) {
                        if (((String) obj6).length() > 0) {
                            arrayList8.add(obj6);
                        }
                    }
                    ArrayList arrayList31 = arrayList8;
                    String str2 = (String) CollectionsKt.getOrNull(arrayList31, 0);
                    String str3 = (String) CollectionsKt.getOrNull(arrayList31, 1);
                    arrayList9 = new ArrayList();
                    for (Object obj7 : arrayList2) {
                        if (((C2958Ev) obj7).getType() == 5) {
                            arrayList9.add(obj7);
                        }
                    }
                    arrayList10 = new ArrayList();
                    arrayList11 = new ArrayList();
                    for (Object obj8 : arrayList9) {
                        midiParser = INSTANCE;
                        if (midiParser.isInstrumentalCue(midiParser.decode(((C2958Ev) obj8).getData()))) {
                            arrayList10.add(obj8);
                        } else {
                            arrayList11.add(obj8);
                        }
                    }
                    Pair pair = new Pair(arrayList10, arrayList11);
                    Iterable iterable = (Iterable) pair.getFirst();
                    arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
                    it5 = iterable.iterator();
                    while (it5.hasNext()) {
                        arrayList12.add(Long.valueOf(parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, ((C2958Ev) it5.next()).getTick())));
                        str = str;
                    }
                    String str4 = str;
                    List listSorted = CollectionsKt.sorted(CollectionsKt.distinct(arrayList12));
                    arrayList13 = (List) pair.getSecond();
                    if (arrayList13.size() >= 5) {
                        l = null;
                    } else {
                        arrayList14 = new ArrayList();
                        for (Object obj9 : arrayList2) {
                            c2958Ev = (C2958Ev) obj9;
                            if (c2958Ev.getType() == 1 && !StringsKt.startsWith$default(INSTANCE.decode(c2958Ev.getData()), str4, false, 2, (Object) null)) {
                                arrayList14.add(obj9);
                            }
                        }
                        l = null;
                        ArrayList arrayList32 = arrayList14;
                        linkedHashMap = new LinkedHashMap();
                        for (Object obj10 : arrayList32) {
                            numValueOf = Integer.valueOf(((C2958Ev) obj10).getTrack());
                            obj = linkedHashMap.get(numValueOf);
                            if (obj == null) {
                                obj = (List) new ArrayList();
                                linkedHashMap.put(numValueOf, obj);
                            }
                            ((List) obj).add(obj10);
                        }
                        it6 = linkedHashMap.entrySet().iterator();
                        if (it6.hasNext()) {
                            next = it6.next();
                            if (it6.hasNext()) {
                                size5 = ((List) ((Map.Entry) next).getValue()).size();
                                do {
                                    next2 = it6.next();
                                    size6 = ((List) ((Map.Entry) next2).getValue()).size();
                                    if (size5 < size6) {
                                        next = next2;
                                        size5 = size6;
                                    }
                                } while (it6.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        entry = (Map.Entry) next;
                        if (entry != null) {
                            num = (Integer) entry.getKey();
                        } else {
                            num = null;
                        }
                        arrayList15 = new ArrayList();
                        for (Object obj11 : arrayList32) {
                            int track = ((C2958Ev) obj11).getTrack();
                            if (num != null && track == num.intValue()) {
                                arrayList15.add(obj11);
                            }
                        }
                        arrayList13 = arrayList15;
                    }
                    List<C2958Ev> listSortedWith = CollectionsKt.sortedWith(arrayList13, new Comparator() { // from class: com.midioke.app.midi.MidiParser$parse$$inlined$sortedBy$2
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Long.valueOf(((MidiParser.C2958Ev) t).getTick()), Long.valueOf(((MidiParser.C2958Ev) t2).getTick()));
                        }
                    });
                    arrayList16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith, 10));
                    for (C2958Ev c2958Ev2 : listSortedWith) {
                        arrayList16.add(new Triple(Long.valueOf(parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, c2958Ev2.getTick())), INSTANCE.decode(c2958Ev2.getData()), Long.valueOf(c2958Ev2.getTick())));
                        l = l;
                    }
                    l2 = l;
                    listBuildLyrics = buildLyrics(arrayList16);
                    boolean zLyricTimingReliable = lyricTimingReliable(listBuildLyrics);
                    melodyPickPickMelody = pickMelody(arrayList, map2, listBuildLyrics, new MidiParser$parse$pick$1(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5));
                    alignedLyrics = melodyPickPickMelody.getAlignedLyrics();
                    if (alignedLyrics == null) {
                        list = listBuildLyrics;
                    } else {
                        list = alignedLyrics;
                    }
                    if (!(!listBuildLyrics.isEmpty()) && !zLyricTimingReliable) {
                        info = "Lyric timestamps are missing or malformed: timing is only estimated (no count-in)";
                    } else if (melodyPickPickMelody.getChannel() >= 0) {
                        info = "Melody channel " + (melodyPickPickMelody.getChannel() + 1) + " · lyrics follow the MIDI file's own timestamps";
                    } else if (melodyPickPickMelody.getInfo().length() > 0) {
                        info = melodyPickPickMelody.getInfo();
                    } else {
                        info = "Lyrics follow the MIDI file's own timestamps";
                    }
                    String str5 = info;
                    ArrayList arrayList33 = arrayList;
                    it7 = arrayList33.iterator();
                    if (it7.hasNext()) {
                        lValueOf = Long.valueOf(((C2959Nt) it7.next()).getOff());
                        while (true) {
                            l3 = lValueOf;
                            while (true) {
                                if (it7.hasNext()) {
                                    lValueOf = Long.valueOf(((C2959Nt) it7.next()).getOff());
                                    if (l3.compareTo(lValueOf) < 0) {
                                    }
                                }
                            }
                        }
                    } else {
                        l3 = l2;
                    }
                    l4 = l3;
                    if (l4 != null) {
                        j4 = parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, l4.longValue());
                    } else {
                        j4 = j3;
                    }
                    lyricLine = (LyricLine) CollectionsKt.lastOrNull((List) list);
                    if (lyricLine != null) {
                        endMs = lyricLine.getEndMs();
                    } else {
                        endMs = j3;
                    }
                    jMax = Math.max(j4, endMs);
                    if (jMax > j3) {
                        j5 = jMax + 1000;
                    } else {
                        j5 = parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, j7);
                    }
                    long j9 = j5;
                    it8 = arrayList33.iterator();
                    if (it8.hasNext()) {
                        lValueOf2 = Long.valueOf(((C2959Nt) it8.next()).getOn());
                        while (true) {
                            l5 = lValueOf2;
                            while (true) {
                                if (it8.hasNext()) {
                                    lValueOf2 = Long.valueOf(((C2959Nt) it8.next()).getOn());
                                    if (l5.compareTo(lValueOf2) > 0) {
                                    }
                                }
                            }
                        }
                    } else {
                        l5 = l2;
                    }
                    l6 = l5;
                    if (l6 != null) {
                        j6 = parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, l6.longValue());
                    } else {
                        j6 = j3;
                    }
                    long[] jArrBuildBeatGrid = buildBeatGrid(j9, iCoerceAtLeast, z2, jArr2, dArr4, new MidiParser$parse$beatGrid$1(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5));
                    iArr = new int[0];
                    iArr2 = new int[0];
                    if (withEvents || !(!arrayList23.isEmpty())) {
                        iArr3 = iArr;
                        iArr4 = iArr2;
                    } else {
                        List listSortedWith2 = CollectionsKt.sortedWith(arrayList23, new Comparator() { // from class: com.midioke.app.midi.MidiParser$parse$$inlined$sortedBy$3
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t, T t2) {
                                return ComparisonsKt.compareValues(Long.valueOf(((MidiParser.C2957Cm) t).getTick()), Long.valueOf(((MidiParser.C2957Cm) t2).getTick()));
                            }
                        });
                        int size7 = listSortedWith2.size();
                        int[] iArr5 = new int[size7];
                        for (int i17 = 0; i17 < size7; i17++) {
                            iArr5[i17] = (int) RangesKt.coerceIn(parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, ((C2957Cm) listSortedWith2.get(i17)).getTick()), 0L, 2147483647L);
                        }
                        int size8 = listSortedWith2.size();
                        int[] iArr6 = new int[size8];
                        for (int i18 = 0; i18 < size8; i18++) {
                            iArr6[i18] = ((C2957Cm) listSortedWith2.get(i18)).getPack();
                        }
                        iArr3 = iArr5;
                        iArr4 = iArr6;
                    }
                    return new ParsedSong(j9, str2, str3, list, melodyPickPickMelody.getNotes(), melodyPickPickMelody.getChannel(), jArr2, dArr4, jArrBuildBeatGrid, str5, j6, zLyricTimingReliable, iArr3, iArr4, CollectionsKt.toLongArray(listSorted), arrayListArrayListOf);
                }
            }
        }
        arrayList26.add(Long.valueOf(j));
        arrayList27.add(500000L);
        it = arrayList19.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next5 = it.next();
            Intrinsics.checkNotNullExpressionValue(next5, "next(...)");
            jArr3 = (long[]) next5;
            if (!(!arrayList26.isEmpty())) {
            }
            arrayList26.add(Long.valueOf(jArr3[0]));
            Boolean.valueOf(arrayList27.add(Long.valueOf(jArr3[1])));
        }
        size = arrayList26.size();
        dArr = new double[size];
        while (i < size) {
            dArr[i] = ((Number) arrayList27.get(i)).doubleValue() / (((double) iCoerceAtLeast) * 1000.0d);
        }
        dArr2 = new double[arrayList26.size()];
        size2 = arrayList26.size();
        i2 = 1;
        while (i2 < size2) {
            int i19 = i2 - 1;
            double d2 = dArr2[i19];
            long jLongValue2 = ((Number) arrayList26.get(i2)).longValue();
            Object obj12 = arrayList26.get(i19);
            Intrinsics.checkNotNullExpressionValue(obj12, "get(...)");
            dArr2[i2] = d2 + ((jLongValue2 - ((Number) obj12).longValue()) * dArr[i19]);
            i2++;
            arrayList22 = arrayList22;
        }
        arrayList = arrayList22;
        if (z2) {
            jArr = new long[]{0};
        } else {
            size3 = arrayList26.size();
            jArr = new long[size3];
            while (i3 < size3) {
                jArr[i3] = MathKt.roundToLong(dArr2[i3]);
            }
        }
        jArr2 = jArr;
        if (z2) {
            dArr4 = new double[]{500.0d};
        } else {
            size4 = arrayList26.size();
            dArr3 = new double[size4];
            while (i4 < size4) {
                dArr3[i4] = ((Number) arrayList27.get(i4)).doubleValue() / 1000.0d;
            }
            dArr4 = dArr3;
        }
        j2 = 0;
        arrayListArrayListOf = CollectionsKt.arrayListOf(new TimeSignature(0L, 4, 4));
        while (r0.hasNext()) {
            long j10 = j2;
            ArrayList arrayList210 = arrayList21;
            double[] dArr7 = dArr;
            timeSignature = new TimeSignature(parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr, jArr4[0]), (int) jArr4[1], (int) jArr4[2]);
            arrayList17 = arrayListArrayListOf;
            if (((TimeSignature) CollectionsKt.last((List) arrayList17)).getStartMs() == timeSignature.getStartMs()) {
                arrayListArrayListOf.set(CollectionsKt.getLastIndex(arrayList17), timeSignature);
                Unit unit6 = Unit.INSTANCE;
            } else {
                Boolean.valueOf(arrayListArrayListOf.add(timeSignature));
            }
            j2 = j10;
            arrayList21 = arrayList210;
            dArr = dArr7;
        }
        dArr5 = dArr;
        j3 = j2;
        arrayList2 = arrayList21;
        arrayList3 = new ArrayList();
        while (r3.hasNext()) {
            if (((C2958Ev) obj4).getType() == 1) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList211 = arrayList3;
        arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList211, 10));
        it2 = arrayList211.iterator();
        while (it2.hasNext()) {
            arrayList4.add(INSTANCE.decode(((C2958Ev) it2.next()).getData()));
        }
        arrayList5 = new ArrayList();
        it3 = arrayList4.iterator();
        while (true) {
            str = "@";
            if (it3.hasNext()) {
                next3 = it3.next();
                if (StringsKt.startsWith$default((String) next3, "@", false, 2, (Object) null)) {
                    arrayList5.add(next3);
                }
            } else {
                arrayList6 = new ArrayList();
                while (r1.hasNext()) {
                    if (StringsKt.startsWith$default((String) obj5, "@T", false, 2, (Object) null)) {
                        arrayList6.add(obj5);
                    }
                }
                ArrayList arrayList34 = arrayList6;
                arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList34, 10));
                it4 = arrayList34.iterator();
                while (it4.hasNext()) {
                    String strSubstring2 = ((String) it4.next()).substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    arrayList7.add(StringsKt.trim((CharSequence) strSubstring2).toString());
                }
                arrayList8 = new ArrayList();
                while (r1.hasNext()) {
                    if (((String) obj6).length() > 0) {
                        arrayList8.add(obj6);
                    }
                }
                ArrayList arrayList35 = arrayList8;
                String str6 = (String) CollectionsKt.getOrNull(arrayList35, 0);
                String str7 = (String) CollectionsKt.getOrNull(arrayList35, 1);
                arrayList9 = new ArrayList();
                while (r3.hasNext()) {
                    if (((C2958Ev) obj7).getType() == 5) {
                        arrayList9.add(obj7);
                    }
                }
                arrayList10 = new ArrayList();
                arrayList11 = new ArrayList();
                while (r1.hasNext()) {
                    midiParser = INSTANCE;
                    if (midiParser.isInstrumentalCue(midiParser.decode(((C2958Ev) obj8).getData()))) {
                        arrayList10.add(obj8);
                    } else {
                        arrayList11.add(obj8);
                    }
                }
                Pair pair2 = new Pair(arrayList10, arrayList11);
                Iterable iterable2 = (Iterable) pair2.getFirst();
                arrayList12 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                it5 = iterable2.iterator();
                while (it5.hasNext()) {
                    arrayList12.add(Long.valueOf(parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, ((C2958Ev) it5.next()).getTick())));
                    str = str;
                }
                String str8 = str;
                List listSorted2 = CollectionsKt.sorted(CollectionsKt.distinct(arrayList12));
                arrayList13 = (List) pair2.getSecond();
                if (arrayList13.size() >= 5) {
                    l = null;
                } else {
                    arrayList14 = new ArrayList();
                    while (r0.hasNext()) {
                        c2958Ev = (C2958Ev) obj9;
                        if (c2958Ev.getType() == 1) {
                            arrayList14.add(obj9);
                        }
                    }
                    l = null;
                    ArrayList arrayList36 = arrayList14;
                    linkedHashMap = new LinkedHashMap();
                    while (r3.hasNext()) {
                        numValueOf = Integer.valueOf(((C2958Ev) obj10).getTrack());
                        obj = linkedHashMap.get(numValueOf);
                        if (obj == null) {
                            obj = (List) new ArrayList();
                            linkedHashMap.put(numValueOf, obj);
                        }
                        ((List) obj).add(obj10);
                    }
                    it6 = linkedHashMap.entrySet().iterator();
                    if (it6.hasNext()) {
                        next = null;
                    } else {
                        next = it6.next();
                        if (it6.hasNext()) {
                            size5 = ((List) ((Map.Entry) next).getValue()).size();
                            do {
                                next2 = it6.next();
                                size6 = ((List) ((Map.Entry) next2).getValue()).size();
                                if (size5 < size6) {
                                    next = next2;
                                    size5 = size6;
                                }
                            } while (it6.hasNext());
                        }
                    }
                    entry = (Map.Entry) next;
                    if (entry != null) {
                        num = (Integer) entry.getKey();
                    } else {
                        num = null;
                    }
                    arrayList15 = new ArrayList();
                    while (r1.hasNext()) {
                        int track2 = ((C2958Ev) obj11).getTrack();
                        if (num != null) {
                            arrayList15.add(obj11);
                        }
                    }
                    arrayList13 = arrayList15;
                }
                List<C2958Ev> listSortedWith3 = CollectionsKt.sortedWith(arrayList13, new Comparator() { // from class: com.midioke.app.midi.MidiParser$parse$$inlined$sortedBy$2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((MidiParser.C2958Ev) t).getTick()), Long.valueOf(((MidiParser.C2958Ev) t2).getTick()));
                    }
                });
                arrayList16 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSortedWith3, 10));
                while (r0.hasNext()) {
                    arrayList16.add(new Triple(Long.valueOf(parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, c2958Ev2.getTick())), INSTANCE.decode(c2958Ev2.getData()), Long.valueOf(c2958Ev2.getTick())));
                    l = l;
                }
                l2 = l;
                listBuildLyrics = buildLyrics(arrayList16);
                boolean zLyricTimingReliable2 = lyricTimingReliable(listBuildLyrics);
                melodyPickPickMelody = pickMelody(arrayList, map2, listBuildLyrics, new MidiParser$parse$pick$1(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5));
                alignedLyrics = melodyPickPickMelody.getAlignedLyrics();
                if (alignedLyrics == null) {
                    list = listBuildLyrics;
                } else {
                    list = alignedLyrics;
                }
                if (!(!listBuildLyrics.isEmpty())) {
                    if (melodyPickPickMelody.getChannel() >= 0) {
                        info = "Melody channel " + (melodyPickPickMelody.getChannel() + 1) + " · lyrics follow the MIDI file's own timestamps";
                    } else if (melodyPickPickMelody.getInfo().length() > 0) {
                        info = melodyPickPickMelody.getInfo();
                    } else {
                        info = "Lyrics follow the MIDI file's own timestamps";
                    }
                } else if (melodyPickPickMelody.getChannel() >= 0) {
                    info = "Melody channel " + (melodyPickPickMelody.getChannel() + 1) + " · lyrics follow the MIDI file's own timestamps";
                } else if (melodyPickPickMelody.getInfo().length() > 0) {
                    info = melodyPickPickMelody.getInfo();
                } else {
                    info = "Lyrics follow the MIDI file's own timestamps";
                }
                String str9 = info;
                ArrayList arrayList37 = arrayList;
                it7 = arrayList37.iterator();
                if (it7.hasNext()) {
                    l3 = l2;
                } else {
                    lValueOf = Long.valueOf(((C2959Nt) it7.next()).getOff());
                    while (true) {
                        l3 = lValueOf;
                        while (true) {
                            if (it7.hasNext()) {
                                lValueOf = Long.valueOf(((C2959Nt) it7.next()).getOff());
                                if (l3.compareTo(lValueOf) < 0) {
                                }
                            }
                        }
                    }
                }
                l4 = l3;
                if (l4 != null) {
                    j4 = parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, l4.longValue());
                } else {
                    j4 = j3;
                }
                lyricLine = (LyricLine) CollectionsKt.lastOrNull((List) list);
                if (lyricLine != null) {
                    endMs = lyricLine.getEndMs();
                } else {
                    endMs = j3;
                }
                jMax = Math.max(j4, endMs);
                if (jMax > j3) {
                    j5 = jMax + 1000;
                } else {
                    j5 = parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, j7);
                }
                long j11 = j5;
                it8 = arrayList37.iterator();
                if (it8.hasNext()) {
                    l5 = l2;
                } else {
                    lValueOf2 = Long.valueOf(((C2959Nt) it8.next()).getOn());
                    while (true) {
                        l5 = lValueOf2;
                        while (true) {
                            if (it8.hasNext()) {
                                lValueOf2 = Long.valueOf(((C2959Nt) it8.next()).getOn());
                                if (l5.compareTo(lValueOf2) > 0) {
                                }
                            }
                        }
                    }
                }
                l6 = l5;
                if (l6 != null) {
                    j6 = parse$ms(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5, l6.longValue());
                } else {
                    j6 = j3;
                }
                long[] jArrBuildBeatGrid2 = buildBeatGrid(j11, iCoerceAtLeast, z2, jArr2, dArr4, new MidiParser$parse$beatGrid$1(z2, dCoerceAtLeast, arrayList26, dArr2, dArr5));
                iArr = new int[0];
                iArr2 = new int[0];
                if (withEvents) {
                    iArr3 = iArr;
                    iArr4 = iArr2;
                } else {
                    iArr3 = iArr;
                    iArr4 = iArr2;
                }
                return new ParsedSong(j11, str6, str7, list, melodyPickPickMelody.getNotes(), melodyPickPickMelody.getChannel(), jArr2, dArr4, jArrBuildBeatGrid2, str9, j6, zLyricTimingReliable2, iArr3, iArr4, CollectionsKt.toLongArray(listSorted2), arrayListArrayListOf);
            }
        }
    }

    private static final void parse$close(HashMap<Integer, Long> map, ArrayList<C2959Nt> arrayList, int i, int i2, int i3, long j) {
        Long lRemove = map.remove(Integer.valueOf((i2 << 8) | i3));
        if (lRemove != null) {
            arrayList.add(new C2959Nt(i, i2, i3, lRemove.longValue(), j));
        }
    }

    private static final void parse$emit(boolean z, ArrayList<C2957Cm> arrayList, Ref.LongRef longRef, int i, int i2, int i3, int i4) {
        if (z) {
            arrayList.add(new C2957Cm(longRef.element, (i << 24) | (i2 << 16) | ((i3 & WorkQueueKt.MASK) << 8) | (i4 & WorkQueueKt.MASK)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long parse$ms(boolean z, double d, ArrayList<Long> arrayList, double[] dArr, double[] dArr2, long j) {
        if (z) {
            return MathKt.roundToLong(j * d);
        }
        int iBinarySearch$default = CollectionsKt.binarySearch$default(arrayList, Long.valueOf(j), 0, 0, 6, (Object) null);
        if (iBinarySearch$default < 0) {
            iBinarySearch$default = (-iBinarySearch$default) - 2;
        }
        if (iBinarySearch$default < 0) {
            iBinarySearch$default = 0;
        }
        double d2 = dArr[iBinarySearch$default];
        Long l = arrayList.get(iBinarySearch$default);
        Intrinsics.checkNotNullExpressionValue(l, "get(...)");
        return MathKt.roundToLong(d2 + ((j - l.longValue()) * dArr2[iBinarySearch$default]));
    }

    private final boolean lyricTimingReliable(List<LyricLine> lines) {
        ArrayList arrayList = new ArrayList();
        Iterator<LyricLine> it = lines.iterator();
        while (it.hasNext()) {
            Iterator<C2960Sy> it2 = it.next().getSyl().iterator();
            while (it2.hasNext()) {
                arrayList.add(Long.valueOf(it2.next().getStartMs()));
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        if (arrayList.size() == 1) {
            return true;
        }
        int size = CollectionsKt.toHashSet(arrayList).size();
        return size >= 2 && ((double) size) >= ((double) arrayList.size()) * 0.5d;
    }

    private final long[] buildBeatGrid(long durationMs, int ppq, boolean smpte, long[] tempoStarts, double[] tempoBeats, Function1<? super Long, Long> ms) {
        if (smpte) {
            int iCoerceIn = (int) RangesKt.coerceIn((durationMs / 500) + 1, 1L, 20000L);
            long[] jArr = new long[iCoerceIn];
            for (int i = 0; i < iCoerceIn; i++) {
                jArr[i] = ((long) i) * 500;
            }
            return jArr;
        }
        ArrayList arrayList = new ArrayList();
        long j = 0;
        while (arrayList.size() < 20000) {
            long jLongValue = ms.invoke(Long.valueOf(j)).longValue();
            arrayList.add(Long.valueOf(jLongValue));
            if (jLongValue > durationMs) {
                break;
            }
            j += (long) ppq;
        }
        if (arrayList.size() < 2) {
            Long l = (Long) CollectionsKt.firstOrNull((List) arrayList);
            arrayList.add(Long.valueOf((l != null ? l.longValue() : 0L) + 500));
        }
        return CollectionsKt.toLongArray(arrayList);
    }

    private final List<LyricLine> buildLyrics(List<Triple<Long, String, Long>> src) {
        int i;
        int i2;
        Raw raw;
        String str;
        boolean z;
        ArrayList arrayList = new ArrayList();
        Iterator<Triple<Long, String, Long>> it = src.iterator();
        int i3 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Triple<Long, String, Long> next = it.next();
            long jLongValue = next.component1().longValue();
            String strComponent2 = next.component2();
            if (StringsKt.startsWith$default(strComponent2, InternalZipConstants.ZIP_FILE_SEPARATOR, false, 2, (Object) null) || StringsKt.startsWith$default(strComponent2, "\\", false, 2, (Object) null) || StringsKt.startsWith$default(strComponent2, Marker.ANY_NON_NULL_MARKER, false, 2, (Object) null)) {
                String strSubstring = strComponent2.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                str = strSubstring;
                z2 = true;
            } else {
                str = strComponent2;
            }
            if (StringsKt.startsWith$default(str, "\n", false, 2, (Object) null) || StringsKt.startsWith$default(str, "\r", false, 2, (Object) null)) {
                z2 = true;
            }
            boolean z4 = StringsKt.endsWith$default(str, "\n", false, 2, (Object) null) || StringsKt.endsWith$default(str, "\r", false, 2, (Object) null);
            String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, "\r\n", AnsiRenderer.CODE_TEXT_SEPARATOR, false, 4, (Object) null), '\r', ' ', false, 4, (Object) null), '\n', ' ', false, 4, (Object) null);
            if (z4) {
                strReplace$default = StringsKt.trimEnd((CharSequence) strReplace$default).toString();
                z = true;
            } else {
                z = false;
            }
            String str2 = strReplace$default;
            if (str2.length() == 0) {
                z2 = z2 ? true : z;
            } else if (StringsKt.isBlank(str2)) {
                Raw raw2 = (Raw) CollectionsKt.lastOrNull((List) arrayList);
                if (raw2 != null) {
                    raw2.setText(raw2.getText() + ((Object) strReplace$default));
                }
                if (z2) {
                }
            } else {
                arrayList.add(new Raw(jLongValue, strReplace$default, z2));
                if (z2) {
                    z2 = z;
                    z3 = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList<Raw> arrayList2 = arrayList;
        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
            i2 = 0;
        } else {
            i2 = 0;
            for (Raw raw3 : arrayList2) {
                if (StringsKt.startsWith$default(raw3.getText(), AnsiRenderer.CODE_TEXT_SEPARATOR, false, 2, (Object) null) || StringsKt.endsWith$default(raw3.getText(), AnsiRenderer.CODE_TEXT_SEPARATOR, false, 2, (Object) null)) {
                    i2++;
                    if (i2 < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        if (i2 < ((double) arrayList.size()) * 0.1d) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Integer.valueOf(((Raw) it2.next()).getText().length()));
            }
            if (CollectionsKt.averageOfInt(arrayList3) > 3.0d) {
                for (Raw raw4 : arrayList2) {
                    raw4.setText(raw4.getText() + AnsiRenderer.CODE_TEXT_SEPARATOR);
                }
            }
        }
        ArrayList<List> arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
        int length = 0;
        while (it3.hasNext()) {
            Object next2 = it3.next();
            Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
            Raw raw5 = (Raw) next2;
            Raw raw6 = (Raw) CollectionsKt.lastOrNull((List) arrayList5);
            boolean z5 = (z3 || raw6 == null || (raw5.getMs() - raw6.getMs() <= 1800 && (length <= 34 || !StringsKt.endsWith$default(raw6.getText(), AnsiRenderer.CODE_TEXT_SEPARATOR, false, 2, (Object) null)))) ? false : true;
            if ((raw5.getBrk() || z5) && (!arrayList5.isEmpty())) {
                arrayList4.add(arrayList5);
                arrayList5 = new ArrayList();
                length = 0;
            }
            arrayList5.add(raw5);
            length += raw5.getText().length();
        }
        if (!arrayList5.isEmpty()) {
            arrayList4.add(arrayList5);
        }
        ArrayList arrayList6 = new ArrayList();
        int i4 = 0;
        for (List<Raw> list : arrayList4) {
            i4 += i;
            List list2 = (List) CollectionsKt.getOrNull(arrayList4, i4);
            long ms = (list2 == null || (raw = (Raw) CollectionsKt.first(list2)) == null) ? Long.MAX_VALUE : raw.getMs();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList7 = new ArrayList();
            int i5 = i3;
            for (Raw raw7 : list) {
                int i6 = i5 + 1;
                String text = raw7.getText();
                if (i5 == 0) {
                    text = StringsKt.trimStart((CharSequence) text).toString();
                }
                if (i5 == CollectionsKt.getLastIndex(list)) {
                    text = StringsKt.trimEnd((CharSequence) text).toString();
                }
                if (text.length() == 0) {
                    sb = sb;
                    i6 = i6;
                } else {
                    int length2 = sb.length();
                    sb.append(text);
                    long ms2 = i5 < CollectionsKt.getLastIndex(list) ? ((Raw) list.get(i6)).getMs() : RangesKt.coerceAtLeast(Math.min(ms, ((long) 1400) + raw7.getMs()), ((long) ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION) + raw7.getMs());
                    arrayList7.add(new C2960Sy(raw7.getMs(), ms2 <= raw7.getMs() ? raw7.getMs() + ((long) MenuKt.InTransitionDuration) : ms2, length2, sb.length()));
                }
                sb = sb;
                i5 = i6;
            }
            StringBuilder sb2 = sb;
            if (!arrayList7.isEmpty()) {
                String string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                arrayList6.add(new LyricLine(string, arrayList7));
            }
            i = 1;
            i3 = 0;
        }
        return arrayList6;
    }

    private final MelodyPick pickMelody(List<C2959Nt> notes, Map<Integer, String> names, List<LyricLine> lyrics, Function1<? super Long, Long> ms) {
        Object next;
        Object next2;
        Iterator it;
        Cand cand;
        MelodyPick melodyPick = new MelodyPick(CollectionsKt.emptyList(), -1, "", null, 8, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : notes) {
            if (((C2959Nt) obj).getCh() != 9) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            C2959Nt c2959Nt = (C2959Nt) obj2;
            Integer numValueOf = Integer.valueOf(c2959Nt.getCh() | (c2959Nt.getTrack() << 4));
            Object obj3 = linkedHashMap.get(numValueOf);
            if (obj3 == null) {
                obj3 = (List) new ArrayList();
                linkedHashMap.put(numValueOf, obj3);
            }
            ((List) obj3).add(obj2);
        }
        if (linkedHashMap.isEmpty()) {
            return melodyPick;
        }
        Regex regex = new Regex("melod|vocal|lead|voice|sing|vox");
        boolean z = !lyrics.isEmpty();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            if (list.size() < 6) {
                it = it2;
                cand = null;
            } else {
                List<C2959Nt> list2 = list;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (C2959Nt c2959Nt2 : list2) {
                    arrayList3.add(new NoteSpan(ms.invoke(Long.valueOf(c2959Nt2.getOn())).longValue(), ms.invoke(Long.valueOf(c2959Nt2.getOff())).longValue(), c2959Nt2.getKey()));
                }
                List<NoteSpan> listSortedWith = CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.midioke.app.midi.MidiParser$pickMelody$lambda$31$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt.compareValues(Long.valueOf(((NoteSpan) t).getStartMs()), Long.valueOf(((NoteSpan) t2).getStartMs()));
                    }
                });
                List<NoteSpan> listOnsetsOf = LyricAligner.INSTANCE.onsetsOf(listSortedWith);
                int size = listSortedWith.size();
                int i = 0;
                int i2 = 1;
                while (i2 < size) {
                    Iterator it3 = it2;
                    if (listSortedWith.get(i2).getStartMs() < listSortedWith.get(i2 - 1).getEndMs() - ((long) 20)) {
                        i++;
                    }
                    i2++;
                    it2 = it3;
                }
                it = it2;
                double size2 = ((double) i) / ((double) listSortedWith.size());
                String str2 = names.get(Integer.valueOf(((C2959Nt) CollectionsKt.first(list)).getTrack()));
                if (str2 != null) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        str = lowerCase;
                    }
                }
                double d = regex.containsMatchIn(str) ? 0.15d : 0.0d;
                LyricAligner.Fit fit = z ? LyricAligner.INSTANCE.fit(lyrics, listOnsetsOf) : null;
                cand = new Cand(iIntValue, listSortedWith, ((fit != null ? fit.getLift() : 0.0d) + d) - (size2 * 0.3d), fit);
            }
            if (cand != null) {
                arrayList2.add(cand);
            }
            it2 = it;
        }
        ArrayList arrayList4 = arrayList2;
        if (arrayList4.isEmpty()) {
            return melodyPick;
        }
        if (!z) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj4 : arrayList4) {
                if (((Cand) obj4).getScore() > -0.2d) {
                    arrayList5.add(obj4);
                }
            }
            Iterator it4 = arrayList5.iterator();
            if (it4.hasNext()) {
                next2 = it4.next();
                if (it4.hasNext()) {
                    Cand cand2 = (Cand) next2;
                    double score = cand2.getScore() + (((double) cand2.getSpans().size()) / 5000.0d);
                    do {
                        Object next3 = it4.next();
                        Cand cand3 = (Cand) next3;
                        double score2 = cand3.getScore() + (((double) cand3.getSpans().size()) / 5000.0d);
                        if (Double.compare(score, score2) < 0) {
                            next2 = next3;
                            score = score2;
                        }
                    } while (it4.hasNext());
                }
            } else {
                next2 = null;
            }
            Cand cand4 = (Cand) next2;
            if (cand4 == null) {
                return melodyPick;
            }
            return new MelodyPick(cand4.getSpans(), cand4.getKey() & 15, "No lyrics in this file", null, 8, null);
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj5 : arrayList4) {
            LyricAligner.Fit fit2 = ((Cand) obj5).getFit();
            if (fit2 != null && fit2.getLift() >= 0.1d && fit2.getQuality() >= MIN_QUALITY) {
                arrayList6.add(obj5);
            }
        }
        Iterator it5 = arrayList6.iterator();
        if (it5.hasNext()) {
            next = it5.next();
            if (it5.hasNext()) {
                double score3 = ((Cand) next).getScore();
                do {
                    Object next4 = it5.next();
                    double score4 = ((Cand) next4).getScore();
                    if (Double.compare(score3, score4) < 0) {
                        next = next4;
                        score3 = score4;
                    }
                } while (it5.hasNext());
            }
        } else {
            next = null;
        }
        Cand cand5 = (Cand) next;
        if (cand5 == null) {
            return new MelodyPick(CollectionsKt.emptyList(), -1, "No vocal melody track found: scoring uses singing activity", null, 8, null);
        }
        LyricAligner.Fit fit3 = cand5.getFit();
        return new MelodyPick(cand5.getSpans(), cand5.getKey() & 15, "", fit3 != null ? LyricAligner.INSTANCE.apply(lyrics, LyricAligner.INSTANCE.onsetsOf(cand5.getSpans()), fit3).getLines() : null);
    }

    /* JADX INFO: compiled from: MidiParser.kt */
    @Metadata(m439d1 = {"\u0000)\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m440d2 = {"com/midioke/app/midi/MidiParser$pickMelody$Cand", "", "key", "", "spans", "", "Lcom/midioke/app/midi/NoteSpan;", "score", "", "fit", "Lcom/midioke/app/midi/LyricAligner$Fit;", "<init>", "(ILjava/util/List;DLcom/midioke/app/midi/LyricAligner$Fit;)V", "getKey", "()I", "getSpans", "()Ljava/util/List;", "getScore", "()D", "getFit", "()Lcom/midioke/app/midi/LyricAligner$Fit;", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    public static final class Cand {
        private final LyricAligner.Fit fit;
        private final int key;
        private final double score;
        private final List<NoteSpan> spans;

        public Cand(int i, List<NoteSpan> spans, double d, LyricAligner.Fit fit) {
            Intrinsics.checkNotNullParameter(spans, "spans");
            this.key = i;
            this.spans = spans;
            this.score = d;
            this.fit = fit;
        }

        public final int getKey() {
            return this.key;
        }

        public final List<NoteSpan> getSpans() {
            return this.spans;
        }

        public final double getScore() {
            return this.score;
        }

        public final LyricAligner.Fit getFit() {
            return this.fit;
        }
    }
}
