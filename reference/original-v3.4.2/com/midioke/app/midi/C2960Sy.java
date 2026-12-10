package com.midioke.app.midi;

import kotlin.Metadata;

/* JADX INFO: renamed from: com.midioke.app.midi.Sy */
/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÇ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0018\u001a\u00020\u0006H×\u0001J\t\u0010\u0019\u001a\u00020\u001aH×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001b"}, m440d2 = {"Lcom/midioke/app/midi/Sy;", "", "startMs", "", "endMs", "charStart", "", "charEnd", "<init>", "(JJII)V", "getStartMs", "()J", "getEndMs", "getCharStart", "()I", "getCharEnd", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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
