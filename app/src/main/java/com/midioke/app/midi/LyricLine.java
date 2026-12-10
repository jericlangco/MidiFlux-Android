package com.midioke.app.midi;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class LyricLine {
    public static final int $stable = 8;
    private final List<C2960Sy> syl;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LyricLine copy$default(LyricLine lyricLine, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = lyricLine.text;
        }
        if ((i & 2) != 0) {
            list = lyricLine.syl;
        }
        return lyricLine.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<C2960Sy> component2() {
        return this.syl;
    }

    public final LyricLine copy(String text, List<C2960Sy> syl) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(syl, "syl");
        return new LyricLine(text, syl);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LyricLine)) {
            return false;
        }
        LyricLine lyricLine = (LyricLine) other;
        return Intrinsics.areEqual(this.text, lyricLine.text) && Intrinsics.areEqual(this.syl, lyricLine.syl);
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.syl.hashCode();
    }

    public String toString() {
        return "LyricLine(text=" + this.text + ", syl=" + this.syl + ")";
    }

    public LyricLine(String text, List<C2960Sy> syl) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(syl, "syl");
        this.text = text;
        this.syl = syl;
    }

    public final List<C2960Sy> getSyl() {
        return this.syl;
    }


    public final long getStartMs() {
        return ((C2960Sy) CollectionsKt.first((List) this.syl)).getStartMs();
    }

    public final long getEndMs() {
        return ((C2960Sy) CollectionsKt.last((List) this.syl)).getEndMs();
    }
}
