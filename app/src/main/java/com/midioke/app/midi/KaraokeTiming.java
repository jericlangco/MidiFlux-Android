package com.midioke.app.midi;

import kotlin.Metadata;

/* JADX INFO: compiled from: KaraokeStateMachine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\r"}, m440d2 = {"Lcom/midioke/app/midi/KaraokeTiming;", "", "<init>", "()V", "countdownLeadInMs", "", "getCountdownLeadInMs", "()J", "setCountdownLeadInMs", "(J)V", "titleMinMs", "getTitleMinMs", "setTitleMinMs", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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
