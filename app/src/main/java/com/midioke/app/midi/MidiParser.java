package com.midioke.app.midi;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clean Standard MIDI File parser for MidiFlux.
 *
 * Parses note, controller, program, pitch-bend, tempo, time-signature,
 * lyric, marker and track-name events. Event words retain MidiOke's native
 * event encoding: type, channel, data1, data2 in descending bytes.
 */
public final class MidiParser {
    public static final MidiParser INSTANCE = new MidiParser();
    private static final int MAX_TRACKS = 256;
    private static final int MAX_EVENTS = 1_000_000;
    private static final int MAX_BEATS = 100_000;

    private MidiParser() {}

    public static ParsedSong parse$default(MidiParser parser, byte[] data,
            boolean withEvents, int mask, Object unused) {
        if ((mask & 2) != 0) withEvents = true;
        return parser.parse(data, withEvents);
    }

    public ParsedSong parse(byte[] data) {
        return parse(data, true);
    }

    public ParsedSong parse(byte[] data, boolean withEvents) {
        if (data == null || data.length < 14) {
            throw new IllegalArgumentException("MIDI file is empty or truncated");
        }
        Cursor file = new Cursor(data);
        if (!file.ascii(4).equals("MThd")) {
            throw new IllegalArgumentException("Not a Standard MIDI File (missing MThd)");
        }
        long headerLength = file.u32();
        if (headerLength < 6 || headerLength > data.length - file.position()) {
            throw new IllegalArgumentException("Invalid MIDI header length");
        }
        int format = file.u16();
        int declaredTracks = file.u16();
        int division = file.u16();
        // Format 2 tracks are independent sequences, not simultaneous tracks.
        // Merging them into one event timeline would silently corrupt playback.
        if (format != 0 && format != 1) {
            throw new IllegalArgumentException("Unsupported MIDI file format: " + format);
        }
        if (format == 0 && declaredTracks != 1) {
            throw new IllegalArgumentException("MIDI format 0 must contain exactly one track");
        }
        if (declaredTracks < 1 || declaredTracks > MAX_TRACKS) {
            throw new IllegalArgumentException("Invalid MIDI track count");
        }
        if (headerLength > 6) file.skip((int) headerLength - 6);
        boolean smpte = (division & 0x8000) != 0;
        int ticksPerQuarter = division & 0x7fff;
        if (!smpte && ticksPerQuarter == 0) {
            throw new IllegalArgumentException("Invalid MIDI time division");
        }
        int fpsCode = (byte) ((division >>> 8) & 0xff);
        int ticksPerFrame = division & 0xff;
        boolean validSmpteRate = fpsCode == -24 || fpsCode == -25
                || fpsCode == -29 || fpsCode == -30;
        double smpteFps = fpsCode == -29 ? 29.97d : Math.abs((double) fpsCode);
        if (smpte && (!validSmpteRate || ticksPerFrame <= 0)) {
            throw new IllegalArgumentException("Invalid SMPTE time division");
        }

        ArrayList<MidiEvent> events = new ArrayList<>();
        ArrayList<Tempo> tempos = new ArrayList<>();
        ArrayList<Signature> signatures = new ArrayList<>();
        ArrayList<LyricToken> lyricTokens = new ArrayList<>();
        ArrayList<Long> cues = new ArrayList<>();
        String title = null;
        String artist = null;
        String trackName = null;
        long endTick = 0;
        int tracksRead = 0;
        int order = 0;

        while (file.remaining() >= 8 && tracksRead < declaredTracks) {
            String chunk = file.ascii(4);
            long chunkLengthLong = file.u32();
            if (chunkLengthLong > file.remaining() || chunkLengthLong > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Truncated MIDI chunk");
            }
            int chunkLength = (int) chunkLengthLong;
            if (!"MTrk".equals(chunk)) {
                file.skip(chunkLength);
                continue;
            }
            int trackEnd = file.position() + chunkLength;
            TrackResult track = parseTrack(file, trackEnd, tracksRead, order);
            order = track.nextOrder;
            events.addAll(track.events);
            tempos.addAll(track.tempos);
            signatures.addAll(track.signatures);
            lyricTokens.addAll(track.lyrics);
            cues.addAll(track.cues);
            if (track.trackName != null && trackName == null) trackName = track.trackName;
            if (track.title != null && title == null) title = track.title;
            if (track.artist != null && artist == null) artist = track.artist;
            endTick = Math.max(endTick, track.endTick);
            tracksRead++;
            file.position(trackEnd);
        }
        if (tracksRead == 0) throw new IllegalArgumentException("MIDI contains no tracks");
        if (events.size() > MAX_EVENTS) throw new IllegalArgumentException("MIDI has too many events");

        events.sort(Comparator.comparingLong((MidiEvent e) -> e.tick)
                .thenComparingInt(e -> e.order));
        tempos.sort(Comparator.comparingLong((Tempo t) -> t.tick)
                .thenComparingInt(t -> t.order));
        signatures.sort(Comparator.comparingLong((Signature t) -> t.tick)
                .thenComparingInt(t -> t.order));
        lyricTokens.sort(Comparator.comparingLong((LyricToken t) -> t.tick)
                .thenComparingInt(t -> t.order));

        if (tempos.isEmpty() || tempos.get(0).tick != 0) {
            tempos.add(0, new Tempo(0, 500000, -1));
        }
        tempos = collapseTempos(tempos);
        if (signatures.isEmpty() || signatures.get(0).tick != 0) {
            signatures.add(0, new Signature(0, 4, 4, -1));
        }
        signatures = collapseSignatures(signatures);

        final TimeMap timeMap = new TimeMap(tempos, ticksPerQuarter, smpte,
                smpteFps, ticksPerFrame);
        ArrayList<NoteSpan> allNotes = collectNotes(events, timeMap);
        int selectedChannel = chooseMelodyChannel(events);
        ArrayList<NoteSpan> melody = new ArrayList<>();
        for (NoteSpan note : allNotes) {
            // Notes are tagged by their source channel in the temporary list.
            // The channel-specific copy is filled below from the channel map.
        }
        Map<Integer, ArrayList<NoteSpan>> notesByChannel = collectNotesByChannel(events, timeMap);
        ArrayList<NoteSpan> selected = notesByChannel.get(selectedChannel);
        if (selected != null) melody.addAll(selected);
        melody.sort(Comparator.comparingLong(NoteSpan::getStartMs));

        ArrayList<LyricLine> lyrics = buildLyrics(lyricTokens, timeMap);
        ArrayList<TimeSignature> timeSignatures = new ArrayList<>();
        for (Signature signature : signatures) {
            timeSignatures.add(new TimeSignature(timeMap.msAt(signature.tick),
                    signature.numerator, signature.denominator));
        }
        long[] tempoStartMs = new long[tempos.size()];
        double[] tempoBeatMs = new double[tempos.size()];
        for (int i = 0; i < tempos.size(); i++) {
            tempoStartMs[i] = timeMap.msAt(tempos.get(i).tick);
            tempoBeatMs[i] = tempos.get(i).microsPerQuarter / 1000.0d;
        }
        long[] beatGrid = buildBeatGrid(endTick, ticksPerQuarter, timeMap);
        int[] eventTimes;
        int[] eventData;
        if (withEvents) {
            ArrayList<Integer> times = new ArrayList<>();
            ArrayList<Integer> packed = new ArrayList<>();
            for (MidiEvent event : events) {
                if (event.kind != MidiEvent.CHANNEL) continue;
                int type = event.status & 0xf0;
                int eventType;
                if (type == 0x80) eventType = 8;
                else if (type == 0x90) eventType = event.data2 == 0 ? 8 : 9;
                else if (type == 0xb0) eventType = 11;
                else if (type == 0xc0) eventType = 12;
                else if (type == 0xe0) eventType = 14;
                else continue;
                long ms = timeMap.msAt(event.tick);
                times.add((int) Math.max(0, Math.min(Integer.MAX_VALUE, ms)));
                packed.add((eventType << 24) | ((event.status & 0x0f) << 16)
                        | ((event.data1 & 0xff) << 8) | (event.data2 & 0xff));
            }
            eventTimes = new int[times.size()];
            eventData = new int[packed.size()];
            for (int i = 0; i < times.size(); i++) {
                eventTimes[i] = times.get(i);
                eventData[i] = packed.get(i);
            }
        } else {
            eventTimes = new int[0];
            eventData = new int[0];
        }

        long durationMs = timeMap.msAt(endTick);
        if (!allNotes.isEmpty()) {
            durationMs = Math.max(durationMs, allNotes.get(allNotes.size() - 1).getEndMs());
        }
        if (!lyrics.isEmpty()) {
            durationMs = Math.max(durationMs, lyrics.get(lyrics.size() - 1).getEndMs());
        }
        if (title == null || title.trim().isEmpty()) title = trackName;
        if (title == null || title.trim().isEmpty()) title = "Untitled MIDI";
        if (artist == null || artist.trim().isEmpty()) artist = "Unknown Artist";
        long firstNoteMs = allNotes.isEmpty() ? 0 : allNotes.get(0).getStartMs();
        boolean reliable = !lyrics.isEmpty() && !melody.isEmpty();
        long[] cueArray = new long[cues.size()];
        for (int i = 0; i < cues.size(); i++) cueArray[i] = timeMap.msAt(cues.get(i));
        Arrays.sort(cueArray);
        return new ParsedSong(Math.max(0, durationMs), title, artist, lyrics,
                melody, selectedChannel, tempoStartMs, tempoBeatMs, beatGrid,
                "", firstNoteMs, reliable, eventTimes, eventData, cueArray,
                timeSignatures);
    }

