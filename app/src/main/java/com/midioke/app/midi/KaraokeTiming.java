package com.midioke.app.midi;


/* JADX INFO: compiled from: KaraokeStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class KaraokeTiming {
    public static final KaraokeTiming INSTANCE = new KaraokeTiming();
    private static volatile long countdownLeadInMs = 4000;
    private static volatile long titleMinMs = 2500;
    public static final int $stable = 8;

    private KaraokeTiming() {
    }

    public final long getCountdownLeadInMs() {
        return countdownLeadInMs;
    }

    public final void setCountdownLeadInMs(long j) {
        countdownLeadInMs = j;
    }

    public final long getTitleMinMs() {
        return titleMinMs;
    }

    public final void setTitleMinMs(long j) {
        titleMinMs = j;
    }
}
