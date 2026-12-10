package com.midioke.app.midi;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KaraokeStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ8\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f¨\u0006\u0010"}, m440d2 = {"Lcom/midioke/app/midi/KaraokeStateMachine;", "", "<init>", "()V", "underlying", "Lcom/midioke/app/midi/KaraokePhase;", "song", "Lcom/midioke/app/midi/ParsedSong;", "posMs", "", "phase", "hasSong", "", "playing", "loading", "ended", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class KaraokeStateMachine {
    public static final int $stable = 0;
    public static final KaraokeStateMachine INSTANCE = new KaraokeStateMachine();

    private KaraokeStateMachine() {
    }

    public final KaraokePhase underlying(ParsedSong song, long posMs) {
        Intrinsics.checkNotNullParameter(song, "song");
        if (song.getFirstLyricMs() < 0) {
            if (posMs < 0) {
                return KaraokePhase.SONG_INFO;
            }
            return posMs < song.getInfoEndMs() ? KaraokePhase.INSTRUMENTAL_INTRO : KaraokePhase.SINGING;
        }
        if (posMs < song.getInfoEndMs()) {
            return posMs < 0 ? KaraokePhase.SONG_INFO : KaraokePhase.INSTRUMENTAL_INTRO;
        }
        if (posMs < song.getFirstLyricMs()) {
            return posMs < song.getInfoEndMs() + (song.getCountdownLeadInMs() / ((long) 4)) ? KaraokePhase.LYRIC_PREPARATION : KaraokePhase.COUNTDOWN;
        }
        return KaraokePhase.SINGING;
    }

    public final KaraokePhase phase(boolean hasSong, ParsedSong song, long posMs, boolean playing, boolean loading, boolean ended) {
        if (!hasSong) {
            return KaraokePhase.IDLE;
        }
        if (ended) {
            return KaraokePhase.FINISHED;
        }
        if (loading || song == null) {
            return KaraokePhase.SONG_INFO;
        }
        if (!playing) {
            return KaraokePhase.PAUSED;
        }
        return underlying(song, posMs);
    }
}