    private static TrackResult parseTrack(Cursor file, int end, int trackIndex, int orderStart) {
        TrackResult result = new TrackResult();
        long tick = 0;
        int runningStatus = -1;
        int order = orderStart;
        while (file.position() < end) {
            tick += file.vlq(end);
            if (file.position() >= end) break;
            int first = file.u8();
            int status;
            int firstData = -1;
            if ((first & 0x80) != 0) {
                status = first;
                if (status < 0xf0) runningStatus = status;
                else runningStatus = -1;
            } else {
                if (runningStatus < 0) throw new IllegalArgumentException("Invalid MIDI running status");
                status = runningStatus;
                firstData = first;
            }
            if (status == 0xff) {
                int metaType = file.u8();
                int length = file.vlq(end);
                byte[] payload = file.bytes(length, end);
                if (metaType == 0x2f) break;
                if (metaType == 0x51 && payload.length >= 3) {
                    int micros = ((payload[0] & 255) << 16)
                            | ((payload[1] & 255) << 8) | (payload[2] & 255);
                    if (micros > 0) result.tempos.add(new Tempo(tick, micros, order++));
                } else if (metaType == 0x58 && payload.length >= 2) {
                    int numerator = payload[0] & 255;
                    int exp = payload[1] & 255;
                    int denominator = exp < 8 ? 1 << exp : 256;
                    if (numerator > 0) result.signatures.add(
                            new Signature(tick, numerator, denominator, order++));
                } else if (metaType == 0x03) {
                    String name = decode(payload);
                    result.trackName = name;
                    if (result.title == null) result.title = name;
                } else if (metaType == 0x01 || metaType == 0x05 || metaType == 0x06) {
                    String text = decode(payload).trim();
                    if (text.isEmpty()) continue;
                    if (text.startsWith("@T")) {
                        result.title = text.substring(2).trim();
                    } else if (text.startsWith("@A")) {
                        result.artist = text.substring(2).trim();
                    } else if (text.startsWith("@")) {
                        continue;
                    } else if (metaType == 0x06) {
                        String lower = text.toLowerCase(java.util.Locale.ROOT);
                        if (lower.contains("instrumental") || lower.contains("interlude")
                                || lower.contains("break")) result.cues.add(tick);
                    } else {
                        result.lyrics.add(new LyricToken(tick, text, order++));
                        String lower = text.toLowerCase(java.util.Locale.ROOT);
                        if (lower.contains("instrumental") || lower.contains("interlude")) {
                            result.cues.add(tick);
                        }
                    }
                }
                result.endTick = Math.max(result.endTick, tick);
                continue;
            }
            if (status == 0xf0 || status == 0xf7) {
                int length = file.vlq(end);
                file.skipBounded(length, end);
                continue;
            }
            if (status >= 0xf0) {
                // System-common and realtime messages are not used by the synth.
                int length = status == 0xf1 || status == 0xf3 ? 1
                        : status == 0xf2 ? 2 : 0;
                for (int i = 0; i < length && file.position() < end; i++) file.u8();
                continue;
            }
            int command = status & 0xf0;
            int data1 = firstData >= 0 ? firstData : file.u8();
            int data2 = (command == 0xc0 || command == 0xd0) ? 0 : file.u8();
            if (data1 > 127 || data2 > 127) throw new IllegalArgumentException("Invalid MIDI data byte");
            result.events.add(new MidiEvent(tick, trackIndex, order++, status,
                    data1, data2, MidiEvent.CHANNEL));
            result.endTick = Math.max(result.endTick, tick);
        }
        result.nextOrder = order;
        result.endTick = Math.max(result.endTick, tick);
        return result;
    }

