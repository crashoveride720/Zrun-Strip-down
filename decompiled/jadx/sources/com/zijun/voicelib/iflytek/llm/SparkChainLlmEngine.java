package com.zijun.voicelib.iflytek.llm;

import bo.InterfaceC2014e;
import co.C2524c;
import com.iflytek.sparkchain.core.LLM;
import com.iflytek.sparkchain.core.LLMCallbacks;
import com.iflytek.sparkchain.core.LLMConfig;
import com.iflytek.sparkchain.core.LLMError;
import com.iflytek.sparkchain.core.LLMEvent;
import com.iflytek.sparkchain.core.LLMFactory;
import com.iflytek.sparkchain.core.LLMOutput;
import com.iflytek.sparkchain.core.LLMResult;
import com.iflytek.sparkchain.core.Memory;
import com.zijun.voicelib.llm.ILlmEngine;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.voicelib.llm.LlmError;
import com.zijun.voicelib.llm.LlmResult;
import com.zijun.voicelib.llm.LlmState;
import no.InterfaceC16571p;
import p020ap.EnumC1304a;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.C13431b;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainLlmEngine implements ILlmEngine {
    private final InterfaceC2057v<LlmError> _errorFlow;
    private final InterfaceC2057v<LlmResult> _resultFlow;
    private final InterfaceC2058w<LlmState> _stateFlow;
    private LlmConfig currentConfig = new LlmConfig(null, LlmConfig.TEMPERATURE_MIN, 0, 0, 0, null, 63, null);
    private final InterfaceC2026d<LlmError> errorFlow;
    private LLM llm;
    private final SparkChainLlmEngine$llmCallbacks$1 llmCallbacks;
    private final InterfaceC2026d<LlmResult> resultFlow;
    private final InterfaceC2041k0<LlmState> stateFlow;

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.llm.SparkChainLlmEngine$chatSync$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.llm.SparkChainLlmEngine$chatSync$2", m71961f = "SparkChainLlmEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123032 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super String>, Object> {
        final /* synthetic */ LlmConfig $config;
        final /* synthetic */ String $question;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123032(LlmConfig llmConfig, String str, InterfaceC2014e<? super C123032> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$config = llmConfig;
            this.$question = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainLlmEngine.this.new C123032(this.$config, this.$question, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super String> interfaceC2014e) {
            return ((C123032) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            LLMOutput lLMOutputRun;
            String errMsg;
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            SparkChainLlmEngine sparkChainLlmEngine = SparkChainLlmEngine.this;
            LlmConfig llmConfig = this.$config;
            if (llmConfig == null) {
                llmConfig = new LlmConfig(null, LlmConfig.TEMPERATURE_MIN, 0, 0, 0, null, 63, null);
            }
            sparkChainLlmEngine.currentConfig = llmConfig;
            SparkChainLlmEngine.this._stateFlow.setValue(LlmState.THINKING);
            try {
                if (SparkChainLlmEngine.this.llm == null) {
                    SparkChainLlmEngine sparkChainLlmEngine2 = SparkChainLlmEngine.this;
                    sparkChainLlmEngine2.llm = sparkChainLlmEngine2.createLlm(sparkChainLlmEngine2.currentConfig);
                }
                LLM llm = SparkChainLlmEngine.this.llm;
                if (llm != null) {
                    SparkChainLlmEngine sparkChainLlmEngine3 = SparkChainLlmEngine.this;
                    lLMOutputRun = llm.run(sparkChainLlmEngine3.applyPromptPrefix(this.$question, sparkChainLlmEngine3.currentConfig));
                } else {
                    lLMOutputRun = null;
                }
                if (lLMOutputRun == null || lLMOutputRun.getErrCode() != 0) {
                    SparkChainLlmEngine.this._stateFlow.setValue(LlmState.ERROR);
                    SparkChainLlmEngine.this._errorFlow.mo8667b(new LlmError(lLMOutputRun != null ? lLMOutputRun.getErrCode() : 3001, (lLMOutputRun == null || (errMsg = lLMOutputRun.getErrMsg()) == null) ? "LLM sync chat failed" : errMsg, null, 4, null));
                    return "";
                }
                SparkChainLlmEngine.this._stateFlow.setValue(LlmState.COMPLETED);
                String content = lLMOutputRun.getContent();
                return content == null ? "" : content;
            } catch (Exception e10) {
                SparkChainLlmEngine.this._stateFlow.setValue(LlmState.ERROR);
                InterfaceC2057v interfaceC2057v = SparkChainLlmEngine.this._errorFlow;
                String message = e10.getMessage();
                interfaceC2057v.mo8667b(new LlmError(3001, message == null ? "LLM sync chat failed" : message, null, 4, null));
                return "";
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [com.zijun.voicelib.iflytek.llm.SparkChainLlmEngine$llmCallbacks$1] */
    public SparkChainLlmEngine() {
        EnumC1304a enumC1304a = EnumC1304a.DROP_OLDEST;
        InterfaceC2057v<LlmResult> interfaceC2057vM8675a = C2025c0.m8675a(0, 20, enumC1304a);
        this._resultFlow = interfaceC2057vM8675a;
        this.resultFlow = C2030f.m8695a(interfaceC2057vM8675a);
        InterfaceC2057v<LlmError> interfaceC2057vM8675a2 = C2025c0.m8675a(0, 5, enumC1304a);
        this._errorFlow = interfaceC2057vM8675a2;
        this.errorFlow = C2030f.m8695a(interfaceC2057vM8675a2);
        InterfaceC2058w<LlmState> interfaceC2058wM8759a = C2045m0.m8759a(LlmState.IDLE);
        this._stateFlow = interfaceC2058wM8759a;
        this.stateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        this.llmCallbacks = new LLMCallbacks() { // from class: com.zijun.voicelib.iflytek.llm.SparkChainLlmEngine$llmCallbacks$1
            @Override // com.iflytek.sparkchain.core.LLMCallbacks
            public void onLLMError(LLMError lLMError, Object obj) {
                if (lLMError == null) {
                    return;
                }
                this.this$0._stateFlow.setValue(LlmState.ERROR);
                InterfaceC2057v interfaceC2057v = this.this$0._errorFlow;
                int errCode = lLMError.getErrCode();
                String errMsg = lLMError.getErrMsg();
                if (errMsg == null) {
                    errMsg = "Unknown LLM error";
                }
                interfaceC2057v.mo8667b(new LlmError(errCode, errMsg, lLMError.getSid()));
            }

            @Override // com.iflytek.sparkchain.core.LLMCallbacks
            public void onLLMEvent(LLMEvent lLMEvent, Object obj) {
            }

            @Override // com.iflytek.sparkchain.core.LLMCallbacks
            public void onLLMResult(LLMResult lLMResult, Object obj) {
                if (lLMResult == null) {
                    return;
                }
                String content = lLMResult.getContent();
                if (content == null) {
                    content = "";
                }
                String str = content;
                boolean z10 = lLMResult.getStatus() == 2;
                this.this$0._resultFlow.mo8667b(new LlmResult(str, true, z10, lLMResult.getTotalTokens(), lLMResult.getSid()));
                if (z10) {
                    this.this$0._stateFlow.setValue(LlmState.COMPLETED);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String applyPromptPrefix(String str, LlmConfig llmConfig) {
        String promptPrefix = llmConfig.getPromptPrefix();
        if (promptPrefix == null || promptPrefix.length() == 0) {
            return str;
        }
        return promptPrefix + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LLM createLlm(LlmConfig llmConfig) {
        LLM llmTextGeneration = LLMFactory.textGeneration(LLMConfig.builder().domain(llmConfig.getDomain()).temperature(llmConfig.getTemperature()).maxToken(llmConfig.getMaxTokens()).topK(llmConfig.getTopK()), Memory.windowMemory(llmConfig.getMemoryWindowSize()));
        llmTextGeneration.getClass();
        return llmTextGeneration;
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public Object chat(String str, LlmConfig llmConfig, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM97842g = C20842g.m97842g(C20834e1.m97804b(), new C123022(llmConfig, str, null), interfaceC2014e);
        return objM97842g == C2524c.m10689f() ? objM97842g : C20221e0.f100007a;
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public Object chatSync(String str, LlmConfig llmConfig, InterfaceC2014e<? super String> interfaceC2014e) {
        return C20842g.m97842g(C20834e1.m97804b(), new C123032(llmConfig, str, null), interfaceC2014e);
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public void clearHistory() {
        try {
            LLM llm = this.llm;
            if (llm != null) {
                llm.clearHistory();
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public InterfaceC2026d<LlmError> getErrorFlow() {
        return this.errorFlow;
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public InterfaceC2026d<LlmResult> getResultFlow() {
        return this.resultFlow;
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public InterfaceC2041k0<LlmState> getStateFlow() {
        return this.stateFlow;
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public void release() {
        stop();
        this.llm = null;
        this._stateFlow.setValue(LlmState.IDLE);
    }

    @Override // com.zijun.voicelib.llm.ILlmEngine
    public void stop() {
        try {
            LLM llm = this.llm;
            if (llm != null) {
                llm.stop();
            }
        } catch (Exception unused) {
        }
        this._stateFlow.setValue(LlmState.IDLE);
    }

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.llm.SparkChainLlmEngine$chat$2 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.llm.SparkChainLlmEngine$chat$2", m71961f = "SparkChainLlmEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123022 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super Object>, Object> {
        final /* synthetic */ LlmConfig $config;
        final /* synthetic */ String $question;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123022(LlmConfig llmConfig, String str, InterfaceC2014e<? super C123022> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$config = llmConfig;
            this.$question = str;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainLlmEngine.this.new C123022(this.$config, this.$question, interfaceC2014e);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<Object> interfaceC2014e) {
            return ((C123022) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            int iArun;
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            SparkChainLlmEngine sparkChainLlmEngine = SparkChainLlmEngine.this;
            LlmConfig llmConfig = this.$config;
            if (llmConfig == null) {
                llmConfig = new LlmConfig(null, LlmConfig.TEMPERATURE_MIN, 0, 0, 0, null, 63, null);
            }
            sparkChainLlmEngine.currentConfig = llmConfig;
            SparkChainLlmEngine.this._stateFlow.setValue(LlmState.THINKING);
            try {
                if (SparkChainLlmEngine.this.llm == null) {
                    SparkChainLlmEngine sparkChainLlmEngine2 = SparkChainLlmEngine.this;
                    sparkChainLlmEngine2.llm = sparkChainLlmEngine2.createLlm(sparkChainLlmEngine2.currentConfig);
                }
                LLM llm = SparkChainLlmEngine.this.llm;
                if (llm != null) {
                    llm.registerLLMCallbacks(SparkChainLlmEngine.this.llmCallbacks);
                }
                LLM llm2 = SparkChainLlmEngine.this.llm;
                if (llm2 != null) {
                    SparkChainLlmEngine sparkChainLlmEngine3 = SparkChainLlmEngine.this;
                    iArun = llm2.arun(sparkChainLlmEngine3.applyPromptPrefix(this.$question, sparkChainLlmEngine3.currentConfig));
                } else {
                    iArun = -1;
                }
                if (iArun != 0) {
                    SparkChainLlmEngine.this._stateFlow.setValue(LlmState.ERROR);
                    SparkChainLlmEngine.this._errorFlow.mo8667b(new LlmError(3001, "LLM chat failed with code: " + iArun, null, 4, null));
                }
                return C20221e0.f100007a;
            } catch (Exception e10) {
                SparkChainLlmEngine.this._stateFlow.setValue(LlmState.ERROR);
                InterfaceC2057v interfaceC2057v = SparkChainLlmEngine.this._errorFlow;
                String message = e10.getMessage();
                if (message == null) {
                    message = "LLM chat failed";
                }
                return C13431b.m71954a(interfaceC2057v.mo8667b(new LlmError(3001, message, null, 4, null)));
            }
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super Object> interfaceC2014e) {
            return invoke2(interfaceC20877n0, (InterfaceC2014e<Object>) interfaceC2014e);
        }
    }
}
