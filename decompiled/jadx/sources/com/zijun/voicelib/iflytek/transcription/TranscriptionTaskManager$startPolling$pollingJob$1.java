package com.zijun.voicelib.iflytek.transcription;

import bo.InterfaceC2014e;
import no.InterfaceC16571p;
import p314eo.AbstractC13442m;
import p314eo.InterfaceC13435f;
import p739xn.C20221e0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC13435f(m71960c = "com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$startPolling$pollingJob$1", m71961f = "TranscriptionTaskManager.kt", m71962l = {224, 235}, m71963m = "invokeSuspend")
public final class TranscriptionTaskManager$startPolling$pollingJob$1 extends AbstractC13442m implements InterfaceC16571p<InterfaceC20877n0, InterfaceC2014e<? super C20221e0>, Object> {
    final /* synthetic */ String $orderId;
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TranscriptionTaskManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TranscriptionTaskManager$startPolling$pollingJob$1(TranscriptionTaskManager transcriptionTaskManager, String str, InterfaceC2014e<? super TranscriptionTaskManager$startPolling$pollingJob$1> interfaceC2014e) {
        super(2, interfaceC2014e);
        this.this$0 = transcriptionTaskManager;
        this.$orderId = str;
    }

    @Override // p314eo.AbstractC13430a
    public final InterfaceC2014e<C20221e0> create(Object obj, InterfaceC2014e<?> interfaceC2014e) {
        return new TranscriptionTaskManager$startPolling$pollingJob$1(this.this$0, this.$orderId, interfaceC2014e);
    }

    @Override // no.InterfaceC16571p
    public final Object invoke(InterfaceC20877n0 interfaceC20877n0, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        return ((TranscriptionTaskManager$startPolling$pollingJob$1) create(interfaceC20877n0, interfaceC2014e)).invokeSuspend(C20221e0.f100007a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b6 A[PHI: r0 r3 r6 r7 r9 r11 r12 r13
      0x00b6: PHI (r0v9 int) = (r0v8 int), (r0v18 int) binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r3v2 int) = (r3v1 int), (r3v0 int) binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r6v2 int) = (r6v1 int), (r6v0 int) binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r7v12 long) = (r7v11 long), (r7v13 long) binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r9v3 long) = (r9v2 long), (r9v4 long) binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r11v2 int) = (r11v1 int), (r11v5 int) binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r12v2 com.iflytek.sparkchain.core.raasr.RAASR) = (r12v1 com.iflytek.sparkchain.core.raasr.RAASR), (r12v4 com.iflytek.sparkchain.core.raasr.RAASR) binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x00b6: PHI (r13v2 com.zijun.voicelib.iflytek.transcription.TranscriptionTask) = 
      (r13v1 com.zijun.voicelib.iflytek.transcription.TranscriptionTask)
      (r13v4 com.zijun.voicelib.iflytek.transcription.TranscriptionTask)
     binds: [B:23:0x00b2, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00b2 -> B:25:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p314eo.AbstractC13430a
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zijun.voicelib.iflytek.transcription.TranscriptionTaskManager$startPolling$pollingJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
