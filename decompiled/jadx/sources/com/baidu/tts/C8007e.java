package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8007e implements InterfaceC8079p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8014f f38727a;

    public C8007e(C8014f c8014f) {
        this.f38727a = c8014f;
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
        if (C8014f.m42912a(this.f38727a, c8133x4)) {
            this.f38727a.f38783b.mo42963a(c8133x4);
        }
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeFinished(C8133x4 c8133x4) {
        if (C8014f.m42912a(this.f38727a, c8133x4)) {
            this.f38727a.f38783b.mo42963a(c8133x4);
        }
    }

    @Override // com.baidu.tts.InterfaceC8079p
    public void onSynthesizeStart(C8133x4 c8133x4) {
        if (C8014f.m42912a(this.f38727a, c8133x4)) {
            this.f38727a.f38783b.mo42963a(c8133x4);
        }
    }
}
