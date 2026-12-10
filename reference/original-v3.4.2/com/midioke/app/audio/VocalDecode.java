package com.midioke.app.audio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlignmentAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/audio/VocalDecode;", "", "pcm", "Lcom/midioke/app/audio/DecodedPcm;", "peaks", "", "<init>", "(Lcom/midioke/app/audio/DecodedPcm;[F)V", "getPcm", "()Lcom/midioke/app/audio/DecodedPcm;", "getPeaks", "()[F", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class VocalDecode {
    public static final int $stable = 8;
    private final DecodedPcm pcm;
    private final float[] peaks;

    public VocalDecode(DecodedPcm pcm, float[] peaks) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        Intrinsics.checkNotNullParameter(peaks, "peaks");
        this.pcm = pcm;
        this.peaks = peaks;
    }

    public final DecodedPcm getPcm() {
        return this.pcm;
    }

    public final float[] getPeaks() {
        return this.peaks;
    }
}
