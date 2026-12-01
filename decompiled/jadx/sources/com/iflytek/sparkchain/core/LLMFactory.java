package com.iflytek.sparkchain.core;

/* JADX INFO: loaded from: classes4.dex */
public class LLMFactory {
    public static LLM imageGeneration(int i10, int i11, LLMConfig lLMConfig) {
        if (lLMConfig == null) {
            lLMConfig = LLMConfig.builder();
        }
        lLMConfig.param("width", i10);
        lLMConfig.param("height", i11);
        return new LLM(EnumC10781d.IMAGE_GENERATION, lLMConfig, null);
    }

    public static LLM imageUnderstanding(LLMConfig lLMConfig, Memory memory) {
        return new LLM(EnumC10781d.IMAGE_UNDERSTANDING, lLMConfig, memory);
    }

    public static LLM textGeneration(LLMConfig lLMConfig, Memory memory) {
        return new LLM(EnumC10781d.TEXT_GENERATION, lLMConfig, memory);
    }

    public static LLM imageUnderstanding(LLMConfig lLMConfig) {
        return imageUnderstanding(lLMConfig, null);
    }

    public static LLM textGeneration(LLMConfig lLMConfig) {
        return textGeneration(lLMConfig, null);
    }

    public static LLM imageUnderstanding() {
        return imageUnderstanding(null, null);
    }

    public static LLM textGeneration() {
        return textGeneration(null, null);
    }

    public static LLM imageUnderstanding(Memory memory) {
        return imageUnderstanding(null, memory);
    }

    public static LLM textGeneration(Memory memory) {
        return textGeneration(null, memory);
    }

    public static LLM imageGeneration(int i10, int i11) {
        return imageGeneration(i10, i11, null);
    }

    public static LLM imageGeneration() {
        return imageGeneration(512, 512, null);
    }

    public static LLM imageGeneration(LLMConfig lLMConfig) {
        return imageGeneration(512, 512, lLMConfig);
    }
}
