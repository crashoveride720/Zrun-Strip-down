package com.baidu.tts;

import com.baidu.tts.aop.tts.TtsError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.tts.q */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8085q extends AbstractC8032h3 implements InterfaceC8114v {

    /* JADX INFO: renamed from: c */
    public AbstractC7980a0 f39091c;

    /* JADX INFO: renamed from: d */
    public List<InterfaceC8079p> f39092d = new ArrayList();

    /* JADX INFO: renamed from: e */
    public volatile AbstractC8096s f39093e;

    @Override // com.baidu.tts.InterfaceC8114v
    /* JADX INFO: renamed from: a */
    public void mo43015a(InterfaceC8079p interfaceC8079p) {
        this.f39093e.mo43015a(interfaceC8079p);
    }

    /* JADX INFO: renamed from: b */
    public void m43016b(C8133x4 c8133x4) {
        c8133x4.f39435a = EnumC8076o2.SYN_ERROR;
        List<InterfaceC8079p> list = this.f39092d;
        if (list != null) {
            for (InterfaceC8079p interfaceC8079p : list) {
                if (interfaceC8079p != null) {
                    interfaceC8079p.onError(c8133x4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m43017c(C8133x4 c8133x4) {
        if (m42930b()) {
            if (c8133x4 == null) {
                c8133x4 = new C8133x4();
            }
            c8133x4.f39435a = EnumC8076o2.SYN_FINISH;
            List<InterfaceC8079p> list = this.f39092d;
            if (list != null) {
                for (InterfaceC8079p interfaceC8079p : list) {
                    if (interfaceC8079p != null) {
                        interfaceC8079p.onSynthesizeFinished(c8133x4);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m43018d(C8133x4 c8133x4) {
        if (c8133x4 == null) {
            c8133x4 = new C8133x4();
        }
        c8133x4.f39435a = EnumC8076o2.SYN_STOP;
        List<InterfaceC8079p> list = this.f39092d;
        if (list != null) {
            for (InterfaceC8079p interfaceC8079p : list) {
                if (interfaceC8079p != null) {
                    interfaceC8079p.mo42853a(c8133x4);
                }
            }
        }
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: e */
    public TtsError mo42933e() {
        return this.f39093e.create();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: f */
    public void mo42934f() {
        this.f39093e.destroy();
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int freeCustomResource(C8113u4 c8113u4) {
        return this.f39093e.freeCustomResource(c8113u4);
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: g */
    public void mo42935g() {
        this.f39093e.pause();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: h */
    public void mo42936h() {
        this.f39093e.resume();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: i */
    public void mo42937i() {
        this.f39093e.start();
    }

    @Override // com.baidu.tts.AbstractC8032h3
    /* JADX INFO: renamed from: j */
    public void mo42938j() {
        this.f39093e.stop();
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadCustomResource(C8113u4 c8113u4) {
        return this.f39093e.loadCustomResource(c8113u4);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadEnglishModel(C8119v4 c8119v4) {
        return this.f39093e.loadEnglishModel(c8119v4);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadModel(C8125w4 c8125w4) {
        return this.f39093e.loadModel(c8125w4);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public int loadSuitedModel(HashMap<String, String> map) {
        return this.f39093e.loadSuitedModel(map);
    }

    @Override // com.baidu.tts.InterfaceC8114v
    public void synthesize(C8139y4 c8139y4) {
        this.f39093e.synthesize(c8139y4);
    }
}
