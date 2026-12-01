package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.tts.z */
/* JADX INFO: loaded from: classes3.dex */
public class C8140z extends AbstractC8096s {
    public C8140z(C8108u c8108u) {
        super(c8108u);
    }

    /* JADX INFO: renamed from: b */
    public final void m43064b(C8133x4 c8133x4) {
        c8133x4.f39444j = C7997c3.m42859a().m42860a(EnumC8131x2.f39364W);
        this.f39218a.m43016b(c8133x4);
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        C8108u c8108u = this.f39218a;
        c8108u.getClass();
        C8084p4.m43008a();
        C8057l1 c8057l1M42978a = C8057l1.m42978a();
        if (!c8057l1M42978a.f38982m) {
            c8057l1M42978a.f38981l.start();
            c8057l1M42978a.f38982m = true;
        }
        if (c8108u.f39092d == null) {
            c8108u.f39092d = new ArrayList();
        }
        c8108u.f39091c.m42833a((InterfaceC8079p) new C8102t(c8108u));
        TtsError ttsErrorMo42831a = c8108u.f39091c.mo42831a();
        C8108u c8108u2 = this.f39218a;
        c8108u2.f39093e = c8108u2.f39275h;
        return ttsErrorMo42831a;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public int freeCustomResource(C8113u4 c8113u4) {
        m43064b(new C8133x4());
        return -1;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public int loadCustomResource(C8113u4 c8113u4) {
        m43064b(new C8133x4());
        return -1;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public int loadEnglishModel(C8119v4 c8119v4) {
        m43064b(new C8133x4());
        return -1;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public int loadModel(C8125w4 c8125w4) {
        m43064b(new C8133x4());
        return -1;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public int loadSuitedModel(HashMap<String, String> map) {
        m43064b(new C8133x4());
        return -1;
    }

    @Override // com.baidu.tts.AbstractC8096s, com.baidu.tts.InterfaceC8114v
    public void synthesize(C8139y4 c8139y4) {
        m43064b(C8133x4.m43048a(c8139y4));
    }
}
