package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.o0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8074o0 implements InterfaceC8029h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8080p0 f39053a;

    public C8074o0(C8080p0 c8080p0) {
        this.f39053a = c8080p0;
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayFinished(C8133x4 c8133x4) {
        InterfaceC8029h0 interfaceC8029h0;
        C8080p0 c8080p0 = this.f39053a;
        if (!c8080p0.m42930b() || (interfaceC8029h0 = c8080p0.f38907c) == null) {
            return;
        }
        interfaceC8029h0.onPlayFinished(c8133x4);
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayLipData(C8133x4 c8133x4) {
        InterfaceC8029h0 interfaceC8029h0;
        C8080p0 c8080p0 = this.f39053a;
        if (!c8080p0.m42930b() || (interfaceC8029h0 = c8080p0.f38907c) == null) {
            return;
        }
        interfaceC8029h0.onPlayLipData(c8133x4);
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayProgressUpdate(C8133x4 c8133x4) {
        InterfaceC8029h0 interfaceC8029h0;
        C8080p0 c8080p0 = this.f39053a;
        if (!c8080p0.m42930b() || (interfaceC8029h0 = c8080p0.f38907c) == null) {
            return;
        }
        interfaceC8029h0.onPlayProgressUpdate(c8133x4);
    }

    @Override // com.baidu.tts.InterfaceC8029h0
    public void onPlayStart(C8133x4 c8133x4) {
        InterfaceC8029h0 interfaceC8029h0;
        C8080p0 c8080p0 = this.f39053a;
        if (!c8080p0.m42930b() || (interfaceC8029h0 = c8080p0.f38907c) == null) {
            return;
        }
        interfaceC8029h0.onPlayStart(c8133x4);
    }
}
