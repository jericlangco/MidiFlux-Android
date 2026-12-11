package com.midioke.app.audio;

import java.util.Arrays;

/**
 * Stereo dynamics processor ported from the recovered MidiOke v3.4.2
 * implementation. Compose state and SharedPreferences persistence are
 * intentionally excluded; processing constants and signal path are retained.
 */
public final class DynamicsProcessor {
    public static final DynamicsProcessor INSTANCE = new DynamicsProcessor();
    public static final float DEFAULT_LEVEL = 0.6f;

    private static final int AGC_BLOCK = 64;
    private static final float AGC_MAX_DB = 12.0f;
    private static final float CEILING = 0.89f;
    private static final float COMP_ATTACK_MS = 10.0f;
    private static final float COMP_KNEE_DB = 6.0f;
    private static final float COMP_RELEASE_MS = 160.0f;
    private static final float COMP_THRESH_DB = -18.0f;
    private static final float GATE_DB = -55.0f;
    private static final float GR_STEP_DB = 0.02f;
    private static final float LIM_ATTACK_MS = 0.4f;
    private static final float LIM_RELEASE_MS = 90.0f;
    private static final float LOOKAHEAD_MS = 1.5f;
    private static final float MAX_EXTRA_RATIO = 3.5f;
    private static final float SAFETY = 0.97f;
    private static final float TARGET_DB = -19.0f;
    private static final float WARMUP_S = 1.5f;

    private static volatile boolean enabled = true;
    private static volatile float level = DEFAULT_LEVEL;
    private static volatile int sampleRate = 48000;

    private static float aDownSlow, aFast, aUpSlow;
    private static int agcCount;
    private static float agcDb;
    private static float agcLin = 1.0f;
    private static int builtRate;
    private static float compAtt, compGr, compGrUsed, compRel;
    private static volatile boolean fullReset;
    private static float limAtt, limRel;
    private static float ms, msFast, msSlow;
    private static int pos;
    private static volatile boolean softReset;
    private static int warm, warmFrames;
    private static boolean wasOn;
    private static int lookAhead = 2;
    private static float[] delayLeft = new float[2];
    private static float[] delayRight = new float[2];
    private static float[] requiredGain = new float[2];
    private static float compGrLin = 1.0f;
    private static float limGain = 1.0f;
    private static float winMin = 1.0f;

    private DynamicsProcessor() {}

    public boolean getEnabled() { return enabled; }
    public float getLevel() { return level; }

    public void setEnabled(boolean on) { enabled = on; }
    public void setLevel(float value) { level = clamp(value, 0.0f, 1.0f); }

    public void reset() {
        enabled = true;
        level = DEFAULT_LEVEL;
        fullReset = true;
    }

    public int getSampleRate() { return sampleRate; }

    public void setSampleRate(int rate) {
        if (rate <= 0) throw new IllegalArgumentException("Sample rate must be positive");
        sampleRate = rate;
    }

    public void newSong() { fullReset = true; }
    public void clearTail() { softReset = true; }

    private static float coefficient(float milliseconds, int rate) {
        return (float) Math.exp(-1.0f / ((milliseconds * 0.001f) * rate));
    }

    private static void build(int rate) {
        float fs = rate;
        int delayLength = Math.max(2, (int) ((LOOKAHEAD_MS * fs) / 1000.0f));
        lookAhead = delayLength;
        delayLeft = new float[delayLength];
        delayRight = new float[delayLength];
        requiredGain = new float[delayLength];
        Arrays.fill(requiredGain, 1.0f);

        compAtt = coefficient(COMP_ATTACK_MS, rate);
        compRel = coefficient(COMP_RELEASE_MS, rate);
        msSlow = coefficient(3000.0f, rate);
        msFast = coefficient(300.0f, rate);
        float exponent = -(64.0f / fs);
        aDownSlow = (float) Math.exp(exponent / 0.9f);
        aUpSlow = (float) Math.exp(exponent / 3.0f);
        aFast = (float) Math.exp(exponent / 0.25f);
        limAtt = coefficient(LIM_ATTACK_MS, rate);
        limRel = coefficient(LIM_RELEASE_MS, rate);
        warmFrames = (int) (WARMUP_S * fs);
        builtRate = rate;
        clearAll(true);
    }

    private static void clearAll(boolean resetAgc) {
        Arrays.fill(delayLeft, 0.0f);
        Arrays.fill(delayRight, 0.0f);
        Arrays.fill(requiredGain, 1.0f);
        winMin = 1.0f;
        pos = 0;
        compGr = 0.0f;
        compGrUsed = 0.0f;
        compGrLin = 1.0f;
        limGain = 1.0f;
        if (resetAgc) {
            ms = 0.0f;
            agcDb = 0.0f;
            agcLin = 1.0f;
            agcCount = 0;
            warm = warmFrames;
        }
    }

