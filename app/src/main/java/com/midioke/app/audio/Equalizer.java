package com.midioke.app.audio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Ten-band stereo PCM equalizer ported from MidiOke v3.4.2.
 * UI state and SharedPreferences persistence are kept outside this DSP class.
 */
public final class Equalizer {
    public static final Equalizer INSTANCE = new Equalizer();
    public static final int BANDS = 10;
    public static final float MAX_DB = 12.0f;
    public static final String CUSTOM = "custom";
    public static final String DEFAULT_ID = "clear";
    private static final double KNEE = 26000.0;
    private static final double FULL = 32767.0;

    private static final float[] FREQS = {
            31.25f, 62.5f, 125.0f, 250.0f, 500.0f,
            1000.0f, 2000.0f, 4000.0f, 8000.0f, 16000.0f
    };
    private static final List<String> LABELS = Collections.unmodifiableList(Arrays.asList(
            "31", "62", "125", "250", "500", "1k", "2k", "4k", "8k", "16k"
    ));

    private static List<Float> gains(float... values) {
        List<Float> result = new ArrayList<>(values.length);
        for (float value : values) result.add(value);
        return Collections.unmodifiableList(result);
    }

    public static final class Preset {
        private final String id;
        private final String label;
        private final List<Float> gains;
        public Preset(String id, String label, List<Float> gains) {
            this.id = id;
            this.label = label;
            this.gains = gains;
        }
        public String getId() { return id; }
        public String getLabel() { return label; }
        public List<Float> getGains() { return gains; }
    }

    private static final List<Preset> PRESETS = Collections.unmodifiableList(Arrays.asList(
            new Preset("clear", "Clear (default)", gains(2.5f, 2f, 1f, -0.5f, -1f, 0f, 1f, 2f, 2.5f, 1.5f)),
            new Preset("flat", "Flat", gains(0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f, 0f)),
            new Preset("vocal", "Vocal focus", gains(-1f, -1f, 0f, 1f, 2f, 3f, 3f, 2f, 1f, 0f)),
            new Preset("bass", "Bass boost", gains(6f, 5f, 3.5f, 1.5f, 0f, 0f, 0f, 0f, 0f, 0f)),
            new Preset("warm", "Warm", gains(3f, 3f, 2f, 1f, 0f, -1f, -1f, -2f, -2f, -3f)),
            new Preset("bright", "Bright", gains(-1f, -1f, 0f, 0f, 0f, 1f, 2f, 4f, 5f, 5f)),
            new Preset("party", "Party", gains(5f, 4f, 2f, 0f, -1f, 0f, 1f, 3f, 4f, 3f)),
            new Preset("treble", "Treble Booster", gains(-2f, -2f, -1f, 0f, 0f, 1f, 3f, 5f, 6f, 6f)),
            new Preset("pop", "Pop", gains(-1f, 2f, 3f, 3.5f, 0f, 0f, -1f, -1f, 2f, 1f)),
            new Preset("hiphop", "Hip-Hop", gains(5f, 4.5f, 2.5f, 1f, -1f, -1f, 1f, 0f, 1.5f, 2f)),
            new Preset("rock", "Rock", gains(4f, 3f, 2f, -1f, -2f, -1f, 2f, 3.5f, 4f, 4f)),
            new Preset("jazz", "Jazz", gains(3f, 2f, 1f, 2f, -1.5f, -1.5f, 0f, 1f, 2f, 3f)),
            new Preset("electronic", "Electronic", gains(4.5f, 4f, 1f, 0f, -2f, 2f, 0f, 2f, 4f, 4.5f)),
            new Preset("dance", "Dance", gains(5.5f, 5f, 3f, 0f, 0f, 1.5f, 3f, 3f, 1.5f, 0.5f)),
            new Preset("classical", "Classical", gains(0f, 0f, 0f, 0f, 0f, 0f, -2.5f, -2.5f, -2.5f, -3.5f))
    ));
    
private static final double[] b0 = new double[10], b1 = new double[10], b2 = new double[10];
    private static final double[] a1 = new double[10], a2 = new double[10];
    private static final double[] zl1 = new double[10], zl2 = new double[10];
    private static final double[] zr1 = new double[10], zr2 = new double[10];
    private static final int[] act = new int[10];

    private static volatile int sampleRate = 48000;
    private static volatile Params params = new Params(true, toArray(PRESETS.get(0).getGains()));
    private static Params cur;
    private static int curRate;
    private static int nAct;
    private static double pre = 1.0;

    private Equalizer() {}

    private static final class Params {
        final boolean enabled;
        final float[] gains;
        Params(boolean enabled, float[] gains) {
            this.enabled = enabled;
            this.gains = gains;
        }
    }

    private static float[] toArray(List<Float> list) {
        float[] out = new float[list.size()];
        for (int i = 0; i < out.length; i++) out[i] = list.get(i);
        return out;
    }

    public float[] getFREQS() { return FREQS.clone(); }
    public List<String> getLABELS() { return LABELS; }
    public List<Preset> getPRESETS() { return PRESETS; }
    public boolean getEnabled() { return params.enabled; }

