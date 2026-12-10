package com.midioke.app.audio;

/**
 * JNI-compatible offline renderer bridge for libmidioke.so.
 * Preserve the original fully-qualified class name for native symbol lookup.
 */
public final class OfflineMidiSynth {
    public static final OfflineMidiSynth INSTANCE = new OfflineMidiSynth();

    static {
        System.loadLibrary("midioke");
    }

    private OfflineMidiSynth() {}

    public native boolean loadEvents(int[] times, int[] data, long durationMs);
    public native boolean loadSoundFont(String path);
    public native void release();
    public native void render(short[] output, int frames);
    public native void setChannelGain(int channel, float gain);
    public native void setGuideChannel(int channel);
    public native void setup(int sampleRate);
}