    private static ArrayList<Tempo> collapseTempos(ArrayList<Tempo> input) {
        ArrayList<Tempo> result = new ArrayList<>();
        for (Tempo tempo : input) {
            if (!result.isEmpty() && result.get(result.size() - 1).tick == tempo.tick) {
                result.set(result.size() - 1, tempo);
            } else result.add(tempo);
        }
        return result;
    }

    private static ArrayList<Signature> collapseSignatures(ArrayList<Signature> input) {
        ArrayList<Signature> result = new ArrayList<>();
        for (Signature signature : input) {
            if (!result.isEmpty() && result.get(result.size() - 1).tick == signature.tick) {
                result.set(result.size() - 1, signature);
            } else result.add(signature);
        }
        return result;
    }

    private static ArrayList<NoteSpan> collectNotes(List<MidiEvent> events, TimeMap map) {
        ArrayList<NoteSpan> all = new ArrayList<>();
        Map<Integer, ArrayDeque<Long>> active = new HashMap<>();
        for (MidiEvent event : events) {
            if (event.kind != MidiEvent.CHANNEL) continue;
            int command = event.status & 0xf0;
            int channel = event.status & 0x0f;
            if (command == 0x90 && event.data2 > 0) {
                int key = (channel << 8) | event.data1;
                active.computeIfAbsent(key, k -> new ArrayDeque<>()).push(event.tick);
            } else if (command == 0x80 || (command == 0x90 && event.data2 == 0)) {
                int key = (channel << 8) | event.data1;
                ArrayDeque<Long> starts = active.get(key);
                if (starts != null && !starts.isEmpty()) {
                    long start = starts.pop();
                    all.add(new NoteSpan(map.msAt(start), Math.max(map.msAt(start) + 1, map.msAt(event.tick)), event.data1));
                }
            }
        }
        all.sort(Comparator.comparingLong(NoteSpan::getStartMs));
        return all;
    }

