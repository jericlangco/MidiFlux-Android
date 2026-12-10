package com.midioke.app.midi;


/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class NoteSpan {
    public static final int $stable = 0;
    private final long endMs;
    private final int key;
    private final long startMs;

    public static /* synthetic */ NoteSpan copy$default(NoteSpan noteSpan, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = noteSpan.startMs;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = noteSpan.endMs;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = noteSpan.key;
        }
        return noteSpan.copy(j3, j4, i);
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
    public final int getKey() {
        return this.key;
    }

    public final NoteSpan copy(long startMs, long endMs, int key) {
        return new NoteSpan(startMs, endMs, key);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteSpan)) {
            return false;
        }
        NoteSpan noteSpan = (NoteSpan) other;
        return this.startMs == noteSpan.startMs && this.endMs == noteSpan.endMs && this.key == noteSpan.key;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startMs) * 31) + Long.hashCode(this.endMs)) * 31) + Integer.hashCode(this.key);
    }

    public String toString() {
        return "NoteSpan(startMs=" + this.startMs + ", endMs=" + this.endMs + ", key=" + this.key + ")";
    }

    public NoteSpan(long j, long j2, int i) {
        this.startMs = j;
        this.endMs = j2;
        this.key = i;
    }

}
