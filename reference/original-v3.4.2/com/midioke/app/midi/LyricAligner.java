package com.midioke.app.midi;

import androidx.media3.common.C1949C;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LyricAligner.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0016\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003012B\t\b\u0003¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0010H\u0002J\u0018\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0010H\u0002J\u0010\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0002J#\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0(2\u0006\u0010!\u001a\u00020\u001cH\u0002¢\u0006\u0002\u0010)J$\u0010*\u001a\u0004\u0018\u00010+2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020,0\u00182\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018J*\u0010.\u001a\u00020/2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020,0\u00182\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010*\u001a\u00020+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082T¢\u0006\u0002\n\u0000¨\u00063"}, m440d2 = {"Lcom/midioke/app/midi/LyricAligner;", "", "<init>", "()V", "STEP_MS", "", "SHIFT_RANGE_MS", "CENTER", "K", "BIG", "", "TOL_MS", "JUMP_COST", "SLOPE_COST", "PRIOR_COST", "SNAP_RANGE", "", "SKIP_COST", "MERGE_MS", "MIN_SYL_MS", "LEGATO_GAP_MS", "CHAIN_GAP_MS", "MAX_DP_CELLS", "onsetsOf", "", "Lcom/midioke/app/midi/NoteSpan;", "notes", "buildGrid", "", "o", "", "horizon", "distAt", "nd", "t", "w", "d", "viterbi", "Lcom/midioke/app/midi/LyricAligner$Path;", "lines", "", "([[J[F)Lcom/midioke/app/midi/LyricAligner$Path;", "fit", "Lcom/midioke/app/midi/LyricAligner$Fit;", "Lcom/midioke/app/midi/LyricLine;", "onsets", "apply", "Lcom/midioke/app/midi/LyricAligner$Result;", "Fit", "Result", "Path", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public final class LyricAligner {
    public static final int $stable = 0;
    private static final float BIG = 10000.0f;
    private static final int CENTER = 150;
    private static final long CHAIN_GAP_MS = 150;
    public static final LyricAligner INSTANCE = new LyricAligner();
    private static final float JUMP_COST = 4.0f;
    private static final int K = 301;
    private static final long LEGATO_GAP_MS = 250;
    private static final long MAX_DP_CELLS = 12000000;
    private static final long MERGE_MS = 35;
    private static final long MIN_SYL_MS = 120;
    private static final float PRIOR_COST = 0.003f;
    private static final int SHIFT_RANGE_MS = 1500;
    private static final float SKIP_COST = 240.0f;
    private static final float SLOPE_COST = 0.006f;
    private static final long SNAP_RANGE = 220;
    private static final int STEP_MS = 10;
    private static final float TOL_MS = 150.0f;

    /* JADX INFO: renamed from: w */
    private final float m404w(float d) {
        if (d >= TOL_MS) {
            return 0.0f;
        }
        return 1.0f - (d / TOL_MS);
    }

    private LyricAligner() {
    }

    /* JADX INFO: compiled from: LyricAligner.kt */
    @Metadata(m439d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m440d2 = {"Lcom/midioke/app/midi/LyricAligner$Fit;", "", "lift", "", "quality", "shiftsMs", "", "<init>", "(DD[I)V", "getLift", "()D", "getQuality", "getShiftsMs", "()[I", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    public static final class Fit {
        public static final int $stable = 8;
        private final double lift;
        private final double quality;
        private final int[] shiftsMs;

        public Fit(double d, double d2, int[] shiftsMs) {
            Intrinsics.checkNotNullParameter(shiftsMs, "shiftsMs");
            this.lift = d;
            this.quality = d2;
            this.shiftsMs = shiftsMs;
        }

        public final double getLift() {
            return this.lift;
        }

        public final double getQuality() {
            return this.quality;
        }

        public final int[] getShiftsMs() {
            return this.shiftsMs;
        }
    }

    /* JADX INFO: compiled from: LyricAligner.kt */
    @Metadata(m439d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m440d2 = {"Lcom/midioke/app/midi/LyricAligner$Result;", "", "lines", "", "Lcom/midioke/app/midi/LyricLine;", "matched", "", "total", "avgMoveMs", "<init>", "(Ljava/util/List;III)V", "getLines", "()Ljava/util/List;", "getMatched", "()I", "getTotal", "getAvgMoveMs", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    public static final class Result {
        public static final int $stable = 8;
        private final int avgMoveMs;
        private final List<LyricLine> lines;
        private final int matched;
        private final int total;

        public Result(List<LyricLine> lines, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(lines, "lines");
            this.lines = lines;
            this.matched = i;
            this.total = i2;
            this.avgMoveMs = i3;
        }

        public final int getAvgMoveMs() {
            return this.avgMoveMs;
        }

        public final List<LyricLine> getLines() {
            return this.lines;
        }

        public final int getMatched() {
            return this.matched;
        }

        public final int getTotal() {
            return this.total;
        }
    }

    public final List<NoteSpan> onsetsOf(List<NoteSpan> notes) {
        Intrinsics.checkNotNullParameter(notes, "notes");
        if (notes.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List listSortedWith = CollectionsKt.sortedWith(notes, new Comparator() { // from class: com.midioke.app.midi.LyricAligner$onsetsOf$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Long.valueOf(((NoteSpan) t).getStartMs()), Long.valueOf(((NoteSpan) t2).getStartMs()));
            }
        });
        ArrayList arrayList = new ArrayList(listSortedWith.size());
        NoteSpan noteSpan = (NoteSpan) listSortedWith.get(0);
        int size = listSortedWith.size();
        for (int i = 1; i < size; i++) {
            NoteSpan noteSpan2 = (NoteSpan) listSortedWith.get(i);
            if (noteSpan2.getStartMs() - noteSpan.getStartMs() <= MERGE_MS) {
                noteSpan = new NoteSpan(noteSpan.getStartMs(), Math.max(noteSpan.getEndMs(), noteSpan2.getEndMs()), Math.max(noteSpan.getKey(), noteSpan2.getKey()));
            } else {
                arrayList.add(noteSpan);
                noteSpan = noteSpan2;
            }
        }
        arrayList.add(noteSpan);
        return arrayList;
    }

    private final float[] buildGrid(long[] o, long horizon) {
        long j = 10;
        int i = (int) ((horizon / j) + ((long) 2));
        float[] fArr = new float[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            long j2 = ((long) i3) * j;
            while (i2 < o.length && o[i2] < j2) {
                i2++;
            }
            float fMin = i2 < o.length ? Math.min(10000.0f, o[i2] - j2) : 10000.0f;
            if (i2 > 0) {
                fMin = Math.min(fMin, j2 - o[i2 - 1]);
            }
            fArr[i3] = fMin;
        }
        return fArr;
    }

    private final float distAt(float[] nd, long t) {
        int i;
        if (t >= 0 && (i = (int) ((t + ((long) 5)) / ((long) 10))) < nd.length) {
            return nd[i];
        }
        return 10000.0f;
    }

    /* JADX INFO: compiled from: LyricAligner.kt */
    @Metadata(m439d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m440d2 = {"Lcom/midioke/app/midi/LyricAligner$Path;", "", "total", "", "bins", "", "<init>", "(D[I)V", "getTotal", "()D", "getBins", "()[I", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
    private static final class Path {
        private final int[] bins;
        private final double total;

        public Path(double d, int[] bins) {
            Intrinsics.checkNotNullParameter(bins, "bins");
            this.total = d;
            this.bins = bins;
        }

        public final int[] getBins() {
            return this.bins;
        }

        public final double getTotal() {
            return this.total;
        }
    }

    private final Path viterbi(long[][] lines, float[] nd) {
        int length = lines.length;
        float[] fArr = new float[K];
        float[] fArr2 = new float[K];
        float[] fArr3 = new float[K];
        int[] iArr = new int[K];
        float[] fArr4 = new float[K];
        int[][] iArr2 = new int[length][];
        for (int i = 0; i < length; i++) {
            iArr2[i] = new int[K];
        }
        viterbi$emission(nd, fArr4, lines[0]);
        for (int i2 = 0; i2 < K; i2++) {
            fArr[i2] = fArr4[i2];
        }
        for (int i3 = 1; i3 < length; i3++) {
            for (int i4 = 0; i4 < K; i4++) {
                fArr3[i4] = fArr[i4];
                iArr[i4] = i4;
            }
            for (int i5 = 1; i5 < K; i5++) {
                int i6 = i5 - 1;
                float f = fArr3[i6];
                if (f + SLOPE_COST < fArr3[i5]) {
                    fArr3[i5] = f + SLOPE_COST;
                    iArr[i5] = iArr[i6];
                }
            }
            for (int i7 = 299; -1 < i7; i7--) {
                int i8 = i7 + 1;
                float f2 = fArr3[i8];
                if (f2 + SLOPE_COST < fArr3[i7]) {
                    fArr3[i7] = f2 + SLOPE_COST;
                    iArr[i7] = iArr[i8];
                }
            }
            viterbi$emission(nd, fArr4, lines[i3]);
            for (int i9 = 0; i9 < K; i9++) {
                float f3 = fArr3[i9] + 4.0f;
                float f4 = fArr[i9];
                if (f3 < f4) {
                    fArr2[i9] = fArr4[i9] + f3;
                    iArr2[i3][i9] = iArr[i9];
                } else {
                    fArr2[i9] = fArr4[i9] + f4;
                    iArr2[i3][i9] = i9;
                }
            }
            for (int i10 = 0; i10 < K; i10++) {
                fArr[i10] = fArr2[i10];
            }
        }
        int i11 = 0;
        for (int i12 = 1; i12 < K; i12++) {
            if (fArr[i12] < fArr[i11]) {
                i11 = i12;
            }
        }
        int[] iArr3 = new int[length];
        int i13 = length - 1;
        iArr3[i13] = i11;
        while (i13 > 0) {
            i11 = iArr2[i13][i11];
            iArr3[i13 - 1] = i11;
            i13--;
        }
        double dM404w = 0.0d;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = (iArr3[i14] - 150) * 10;
            for (long j : lines[i14]) {
                dM404w += (double) m404w(distAt(nd, j + ((long) i15)));
            }
        }
        return new Path(dM404w, iArr3);
    }

    private static final void viterbi$emission(float[] fArr, float[] fArr2, long[] jArr) {
        for (int i = 0; i < K; i++) {
            int i2 = i - 150;
            int i3 = i2 * 10;
            float fM404w = 0.0f;
            for (long j : jArr) {
                LyricAligner lyricAligner = INSTANCE;
                fM404w += lyricAligner.m404w(lyricAligner.distAt(fArr, j + ((long) i3)));
            }
            fArr2[i] = (-fM404w) + (Math.abs(i2) * PRIOR_COST);
        }
    }

    public final Fit fit(List<LyricLine> lines, List<NoteSpan> onsets) {
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(onsets, "onsets");
        if (!lines.isEmpty() && !onsets.isEmpty()) {
            int size = lines.size();
            long[][] jArr = new long[size][];
            for (int i = 0; i < size; i++) {
                int size2 = lines.get(i).getSyl().size();
                long[] jArr2 = new long[size2];
                for (int i2 = 0; i2 < size2; i2++) {
                    jArr2[i2] = lines.get(i).getSyl().get(i2).getStartMs();
                }
                jArr[i] = jArr2;
            }
            long[][] jArr3 = jArr;
            int length = jArr3.length;
            long j = 0;
            int length2 = 0;
            for (int i3 = 0; i3 < length; i3++) {
                long[] jArr4 = jArr[i3];
                length2 += jArr4.length;
                for (long j2 : jArr4) {
                    if (j2 > j) {
                        j = j2;
                    }
                }
            }
            if (length2 >= 6) {
                for (long[] jArr5 : jArr3) {
                    if (jArr5.length != 0) {
                    }
                }
                int size3 = onsets.size();
                long[] jArr6 = new long[size3];
                for (int i4 = 0; i4 < size3; i4++) {
                    jArr6[i4] = onsets.get(i4).getStartMs();
                }
                float[] fArrBuildGrid = buildGrid(jArr6, Math.max(ArraysKt.last(jArr6), j) + ((long) SHIFT_RANGE_MS) + C1949C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                Path pathViterbi = viterbi(jArr, fArrBuildGrid);
                int length3 = jArr3.length;
                long[][] jArr7 = new long[length3][];
                for (int i5 = 0; i5 < length3; i5++) {
                    long[] jArr8 = jArr[i5];
                    int length4 = jArr8.length - 1;
                    int length5 = jArr8.length;
                    long[] jArr9 = new long[length5];
                    for (int i6 = 0; i6 < length5; i6++) {
                        jArr9[i6] = jArr8[0] + (jArr8[length4] - jArr8[length4 - i6]);
                    }
                    jArr7[i5] = jArr9;
                }
                Path pathViterbi2 = viterbi(jArr7, fArrBuildGrid);
                int length6 = jArr3.length;
                int[] iArr = new int[length6];
                for (int i7 = 0; i7 < length6; i7++) {
                    iArr[i7] = (pathViterbi.getBins()[i7] - 150) * 10;
                }
                double d = length2;
                return new Fit((pathViterbi.getTotal() - pathViterbi2.getTotal()) / d, pathViterbi.getTotal() / d, iArr);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010b  */
    public final Result apply(List<LyricLine> lines, List<NoteSpan> onsets, Fit fit) {
        long j;
        long j2;
        int i;
        long jMax;
        long j3;
        long jMin;
        int i2;
        List<NoteSpan> onsets2 = onsets;
        Intrinsics.checkNotNullParameter(lines, "lines");
        Intrinsics.checkNotNullParameter(onsets2, "onsets");
        Intrinsics.checkNotNullParameter(fit, "fit");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<LyricLine> list = lines;
        Iterator<T> it = list.iterator();
        char c = 0;
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            Iterator<C2960Sy> it2 = ((LyricLine) it.next()).getSyl().iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
                arrayList2.add(Integer.valueOf(fit.getShiftsMs()[i3]));
            }
            i3 = i4;
        }
        int size = arrayList.size();
        if (size == 0 || onsets.isEmpty()) {
            return new Result(lines, 0, size, 0);
        }
        int size2 = onsets.size();
        long[] jArr = new long[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            jArr[i5] = onsets2.get(i5).getStartMs();
        }
        long[] jArr2 = new long[size];
        long jMax2 = Long.MIN_VALUE;
        for (int i6 = 0; i6 < size; i6++) {
            long startMs = ((C2960Sy) arrayList.get(i6)).getStartMs();
            Object obj = arrayList2.get(i6);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            jMax2 = Math.max(jMax2, startMs + ((Number) obj).longValue());
            jArr2[i6] = jMax2;
        }
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            iArr[i7] = -1;
        }
        long j4 = size;
        int i8 = size2 + 1;
        int i9 = 1;
        if (((long) i8) * j4 <= MAX_DP_CELLS) {
            byte[] bArr = new byte[size * i8];
            float[] fArr = new float[i8];
            float[] fArr2 = new float[i8];
            if (1 <= size) {
                while (true) {
                    float[] fArr3 = fArr;
                    fArr = fArr2;
                    fArr2 = fArr3;
                    int i10 = i9 - 1;
                    long j5 = jArr2[i10];
                    int i11 = i10 * i8;
                    fArr[c] = fArr2[c] + SKIP_COST;
                    bArr[i11] = 1;
                    if (1 <= size2) {
                        int i12 = 1;
                        while (true) {
                            float f = fArr2[i12] + SKIP_COST;
                            int i13 = i12 - 1;
                            j = j4;
                            long jAbs = Math.abs(jArr[i13] - j5);
                            if (jAbs <= SNAP_RANGE) {
                                float f2 = fArr2[i13] + jAbs;
                                if (f2 <= f) {
                                    i2 = 2;
                                    f = f2;
                                } else {
                                    i2 = 1;
                                }
                            } else {
                                i2 = 1;
                            }
                            float f3 = fArr[i13];
                            if (f3 < f) {
                                f = f3;
                                i2 = 0;
                            }
                            fArr[i12] = f;
                            bArr[i11 + i12] = (byte) i2;
                            if (i12 == size2) {
                                break;
                            }
                            i12++;
                            j4 = j;
                        }
                    } else {
                        j = j4;
                    }
                    if (i9 == size) {
                        break;
                    }
                    i9++;
                    j4 = j;
                    c = 0;
                }
            } else {
                j = j4;
            }
            int i14 = size2;
            int i15 = size;
            while (i15 > 0) {
                if (i14 != 0) {
                    int i16 = i15 - 1;
                    byte b = bArr[(i16 * i8) + i14];
                    if (b != 0) {
                        if (b != 1) {
                            iArr[i16] = i14 - 1;
                            i15--;
                        }
                    }
                    i14--;
                }
                i15--;
            }
        } else {
            j = j4;
        }
        int i17 = 0;
        for (int i18 = 0; i18 < size; i18++) {
            if (iArr[i18] >= 0) {
                i17++;
            }
        }
        int i19 = size + 1;
        long[] jArr3 = new long[i19];
        int i20 = 0;
        while (true) {
            j2 = Long.MAX_VALUE;
            if (i20 >= i19) {
                break;
            }
            jArr3[i20] = Long.MAX_VALUE;
            i20++;
        }
        for (int i21 = size - 1; -1 < i21; i21--) {
            int i22 = iArr[i21];
            jArr3[i21] = i22 >= 0 ? jArr[i22] : jArr3[i21 + 1];
        }
        long[] jArr4 = new long[size];
        long jMax3 = -1;
        int i23 = 0;
        while (i23 < size) {
            int i24 = iArr[i23];
            if (i24 >= 0) {
                jMin = jArr[i24];
                j3 = j2;
            } else {
                long jMax4 = Math.max(0L, jArr2[i23]);
                long j6 = jArr3[i23 + 1];
                j3 = Long.MAX_VALUE;
                jMin = Math.min(jMax4, j6 == Long.MAX_VALUE ? Long.MAX_VALUE : j6 - 1);
            }
            jMax3 = Math.max(jMin, jMax3 + 1);
            jArr4[i23] = jMax3;
            i23++;
            j2 = j3;
        }
        long j7 = j2;
        long[] jArr5 = new long[size];
        int i25 = 0;
        while (i25 < size) {
            long j8 = jArr4[i25];
            int i26 = i25 + 1;
            boolean z = i26 < size;
            long j9 = z ? jArr4[i26] : j7;
            int i27 = iArr[i25];
            int[] iArr2 = iArr;
            List<LyricLine> list2 = list;
            if (i27 >= 0) {
                long endMs = onsets2.get(i27).getEndMs();
                int i28 = i27 + 1;
                jMax = endMs;
                while (i28 < size2 && onsets2.get(i28).getStartMs() < j9 && onsets2.get(i28).getStartMs() - jMax <= CHAIN_GAP_MS) {
                    jMax = Math.max(jMax, onsets2.get(i28).getEndMs());
                    i28++;
                    onsets2 = onsets;
                    size2 = size2;
                }
                i = size2;
            } else {
                i = size2;
                jMax = j8 + Math.max(MIN_SYL_MS, ((C2960Sy) arrayList.get(i25)).getEndMs() - ((C2960Sy) arrayList.get(i25)).getStartMs());
            }
            if (z && j9 - jMax <= LEGATO_GAP_MS) {
                jMax = j9;
            }
            long jMax5 = Math.max(jMax, MIN_SYL_MS + j8);
            if (z) {
                jMax5 = Math.min(jMax5, j9);
            }
            if (jMax5 <= j8) {
                jMax5 = j8 + 1;
            }
            jArr5[i25] = jMax5;
            i25 = i26;
            onsets2 = onsets;
            list = list2;
            iArr = iArr2;
            size2 = i;
        }
        List<LyricLine> list3 = list;
        long jAbs2 = 0;
        for (int i29 = 0; i29 < size; i29++) {
            jAbs2 += Math.abs(jArr4[i29] - ((C2960Sy) arrayList.get(i29)).getStartMs());
        }
        int i30 = 10;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        int size3 = 0;
        for (LyricLine lyricLine : list3) {
            List<C2960Sy> syl = lyricLine.getSyl();
            ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(syl, i30));
            int i31 = 0;
            for (Object obj2 : syl) {
                int i32 = i31 + 1;
                if (i31 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                C2960Sy c2960Sy = (C2960Sy) obj2;
                int i33 = i31 + size3;
                arrayList4.add(new C2960Sy(jArr4[i33], jArr5[i33], c2960Sy.getCharStart(), c2960Sy.getCharEnd()));
                i31 = i32;
            }
            size3 += lyricLine.getSyl().size();
            arrayList3.add(new LyricLine(lyricLine.getText(), arrayList4));
            i30 = 10;
        }
        return new Result(arrayList3, i17, size, (int) (jAbs2 / j));
    }
}
