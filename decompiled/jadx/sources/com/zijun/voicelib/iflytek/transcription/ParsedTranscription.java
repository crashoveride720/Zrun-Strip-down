package com.zijun.voicelib.iflytek.transcription;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class ParsedTranscription {
    private final long duration;
    private final String fullText;
    private final String orderId;
    private final String rawText;
    private final List<RoleSegment> roleInfo;
    private final List<TranscriptionSegment> segments;
    private final List<TranslationSegment> translationResult;

    public ParsedTranscription(String str, String str2, String str3, List<TranscriptionSegment> list, long j10, List<RoleSegment> list2, List<TranslationSegment> list3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        this.orderId = str;
        this.fullText = str2;
        this.rawText = str3;
        this.segments = list;
        this.duration = j10;
        this.roleInfo = list2;
        this.translationResult = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParsedTranscription copy$default(ParsedTranscription parsedTranscription, String str, String str2, String str3, List list, long j10, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = parsedTranscription.orderId;
        }
        if ((i10 & 2) != 0) {
            str2 = parsedTranscription.fullText;
        }
        if ((i10 & 4) != 0) {
            str3 = parsedTranscription.rawText;
        }
        if ((i10 & 8) != 0) {
            list = parsedTranscription.segments;
        }
        if ((i10 & 16) != 0) {
            j10 = parsedTranscription.duration;
        }
        if ((i10 & 32) != 0) {
            list2 = parsedTranscription.roleInfo;
        }
        if ((i10 & 64) != 0) {
            list3 = parsedTranscription.translationResult;
        }
        long j11 = j10;
        String str4 = str3;
        List list4 = list;
        return parsedTranscription.copy(str, str2, str4, list4, j11, list2, list3);
    }

    public final String component1() {
        return this.orderId;
    }

    public final String component2() {
        return this.fullText;
    }

    public final String component3() {
        return this.rawText;
    }

    public final List<TranscriptionSegment> component4() {
        return this.segments;
    }

    public final long component5() {
        return this.duration;
    }

    public final List<RoleSegment> component6() {
        return this.roleInfo;
    }

    public final List<TranslationSegment> component7() {
        return this.translationResult;
    }

    public final ParsedTranscription copy(String str, String str2, String str3, List<TranscriptionSegment> list, long j10, List<RoleSegment> list2, List<TranslationSegment> list3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        return new ParsedTranscription(str, str2, str3, list, j10, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParsedTranscription)) {
            return false;
        }
        ParsedTranscription parsedTranscription = (ParsedTranscription) obj;
        return C15526s.m79938b(this.orderId, parsedTranscription.orderId) && C15526s.m79938b(this.fullText, parsedTranscription.fullText) && C15526s.m79938b(this.rawText, parsedTranscription.rawText) && C15526s.m79938b(this.segments, parsedTranscription.segments) && this.duration == parsedTranscription.duration && C15526s.m79938b(this.roleInfo, parsedTranscription.roleInfo) && C15526s.m79938b(this.translationResult, parsedTranscription.translationResult);
    }

    public final long getDuration() {
        return this.duration;
    }

    public final String getFullText() {
        return this.fullText;
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getRawText() {
        return this.rawText;
    }

    public final List<RoleSegment> getRoleInfo() {
        return this.roleInfo;
    }

    public final List<TranscriptionSegment> getSegments() {
        return this.segments;
    }

    public final List<TranslationSegment> getTranslationResult() {
        return this.translationResult;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.orderId.hashCode() * 31) + this.fullText.hashCode()) * 31) + this.rawText.hashCode()) * 31) + this.segments.hashCode()) * 31) + Long.hashCode(this.duration)) * 31;
        List<RoleSegment> list = this.roleInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<TranslationSegment> list2 = this.translationResult;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "ParsedTranscription(orderId=" + this.orderId + ", fullText=" + this.fullText + ", rawText=" + this.rawText + ", segments=" + this.segments + ", duration=" + this.duration + ", roleInfo=" + this.roleInfo + ", translationResult=" + this.translationResult + ")";
    }

    public /* synthetic */ ParsedTranscription(String str, String str2, String str3, List list, long j10, List list2, List list3, int i10, C15509j c15509j) {
        this(str, str2, str3, list, j10, (i10 & 32) != 0 ? null : list2, (i10 & 64) != 0 ? null : list3);
    }
}
