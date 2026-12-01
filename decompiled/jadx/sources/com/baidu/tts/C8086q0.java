package com.baidu.tts;

import com.baidu.tts.C8080p0.a;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: renamed from: com.baidu.tts.q0 */
/* JADX INFO: loaded from: classes3.dex */
public class C8086q0 extends AbstractC8050k0 {
    public C8086q0(C8080p0 c8080p0) {
        super(c8080p0);
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8056l0
    /* JADX INFO: renamed from: a */
    public void mo42963a(C8133x4 c8133x4) {
        C8080p0 c8080p0 = this.f38934a;
        c8080p0.f39070e.execute(c8080p0.new a(c8133x4));
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        this.f38934a.m43007l();
        this.f38934a.m43006k();
        C8080p0 c8080p0 = this.f38934a;
        c8080p0.f38908d = c8080p0.f39072g;
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8039i3
    public void pause() {
        C8103t0 c8103t0 = (C8103t0) this.f38934a.f39071f;
        c8103t0.getClass();
        LoggerProxy.m42870d("AudioTrackPlayer", "pause");
        try {
            c8103t0.f39245j = 0L;
            c8103t0.f39242g = true;
            if (c8103t0.f39237b != null) {
                c8103t0.f39237b.pause();
            }
            C8109u0 c8109u0 = c8103t0.f39244i;
            if (c8109u0 != null) {
                c8109u0.m43044a();
                c8103t0.f39244i = null;
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        C8080p0 c8080p0 = this.f38934a;
        c8080p0.f38908d = c8080p0.f39075j;
    }

    @Override // com.baidu.tts.AbstractC8050k0, com.baidu.tts.InterfaceC8039i3
    public void stop() {
        this.f38934a.m43007l();
        C8080p0 c8080p0 = this.f38934a;
        c8080p0.f38908d = c8080p0.f39073h;
    }
}
