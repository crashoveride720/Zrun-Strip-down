package com.baidu.p055ar;

import com.baidu.p055ar.digital.IDigital;
import com.baidu.p055ar.digital.IDigitalListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.ar.dl */
/* JADX INFO: loaded from: classes.dex */
public class C3070dl extends AbstractC3090e implements IDigital {

    /* JADX INFO: renamed from: pc */
    private IDigitalListener f14671pc;

    /* JADX INFO: renamed from: pt */
    private WeakReference<IDigital> f14672pt;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        if (abstractC3049d == 0) {
            WeakReference<IDigital> weakReference = this.f14672pt;
            if (weakReference != null) {
                weakReference.clear();
                this.f14672pt = null;
                return;
            }
            return;
        }
        if (abstractC3049d instanceof IDigital) {
            WeakReference<IDigital> weakReference2 = new WeakReference<>((IDigital) abstractC3049d);
            this.f14672pt = weakReference2;
            weakReference2.get().setDigitalListener(this.f14671pc);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void initDigital(HashMap<String, Object> map) {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().initDigital(map);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void playAudio(byte[] bArr) {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().playAudio(bArr);
        }
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.clear();
            this.f14672pt = null;
        }
        this.f14671pc = null;
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void sendChatMessage(String str) {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().sendChatMessage(str);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void sendReadingMessage(String str) {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().sendReadingMessage(str);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void setBlendShape(HashMap<String, Double> map) {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().setBlendShape(map);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void setDigitalListener(IDigitalListener iDigitalListener) {
        this.f14671pc = iDigitalListener;
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().setDigitalListener(this.f14671pc);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void setSkeletonData(HashMap<String, List<Double>> map) {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().setSkeletonData(map);
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void startRecord() {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().startRecord();
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void stop() {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().stop();
        }
    }

    @Override // com.baidu.p055ar.digital.IDigital
    public void stopRecord() {
        WeakReference<IDigital> weakReference = this.f14672pt;
        if (weakReference != null) {
            weakReference.get().stopRecord();
        }
    }
}
