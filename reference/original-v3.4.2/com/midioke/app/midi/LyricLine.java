package com.midioke.app.midi;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÇ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0019\u001a\u00020\u001aH×\u0001J\t\u0010\u001b\u001a\u00020\u0003H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001c"}, m440d2 = {"Lcom/midioke/app/midi/LyricLine;", "", "text", "", "syl", "", "Lcom/midioke/app/midi/Sy;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getText", "()Ljava/lang/String;", "getSyl", "()Ljava/util/List;", "startMs", "", "getStartMs", "()J", "endMs", "getEndMs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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

    public final String getText() {
        return this.text;
    }

    public final long getStartMs() {
        return ((C2960Sy) CollectionsKt.first((List) this.syl)).getStartMs();
    }

    public final long getEndMs() {
        return ((C2960Sy) CollectionsKt.last((List) this.syl)).getEndMs();
    }
}
