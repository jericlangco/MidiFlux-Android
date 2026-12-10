package com.midioke.app.midi;


/* JADX INFO: renamed from: com.midioke.app.midi.Sy */
/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class C2960Sy {
    public static final int $stable = 0;
    private final int charEnd;
    private final int charStart;
    private final long endMs;
    private final long startMs;

    public static /* synthetic */ C2960Sy copy$default(C2960Sy c2960Sy, long j, long j2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = c2960Sy.startMs;
        }
        long j3 = j;
        if ((i3 & 2) != 0) {
            j2 = c2960Sy.endMs;
        }
        long j4 = j2;
        if ((i3 & 4) != 0) {
            i = c2960Sy.charStart;
        }
        int i4 = i;
        if ((i3 & 8) != 0) {
            i2 = c2960Sy.charEnd;
        }
        return c2960Sy.copy(j3, j4, i4, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getEndMs() {
        return this.endMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCharStart() {
        return this.charStart;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCharEnd() {
        return this.charEnd;
    }

    public final C2960Sy copy(long startMs, long endMs, int charStart, int charEnd) {
        return new C2960Sy(startMs, endMs, charStart, charEnd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C2960Sy)) {
            return false;
        }
        C2960Sy c2960Sy = (C2960Sy) other;
        return this.startMs == c2960Sy.startMs && this.endMs == c2960Sy.endMs && this.charStart == c2960Sy.charStart && this.charEnd == c2960Sy.charEnd;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs)) * 31) + Integer.hashCode(this.charStart)) * 31) + Integer.hashCode(this.charEnd);
    }

    public String toString() {
        return "Sy(startMs=" + this.startMs + ", endMs=" + this.endMs + ", charStart=" + this.charStart + ", charEnd=" + this.charEnd + ")";
    }

    public C2960Sy(long j, long j2, int i, int i2) {
        this.startMs = j;
        this.endMs = j2;
        this.charStart = i;
        this.charEnd = i2;
    }

    public final int getCharEnd() {
        return this.charEnd;
    }

    public final int getCharStart() {
        return this.charStart;
    }

    public final long getEndMs() {
        return this.endMs;
    }

    public final long getStartMs() {
        return this.startMs;
    }
}
