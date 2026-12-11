package com.midioke.app.audio;

import java.util.Arrays;

/**
 * PCM chorus processor ported from the recovered MidiOke v3.4.2 Chorus.
 *
 * Keeps the original delay/modulation constants and stereo interpolation
 * behavior while removing Compose and SharedPreferences dependencies.
 */
public final class Chorus {
    public static final Chorus INSTANCE = new Chorus();
    public static final float DEFAULT_LEVEL = 0.35f;

    private static final float BASE_MS = 14.0f;
    private static final float DEPTH_MS = 3.5f;
    private static final float RATE_L_HZ = 0.55f;
    private static final float RATE_R_HZ = 0.71f;
    private static final float TWO_PI = 6.2831855f;

    private static volatile boolean enabled = true;
    private static volatile float level = DEFAULT_LEVEL;
    private static volatile int sampleRate = 48000;
    private static volatile boolean flush;

    private static int builtRate;
    private static int mask;
    private static int writeIndex;
    private static float phaseLeft;
    private static float phaseRight = 1.7f;
    private static float[] bufferLeft = new float[1];
    private static float[] bufferRight = new float[1];

    private Chorus() {}

    public void configure(boolean isEnabled, float value) {
        enabled = isEnabled;
        level = clamp(value, 0.0f, 1.0f);
    }

    public void setSampleRate(int rate) {
        if (rate <= 0) throw new IllegalArgumentException("Sample rate must be positive");
        sampleRate = rate;
    }

    public void clearTail() {
        flush = true;
    }

    public void reset() {
        configure(true, DEFAULT_LEVEL);
        clearTail();
    }

    public void process(short[] pcm, int frames) {
        if (pcm == null) throw new IllegalArgumentException("PCM samples must not be null");
        if (frames < 0) throw new IllegalArgumentException("Frame count must not be negative");

        if (flush) {
            flush = false;
            clearBuffers();
        }

        float currentLevel = level;
        if (!enabled || currentLevel <= 0.001f) return;

        int rate = sampleRate;
        if (rate != builtRate) build(rate);

        float wet = currentLevel * 0.6f;
        float dry = 1.0f - (currentLevel * 0.2f);
        float delayScale = rate / 1000.0f;
        float phaseStepLeft = 3.4557521f / rate;
        float phaseStepRight = 4.4610615f / rate;
        int count = Math.min(frames, pcm.length / 2);

        for (int frame = 0; frame < count; frame++) {
            int index = frame * 2;
            float left = pcm[index] / 32768.0f;
            float right = pcm[index + 1] / 32768.0f;

            bufferLeft[writeIndex] = left;
            bufferRight[writeIndex] = right;

            float delayLeft = (((float) Math.sin(phaseLeft)) * DEPTH_MS + BASE_MS) * delayScale;
            float delayRight = (BASE_MS - ((float) Math.sin(phaseRight)) * DEPTH_MS) * delayScale;

            int wholeLeft = (int) Math.floor(delayLeft);
            float sampleLeft = bufferLeft[(writeIndex - wholeLeft) & mask];
            float delayedLeft = sampleLeft + ((bufferLeft[(writeIndex - wholeLeft - 1) & mask] - sampleLeft)
                    * (delayLeft - wholeLeft));

            int wholeRight = (int) Math.floor(delayRight);
            float sampleRight = bufferRight[(writeIndex - wholeRight) & mask];
            float delayedRight = sampleRight + ((bufferRight[(writeIndex - wholeRight - 1) & mask] - sampleRight)
                    * (delayRight - wholeRight));

            writeIndex = (writeIndex + 1) & mask;

            phaseLeft += phaseStepLeft;
            if (phaseLeft > TWO_PI) phaseLeft -= TWO_PI;
            phaseRight += phaseStepRight;
            if (phaseRight > TWO_PI) phaseRight -= TWO_PI;

            pcm[index] = clampToPcm((left * dry + delayedLeft * wet) * 32767.0f);
            pcm[index + 1] = clampToPcm((right * dry + delayedRight * wet) * 32767.0f);
        }
    }

    private static void build(int rate) {
        int size = 1;
        while (size < (rate / 20) + 8) size <<= 1;
        bufferLeft = new float[size];
        bufferRight = new float[size];
        mask = size - 1;
        writeIndex = 0;
        builtRate = rate;
        phaseLeft = 0.0f;
        phaseRight = 1.7f;
    }

    private static void clearBuffers() {
        Arrays.fill(bufferLeft, 0.0f);
        Arrays.fill(bufferRight, 0.0f);
        writeIndex = 0;
        phaseLeft = 0.0f;
        phaseRight = 1.7f;
    }

    private static short clampToPcm(float value) {
        return (short) Math.max(-32768, Math.min(32767, (int) value));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
