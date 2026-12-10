package com.midioke.app.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Process;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AlignmentAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000bJ\u0016\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000bJ@\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000f2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00130\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130 J\u0006\u0010!\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, m440d2 = {"Lcom/midioke/app/audio/AlignPreview;", "", "midi", "Lcom/midioke/app/audio/MidiRender;", "vocal", "Lcom/midioke/app/audio/VocalDecode;", "<init>", "(Lcom/midioke/app/audio/MidiRender;Lcom/midioke/app/audio/VocalDecode;)V", "running", "", "delayMs", "", "trimStartMs", "trimEndMs", "volume", "", "thread", "Ljava/lang/Thread;", "setDelay", "", "ms", "setTrim", "startMs", "endMs", TtmlNode.START, "fromMs", "", "delay", "vocalVolume", "onPosition", "Lkotlin/Function1;", "onEnd", "Lkotlin/Function0;", "stop", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class AlignPreview {
    public static final int $stable = 8;
    private volatile int delayMs;
    private final MidiRender midi;
    private volatile boolean running;
    private Thread thread;
    private volatile int trimEndMs;
    private volatile int trimStartMs;
    private final VocalDecode vocal;
    private volatile float volume;

    public AlignPreview(MidiRender midi, VocalDecode vocal) {
        Intrinsics.checkNotNullParameter(midi, "midi");
        Intrinsics.checkNotNullParameter(vocal, "vocal");
        this.midi = midi;
        this.vocal = vocal;
        this.volume = 0.8f;
    }

    public final void setDelay(int ms) {
        this.delayMs = ms;
    }

    public final void setTrim(int startMs, int endMs) {
        this.trimStartMs = RangesKt.coerceAtLeast(startMs, 0);
        this.trimEndMs = RangesKt.coerceAtLeast(endMs, 0);
    }

    public final synchronized void start(final long fromMs, int delay, float vocalVolume, final Function1<? super Long, Unit> onPosition, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(onPosition, "onPosition");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        stop();
        this.delayMs = delay;
        this.volume = RangesKt.coerceIn(vocalVolume, 0.0f, 1.0f);
        this.running = true;
        Thread thread = new Thread(new Runnable() { // from class: com.midioke.app.audio.AlignPreview$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AlignPreview.start$lambda$0(this.f$0, fromMs, onPosition, onEnd);
            }
        }, "midioke-align-preview");
        thread.setPriority(10);
        thread.start();
        this.thread = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:114:0x01b6 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x01bb A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    public static final void start$lambda$0(AlignPreview alignPreview, long j, Function1 function1, Function0 function0) {
        AlignPreview alignPreview2;
        boolean z;
        int i;
        int i2;
        float f;
        float f2;
        AlignPreview alignPreview3 = alignPreview;
        try {
            Process.setThreadPriority(-19);
        } catch (Throwable unused) {
        }
        int rate = alignPreview3.midi.getRate();
        AudioTrack audioTrackBuild = null;
        try {
            audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(rate).setChannelMask(4).build()).setBufferSizeInBytes(Math.max(AudioTrack.getMinBufferSize(rate, 4, 2) * 2, 8192)).setTransferMode(1).build();
            audioTrackBuild.play();
            int i3 = 1024;
            short[] sArr = new short[1024];
            long j2 = rate;
            int iCoerceAtLeast = (int) ((RangesKt.coerceAtLeast(j, 0L) * j2) / 1000);
            DecodedPcm pcm = alignPreview3.vocal.getPcm();
            int length = pcm.getLength() / pcm.getChannels();
            while (alignPreview3.running && iCoerceAtLeast < alignPreview3.midi.getPcm().length) {
                int iMin = Math.min(i3, alignPreview3.midi.getPcm().length - iCoerceAtLeast);
                int i4 = alignPreview3.delayMs;
                float f3 = alignPreview3.volume;
                int i5 = 0;
                while (i5 < iMin) {
                    try {
                        int i6 = iCoerceAtLeast + i5;
                        float f4 = alignPreview3.midi.getPcm()[i6];
                        long j3 = j2;
                        int i7 = iCoerceAtLeast;
                        double d = ((((double) i6) * 1000.0d) / ((double) rate)) - ((double) i4);
                        double d2 = alignPreview3.trimStartMs;
                        int i8 = rate;
                        double d3 = alignPreview3.trimEndMs;
                        double d4 = d3 > d2 ? d3 - d2 : Double.POSITIVE_INFINITY;
                        int i9 = i4;
                        int i10 = iMin;
                        double sampleRate = ((d2 + d) * ((double) pcm.getSampleRate())) / 1000.0d;
                        if (d >= 0.0d && d < d4 && sampleRate >= 0.0d && (i2 = (i = (int) sampleRate) + 1) < length) {
                            float f5 = (float) (sampleRate - ((double) i));
                            if (pcm.getChannels() == 1) {
                                f2 = pcm.getSamples()[i];
                                f = pcm.getSamples()[i2];
                            } else {
                                int i11 = i * 2;
                                float f6 = (pcm.getSamples()[i11] + pcm.getSamples()[i11 + 1]) * 0.5f;
                                f = (pcm.getSamples()[i11 + 2] + pcm.getSamples()[i11 + 3]) * 0.5f;
                                f2 = f6;
                            }
                            f4 += (f2 + ((f - f2) * f5)) * f3;
                        }
                        sArr[i5] = (short) RangesKt.coerceIn(f4, -32768.0f, 32767.0f);
                        i5++;
                        alignPreview3 = alignPreview;
                        iCoerceAtLeast = i7;
                        j2 = j3;
                        rate = i8;
                        i4 = i9;
                        iMin = i10;
                    } catch (Throwable unused2) {
                        z = false;
                        alignPreview2 = alignPreview;
                        try {
                            alignPreview2.running = z;
                            function0.invoke();
                        } finally {
                            if (audioTrackBuild != null) {
                                try {
                                    audioTrackBuild.pause();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (audioTrackBuild != null) {
                                try {
                                    audioTrackBuild.flush();
                                } catch (Throwable unused4) {
                                }
                            }
                            if (audioTrackBuild != null) {
                                try {
                                    audioTrackBuild.release();
                                } catch (Throwable unused5) {
                                }
                            }
                        }
                    }
                }
                int i12 = rate;
                long j4 = j2;
                int i13 = iCoerceAtLeast;
                int i14 = iMin;
                int i15 = 0;
                while (true) {
                    if (i15 >= i14) {
                        alignPreview2 = alignPreview;
                        break;
                    }
                    alignPreview2 = alignPreview;
                    try {
                        if (!alignPreview2.running) {
                            break;
                        }
                        try {
                            int iWrite = audioTrackBuild.write(sArr, i15, i14 - i15, 0);
                            if (iWrite <= 0) {
                                break;
                            } else {
                                i15 += iWrite;
                            }
                        } catch (Throwable unused6) {
                            z = false;
                            alignPreview2.running = z;
                            function0.invoke();
                        }
                    } catch (Throwable unused7) {
                        z = false;
                        alignPreview2.running = z;
                        function0.invoke();
                    }
                }
                iCoerceAtLeast = i13 + i14;
                function1.invoke(Long.valueOf((((long) iCoerceAtLeast) * 1000) / j4));
                alignPreview3 = alignPreview2;
                j2 = j4;
                rate = i12;
                i3 = 1024;
            }
            alignPreview2 = alignPreview3;
            boolean z2 = alignPreview2.running;
            try {
                alignPreview2.running = false;
                if (z2) {
                    function0.invoke();
                }
                if (audioTrackBuild != null) {
                    try {
                        audioTrackBuild.pause();
                    } catch (Throwable unused8) {
                    }
                }
                if (audioTrackBuild != null) {
                    try {
                        audioTrackBuild.flush();
                    } catch (Throwable unused9) {
                    }
                }
                if (audioTrackBuild == null) {
                }
            } catch (Throwable unused10) {
                z = false;
                alignPreview2.running = z;
                function0.invoke();
            }
        } catch (Throwable unused11) {
            alignPreview2 = alignPreview3;
        }
    }

    public final synchronized void stop() {
        this.running = false;
        Thread thread = this.thread;
        this.thread = null;
        if (thread != null && thread != Thread.currentThread()) {
            try {
                thread.join(500L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