    private static Map<Integer, ArrayList<NoteSpan>> collectNotesByChannel(List<MidiEvent> events, TimeMap map) {
        Map<Integer, ArrayList<NoteSpan>> result = new HashMap<>();
        Map<Integer, ArrayDeque<Long>> active = new HashMap<>();
        for (MidiEvent event : events) {
            if (event.kind != MidiEvent.CHANNEL) continue;
            int command = event.status & 0xf0;
            int channel = event.status & 0x0f;
            int key = (channel << 8) | event.data1;
            if (command == 0x90 && event.data2 > 0) {
                active.computeIfAbsent(key, k -> new ArrayDeque<>()).push(event.tick);
            } else if (command == 0x80 || (command == 0x90 && event.data2 == 0)) {
                ArrayDeque<Long> starts = active.get(key);
                if (starts != null && !starts.isEmpty()) {
                    long start = starts.pop();
                    result.computeIfAbsent(channel, k -> new ArrayList<>()).add(
                            new NoteSpan(map.msAt(start), Math.max(map.msAt(start) + 1, map.msAt(event.tick)), event.data1));
                }
            }
        }
        for (ArrayList<NoteSpan> list : result.values()) list.sort(Comparator.comparingLong(NoteSpan::getStartMs));
        return result;
    }

    private static int chooseMelodyChannel(List<MidiEvent> events) {
        int[] counts = new int[16];
        for (MidiEvent event : events) {
            if (event.kind == MidiEvent.CHANNEL && (event.status & 0xf0) == 0x90
                    && event.data2 > 0) counts[event.status & 0x0f]++;
        }
        int selected = -1;
        int max = 0;
        for (int channel = 0; channel < counts.length; channel++) {
            if (channel == 9) continue;
            if (counts[channel] > max) { max = counts[channel]; selected = channel; }
        }
        if (selected < 0) {
            for (int channel = 0; channel < counts.length; channel++) {
                if (counts[channel] > max) { max = counts[channel]; selected = channel; }
            }
        }
        return selected < 0 ? 0 : selected;
    }