    public String getPresetId() {
        float[] current = params.gains;
        for (Preset preset : PRESETS) {
            if (Arrays.equals(current, toArray(preset.getGains()))) return preset.getId();
        }
        return CUSTOM;
    }

    public List<Float> getGains() {
        List<Float> out = new ArrayList<>(BANDS);
        for (float gain : params.gains) out.add(gain);
        return Collections.unmodifiableList(out);
    }

    public void setEnabled(boolean enabled) {
        Params p = params;
        params = new Params(enabled, p.gains.clone());
    }

    public void selectPreset(String id) {
        for (Preset preset : PRESETS) {
            if (preset.getId().equals(id)) {
                params = new Params(params.enabled, toArray(preset.getGains()));
                return;
            }
        }
    }

    public void setBand(int index, float db) {
        if (index < 0 || index >= BANDS) return;
        float[] values = params.gains.clone();
        values[index] = clamp(db, -MAX_DB, MAX_DB);
        params = new Params(params.enabled, values);
    }

    public void reset() {
        params = new Params(true, toArray(PRESETS.get(0).getGains()));
    }

    public int getSampleRate() { return sampleRate; }
    public void setSampleRate(int rate) {
        if (rate <= 0) throw new IllegalArgumentException("Sample rate must be positive");
        sampleRate = rate;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    private static void rebuild(Params p, int rate) {
        double fs = rate;
        int active = 0;
        float maxGain = 0f;
        for (int i = 0; i < BANDS; i++) {
            float db = p.gains[i];
            double frequency = FREQS[i];
            if (Math.abs(db) < 0.05f || frequency > 0.45 * fs) continue;

            double amplitude = Math.pow(10.0, db / 40.0);
            double omega = frequency * 2.0 * Math.PI / fs;
            double cosine = Math.cos(omega);
            double sine = Math.sin(omega);
            double nb0, nb1, nb2, na0, na1, na2;

            if (i == 0) {
                double root = Math.sqrt(amplitude) * 2.0 * (sine / 2.0) * Math.sqrt(2.0);
                double sum = amplitude + 1.0;
                double difference = amplitude - 1.0;
                double diffCos = difference * cosine;
                double denominator = sum - diffCos;
                nb0 = (denominator + root) * amplitude;
                nb1 = -2.0 * amplitude * (difference + cosine * sum);
                nb2 = amplitude * (denominator - root);
                na0 = sum + diffCos + root;
                na1 = 2.0 * (difference - cosine * sum);
                na2 = sum + diffCos - root;
            } else if (i != 9) {
                double alpha = (sine / 2.4);
                double alphaA = alpha * amplitude;
                double alphaDivA = alpha / amplitude;
                nb0 = 1.0 + alphaA;
                nb1 = -2.0 * cosine;
                nb2 = 1.0 - alphaA;
                na0 = 1.0 + alphaDivA;
                na1 = -2.0 * cosine;
                na2 = 1.0 - alphaDivA;
            } else {
                double root = Math.sqrt(amplitude) * 2.0 * (sine / 2.0) * Math.sqrt(2.0);
                double sum = amplitude + 1.0;
                double difference = amplitude - 1.0;
                double diffCos = difference * cosine;
                double numeratorTerm = sum + diffCos;
                nb0 = (numeratorTerm + root) * amplitude;
                nb1 = -2.0 * amplitude * (difference + cosine * sum);
                nb2 = amplitude * (numeratorTerm - root);
                double denominator = sum - diffCos;
                na0 = denominator + root;
                na1 = 2.0 * (difference - cosine * sum);
                na2 = denominator - root;
            }

            b0[i] = nb0 / na0;
            b1[i] = nb1 / na0;
            b2[i] = nb2 / na0;
            a1[i] = na1 / na0;
            a2[i] = na2 / na0;
            act[active++] = i;
            if (db > maxGain) maxGain = db;
        }
        nAct = active;
        pre = Math.pow(10.0, (-(maxGain * 0.75)) / 20.0);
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
        Params p = params;
        if (!p.enabled) {
            cur = null;
            return;
        }
        int rate = sampleRate;
        if (p != cur || rate != curRate) rebuild(p, rate);
        int activeStages = nAct;
        if (activeStages == 0) return;

        int frameCount = Math.min(frames, pcm.length / 2);
        for (int frame = 0; frame < frameCount; frame++) {
            int index = frame * 2;
            double left = pcm[index] * pre;
            double right = pcm[index + 1] * pre;
            for (int stage = 0; stage < activeStages; stage++) {
                int band = act[stage];
                double outLeft = b0[band] * left + zl1[band];
                zl1[band] = b1[band] * left - a1[band] * outLeft + zl2[band];
                zl2[band] = b2[band] * left - a2[band] * outLeft;
                double outRight = b0[band] * right + zr1[band];
                zr1[band] = b1[band] * right - a1[band] * outRight + zr2[band];
                zr2[band] = b2[band] * right - a2[band] * outRight;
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
}
