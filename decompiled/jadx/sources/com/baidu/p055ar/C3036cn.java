package com.baidu.p055ar;

import com.baidu.p055ar.cloud.ICloudIR;
import com.baidu.p055ar.cloud.ICloudIRStateChangedListener;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.ar.cn */
/* JADX INFO: loaded from: classes.dex */
public class C3036cn extends AbstractC3090e implements ICloudIR {

    /* JADX INFO: renamed from: nA */
    private ICloudIRStateChangedListener f14534nA;

    /* JADX INFO: renamed from: nz */
    private WeakReference<ICloudIR> f14535nz;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        if (abstractC3049d instanceof ICloudIR) {
            ICloudIR iCloudIR = (ICloudIR) abstractC3049d;
            this.f14535nz = new WeakReference<>(iCloudIR);
            ICloudIRStateChangedListener iCloudIRStateChangedListener = this.f14534nA;
            if (iCloudIRStateChangedListener != null) {
                iCloudIR.setStateChangedListener(iCloudIRStateChangedListener);
            }
        }
    }

    @Override // com.baidu.p055ar.cloud.ICloudIR
    public void pause() {
        WeakReference<ICloudIR> weakReference = this.f14535nz;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14535nz.get().pause();
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        WeakReference<ICloudIR> weakReference = this.f14535nz;
        if (weakReference != null) {
            weakReference.clear();
            this.f14535nz = null;
        }
        this.f14534nA = null;
    }

    @Override // com.baidu.p055ar.cloud.ICloudIR
    public void resume() {
        WeakReference<ICloudIR> weakReference = this.f14535nz;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f14535nz.get().resume();
    }

    @Override // com.baidu.p055ar.cloud.ICloudIR
    public void setStateChangedListener(ICloudIRStateChangedListener iCloudIRStateChangedListener) {
        WeakReference<ICloudIR> weakReference;
        this.f14534nA = iCloudIRStateChangedListener;
        if (iCloudIRStateChangedListener == null || (weakReference = this.f14535nz) == null || weakReference.get() == null) {
            return;
        }
        this.f14535nz.get().setStateChangedListener(this.f14534nA);
    }
}
