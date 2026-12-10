package com.midioke.app.audio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlignmentAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m440d2 = {"Lcom/midioke/app/audio/MidiRender;", "", "pcm", "", "rate", "", "peaks", "", "durationMs", "", "<init>", "([SI[FJ)V", "getPcm", "()[S", "getRate", "()I", "getPeaks", "()[F", "getDurationMs", "()J", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class MidiRender {
    public static final int $stable = 8;
    private final long durationMs;
    private final short[] pcm;
    private final float[] peaks;
    private final int rate;

    public MidiRender(short[] pcm, int i, float[] peaks, long j) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        Intrinsics.checkNotNullParameter(peaks, "peaks");
        this.pcm = pcm;
        this.rate = i;
        this.peaks = peaks;
        this.durationMs = j;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final short[] getPcm() {
        return this.pcm;
    }

    public final float[] getPeaks() {
        return this.peaks;
    }

    public final int getRate() {
        return this.rate;
    }
}
