package com.zijun.voicelib.asr;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class AsrResult {
    private final boolean isFinal;
    private final boolean isPartial;
    private final boolean isTranslationResult;
    private final String sid;
    private final String text;
    private final String translatedText;

    public /* synthetic */ AsrResult(String str, boolean z10, boolean z11, String str2, String str3, boolean z12, int i10, C15509j c15509j) {
        this(str, z10, z11, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? false : z12);
    }

    public static /* synthetic */ AsrResult copy$default(AsrResult asrResult, String str, boolean z10, boolean z11, String str2, String str3, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = asrResult.text;
        }
        if ((i10 & 2) != 0) {
            z10 = asrResult.isPartial;
        }
        if ((i10 & 4) != 0) {
            z11 = asrResult.isFinal;
        }
        if ((i10 & 8) != 0) {
            str2 = asrResult.sid;
        }
        if ((i10 & 16) != 0) {
            str3 = asrResult.translatedText;
        }
        if ((i10 & 32) != 0) {
            z12 = asrResult.isTranslationResult;
        }
        String str4 = str3;
        boolean z13 = z12;
        return asrResult.copy(str, z10, z11, str2, str4, z13);
    }

    public final String component1() {
        return this.text;
    }

    public final boolean component2() {
        return this.isPartial;
    }

    public final boolean component3() {
        return this.isFinal;
    }

    public final String component4() {
        return this.sid;
    }

    public final String component5() {
        return this.translatedText;
    }

    public final boolean component6() {
        return this.isTranslationResult;
    }

    public final AsrResult copy(String str, boolean z10, boolean z11, String str2, String str3, boolean z12) {
        str.getClass();
        return new AsrResult(str, z10, z11, str2, str3, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsrResult)) {
            return false;
        }
        AsrResult asrResult = (AsrResult) obj;
        return C15526s.m79938b(this.text, asrResult.text) && this.isPartial == asrResult.isPartial && this.isFinal == asrResult.isFinal && C15526s.m79938b(this.sid, asrResult.sid) && C15526s.m79938b(this.translatedText, asrResult.translatedText) && this.isTranslationResult == asrResult.isTranslationResult;
    }

    public final String getSid() {
        return this.sid;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTranslatedText() {
        return this.translatedText;
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + Boolean.hashCode(this.isPartial)) * 31) + Boolean.hashCode(this.isFinal)) * 31;
        String str = this.sid;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.translatedText;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isTranslationResult);
    }

    public final boolean isFinal() {
        return this.isFinal;
    }

    public final boolean isPartial() {
        return this.isPartial;
    }

    public final boolean isTranslationResult() {
        return this.isTranslationResult;
    }

    public String toString() {
        return "AsrResult(text=" + this.text + ", isPartial=" + this.isPartial + ", isFinal=" + this.isFinal + ", sid=" + this.sid + ", translatedText=" + this.translatedText + ", isTranslationResult=" + this.isTranslationResult + ")";
    }

    public AsrResult(String str, boolean z10, boolean z11, String str2, String str3, boolean z12) {
        str.getClass();
        this.text = str;
        this.isPartial = z10;
        this.isFinal = z11;
        this.sid = str2;
        this.translatedText = str3;
        this.isTranslationResult = z12;
    }
}
