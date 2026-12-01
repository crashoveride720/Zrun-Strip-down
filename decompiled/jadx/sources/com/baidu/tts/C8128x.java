package com.baidu.tts;

/* JADX INFO: renamed from: com.baidu.tts.x */
/* JADX INFO: loaded from: classes3.dex */
public class C8128x extends AbstractC8096s {
    public C8128x(C8108u c8108u) {
        super(c8108u);
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        this.f39218a.m43042l();
        this.f39218a.m43041k();
        C8108u c8108u = this.f39218a;
        c8108u.f39093e = c8108u.f39274g;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8039i3
    public void resume() {
        this.f39218a.getClass();
        C8108u c8108u = this.f39218a;
        c8108u.f39093e = c8108u.f39276i;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        this.f39218a.m43042l();
        C8108u c8108u = this.f39218a;
        c8108u.f39093e = c8108u.f39275h;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public void synthesize(C8139y4 c8139y4) {
        stop();
        if (this.f39218a.f39093e != this) {
            this.f39218a.f39093e.synthesize(c8139y4);
        }
    }
}
