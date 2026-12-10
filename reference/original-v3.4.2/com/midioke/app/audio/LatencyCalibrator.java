package com.midioke.app.audio;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.media.AudioTrack;
import androidx.media3.common.C1949C;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.AacUtil;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: LatencyCalibrator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\b\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\u0015J\u0016\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0015J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\rH\u0002J\u0017\u0010!\u001a\u0004\u0018\u00010\r2\u0006\u0010\"\u001a\u00020\rH\u0003¢\u0006\u0002\u0010#R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m440d2 = {"Lcom/midioke/app/audio/LatencyCalibrator;", "", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "am", "Landroid/media/AudioManager;", "rank", "", LinkHeader.Parameters.Type, "output", "Landroid/media/AudioDeviceInfo;", "keyOf", "", "d", "headphoneLike", "", "defaultMs", "latencyMs", "needsMeasuring", "resolve", "sampleRate", "micGranted", "chirpAt", "", CmcdData.Factory.OBJECT_TYPE_INIT_SEGMENT, "rate", "len", "run", "sr", "(I)Ljava/lang/Integer;", "Companion", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class LatencyCalibrator {
    private static final int CHIRP_MS = 30;

    /* JADX INFO: renamed from: F0 */
    private static final double f397F0 = 1500.0d;

    /* JADX INFO: renamed from: F1 */
    private static final double f398F1 = 6000.0d;
    private static final int GAP_MS = 700;
    private static final int LEAD_MS = 200;
    private static final int TAIL_MS = 800;
    private final AudioManager am;
    private final SharedPreferences prefs;
    public static final int $stable = 8;

    private final int defaultMs(int type) {
        if (type != 8) {
            return (type == 26 || type == 27) ? 150 : 0;
        }
        return 200;
    }

    private final boolean headphoneLike(int type) {
        return type == 3 || type == 4 || type == 22;
    }

    private final int rank(int type) {
        if (type == 1) {
            return 0;
        }
        if (type == 2) {
            return 1;
        }
        if (type == 3 || type == 4 || type == 22) {
            return 5;
        }
        if (type != 26 && type != 27) {
            switch (type) {
                case 8:
                    break;
                case 9:
                case 10:
                    return 3;
                case 11:
                case 12:
                    return 4;
                default:
                    return 2;
            }
        }
        return 6;
    }

    public LatencyCalibrator(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.prefs = ctx.getSharedPreferences("midioke_latency", 0);
        Object systemService = ctx.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.am = (AudioManager) systemService;
    }

    private final AudioDeviceInfo output() {
        Object obj;
        AudioDeviceInfo[] devices = this.am.getDevices(2);
        Intrinsics.checkNotNullExpressionValue(devices, "getDevices(...)");
        ArrayList arrayList = new ArrayList();
        for (AudioDeviceInfo audioDeviceInfo : devices) {
            if (rank(audioDeviceInfo.getType()) > 0) {
                arrayList.add(audioDeviceInfo);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iRank = rank(((AudioDeviceInfo) next).getType());
                do {
                    Object next2 = it.next();
                    int iRank2 = rank(((AudioDeviceInfo) next2).getType());
                    if (iRank < iRank2) {
                        next = next2;
                        iRank = iRank2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        return (AudioDeviceInfo) obj;
    }

    private final String keyOf(AudioDeviceInfo d) {
        if (d == null) {
            return "speaker";
        }
        return d.getType() + ":" + ((Object) d.getProductName());
    }

    public final int latencyMs() {
        AudioDeviceInfo audioDeviceInfoOutput = output();
        int i = this.prefs.getInt("ms:" + keyOf(audioDeviceInfoOutput), -1);
        if (i >= 0) {
            return i;
        }
        return defaultMs(audioDeviceInfoOutput != null ? audioDeviceInfoOutput.getType() : -1);
    }

    public final boolean needsMeasuring() {
        AudioDeviceInfo audioDeviceInfoOutput = output();
        if (audioDeviceInfoOutput != null && headphoneLike(audioDeviceInfoOutput.getType())) {
            return false;
        }
        String strKeyOf = keyOf(audioDeviceInfoOutput);
        return this.prefs.getInt(new StringBuilder("ms:").append(strKeyOf).toString(), -1) < 0 && this.prefs.getInt(new StringBuilder("fail:").append(strKeyOf).toString(), 0) < 2;
    }

    public final synchronized int resolve(int sampleRate, boolean micGranted) {
        Integer numRun;
        if (micGranted) {
            if (needsMeasuring()) {
                String strKeyOf = keyOf(output());
                try {
                    numRun = run(sampleRate);
                } catch (Throwable unused) {
                    numRun = null;
                }
                if (numRun != null) {
                    this.prefs.edit().putInt("ms:" + strKeyOf, numRun.intValue()).apply();
                } else {
                    this.prefs.edit().putInt("fail:" + strKeyOf, this.prefs.getInt("fail:" + strKeyOf, 0) + 1).apply();
                }
            }
        }
        return latencyMs();
    }

    private final double chirpAt(int i, int rate, int len) {
        double d = i;
        double d2 = rate;
        double d3 = d / d2;
        return Math.sin(((f397F0 * d3) + ((4500.0d / (((double) len) / d2)) * 0.5d * d3 * d3)) * 6.283185307179586d) * (0.5d - (Math.cos((d * 6.283185307179586d) / ((double) RangesKt.coerceAtLeast(len - 1, 1))) * 0.5d));
    }

    /* JADX WARN: Code duplicated, block: B:286:0x051c  */
    /* JADX WARN: Code duplicated, block: B:332:0x0512 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0528 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0532 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x053c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:429:? A[SYNTHETIC] */
    private final Integer run(int sr) throws Throwable {
        final AtomicBoolean atomicBoolean;
        Thread thread;
        AudioTrack audioTrack;
        boolean z;
        Thread thread2;
        int i;
        int i2;
        int i3;
        double dAbs;
        double d;
        int i4;
        int i5 = sr;
        int i6 = (i5 * 200) / 1000;
        int i7 = (i5 * GAP_MS) / 1000;
        int i8 = (i5 * 30) / 1000;
        int i9 = (2 * i7) + i6 + i8 + ((i5 * TAIL_MS) / 1000);
        short[] sArr = new short[i9];
        for (int i10 = 0; i10 < 3; i10++) {
            int i11 = (i10 * i7) + i6;
            for (int i12 = 0; i12 < i8; i12++) {
                sArr[i11 + i12] = (short) (chirpAt(i12, i5, i8) * 0.85d * 32767.0d);
            }
        }
        int i13 = i9 + (i5 / 2);
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        AudioRecord audioRecord = null;
        try {
            int minBufferSize = AudioRecord.getMinBufferSize(i5, 16, 2);
            if (minBufferSize <= 0) {
                atomicBoolean2.set(true);
                return null;
            }
            atomicBoolean = atomicBoolean2;
            try {
                final AudioRecord audioRecord2 = new AudioRecord(1, sr, 16, 2, Math.max(minBufferSize * 2, 16384));
                try {
                    if (audioRecord2.getState() != 1) {
                        atomicBoolean.set(true);
                        try {
                            audioRecord2.stop();
                            Unit unit = Unit.INSTANCE;
                        } catch (Exception unused) {
                            Unit unit2 = Unit.INSTANCE;
                        }
                        try {
                            audioRecord2.release();
                            Unit unit3 = Unit.INSTANCE;
                        } catch (Exception unused2) {
                            Unit unit4 = Unit.INSTANCE;
                        }
                        return null;
                    }
                    AudioTrack audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).setAudioFormat(new AudioFormat.Builder().setEncoding(2).setSampleRate(i5).setChannelMask(4).build()).setBufferSizeInBytes(i9 * 2).setTransferMode(0).build();
                    Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
                    try {
                        audioTrackBuild.write(sArr, 0, i9);
                        final int i14 = i13;
                        final short[] sArr2 = new short[i14];
                        final AtomicInteger atomicInteger = new AtomicInteger(0);
                        audioRecord2.startRecording();
                        Thread thread3 = new Thread(new Runnable() { // from class: com.midioke.app.audio.LatencyCalibrator$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                LatencyCalibrator.run$lambda$2(atomicBoolean, atomicInteger, i14, audioRecord2, sArr2);
                            }
                        });
                        thread3.start();
                        for (int i15 = 0; atomicInteger.get() < i5 / 10 && i15 < 1500; i15 += 10) {
                            try {
                                Thread.sleep(10L);
                            } catch (Throwable th) {
                                th = th;
                                audioTrack = audioTrackBuild;
                                thread = thread3;
                            }
                        }
                        if (atomicInteger.get() < i5 / 10) {
                            atomicBoolean.set(true);
                            try {
                                audioRecord2.stop();
                                Unit unit5 = Unit.INSTANCE;
                            } catch (Exception unused3) {
                                Unit unit6 = Unit.INSTANCE;
                            }
                            try {
                                thread3.join(300L);
                                Unit unit7 = Unit.INSTANCE;
                            } catch (Exception unused4) {
                                Unit unit8 = Unit.INSTANCE;
                            }
                            try {
                                audioRecord2.release();
                                Unit unit9 = Unit.INSTANCE;
                            } catch (Exception unused5) {
                                Unit unit10 = Unit.INSTANCE;
                            }
                            try {
                                audioTrackBuild.stop();
                                Unit unit11 = Unit.INSTANCE;
                            } catch (Exception unused6) {
                                Unit unit12 = Unit.INSTANCE;
                            }
                            try {
                                audioTrackBuild.release();
                                Unit unit13 = Unit.INSTANCE;
                            } catch (Exception unused7) {
                                Unit unit14 = Unit.INSTANCE;
                            }
                            return null;
                        }
                        int i16 = atomicInteger.get();
                        audioTrackBuild.play();
                        AudioTimestamp audioTimestamp = new AudioTimestamp();
                        AudioTimestamp audioTimestamp2 = new AudioTimestamp();
                        long j = i5;
                        long jNanoTime = System.nanoTime() + ((((((long) i9) * 1000) / j) + 900) * 1000000);
                        boolean z2 = false;
                        boolean z3 = false;
                        long j2 = 0;
                        long j3 = 0;
                        long j4 = 0;
                        long j5 = 0;
                        while (System.nanoTime() < jNanoTime && atomicInteger.get() < i14) {
                            Thread.sleep(25L);
                            if (audioTrackBuild.getTimestamp(audioTimestamp)) {
                                i14 = i14;
                                j = j;
                                if (audioTimestamp.framePosition > i5 / 20) {
                                    j2 = audioTimestamp.framePosition;
                                    j3 = audioTimestamp.nanoTime;
                                    i4 = 0;
                                    z2 = true;
                                }
                                if (audioRecord2.getTimestamp(audioTimestamp2, i4) != 0 && audioTimestamp2.framePosition > 0) {
                                    j4 = audioTimestamp2.framePosition;
                                    j5 = audioTimestamp2.nanoTime;
                                    z3 = true;
                                }
                            } else {
                                i14 = i14;
                                j = j;
                            }
                            i4 = 0;
                            if (audioRecord2.getTimestamp(audioTimestamp2, i4) != 0) {
                            }
                        }
                        long j6 = j;
                        if (z2 && z3) {
                            atomicBoolean.set(true);
                            try {
                                audioRecord2.stop();
                            } catch (Exception unused8) {
                            }
                            try {
                                thread3.join(500L);
                                Unit unit15 = Unit.INSTANCE;
                            } catch (InterruptedException unused9) {
                                Unit unit16 = Unit.INSTANCE;
                            }
                            int iMax = Math.max(1, i5 / AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND);
                            int i17 = atomicInteger.get() / iMax;
                            float[] fArr = new float[i17];
                            for (int i18 = 0; i18 < i17; i18++) {
                                float f = 0.0f;
                                for (int i19 = 0; i19 < iMax; i19++) {
                                    f += sArr2[(i18 * iMax) + i19];
                                }
                                fArr[i18] = (f / iMax) / 32768.0f;
                            }
                            int i20 = i5 / iMax;
                            int i21 = i8 / iMax;
                            if (i21 >= 16 && i17 >= i21 * 4) {
                                float[] fArr2 = new float[i21];
                                int i22 = 0;
                                while (i22 < i21) {
                                    audioTrack = audioTrackBuild;
                                    thread2 = thread3;
                                    try {
                                        fArr2[i22] = (float) chirpAt(i22, i20, i21);
                                        i22++;
                                        thread3 = thread2;
                                        audioTrackBuild = audioTrack;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        thread = thread2;
                                    }
                                }
                                audioTrack = audioTrackBuild;
                                thread2 = thread3;
                                double d2 = 0.0d;
                                for (int i23 = 0; i23 < i21; i23++) {
                                    float f2 = fArr2[i23];
                                    d2 += (double) (f2 * f2);
                                }
                                double[] dArr = new double[i17 + 1];
                                int i24 = 0;
                                while (i24 < i17) {
                                    int i25 = i24 + 1;
                                    double d3 = dArr[i24];
                                    float f3 = fArr[i24];
                                    dArr[i25] = d3 + ((double) (f3 * f3));
                                    i24 = i25;
                                    i21 = i21;
                                }
                                int i26 = i21;
                                ArrayList arrayList = new ArrayList();
                                int i27 = 0;
                                while (i27 < 3) {
                                    int i28 = i27 * i7;
                                    int i29 = i16 + i6 + i28;
                                    int iMax2 = Math.max(0, (i29 - (i5 / 10)) / iMax);
                                    int iMin = Math.min((i17 - i26) - 1, ((i29 + i7) - (i5 / 10)) / iMax);
                                    if (iMin > iMax2) {
                                        int i30 = -1;
                                        if (iMax2 <= iMin) {
                                            int i31 = -1;
                                            dAbs = 0.0d;
                                            d = 0.0d;
                                            int i32 = iMax2;
                                            i3 = 0;
                                            while (true) {
                                                i = i26;
                                                i2 = i17;
                                                float f4 = 0.0f;
                                                for (int i33 = 0; i33 < i; i33++) {
                                                    f4 += fArr2[i33] * fArr[i32 + i33];
                                                }
                                                double d4 = dArr[i32 + i] - dArr[i32];
                                                double dSqrt = d4 > 1.0E-9d ? ((double) f4) / Math.sqrt(d4 * d2) : 0.0d;
                                                dAbs += Math.abs(dSqrt);
                                                i3++;
                                                if (dSqrt > d) {
                                                    d = dSqrt;
                                                    i31 = i32;
                                                }
                                                if (i32 == iMin) {
                                                    break;
                                                }
                                                i32++;
                                                i17 = i2;
                                                i26 = i;
                                            }
                                            i30 = i31;
                                        } else {
                                            i = i26;
                                            i2 = i17;
                                            i3 = 0;
                                            dAbs = 0.0d;
                                            d = 0.0d;
                                        }
                                        double d5 = i3 > 0 ? dAbs / ((double) i3) : 1.0d;
                                        if (i30 >= 0 && d >= 0.25d && d >= d5 * 4.0d) {
                                            arrayList.add(Double.valueOf(((j5 + ((((((long) i30) * ((long) iMax)) - j4) * C1949C.NANOS_PER_SECOND) / j6)) - (j3 + (((((long) (i6 + i28)) - j2) * C1949C.NANOS_PER_SECOND) / j6))) / 1000000.0d));
                                        }
                                    } else {
                                        i = i26;
                                        i2 = i17;
                                    }
                                    i27++;
                                    i5 = sr;
                                    fArr = fArr;
                                    i17 = i2;
                                    i26 = i;
                                }
                                if (arrayList.size() < 2) {
                                    atomicBoolean.set(true);
                                    try {
                                        audioRecord2.stop();
                                        Unit unit17 = Unit.INSTANCE;
                                    } catch (Exception unused10) {
                                        Unit unit18 = Unit.INSTANCE;
                                    }
                                    try {
                                        thread2.join(300L);
                                        Unit unit19 = Unit.INSTANCE;
                                    } catch (Exception unused11) {
                                        Unit unit20 = Unit.INSTANCE;
                                    }
                                    try {
                                        audioRecord2.release();
                                        Unit unit21 = Unit.INSTANCE;
                                    } catch (Exception unused12) {
                                        Unit unit22 = Unit.INSTANCE;
                                    }
                                    try {
                                        audioTrack.stop();
                                        Unit unit23 = Unit.INSTANCE;
                                    } catch (Exception unused13) {
                                        Unit unit24 = Unit.INSTANCE;
                                    }
                                    try {
                                        audioTrack.release();
                                        Unit unit25 = Unit.INSTANCE;
                                    } catch (Exception unused14) {
                                        Unit unit26 = Unit.INSTANCE;
                                    }
                                    return null;
                                }
                                thread = thread2;
                                try {
                                    CollectionsKt.sort(arrayList);
                                    if (((Number) CollectionsKt.last((List) arrayList)).doubleValue() - ((Number) CollectionsKt.first((List) arrayList)).doubleValue() > 25.0d) {
                                        atomicBoolean.set(true);
                                        try {
                                            audioRecord2.stop();
                                            Unit unit27 = Unit.INSTANCE;
                                        } catch (Exception unused15) {
                                            Unit unit28 = Unit.INSTANCE;
                                        }
                                        try {
                                            thread.join(300L);
                                            Unit unit29 = Unit.INSTANCE;
                                        } catch (Exception unused16) {
                                            Unit unit30 = Unit.INSTANCE;
                                        }
                                        try {
                                            audioRecord2.release();
                                            Unit unit31 = Unit.INSTANCE;
                                        } catch (Exception unused17) {
                                            Unit unit32 = Unit.INSTANCE;
                                        }
                                        try {
                                            audioTrack.stop();
                                            Unit unit33 = Unit.INSTANCE;
                                        } catch (Exception unused18) {
                                            Unit unit34 = Unit.INSTANCE;
                                        }
                                        try {
                                            audioTrack.release();
                                            Unit unit35 = Unit.INSTANCE;
                                        } catch (Exception unused19) {
                                            Unit unit36 = Unit.INSTANCE;
                                        }
                                        return null;
                                    }
                                    Object obj = arrayList.get(arrayList.size() / 2);
                                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                                    double dDoubleValue = ((Number) obj).doubleValue();
                                    if (dDoubleValue >= -40.0d && dDoubleValue <= 900.0d) {
                                        Integer numValueOf = Integer.valueOf(Math.max(0, MathKt.roundToInt(dDoubleValue)));
                                        atomicBoolean.set(true);
                                        try {
                                            audioRecord2.stop();
                                            Unit unit37 = Unit.INSTANCE;
                                        } catch (Exception unused20) {
                                            Unit unit38 = Unit.INSTANCE;
                                        }
                                        try {
                                            thread.join(300L);
                                            Unit unit39 = Unit.INSTANCE;
                                        } catch (Exception unused21) {
                                            Unit unit40 = Unit.INSTANCE;
                                        }
                                        try {
                                            audioRecord2.release();
                                            Unit unit41 = Unit.INSTANCE;
                                        } catch (Exception unused22) {
                                            Unit unit42 = Unit.INSTANCE;
                                        }
                                        try {
                                            audioTrack.stop();
                                            Unit unit43 = Unit.INSTANCE;
                                        } catch (Exception unused23) {
                                            Unit unit44 = Unit.INSTANCE;
                                        }
                                        try {
                                            audioTrack.release();
                                            Unit unit45 = Unit.INSTANCE;
                                        } catch (Exception unused24) {
                                            Unit unit46 = Unit.INSTANCE;
                                        }
                                        return numValueOf;
                                    }
                                    atomicBoolean.set(true);
                                    try {
                                        audioRecord2.stop();
                                        Unit unit47 = Unit.INSTANCE;
                                    } catch (Exception unused25) {
                                        Unit unit48 = Unit.INSTANCE;
                                    }
                                    try {
                                        thread.join(300L);
                                        Unit unit49 = Unit.INSTANCE;
                                    } catch (Exception unused26) {
                                        Unit unit50 = Unit.INSTANCE;
                                    }
                                    try {
                                        audioRecord2.release();
                                        Unit unit51 = Unit.INSTANCE;
                                    } catch (Exception unused27) {
                                        Unit unit52 = Unit.INSTANCE;
                                    }
                                    try {
                                        audioTrack.stop();
                                        Unit unit53 = Unit.INSTANCE;
                                    } catch (Exception unused28) {
                                        Unit unit54 = Unit.INSTANCE;
                                    }
                                    try {
                                        audioTrack.release();
                                        Unit unit55 = Unit.INSTANCE;
                                    } catch (Exception unused29) {
                                        Unit unit56 = Unit.INSTANCE;
                                    }
                                    return null;
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                            }
                            atomicBoolean.set(true);
                            try {
                                audioRecord2.stop();
                                Unit unit57 = Unit.INSTANCE;
                            } catch (Exception unused30) {
                                Unit unit58 = Unit.INSTANCE;
                            }
                            try {
                                thread3.join(300L);
                                Unit unit59 = Unit.INSTANCE;
                            } catch (Exception unused31) {
                                Unit unit60 = Unit.INSTANCE;
                            }
                            try {
                                audioRecord2.release();
                                Unit unit61 = Unit.INSTANCE;
                            } catch (Exception unused32) {
                                Unit unit62 = Unit.INSTANCE;
                            }
                            try {
                                audioTrackBuild.stop();
                                Unit unit63 = Unit.INSTANCE;
                            } catch (Exception unused33) {
                                Unit unit64 = Unit.INSTANCE;
                            }
                            try {
                                audioTrackBuild.release();
                                Unit unit65 = Unit.INSTANCE;
                            } catch (Exception unused34) {
                                Unit unit66 = Unit.INSTANCE;
                            }
                            return null;
                        }
                        atomicBoolean.set(true);
                        try {
                            audioRecord2.stop();
                            Unit unit67 = Unit.INSTANCE;
                        } catch (Exception unused35) {
                            Unit unit68 = Unit.INSTANCE;
                        }
                        try {
                            thread3.join(300L);
                            Unit unit69 = Unit.INSTANCE;
                        } catch (Exception unused36) {
                            Unit unit70 = Unit.INSTANCE;
                        }
                        try {
                            audioRecord2.release();
                            Unit unit71 = Unit.INSTANCE;
                        } catch (Exception unused37) {
                            Unit unit72 = Unit.INSTANCE;
                        }
                        try {
                            audioTrackBuild.stop();
                            Unit unit73 = Unit.INSTANCE;
                        } catch (Exception unused38) {
                            Unit unit74 = Unit.INSTANCE;
                        }
                        try {
                            audioTrackBuild.release();
                            Unit unit75 = Unit.INSTANCE;
                        } catch (Exception unused39) {
                            Unit unit76 = Unit.INSTANCE;
                        }
                        return null;
                        audioRecord = audioRecord2;
                    } catch (Throwable th4) {
                        th = th4;
                        audioTrack = audioTrackBuild;
                        thread = null;
                    }
                    z = true;
                    atomicBoolean.set(z);
                    if (audioRecord != null) {
                        try {
                            audioRecord.stop();
                            Unit unit77 = Unit.INSTANCE;
                        } catch (Exception unused40) {
                            Unit unit78 = Unit.INSTANCE;
                        }
                    }
                    if (thread != null) {
                        try {
                            thread.join(300L);
                            Unit unit79 = Unit.INSTANCE;
                        } catch (Exception unused41) {
                            Unit unit80 = Unit.INSTANCE;
                        }
                    }
                    if (audioRecord != null) {
                        try {
                            audioRecord.release();
                            Unit unit81 = Unit.INSTANCE;
                        } catch (Exception unused42) {
                            Unit unit82 = Unit.INSTANCE;
                        }
                    }
                    if (audioTrack != null) {
                        try {
                            audioTrack.stop();
                            Unit unit83 = Unit.INSTANCE;
                        } catch (Exception unused43) {
                            Unit unit84 = Unit.INSTANCE;
                        }
                    }
                    if (audioTrack == null) {
                        throw th;
                    }
                    try {
                        audioTrack.release();
                        Unit unit85 = Unit.INSTANCE;
                        throw th;
                    } catch (Exception unused44) {
                        Unit unit86 = Unit.INSTANCE;
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    thread = null;
                    audioTrack = null;
                }
                z = true;
                audioRecord = audioRecord2;
            } catch (Throwable th6) {
                th = th6;
                thread = null;
                audioTrack = null;
            }
            atomicBoolean.set(z);
            if (audioRecord != null) {
                audioRecord.stop();
                Unit unit710 = Unit.INSTANCE;
            }
            if (thread != null) {
                thread.join(300L);
                Unit unit711 = Unit.INSTANCE;
            }
            if (audioRecord != null) {
                audioRecord.release();
                Unit unit87 = Unit.INSTANCE;
            }
            if (audioTrack != null) {
                audioTrack.stop();
                Unit unit88 = Unit.INSTANCE;
            }
            if (audioTrack == null) {
                throw th;
            }
            audioTrack.release();
            Unit unit89 = Unit.INSTANCE;
            throw th;
        } catch (Throwable th7) {
            th = th7;
            atomicBoolean = atomicBoolean2;
        }
        thread = null;
        audioTrack = null;
        z = true;
        atomicBoolean.set(z);
        if (audioRecord != null) {
            audioRecord.stop();
            Unit unit712 = Unit.INSTANCE;
        }
        if (thread != null) {
            thread.join(300L);
            Unit unit713 = Unit.INSTANCE;
        }
        if (audioRecord != null) {
            audioRecord.release();
            Unit unit810 = Unit.INSTANCE;
        }
        if (audioTrack != null) {
            audioTrack.stop();
            Unit unit811 = Unit.INSTANCE;
        }
        if (audioTrack == null) {
            throw th;
        }
        audioTrack.release();
        Unit unit812 = Unit.INSTANCE;
        throw th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void run$lambda$2(AtomicBoolean atomicBoolean, AtomicInteger atomicInteger, int i, AudioRecord audioRecord, short[] sArr) {
        int i2;
        short[] sArr2 = new short[1024];
        while (!atomicBoolean.get() && atomicInteger.get() < i && (i2 = audioRecord.read(sArr2, 0, Math.min(1024, i - atomicInteger.get()))) > 0) {
            System.arraycopy(sArr2, 0, sArr, atomicInteger.get(), i2);
            atomicInteger.addAndGet(i2);
        }
    }
}
