package com.midioke.app.audio;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.Surface;
import androidx.compose.p000ui.layout.LayoutKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.p010io.CloseableKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Mp3PcmDecoder.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\tJ*\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0015\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m440d2 = {"Lcom/midioke/app/audio/Mp3PcmDecoder;", "", "<init>", "()V", "decode", "Lcom/midioke/app/audio/DecodedSfx;", "context", "Landroid/content/Context;", "assetPath", "", "decodeFile", "Lcom/midioke/app/audio/DecodedPcm;", "path", "decodeCore", "extractor", "Landroid/media/MediaExtractor;", "maxDecodeMs", "", "monoAboveShorts", "maxShorts", "", "CODEC_TIMEOUT_US", "MAX_SFX_DECODE_MS", "MAX_SFX_SHORTS", "MAX_VOCAL_DECODE_MS", "VOCAL_MONO_ABOVE_SHORTS", "MAX_VOCAL_SHORTS", "Sink", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class Mp3PcmDecoder {
    public static final int $stable = 0;
    private static final long CODEC_TIMEOUT_US = 10000;
    public static final Mp3PcmDecoder INSTANCE = new Mp3PcmDecoder();
    private static final long MAX_SFX_DECODE_MS = 20000;
    private static final int MAX_SFX_SHORTS = 16000000;
    private static final long MAX_VOCAL_DECODE_MS = 120000;
    private static final int MAX_VOCAL_SHORTS = 40000000;
    private static final long VOCAL_MONO_ABOVE_SHORTS = 24000000;

    private Mp3PcmDecoder() {
    }

    public final DecodedSfx decode(Context context, String assetPath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetPath, "assetPath");
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            AssetFileDescriptor assetFileDescriptorOpenFd = context.getAssets().openFd(assetPath);
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor = assetFileDescriptorOpenFd;
                    mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(assetFileDescriptorOpenFd, null);
                    DecodedPcm decodedPcmDecodeCore = decodeCore(mediaExtractor, 20000L, Long.MAX_VALUE, MAX_SFX_SHORTS);
                    if (decodedPcmDecodeCore != null) {
                        short[] sArrCopyOf = Arrays.copyOf(decodedPcmDecodeCore.getSamples(), decodedPcmDecodeCore.getLength());
                        Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
                        DecodedSfx decodedSfx = new DecodedSfx(sArrCopyOf, decodedPcmDecodeCore.getSampleRate(), decodedPcmDecodeCore.getChannels());
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            Mp3PcmDecoder mp3PcmDecoder = this;
                            mediaExtractor.release();
                            Result.m8179constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m8179constructorimpl(ResultKt.createFailure(th));
                        }
                        return decodedSfx;
                    }
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Mp3PcmDecoder mp3PcmDecoder2 = this;
                        mediaExtractor.release();
                        Result.m8179constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m8179constructorimpl(ResultKt.createFailure(th2));
                    }
                    return null;
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(assetFileDescriptorOpenFd, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                Result.Companion companion5 = Result.INSTANCE;
                Result.m8179constructorimpl(ResultKt.createFailure(th5));
                return null;
            }
        } catch (Throwable unused) {
            Result.Companion companion6 = Result.INSTANCE;
            mediaExtractor.release();
            Result.m8179constructorimpl(Unit.INSTANCE);
            return null;
        }
    }

    public final DecodedPcm decodeFile(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        MediaExtractor mediaExtractor = new MediaExtractor();
        try {
            try {
                mediaExtractor.setDataSource(path);
                DecodedPcm decodedPcmDecodeCore = decodeCore(mediaExtractor, 120000L, VOCAL_MONO_ABOVE_SHORTS, MAX_VOCAL_SHORTS);
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder = this;
                    mediaExtractor.release();
                    Result.m8179constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th));
                }
                return decodedPcmDecodeCore;
            } catch (Throwable th2) {
                Result.Companion companion3 = Result.INSTANCE;
                Result.m8179constructorimpl(ResultKt.createFailure(th2));
                return null;
            }
        } catch (Throwable unused) {
            Result.Companion companion4 = Result.INSTANCE;
            mediaExtractor.release();
            Result.m8179constructorimpl(Unit.INSTANCE);
            return null;
        }
    }

    /* JADX INFO: compiled from: Mp3PcmDecoder.kt */
    @Metadata(m439d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0017\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0003H\u0002J\u001e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\""}, m440d2 = {"Lcom/midioke/app/audio/Mp3PcmDecoder$Sink;", "", "maxShorts", "", "initial", "<init>", "(II)V", "data", "", "getData", "()[S", "setData", "([S)V", "count", "getCount", "()I", "setCount", "(I)V", "downmix", "", "getDownmix", "()Z", "setDownmix", "(Z)V", "overflow", "getOverflow", "setOverflow", "ensure", "extra", "add", "", "src", "n", "channels", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class Sink {
        private int count;
        private short[] data;
        private boolean downmix;
        private final int maxShorts;
        private boolean overflow;

        public Sink(int i, int i2) {
            this.maxShorts = i;
            this.data = new short[RangesKt.coerceIn(i2, 4096, i)];
        }

        public final short[] getData() {
            return this.data;
        }

        public final void setData(short[] sArr) {
            Intrinsics.checkNotNullParameter(sArr, "<set-?>");
            this.data = sArr;
        }

        public final int getCount() {
            return this.count;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final boolean getDownmix() {
            return this.downmix;
        }

        public final void setDownmix(boolean z) {
            this.downmix = z;
        }

        public final boolean getOverflow() {
            return this.overflow;
        }

        public final void setOverflow(boolean z) {
            this.overflow = z;
        }

        private final boolean ensure(int extra) {
            long j = ((long) this.count) + ((long) extra);
            if (j > this.maxShorts) {
                this.overflow = true;
                return false;
            }
            short[] sArr = this.data;
            if (j > sArr.length) {
                short[] sArrCopyOf = Arrays.copyOf(this.data, (int) RangesKt.coerceAtMost(Math.max(j, ((long) sArr.length) + (((long) sArr.length) / 2)), this.maxShorts));
                Intrinsics.checkNotNullExpressionValue(sArrCopyOf, "copyOf(...)");
                this.data = sArrCopyOf;
            }
            return true;
        }

        public final void add(short[] src, int n, int channels) {
            Intrinsics.checkNotNullParameter(src, "src");
            if (this.downmix && channels == 2) {
                int i = n / 2;
                if (ensure(i)) {
                    for (int i2 = 0; i2 < i; i2++) {
                        short[] sArr = this.data;
                        int i3 = this.count;
                        this.count = i3 + 1;
                        int i4 = i2 * 2;
                        sArr[i3] = (short) ((src[i4] + src[i4 + 1]) >> 1);
                    }
                    return;
                }
                return;
            }
            if (ensure(n)) {
                System.arraycopy(src, 0, this.data, this.count, n);
                this.count += n;
            }
        }
    }

    private final DecodedPcm decodeCore(MediaExtractor extractor, long maxDecodeMs, long monoAboveShorts, int maxShorts) {
        Unit unit;
        Unit unit2;
        MediaFormat trackFormat;
        Ref.IntRef intRef;
        long j;
        long j2;
        String str;
        boolean z;
        long j3;
        Object objM8179constructorimpl;
        int iDequeueInputBuffer;
        MediaExtractor mediaExtractor = extractor;
        String str2 = "channel-count";
        String str3 = "sample-rate";
        MediaCodec mediaCodecCreateDecoderByType = null;
        try {
            int trackCount = extractor.getTrackCount();
            int i = 0;
            while (true) {
                if (i >= trackCount) {
                    trackFormat = null;
                    break;
                }
                try {
                    trackFormat = mediaExtractor.getTrackFormat(i);
                    Intrinsics.checkNotNullExpressionValue(trackFormat, "getTrackFormat(...)");
                    String string = trackFormat.getString("mime");
                    if (string != null && StringsKt.startsWith$default(string, "audio/", false, 2, (Object) null)) {
                        mediaExtractor.selectTrack(i);
                        break;
                    }
                    i++;
                } catch (Throwable unused) {
                }
            }
            if (trackFormat == null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder = this;
                    Result.m8179constructorimpl(null);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th));
                }
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder2 = this;
                    Result.m8179constructorimpl(null);
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th2));
                }
                return null;
            }
            String string2 = trackFormat.getString("mime");
            if (string2 == null) {
                try {
                    Result.Companion companion5 = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder3 = this;
                    Result.m8179constructorimpl(null);
                } catch (Throwable th3) {
                    Result.Companion companion6 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th3));
                }
                try {
                    Result.Companion companion7 = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder4 = this;
                    Result.m8179constructorimpl(null);
                } catch (Throwable th4) {
                    Result.Companion companion8 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th4));
                }
                return null;
            }
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = trackFormat.getInteger("sample-rate");
            Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = trackFormat.getInteger("channel-count");
            long j4 = trackFormat.containsKey("durationUs") ? trackFormat.getLong("durationUs") : 0L;
            Sink sink = new Sink(maxShorts, 0);
            sink.setDownmix(intRef3.element == 2 && j4 > 0 && decodeCore$estimatedShorts(j4, intRef2, intRef3) > monoAboveShorts);
            int i2 = sink.getDownmix() ? 1 : intRef3.element;
            int i3 = (j4 > 0L ? 1 : (j4 == 0L ? 0 : -1));
            if (i3 > 0) {
                intRef = intRef2;
                j = ((long) ((j4 / 1000000.0d) * ((double) intRef.element) * ((double) i2) * 1.02d)) + PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            } else {
                intRef = intRef2;
                j = 1000000;
            }
            sink.setData(new short[(int) RangesKt.coerceIn(j, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM, maxShorts)]);
            mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType(string2);
            Intrinsics.checkNotNullExpressionValue(mediaCodecCreateDecoderByType, "createDecoderByType(...)");
            mediaCodecCreateDecoderByType.configure(trackFormat, (Surface) null, (MediaCrypto) null, 0);
            mediaCodecCreateDecoderByType.start();
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            long jElapsedRealtime = SystemClock.elapsedRealtime() + maxDecodeMs;
            short[] sArr = new short[16384];
            boolean z2 = false;
            int iIntValue = 2;
            boolean z3 = false;
            while (!z3 && SystemClock.elapsedRealtime() < jElapsedRealtime && !sink.getOverflow()) {
                int i4 = i3;
                if (!z2 && (iDequeueInputBuffer = mediaCodecCreateDecoderByType.dequeueInputBuffer(10000L)) >= 0) {
                    ByteBuffer inputBuffer = mediaCodecCreateDecoderByType.getInputBuffer(iDequeueInputBuffer);
                    if (inputBuffer == null) {
                        try {
                            Result.Companion companion9 = Result.INSTANCE;
                            Mp3PcmDecoder mp3PcmDecoder5 = this;
                            mediaCodecCreateDecoderByType.stop();
                            Result.m8179constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th5) {
                            Result.Companion companion10 = Result.INSTANCE;
                            Result.m8179constructorimpl(ResultKt.createFailure(th5));
                        }
                        try {
                            Result.Companion companion11 = Result.INSTANCE;
                            Mp3PcmDecoder mp3PcmDecoder6 = this;
                            mediaCodecCreateDecoderByType.release();
                            Result.m8179constructorimpl(Unit.INSTANCE);
                            return null;
                        } catch (Throwable th6) {
                            Result.Companion companion12 = Result.INSTANCE;
                            Result.m8179constructorimpl(ResultKt.createFailure(th6));
                            return null;
                        }
                    }
                    inputBuffer.clear();
                    int sampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                    if (sampleData < 0) {
                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                        Unit unit3 = Unit.INSTANCE;
                        z2 = true;
                    } else {
                        mediaCodecCreateDecoderByType.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, extractor.getSampleTime(), 0);
                        Boolean.valueOf(extractor.advance());
                    }
                }
                boolean z4 = z2;
                int iDequeueOutputBuffer = mediaCodecCreateDecoderByType.dequeueOutputBuffer(bufferInfo, 10000L);
                if (iDequeueOutputBuffer == -2) {
                    MediaFormat outputFormat = mediaCodecCreateDecoderByType.getOutputFormat();
                    Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
                    intRef.element = outputFormat.getInteger(str3);
                    intRef3.element = outputFormat.getInteger(str2);
                    try {
                        Result.Companion companion13 = Result.INSTANCE;
                        Mp3PcmDecoder mp3PcmDecoder7 = this;
                        objM8179constructorimpl = Result.m8179constructorimpl(Integer.valueOf(outputFormat.getInteger("pcm-encoding")));
                    } catch (Throwable th7) {
                        Result.Companion companion14 = Result.INSTANCE;
                        objM8179constructorimpl = Result.m8179constructorimpl(ResultKt.createFailure(th7));
                    }
                    if (Result.m8185isFailureimpl(objM8179constructorimpl)) {
                        objM8179constructorimpl = 2;
                    }
                    iIntValue = ((Number) objM8179constructorimpl).intValue();
                    if (sink.getCount() == 0) {
                        if (intRef3.element != 2 || i4 <= 0) {
                            j2 = j4;
                        } else {
                            j2 = j4;
                            boolean z5 = decodeCore$estimatedShorts(j2, intRef, intRef3) > monoAboveShorts;
                            sink.setDownmix(z5);
                        }
                        sink.setDownmix(z5);
                    } else {
                        j2 = j4;
                    }
                    z2 = z4;
                } else {
                    j2 = j4;
                    if (iDequeueOutputBuffer >= 0) {
                        String str4 = str2;
                        if (bufferInfo.size > 0) {
                            ByteBuffer outputBuffer = mediaCodecCreateDecoderByType.getOutputBuffer(iDequeueOutputBuffer);
                            if (outputBuffer == null) {
                                try {
                                    Result.Companion companion15 = Result.INSTANCE;
                                    Mp3PcmDecoder mp3PcmDecoder8 = this;
                                    mediaCodecCreateDecoderByType.stop();
                                    Result.m8179constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th8) {
                                    Result.Companion companion16 = Result.INSTANCE;
                                    Result.m8179constructorimpl(ResultKt.createFailure(th8));
                                }
                                try {
                                    Result.Companion companion17 = Result.INSTANCE;
                                    Mp3PcmDecoder mp3PcmDecoder9 = this;
                                    mediaCodecCreateDecoderByType.release();
                                    Result.m8179constructorimpl(Unit.INSTANCE);
                                    return null;
                                } catch (Throwable th9) {
                                    Result.Companion companion18 = Result.INSTANCE;
                                    Result.m8179constructorimpl(ResultKt.createFailure(th9));
                                    return null;
                                }
                            }
                            outputBuffer.position(bufferInfo.offset);
                            str = str3;
                            outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                            outputBuffer.order(ByteOrder.LITTLE_ENDIAN);
                            if (iIntValue == 2) {
                                z = z4;
                                j3 = jElapsedRealtime;
                                ShortBuffer shortBufferAsShortBuffer = outputBuffer.asShortBuffer();
                                int iRemaining = shortBufferAsShortBuffer.remaining();
                                if (sArr.length < iRemaining) {
                                    sArr = new short[iRemaining];
                                }
                                shortBufferAsShortBuffer.get(sArr, 0, iRemaining);
                                sink.add(sArr, iRemaining, intRef3.element);
                                Unit unit4 = Unit.INSTANCE;
                            } else if (iIntValue == 3) {
                                z = z4;
                                j3 = jElapsedRealtime;
                                int iRemaining2 = outputBuffer.remaining();
                                if (sArr.length < iRemaining2) {
                                    sArr = new short[iRemaining2];
                                }
                                for (int i5 = 0; i5 < iRemaining2; i5++) {
                                    sArr[i5] = (short) (((outputBuffer.get() & 255) - 128) << 8);
                                }
                                sink.add(sArr, iRemaining2, intRef3.element);
                                Unit unit5 = Unit.INSTANCE;
                            } else {
                                if (iIntValue != 4) {
                                    try {
                                        Result.Companion companion19 = Result.INSTANCE;
                                        Mp3PcmDecoder mp3PcmDecoder10 = this;
                                        mediaCodecCreateDecoderByType.stop();
                                        Result.m8179constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th10) {
                                        Result.Companion companion20 = Result.INSTANCE;
                                        Result.m8179constructorimpl(ResultKt.createFailure(th10));
                                    }
                                    try {
                                        Result.Companion companion21 = Result.INSTANCE;
                                        Mp3PcmDecoder mp3PcmDecoder11 = this;
                                        mediaCodecCreateDecoderByType.release();
                                        Result.m8179constructorimpl(Unit.INSTANCE);
                                        return null;
                                    } catch (Throwable th11) {
                                        Result.Companion companion22 = Result.INSTANCE;
                                        Result.m8179constructorimpl(ResultKt.createFailure(th11));
                                        return null;
                                    }
                                }
                                FloatBuffer floatBufferAsFloatBuffer = outputBuffer.asFloatBuffer();
                                int iRemaining3 = floatBufferAsFloatBuffer.remaining();
                                if (sArr.length < iRemaining3) {
                                    sArr = new short[iRemaining3];
                                }
                                int i6 = 0;
                                while (i6 < iRemaining3) {
                                    sArr[i6] = (short) (RangesKt.coerceIn(floatBufferAsFloatBuffer.get(), -1.0f, 1.0f) * LayoutKt.LargeDimension);
                                    i6++;
                                    z4 = z4;
                                    floatBufferAsFloatBuffer = floatBufferAsFloatBuffer;
                                    jElapsedRealtime = jElapsedRealtime;
                                }
                                z = z4;
                                j3 = jElapsedRealtime;
                                sink.add(sArr, iRemaining3, intRef3.element);
                                Unit unit6 = Unit.INSTANCE;
                            }
                        } else {
                            str = str3;
                            z = z4;
                            j3 = jElapsedRealtime;
                        }
                        z3 = (bufferInfo.flags & 4) != 0;
                        mediaCodecCreateDecoderByType.releaseOutputBuffer(iDequeueOutputBuffer, false);
                        mediaExtractor = extractor;
                        z2 = z;
                        str2 = str4;
                        str3 = str;
                        jElapsedRealtime = j3;
                    } else {
                        mediaExtractor = extractor;
                        z2 = z4;
                    }
                }
                j4 = j2;
                i3 = i4;
            }
            if (!z3 || sink.getOverflow() || 8000 > intRef.element || intRef.element >= 192001 || 1 > intRef3.element || intRef3.element >= 3) {
                try {
                    Result.Companion companion23 = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder12 = this;
                    mediaCodecCreateDecoderByType.stop();
                    Result.m8179constructorimpl(Unit.INSTANCE);
                } catch (Throwable th12) {
                    Result.Companion companion24 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th12));
                }
                try {
                    Result.Companion companion25 = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder13 = this;
                    mediaCodecCreateDecoderByType.release();
                    Result.m8179constructorimpl(Unit.INSTANCE);
                    return null;
                } catch (Throwable th13) {
                    Result.Companion companion26 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th13));
                    return null;
                }
            }
            int i7 = (sink.getDownmix() && intRef3.element == 2) ? 1 : intRef3.element;
            int count = sink.getCount() - (sink.getCount() % i7);
            if (count <= 0) {
                try {
                    Result.Companion companion27 = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder14 = this;
                    mediaCodecCreateDecoderByType.stop();
                    Result.m8179constructorimpl(Unit.INSTANCE);
                } catch (Throwable th14) {
                    Result.Companion companion28 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th14));
                }
                try {
                    Result.Companion companion29 = Result.INSTANCE;
                    Mp3PcmDecoder mp3PcmDecoder15 = this;
                    mediaCodecCreateDecoderByType.release();
                    Result.m8179constructorimpl(Unit.INSTANCE);
                    return null;
                } catch (Throwable th15) {
                    Result.Companion companion30 = Result.INSTANCE;
                    Result.m8179constructorimpl(ResultKt.createFailure(th15));
                    return null;
                }
            }
            DecodedPcm decodedPcm = new DecodedPcm(sink.getData(), count, intRef.element, i7);
            try {
                Result.Companion companion31 = Result.INSTANCE;
                Mp3PcmDecoder mp3PcmDecoder16 = this;
                mediaCodecCreateDecoderByType.stop();
                Result.m8179constructorimpl(Unit.INSTANCE);
            } catch (Throwable th16) {
                Result.Companion companion32 = Result.INSTANCE;
                Result.m8179constructorimpl(ResultKt.createFailure(th16));
            }
            try {
                Result.Companion companion33 = Result.INSTANCE;
                Mp3PcmDecoder mp3PcmDecoder17 = this;
                mediaCodecCreateDecoderByType.release();
                Result.m8179constructorimpl(Unit.INSTANCE);
            } catch (Throwable th17) {
                Result.Companion companion34 = Result.INSTANCE;
                Result.m8179constructorimpl(ResultKt.createFailure(th17));
            }
            return decodedPcm;
        } catch (Throwable unused2) {
            mediaCodecCreateDecoderByType = null;
        }
        try {
            Result.Companion companion35 = Result.INSTANCE;
            MediaCodec mediaCodec = mediaCodecCreateDecoderByType;
            if (mediaCodecCreateDecoderByType != null) {
                mediaCodecCreateDecoderByType.stop();
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            Result.m8179constructorimpl(unit2);
        } catch (Throwable th18) {
            Result.Companion companion36 = Result.INSTANCE;
            Result.m8179constructorimpl(ResultKt.createFailure(th18));
        }
        try {
            Result.Companion companion37 = Result.INSTANCE;
            MediaCodec mediaCodec2 = mediaCodecCreateDecoderByType;
            if (mediaCodecCreateDecoderByType != null) {
                mediaCodecCreateDecoderByType.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m8179constructorimpl(unit);
            return null;
        } catch (Throwable th19) {
            Result.Companion companion38 = Result.INSTANCE;
            Result.m8179constructorimpl(ResultKt.createFailure(th19));
            return null;
        }
    }

    private static final long decodeCore$estimatedShorts(long j, Ref.IntRef intRef, Ref.IntRef intRef2) {
        return (long) ((j / 1000000.0d) * ((double) intRef.element) * ((double) intRef2.element));
    }
}
