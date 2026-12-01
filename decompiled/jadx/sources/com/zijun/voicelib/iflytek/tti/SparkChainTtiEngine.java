package com.zijun.voicelib.iflytek.tti;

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
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.voicelib.tti.ITtiEngine;
import com.zijun.voicelib.tti.TtiConfig;
import com.zijun.voicelib.tti.TtiError;
import com.zijun.voicelib.tti.TtiResult;
import com.zijun.voicelib.tti.TtiState;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;
import p035bp.C2025c0;
import p035bp.C2030f;
import p035bp.C2045m0;
import p035bp.InterfaceC2026d;
import p035bp.InterfaceC2041k0;
import p035bp.InterfaceC2057v;
import p035bp.InterfaceC2058w;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.C20834e1;
import p766yo.C20842g;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
public final class SparkChainTtiEngine implements ITtiEngine {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SparkChainTtiEngine";
    private final InterfaceC2057v<TtiError> _errorFlow;
    private final InterfaceC2057v<TtiResult> _resultFlow;
    private final InterfaceC2058w<TtiState> _stateFlow;
    private final InterfaceC2026d<TtiError> errorFlow;
    private LLM llm;
    private final SparkChainTtiEngine$llmCallbacks$1 llmCallbacks;
    private final InterfaceC2026d<TtiResult> resultFlow;
    private final InterfaceC2041k0<TtiState> stateFlow;

    /* JADX INFO: renamed from: com.zijun.voicelib.iflytek.tti.SparkChainTtiEngine$generate$4 */
    @InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.tti.SparkChainTtiEngine$generate$4", m71961f = "SparkChainTtiEngine.kt", m71962l = {}, m71963m = "invokeSuspend")
    public static final class C123164 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super TtiResult>, Object> {
        final /* synthetic */ int $height;
        final /* synthetic */ String $prompt;
        final /* synthetic */ int $timeout;
        final /* synthetic */ int $width;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C123164(int i10, int i11, String str, int i12, InterfaceC2014e<? super C123164> interfaceC2014e) {
            super(2, interfaceC2014e);
            this.$width = i10;
            this.$height = i11;
            this.$prompt = str;
            this.$timeout = i12;
        }

        @Override // p314eo.AbstractC13430a
        public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
            return SparkChainTtiEngine.this.new C123164(this.$width, this.$height, this.$prompt, this.$timeout, interfaceC2014e);
        }

