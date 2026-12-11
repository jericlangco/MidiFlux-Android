package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Arrays;

/**
 * MidiFlux MIDI channel role analysis and gain mixer.
 * Signal classification and gain tables follow MidiOke v3.4.2;
 * Compose-only observable state has been replaced with plain Java state.
 */
public final class Mixer {
    public static final Mixer INSTANCE = new Mixer();
    public static final int CHANNELS = 16;
    public static final float DEFAULT = 1.0f;
    public static final float MAX = 1.5f;

    private static final int ROLE_ACCOMPANIMENT = 0;
    private static final int ROLE_BASS = 1;
    private static final int ROLE_DRUMS = 2;
    private static final float DRUM_GAIN = 0.95f;
    private static final float[] FAMILY_GAIN = {
        1.0f, 0.85f, 0.85f, DRUM_GAIN, 1.05f, 0.85f, 0.8f, 0.85f,
        0.9f, 0.9f, 0.85f, 0.75f, 0.6f, 0.85f, 0.8f, 0.5f
    };
    private static final String[] FAMILY = {
        "Piano", "Chromatic percussion", "Organ", "Guitar", "Bass", "Strings",
        "Ensemble", "Brass", "Reed", "Pipe", "Synth lead", "Synth pad",
        "Synth effects", "Ethnic", "Percussive", "Sound effects"
    };

    private final int[] programs = new int[CHANNELS];
    private final boolean[] used = new boolean[CHANNELS];
    private final int[] baseRole = new int[CHANNELS];
    private volatile float[] autoGain = new float[CHANNELS];
    private volatile float[] channelGains = new float[CHANNELS];
    private volatile float bass = 1.0f;
    private volatile float drums = 1.0f;
    private volatile float accompaniment = 1.0f;
    private volatile boolean enhance = true;
    private volatile int guideChannel = -1;
    private SharedPreferences preferences;

    private Mixer() {
        Arrays.fill(programs, -2);
        Arrays.fill(autoGain, 1.0f);
        Arrays.fill(channelGains, 1.0f);
    }

    public synchronized void init(Context context) {
        if (preferences != null || context == null) return;
        preferences = context.getApplicationContext()
                .getSharedPreferences("midiflux_mixer", Context.MODE_PRIVATE);
        bass = clamp(preferences.getFloat("bass", 1.0f), 0.0f, MAX);
        drums = clamp(preferences.getFloat("drums", 1.0f), 0.0f, MAX);
        accompaniment = clamp(preferences.getFloat("acc", 1.0f), 0.0f, MAX);
        enhance = preferences.getBoolean("enhance", true);
        String saved = preferences.getString("channels", "");
        if (saved != null && !saved.isEmpty()) {
            String[] values = saved.split(",");
            for (int i = 0; i < Math.min(values.length, CHANNELS); i++) {
                try { channelGains[i] = clamp(Float.parseFloat(values[i].trim()), 0.0f, MAX); }
                catch (NumberFormatException ignored) { channelGains[i] = 1.0f; }
            }
        }
        publish(false);
    }

    public float getBass() { return bass; }
    public float getDrums() { return drums; }
    public float getAccompaniment() { return accompaniment; }
    public boolean getEnhance() { return enhance; }
    public float channel(int ch) { return valid(ch) ? channelGains[ch] : 1.0f; }
    public int getGuideChannel() { return guideChannel; }
    public boolean getModified() { return bass != 1.0f || drums != 1.0f || accompaniment != 1.0f; }

    public boolean getChannelsModified() {
        if (!enhance) return true;
        for (float value : channelGains) if (value != 1.0f) return true;
        return false;
    }

    public synchronized void setBass(float value) { bass = clamp(value, 0, MAX); publish(true); }
    public synchronized void setDrums(float value) { drums = clamp(value, 0, MAX); publish(true); }
    public synchronized void setAccompaniment(float value) { accompaniment = clamp(value, 0, MAX); publish(true); }
    public synchronized void setEnhance(boolean value) { enhance = value; publish(true); }

