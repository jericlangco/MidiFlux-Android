package com.midioke.app.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Process;
import androidx.media3.common.C1949C;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.OpusUtil;
import com.midioke.app.midi.ParsedSong;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.lingala.zip4j.util.InternalZipConstants;

/* JADX INFO: compiled from: SynthEngine.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0006\n\u0002\b\f\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0003WXYB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010/\u001a\u00020\t2\u0006\u00100\u001a\u00020\u001dH\u0002J\u000e\u00101\u001a\u00020\r2\u0006\u00102\u001a\u000203J(\u00104\u001a\u00020*2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\t2\u0006\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\u0014J\u0006\u0010:\u001a\u00020*J\u000e\u0010;\u001a\u00020\u000f2\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020*2\u0006\u0010<\u001a\u00020=J\u0006\u0010A\u001a\u00020*J\u0006\u0010B\u001a\u00020*J\u000e\u0010C\u001a\u00020*2\u0006\u0010D\u001a\u00020\u000fJ\u000e\u0010E\u001a\u00020*2\u0006\u0010F\u001a\u00020\u0014J\u000e\u0010G\u001a\u00020*2\u0006\u0010H\u001a\u00020\tJ\u000e\u0010I\u001a\u00020*2\u0006\u0010J\u001a\u00020\u0014J\u0016\u0010K\u001a\u00020*2\u0006\u0010L\u001a\u00020\t2\u0006\u0010J\u001a\u00020\u0014J\b\u0010M\u001a\u00020NH\u0002J\u0006\u0010O\u001a\u00020\u000fJ\b\u0010P\u001a\u00020*H\u0002J\n\u0010Q\u001a\u0004\u0018\u00010\u001dH\u0002J\u0012\u0010R\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u00010\u001dH\u0002J\u0018\u0010S\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u001d2\u0006\u0010T\u001a\u00020\u000fH\u0002J\b\u0010U\u001a\u00020*H\u0002J\u0006\u0010V\u001a\u00020*R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0011\u0010?\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b?\u0010@¨\u0006Z"}, m440d2 = {"Lcom/midioke/app/audio/SynthEngine;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "audioManager", "Landroid/media/AudioManager;", "sampleRate", "", "getSampleRate", "()I", "wantPlay", "", "seekReq", "", "running", LinkHeader.Parameters.Anchor, "Lcom/midioke/app/audio/SynthEngine$Anchor;", "speed", "", "pristine", "droppedByAuto", "autoDrops", "value", "durationMs", "getDurationMs", "()J", "track", "Landroid/media/AudioTrack;", "synthLock", "sfxMixer", "Lcom/midioke/app/audio/PcmSfxMixer;", "trackRate", "halOffsetFrames", "halLearned", "thread", "Ljava/lang/Thread;", "ts", "Landroid/media/AudioTimestamp;", "onEnded", "Lkotlin/Function0;", "", "getOnEnded", "()Lkotlin/jvm/functions/Function0;", "setOnEnded", "(Lkotlin/jvm/functions/Function0;)V", "mixerLatencyMs", "t", "loadSoundFont", "path", "", "playSoundEffect", "samples", "", "sourceRate", "channels", "volume", "clearSoundEffect", "loadSong", "song", "Lcom/midioke/app/midi/ParsedSong;", "applySmartRhythm", "isPlaying", "()Z", "play", "pause", "seekTo", "ms", "setSpeed", CmcdData.Factory.STREAMING_FORMAT_SS, "setTranspose", "semis", "setMasterGain", "g", "setChannelGain", "ch", "rawPositionMs", "", "positionMs", "ensureThread", "buildTrack", "releaseTrack", "presentedFrames", "notBeforeNs", "loop", "release", "Anchor", "Seg", "Companion", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = SynthEngine.LOAD_WINDOW_BLOCKS)
public final class SynthEngine {
    public static final float BASE_SPEED = 1.0f;
    private static final double LOAD_LIMIT = 0.75d;
    private static final int LOAD_WINDOW_BLOCKS = 48;
    private static final int MAX_AUTO_DROPS = 2;
    private static final double MAX_EXTRAPOLATE_MS = 60.0d;
    private static final long MIN_HAL_MS = 100;
    private static final int PREFILL_BLOCKS = 4;
    private volatile Anchor anchor;
    private final AudioManager audioManager;
    private volatile int autoDrops;
    private volatile boolean droppedByAuto;
    private volatile long durationMs;
    private volatile boolean halLearned;
    private volatile long halOffsetFrames;
    private volatile Function0<Unit> onEnded;
    private volatile boolean pristine;
    private volatile boolean running;
    private final int sampleRate;
    private volatile long seekReq;
    private final PcmSfxMixer sfxMixer;
    private volatile float speed;
    private final Object synthLock;
    private Thread thread;
    private volatile AudioTrack track;
    private volatile int trackRate;
    private final AudioTimestamp ts;
    private volatile boolean wantPlay;
    public static final int $stable = 8;

    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    public SynthEngine(Context context) {
        int iIntValue;
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.audioManager = audioManager;
        String property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
        if (property == null || (intOrNull = StringsKt.toIntOrNull(property)) == null) {
            iIntValue = OpusUtil.SAMPLE_RATE;
        } else {
            int iIntValue2 = intOrNull.intValue();
            intOrNull = (8000 > iIntValue2 || iIntValue2 >= 96001) ? null : intOrNull;
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = OpusUtil.SAMPLE_RATE;
            }
        }
        this.sampleRate = iIntValue;
        this.seekReq = -1L;
        this.anchor = new Anchor(0.0d, System.nanoTime(), false, 1.0f, false);
        this.speed = 1.0f;
        this.synthLock = new Object();
        this.sfxMixer = new PcmSfxMixer();
        this.trackRate = iIntValue;
        this.halOffsetFrames = (((long) iIntValue) * MIN_HAL_MS) / 1000;
        this.ts = new AudioTimestamp();
        NativeSynth.INSTANCE.setup(iIntValue);
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    /* JADX INFO: compiled from: SynthEngine.kt */
    @Metadata(m439d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012¨\u0006\u0016"}, m440d2 = {"Lcom/midioke/app/audio/SynthEngine$Anchor;", "", "songMs", "", "nanos", "", "primed", "", "speed", "", "moving", "<init>", "(DJZFZ)V", "getSongMs", "()D", "getNanos", "()J", "getPrimed", "()Z", "getSpeed", "()F", "getMoving", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = SynthEngine.LOAD_WINDOW_BLOCKS)
    private static final class Anchor {
        private final boolean moving;
        private final long nanos;
        private final boolean primed;
        private final double songMs;
        private final float speed;

        public Anchor(double d, long j, boolean z, float f, boolean z2) {
            this.songMs = d;
            this.nanos = j;
            this.primed = z;
            this.speed = f;
            this.moving = z2;
        }

        public final double getSongMs() {
            return this.songMs;
        }

        public final long getNanos() {
            return this.nanos;
        }

        public final boolean getPrimed() {
            return this.primed;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public final boolean getMoving() {
            return this.moving;
        }
    }

    /* JADX INFO: compiled from: SynthEngine.kt */
    @Metadata(m439d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m440d2 = {"Lcom/midioke/app/audio/SynthEngine$Seg;", "", "startFrame", "", "startMs", "", "speed", "", "<init>", "(JDF)V", "getStartFrame", "()J", "getStartMs", "()D", "getSpeed", "()F", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = SynthEngine.LOAD_WINDOW_BLOCKS)
    private static final class Seg {
        private final float speed;
        private final long startFrame;
        private final double startMs;

        public Seg(long j, double d, float f) {
            this.startFrame = j;
            this.startMs = d;
            this.speed = f;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public final long getStartFrame() {
            return this.startFrame;
        }

        public final double getStartMs() {
            return this.startMs;
        }
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final Function0<Unit> getOnEnded() {
        return this.onEnded;
    }

    public final void setOnEnded(Function0<Unit> function0) {
        this.onEnded = function0;
    }

    private final int mixerLatencyMs(AudioTrack t) {
        try {
            Object objInvoke = AudioTrack.class.getMethod("getLatency", new Class[0]).invoke(t, new Object[0]);
            Integer num = objInvoke instanceof Integer ? (Integer) objInvoke : null;
            return RangesKt.coerceAtMost(Math.max(0, (num != null ? num.intValue() : 0) - ((t.getBufferSizeInFrames() * 1000) / this.trackRate)), 600);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public final boolean loadSoundFont(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return NativeSynth.INSTANCE.loadSoundFont(path);
    }

    public static /* synthetic */ void playSoundEffect$default(SynthEngine synthEngine, short[] sArr, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            f = 0.75f;
        }
        synthEngine.playSoundEffect(sArr, i, i2, f);
    }

    public final void playSoundEffect(short[] samples, int sourceRate, int channels, float volume) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        this.sfxMixer.replace(samples, sourceRate, channels, volume);
        ensureThread();
    }

    public final void clearSoundEffect() {
        this.sfxMixer.clear();
    }

    public final synchronized long loadSong(ParsedSong song) {
        long jLoadEvents;
        Intrinsics.checkNotNullParameter(song, "song");
        if (this.droppedByAuto && this.autoDrops < 2) {
            this.droppedByAuto = false;
            try {
                NativeSynth.INSTANCE.setHighQuality(true);
            } catch (Throwable unused) {
            }
        }
        Pair<int[], int[]> pairTransform = SmartRhythmEngine.INSTANCE.transform(song, SmartRhythm.INSTANCE.getGenre(), SmartRhythm.INSTANCE.getStrategy());
        int[] iArrComponent1 = pairTransform.component1();
        int[] iArrComponent2 = pairTransform.component2();
        synchronized (this.synthLock) {
            jLoadEvents = NativeSynth.INSTANCE.loadEvents(iArrComponent1, iArrComponent2, song.getDurationMs());
            NativeSynth.INSTANCE.setGuideChannel(song.getMelodyChannel());
        }
        this.durationMs = jLoadEvents > 0 ? jLoadEvents : 0L;
        this.anchor = new Anchor(0.0d, System.nanoTime(), false, this.speed, false);
        this.pristine = false;
        this.seekReq = 0L;
        ensureThread();
        return jLoadEvents;
    }

    public final synchronized void applySmartRhythm(ParsedSong song) {
        Intrinsics.checkNotNullParameter(song, "song");
        Pair<int[], int[]> pairTransform = SmartRhythmEngine.INSTANCE.transform(song, SmartRhythm.INSTANCE.getGenre(), SmartRhythm.INSTANCE.getStrategy());
        int[] iArrComponent1 = pairTransform.component1();
        int[] iArrComponent2 = pairTransform.component2();
        synchronized (this.synthLock) {
            NativeSynth.INSTANCE.replaceEvents(iArrComponent1, iArrComponent2, song.getDurationMs());
        }
    }

    /* JADX INFO: renamed from: isPlaying, reason: from getter */
    public final boolean getWantPlay() {
        return this.wantPlay;
    }

    public final void play() {
        Anchor anchor = this.anchor;
        this.anchor = new Anchor(anchor.getSongMs(), System.nanoTime(), false, anchor.getSpeed(), false);
        this.wantPlay = true;
    }

    public final void pause() {
        this.anchor = new Anchor(rawPositionMs(), System.nanoTime(), false, this.anchor.getSpeed(), false);
        this.wantPlay = false;
    }

    public final void seekTo(long ms) {
        long j = this.durationMs;
        if (ms < 0) {
            ms = 0;
        } else if (ms > j) {
            ms = j;
        }
        this.anchor = new Anchor(ms, System.nanoTime(), false, this.speed, false);
        if (ms == 0 && (this.pristine || this.seekReq == 0)) {
            return;
        }
        this.seekReq = ms;
    }

    public final void setSpeed(float s) {
        if (Float.isInfinite(s) || Float.isNaN(s) || s <= 0.0f) {
            return;
        }
        this.speed = s * 1.0f;
    }

    public final void setTranspose(int semis) {
        NativeSynth.INSTANCE.setTranspose(semis);
    }

    public final void setMasterGain(float g) {
        NativeSynth.INSTANCE.setMasterGain(g);
    }

    public final void setChannelGain(int ch, float g) {
        NativeSynth.INSTANCE.setChannelGain(ch, g);
    }

    private final double rawPositionMs() {
        double songMs;
        Anchor anchor = this.anchor;
        if (this.wantPlay && anchor.getPrimed() && anchor.getMoving()) {
            songMs = anchor.getSongMs() + (RangesKt.coerceIn((System.nanoTime() - anchor.getNanos()) / 1000000.0d, 0.0d, MAX_EXTRAPOLATE_MS) * ((double) anchor.getSpeed()));
        } else {
            songMs = anchor.getSongMs();
        }
        return RangesKt.coerceIn(songMs, 0.0d, this.durationMs);
    }

    public final long positionMs() {
        return (long) RangesKt.coerceIn(rawPositionMs(), 0.0d, this.durationMs);
    }

    private final synchronized void ensureThread() {
        if (this.running) {
            return;
        }
        this.running = true;
        Thread thread = new Thread(new Runnable() { // from class: com.midioke.app.audio.SynthEngine$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                SynthEngine.ensureThread$lambda$4(this.f$0);
            }
        }, "midioke-audio");
        thread.setPriority(10);
        thread.start();
        this.thread = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ensureThread$lambda$4(SynthEngine synthEngine) throws Throwable {
        try {
            Process.setThreadPriority(-19);
        } catch (Throwable unused) {
        }
        synthEngine.loop();
    }

    private final AudioTrack buildTrack() {
        int minBufferSize = AudioTrack.getMinBufferSize(this.sampleRate, 12, 2);
        Integer num = null;
        if (minBufferSize <= 0) {
            return null;
        }
        try {
            AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(this.sampleRate).setChannelMask(12).build()).setBufferSizeInBytes(Math.max(minBufferSize * 4, (this.sampleRate / 4) * 4)).setTransferMode(1).setPerformanceMode(1).build();
            Intrinsics.checkNotNull(audioTrackBuild);
            if (audioTrackBuild.getState() != 1) {
                audioTrackBuild.release();
                return null;
            }
            Integer numValueOf = Integer.valueOf(audioTrackBuild.getSampleRate());
            int iIntValue = numValueOf.intValue();
            if (8000 <= iIntValue && iIntValue < 192001) {
                num = numValueOf;
            }
            int iIntValue2 = num != null ? num.intValue() : this.sampleRate;
            this.trackRate = iIntValue2;
            NativeSynth.INSTANCE.setup(iIntValue2);
            if (!this.halLearned) {
                this.halOffsetFrames = (((long) Math.max(mixerLatencyMs(audioTrackBuild), 100)) * ((long) iIntValue2)) / 1000;
            }
            return audioTrackBuild;
        } catch (Exception unused) {
            return null;
        }
    }

    private final void releaseTrack(AudioTrack t) {
        if (t == null) {
            return;
        }
        try {
            if (t.getPlayState() == 3) {
                t.pause();
            }
        } catch (Exception unused) {
        }
        try {
            t.release();
        } catch (Exception unused2) {
        }
    }

    private final long presentedFrames(AudioTrack t, long notBeforeNs) {
        long j = this.trackRate;
        long playbackHeadPosition = ((long) t.getPlaybackHeadPosition()) & InternalZipConstants.ZIP_64_SIZE_LIMIT;
        try {
            if (t.getTimestamp(this.ts) && this.ts.framePosition > 0 && this.ts.nanoTime >= notBeforeNs) {
                long jNanoTime = System.nanoTime() - this.ts.nanoTime;
                if (0 <= jNanoTime && jNanoTime < 500000001) {
                    long j2 = this.ts.framePosition + ((jNanoTime * j) / C1949C.NANOS_PER_SECOND);
                    long j3 = playbackHeadPosition - j2;
                    long j4 = -(j / 25);
                    if (j3 <= (j * 8) / 10 && j4 <= j3) {
                        long jCoerceAtLeast = RangesKt.coerceAtLeast(j3, 0L);
                        if (this.halLearned) {
                            jCoerceAtLeast = ((this.halOffsetFrames * 3) + jCoerceAtLeast) / 4;
                        }
                        this.halOffsetFrames = jCoerceAtLeast;
                        this.halLearned = true;
                        return RangesKt.coerceAtLeast(j2, 0L);
                    }
                }
            }
        } catch (Exception unused) {
        }
        return RangesKt.coerceAtLeast(playbackHeadPosition - this.halOffsetFrames, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:79:0x0194  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v26 */
    private final void loop() throws Throwable {
        AudioTrack audioTrack;
        boolean z;
        float f;
        Ref.IntRef intRef;
        double d;
        boolean z2;
        boolean z3;
        long jNanoTime;
        Ref.BooleanRef booleanRef;
        Ref.LongRef longRef;
        Ref.BooleanRef booleanRef2;
        Ref.BooleanRef booleanRef3;
        ArrayList arrayList;
        boolean z4;
        char c;
        boolean z5;
        ArrayList arrayList2;
        Ref.LongRef longRef2;
        Ref.BooleanRef booleanRef4;
        Ref.IntRef intRef2;
        Ref.BooleanRef booleanRef5;
        Ref.BooleanRef booleanRef6;
        Ref.IntRef intRef3;
        Ref.LongRef longRef3;
        boolean z6;
        Ref.IntRef intRef4;
        long jNanoTime2;
        Ref.BooleanRef booleanRef7;
        Ref.LongRef longRef4;
        ArrayList arrayList3;
        long j;
        double d2;
        double songMs;
        long j2;
        int i;
        Ref.IntRef intRef5;
        Ref.BooleanRef booleanRef8;
        Ref.IntRef intRef6;
        boolean z7;
        boolean z8;
        SynthEngine synthEngine = this;
        short[] sArr = new short[1024];
        short[] sArr2 = new short[1024];
        ArrayList arrayList4 = new ArrayList();
        Ref.LongRef longRef5 = new Ref.LongRef();
        float f2 = synthEngine.speed;
        Ref.BooleanRef booleanRef9 = new Ref.BooleanRef();
        Ref.BooleanRef booleanRef10 = new Ref.BooleanRef();
        Ref.IntRef intRef7 = new Ref.IntRef();
        Ref.BooleanRef booleanRef11 = new Ref.BooleanRef();
        Ref.LongRef longRef6 = new Ref.LongRef();
        Ref.IntRef intRef8 = new Ref.IntRef();
        Ref.IntRef intRef9 = new Ref.IntRef();
        Ref.IntRef intRef10 = new Ref.IntRef();
        float f3 = f2;
        long j3 = 0;
        double d3 = 0.0d;
        long j4 = 0;
        AudioTrack audioTrackBuildTrack = null;
        boolean z9 = false;
        boolean z10 = false;
        while (true) {
            try {
                if (synthEngine.running) {
                    Ref.IntRef intRef11 = intRef10;
                    Ref.IntRef intRef12 = intRef9;
                    try {
                        long songMs2 = synthEngine.seekReq;
                        if (songMs2 >= j3 || audioTrackBuildTrack == null) {
                            if (songMs2 >= j3) {
                                synthEngine.pristine = songMs2 == j3;
                                synthEngine.seekReq = -1L;
                            }
                            if (songMs2 < j3) {
                                songMs2 = (long) synthEngine.anchor.getSongMs();
                            }
                            synthEngine.releaseTrack(audioTrackBuildTrack);
                            audioTrackBuildTrack = buildTrack();
                            try {
                                synthEngine.track = audioTrackBuildTrack;
                                if (audioTrackBuildTrack != null) {
                                    f = synthEngine.speed;
                                    NativeSynth.INSTANCE.setSpeed(f);
                                    synchronized (synthEngine.synthLock) {
                                        try {
                                            NativeSynth.INSTANCE.seek(songMs2);
                                            Unit unit = Unit.INSTANCE;
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                z = false;
                                            }
                                        } catch (Throwable th2) {
                                            z = false;
                                            try {
                                                throw th2;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                audioTrackBuildTrack = audioTrackBuildTrack;
                                                audioTrack = null;
                                                synthEngine.running = z;
                                                synthEngine.releaseTrack(audioTrackBuildTrack);
                                                synthEngine.track = audioTrack;
                                                throw th;
                                            }
                                        }
                                    }
                                    arrayList4.clear();
                                    double d4 = songMs2;
                                    arrayList4.add(new Seg(0L, d4, f));
                                    sArr = sArr;
                                    try {
                                        longRef5.element = 0L;
                                        try {
                                            booleanRef9.element = false;
                                            booleanRef10.element = false;
                                            intRef7.element = 0;
                                            booleanRef11.element = false;
                                            SpectrumAnalyzer.INSTANCE.reset();
                                            longRef6.element = 0L;
                                            intRef8.element = 0;
                                            intRef12.element = 0;
                                            intRef = intRef11;
                                            intRef.element = 0;
                                            synthEngine = this;
                                            synthEngine.anchor = new Anchor(d4, System.nanoTime(), false, f, false);
                                            d = d4;
                                            audioTrackBuildTrack = audioTrackBuildTrack;
                                            z2 = false;
                                            z3 = false;
                                            jNanoTime = 0;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            synthEngine = this;
                                            z = false;
                                            audioTrackBuildTrack = audioTrackBuildTrack;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        z = false;
                                        synthEngine = this;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                z = false;
                            }
                            audioTrack = null;
                            synthEngine.running = z;
                            synthEngine.releaseTrack(audioTrackBuildTrack);
                            synthEngine.track = audioTrack;
                            throw th;
                        }
                        f = f3;
                        z2 = z9;
                        intRef = intRef11;
                        short[] sArr3 = sArr;
                        audioTrackBuildTrack = audioTrackBuildTrack;
                        double d5 = d3;
                        sArr = sArr3;
                        z3 = z10;
                        jNanoTime = j4;
                        d = d5;
                        try {
                            if (!synthEngine.wantPlay) {
                                try {
                                    if ((synthEngine.sfxMixer.hasPending() && (!booleanRef9.element || !booleanRef10.element)) || booleanRef11.element) {
                                        if (booleanRef11.element) {
                                            z7 = z2;
                                        } else {
                                            booleanRef11.element = true;
                                            arrayList4.add(new Seg(longRef5.element, synthEngine.anchor.getSongMs(), 0.0f));
                                            z7 = true;
                                        }
                                        if (audioTrackBuildTrack.getPlayState() != 3) {
                                            try {
                                                audioTrackBuildTrack.play();
                                                jNanoTime = System.nanoTime();
                                            } catch (IllegalStateException unused) {
                                                z = false;
                                                audioTrackBuildTrack = audioTrackBuildTrack;
                                                synthEngine.running = z;
                                                synthEngine.releaseTrack(audioTrackBuildTrack);
                                                synthEngine.track = null;
                                                return;
                                            }
                                        }
                                        if (synthEngine.sfxMixer.hasPending()) {
                                            intRef5 = intRef;
                                            booleanRef8 = booleanRef11;
                                            intRef6 = intRef7;
                                            loop$pump(booleanRef9, this, longRef6, intRef8, sArr, sArr2, 512, booleanRef10, intRef6, booleanRef8, longRef5, audioTrackBuildTrack, false);
                                        } else {
                                            try {
                                                if (!booleanRef9.element || booleanRef10.element) {
                                                    Ref.IntRef intRef13 = intRef;
                                                    if ((((long) audioTrackBuildTrack.getPlaybackHeadPosition()) & InternalZipConstants.ZIP_64_SIZE_LIMIT) >= longRef5.element) {
                                                        audioTrackBuildTrack.pause();
                                                        z8 = false;
                                                        try {
                                                            booleanRef11.element = false;
                                                        } catch (Throwable th7) {
                                                            th = th7;
                                                            z = z8;
                                                            audioTrackBuildTrack = audioTrackBuildTrack;
                                                            audioTrack = null;
                                                            synthEngine.running = z;
                                                            synthEngine.releaseTrack(audioTrackBuildTrack);
                                                            synthEngine.track = audioTrack;
                                                            throw th;
                                                        }
                                                    }
                                                    booleanRef8 = booleanRef11;
                                                    intRef6 = intRef7;
                                                    intRef5 = intRef13;
                                                } else {
                                                    intRef5 = intRef;
                                                    booleanRef8 = booleanRef11;
                                                    intRef6 = intRef7;
                                                    loop$pump(booleanRef9, this, longRef6, intRef8, sArr, sArr2, 512, booleanRef10, intRef6, booleanRef8, longRef5, audioTrackBuildTrack, false);
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                z8 = false;
                                            }
                                        }
                                        z2 = z7;
                                    } else {
                                        f = f;
                                        intRef5 = intRef;
                                        intRef8 = intRef8;
                                        longRef6 = longRef6;
                                        booleanRef8 = booleanRef11;
                                        intRef6 = intRef7;
                                        booleanRef10 = booleanRef10;
                                        booleanRef9 = booleanRef9;
                                        longRef5 = longRef5;
                                        arrayList4 = arrayList4;
                                        intRef12 = intRef12;
                                        if (audioTrackBuildTrack.getPlayState() == 3) {
                                            audioTrackBuildTrack.pause();
                                        }
                                    }
                                    SpectrumAnalyzer.INSTANCE.idle();
                                    try {
                                        Thread.sleep(8L);
                                    } catch (InterruptedException unused2) {
                                        if (!synthEngine.running) {
                                            z = false;
                                            audioTrackBuildTrack = audioTrackBuildTrack;
                                            synthEngine.running = z;
                                            synthEngine.releaseTrack(audioTrackBuildTrack);
                                            synthEngine.track = null;
                                            return;
                                        }
                                    }
                                    intRef9 = intRef12;
                                    intRef8 = intRef8;
                                    longRef6 = longRef6;
                                    booleanRef11 = booleanRef8;
                                    intRef7 = intRef6;
                                    longRef5 = longRef5;
                                    f3 = f;
                                    intRef10 = intRef5;
                                    booleanRef10 = booleanRef10;
                                    booleanRef9 = booleanRef9;
                                    arrayList4 = arrayList4;
                                    long j5 = jNanoTime;
                                    z9 = z2;
                                    z10 = z3;
                                    d3 = d;
                                    j4 = j5;
                                    j3 = 0;
                                } catch (Throwable th9) {
                                    th = th9;
                                    audioTrackBuildTrack = audioTrackBuildTrack;
                                    audioTrack = null;
                                    z = false;
                                    synthEngine.running = z;
                                    synthEngine.releaseTrack(audioTrackBuildTrack);
                                    synthEngine.track = audioTrack;
                                    throw th;
                                }
                            } else {
                                float f4 = f;
                                Ref.IntRef intRef14 = intRef;
                                Ref.IntRef intRef15 = intRef8;
                                Ref.LongRef longRef7 = longRef6;
                                Ref.BooleanRef booleanRef12 = booleanRef11;
                                Ref.IntRef intRef16 = intRef7;
                                Ref.BooleanRef booleanRef13 = booleanRef10;
                                Ref.BooleanRef booleanRef14 = booleanRef9;
                                Ref.LongRef longRef8 = longRef5;
                                ArrayList arrayList5 = arrayList4;
                                if (z2) {
                                    booleanRef3 = booleanRef14;
                                    try {
                                        try {
                                            if (booleanRef3.element) {
                                                booleanRef2 = booleanRef13;
                                                if (!booleanRef2.element) {
                                                    intRef16 = intRef16;
                                                    c = 1024;
                                                    i = (1024 - intRef16.element) / 2;
                                                }
                                                float f5 = synthEngine.speed;
                                                NativeSynth.INSTANCE.setSpeed(f5);
                                                arrayList = arrayList5;
                                                arrayList.add(new Seg(longRef8.element + ((long) i), synthEngine.anchor.getSongMs(), f5));
                                                booleanRef = booleanRef12;
                                                z4 = false;
                                                booleanRef.element = false;
                                                z5 = false;
                                                f4 = f5;
                                                longRef = longRef8;
                                            } else {
                                                booleanRef2 = booleanRef13;
                                            }
                                            booleanRef.element = false;
                                            z5 = false;
                                            f4 = f5;
                                            longRef = longRef8;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            z = z4;
                                            audioTrackBuildTrack = audioTrackBuildTrack;
                                            audioTrack = null;
                                            synthEngine.running = z;
                                            synthEngine.releaseTrack(audioTrackBuildTrack);
                                            synthEngine.track = audioTrack;
                                            throw th;
                                        }
                                        c = 1024;
                                        i = 0;
                                        float f6 = synthEngine.speed;
                                        NativeSynth.INSTANCE.setSpeed(f6);
                                        arrayList = arrayList5;
                                        arrayList.add(new Seg(longRef8.element + ((long) i), synthEngine.anchor.getSongMs(), f6));
                                        booleanRef = booleanRef12;
                                        z4 = false;
                                    } catch (Throwable th11) {
                                        th = th11;
                                        z4 = false;
                                    }
                                } else {
                                    booleanRef = booleanRef12;
                                    intRef16 = intRef16;
                                    longRef = longRef8;
                                    booleanRef2 = booleanRef13;
                                    booleanRef3 = booleanRef14;
                                    arrayList = arrayList5;
                                    z4 = false;
                                    c = 1024;
                                    z5 = z2;
                                }
                                if (audioTrackBuildTrack.getPlayState() != 3) {
                                    long j6 = 0;
                                    try {
                                        try {
                                            if (longRef.element == 0) {
                                                ?? r3 = z4;
                                                while (true) {
                                                    if (r3 < 4 && synthEngine.running && synthEngine.wantPlay && synthEngine.seekReq < j6) {
                                                        z6 = true;
                                                        ?? r28 = r3;
                                                        arrayList2 = arrayList;
                                                        longRef2 = longRef;
                                                        booleanRef4 = booleanRef;
                                                        char c2 = c;
                                                        intRef2 = intRef16;
                                                        booleanRef5 = booleanRef2;
                                                        booleanRef6 = booleanRef3;
                                                        if (!loop$pump(booleanRef3, this, longRef7, intRef15, sArr, sArr2, 512, booleanRef2, intRef16, booleanRef4, longRef2, audioTrackBuildTrack, true)) {
                                                            break;
                                                        }
                                                        booleanRef = booleanRef4;
                                                        c = c2;
                                                        longRef = longRef2;
                                                        intRef16 = intRef2;
                                                        booleanRef2 = booleanRef5;
                                                        arrayList = arrayList2;
                                                        booleanRef3 = booleanRef6;
                                                        j6 = 0;
                                                        r3 = (r28 == true ? 1 : 0) + 1;
                                                    } else {
                                                        arrayList2 = arrayList;
                                                        longRef2 = longRef;
                                                        booleanRef4 = booleanRef;
                                                        intRef2 = intRef16;
                                                        booleanRef5 = booleanRef2;
                                                        booleanRef6 = booleanRef3;
                                                        z6 = true;
                                                        break;
                                                    }
                                                }
                                                if (synthEngine.running && synthEngine.wantPlay) {
                                                    j2 = 0;
                                                    if (synthEngine.seekReq >= 0) {
                                                    }
                                                } else {
                                                    j2 = 0;
                                                }
                                                intRef9 = intRef12;
                                                j3 = j2;
                                                intRef8 = intRef15;
                                                longRef6 = longRef7;
                                                booleanRef11 = booleanRef4;
                                                longRef5 = longRef2;
                                                intRef7 = intRef2;
                                                booleanRef10 = booleanRef5;
                                                f3 = f4;
                                                intRef10 = intRef14;
                                                arrayList4 = arrayList2;
                                                booleanRef9 = booleanRef6;
                                                long j7 = jNanoTime;
                                                z9 = z5;
                                                z10 = z3;
                                                d3 = d;
                                                j4 = j7;
                                            } else {
                                                arrayList2 = arrayList;
                                                longRef2 = longRef;
                                                booleanRef4 = booleanRef;
                                                intRef2 = intRef16;
                                                booleanRef5 = booleanRef2;
                                                booleanRef6 = booleanRef3;
                                                z6 = true;
                                            }
                                            intRef3.element = 0;
                                            intRef4 = intRef14;
                                            intRef4.element = 0;
                                            intRef12.element = loop$underruns(audioTrackBuildTrack);
                                            d = songMs;
                                        } catch (IllegalStateException unused3) {
                                            audioTrackBuildTrack = audioTrackBuildTrack;
                                            synthEngine.running = z;
                                            synthEngine.releaseTrack(audioTrackBuildTrack);
                                            synthEngine.track = null;
                                            return;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        audioTrackBuildTrack = audioTrackBuildTrack;
                                        audioTrack = null;
                                        synthEngine.running = z;
                                        synthEngine.releaseTrack(audioTrackBuildTrack);
                                        synthEngine.track = audioTrack;
                                        throw th;
                                    }
                                    audioTrackBuildTrack.play();
                                    jNanoTime2 = System.nanoTime();
                                    Anchor anchor = synthEngine.anchor;
                                    synthEngine.anchor = new Anchor(anchor.getSongMs(), jNanoTime2, false, anchor.getSpeed(), false);
                                    songMs = anchor.getSongMs();
                                    longRef3 = longRef7;
                                    longRef3.element = 0L;
                                    intRef3 = intRef15;
                                    z = false;
                                } else {
                                    arrayList2 = arrayList;
                                    longRef2 = longRef;
                                    booleanRef4 = booleanRef;
                                    intRef2 = intRef16;
                                    booleanRef5 = booleanRef2;
                                    booleanRef6 = booleanRef3;
                                    intRef3 = intRef15;
                                    longRef3 = longRef7;
                                    z6 = true;
                                    intRef4 = intRef14;
                                    jNanoTime2 = jNanoTime;
                                }
                                float f7 = synthEngine.speed;
                                if (f7 == f4) {
                                    longRef4 = longRef2;
                                    arrayList3 = arrayList2;
                                    booleanRef7 = booleanRef6;
                                } else {
                                    booleanRef7 = booleanRef6;
                                    if (booleanRef7.element) {
                                        longRef4 = longRef2;
                                        arrayList3 = arrayList2;
                                    } else {
                                        longRef4 = longRef2;
                                        arrayList3 = arrayList2;
                                        arrayList3.add(new Seg(longRef4.element, loop$songMsAt(synthEngine, arrayList3, longRef4.element), f7));
                                        NativeSynth.INSTANCE.setSpeed(f7);
                                        f4 = f7;
                                    }
                                }
                                Ref.LongRef longRef9 = longRef4;
                                Ref.BooleanRef booleanRef15 = booleanRef7;
                                Ref.IntRef intRef17 = intRef4;
                                long j8 = jNanoTime2;
                                ArrayList arrayList6 = arrayList3;
                                Ref.IntRef intRef18 = intRef3;
                                Ref.LongRef longRef10 = longRef3;
                                loop$pump(booleanRef7, this, longRef3, intRef3, sArr, sArr2, 512, booleanRef5, intRef2, booleanRef4, longRef9, audioTrackBuildTrack, true);
                                if (synthEngine.running && synthEngine.wantPlay && synthEngine.seekReq < 0) {
                                    loop$checkLoad(intRef18, longRef10, 512, this, intRef12, intRef17, audioTrackBuildTrack);
                                    long jMin = Math.min(synthEngine.presentedFrames(audioTrackBuildTrack, j8), longRef9.element);
                                    double dLoop$songMsAt = loop$songMsAt(synthEngine, arrayList6, jMin);
                                    SpectrumAnalyzer.INSTANCE.sync(jMin);
                                    long jNanoTime3 = System.nanoTime();
                                    Anchor anchor2 = synthEngine.anchor;
                                    boolean z11 = dLoop$songMsAt > d + 0.01d ? z6 : false;
                                    if (anchor2.getPrimed() && anchor2.getMoving() && z11) {
                                        j = j8;
                                        double songMs3 = anchor2.getSongMs() + (RangesKt.coerceIn((jNanoTime3 - anchor2.getNanos()) / 1000000.0d, 0.0d, MAX_EXTRAPOLATE_MS) * ((double) anchor2.getSpeed()));
                                        double d6 = dLoop$songMsAt - songMs3;
                                        if (Math.abs(d6) < 30.0d) {
                                            d2 = songMs3 + (d6 * 0.25d);
                                        }
                                        synthEngine.anchor = new Anchor(d2, jNanoTime3, true, loop$segAt(arrayList6, jMin).getSpeed(), z11);
                                        if (!z3 || synthEngine.durationMs <= 0 || d2 < synthEngine.durationMs + 300.0d) {
                                            longRef5 = longRef9;
                                            arrayList4 = arrayList6;
                                            booleanRef9 = booleanRef15;
                                            intRef10 = intRef17;
                                            booleanRef11 = booleanRef4;
                                            intRef7 = intRef2;
                                            booleanRef10 = booleanRef5;
                                            j4 = j;
                                            intRef9 = intRef12;
                                            j3 = 0;
                                            z9 = z5;
                                            z10 = z3;
                                            d3 = dLoop$songMsAt;
                                            intRef8 = intRef18;
                                            longRef6 = longRef10;
                                            f3 = f4;
                                        } else {
                                            synthEngine.wantPlay = false;
                                            try {
                                                Function0<Unit> function0 = synthEngine.onEnded;
                                                if (function0 != null) {
                                                    function0.invoke();
                                                }
                                            } catch (Exception unused4) {
                                            }
                                            longRef5 = longRef9;
                                            arrayList4 = arrayList6;
                                            booleanRef9 = booleanRef15;
                                            intRef10 = intRef17;
                                            booleanRef11 = booleanRef4;
                                            intRef7 = intRef2;
                                            booleanRef10 = booleanRef5;
                                            j4 = j;
                                            intRef9 = intRef12;
                                            d3 = dLoop$songMsAt;
                                            intRef8 = intRef18;
                                            j3 = 0;
                                            z10 = z6;
                                            longRef6 = longRef10;
                                            f3 = f4;
                                            z9 = z5;
                                        }
                                    } else {
                                        j = j8;
                                    }
                                    d2 = dLoop$songMsAt;
                                    synthEngine.anchor = new Anchor(d2, jNanoTime3, true, loop$segAt(arrayList6, jMin).getSpeed(), z11);
                                    if (z3) {
                                    }
                                    longRef5 = longRef9;
                                    arrayList4 = arrayList6;
                                    booleanRef9 = booleanRef15;
                                    intRef10 = intRef17;
                                    booleanRef11 = booleanRef4;
                                    intRef7 = intRef2;
                                    booleanRef10 = booleanRef5;
                                    j4 = j;
                                    intRef9 = intRef12;
                                    j3 = 0;
                                    z9 = z5;
                                    z10 = z3;
                                    d3 = dLoop$songMsAt;
                                    intRef8 = intRef18;
                                    longRef6 = longRef10;
                                    f3 = f4;
                                } else {
                                    longRef5 = longRef9;
                                    arrayList4 = arrayList6;
                                    intRef8 = intRef18;
                                    booleanRef9 = booleanRef15;
                                    intRef10 = intRef17;
                                    booleanRef11 = booleanRef4;
                                    intRef7 = intRef2;
                                    booleanRef10 = booleanRef5;
                                    longRef6 = longRef10;
                                    f3 = f4;
                                    intRef9 = intRef12;
                                    j3 = 0;
                                    z9 = z5;
                                    z10 = z3;
                                    d3 = d;
                                    j4 = j8;
                                }
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            z = false;
                        }
                    } catch (Throwable th14) {
                        th = th14;
                    }
                    synthEngine.running = z;
                    synthEngine.releaseTrack(audioTrackBuildTrack);
                    synthEngine.track = audioTrack;
                    throw th;
                }
                z = false;
                synthEngine.running = z;
                synthEngine.releaseTrack(audioTrackBuildTrack);
                synthEngine.track = null;
                return;
            } catch (Throwable th15) {
                th = th15;
            }
        }
    }

    private static final int loop$underruns(AudioTrack audioTrack) {
        try {
            return audioTrack.getUnderrunCount();
        } catch (Throwable unused) {
            return 0;
        }
    }

    private static final Seg loop$segAt(ArrayList<Seg> arrayList, long j) {
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (arrayList.get(size).getStartFrame() <= j) {
                    Seg seg = arrayList.get(size);
                    Intrinsics.checkNotNullExpressionValue(seg, "get(...)");
                    return seg;
                }
                if (i >= 0) {
                    size = i;
                }
            }
        }
        Seg seg2 = arrayList.get(0);
        Intrinsics.checkNotNullExpressionValue(seg2, "get(...)");
        return seg2;
    }

    private static final double loop$songMsAt(SynthEngine synthEngine, ArrayList<Seg> arrayList, long j) {
        Seg segLoop$segAt = loop$segAt(arrayList, j);
        return segLoop$segAt.getStartMs() + ((((j - segLoop$segAt.getStartFrame()) * 1000.0d) / ((double) synthEngine.trackRate)) * ((double) segLoop$segAt.getSpeed()));
    }

    private static final boolean loop$pump(Ref.BooleanRef booleanRef, SynthEngine synthEngine, Ref.LongRef longRef, Ref.IntRef intRef, short[] sArr, short[] sArr2, int i, Ref.BooleanRef booleanRef2, Ref.IntRef intRef2, Ref.BooleanRef booleanRef3, Ref.LongRef longRef2, AudioTrack audioTrack, boolean z) {
        boolean z2;
        int iWrite;
        if (!booleanRef.element) {
            if (z) {
                long jNanoTime = System.nanoTime();
                synchronized (synthEngine.synthLock) {
                    NativeSynth.INSTANCE.render(sArr, i);
                    Unit unit = Unit.INSTANCE;
                }
                longRef.element += System.nanoTime() - jNanoTime;
                intRef.element++;
                synthEngine.pristine = false;
            } else {
                ArraysKt.fill$default(sArr, (short) 0, 0, 0, 6, (Object) null);
            }
            synthEngine.sfxMixer.mixInto(sArr, sArr2, i, synthEngine.trackRate, z);
            booleanRef.element = true;
            booleanRef2.element = z;
            intRef2.element = 0;
        }
        while (intRef2.element < sArr2.length && synthEngine.running && synthEngine.seekReq < 0 && (synthEngine.wantPlay || (booleanRef3.element && !booleanRef2.element))) {
            try {
                z2 = false;
                try {
                    iWrite = audioTrack.write(sArr2, intRef2.element, sArr2.length - intRef2.element, 0);
                } catch (Exception unused) {
                    iWrite = -1;
                }
            } catch (Exception unused2) {
                z2 = false;
            }
            if (iWrite < 0) {
                synthEngine.wantPlay = z2;
                return z2;
            }
            if (iWrite == 0) {
                try {
                    Thread.sleep(2L);
                } catch (InterruptedException unused3) {
                    if (!synthEngine.running) {
                        return z2;
                    }
                }
            } else {
                intRef2.element += iWrite;
                longRef2.element += ((long) iWrite) / 2;
            }
        }
        boolean z3 = intRef2.element >= sArr2.length;
        if (z3) {
            boolean z4 = booleanRef2.element;
            booleanRef.element = false;
            booleanRef2.element = false;
            intRef2.element = 0;
            if (z4) {
                SpectrumAnalyzer.INSTANCE.push(longRef2.element, sArr, i, synthEngine.trackRate);
            }
        }
        return z3;
    }

    private static final void loop$checkLoad(Ref.IntRef intRef, Ref.LongRef longRef, int i, SynthEngine synthEngine, Ref.IntRef intRef2, Ref.IntRef intRef3, AudioTrack audioTrack) {
        if (intRef.element < LOAD_WINDOW_BLOCKS) {
            return;
        }
        double d = (longRef.element / 1000000.0d) / ((double) intRef.element);
        double d2 = (((double) i) * 1000.0d) / ((double) synthEngine.trackRate);
        int iLoop$underruns = loop$underruns(audioTrack);
        int i2 = iLoop$underruns - intRef2.element;
        intRef2.element = iLoop$underruns;
        longRef.element = 0L;
        intRef.element = 0;
        if (d > d2 * LOAD_LIMIT) {
            intRef3.element++;
        } else {
            intRef3.element = 0;
        }
        if ((i2 > 0 || intRef3.element >= 2) && !synthEngine.droppedByAuto) {
            try {
                if (NativeSynth.INSTANCE.isHighQuality()) {
                    synthEngine.droppedByAuto = true;
                    synthEngine.autoDrops++;
                    intRef3.element = 0;
                    NativeSynth.INSTANCE.setHighQuality(false);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final synchronized void release() {
        this.wantPlay = false;
        this.running = false;
        Thread thread = this.thread;
        if (thread != null) {
            thread.interrupt();
        }
        if (thread != null && thread != Thread.currentThread()) {
            try {
                thread.join(1000L);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        releaseTrack(this.track);
        this.track = null;
        this.thread = null;
        this.sfxMixer.clear();
        NativeSynth.INSTANCE.release();
    }
}
