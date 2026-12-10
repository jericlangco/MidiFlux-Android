package com.midioke.app.audio;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SmartRhythm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m439d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m440d2 = {"Lcom/midioke/app/audio/SmartRhythmStrategy;", "", "label", "", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getDescription", "REPLACE", "ADAPT", "HYBRID", "app_release"}, m441k = 1, m442mv = {2, 0, 0}, m444xi = 48)
public enum SmartRhythmStrategy {
    REPLACE("Replace", "Use a complete genre pattern instead of the source drums."),
    ADAPT("Adapt", "Keep the source hit count and align its groove to the genre; generate a full groove if the song has no drums."),
    HYBRID("Hybrid", "Keep strong source accents and fill the gaps with genre hits.");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String description;
    private final String label;

    public static EnumEntries<SmartRhythmStrategy> getEntries() {
        return $ENTRIES;
    }

    SmartRhythmStrategy(String str, String str2) {
        this.label = str;
        this.description = str2;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getLabel() {
        return this.label;
    }
}
