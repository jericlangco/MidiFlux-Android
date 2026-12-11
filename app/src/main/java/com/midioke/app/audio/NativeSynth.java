package com.midioke.app.audio;

/**
 * JNI-compatible MidiOke v3.4.2 native synthesizer bridge.
 *
 * Keep this package and class name: libmidioke.so exports JNI symbols
 * against com.midioke.app.audio.NativeSynth. This deliberately small
 * bridge avoids pulling the original app's decompiler-generated Kotlin
 * helper graph into the first native integration milestone.
 */
public final class NativeSynth {
    public static final NativeSynth INSTANCE = new NativeSynth();
    private static final float[] baseGain = new float[16];

    static {
        java.util.Arrays.fill(baseGain, 1.0f);
    }

    static {
        System.loadLibrary("midioke");
    }

    private NativeSynth() {}

    private native void setupNative(int sampleRate);
    private native long loadEventsNative(int[] times, int[] data, long durationMs);
    private native long replaceEventsNative(int[] times, int[] data, long durationMs);
    private native void renderRaw(short[] out, int frames);
    private native void seekNative(long ms);
    private native void setChannelGainNative(int channel, float gain);
    private native void setGuideChannelNative(int channel);

    public native boolean isHighQuality();
    public native boolean loadSoundFont(String path);
    public native double positionMs();
    public native void release();
    public native void setDrumKit(int program);
    public native void setDrumRichness(float richness);
    public native void setHighQuality(boolean enabled);
    public native void setMasterGain(float gain);
    public native void setPolyphony(int voices);
    public native void setSpeed(float speed);
    public native void setTranspose(int semitones);

    public void setup(int sampleRate) {
        Chorus.INSTANCE.setSampleRate(sampleRate);
        Reverb.INSTANCE.setSampleRate(sampleRate);
        Clarity.INSTANCE.setSampleRate(sampleRate);
        Equalizer.INSTANCE.setSampleRate(sampleRate);
        DynamicsProcessor.INSTANCE.setSampleRate(sampleRate);
        setupNative(sampleRate);
    }

    public long loadEvents(int[] times, int[] data, long durationMs) {
        if (times == null || data == null) {
            throw new IllegalArgumentException("MIDI event arrays must not be null");
        }
        Chorus.INSTANCE.clearTail();
        Reverb.INSTANCE.clearTail();
        DynamicsProcessor.INSTANCE.newSong();
        Mixer.INSTANCE.analyze(data);
        applyMixer();
        return loadEventsNative(times, data, durationMs);
    }

    public long replaceEvents(int[] times, int[] data, long durationMs) {
        if (times == null || data == null) {
            throw new IllegalArgumentException("MIDI event arrays must not be null");
        }
        return replaceEventsNative(times, data, durationMs);
    }

    public void render(short[] output, int frames) {
        if (output == null || frames < 0 || output.length < frames * 2) {
            throw new IllegalArgumentException("Output must hold stereo PCM for the requested frames");
        }
        renderRaw(output, frames);
        Chorus.INSTANCE.process(output, frames);
        Reverb.INSTANCE.process(output, frames);
        Clarity.INSTANCE.process(output, frames);
        Equalizer.INSTANCE.process(output, frames);
        DynamicsProcessor.INSTANCE.process(output, frames);
        StereoBalance.INSTANCE.process(output, frames);
    }

    public void seek(long milliseconds) {
        Chorus.INSTANCE.clearTail();
        Reverb.INSTANCE.clearTail();
        DynamicsProcessor.INSTANCE.clearTail();
        seekNative(milliseconds);
    }

    public void setGuideChannel(int channel) {
        Mixer.INSTANCE.setGuide(channel);
        setGuideChannelNative(channel);
    }

    public void setChannelGain(int channel, float gain) {
        if (channel >= 0 && channel < 16) {
            baseGain[channel] = gain;
            pushGain(channel);
        }
    }

    public void applyMixer() {
        for (int channel = 0; channel < 16; channel++) pushGain(channel);
    }

    private void pushGain(int channel) {
        setChannelGainNative(channel, baseGain[channel] * Mixer.INSTANCE.factor(channel));
    }
}
