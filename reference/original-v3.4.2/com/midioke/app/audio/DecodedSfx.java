package com.midioke.app.audio;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mp3PcmDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÇ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H×\u0003J\t\u0010\u0015\u001a\u00020\u0005H×\u0001J\t\u0010\u0016\u001a\u00020\u0017H×\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m440d2 = {"Lcom/midioke/app/audio/DecodedSfx;", "", "samples", "", "sampleRate", "", "channels", "<init>", "([SII)V", "getSamples", "()[S", "getSampleRate", "()I", "getChannels", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final /* data */ class DecodedSfx {
    public static final int $stable = 8;
    private final int channels;
    private final int sampleRate;
    private final short[] samples;

    public static /* synthetic */ DecodedSfx copy$default(DecodedSfx decodedSfx, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            sArr = decodedSfx.samples;
        }
        if ((i3 & 2) != 0) {
            i = decodedSfx.sampleRate;
        }
        if ((i3 & 4) != 0) {
            i2 = decodedSfx.channels;
        }
        return decodedSfx.copy(sArr, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final short[] getSamples() {
        return this.samples;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSampleRate() {
        return this.sampleRate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getChannels() {
        return this.channels;
    }

    public final DecodedSfx copy(short[] samples, int sampleRate, int channels) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        return new DecodedSfx(samples, sampleRate, channels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DecodedSfx)) {
            return false;
        }
        DecodedSfx decodedSfx = (DecodedSfx) other;
        return Intrinsics.areEqual(this.samples, decodedSfx.samples) && this.sampleRate == decodedSfx.sampleRate && this.channels == decodedSfx.channels;
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.samples) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.channels);
    }

    public String toString() {
        return "DecodedSfx(samples=" + Arrays.toString(this.samples) + ", sampleRate=" + this.sampleRate + ", channels=" + this.channels + ")";
    }

    public DecodedSfx(short[] samples, int i, int i2) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        this.samples = samples;
        this.sampleRate = i;
        this.channels = i2;
    }

    public final short[] getSamples() {
        return this.samples;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final int getChannels() {
        return this.channels;
    }
}
