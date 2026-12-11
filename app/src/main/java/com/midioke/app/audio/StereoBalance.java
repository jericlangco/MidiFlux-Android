package com.midioke.app.audio;

/**
 * Stereo balance stage ported from the MidiOke v3.4.2 processing behavior.
 * Kept in the original JNI package namespace for audio-engine compatibility.
 */
public final class StereoBalance {
    public static final StereoBalance INSTANCE = new StereoBalance();

    private static volatile boolean enabled;
    private static volatile float balance;

    private StereoBalance() {}

    public void configure(boolean isEnabled, float value) {
        enabled = isEnabled;
        balance = Math.max(-1.0f, Math.min(1.0f, value));
    }

    public void process(short[] samples, int frames) {
        if (samples == null) throw new IllegalArgumentException("PCM samples must not be null");
        if (!enabled) return;
        int count = Math.min(Math.max(0, frames), samples.length / 2);
        float current = balance;
        float leftGain = current > 0.0f ? 1.0f - current : 1.0f;
        float rightGain = current < 0.0f ? 1.0f + current : 1.0f;
        for (int frame = 0; frame < count; frame++) {
            int index = frame * 2;
            samples[index] = clamp(Math.round(samples[index] * leftGain));
            samples[index + 1] = clamp(Math.round(samples[index + 1] * rightGain));
        }
    }

    private static short clamp(int value) {
        return (short) Math.max(Short.MIN_VALUE, Math.min(Short.MAX_VALUE, value));
    }
}
