package com.midioke.app.audio;

import com.midioke.protocol.Protocol;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: NativeSynth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0017\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0011\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0082 J\u0011\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0086 J\t\u0010\f\u001a\u00020\u000bH\u0086 J\u0011\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086 J\u0011\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H\u0086 J\u0011\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0007H\u0086 J\u0011\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0086 J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0018J!\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0018H\u0082 J\u001e\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0018J!\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0018H\u0082 J\u0016\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0007J\u0019\u0010$\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0007H\u0082 J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0018J\u0011\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0018H\u0082 J\t\u0010(\u001a\u00020)H\u0086 J\u0011\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0016H\u0086 J\u0011\u0010,\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0007H\u0086 J\u000e\u0010.\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0007J\u0011\u00100\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u0007H\u0082 J\u0016\u00103\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0016J\u0006\u00106\u001a\u00020\u0005J\u0010\u00107\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0007H\u0002J\u0019\u00108\u001a\u00020\u00052\u0006\u0010/\u001a\u00020\u00072\u0006\u00105\u001a\u00020\u0016H\u0082 J\u0011\u00109\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u0016H\u0086 J\t\u0010:\u001a\u00020\u0005H\u0086 R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, m440d2 = {"Lcom/midioke/app/audio/NativeSynth;", "", "<init>", "()V", "setup", "", "sampleRate", "", "setupNative", "setHighQuality", DebugKt.DEBUG_PROPERTY_VALUE_ON, "", "isHighQuality", "loadSoundFont", "path", "", "setPolyphony", "voices", "setDrumKit", "program", "setDrumRichness", "richness", "", "loadEvents", "", "times", "", "data", "durationMs", "loadEventsNative", "replaceEvents", "replaceEventsNative", "render", "out", "", "frames", "renderRaw", "seek", "ms", "seekNative", "positionMs", "", "setSpeed", "speed", "setTranspose", "semitones", "setGuideChannel", "channel", "setGuideChannelNative", "baseGain", "", "setChannelGain", "ch", "gain", "applyMixer", "pushGain", "setChannelGainNative", "setMasterGain", "release", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class NativeSynth {
    public static final int $stable;
    public static final NativeSynth INSTANCE = new NativeSynth();
    private static final float[] baseGain;

    private final native long loadEventsNative(int[] times, int[] data, long durationMs);

    private final native void renderRaw(short[] out, int frames);

    private final native long replaceEventsNative(int[] times, int[] data, long durationMs);

    private final native void seekNative(long ms);

    private final native void setChannelGainNative(int channel, float gain);

    private final native void setGuideChannelNative(int channel);

    private final native void setupNative(int sampleRate);

    public final native boolean isHighQuality();

    public final native boolean loadSoundFont(String path);

    public final native double positionMs();

    public final native void release();

    public final native void setDrumKit(int program);

    public final native void setDrumRichness(float richness);

    public final native void setHighQuality(boolean on);

    public final native void setMasterGain(float gain);

    public final native void setPolyphony(int voices);

    public final native void setSpeed(float speed);

    public final native void setTranspose(int semitones);

    private NativeSynth() {
    }

    static {
        System.loadLibrary(Protocol.QR_SCHEME);
        float[] fArr = new float[16];
        for (int i = 0; i < 16; i++) {
            fArr[i] = 1.0f;
        }
        baseGain = fArr;
        $stable = 8;
    }

    public final void setup(int sampleRate) {
        Equalizer.INSTANCE.setSampleRate(sampleRate);
        Clarity.INSTANCE.setSampleRate(sampleRate);
        Reverb.INSTANCE.setSampleRate(sampleRate);
        Chorus.INSTANCE.setSampleRate(sampleRate);
        DynamicsProcessor.INSTANCE.setSampleRate(sampleRate);
        VocalPcmMixer.INSTANCE.setSampleRate(sampleRate);
        setupNative(sampleRate);
    }

    public final long loadEvents(int[] times, int[] data, long durationMs) {
        Intrinsics.checkNotNullParameter(times, "times");
        Intrinsics.checkNotNullParameter(data, "data");
        Chorus.INSTANCE.clearTail();
        Reverb.INSTANCE.clearTail();
        DynamicsProcessor.INSTANCE.newSong();
        Mixer.INSTANCE.analyze(data);
        VocalPcmMixer.INSTANCE.awaitReady(25000L);
        return loadEventsNative(times, data, durationMs);
    }

    public final long replaceEvents(int[] times, int[] data, long durationMs) {
        Intrinsics.checkNotNullParameter(times, "times");
        Intrinsics.checkNotNullParameter(data, "data");
        return replaceEventsNative(times, data, durationMs);
    }

    public final void render(short[] out, int frames) {
        Intrinsics.checkNotNullParameter(out, "out");
        boolean zIsActive = VocalPcmMixer.INSTANCE.isActive();
        double dPositionMs = zIsActive ? positionMs() : 0.0d;
        renderRaw(out, frames);
        Chorus.INSTANCE.process(out, frames);
        Reverb.INSTANCE.process(out, frames);
        Clarity.INSTANCE.process(out, frames);
        Equalizer.INSTANCE.process(out, frames);
        DynamicsProcessor.INSTANCE.process(out, frames);
        if (zIsActive) {
            VocalPcmMixer.INSTANCE.mix(out, frames, dPositionMs, positionMs());
        }
        StereoBalance.INSTANCE.process(out, frames);
    }

    public final void seek(long ms) {
        Chorus.INSTANCE.clearTail();
        Reverb.INSTANCE.clearTail();
        DynamicsProcessor.INSTANCE.clearTail();
        seekNative(ms);
    }

    public final void setGuideChannel(int channel) {
        Mixer.INSTANCE.setGuide(channel);
        setGuideChannelNative(channel);
    }

    public final void setChannelGain(int ch, float gain) {
        if (ch < 0 || ch >= 16) {
            return;
        }
        baseGain[ch] = gain;
        pushGain(ch);
    }

    public final void applyMixer() {
        for (int i = 0; i < 16; i++) {
            pushGain(i);
        }
    }

    private final void pushGain(int ch) {
        setChannelGainNative(ch, baseGain[ch] * Mixer.INSTANCE.factor(ch));
    }
}
