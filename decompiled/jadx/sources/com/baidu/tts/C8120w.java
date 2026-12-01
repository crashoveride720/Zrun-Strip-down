package com.baidu.tts;

import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.baidu.tts.w */
/* JADX INFO: loaded from: classes3.dex */
public class C8120w extends AbstractC8096s {
    public C8120w(C8108u c8108u) {
        super(c8108u);
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        this.f39218a.m43041k();
        C8108u c8108u = this.f39218a;
        c8108u.f39093e = c8108u.f39274g;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8039i3
    public void start() {
        C8108u c8108u = this.f39218a;
        c8108u.getClass();
        c8108u.f39273f = Executors.newSingleThreadExecutor(new ThreadFactoryC7983a3("bdtts-EngineExecutorPoolThread"));
        C8108u c8108u2 = this.f39218a;
        c8108u2.f39093e = c8108u2.f39276i;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public void synthesize(C8139y4 c8139y4) {
        start();
        if (this.f39218a.f39093e != this) {
            this.f39218a.f39093e.synthesize(c8139y4);
        }
    }
}
