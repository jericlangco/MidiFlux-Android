package com.midioke.app.midi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class LyricGap {
    public static final int $stable = 8;
    private final long[] countBeats;
    private final long fromMs;
    private final boolean intro;
    private final long labelFromMs;
    private final int nextLine;
    private final boolean showLabel;
    private final long toMs;

    public LyricGap(long j, long j2, int i, long j3, boolean z, long[] countBeats, boolean z2) {
        Intrinsics.checkNotNullParameter(countBeats, "countBeats");
        this.fromMs = j;
        this.toMs = j2;
        this.nextLine = i;
        this.labelFromMs = j3;
        this.showLabel = z;
        this.countBeats = countBeats;
        this.intro = z2;
    }

    public /* synthetic */ LyricGap(long j, long j2, int i, long j3, boolean z, long[] jArr, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, i, j3, z, jArr, (i2 & 64) != 0 ? false : z2);
    }

    public final long getFromMs() {
        return this.fromMs;
    }

    public final long getToMs() {
        return this.toMs;
    }

    public final int getNextLine() {
        return this.nextLine;
    }

    public final long getLabelFromMs() {
        return this.labelFromMs;
    }

    public final boolean getShowLabel() {
        return this.showLabel;
    }

    public final long[] getCountBeats() {
        return this.countBeats;
    }

    public final boolean getIntro() {
        return this.intro;
    }
}
