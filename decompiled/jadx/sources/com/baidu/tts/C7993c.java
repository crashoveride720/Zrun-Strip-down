package com.baidu.tts;

import com.baidu.tts.aop.ttslistener.TtsListener;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: renamed from: com.baidu.tts.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7993c implements InterfaceC8079p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8014f f38552a;

    public C7993c(C8014f c8014f) {
        this.f38552a = c8014f;
    }

    @Override // com.baidu.tts.InterfaceC8079p
    /* JADX INFO: renamed from: a */
    public void mo42853a(C8133x4 c8133x4) {
        LoggerProxy.m42870d("TtsAdapter", "onSynthesizeStop");
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onError(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38552a.f38784c;
        if (ttsListener != null) {
            ttsListener.onError(c8133x4);
        }
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeDataArrived(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38552a.f38784c;
        if (ttsListener != null) {
            ttsListener.onSynthesizeDataArrived(c8133x4);
        }
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeFinished(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38552a.f38784c;
        if (ttsListener != null) {
            ttsListener.onSynthesizeFinished(c8133x4);
        }
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeStart(C8133x4 c8133x4) {
        TtsListener ttsListener = this.f38552a.f38784c;
        if (ttsListener != null) {
            ttsListener.onSynthesizeStart(c8133x4);
        }
    }
}