    public void process(short[] pcm, int frames) {
        if (pcm == null) throw new IllegalArgumentException("PCM samples must not be null");
        if (frames < 0) throw new IllegalArgumentException("Frame count must not be negative");

        int rate = sampleRate;
        if (rate != builtRate) build(rate);

        if (fullReset) {
            fullReset = false;
            softReset = false;
            clearAll(true);
        } else if (softReset) {
            softReset = false;
            clearAll(false);
        }

        if (!enabled) {
            wasOn = false;
            return;
        }
        if (!wasOn) {
            wasOn = true;
            clearAll(true);
        }

        float ratioTerm = (1.0f / ((MAX_EXTRA_RATIO * level) + 1.0f)) - 1.0f;
        float maxAgcDb = level * AGC_MAX_DB;
        int frameCount = Math.min(frames, pcm.length / 2);
        int delayLength = lookAhead;

        for (int frame = 0; frame < frameCount; frame++) {
            int sampleIndex = frame * 2;
            float left = pcm[sampleIndex] * (1.0f / 32768.0f);
            int rightIndex = sampleIndex + 1;
            float right = pcm[rightIndex] * (1.0f / 32768.0f);

            float levelAboveThreshold =
                    ((float) Math.log10(Math.max(Math.abs(left), Math.abs(right)) + 1.0E-9f)
                            * 20.0f) - COMP_THRESH_DB;

            float desiredCompressionDb;
            if (levelAboveThreshold * 2.0f < -COMP_KNEE_DB) {
                desiredCompressionDb = 0.0f;
            } else if (Math.abs(levelAboveThreshold) * 2.0f <= COMP_KNEE_DB) {
                float kneePosition = levelAboveThreshold + (COMP_KNEE_DB * 0.5f);
                desiredCompressionDb = (ratioTerm * kneePosition * kneePosition)
                        / (COMP_KNEE_DB * 2.0f);
            } else {
                desiredCompressionDb = levelAboveThreshold * ratioTerm;
            }

            float delta = compGr - desiredCompressionDb;
            float smoothing = desiredCompressionDb < compGr ? compAtt : compRel;
            compGr = desiredCompressionDb + (delta * smoothing);

            if (compGr < -0.001f
                    && Math.abs(compGr - compGrUsed) > GR_STEP_DB) {
                compGrUsed = compGr;
                compGrLin = (float) Math.pow(10.0, compGr / 20.0);
            }
            if (compGr < -0.001f) {
                left *= compGrLin;
                right *= compGrLin;
            }

            float instantaneousPower = ((left * left) + (right * right)) * 0.5f;
            if (ms < 1.0E-12f && instantaneousPower > 1.0E-7f) {
                ms = instantaneousPower;
            }
            float smoothedPower = instantaneousPower
                    + ((ms - instantaneousPower) * (warm > 0 ? msFast : msSlow));
            ms = smoothedPower;

            int count = agcCount + 1;
            agcCount = count;
            if (count >= AGC_BLOCK) {
                agcCount = 0;
                float measuredDb = (float) Math.log10(smoothedPower + 1.0E-12f) * COMP_ATTACK_MS;
                if (measuredDb > GATE_DB) {
                    float desiredAgcDb = clamp(TARGET_DB - measuredDb,
                            -maxAgcDb, maxAgcDb);
                    float agcSmoothing;
                    if (warm > 0) {
                        agcSmoothing = aFast;
                    } else {
                        agcSmoothing = desiredAgcDb < agcDb ? aDownSlow : aUpSlow;
                    }
                    agcDb = desiredAgcDb + ((agcDb - desiredAgcDb) * agcSmoothing);
                    agcLin = (float) Math.pow(10.0, agcDb / 20.0);
                    if (warm > 0) warm = Math.max(0, warm - AGC_BLOCK);
                }
            }

            float agcLeft = left * agcLin;
            float agcRight = right * agcLin;
            delayLeft[pos] = agcLeft;
            delayRight[pos] = agcRight;

            float peak = Math.max(Math.abs(agcLeft), Math.abs(agcRight));
            float needed = peak > CEILING ? CEILING / peak : 1.0f;
            float previousNeeded = requiredGain[pos];
            requiredGain[pos] = needed;

            if (needed <= winMin) {
                winMin = needed;
            } else if (previousNeeded <= winMin) {
                float minimum = 1.0f;
                for (int i = 0; i < delayLength; i++) {
                    if (requiredGain[i] < minimum) minimum = requiredGain[i];
                }
                winMin = minimum;
            }

            float gainDelta = winMin - limGain;
            float limiterSmoothing = winMin < limGain ? limAtt : limRel;
            limGain += gainDelta * limiterSmoothing;

            int next = pos + 1 >= delayLength ? 0 : pos + 1;
            float outputLeft = clamp(delayLeft[next] * limGain, -SAFETY, SAFETY);
            float outputRight = clamp(delayRight[next] * limGain, -SAFETY, SAFETY);
            pos = next;

            pcm[sampleIndex] = (short) (outputLeft * 32767.0f);
            pcm[rightIndex] = (short) (outputRight * 32767.0f);
        }
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
