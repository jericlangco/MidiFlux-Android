package com.midioke.app.midi;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0006H×\u0001J\t\u0010\u0016\u001a\u00020\u0017H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m440d2 = {"Lcom/midioke/app/midi/NoteSpan;", "", "startMs", "", "endMs", "key", "", "<init>", "(JJI)V", "getStartMs", "()J", "getEndMs", "getKey", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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

    public final long getEndMs() {
        return this.endMs;
    }

    public final int getKey() {
        return this.key;
    }

    public final long getStartMs() {
        return this.startMs;
    }
}
