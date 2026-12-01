package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.tts.s */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8096s implements InterfaceC8114v {

    /* JADX INFO: renamed from: a */
    public C8108u f39218a;

    public AbstractC8096s(C8108u c8108u) {
        this.f39218a = c8108u;
    }

    @Override // com.baidu.tts.InterfaceC8114v
    /* JADX INFO: renamed from: a */
    public void mo43015a(InterfaceC8079p interfaceC8079p) {
        C8108u c8108u = this.f39218a;
        if (c8108u.f39092d == null) {
            c8108u.f39092d = new ArrayList();
        }
        if (c8108u.f39092d.contains(interfaceC8079p)) {
            return;
        }
        c8108u.f39092d.add(interfaceC8079p);
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public TtsError create() {
        return null;
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void destroy() {
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int freeCustomResource(C8113u4 c8113u4) {
        return this.f39218a.f39091c.mo42827a(c8113u4);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadCustomResource(C8113u4 c8113u4) {
        return this.f39218a.f39091c.mo42835b(c8113u4);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadEnglishModel(C8119v4 c8119v4) {
        return this.f39218a.f39091c.mo42828a(c8119v4);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadModel(C8125w4 c8125w4) {
        return this.f39218a.f39091c.mo42829a(c8125w4);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadSuitedModel(HashMap<String, String> map) {
        return this.f39218a.f39091c.mo42830a(map);
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void pause() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void resume() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void start() {
    }

    @Override // com.baidu.tts.InterfaceC8039i3
    public void stop() {
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public abstract void synthesize(C8139y4 c8139y4);
}
