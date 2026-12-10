package com.midioke.app.midi;

import java.util.Objects;

/** Song metadata used by the library and search screens. */
public final class Song {
    private final String id;
    private final int code;
    private final String title;
    private final String artist;
    private final String source;
    private final String stamp;
    private final long durationMs;

    public Song(String id, int code, String title, String artist,
                String source, String stamp, long durationMs) {
        this.id = Objects.requireNonNull(id, "id");
        this.code = code;
        this.title = Objects.requireNonNull(title, "title");
        this.artist = Objects.requireNonNull(artist, "artist");
        this.source = Objects.requireNonNull(source, "source");
        this.stamp = Objects.requireNonNull(stamp, "stamp");
        this.durationMs = durationMs;
    }

    public String getId() { return id; }
    public int getCode() { return code; }
    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getSource() { return source; }
    public String getStamp() { return stamp; }
    public long getDurationMs() { return durationMs; }

    public Song copy(String id, int code, String title, String artist,
                     String source, String stamp, long durationMs) {
        return new Song(id, code, title, artist, source, stamp, durationMs);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Song)) return false;
        Song song = (Song) other;
        return code == song.code && durationMs == song.durationMs
                && id.equals(song.id) && title.equals(song.title)
                && artist.equals(song.artist) && source.equals(song.source)
                && stamp.equals(song.stamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, code, title, artist, source, stamp, durationMs);
    }

    @Override
    public String toString() {
        return "Song(id=" + id + ", code=" + code + ", title=" + title
                + ", artist=" + artist + ", source=" + source
                + ", stamp=" + stamp + ", durationMs=" + durationMs + ")";
    }
}
