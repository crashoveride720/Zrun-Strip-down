package com.zijun.voicelib.interpretation;

import com.zijun.voicelib.tts.TtsConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class InterpretationConfig {
    private final boolean enableAudioCollection;
    private final boolean enablePartialResults;
    private final boolean enablePunctuation;
    private final String sourceLanguage;
    private final String targetLanguage;
    private final int ttsPitch;
    private final int ttsSpeed;
    private final String ttsVoiceName;
    private final int ttsVolume;

    public /* synthetic */ InterpretationConfig(String str, String str2, boolean z10, boolean z11, String str3, int i10, int i11, int i12, boolean z12, int i13, C15509j c15509j) {
        this((i13 & 1) != 0 ? "zh-CN" : str, (i13 & 2) != 0 ? "en-US" : str2, (i13 & 4) != 0 ? true : z10, (i13 & 8) != 0 ? true : z11, (i13 & 16) != 0 ? TtsConfig.VOICE_XIAOYAN : str3, (i13 & 32) != 0 ? 50 : i10, (i13 & 64) != 0 ? 50 : i11, (i13 & 128) != 0 ? 50 : i12, (i13 & 256) != 0 ? false : z12);
    }

    public static /* synthetic */ InterpretationConfig copy$default(InterpretationConfig interpretationConfig, String str, String str2, boolean z10, boolean z11, String str3, int i10, int i11, int i12, boolean z12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = interpretationConfig.sourceLanguage;
        }
        if ((i13 & 2) != 0) {
            str2 = interpretationConfig.targetLanguage;
        }
        if ((i13 & 4) != 0) {
            z10 = interpretationConfig.enablePartialResults;
        }
        if ((i13 & 8) != 0) {
            z11 = interpretationConfig.enablePunctuation;
        }
        if ((i13 & 16) != 0) {
            str3 = interpretationConfig.ttsVoiceName;
        }
        if ((i13 & 32) != 0) {
            i10 = interpretationConfig.ttsSpeed;
        }
        if ((i13 & 64) != 0) {
            i11 = interpretationConfig.ttsPitch;
        }
        if ((i13 & 128) != 0) {
            i12 = interpretationConfig.ttsVolume;
        }
        if ((i13 & 256) != 0) {
            z12 = interpretationConfig.enableAudioCollection;
        }
        int i14 = i12;
        boolean z13 = z12;
        int i15 = i10;
        int i16 = i11;
        String str4 = str3;
        boolean z14 = z10;
        return interpretationConfig.copy(str, str2, z14, z11, str4, i15, i16, i14, z13);
    }

    public final String component1() {
        return this.sourceLanguage;
    }

    public final String component2() {
        return this.targetLanguage;
    }

    public final boolean component3() {
        return this.enablePartialResults;
    }

    public final boolean component4() {
        return this.enablePunctuation;
    }

    public final String component5() {
        return this.ttsVoiceName;
    }

    public final int component6() {
        return this.ttsSpeed;
    }

    public final int component7() {
        return this.ttsPitch;
    }

    public final int component8() {
        return this.ttsVolume;
    }

    public final boolean component9() {
        return this.enableAudioCollection;
    }

    public final InterpretationConfig copy(String str, String str2, boolean z10, boolean z11, String str3, int i10, int i11, int i12, boolean z12) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new InterpretationConfig(str, str2, z10, z11, str3, i10, i11, i12, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InterpretationConfig)) {
            return false;
        }
        InterpretationConfig interpretationConfig = (InterpretationConfig) obj;
        return C15526s.m79938b(this.sourceLanguage, interpretationConfig.sourceLanguage) && C15526s.m79938b(this.targetLanguage, interpretationConfig.targetLanguage) && this.enablePartialResults == interpretationConfig.enablePartialResults && this.enablePunctuation == interpretationConfig.enablePunctuation && C15526s.m79938b(this.ttsVoiceName, interpretationConfig.ttsVoiceName) && this.ttsSpeed == interpretationConfig.ttsSpeed && this.ttsPitch == interpretationConfig.ttsPitch && this.ttsVolume == interpretationConfig.ttsVolume && this.enableAudioCollection == interpretationConfig.enableAudioCollection;
    }

    public final boolean getEnableAudioCollection() {
        return this.enableAudioCollection;
    }

    public final boolean getEnablePartialResults() {
        return this.enablePartialResults;
    }

    public final boolean getEnablePunctuation() {
        return this.enablePunctuation;
    }

    public final String getSourceLanguage() {
        return this.sourceLanguage;
    }

    public final String getTargetLanguage() {
        return this.targetLanguage;
    }

    public final int getTtsPitch() {
        return this.ttsPitch;
    }

    public final int getTtsSpeed() {
        return this.ttsSpeed;
    }

    public final String getTtsVoiceName() {
        return this.ttsVoiceName;
    }

    public final int getTtsVolume() {
        return this.ttsVolume;
    }

    public int hashCode() {
        return (((((((((((((((this.sourceLanguage.hashCode() * 31) + this.targetLanguage.hashCode()) * 31) + Boolean.hashCode(this.enablePartialResults)) * 31) + Boolean.hashCode(this.enablePunctuation)) * 31) + this.ttsVoiceName.hashCode()) * 31) + Integer.hashCode(this.ttsSpeed)) * 31) + Integer.hashCode(this.ttsPitch)) * 31) + Integer.hashCode(this.ttsVolume)) * 31) + Boolean.hashCode(this.enableAudioCollection);
    }

    public String toString() {
        return "InterpretationConfig(sourceLanguage=" + this.sourceLanguage + ", targetLanguage=" + this.targetLanguage + ", enablePartialResults=" + this.enablePartialResults + ", enablePunctuation=" + this.enablePunctuation + ", ttsVoiceName=" + this.ttsVoiceName + ", ttsSpeed=" + this.ttsSpeed + ", ttsPitch=" + this.ttsPitch + ", ttsVolume=" + this.ttsVolume + ", enableAudioCollection=" + this.enableAudioCollection + ")";
    }

    public InterpretationConfig(String str, String str2, boolean z10, boolean z11, String str3, int i10, int i11, int i12, boolean z12) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.sourceLanguage = str;
        this.targetLanguage = str2;
        this.enablePartialResults = z10;
        this.enablePunctuation = z11;
        this.ttsVoiceName = str3;
        this.ttsSpeed = i10;
        this.ttsPitch = i11;
        this.ttsVolume = i12;
        this.enableAudioCollection = z12;
    }

    public InterpretationConfig() {
        this(null, null, false, false, null, 0, 0, 0, false, 511, null);
    }
}
