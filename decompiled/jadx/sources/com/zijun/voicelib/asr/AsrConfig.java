package com.zijun.voicelib.asr;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class AsrConfig {
    public static final String ACCENT_MANDARIN = "mandarin";
    public static final Companion Companion = new Companion(null);
    public static final String DOMAIN_IAT = "iat";
    public static final String LANGUAGE_CHINESE = "zh_cn";
    public static final String LANGUAGE_ENGLISH = "en_us";
    public static final int SAMPLE_RATE_16K = 16000;
    public static final int SAMPLE_RATE_8K = 8000;
    public static final int VAD_EOS_DEFAULT = 2000;
    private final String accent;
    private final String domain;
    private final boolean enablePunctuation;
    private final boolean enableTranslation;
    private final String language;
    private final int sampleRate;
    private final String targetLanguage;
    private final int vadEos;

    public /* synthetic */ AsrConfig(String str, String str2, String str3, int i10, int i11, boolean z10, boolean z11, String str4, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? LANGUAGE_CHINESE : str, (i12 & 2) != 0 ? DOMAIN_IAT : str2, (i12 & 4) != 0 ? ACCENT_MANDARIN : str3, (i12 & 8) != 0 ? 16000 : i10, (i12 & 16) != 0 ? 2000 : i11, (i12 & 32) != 0 ? false : z10, (i12 & 64) != 0 ? true : z11, (i12 & 128) != 0 ? null : str4);
    }

    public static /* synthetic */ AsrConfig copy$default(AsrConfig asrConfig, String str, String str2, String str3, int i10, int i11, boolean z10, boolean z11, String str4, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = asrConfig.language;
        }
        if ((i12 & 2) != 0) {
            str2 = asrConfig.domain;
        }
        if ((i12 & 4) != 0) {
            str3 = asrConfig.accent;
        }
        if ((i12 & 8) != 0) {
            i10 = asrConfig.sampleRate;
        }
        if ((i12 & 16) != 0) {
            i11 = asrConfig.vadEos;
        }
        if ((i12 & 32) != 0) {
            z10 = asrConfig.enablePunctuation;
        }
        if ((i12 & 64) != 0) {
            z11 = asrConfig.enableTranslation;
        }
        if ((i12 & 128) != 0) {
            str4 = asrConfig.targetLanguage;
        }
        boolean z12 = z11;
        String str5 = str4;
        int i13 = i11;
        boolean z13 = z10;
        return asrConfig.copy(str, str2, str3, i10, i13, z13, z12, str5);
    }

    public final String component1() {
        return this.language;
    }

    public final String component2() {
        return this.domain;
    }

    public final String component3() {
        return this.accent;
    }

    public final int component4() {
        return this.sampleRate;
    }

    public final int component5() {
        return this.vadEos;
    }

    public final boolean component6() {
        return this.enablePunctuation;
    }

    public final boolean component7() {
        return this.enableTranslation;
    }

    public final String component8() {
        return this.targetLanguage;
    }

    public final AsrConfig copy(String str, String str2, String str3, int i10, int i11, boolean z10, boolean z11, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new AsrConfig(str, str2, str3, i10, i11, z10, z11, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AsrConfig)) {
            return false;
        }
        AsrConfig asrConfig = (AsrConfig) obj;
        return C15526s.m79938b(this.language, asrConfig.language) && C15526s.m79938b(this.domain, asrConfig.domain) && C15526s.m79938b(this.accent, asrConfig.accent) && this.sampleRate == asrConfig.sampleRate && this.vadEos == asrConfig.vadEos && this.enablePunctuation == asrConfig.enablePunctuation && this.enableTranslation == asrConfig.enableTranslation && C15526s.m79938b(this.targetLanguage, asrConfig.targetLanguage);
    }

    public final String getAccent() {
        return this.accent;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final boolean getEnablePunctuation() {
        return this.enablePunctuation;
    }

    public final boolean getEnableTranslation() {
        return this.enableTranslation;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final int getSampleRate() {
        return this.sampleRate;
    }

    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    public final int getVadEos() {
        return this.vadEos;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.language.hashCode() * 31) + this.domain.hashCode()) * 31) + this.accent.hashCode()) * 31) + Integer.hashCode(this.sampleRate)) * 31) + Integer.hashCode(this.vadEos)) * 31) + Boolean.hashCode(this.enablePunctuation)) * 31) + Boolean.hashCode(this.enableTranslation)) * 31;
        String str = this.targetLanguage;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "AsrConfig(language=" + this.language + ", domain=" + this.domain + ", accent=" + this.accent + ", sampleRate=" + this.sampleRate + ", vadEos=" + this.vadEos + ", enablePunctuation=" + this.enablePunctuation + ", enableTranslation=" + this.enableTranslation + ", targetLanguage=" + this.targetLanguage + ")";
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public AsrConfig(String str, String str2, String str3, int i10, int i11, boolean z10, boolean z11, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.language = str;
        this.domain = str2;
        this.accent = str3;
        this.sampleRate = i10;
        this.vadEos = i11;
        this.enablePunctuation = z10;
        this.enableTranslation = z11;
        this.targetLanguage = str4;
    }

    public AsrConfig() {
        this(null, null, null, 0, 0, false, false, null, 255, null);
    }
}
