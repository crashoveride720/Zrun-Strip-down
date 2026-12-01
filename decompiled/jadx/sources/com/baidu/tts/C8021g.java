package com.baidu.tts;

import com.baidu.tts.aop.ttslistener.TtsListener;

/* JADX INFO: renamed from: com.baidu.tts.g */
/* JADX INFO: loaded from: classes3.dex */
public class C8021g {

    /* JADX INFO: renamed from: a */
    public InterfaceC7986b f38825a;

    /* JADX INFO: renamed from: a */
    public void m42924a(TtsListener ttsListener) {
        C8014f c8014f = (C8014f) this.f38825a;
        c8014f.f38784c = ttsListener;
        InterfaceC8114v interfaceC8114v = c8014f.f38782a;
        if (c8014f.f38785d == null) {
            c8014f.f38785d = new C7993c(c8014f);
        }
        interfaceC8114v.mo43015a(c8014f.f38785d);
        InterfaceC8056l0 interfaceC8056l0 = c8014f.f38783b;
        if (c8014f.f38786e == null) {
            c8014f.f38786e = new C8000d(c8014f);
        }
        interfaceC8056l0.mo42962a(c8014f.f38786e);
    }
}
