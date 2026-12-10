package com.midioke.app.audio;

import com.midioke.protocol.Protocol;
import kotlin.Metadata;

/* JADX INFO: compiled from: OfflineMidiSynth.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086 J\u0011\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086 J!\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086 J\u0019\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0007H\u0086 J\t\u0010\u0016\u001a\u00020\u0005H\u0086 J\u0011\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0007H\u0086 J\u0019\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH\u0086 ¨\u0006\u001c"}, m440d2 = {"Lcom/midioke/app/audio/OfflineMidiSynth;", "", "<init>", "()V", "setup", "", "sampleRate", "", "loadSoundFont", "", "path", "", "loadEvents", "times", "", "data", "durationMs", "", "render", "out", "", "frames", "release", "setGuideChannel", "channel", "setChannelGain", "gain", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class OfflineMidiSynth {
    public static final int $stable = 0;
    public static final OfflineMidiSynth INSTANCE = new OfflineMidiSynth();

    public final native boolean loadEvents(int[] times, int[] data, long durationMs);

    public final native boolean loadSoundFont(String path);

    public final native void release();

    public final native void render(short[] out, int frames);

    public final native void setChannelGain(int channel, float gain);

    public final native void setGuideChannel(int channel);

    public final native void setup(int sampleRate);

    private OfflineMidiSynth() {
    }

    static {
        System.loadLibrary(Protocol.QR_SCHEME);
    }
}
