package com.midioke.app.midi;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MidiParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m441k = 3, m442mv = {2, 0, 0}, m444xi = 48)
/* synthetic */ class MidiParser$parse$beatGrid$1 extends FunctionReferenceImpl implements Function1<Long, Long> {
    final /* synthetic */ double[] $msPerTick;
    final /* synthetic */ double[] $msStart;
    final /* synthetic */ boolean $smpte;
    final /* synthetic */ double $smpteMsPerTick;
    final /* synthetic */ ArrayList<Long> $tt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MidiParser$parse$beatGrid$1(boolean z, double d, ArrayList<Long> arrayList, double[] dArr, double[] dArr2) {
        super(1, Intrinsics.Kotlin.class, "ms", "parse$ms(ZDLjava/util/ArrayList;[D[DJ)J", 0);
        this.$smpte = z;
        this.$smpteMsPerTick = d;
        this.$tt = arrayList;
        this.$msStart = dArr;
        this.$msPerTick = dArr2;
    }

    public final Long invoke(long j) {
        return Long.valueOf(MidiParser.parse$ms(this.$smpte, this.$smpteMsPerTick, this.$tt, this.$msStart, this.$msPerTick, j));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Long invoke(Long l) {
        return invoke(l.longValue());
    }
}