    private static ArrayList<LyricLine> buildLyrics(List<LyricToken> tokens, TimeMap map) {
        ArrayList<LyricLine> lines = new ArrayList<>();
        ArrayList<C2960Sy> syllables = new ArrayList<>();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < tokens.size(); i++) {
            LyricToken token = tokens.get(i);
            String raw = token.text.replace("\r", "").replace("\n", " ").trim();
            if (raw.isEmpty()) continue;
            boolean lineBreak = raw.contains("\\");
            raw = raw.replace("\\", "").trim();
            if (raw.isEmpty()) {
                if (!syllables.isEmpty()) {
                    lines.add(new LyricLine(text.toString(), new ArrayList<>(syllables)));
                    syllables.clear();
                    text.setLength(0);
                }
                continue;
            }
            String[] parts = raw.split("\\s+");
            for (String part : parts) {
                if (part.isEmpty()) continue;
                if (text.length() > 0) text.append(' ');
                int start = text.length();
                text.append(part);
                int end = text.length();
                long startMs = map.msAt(token.tick);
                long endMs = i + 1 < tokens.size()
                        ? Math.max(startMs + 120, map.msAt(tokens.get(i + 1).tick))
                        : startMs + 500;
                syllables.add(new C2960Sy(startMs, endMs, start, end));
            }
            if (lineBreak && !syllables.isEmpty()) {
                lines.add(new LyricLine(text.toString(), new ArrayList<>(syllables)));
                syllables.clear();
                text.setLength(0);
            }
        }
        if (!syllables.isEmpty()) lines.add(new LyricLine(text.toString(), syllables));
        return lines;
    }

    private static long[] buildBeatGrid(long endTick, int ppqn, TimeMap map) {
        if (ppqn <= 0 || endTick <= 0) return new long[0];
        long count = Math.min(MAX_BEATS, (endTick / ppqn) + 2);
        long[] grid = new long[(int) count];
        for (int i = 0; i < grid.length; i++) grid[i] = map.msAt((long) i * ppqn);
        return grid;
    }

    private static String decode(byte[] bytes) {
        String utf = new String(bytes, StandardCharsets.UTF_8);
        if (utf.indexOf('\ufffd') >= 0) {
            try { return new String(bytes, Charset.forName("windows-1252")); }
            catch (Exception ignored) { return utf; }
        }
        return utf;
    }

    private static final class Cursor {
        private final byte[] data;
        private int position;
        Cursor(byte[] data) { this.data = data; }
        int position() { return position; }
        void position(int value) {
            if (value < 0 || value > data.length) throw new IllegalArgumentException("MIDI cursor out of bounds");
            position = value;
        }
        int remaining() { return data.length - position; }
        int u8() {
            if (position >= data.length) throw new IllegalArgumentException("Unexpected end of MIDI data");
            return data[position++] & 255;
        }
        int u16() { return (u8() << 8) | u8(); }
        long u32() { return ((long) u8() << 24) | ((long) u8() << 16) | ((long) u8() << 8) | u8(); }
        String ascii(int length) {
            if (length < 0 || length > remaining()) throw new IllegalArgumentException("Truncated MIDI text");
            String value = new String(data, position, length, StandardCharsets.US_ASCII);
            position += length;
            return value;
        }
        int vlq(int end) {
            int value = 0;
            for (int i = 0; i < 4; i++) {
                if (position >= end) throw new IllegalArgumentException("Truncated MIDI variable-length quantity");
                int b = u8();
                value = (value << 7) | (b & 0x7f);
                if ((b & 0x80) == 0) return value;
            }
            throw new IllegalArgumentException("MIDI variable-length quantity exceeds four bytes");
        }
        byte[] bytes(int length, int end) {
            if (length < 0 || length > end - position || length > remaining()) {
                throw new IllegalArgumentException("Truncated MIDI event");
            }
            byte[] out = Arrays.copyOfRange(data, position, position + length);
            position += length;
            return out;
        }
        void skip(int length) { position(Math.min(data.length, position + length)); }
        void skipBounded(int length, int end) {
            if (length < 0 || length > end - position) throw new IllegalArgumentException("Invalid MIDI event length");
            position += length;
        }
    }

    private static final class MidiEvent {
        static final int CHANNEL = 1;
        final long tick; final int track; final int order; final int status;
        final int data1; final int data2; final int kind;
        MidiEvent(long tick, int track, int order, int status, int data1, int data2, int kind) {
            this.tick=tick; this.track=track; this.order=order; this.status=status;
            this.data1=data1; this.data2=data2; this.kind=kind;
        }
    }
    private static final class Tempo {
        final long tick; final int microsPerQuarter; final int order;
        Tempo(long tick,int micros,int order){this.tick=tick;this.microsPerQuarter=micros;this.order=order;}
    }
    private static final class Signature {
        final long tick; final int numerator; final int denominator; final int order;
        Signature(long tick,int n,int d,int order){this.tick=tick;this.numerator=n;this.denominator=d;this.order=order;}
    }
    private static final class LyricToken {
        final long tick; final String text; final int order;
        LyricToken(long tick,String text,int order){this.tick=tick;this.text=text;this.order=order;}
    }
    private static final class TrackResult {
        final ArrayList<MidiEvent> events=new ArrayList<>();
        final ArrayList<Tempo> tempos=new ArrayList<>();
        final ArrayList<Signature> signatures=new ArrayList<>();
        final ArrayList<LyricToken> lyrics=new ArrayList<>();
        final ArrayList<Long> cues=new ArrayList<>();
        String title; String artist; String trackName; long endTick; int nextOrder;
    }

    private static final class TimeMap {
        final ArrayList<Tempo> tempos;
        final int ppqn; final boolean smpte; final double fps; final int ticksPerFrame;
        TimeMap(ArrayList<Tempo> tempos,int ppqn,boolean smpte,double fps,int tpf){
            this.tempos=tempos;this.ppqn=ppqn;this.smpte=smpte;this.fps=fps;this.ticksPerFrame=tpf;
        }
        long msAt(long tick) {
            if (tick <= 0) return 0;
            if (smpte) return Math.round((tick * 1000.0d) / (fps * ticksPerFrame));
            double totalMicros=0.0d;
            long previousTick=0;
            int tempo=500000;
            for (Tempo point:tempos) {
                if (point.tick > tick) break;
                if (point.tick > previousTick) {
                    totalMicros += (point.tick-previousTick) * (double)tempo / ppqn;
                    previousTick=point.tick;
                }
                tempo=point.microsPerQuarter;
            }
            totalMicros += (tick-previousTick) * (double)tempo / ppqn;
            return Math.round(totalMicros / 1000.0d);
        }
    }
}
