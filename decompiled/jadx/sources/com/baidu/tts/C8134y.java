package com.baidu.tts;

import com.baidu.tts.C8108u.a;

/* JADX INFO: renamed from: com.baidu.tts.y */
/* JADX INFO: loaded from: classes3.dex */
public class C8134y extends AbstractC8096s {
    public C8134y(C8108u c8108u) {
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
    public void pause() {
        this.f39218a.getClass();
        C8108u c8108u = this.f39218a;
        c8108u.f39093e = c8108u.f39277j;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        this.f39218a.m43042l();
        C8108u c8108u = this.f39218a;
        c8108u.f39093e = c8108u.f39275h;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public void synthesize(C8139y4 c8139y4) {
        C8108u c8108u = this.f39218a;
        c8108u.f39273f.submit(c8108u.new a(c8139y4));
    }
}
