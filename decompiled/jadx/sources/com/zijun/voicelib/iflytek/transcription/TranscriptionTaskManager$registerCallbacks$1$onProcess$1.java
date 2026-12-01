package com.zijun.voicelib.iflytek.transcription;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16571p;
import p035bp.InterfaceC2057v;
import p314eo.AbstractC13442m;
import p314eo.C13441l;
import p314eo.InterfaceC13435f;
import p467lq.C15836a;
import p614rp.C18248r0;
import p739xn.C20221e0;
import p739xn.C20234p;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$registerCallbacks$1$onProcess$1", m71961f = "TranscriptionTaskManager.kt", m71962l = {138}, m71963m = "invokeSuspend")
public final class TranscriptionTaskManager$registerCallbacks$1$onProcess$1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ double $p0;
    final /* synthetic */ String $requestId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ TranscriptionTaskManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptionTaskManager$registerCallbacks$1$onProcess$1(double d10, TranscriptionTaskManager transcriptionTaskManager, String str, InterfaceC2014e<? super TranscriptionTaskManager$registerCallbacks$1$onProcess$1> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.$p0 = d10;
        this.this$0 = transcriptionTaskManager;
        this.$requestId = str;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new TranscriptionTaskManager$registerCallbacks$1$onProcess$1(this.$p0, this.this$0, this.$requestId, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((TranscriptionTaskManager$registerCallbacks$1$onProcess$1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0070  */
    @Override // p314eo.AbstractC13430a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String orderId;
        Object objM10689f = C2524c.m10689f();
        int i10 = this.label;
        if (i10 == 0) {
            C20234p.m95621b(obj);
            int i11 = (int) this.$p0;
            C15836a.f84054a.m80962q(this.this$0.TAG).mo80953a("上传进度: requestId=" + this.$requestId + ", progress=" + i11 + "%", new Object[0]);
            TranscriptionTask transcriptionTask = (TranscriptionTask) this.this$0.tasks.get(this.$requestId);
            if (transcriptionTask == null || (orderId = transcriptionTask.getOrderId()) == null) {
                orderId = this.$requestId;
            } else {
                if (orderId.length() <= 0) {
                    orderId = null;
                }
                if (orderId == null) {
                    orderId = this.$requestId;
                }
            }
            InterfaceC2057v interfaceC2057v = this.this$0._resultEventFlow;
            TranscriptionResultEvent.UploadProgress uploadProgress = new TranscriptionResultEvent.UploadProgress(orderId, i11);
            this.L$0 = C13441l.m71974a(orderId);
            this.I$0 = i11;
            this.label = 1;
            if (interfaceC2057v.emit(uploadProgress, this) == objM10689f) {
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
