package com.zijun.voicelib.iflytek.summarization;

import bo.InterfaceC2014e;
import co.C2524c;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.ILlmEngine;
import com.zijun.voicelib.llm.LlmConfig;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.summarization.RecordSummarizationManager$startSummarization$1$response$1", m71961f = "RecordSummarizationManager.kt", m71962l = {UMErrorCode.E_UM_BE_ERROR_WORK_MODE}, m71963m = "invokeSuspend")
public final class RecordSummarizationManager$startSummarization$1$response$1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super String>, Object> {
    final /* synthetic */ LlmConfig $llmConfig;
    final /* synthetic */ String $prompt;
    int label;
    final /* synthetic */ RecordSummarizationManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordSummarizationManager$startSummarization$1$response$1(RecordSummarizationManager recordSummarizationManager, String str, LlmConfig llmConfig, InterfaceC2014e<? super RecordSummarizationManager$startSummarization$1$response$1> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = recordSummarizationManager;
        this.$prompt = str;
        this.$llmConfig = llmConfig;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new RecordSummarizationManager$startSummarization$1$response$1(this.this$0, this.$prompt, this.$llmConfig, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super String> interfaceC2014e) {
        return ((RecordSummarizationManager$startSummarization$1$response$1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM10689f = C2524c.m10689f();
        int i10 = this.label;
        if (i10 == 0) {
            C20234p.m95621b(obj);
            ILlmEngine iLlmEngine = this.this$0.llmEngine;
            if (iLlmEngine == null) {
                return "";
            }
            String str = this.$prompt;
            LlmConfig llmConfig = this.$llmConfig;
            this.label = 1;
            obj = iLlmEngine.chatSync(str, llmConfig, this);
            if (obj == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        String str2 = (String) obj;
        return str2 == null ? "" : str2;
    }
}
