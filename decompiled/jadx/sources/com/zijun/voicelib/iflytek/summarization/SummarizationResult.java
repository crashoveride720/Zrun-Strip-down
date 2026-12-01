package com.zijun.voicelib.iflytek.summarization;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class SummarizationResult {
    private final List<String> keyPoints;
    private final String language;
    private final String summary;
    private final long timestamp;
    private final List<String> topics;

    public SummarizationResult(String str, List<String> list, List<String> list2, long j10, String str2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        str2.getClass();
        this.summary = str;
        this.keyPoints = list;
        this.topics = list2;
        this.timestamp = j10;
        this.language = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SummarizationResult copy$default(SummarizationResult summarizationResult, String str, List list, List list2, long j10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = summarizationResult.summary;
        }
        if ((i10 & 2) != 0) {
            list = summarizationResult.keyPoints;
        }
        if ((i10 & 4) != 0) {
            list2 = summarizationResult.topics;
        }
        if ((i10 & 8) != 0) {
            j10 = summarizationResult.timestamp;
        }
        if ((i10 & 16) != 0) {
            str2 = summarizationResult.language;
        }
        String str3 = str2;
        List list3 = list2;
        return summarizationResult.copy(str, list, list3, j10, str3);
    }

    public final String component1() {
        return this.summary;
    }

    public final List<String> component2() {
        return this.keyPoints;
    }

    public final List<String> component3() {
        return this.topics;
    }

    public final long component4() {
        return this.timestamp;
    }

    public final String component5() {
        return this.language;
    }

    public final SummarizationResult copy(String str, List<String> list, List<String> list2, long j10, String str2) {
        str.getClass();
        list.getClass();
        list2.getClass();
        str2.getClass();
        return new SummarizationResult(str, list, list2, j10, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SummarizationResult)) {
            return false;
        }
        SummarizationResult summarizationResult = (SummarizationResult) obj;
        return C15526s.m79938b(this.summary, summarizationResult.summary) && C15526s.m79938b(this.keyPoints, summarizationResult.keyPoints) && C15526s.m79938b(this.topics, summarizationResult.topics) && this.timestamp == summarizationResult.timestamp && C15526s.m79938b(this.language, summarizationResult.language);
    }

    public final List<String> getKeyPoints() {
        return this.keyPoints;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final List<String> getTopics() {
        return this.topics;
    }

    public int hashCode() {
        return (((((((this.summary.hashCode() * 31) + this.keyPoints.hashCode()) * 31) + this.topics.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.language.hashCode();
    }

    public String toString() {
        return "SummarizationResult(summary=" + this.summary + ", keyPoints=" + this.keyPoints + ", topics=" + this.topics + ", timestamp=" + this.timestamp + ", language=" + this.language + ")";
    }

    public /* synthetic */ SummarizationResult(String str, List list, List list2, long j10, String str2, int i10, C15509j c15509j) {
        this(str, list, list2, j10, (i10 & 16) != 0 ? "cn" : str2);
    }
}
