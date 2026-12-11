package com.midioke.app.audio;

/** Decoded interleaved PCM samples. */
public final class DecodedPcm {
    private final short[] samples;
    private final int length;
    private final int sampleRate;
    private final int channels;

    public DecodedPcm(short[] samples, int length, int sampleRate, int channels) {
        if (samples == null || length < 0 || length > samples.length || sampleRate <= 0
                || channels < 1 || channels > 2) {
            throw new IllegalArgumentException("Invalid decoded PCM data");
        }
        this.samples = samples;
        this.length = length;
        this.sampleRate = sampleRate;
        this.channels = channels;
    }
    public short[] getSamples() { return samples; }
    public int getLength() { return length; }
    public int getSampleRate() { return sampleRate; }
    public int getChannels() { return channels; }
}
