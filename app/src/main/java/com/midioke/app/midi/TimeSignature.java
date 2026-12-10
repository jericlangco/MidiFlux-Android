package com.midioke.app.midi;

import kotlin.Metadata;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0005H×\u0001J\t\u0010\u0016\u001a\u00020\u0017H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m440d2 = {"Lcom/midioke/app/midi/TimeSignature;", "", "startMs", "", "numerator", "", "denominator", "<init>", "(JII)V", "getStartMs", "()J", "getNumerator", "()I", "getDenominator", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final /* data */ class TimeSignature {
    public static final int $stable = 0;
    private final int denominator;
    private final int numerator;
    private final long startMs;

    public static /* synthetic */ TimeSignature copy$default(TimeSignature timeSignature, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j = timeSignature.startMs;
        }
        if ((i3 & 2) != 0) {
            i = timeSignature.numerator;
        }
        if ((i3 & 4) != 0) {
            i2 = timeSignature.denominator;
        }
        return timeSignature.copy(j, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartMs() {
        return this.startMs;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNumerator() {
        return this.numerator;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDenominator() {
        return this.denominator;
    }

    public final TimeSignature copy(long startMs, int numerator, int denominator) {
        return new TimeSignature(startMs, numerator, denominator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeSignature)) {
            return false;
        }
        TimeSignature timeSignature = (TimeSignature) other;
        return this.startMs == timeSignature.startMs && this.numerator == timeSignature.numerator && this.denominator == timeSignature.denominator;
    }

    public int hashCode() {
        return (((Long.hashCode(this.startMs) * 31) + Integer.hashCode(this.numerator)) * 31) + Integer.hashCode(this.denominator);
    }

    public String toString() {
        return "TimeSignature(startMs=" + this.startMs + ", numerator=" + this.numerator + ", denominator=" + this.denominator + ")";
    }

    public TimeSignature(long j, int i, int i2) {
        this.startMs = j;
        this.numerator = i;
        this.denominator = i2;
    }

    public final int getDenominator() {
        return this.denominator;
    }

    public final int getNumerator() {
        return this.numerator;
    }

    public final long getStartMs() {
        return this.startMs;
    }
}
