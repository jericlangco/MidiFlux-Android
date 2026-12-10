package com.midioke.app.midi;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001a"}, m440d2 = {"Lcom/midioke/app/midi/LyricGap;", "", "fromMs", "", "toMs", "nextLine", "", "labelFromMs", "showLabel", "", "countBeats", "", "intro", "<init>", "(JJIJZ[JZ)V", "getFromMs", "()J", "getToMs", "getNextLine", "()I", "getLabelFromMs", "getShowLabel", "()Z", "getCountBeats", "()[J", "getIntro", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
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
