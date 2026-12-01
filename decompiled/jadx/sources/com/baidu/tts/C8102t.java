package com.baidu.tts;

import java.util.List;

/* JADX INFO: renamed from: com.baidu.tts.t */
/* JADX INFO: loaded from: classes3.dex */
public class C8102t implements InterfaceC8079p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8108u f39236a;

    public C8102t(C8108u c8108u) {
        this.f39236a = c8108u;
    }

    @Override // com.baidu.tts.InterfaceC8079p
    /* JADX INFO: renamed from: a */
    public void mo42853a(C8133x4 c8133x4) {
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onError(C8133x4 c8133x4) {
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeDataArrived(C8133x4 c8133x4) {
        C8108u c8108u = this.f39236a;
        if (c8108u.m42930b()) {
            if (c8133x4 == null) {
                c8133x4 = new C8133x4();
            }
            c8133x4.f39435a = EnumC8076o2.SYN_DATA;
            List<InterfaceC8079p> list = c8108u.f39092d;
            if (list != null) {
                for (InterfaceC8079p interfaceC8079p : list) {
                    if (interfaceC8079p != null) {
                        interfaceC8079p.onSynthesizeDataArrived(c8133x4);
                    }
                }
            }
        }
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeFinished(C8133x4 c8133x4) {
        this.f39236a.m43017c(c8133x4);
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeStart(C8133x4 c8133x4) {
    }
}
