package com.zijun.voicelib.iflytek.transcription;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
public final class TranscriptionSegment {
    private final long beginTime;
    private final long endTime;
    private final String role;
    private final String text;
    private final List<WordInfo> words;

    public /* synthetic */ TranscriptionSegment(String str, long j10, long j11, String str2, List list, int i10, C15509j c15509j) {
        this(str, j10, j11, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? C20803r.m97725l() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranscriptionSegment copy$default(TranscriptionSegment transcriptionSegment, String str, long j10, long j11, String str2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = transcriptionSegment.text;
        }
        if ((i10 & 2) != 0) {
            j10 = transcriptionSegment.beginTime;
        }
        if ((i10 & 4) != 0) {
            j11 = transcriptionSegment.endTime;
        }
        if ((i10 & 8) != 0) {
            str2 = transcriptionSegment.role;
        }
        if ((i10 & 16) != 0) {
            list = transcriptionSegment.words;
        }
        long j12 = j11;
        return transcriptionSegment.copy(str, j10, j12, str2, list);
    }

    public final String component1() {
        return this.text;
    }

    public final long component2() {
        return this.beginTime;
    }

    public final long component3() {
        return this.endTime;
    }

    public final String component4() {
        return this.role;
    }

    public final List<WordInfo> component5() {
        return this.words;
    }

    public final TranscriptionSegment copy(String str, long j10, long j11, String str2, List<WordInfo> list) {
        str.getClass();
        list.getClass();
        return new TranscriptionSegment(str, j10, j11, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranscriptionSegment)) {
            return false;
        }
        TranscriptionSegment transcriptionSegment = (TranscriptionSegment) obj;
        return C15526s.m79938b(this.text, transcriptionSegment.text) && this.beginTime == transcriptionSegment.beginTime && this.endTime == transcriptionSegment.endTime && C15526s.m79938b(this.role, transcriptionSegment.role) && C15526s.m79938b(this.words, transcriptionSegment.words);
    }

    public final long getBeginTime() {
        return this.beginTime;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getRole() {
        return this.role;
    }

    public final String getText() {
        return this.text;
    }

    public final List<WordInfo> getWords() {
        return this.words;
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + Long.hashCode(this.beginTime)) * 31) + Long.hashCode(this.endTime)) * 31;
        String str = this.role;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.words.hashCode();
    }

    public String toString() {
        return "TranscriptionSegment(text=" + this.text + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", role=" + this.role + ", words=" + this.words + ")";
    }

    public TranscriptionSegment(String str, long j10, long j11, String str2, List<WordInfo> list) {
        str.getClass();
        list.getClass();
        this.text = str;
        this.beginTime = j10;
        this.endTime = j11;
        this.role = str2;
        this.words = list;
    }
}
