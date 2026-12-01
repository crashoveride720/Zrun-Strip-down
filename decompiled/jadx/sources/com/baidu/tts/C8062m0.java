package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.m0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8062m0 extends AbstractC8050k0 {
    public C8062m0(C8080p0 c8080p0) {
        super(c8080p0);
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42961a() {
        C8080p0 c8080p0 = this.f38934a;
        c8080p0.getClass();
        c8080p0.f39070e = new C8002d1(200, "bdtts-PlayExecutorPoolThread", new C8002d1.a());
        C8103t0 c8103t0 = (C8103t0) this.f38934a.f39071f;
        c8103t0.getClass();
        try {
            if (c8103t0.f39237b != null) {
                c8103t0.f39237b.play();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        C8080p0 c8080p1 = this.f38934a;
        c8080p1.f38908d = c8080p1.f39074i;
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        this.f38934a.m43006k();
        C8080p0 c8080p0 = this.f38934a;
        c8080p0.f38908d = c8080p0.f39072g;
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8039i3
    public void start() {
        C8080p0 c8080p0 = this.f38934a;
        c8080p0.getClass();
        c8080p0.f39070e = new C8002d1(200, "bdtts-PlayExecutorPoolThread", new C8002d1.a());
        C8080p0 c8080p1 = this.f38934a;
        c8080p1.f38908d = c8080p1.f39074i;
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42963a(C8133x4 c8133x4) {
        mo42961a();
        if (this.f38934a.f38908d != this) {
            this.f38934a.mo42963a(c8133x4);
        }
    }
}