    public synchronized void setChannel(int channel, float value) {
        if (!valid(channel)) return;
        channelGains = Arrays.copyOf(channelGains, CHANNELS);
        channelGains[channel] = clamp(value, 0, MAX);
        publish(true);
    }

    public synchronized void reset() {
        bass = drums = accompaniment = 1.0f;
        publish(true);
    }

    public synchronized void resetChannels() {
        enhance = true;
        channelGains = new float[CHANNELS];
        Arrays.fill(channelGains, 1.0f);
        publish(true);
    }

    private void publish(boolean save) {
        if (save && preferences != null) {
            StringBuilder encoded = new StringBuilder();
            for (int i = 0; i < CHANNELS; i++) {
                if (i > 0) encoded.append(',');
                encoded.append(channelGains[i]);
            }
            preferences.edit().putFloat("bass", bass).putFloat("drums", drums)
                    .putFloat("acc", accompaniment).putBoolean("enhance", enhance)
                    .putString("channels", encoded.toString()).apply();
        }
        if (save) NativeSynth.INSTANCE.applyMixer();
    }

    public synchronized void analyze(int[] eventData) {
        if (eventData == null) throw new IllegalArgumentException("MIDI event data must not be null");
        int[] detectedPrograms = new int[CHANNELS];
        boolean[] detectedUsed = new boolean[CHANNELS];
        Arrays.fill(detectedPrograms, -1);

        for (int event : eventData) {
            int command = event >>> 24;
            int channel = (event >> 16) & 0x0f;
            if (command == 9) {
                detectedUsed[channel] = true;
            } else if (command == 12 && detectedPrograms[channel] < 0) {
                detectedPrograms[channel] = (event >> 8) & 0x7f;
            }
        }

        float[] gains = new float[CHANNELS];
        Arrays.fill(gains, 1.0f);
        for (int channel = 0; channel < CHANNELS; channel++) {
            int program = detectedPrograms[channel];
            if (channel == 9) {
                baseRole[channel] = ROLE_DRUMS;
                gains[channel] = DRUM_GAIN;
            } else {
                baseRole[channel] = program >= 32 && program < 40
                        ? ROLE_BASS : ROLE_ACCOMPANIMENT;
                if (channel == 10 && program >= 40 && program < 48) {
                    gains[channel] = 0.25f;
                } else if (program >= 0) {
                    gains[channel] = FAMILY_GAIN[Math.max(0, Math.min(15, program / 8))];
                }
            }
        }
        System.arraycopy(detectedPrograms, 0, programs, 0, CHANNELS);
        System.arraycopy(detectedUsed, 0, used, 0, CHANNELS);
        autoGain = gains;
        NativeSynth.INSTANCE.applyMixer();
    }

    public synchronized void setGuide(int channel) {
        guideChannel = valid(channel) ? channel : -1;
        NativeSynth.INSTANCE.applyMixer();
    }

    public float factor(int channel) {
        if (!valid(channel) || channel == guideChannel) return 1.0f;
        int role = baseRole[channel];
        float category = role == ROLE_BASS ? bass
                : role == ROLE_DRUMS ? drums : accompaniment;
        float[] channels = channelGains;
        float[] automatic = autoGain;
        return category * channels[channel] * (enhance ? automatic[channel] : 1.0f);
    }

    public String channelLabel(int channel) {
        if (!valid(channel)) return "";
        int program = programs[channel];
        String family = "";
        if (program != -2) {
            family = channel == 9 ? "Drums"
                    : program < 0 ? FAMILY[0]
                    : FAMILY[Math.max(0, Math.min(15, program / 8))];
        }
        StringBuilder label = new StringBuilder("Ch ").append(channel + 1);
        if (!family.isEmpty()) label.append(" · ").append(family);
        if (program != -2 && !used[channel]) label.append(" · not used");
        if (channel == guideChannel) label.append(" · melody");
        return label.toString();
    }

    private static boolean valid(int channel) { return channel >= 0 && channel < CHANNELS; }
    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
