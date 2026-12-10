package com.midioke.app.audio;

import android.content.Context;
import com.midioke.app.data.SongLibrary;
import com.midioke.app.midi.MidiParser;
import com.midioke.app.midi.ParsedSong;
import com.midioke.app.midi.Song;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlignmentAudio.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J:\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m440d2 = {"Lcom/midioke/app/audio/AlignmentAudio;", "", "<init>", "()V", "RATE", "", "lock", "peaksOf", "", "samples", "", "length", "channels", "rate", "decodeVocal", "Lcom/midioke/app/audio/VocalDecode;", "path", "", "renderMidi", "Lcom/midioke/app/audio/MidiRender;", "ctx", "Landroid/content/Context;", "song", "Lcom/midioke/app/midi/Song;", "onProgress", "Lkotlin/Function1;", "", "", "cancelled", "Lkotlin/Function0;", "", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class AlignmentAudio {
    public static final int RATE = 22050;
    public static final AlignmentAudio INSTANCE = new AlignmentAudio();
    private static final Object lock = new Object();
    public static final int $stable = 8;

    private AlignmentAudio() {
    }

    public final float[] peaksOf(short[] samples, int length, int channels, int rate) {
        Intrinsics.checkNotNullParameter(samples, "samples");
        int i = length / channels;
        int iMax = Math.max(1, (rate * 10) / 1000);
        int i2 = ((i + iMax) - 1) / iMax;
        float[] fArr = new float[i2];
        float f = 0.0f;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * iMax;
            int iMin = Math.min(i, i4 + iMax);
            int i5 = 0;
            while (i4 < iMin) {
                int iAbs = Math.abs((int) samples[i4 * channels]);
                if (channels == 2) {
                    iAbs = Math.max(iAbs, Math.abs((int) samples[(i4 * 2) + 1]));
                }
                if (iAbs > i5) {
                    i5 = iAbs;
                }
                i4++;
            }
            float f2 = i5 / 32768.0f;
            fArr[i3] = f2;
            if (f2 > f) {
                f = f2;
            }
        }
        if (f > 0.0f) {
            for (int i6 = 0; i6 < i2; i6++) {
                fArr[i6] = (float) Math.sqrt(fArr[i6] / f);
            }
        }
        return fArr;
    }

    public final VocalDecode decodeVocal(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        DecodedPcm decodedPcmDecodeFile = Mp3PcmDecoder.INSTANCE.decodeFile(path);
        if (decodedPcmDecodeFile == null) {
            return null;
        }
        return new VocalDecode(decodedPcmDecodeFile, peaksOf(decodedPcmDecodeFile.getSamples(), decodedPcmDecodeFile.getLength(), decodedPcmDecodeFile.getChannels(), decodedPcmDecodeFile.getSampleRate()));
    }

    public final MidiRender renderMidi(Context ctx, Song song, Function1<? super Float, Unit> onProgress, Function0<Boolean> cancelled) {
        ParsedSong parsedSong;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(song, "song");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(cancelled, "cancelled");
        File file = new File(ctx.getFilesDir(), "soundfont.sf2");
        if (!file.exists() || (parsedSong = MidiParser.INSTANCE.parse(SongLibrary.INSTANCE.readSource(ctx, song.getSource()), true)) == null) {
            return null;
        }
        synchronized (lock) {
            try {
                OfflineMidiSynth.INSTANCE.setup(RATE);
                OfflineMidiSynth offlineMidiSynth = OfflineMidiSynth.INSTANCE;
                String path = file.getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                if (!offlineMidiSynth.loadSoundFont(path)) {
                    OfflineMidiSynth.INSTANCE.release();
                    return null;
                }
                if (!OfflineMidiSynth.INSTANCE.loadEvents(parsedSong.getEventTimes(), parsedSong.getEventData(), parsedSong.getDurationMs())) {
                    OfflineMidiSynth.INSTANCE.release();
                    return null;
                }
                OfflineMidiSynth.INSTANCE.setGuideChannel(parsedSong.getMelodyChannel());
                if (parsedSong.getMelodyChannel() >= 0) {
                    OfflineMidiSynth.INSTANCE.setChannelGain(parsedSong.getMelodyChannel(), 0.6f);
                }
                int durationMs = ((int) ((parsedSong.getDurationMs() * ((long) RATE)) / 1000)) + RATE;
                short[] sArr = new short[durationMs];
                short[] sArr2 = new short[4096];
                int i = 0;
                while (i < durationMs) {
                    if (cancelled.invoke().booleanValue()) {
                        OfflineMidiSynth.INSTANCE.release();
                        return null;
                    }
                    int iMin = Math.min(2048, durationMs - i);
                    OfflineMidiSynth.INSTANCE.render(sArr2, iMin);
                    for (int i2 = 0; i2 < iMin; i2++) {
                        int i3 = i2 * 2;
                        sArr[i + i2] = (short) ((sArr2[i3] + sArr2[i3 + 1]) >> 1);
                    }
                    i += iMin;
                    onProgress.invoke(Float.valueOf(i / durationMs));
                }
                MidiRender midiRender = new MidiRender(sArr, RATE, INSTANCE.peaksOf(sArr, durationMs, 1, RATE), parsedSong.getDurationMs());
                OfflineMidiSynth.INSTANCE.release();
                return midiRender;
            } catch (Throwable th) {
                OfflineMidiSynth.INSTANCE.release();
                throw th;
            }
        }
    }
}
