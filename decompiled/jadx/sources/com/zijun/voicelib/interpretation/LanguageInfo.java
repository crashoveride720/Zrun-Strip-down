package com.zijun.voicelib.interpretation;

import java.util.List;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class LanguageInfo {
    private final List<String> availableTtsVoices;
    private final String bcp47Code;
    private final String displayName;
    private final String englishName;
    private final boolean isRtasrSupported;
    private final boolean isTtsSupported;
    private final String rtasrCode;

    public LanguageInfo(String str, String str2, String str3, String str4, List<String> list, boolean z10, boolean z11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        this.bcp47Code = str;
        this.rtasrCode = str2;
        this.displayName = str3;
        this.englishName = str4;
        this.availableTtsVoices = list;
        this.isRtasrSupported = z10;
        this.isTtsSupported = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LanguageInfo copy$default(LanguageInfo languageInfo, String str, String str2, String str3, String str4, List list, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = languageInfo.bcp47Code;
        }
        if ((i10 & 2) != 0) {
            str2 = languageInfo.rtasrCode;
        }
        if ((i10 & 4) != 0) {
            str3 = languageInfo.displayName;
        }
        if ((i10 & 8) != 0) {
            str4 = languageInfo.englishName;
        }
        if ((i10 & 16) != 0) {
            list = languageInfo.availableTtsVoices;
        }
        if ((i10 & 32) != 0) {
            z10 = languageInfo.isRtasrSupported;
        }
        if ((i10 & 64) != 0) {
            z11 = languageInfo.isTtsSupported;
        }
        boolean z12 = z10;
        boolean z13 = z11;
        List list2 = list;
        String str5 = str3;
        return languageInfo.copy(str, str2, str5, str4, list2, z12, z13);
    }

    public final String component1() {
        return this.bcp47Code;
    }

    public final String component2() {
        return this.rtasrCode;
    }

    public final String component3() {
        return this.displayName;
    }

    public final String component4() {
        return this.englishName;
    }

    public final List<String> component5() {
        return this.availableTtsVoices;
    }

    public final boolean component6() {
        return this.isRtasrSupported;
    }

    public final boolean component7() {
        return this.isTtsSupported;
    }

    public final LanguageInfo copy(String str, String str2, String str3, String str4, List<String> list, boolean z10, boolean z11) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        return new LanguageInfo(str, str2, str3, str4, list, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LanguageInfo)) {
            return false;
        }
        LanguageInfo languageInfo = (LanguageInfo) obj;
        return C15526s.m79938b(this.bcp47Code, languageInfo.bcp47Code) && C15526s.m79938b(this.rtasrCode, languageInfo.rtasrCode) && C15526s.m79938b(this.displayName, languageInfo.displayName) && C15526s.m79938b(this.englishName, languageInfo.englishName) && C15526s.m79938b(this.availableTtsVoices, languageInfo.availableTtsVoices) && this.isRtasrSupported == languageInfo.isRtasrSupported && this.isTtsSupported == languageInfo.isTtsSupported;
    }

    public final List<String> getAvailableTtsVoices() {
        return this.availableTtsVoices;
    }

    public final String getBcp47Code() {
        return this.bcp47Code;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getEnglishName() {
        return this.englishName;
    }

    public final String getRtasrCode() {
        return this.rtasrCode;
    }

    public int hashCode() {
        return (((((((((((this.bcp47Code.hashCode() * 31) + this.rtasrCode.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.englishName.hashCode()) * 31) + this.availableTtsVoices.hashCode()) * 31) + Boolean.hashCode(this.isRtasrSupported)) * 31) + Boolean.hashCode(this.isTtsSupported);
    }

    public final boolean isRtasrSupported() {
        return this.isRtasrSupported;
    }

    public final boolean isTtsSupported() {
        return this.isTtsSupported;
    }

    public String toString() {
        return "LanguageInfo(bcp47Code=" + this.bcp47Code + ", rtasrCode=" + this.rtasrCode + ", displayName=" + this.displayName + ", englishName=" + this.englishName + ", availableTtsVoices=" + this.availableTtsVoices + ", isRtasrSupported=" + this.isRtasrSupported + ", isTtsSupported=" + this.isTtsSupported + ")";
    }
}