        @Override // no.InterfaceC16571p
        public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super TtiResult> interfaceC2014e) {
            return ((C123164) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
        }

        @Override // p314eo.AbstractC13430a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C2524c.m10689f();
            if (this.label != 0) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
            try {
                SparkChainTtiEngine.this._stateFlow.setValue(TtiState.GENERATING);
                LLM llmImageGeneration = LLMFactory.imageGeneration(this.$width, this.$height, LLMConfig.builder().maxToken(2048).topK(4));
                SparkChainTtiEngine.this.llm = llmImageGeneration;
                C15836a.a aVar = C15836a.f84054a;
                aVar.m80962q(SparkChainTtiEngine.TAG).mo80953a("Starting image generation: prompt=" + this.$prompt + ", size=" + this.$width + "x" + this.$height, new Object[0]);
                LLMOutput lLMOutputRun = llmImageGeneration.run(this.$prompt, this.$timeout);
                if (lLMOutputRun.getErrCode() != 0) {
                    SparkChainTtiEngine.this._stateFlow.setValue(TtiState.ERROR);
                    aVar.m80962q(SparkChainTtiEngine.TAG).mo80954b("Image generation failed: code=" + lLMOutputRun.getErrCode() + ", msg=" + lLMOutputRun.getErrMsg(), new Object[0]);
                    return null;
                }
                byte[] image = lLMOutputRun.getImage();
                if (image != null) {
                    if (!(image.length == 0)) {
                        String sid = lLMOutputRun.getSid();
                        if (sid == null) {
                            sid = "";
                        }
                        TtiResult ttiResult = new TtiResult(image, sid, lLMOutputRun.getCompletionTokens(), lLMOutputRun.getPromptTokens(), lLMOutputRun.getTotalTokens());
                        SparkChainTtiEngine.this._stateFlow.setValue(TtiState.COMPLETED);
                        aVar.m80962q(SparkChainTtiEngine.TAG).mo80953a("Image generation completed: sid=" + lLMOutputRun.getSid() + ", size=" + image.length + " bytes", new Object[0]);
                        return ttiResult;
                    }
                }
                SparkChainTtiEngine.this._stateFlow.setValue(TtiState.ERROR);
                aVar.m80962q(SparkChainTtiEngine.TAG).mo80954b("Image data is empty", new Object[0]);
                return null;
            } catch (Exception e10) {
                SparkChainTtiEngine.this._stateFlow.setValue(TtiState.ERROR);
                C15836a.f84054a.m80962q(SparkChainTtiEngine.TAG).mo80955c(e10, "Image generation exception", new Object[0]);
                return null;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.zijun.voicelib.iflytek.tti.SparkChainTtiEngine$llmCallbacks$1] */
    public SparkChainTtiEngine() {
        InterfaceC2058w<TtiState> interfaceC2058wM8759a = C2045m0.m8759a(TtiState.IDLE);
        this._stateFlow = interfaceC2058wM8759a;
        this.stateFlow = C2030f.m8696b(interfaceC2058wM8759a);
        InterfaceC2057v<TtiResult> interfaceC2057vM8676b = C2025c0.m8676b(0, 1, null, 5, null);
        this._resultFlow = interfaceC2057vM8676b;
        this.resultFlow = C2030f.m8695a(interfaceC2057vM8676b);
        InterfaceC2057v<TtiError> interfaceC2057vM8676b2 = C2025c0.m8676b(0, 1, null, 5, null);
        this._errorFlow = interfaceC2057vM8676b2;
        this.errorFlow = C2030f.m8695a(interfaceC2057vM8676b2);
        this.llmCallbacks = new LLMCallbacks() { // from class: com.zijun.voicelib.iflytek.tti.SparkChainTtiEngine$llmCallbacks$1
            @Override // com.iflytek.sparkchain.core.LLMCallbacks
            public void onLLMError(LLMError lLMError, Object obj) {
                if (lLMError == null) {
                    return;
                }
                C15836a.f84054a.m80962q("SparkChainTtiEngine").mo80954b("onLLMError: code=" + lLMError.getErrCode() + ", msg=" + lLMError.getErrMsg(), new Object[0]);
                InterfaceC2057v interfaceC2057v = this.this$0._errorFlow;
                int errCode = lLMError.getErrCode();
                String errMsg = lLMError.getErrMsg();
                if (errMsg == null) {
                    errMsg = "Unknown error";
                }
                String sid = lLMError.getSid();
                if (sid == null) {
                    sid = "";
                }
                interfaceC2057v.mo8667b(new TtiError(errCode, errMsg, sid));
                this.this$0._stateFlow.setValue(TtiState.ERROR);
            }

            @Override // com.iflytek.sparkchain.core.LLMCallbacks
            public void onLLMEvent(LLMEvent lLMEvent, Object obj) {
                if (lLMEvent == null) {
                    return;
                }
                C15836a.f84054a.m80962q("SparkChainTtiEngine").mo80953a("onLLMEvent: eventId=" + lLMEvent.getEventID() + ", msg=" + lLMEvent.getEventMsg(), new Object[0]);
            }

            @Override // com.iflytek.sparkchain.core.LLMCallbacks
            public void onLLMResult(LLMResult lLMResult, Object obj) {
                if (lLMResult == null) {
                    return;
                }
                C15836a.f84054a.m80962q("SparkChainTtiEngine").mo80953a("onLLMResult: sid=" + lLMResult.getSid() + ", status=" + lLMResult.getStatus(), new Object[0]);
                byte[] image = lLMResult.getImage();
                if (image != null) {
                    if (!(image.length == 0)) {
                        String sid = lLMResult.getSid();
                        this.this$0._resultFlow.mo8667b(new TtiResult(image, sid == null ? "" : sid, lLMResult.getCompletionTokens(), lLMResult.getPromptTokens(), lLMResult.getTotalTokens()));
                        this.this$0._stateFlow.setValue(TtiState.COMPLETED);
                        return;
                    }
                }
                InterfaceC2057v interfaceC2057v = this.this$0._errorFlow;
                String sid2 = lLMResult.getSid();
                interfaceC2057v.mo8667b(new TtiError(-1, "Empty image data", sid2 != null ? sid2 : ""));
                this.this$0._stateFlow.setValue(TtiState.ERROR);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object generate(String str, int i10, int i11, int i12, InterfaceC2014e<? super TtiResult> interfaceC2014e) {
        if (C19614g0.m93923o0(str)) {
            C15836a.f84054a.m80962q(TAG).mo80959n("Prompt is blank", new Object[0]);
            return null;
        }
        if (str.length() > 1000) {
            C15836a.f84054a.m80962q(TAG).mo80959n("Prompt exceeds 1000 characters", new Object[0]);
            return null;
        }
        if (this._stateFlow.getValue() != TtiState.GENERATING) {
            return C20842g.m97842g(C20834e1.m97804b(), new C123164(i10, i11, str, i12, null), interfaceC2014e);
        }
        C15836a.f84054a.m80962q(TAG).mo80959n("Already generating, please wait", new Object[0]);
        return null;
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public void generateAsync(String str, TtiConfig ttiConfig) {
        str.getClass();
        if (C19614g0.m93923o0(str)) {
            C15836a.f84054a.m80962q(TAG).mo80959n("Prompt is blank", new Object[0]);
            this._errorFlow.mo8667b(new TtiError(-1, "Prompt is blank", null, 4, null));
            return;
        }
        if (str.length() > 1000) {
            C15836a.f84054a.m80962q(TAG).mo80959n("Prompt exceeds 1000 characters", new Object[0]);
            this._errorFlow.mo8667b(new TtiError(-2, "Prompt exceeds 1000 characters", null, 4, null));
            return;
        }
        TtiState value = this._stateFlow.getValue();
        TtiState ttiState = TtiState.GENERATING;
        if (value == ttiState) {
            C15836a.f84054a.m80962q(TAG).mo80959n("Already generating, please wait", new Object[0]);
            this._errorFlow.mo8667b(new TtiError(-3, "Already generating", null, 4, null));
            return;
        }
        try {
            this._stateFlow.setValue(ttiState);
            TtiConfig ttiConfig2 = ttiConfig == null ? new TtiConfig(0, 0, 0, LlmConfig.TEMPERATURE_MIN, 0, 0, 63, null) : ttiConfig;
            LLM llmImageGeneration = LLMFactory.imageGeneration(ttiConfig2.getWidth(), ttiConfig2.getHeight(), LLMConfig.builder().maxToken(ttiConfig2.getMaxToken()).topK(ttiConfig2.getTopK()).temperature(ttiConfig2.getTemperature()));
            this.llm = llmImageGeneration;
            llmImageGeneration.registerLLMCallbacks(this.llmCallbacks);
            C15836a.f84054a.m80962q(TAG).mo80953a("Starting async image generation: prompt=" + str + ", size=" + ttiConfig2.getWidth() + "x" + ttiConfig2.getHeight(), new Object[0]);
            int iArun = llmImageGeneration.arun(str);
            if (iArun != 0) {
                this._stateFlow.setValue(TtiState.ERROR);
                this._errorFlow.mo8667b(new TtiError(iArun, "Async call failed", null, 4, null));
            }
        } catch (Exception e10) {
            this._stateFlow.setValue(TtiState.ERROR);
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "Async image generation exception", new Object[0]);
            InterfaceC2057v<TtiError> interfaceC2057v = this._errorFlow;
            String message = e10.getMessage();
            if (message == null) {
                message = "Unknown error";
            }
            interfaceC2057v.mo8667b(new TtiError(-99, message, null, 4, null));
        }
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public InterfaceC2026d<TtiError> getErrorFlow() {
        return this.errorFlow;
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public InterfaceC2026d<TtiResult> getResultFlow() {
        return this.resultFlow;
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public InterfaceC2041k0<TtiState> getStateFlow() {
        return this.stateFlow;
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public void release() {
        try {
            stop();
            this.llm = null;
            C15836a.f84054a.m80962q(TAG).mo80953a("Engine released", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "Release failed", new Object[0]);
        }
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public void stop() {
        try {
            LLM llm = this.llm;
            if (llm != null) {
                llm.stop();
            }
            this._stateFlow.setValue(TtiState.IDLE);
            C15836a.f84054a.m80962q(TAG).mo80953a("Image generation stopped", new Object[0]);
        } catch (Exception e10) {
            C15836a.f84054a.m80962q(TAG).mo80955c(e10, "Stop failed", new Object[0]);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public Object generate(String str, int i10, int i11, InterfaceC2014e<? super TtiResult> interfaceC2014e) {
        return generate(str, i10, i11, new TtiConfig(0, 0, 0, LlmConfig.TEMPERATURE_MIN, 0, 0, 63, null).getTimeout(), interfaceC2014e);
    }

    @Override // com.zijun.voicelib.tti.ITtiEngine
    public Object generate(String str, TtiConfig ttiConfig, InterfaceC2014e<? super TtiResult> interfaceC2014e) {
        if (ttiConfig == null) {
            ttiConfig = new TtiConfig(0, 0, 0, LlmConfig.TEMPERATURE_MIN, 0, 0, 63, null);
        }
        return generate(str, ttiConfig.getWidth(), ttiConfig.getHeight(), ttiConfig.getTimeout(), interfaceC2014e);
    }
}
