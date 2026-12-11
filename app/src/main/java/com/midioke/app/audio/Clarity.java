package com.midioke.app.audio;

/**
 * PCM clarity processor ported from MidiOke v3.4.2 Clarity.java.
 * Compose state and Android preferences are intentionally excluded; the
 * DSP coefficients, stage selection, pre-gain, filter state and soft limiter
 * follow the recovered implementation.
 */
public final class Clarity {
    public static final Clarity INSTANCE = new Clarity();
    public static final float DEFAULT_LEVEL = 0.5f;

    private static final double AIR_HZ = 9000.0;
    private static final double AIR_MAX_DB = 3.0;
    private static final double MUD_HZ = 300.0;
    private static final double MUD_MAX_DB = -3.5;
    private static final double PRESENCE_HZ = 3200.0;
    private static final double PRESENCE_MAX_DB = 3.0;
    private static final double RUMBLE_HZ = 28.0;
    private static final double KNEE = 26000.0;
    private static final int STAGES = 4;

    private static volatile int sampleRate = 48000;
    private static volatile Params params = new Params(true, DEFAULT_LEVEL);

    private static final double[] b0 = new double[STAGES];
    private static final double[] b1 = new double[STAGES];
    private static final double[] b2 = new double[STAGES];
    private static final double[] a1 = new double[STAGES];
    private static final double[] a2 = new double[STAGES];
    private static final double[] zl1 = new double[STAGES];
    private static final double[] zl2 = new double[STAGES];
    private static final double[] zr1 = new double[STAGES];
    private static final double[] zr2 = new double[STAGES];
    private static final int[] act = new int[STAGES];

    private static Params cur;
    private static int curRate;
    private static int nAct;
    private static double pre = 1.0;

    private Clarity() {}

    private static final class Params {
        final boolean enabled;
        final float level;
        Params(boolean enabled, float level) {
            this.enabled = enabled;
            this.level = level;
        }
    }

    public boolean getEnabled() {
        return params.enabled;
    }

    public float getLevel() {
        return params.level;
    }

    public void configure(boolean enabled, float level) {
        params = new Params(enabled, clamp(level, 0.0f, 1.0f));
    }

    public void setEnabled(boolean enabled) {
        Params current = params;
        configure(enabled, current.level);
    }

    public void setLevel(float level) {
        Params current = params;
        configure(current.enabled, level);
    }

    public void reset() {
        configure(true, DEFAULT_LEVEL);
    }

    public int getSampleRate() {
        return sampleRate;
    }

    public void setSampleRate(int rate) {
        if (rate <= 0) throw new IllegalArgumentException("Sample rate must be positive");
        sampleRate = rate;
    }

    private static void set(int k, double nb0, double nb1, double nb2,
                            double na0, double na1, double na2) {
        b0[k] = nb0 / na0;
        b1[k] = nb1 / na0;
        b2[k] = nb2 / na0;
        a1[k] = na1 / na0;
        a2[k] = na2 / na0;
    }

    private static void peaking(int k, double f, double db, double q, double fs) {
        double amplitude = Math.pow(10.0, db / 40.0);
        double omega = (2.0 * Math.PI * f) / fs;
        double cosine = Math.cos(omega);
        double alpha = Math.sin(omega) / (2.0 * q);
        double alphaA = alpha * amplitude;
        double alphaDivA = alpha / amplitude;
        double minusTwoCos = -2.0 * cosine;
        set(k, 1.0 + alphaA, minusTwoCos, 1.0 - alphaA,
                1.0 + alphaDivA, minusTwoCos, 1.0 - alphaDivA);
    }

    private static void highShelf(int k, double f, double db, double fs) {
        double amplitude = Math.pow(10.0, db / 40.0);
        double omega = (2.0 * Math.PI * f) / fs;
        double cosine = Math.cos(omega);
        double rootTerm = Math.sqrt(amplitude) * 2.0
                * (Math.sin(omega) / 2.0) * Math.sqrt(2.0);
        double sum = amplitude + 1.0;
        double difference = amplitude - 1.0;
        double diffCos = difference * cosine;
        double sumPlus = sum + diffCos;
        double sumCos = cosine * sum;
        double sumMinus = sum - diffCos;
        set(k, amplitude * (sumPlus + rootTerm),
                -2.0 * amplitude * (difference + sumCos),
                amplitude * (sumPlus - rootTerm),
                sumMinus + rootTerm, 2.0 * (difference - sumCos),
                sumMinus - rootTerm);
    }

    private static void highPass(int k, double f, double fs) {
        double omega = (2.0 * Math.PI * f) / fs;
        double cosine = Math.cos(omega);
        double alpha = Math.sin(omega) / 1.4142;
        double sum = 1.0 + cosine;
        double half = sum / 2.0;
        set(k, half, -sum, half,
                1.0 + alpha, -2.0 * cosine, 1.0 - alpha);
    }

    private static void rebuild(Params p, int rate) {
        double fs = rate;
        double level = p.level;
        highPass(0, RUMBLE_HZ, fs);
        int count = 1;
        act[0] = 0;
        if (level > 0.01) {
            peaking(1, MUD_HZ, level * MUD_MAX_DB, 0.9, fs);
            act[1] = 1;
            double nyquistMargin = fs * 0.45;
            int next = 2;
            if (PRESENCE_HZ < nyquistMargin) {
                peaking(2, PRESENCE_HZ, level * PRESENCE_MAX_DB, 0.9, fs);
                act[2] = 2;
                next = 3;
            }
            if (AIR_HZ < nyquistMargin) {
                highShelf(3, AIR_HZ, level * AIR_MAX_DB, fs);
                act[next] = 3;
                count = next + 1;
            } else {
                count = next;
            }
        }
        nAct = count;
        pre = Math.pow(10.0, (-(level * 1.8)) / 20.0);
        cur = p;
        curRate = rate;
    }

    private static double limit(double value) {
        double magnitude = Math.abs(value);
        if (magnitude <= KNEE) return value;
        double limited = Math.tanh((magnitude - KNEE) / 6767.0) * 6767.0 + KNEE;
        return value < 0.0 ? -limited : limited;
    }

    public void process(short[] pcm, int frames) {
        if (pcm == null) throw new IllegalArgumentException("PCM samples must not be null");
        if (frames < 0) throw new IllegalArgumentException("Frame count must not be negative");

        Params current = params;
        if (!current.enabled) {
            cur = null;
            return;
        }

        int rate = sampleRate;
        if (current != cur || rate != curRate) rebuild(current, rate);

        int activeStages = nAct;
        int count = Math.min(frames, pcm.length / 2);
        for (int frame = 0; frame < count; frame++) {
            int index = frame * 2;
            double left = pcm[index] * pre;
            double right = pcm[index + 1] * pre;

            for (int stage = 0; stage < activeStages; stage++) {
                int k = act[stage];

                double outLeft = b0[k] * left + zl1[k];
                double nextLeft1 = b1[k] * left - a1[k] * outLeft + zl2[k];
                double nextLeft2 = b2[k] * left - a2[k] * outLeft;
                zl1[k] = nextLeft1;
                zl2[k] = nextLeft2;

                double outRight = b0[k] * right + zr1[k];
                double nextRight1 = b1[k] * right - a1[k] * outRight + zr2[k];
                double nextRight2 = b2[k] * right - a2[k] * outRight;
                zr1[k] = nextRight1;
                zr2[k] = nextRight2;

                left = outLeft;
                right = outRight;
            }

            pcm[index] = (short) clamp((int) limit(left), -32768, 32767);
            pcm[index + 1] = (short) clamp((int) limit(right), -32768, 32767);
        }
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
