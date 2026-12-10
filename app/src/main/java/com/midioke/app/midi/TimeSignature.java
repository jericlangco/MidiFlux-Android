package com.midioke.app.midi;


/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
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

}
