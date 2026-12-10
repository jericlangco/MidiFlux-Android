package com.midioke.app.midi;

/** Playback phases used by the original karaoke state model. */
public enum KaraokePhase {
    IDLE,
    SONG_INFO,
    INSTRUMENTAL_INTRO,
    LYRIC_PREPARATION,
    COUNTDOWN,
    SINGING,
    PAUSED,
    FINISHED
}
