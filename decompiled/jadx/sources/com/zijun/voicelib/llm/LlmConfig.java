package com.zijun.voicelib.llm;

import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: loaded from: classes5.dex */
public final class LlmConfig {
    public static final Companion Companion = new Companion(null);
    public static final String DOMAIN_GENERAL_V20 = "generalv2";
    public static final String DOMAIN_GENERAL_V30 = "generalv3";
    public static final String DOMAIN_GENERAL_V35 = "generalv3.5";
    public static final int MAX_TOKENS_DEFAULT = 200;
    public static final int MAX_TOKENS_MAX = 4096;
    public static final int MAX_TOKENS_MIN = 1;
    public static final int MEMORY_WINDOW_DEFAULT = 5;
    public static final float TEMPERATURE_DEFAULT = 0.5f;
    public static final float TEMPERATURE_MAX = 1.0f;
    public static final float TEMPERATURE_MIN = 0.0f;
    public static final int TOP_K_DEFAULT = 4;
    public static final int TOP_K_MAX = 6;
    public static final int TOP_K_MIN = 1;
    private final String domain;
    private final int maxTokens;
    private final int memoryWindowSize;
    private final String promptPrefix;
    private final float temperature;
    private final int topK;

    public /* synthetic */ LlmConfig(String str, float f10, int i10, int i11, int i12, String str2, int i13, C15509j c15509j) {
        this((i13 & 1) != 0 ? DOMAIN_GENERAL_V35 : str, (i13 & 2) != 0 ? 0.5f : f10, (i13 & 4) != 0 ? 200 : i10, (i13 & 8) != 0 ? 4 : i11, (i13 & 16) != 0 ? 5 : i12, (i13 & 32) != 0 ? null : str2);
    }

    public static /* synthetic */ LlmConfig copy$default(LlmConfig llmConfig, String str, float f10, int i10, int i11, int i12, String str2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = llmConfig.domain;
        }
        if ((i13 & 2) != 0) {
            f10 = llmConfig.temperature;
        }
        if ((i13 & 4) != 0) {
            i10 = llmConfig.maxTokens;
        }
        if ((i13 & 8) != 0) {
            i11 = llmConfig.topK;
        }
        if ((i13 & 16) != 0) {
            i12 = llmConfig.memoryWindowSize;
        }
        if ((i13 & 32) != 0) {
            str2 = llmConfig.promptPrefix;
        }
        int i14 = i12;
        String str3 = str2;
        return llmConfig.copy(str, f10, i10, i11, i14, str3);
    }

    public final String component1() {
        return this.domain;
    }

    public final float component2() {
        return this.temperature;
    }

    public final int component3() {
        return this.maxTokens;
    }

    public final int component4() {
        return this.topK;
    }

    public final int component5() {
        return this.memoryWindowSize;
    }

    public final String component6() {
        return this.promptPrefix;
    }

    public final LlmConfig copy(String str, float f10, int i10, int i11, int i12, String str2) {
        str.getClass();
        return new LlmConfig(str, f10, i10, i11, i12, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LlmConfig)) {
            return false;
        }
        LlmConfig llmConfig = (LlmConfig) obj;
        return C15526s.m79938b(this.domain, llmConfig.domain) && Float.compare(this.temperature, llmConfig.temperature) == 0 && this.maxTokens == llmConfig.maxTokens && this.topK == llmConfig.topK && this.memoryWindowSize == llmConfig.memoryWindowSize && C15526s.m79938b(this.promptPrefix, llmConfig.promptPrefix);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getMaxTokens() {
        return this.maxTokens;
    }

    public final int getMemoryWindowSize() {
        return this.memoryWindowSize;
    }

    public final String getPromptPrefix() {
        return this.promptPrefix;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final int getTopK() {
        return this.topK;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.domain.hashCode() * 31) + Float.hashCode(this.temperature)) * 31) + Integer.hashCode(this.maxTokens)) * 31) + Integer.hashCode(this.topK)) * 31) + Integer.hashCode(this.memoryWindowSize)) * 31;
        String str = this.promptPrefix;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LlmConfig(domain=" + this.domain + ", temperature=" + this.temperature + ", maxTokens=" + this.maxTokens + ", topK=" + this.topK + ", memoryWindowSize=" + this.memoryWindowSize + ", promptPrefix=" + this.promptPrefix + ")";
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    public LlmConfig(String str, float f10, int i10, int i11, int i12, String str2) {
        str.getClass();
        this.domain = str;
        this.temperature = f10;
        this.maxTokens = i10;
        this.topK = i11;
        this.memoryWindowSize = i12;
        this.promptPrefix = str2;
    }

    public LlmConfig() {
        this(null, TEMPERATURE_MIN, 0, 0, 0, null, 63, null);
    }
}
