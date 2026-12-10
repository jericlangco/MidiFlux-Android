package com.midioke.app.audio;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Mp3PcmDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, m440d2 = {"Lcom/midioke/app/audio/DecodedPcm;", "", "samples", "", "length", "", "sampleRate", "channels", "<init>", "([SIII)V", "getSamples", "()[S", "getLength", "()I", "getSampleRate", "getChannels", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class DecodedPcm {
    public static final int $stable = 8;
    private final int channels;
    private final int length;
    private final int sampleRate;
    private final short[] samples;

    public DecodedPcm(short[] samples, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        this.samples = samples;
        this.length = i;
        this.sampleRate = i2;
        this.channels = i3;
    }

    public final short[] getSamples() {
        return this.samples;
    }

    public final int getLength() {
        return this.length;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final int getChannels() {
        return this.channels;
    }
}
