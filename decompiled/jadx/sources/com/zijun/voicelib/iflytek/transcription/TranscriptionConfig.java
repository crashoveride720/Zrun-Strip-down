package com.zijun.voicelib.iflytek.transcription;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class TranscriptionConfig {
    private final String audioMode;
    private final String audioUrl;
    private final String domain;
    private final boolean enableCandidate;
    private final boolean enableColloquial;
    private final boolean enableSmooth;
    private final String hotWords;
    private final String language;
    private final int languageType;
    private final String resultType;
    private final int roleNum;
    private final int roleType;
    private final boolean standardWav;
    private final int trackMode;
    private final String transLanguage;
    private final int transMode;

    public /* synthetic */ TranscriptionConfig(String str, String str2, boolean z10, int i10, int i11, String str3, String str4, String str5, boolean z11, int i12, int i13, String str6, int i14, boolean z12, boolean z13, String str7, int i15, C15509j c15509j) {
        this((i15 & 1) != 0 ? "cn" : str, (i15 & 2) != 0 ? null : str2, (i15 & 4) != 0 ? false : z10, (i15 & 8) != 0 ? 0 : i10, (i15 & 16) != 0 ? 0 : i11, (i15 & 32) != 0 ? null : str3, (i15 & 64) != 0 ? "fileStream" : str4, (i15 & 128) != 0 ? null : str5, (i15 & 256) != 0 ? false : z11, (i15 & 512) != 0 ? 1 : i12, (i15 & 1024) != 0 ? 1 : i13, (i15 & 2048) == 0 ? str6 : null, (i15 & 4096) != 0 ? 2 : i14, (i15 & 8192) == 0 ? z12 : true, (i15 & 16384) != 0 ? false : z13, (i15 & 32768) != 0 ? "transfer" : str7);
    }

    public final String component1() {
        return this.language;
    }

    public final int component10() {
        return this.languageType;
    }

    public final int component11() {
        return this.trackMode;
    }

    public final String component12() {
        return this.transLanguage;
    }

    public final int component13() {
        return this.transMode;
    }

    public final boolean component14() {
        return this.enableSmooth;
    }

    public final boolean component15() {
        return this.enableColloquial;
    }

    public final String component16() {
        return this.resultType;
    }

    public final String component2() {
        return this.hotWords;
    }

    public final boolean component3() {
        return this.enableCandidate;
    }

    public final int component4() {
        return this.roleType;
    }

    public final int component5() {
        return this.roleNum;
    }

    public final String component6() {
        return this.domain;
    }

    public final String component7() {
        return this.audioMode;
    }

    public final String component8() {
        return this.audioUrl;
    }

    public final boolean component9() {
        return this.standardWav;
    }

    public final TranscriptionConfig copy(String str, String str2, boolean z10, int i10, int i11, String str3, String str4, String str5, boolean z11, int i12, int i13, String str6, int i14, boolean z12, boolean z13, String str7) {
        str.getClass();
        str4.getClass();
        str7.getClass();
        return new TranscriptionConfig(str, str2, z10, i10, i11, str3, str4, str5, z11, i12, i13, str6, i14, z12, z13, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TranscriptionConfig)) {
            return false;
        }
        TranscriptionConfig transcriptionConfig = (TranscriptionConfig) obj;
        return C15526s.m79938b(this.language, transcriptionConfig.language) && C15526s.m79938b(this.hotWords, transcriptionConfig.hotWords) && this.enableCandidate == transcriptionConfig.enableCandidate && this.roleType == transcriptionConfig.roleType && this.roleNum == transcriptionConfig.roleNum && C15526s.m79938b(this.domain, transcriptionConfig.domain) && C15526s.m79938b(this.audioMode, transcriptionConfig.audioMode) && C15526s.m79938b(this.audioUrl, transcriptionConfig.audioUrl) && this.standardWav == transcriptionConfig.standardWav && this.languageType == transcriptionConfig.languageType && this.trackMode == transcriptionConfig.trackMode && C15526s.m79938b(this.transLanguage, transcriptionConfig.transLanguage) && this.transMode == transcriptionConfig.transMode && this.enableSmooth == transcriptionConfig.enableSmooth && this.enableColloquial == transcriptionConfig.enableColloquial && C15526s.m79938b(this.resultType, transcriptionConfig.resultType);
    }

    public final String getAudioMode() {
        return this.audioMode;
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final boolean getEnableCandidate() {
        return this.enableCandidate;
    }

    public final boolean getEnableColloquial() {
        return this.enableColloquial;
    }

    public final boolean getEnableSmooth() {
        return this.enableSmooth;
    }

    public final String getHotWords() {
        return this.hotWords;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getLanguageType() {
        return this.languageType;
    }

    public final String getResultType() {
        return this.resultType;
    }

    public final int getRoleNum() {
        return this.roleNum;
    }

    public final int getRoleType() {
        return this.roleType;
    }

    public final boolean getStandardWav() {
        return this.standardWav;
    }

    public final int getTrackMode() {
        return this.trackMode;
    }

    public final String getTransLanguage() {
        return this.transLanguage;
    }

    public final int getTransMode() {
        return this.transMode;
    }

    public int hashCode() {
        int iHashCode = this.language.hashCode() * 31;
        String str = this.hotWords;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.enableCandidate)) * 31) + Integer.hashCode(this.roleType)) * 31) + Integer.hashCode(this.roleNum)) * 31;
        String str2 = this.domain;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.audioMode.hashCode()) * 31;
        String str3 = this.audioUrl;
        int iHashCode4 = (((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.standardWav)) * 31) + Integer.hashCode(this.languageType)) * 31) + Integer.hashCode(this.trackMode)) * 31;
        String str4 = this.transLanguage;
        return ((((((((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + Integer.hashCode(this.transMode)) * 31) + Boolean.hashCode(this.enableSmooth)) * 31) + Boolean.hashCode(this.enableColloquial)) * 31) + this.resultType.hashCode();
    }

    public String toString() {
        return "TranscriptionConfig(language=" + this.language + ", hotWords=" + this.hotWords + ", enableCandidate=" + this.enableCandidate + ", roleType=" + this.roleType + ", roleNum=" + this.roleNum + ", domain=" + this.domain + ", audioMode=" + this.audioMode + ", audioUrl=" + this.audioUrl + ", standardWav=" + this.standardWav + ", languageType=" + this.languageType + ", trackMode=" + this.trackMode + ", transLanguage=" + this.transLanguage + ", transMode=" + this.transMode + ", enableSmooth=" + this.enableSmooth + ", enableColloquial=" + this.enableColloquial + ", resultType=" + this.resultType + ")";
    }

    public TranscriptionConfig(String str, String str2, boolean z10, int i10, int i11, String str3, String str4, String str5, boolean z11, int i12, int i13, String str6, int i14, boolean z12, boolean z13, String str7) {
        str.getClass();
        str4.getClass();
        str7.getClass();
        this.language = str;
        this.hotWords = str2;
        this.enableCandidate = z10;
        this.roleType = i10;
        this.roleNum = i11;
        this.domain = str3;
        this.audioMode = str4;
        this.audioUrl = str5;
        this.standardWav = z11;
        this.languageType = i12;
        this.trackMode = i13;
        this.transLanguage = str6;
        this.transMode = i14;
        this.enableSmooth = z12;
        this.enableColloquial = z13;
        this.resultType = str7;
    }

    public TranscriptionConfig() {
        this(null, null, false, 0, 0, null, null, null, false, 0, 0, null, 0, false, false, null, 65535, null);
    }
}
