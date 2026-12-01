package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import com.baidu.tts.aop.ttslistener.TtsListener;
import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;

/* JADX INFO: renamed from: com.baidu.tts.f */
/* JADX INFO: loaded from: classes3.dex */
public class C8014f implements InterfaceC7986b {

    /* JADX INFO: renamed from: a */
    public InterfaceC8114v f38782a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8056l0 f38783b;

    /* JADX INFO: renamed from: c */
    public TtsListener f38784c;

    /* JADX INFO: renamed from: d */
    public InterfaceC8079p f38785d;

    /* JADX INFO: renamed from: e */
    public InterfaceC8029h0 f38786e;

    /* JADX INFO: renamed from: f */
    public InterfaceC8079p f38787f;

    public C8014f(InterfaceC8114v interfaceC8114v, InterfaceC8056l0 interfaceC8056l0) {
        this.f38782a = interfaceC8114v;
        this.f38783b = interfaceC8056l0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m42912a(C8014f c8014f, C8133x4 c8133x4) {
        c8014f.getClass();
        C8139y4 c8139y4 = c8133x4.f39443i;
        if (c8139y4 == null) {
            return false;
        }
        return EnumC8099s2.SPEAK.equals(c8139y4.f39485d);
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        TtsError ttsErrorCreate = this.f38782a.create();
        this.f38783b.create();
        C8007e c8007e = new C8007e(this);
        this.f38787f = c8007e;
        this.f38782a.mo43015a(c8007e);
        return ttsErrorCreate;
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void destroy() {
        LoggerProxy.m42870d("TtsAdapter", "before engine destroy");
        this.f38782a.destroy();
        LoggerProxy.m42870d("TtsAdapter", "after engine destroy");
        this.f38783b.destroy();
        LoggerProxy.m42870d("TtsAdapter", "after player destroy");
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void pause() {
        this.f38782a.pause();
        this.f38783b.pause();
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void resume() {
        this.f38782a.resume();
        this.f38783b.resume();
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void start() {
        this.f38782a.start();
        this.f38783b.start();
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void stop() {
        LoggerProxy.m42870d("TtsAdapter", "before engine stop");
        this.f38782a.stop();
        LoggerProxy.m42870d("TtsAdapter", "after engine stop");
        this.f38783b.stop();
        LoggerProxy.m42870d("TtsAdapter", "after play stop");
    }
}
