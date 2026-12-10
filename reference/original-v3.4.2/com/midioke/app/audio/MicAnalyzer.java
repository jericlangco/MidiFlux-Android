package com.midioke.app.audio;

import android.media.AudioRecord;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MicAnalyzer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00152\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00180\u0017H\u0007J\u0006\u0010\u0019\u001a\u00020\u0018R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, m440d2 = {"Lcom/midioke/app/audio/MicAnalyzer;", "", "sampleRate", "", "<init>", "(I)V", "running", "", "thread", "Ljava/lang/Thread;", "rec", "Landroid/media/AudioRecord;", "aec", "Landroid/media/audiofx/AcousticEchoCanceler;", "ns", "Landroid/media/audiofx/NoiseSuppressor;", "isRunning", "()Z", TtmlNode.START, "echoCancel", "gate", "", "onFrame", "Lkotlin/Function2;", "", "stop", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class MicAnalyzer {
    public static final int $stable = 8;
    private AcousticEchoCanceler aec;
    private NoiseSuppressor ns;
    private AudioRecord rec;
    private volatile boolean running;
    private final int sampleRate;
    private Thread thread;

    public MicAnalyzer() {
        this(0, 1, null);
    }

    public MicAnalyzer(int i) {
        this.sampleRate = i;
    }

    public /* synthetic */ MicAnalyzer(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 44100 : i);
    }

    /* JADX INFO: renamed from: isRunning, reason: from getter */
    public final boolean getRunning() {
        return this.running;
    }

    public final boolean start(boolean echoCancel, final float gate, final Function2<? super Float, ? super Float, Unit> onFrame) {
        Intrinsics.checkNotNullParameter(onFrame, "onFrame");
        if (this.running) {
            return true;
        }
        int minBufferSize = AudioRecord.getMinBufferSize(this.sampleRate, 16, 2);
        if (minBufferSize <= 0) {
            return false;
        }
        try {
            final AudioRecord audioRecord = new AudioRecord(echoCancel ? 7 : 1, this.sampleRate, 16, 2, Math.max(minBufferSize, 8192));
            if (audioRecord.getState() != 1) {
                audioRecord.release();
                return false;
            }
            if (echoCancel) {
                try {
                    NoiseSuppressor noiseSuppressor = null;
                    if (AcousticEchoCanceler.isAvailable()) {
                        AcousticEchoCanceler acousticEchoCancelerCreate = AcousticEchoCanceler.create(audioRecord.getAudioSessionId());
                        if (acousticEchoCancelerCreate != null) {
                            acousticEchoCancelerCreate.setEnabled(true);
                        } else {
                            acousticEchoCancelerCreate = null;
                        }
                        this.aec = acousticEchoCancelerCreate;
                    }
                    if (NoiseSuppressor.isAvailable()) {
                        NoiseSuppressor noiseSuppressorCreate = NoiseSuppressor.create(audioRecord.getAudioSessionId());
                        if (noiseSuppressorCreate != null) {
                            noiseSuppressorCreate.setEnabled(true);
                            noiseSuppressor = noiseSuppressorCreate;
                        }
                        this.ns = noiseSuppressor;
                    }
                } catch (Exception unused) {
                }
            }
            try {
                audioRecord.startRecording();
                this.rec = audioRecord;
                this.running = true;
                final int i = 2048;
                final int i2 = 1024;
                Thread thread = new Thread(new Runnable() { // from class: com.midioke.app.audio.MicAnalyzer$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        MicAnalyzer.start$lambda$2(i, i2, this, audioRecord, gate, onFrame);
                    }
                }, "midioke-mic");
                thread.setPriority(10);
                thread.start();
                this.thread = thread;
                return true;
            } catch (Exception unused2) {
                audioRecord.release();
                return false;
            }
        } catch (Exception unused3) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$2(int i, int i2, MicAnalyzer micAnalyzer, AudioRecord audioRecord, float f, Function2 function2) {
        float[] fArr = new float[i];
        short[] sArr = new short[i2];
        PitchDetector pitchDetector = new PitchDetector(micAnalyzer.sampleRate, i);
        while (micAnalyzer.running) {
            int i3 = 0;
            while (i3 < i2 && micAnalyzer.running) {
                int i4 = audioRecord.read(sArr, i3, i2 - i3);
                if (i4 <= 0) {
                    micAnalyzer.running = false;
                    break;
                }
                i3 += i4;
            }
            if (!micAnalyzer.running) {
                return;
            }
            int i5 = i - i2;
            System.arraycopy(fArr, i2, fArr, 0, i5);
            for (int i6 = 0; i6 < i2; i6++) {
                fArr[i5 + i6] = sArr[i6] / 32768.0f;
            }
            float f2 = 0.0f;
            for (int i7 = 0; i7 < i; i7++) {
                float f3 = fArr[i7];
                f2 += f3 * f3;
            }
            float fSqrt = (float) Math.sqrt(f2 / i);
            function2.invoke(Float.valueOf(fSqrt > f ? PitchDetector.detect$default(pitchDetector, fArr, 0.0f, 2, null) : -1.0f), Float.valueOf(fSqrt));
        }
    }

    public final void stop() {
        this.running = false;
        try {
            Thread thread = this.thread;
            if (thread != null) {
                thread.join(300L);
            }
        } catch (InterruptedException unused) {
        }
        this.thread = null;
        try {
            AcousticEchoCanceler acousticEchoCanceler = this.aec;
            if (acousticEchoCanceler != null) {
                acousticEchoCanceler.release();
            }
        } catch (Exception unused2) {
        }
        try {
            NoiseSuppressor noiseSuppressor = this.ns;
            if (noiseSuppressor != null) {
                noiseSuppressor.release();
            }
        } catch (Exception unused3) {
        }
        this.aec = null;
        this.ns = null;
        AudioRecord audioRecord = this.rec;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (Exception unused4) {
            }
            audioRecord.release();
        }
        this.rec = null;
    }
}
