package com.midioke.app.audio;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/** Android MediaCodec based audio-file to PCM16 decoder. */
public final class Mp3PcmDecoder {
    public static final Mp3PcmDecoder INSTANCE = new Mp3PcmDecoder();
    private static final long TIMEOUT_US = 10000L;
    private static final int MAX_PCM_SAMPLES = 40_000_000;
    private static final long MONO_ABOVE_SHORTS = 24_000_000L;
    private static final long MAX_DECODE_MS = 120_000L;
    private Mp3PcmDecoder() {}

    public DecodedPcm decodeFile(String path) throws IOException {
        if (path == null || path.trim().isEmpty()) throw new IOException("Audio path is empty");
        MediaExtractor extractor = new MediaExtractor();
        MediaCodec codec = null;
        try {
            extractor.setDataSource(path);
            int track = -1;
            MediaFormat inputFormat = null;
            for (int i = 0; i < extractor.getTrackCount(); i++) {
                MediaFormat candidate = extractor.getTrackFormat(i);
                String mime = candidate.getString(MediaFormat.KEY_MIME);
                if (mime != null && mime.startsWith("audio/")) {
                    track = i;
                    inputFormat = candidate;
                    break;
                }
            }
            if (track < 0 || inputFormat == null) throw new IOException("No supported audio track found");
            extractor.selectTrack(track);
            String mime = inputFormat.getString(MediaFormat.KEY_MIME);
            codec = MediaCodec.createDecoderByType(mime);
            codec.configure(inputFormat, null, null, 0);
            codec.start();

            int sampleRate = inputFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE);
            int channels = inputFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
            long durationUs = inputFormat.containsKey("durationUs") ? inputFormat.getLong("durationUs") : 0L;
            boolean downmixStereo = channels == 2 && durationUs > 0L
                    && ((durationUs / 1_000_000.0d) * sampleRate * channels) > MONO_ABOVE_SHORTS;
            if (sampleRate < 8000 || sampleRate > 192000 || channels < 1 || channels > 8) {
                throw new IOException("Unsupported audio format");
            }
            short[] samples = new short[32768];
            int count = 0;
            boolean inputDone = false;
            boolean outputDone = false;
            MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
            int encoding = 2;
            long decodeDeadline = SystemClock.elapsedRealtime() + MAX_DECODE_MS;
            while (!outputDone) {
                if (SystemClock.elapsedRealtime() >= decodeDeadline) {
                    throw new IOException("Audio decoding exceeded the 120-second safety limit");
                }
                if (!inputDone) {
                    int inputIndex = codec.dequeueInputBuffer(TIMEOUT_US);
                    if (inputIndex >= 0) {
                        ByteBuffer input = codec.getInputBuffer(inputIndex);
                        if (input == null) throw new IOException("Decoder input buffer unavailable");
                        input.clear();
                        int size = extractor.readSampleData(input, 0);
                        if (size < 0) {
                            codec.queueInputBuffer(inputIndex, 0, 0, 0L, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
                            inputDone = true;
                        } else {
                            codec.queueInputBuffer(inputIndex, 0, size, extractor.getSampleTime(), 0);
                            extractor.advance();
                        }
                    }
                }

                int outputIndex = codec.dequeueOutputBuffer(info, TIMEOUT_US);
                if (outputIndex == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                    MediaFormat outputFormat = codec.getOutputFormat();
                    sampleRate = outputFormat.getInteger(MediaFormat.KEY_SAMPLE_RATE);
                    channels = outputFormat.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
                    if (sampleRate < 8000 || sampleRate > 192000 || channels < 1 || channels > 8) {
                        throw new IOException("Decoder returned an unsupported audio format");
                    }
                    if (count == 0 && channels == 2 && durationUs > 0L) {
                        downmixStereo = ((durationUs / 1_000_000.0d) * sampleRate * channels) > MONO_ABOVE_SHORTS;
                    }
                    if (outputFormat.containsKey("pcm-encoding")) encoding = outputFormat.getInteger("pcm-encoding");
                } else if (outputIndex >= 0) {
                    if (info.size > 0) {
                        ByteBuffer output = codec.getOutputBuffer(outputIndex);
                        if (output == null) throw new IOException("Decoder output buffer unavailable");
                        output.position(info.offset);
                        output.limit(info.offset + info.size);
                        output.order(ByteOrder.LITTLE_ENDIAN);
                        int values;
                        short[] block;
                        if (encoding == 2) {
                            ShortBuffer view = output.asShortBuffer();
                            values = view.remaining();
                            block = new short[values];
                            view.get(block);
                        } else if (encoding == 3) {
                            values = output.remaining();
                            block = new short[values];
                            for (int i = 0; i < values; i++) block[i] = (short)(((output.get() & 255) - 128) << 8);
                        } else if (encoding == 4) {
                            FloatBuffer view = output.asFloatBuffer();
                            values = view.remaining();
                            block = new short[values];
                            for (int i = 0; i < values; i++) {
                                float v = Math.max(-1.0f, Math.min(1.0f, view.get()));
                                block[i] = (short)(v * 32767.0f);
                            }
                        } else {
                            throw new IOException("Unsupported PCM encoding: " + encoding);
                        }
                        if (channels > 2) {
                            int frames = values / channels;
                            short[] stereo = new short[frames * 2];
                            for (int frame = 0; frame < frames; frame++) {
                                long left = 0, right = 0;
                                int leftCount = 0, rightCount = 0;
                                for (int ch = 0; ch < channels; ch++) {
                                    if ((ch & 1) == 0) { left += block[frame * channels + ch]; leftCount++; }
                                    else { right += block[frame * channels + ch]; rightCount++; }
                                }
                                stereo[frame * 2] = (short)(left / Math.max(1, leftCount));
                                stereo[frame * 2 + 1] = (short)(right / Math.max(1, rightCount));
                            }
                            block = stereo;
                            values = stereo.length;
                            channels = 2;
                        }
                        if (channels == 2 && downmixStereo) {
                            int frames = values / 2;
                            short[] mono = new short[frames];
                            for (int frame = 0; frame < frames; frame++) {
                                mono[frame] = (short)(((int) block[frame * 2] + (int) block[frame * 2 + 1]) / 2);
                            }
                            block = mono;
                            values = mono.length;
                        }
                        if ((long)count + values > MAX_PCM_SAMPLES) throw new IOException("Audio file is too large to decode");
                        if (count + values > samples.length) {
                            int newSize = Math.max(count + values, Math.min(MAX_PCM_SAMPLES, samples.length * 2));
                            samples = Arrays.copyOf(samples, newSize);
                        }
                        System.arraycopy(block, 0, samples, count, values);
                        count += values;
                    }
                    outputDone = (info.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0;
                    codec.releaseOutputBuffer(outputIndex, false);
                }
            }
            int finalChannels = channels == 2 && downmixStereo ? 1 : (channels > 1 ? 2 : 1);
            count -= count % finalChannels;
            if (count <= 0) throw new IOException("Audio file decoded no PCM samples");
            return new DecodedPcm(Arrays.copyOf(samples, count), count, sampleRate, finalChannels);
        } catch (RuntimeException error) {
            throw new IOException("Could not decode audio file", error);
        } finally {
            if (codec != null) {
                try { codec.stop(); } catch (RuntimeException ignored) {}
                try { codec.release(); } catch (RuntimeException ignored) {}
            }
            extractor.release();
        }
    }
}
