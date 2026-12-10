package com.midioke.app.audio;

import kotlin.Metadata;

/* JADX INFO: compiled from: VocalTrackPlayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007J\u0010\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u0012\u001a\u00020\u0005J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0007J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0015J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\u001a\u001a\u00020\u0005¨\u0006\u001b"}, m440d2 = {"Lcom/midioke/app/audio/VocalTrackPlayer;", "", "<init>", "()V", "setOffsetMs", "", "value", "", "positionMs", "", "(ILjava/lang/Long;)V", "setTrim", "startMs", "endMs", "load", "path", "", "play", "pause", "seekTo", "setTempo", "", "setTranspose", "semitones", "setVolume", "synchronize", "release", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class VocalTrackPlayer {
    public static final int $stable = 0;

    public final void setTempo(float value) {
    }

    public final void synchronize(long positionMs) {
    }

    public static /* synthetic */ void setOffsetMs$default(VocalTrackPlayer vocalTrackPlayer, int i, Long l, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            l = null;
        }
        vocalTrackPlayer.setOffsetMs(i, l);
    }

    public final void setOffsetMs(int value, Long positionMs) {
        VocalPcmMixer.INSTANCE.setOffsetMs(value);
    }

    public final void setTrim(int startMs, int endMs) {
        VocalPcmMixer.INSTANCE.setTrim(startMs, endMs);
    }

    public final void load(String path) {
        VocalPcmMixer.INSTANCE.load(path);
    }

    public final void play(long positionMs) {
        if (positionMs < 0) {
            return;
        }
        VocalPcmMixer.INSTANCE.play();
    }

    public final void pause() {
        VocalPcmMixer.INSTANCE.pause();
    }

    public final void seekTo(long positionMs) {
        VocalPcmMixer.INSTANCE.requestResync();
    }

    public final void setTranspose(int semitones) {
        VocalPcmMixer.INSTANCE.setTranspose(semitones);
    }

    public final void setVolume(float value) {
        VocalPcmMixer.INSTANCE.setVolume(value);
    }

    public final void release() {
        VocalPcmMixer.INSTANCE.pause();
        VocalPcmMixer.INSTANCE.clear();
    }
}
