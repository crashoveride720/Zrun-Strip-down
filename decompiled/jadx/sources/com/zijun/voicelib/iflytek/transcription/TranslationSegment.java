package com.zijun.voicelib.iflytek.transcription;

import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p765yn.C20803r;

/* JADX INFO: loaded from: classes5.dex */
public final class TranslationSegment {
    private final int beginTime;
    private final int endTime;
    private final List<String> roles;
    private final String segId;
    private final String sourceText;
    private final List<String> tags;
    private final String translatedText;

    public TranslationSegment(String str, String str2, String str3, int i10, int i11, List<String> list, List<String> list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.segId = str;
        this.sourceText = str2;
        this.translatedText = str3;
        this.beginTime = i10;
        this.endTime = i11;
        this.roles = list;
        this.tags = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TranslationSegment copy$default(TranslationSegment translationSegment, String str, String str2, String str3, int i10, int i11, List list, List list2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = translationSegment.segId;
        }
        if ((i12 & 2) != 0) {
            str2 = translationSegment.sourceText;
        }
        if ((i12 & 4) != 0) {
            str3 = translationSegment.translatedText;
        }
        if ((i12 & 8) != 0) {
            i10 = translationSegment.beginTime;
        }
        if ((i12 & 16) != 0) {
            i11 = translationSegment.endTime;
        }
        if ((i12 & 32) != 0) {
            list = translationSegment.roles;
        }
        if ((i12 & 64) != 0) {
            list2 = translationSegment.tags;
        }
        List list3 = list;
        List list4 = list2;
        int i13 = i11;
        String str4 = str3;
        return translationSegment.copy(str, str2, str4, i10, i13, list3, list4);
    }

    public final String component1() {
        return this.segId;
    }

    public final String component2() {
        return this.sourceText;
    }

    public final String component3() {
        return this.translatedText;
    }

    public final int component4() {
        return this.beginTime;
    }

    public final int component5() {
        return this.endTime;
    }

    public final List<String> component6() {
        return this.roles;
    }

    public final List<String> component7() {
        return this.tags;
    }

    public final TranslationSegment copy(String str, String str2, String str3, int i10, int i11, List<String> list, List<String> list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        return new TranslationSegment(str, str2, str3, i10, i11, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranslationSegment)) {
            return false;
        }
        TranslationSegment translationSegment = (TranslationSegment) obj;
        return C15526s.m79938b(this.segId, translationSegment.segId) && C15526s.m79938b(this.sourceText, translationSegment.sourceText) && C15526s.m79938b(this.translatedText, translationSegment.translatedText) && this.beginTime == translationSegment.beginTime && this.endTime == translationSegment.endTime && C15526s.m79938b(this.roles, translationSegment.roles) && C15526s.m79938b(this.tags, translationSegment.tags);
    }

    public final int getBeginTime() {
        return this.beginTime;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final List<String> getRoles() {
        return this.roles;
    }

    public final String getSegId() {
        return this.segId;
    }

    public final String getSourceText() {
        return this.sourceText;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTranslatedText() {
        return this.translatedText;
    }

    public int hashCode() {
        return (((((((((((this.segId.hashCode() * 31) + this.sourceText.hashCode()) * 31) + this.translatedText.hashCode()) * 31) + Integer.hashCode(this.beginTime)) * 31) + Integer.hashCode(this.endTime)) * 31) + this.roles.hashCode()) * 31) + this.tags.hashCode();
    }

    public String toString() {
        return "TranslationSegment(segId=" + this.segId + ", sourceText=" + this.sourceText + ", translatedText=" + this.translatedText + ", beginTime=" + this.beginTime + ", endTime=" + this.endTime + ", roles=" + this.roles + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ TranslationSegment(String str, String str2, String str3, int i10, int i11, List list, List list2, int i12, C15509j c15509j) {
        this(str, str2, str3, i10, i11, (i12 & 32) != 0 ? C20803r.m97725l() : list, (i12 & 64) != 0 ? C20803r.m97725l() : list2);
    }
}
