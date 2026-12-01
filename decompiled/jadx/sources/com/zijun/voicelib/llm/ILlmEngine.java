package com.zijun.voicelib.llm;

import bo.InterfaceC2014e;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p614rp.C18237m;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public interface ILlmEngine {

    public static final class DefaultImpls {
    }

    static /* synthetic */ Object chat$default(ILlmEngine iLlmEngine, String str, LlmConfig llmConfig, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: chat");
            return null;
        }
        if ((i10 & 2) != 0) {
            llmConfig = null;
        }
        return iLlmEngine.chat(str, llmConfig, interfaceC2014e);
    }

    static /* synthetic */ Object chatSync$default(ILlmEngine iLlmEngine, String str, LlmConfig llmConfig, InterfaceC2014e interfaceC2014e, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: chatSync");
            return null;
        }
        if ((i10 & 2) != 0) {
            llmConfig = null;
        }
        return iLlmEngine.chatSync(str, llmConfig, interfaceC2014e);
    }

    Object chat(String str, LlmConfig llmConfig, InterfaceC2014e<? super C20221e0> interfaceC2014e);

    Object chatSync(String str, LlmConfig llmConfig, InterfaceC2014e<? super String> interfaceC2014e);

    void clearHistory();

    InterfaceC2026d<LlmError> getErrorFlow();

    InterfaceC2026d<LlmResult> getResultFlow();

    InterfaceC2041k0<LlmState> getStateFlow();

    void release();

    void stop();
}
