package com.midioke.app.midi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Parsed MIDI timing, lyric, melody and event data used by MidiFlux playback. */
public final class ParsedSong {
    private final long durationMs;
    private final String title;
    private final String artist;
    private final List<LyricLine> lyrics;
    private final List<NoteSpan> melody;
    private final int melodyChannel;
    private final long[] tempoStartMs;
    private final double[] tempoBeatMs;
    private final long[] beatGrid;
    private final String syncInfo;
    private final long firstNoteMs;
    private final boolean timingReliable;
    private final int[] eventTimes;
    private final int[] eventData;
    private final long[] instrumentalCuesMs;
    private final List<TimeSignature> timeSignatures;
    private final long firstLyricMs;
    private final long countdownLeadInMs;
    private final long infoEndMs;
    private final long preRollMs;
    private final int keyLow;
    private final int keyHigh;
    private final long[] starts;
    private volatile List<LyricGap> cachedGaps;

    public ParsedSong(long durationMs, String title, String artist,
            List<LyricLine> lyrics, List<NoteSpan> melody, int melodyChannel,
            long[] tempoStartMs, double[] tempoBeatMs, long[] beatGrid,
            String syncInfo, long firstNoteMs, boolean timingReliable,
            int[] eventTimes, int[] eventData, long[] instrumentalCuesMs,
            List<TimeSignature> timeSignatures) {
        this.durationMs = durationMs;
        this.title = title;
        this.artist = artist;
        this.lyrics = Objects.requireNonNull(lyrics, "lyrics");
        this.melody = Objects.requireNonNull(melody, "melody");
        this.melodyChannel = melodyChannel;
        this.tempoStartMs = Objects.requireNonNull(tempoStartMs, "tempoStartMs");
        this.tempoBeatMs = Objects.requireNonNull(tempoBeatMs, "tempoBeatMs");
        this.beatGrid = Objects.requireNonNull(beatGrid, "beatGrid");
        this.syncInfo = Objects.requireNonNull(syncInfo, "syncInfo");
        this.firstNoteMs = firstNoteMs;
        this.timingReliable = timingReliable;
        this.eventTimes = Objects.requireNonNull(eventTimes, "eventTimes");
        this.eventData = Objects.requireNonNull(eventData, "eventData");
        this.instrumentalCuesMs = Objects.requireNonNull(instrumentalCuesMs, "instrumentalCuesMs");
        this.timeSignatures = Objects.requireNonNull(timeSignatures, "timeSignatures");

        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        this.starts = new long[melody.size()];
        for (int i = 0; i < melody.size(); i++) {
            NoteSpan note = melody.get(i);
            int key = note.getKey();
            low = Math.min(low, key);
            high = Math.max(high, key);
            starts[i] = note.getStartMs();
        }
        this.keyLow = low == Integer.MAX_VALUE ? 48 : low;
        this.keyHigh = high == Integer.MIN_VALUE ? 72 : high;

        LyricLine first = lyrics.isEmpty() ? null : lyrics.get(0);
        this.firstLyricMs = first == null ? -1L : first.getStartMs();
        this.countdownLeadInMs = firstLyricMs < 0 || !timingReliable
                ? 0L : KaraokeTiming.INSTANCE.getCountdownLeadInMs();
        this.infoEndMs = firstLyricMs < 0 ? 5000L : firstLyricMs - countdownLeadInMs;
        this.preRollMs = firstLyricMs >= 0
                ? Math.max(0L, KaraokeTiming.INSTANCE.getTitleMinMs() - infoEndMs) : 0L;
    }

    public long getDurationMs() { return durationMs; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public List<LyricLine> getLyrics() { return lyrics; }
    public List<NoteSpan> getMelody() { return melody; }
    public int getMelodyChannel() { return melodyChannel; }
    public String getSyncInfo() { return syncInfo; }
    public long getFirstNoteMs() { return firstNoteMs; }
    public boolean getTimingReliable() { return timingReliable; }
    public int[] getEventTimes() { return eventTimes; }
    public int[] getEventData() { return eventData; }
    public long[] getInstrumentalCuesMs() { return instrumentalCuesMs; }
    public List<TimeSignature> getTimeSignatures() { return timeSignatures; }
    public boolean getHasMelody() { return !melody.isEmpty(); }
    public int getKeyLow() { return keyLow; }
    public int getKeyHigh() { return keyHigh; }
    public long getFirstLyricMs() { return firstLyricMs; }
    public long getCountdownLeadInMs() { return countdownLeadInMs; }
    public long getInfoEndMs() { return infoEndMs; }
    public long getPreRollMs() { return preRollMs; }

    public List<LyricGap> getGaps() {
        List<LyricGap> result = cachedGaps;
        if (result == null) {
            synchronized (this) {
                result = cachedGaps;
                if (result == null) cachedGaps = result = buildGaps();
            }
        }
        return result;
    }

    public double beatMsAt(long timeMs) {
        int selected = -1;
        for (int i = 0; i < tempoStartMs.length && tempoStartMs[i] <= timeMs; i++) selected = i;
        int index = selected >= 0 ? selected : 0;
        return Math.max(250.0d, Math.min(1500.0d, tempoBeatMs[index]));
    }

    public TimeSignature timeSignatureAt(long timeMs) {
        TimeSignature selected = timeSignatures.isEmpty()
                ? new TimeSignature(0L, 4, 4) : timeSignatures.get(0);
        for (TimeSignature signature : timeSignatures) {
            if (signature.getStartMs() > timeMs) break;
            selected = signature;
        }
        return selected;
    }

    public int quarterBeatCount() { return beatGrid.length; }

    public long quarterBeatAt(double index) {
        if (beatGrid.length == 0) return 0L;
        double bounded = Math.max(0.0d, Math.min(beatGrid.length - 1.0d, index));
        int lower = (int) bounded;
        double fraction = bounded - lower;
        long upperValue = lower + 1 < beatGrid.length ? beatGrid[lower + 1] : beatGrid[lower];
        long lowerValue = beatGrid[lower];
        return (long) (lowerValue + ((upperValue - lowerValue) * fraction));
    }

    public static long[] beatsBefore$default(ParsedSong song, long timeMs,
            int count, long minLeadMs, int mask, Object unused) {
        if ((mask & 4) != 0) minLeadMs = 100L;
        return song.beatsBefore(timeMs, count, minLeadMs);
    }

    public long[] beatsBefore(long timeMs, int count, long minLeadMs) {
        if (beatGrid.length == 0 || count <= 0) return new long[0];
        long cutoff = timeMs - minLeadMs;
        int low = 0, high = beatGrid.length - 1, found = -1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (beatGrid[mid] <= cutoff) { found = mid; low = mid + 1; }
            else high = mid - 1;
        }
        if (found < 0) return new long[0];
        int from = Math.max(0, found - count + 1);
        long[] result = new long[found - from + 1];
        System.arraycopy(beatGrid, from, result, 0, result.length);
        return result;
    }

