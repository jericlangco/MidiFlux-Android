package com.midioke.app.audio;

import java.util.Arrays;

/**
 * Stereo Schroeder-style reverb ported from the recovered MidiOke v3.4.2
 * Reverb implementation. Original comb/all-pass lengths and coefficients
 * are retained; Android preferences and Compose state are intentionally
 * kept outside the real-time DSP class.
 */
public final class Reverb {
    public static final Reverb INSTANCE = new Reverb();
    public static final float DEFAULT_LEVEL = 0.3f;

    private static final int COMBS = 8;
    private static final int ALLPASS = 4;
    private static final float ALLPASS_FB = 0.5f;
    private static final float DAMP = 0.2f;
    private static final float FEEDBACK = 0.84f;
    private static final float INPUT_GAIN = 0.015f;
    private static final int SPREAD = 23;
    private static final float WET_SCALE = 0.8f;
    private static final int[] COMB_T = {1116, 1188, 1277, 1356, 1422, 1491, 1557, 1617};
    private static final int[] ALLPASS_T = {556, 441, 341, 225};

    private static volatile boolean enabled = true;
    private static volatile float level = DEFAULT_LEVEL;
    private static volatile int sampleRate = 48000;
    private static volatile boolean flush;

    private static int builtRate;
    private static final int[] combIndexLeft = new int[COMBS];
    private static final int[] combIndexRight = new int[COMBS];
    private static final float[] combStoreLeft = new float[COMBS];
    private static final float[] combStoreRight = new float[COMBS];
    private static final int[] allPassIndexLeft = new int[ALLPASS];
    private static final int[] allPassIndexRight = new int[ALLPASS];
    private static float[][] combLeft = makeInitialBuffers(COMB_T.length);
    private static float[][] combRight = makeInitialBuffers(COMB_T.length);
    private static float[][] allPassLeft = makeInitialBuffers(ALLPASS);
    private static float[][] allPassRight = makeInitialBuffers(ALLPASS);

    private Reverb() {}

    private static float[][] makeInitialBuffers(int count) {
        float[][] buffers = new float[count][];
        for (int i = 0; i < count; i++) buffers[i] = new float[1];
        return buffers;
    }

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

        float wet = currentLevel * WET_SCALE;
        float dry = 1.0f - (currentLevel * 0.3f);
        int count = Math.min(frames, pcm.length / 2);

        for (int frame = 0; frame < count; frame++) {
            int sampleIndex = frame * 2;
            float inputLeft = pcm[sampleIndex] / 32768.0f;
            float inputRight = pcm[sampleIndex + 1] / 32768.0f;
            float monoInput = (inputLeft + inputRight) * INPUT_GAIN;

            float wetLeft = 0.0f;
            float wetRight = 0.0f;

            for (int comb = 0; comb < COMBS; comb++) {
                float[] leftBuffer = combLeft[comb];
                int leftIndex = combIndexLeft[comb];
                float leftTap = leftBuffer[leftIndex];
                float leftDamped = (leftTap * WET_SCALE) + (combStoreLeft[comb] * DAMP);
                if (Math.abs(leftDamped) < 1.0E-18f) leftDamped = 0.0f;
                combStoreLeft[comb] = leftDamped;
                leftBuffer[leftIndex] = monoInput + (leftDamped * FEEDBACK);
                leftIndex++;
                if (leftIndex >= leftBuffer.length) leftIndex = 0;
                combIndexLeft[comb] = leftIndex;
                wetLeft += leftTap;

                float[] rightBuffer = combRight[comb];
                int rightIndex = combIndexRight[comb];
                float rightTap = rightBuffer[rightIndex];
                float rightDamped = (rightTap * WET_SCALE) + (combStoreRight[comb] * DAMP);
                if (Math.abs(rightDamped) < 1.0E-18f) rightDamped = 0.0f;
                combStoreRight[comb] = rightDamped;
                rightBuffer[rightIndex] = monoInput + (rightDamped * FEEDBACK);
                rightIndex++;
                if (rightIndex >= rightBuffer.length) rightIndex = 0;
                combIndexRight[comb] = rightIndex;
                wetRight += rightTap;
            }

            for (int stage = 0; stage < ALLPASS; stage++) {
                float[] leftBuffer = allPassLeft[stage];
                int leftIndex = allPassIndexLeft[stage];
                float leftTap = leftBuffer[leftIndex];
                leftBuffer[leftIndex] = wetLeft + (leftTap * ALLPASS_FB);
                wetLeft = leftTap - wetLeft;
                leftIndex++;
                if (leftIndex >= leftBuffer.length) leftIndex = 0;
                allPassIndexLeft[stage] = leftIndex;

                float[] rightBuffer = allPassRight[stage];
                int rightIndex = allPassIndexRight[stage];
                float rightTap = rightBuffer[rightIndex];
                rightBuffer[rightIndex] = wetRight + (ALLPASS_FB * rightTap);
                wetRight = rightTap - wetRight;
                rightIndex++;
                if (rightIndex >= rightBuffer.length) rightIndex = 0;
                allPassIndexRight[stage] = rightIndex;
            }

            pcm[sampleIndex] = clampToPcm((inputLeft * dry + wetLeft * wet) * 32767.0f);
            pcm[sampleIndex + 1] = clampToPcm((inputRight * dry + wetRight * wet) * 32767.0f);
        }
    }

    private static int scaledSize(float scale, int base, int spread) {
        return Math.max(8, (int) ((base + spread) * scale));
    }

    private static void build(int rate) {
        float scale = rate / 44100.0f;
        combLeft = new float[COMBS][];
        combRight = new float[COMBS][];
        allPassLeft = new float[ALLPASS][];
        allPassRight = new float[ALLPASS][];

        for (int i = 0; i < COMBS; i++) {
            combLeft[i] = new float[scaledSize(scale, COMB_T[i], 0)];
            combRight[i] = new float[scaledSize(scale, COMB_T[i], SPREAD)];
        }
        for (int i = 0; i < ALLPASS; i++) {
            allPassLeft[i] = new float[scaledSize(scale, ALLPASS_T[i], 0)];
            allPassRight[i] = new float[scaledSize(scale, ALLPASS_T[i], SPREAD)];
        }

        Arrays.fill(combIndexLeft, 0);
        Arrays.fill(combIndexRight, 0);
        Arrays.fill(combStoreLeft, 0.0f);
        Arrays.fill(combStoreRight, 0.0f);
        Arrays.fill(allPassIndexLeft, 0);
        Arrays.fill(allPassIndexRight, 0);
        builtRate = rate;
    }

    private static void clearBuffers() {
        for (float[] buffer : combLeft) Arrays.fill(buffer, 0.0f);
        for (float[] buffer : combRight) Arrays.fill(buffer, 0.0f);
        for (float[] buffer : allPassLeft) Arrays.fill(buffer, 0.0f);
        for (float[] buffer : allPassRight) Arrays.fill(buffer, 0.0f);
        Arrays.fill(combIndexLeft, 0);
        Arrays.fill(combIndexRight, 0);
        Arrays.fill(combStoreLeft, 0.0f);
        Arrays.fill(combStoreRight, 0.0f);
        Arrays.fill(allPassIndexLeft, 0);
        Arrays.fill(allPassIndexRight, 0);
    }

    private static short clampToPcm(float value) {
        return (short) Math.max(-32768, Math.min(32767, (int) value));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
