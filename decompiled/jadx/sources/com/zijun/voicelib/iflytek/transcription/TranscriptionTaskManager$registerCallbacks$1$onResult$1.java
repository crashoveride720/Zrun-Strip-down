package com.zijun.voicelib.iflytek.transcription;

import bo.InterfaceC2014e;
import co.C2524c;
import com.iflytek.sparkchain.core.raasr.RAASR;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$registerCallbacks$1$onResult$1", m71961f = "TranscriptionTaskManager.kt", m71962l = {123}, m71963m = "invokeSuspend")
public final class TranscriptionTaskManager$registerCallbacks$1$onResult$1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ String $requestId;
    final /* synthetic */ RAASR.RaAsrResult $result;
    int label;
    final /* synthetic */ TranscriptionTaskManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptionTaskManager$registerCallbacks$1$onResult$1(TranscriptionTaskManager transcriptionTaskManager, RAASR.RaAsrResult raAsrResult, String str, InterfaceC2014e<? super TranscriptionTaskManager$registerCallbacks$1$onResult$1> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = transcriptionTaskManager;
        this.$result = raAsrResult;
        this.$requestId = str;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new TranscriptionTaskManager$registerCallbacks$1$onResult$1(this.this$0, this.$result, this.$requestId, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((TranscriptionTaskManager$registerCallbacks$1$onResult$1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM10689f = C2524c.m10689f();
        int i10 = this.label;
        if (i10 == 0) {
            C20234p.m95621b(obj);
            TranscriptionTaskManager transcriptionTaskManager = this.this$0;
            RAASR.RaAsrResult raAsrResult = this.$result;
            String str = this.$requestId;
            this.label = 1;
            if (transcriptionTaskManager.handleResult(raAsrResult, str, this) == objM10689f) {
                return objM10689f;
            }
        } else {
            if (i10 != 1) {
                C18248r0.m88772a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            C20234p.m95621b(obj);
        }
        return C20221e0.f100007a;
    }
}