    private long[] countIn(long startMs, double beatMs, long notBefore) {
        long[] candidates = beatsBefore(startMs, 4, (long) (beatMs * 0.25d));
        ArrayList<Long> accepted = new ArrayList<>();
        for (long beat : candidates) if (beat >= notBefore) accepted.add(beat);
        long[] result = new long[accepted.size()];
        for (int i = 0; i < accepted.size(); i++) result[i] = accepted.get(i);
        return result;
    }

    private Long cueBefore(int index) {
        if (instrumentalCuesMs.length == 0 || index < 1) return null;
        long previousStart = lyrics.get(index - 1).getStartMs();
        long nextStart = lyrics.get(index).getStartMs();
        for (long cue : instrumentalCuesMs) {
            if (previousStart <= cue && cue < nextStart) return cue;
        }
        return null;
    }

    private boolean isRealInstrumental(int index, long previousEnd, long startMs) {
        return index >= 2 && startMs - previousEnd >= 9000 && firstLyricMs >= 0;
    }

    private List<LyricGap> buildGaps() {
        if (lyrics.isEmpty()) return Collections.emptyList();
        ArrayList<LyricGap> gaps = new ArrayList<>();
        boolean hasInstrumentalCues = instrumentalCuesMs.length != 0;
        long firstStart = lyrics.get(0).getStartMs();
        if (countdownLeadInMs > 0) {
            long[] countBeats = new long[4];
            for (int i = 0; i < 4; i++) {
                countBeats[i] = firstStart - (countdownLeadInMs * (4L - i) / 4L);
            }
            gaps.add(new LyricGap(Math.min(0L, countBeats[0]), firstStart, 0,
                    infoEndMs, false, countBeats, true));
        }
        for (int i = 1; i < lyrics.size(); i++) {
            long previousEnd = lyrics.get(i - 1).getEndMs();
            long nextStart = lyrics.get(i).getStartMs();
            double beatMs = beatMsAt(nextStart);
            boolean longGap = (nextStart - previousEnd) >= Math.max(5000.0d, 4.0d * beatMs + 1000.0d);
            Long cue = cueBefore(i);
            Long cueStart = cue == null ? null : Math.max(cue, previousEnd);
            boolean cueGap = cueStart != null && nextStart - cueStart >= 800;
            if (longGap || cueGap) {
                long[] countBeats = longGap && timingReliable
                        ? countIn(nextStart, beatMs, previousEnd + 200) : new long[0];
                long labelFrom;
                boolean showLabel;
                if (cueGap) {
                    labelFrom = cueStart;
                    showLabel = true;
                } else {
                    showLabel = !hasInstrumentalCues && isRealInstrumental(i, previousEnd, nextStart);
                    labelFrom = previousEnd + 400;
                }
                gaps.add(new LyricGap(previousEnd, nextStart, i, labelFrom,
                        showLabel, countBeats, false));
            }
        }
        long lastEnd = lyrics.get(lyrics.size() - 1).getEndMs();
        if (durationMs - lastEnd >= 3500) {
            gaps.add(new LyricGap(lastEnd, durationMs, -1, lastEnd + 500,
                    false, new long[0], false));
        }
        return gaps;
    }

    private int lastStartedAtOrBefore(long timeMs) {
        int low = 0, high = starts.length - 1, found = -1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            if (starts[mid] <= timeMs) { found = mid; low = mid + 1; }
            else high = mid - 1;
        }
        return found;
    }

    public NoteSpan activeNote(long timeMs) {
        int index = lastStartedAtOrBefore(timeMs);
        for (int checked = 0; index >= 0 && checked < 8; checked++, index--) {
            NoteSpan note = melody.get(index);
            if (timeMs <= note.getEndMs()) return note;
        }
        return null;
    }

    public List<NoteSpan> notesNear(long timeMs, long slack) {
        int index = lastStartedAtOrBefore(timeMs + slack);
        ArrayList<NoteSpan> nearby = new ArrayList<>(3);
        for (int checked = 0; index >= 0 && checked < 10; checked++, index--) {
            NoteSpan note = melody.get(index);
            if (note.getEndMs() >= timeMs - slack) nearby.add(note);
        }
        return nearby;
    }
}
