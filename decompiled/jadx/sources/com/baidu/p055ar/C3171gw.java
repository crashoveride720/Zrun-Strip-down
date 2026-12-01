package com.baidu.p055ar;

import com.baidu.p055ar.recg.IOnDeviceIR;
import com.baidu.p055ar.recg.IOnDeviceIRStateChangedListener;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.ar.gw */
/* JADX INFO: loaded from: classes.dex */
public class C3171gw extends AbstractC3090e implements IOnDeviceIR {

    /* JADX INFO: renamed from: nz */
    private WeakReference<IOnDeviceIR> f15052nz;

    /* JADX INFO: renamed from: vA */
    private IOnDeviceIRStateChangedListener f15053vA;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        if (abstractC3049d instanceof IOnDeviceIR) {
            IOnDeviceIR iOnDeviceIR = (IOnDeviceIR) abstractC3049d;
            this.f15052nz = new WeakReference<>(iOnDeviceIR);
            IOnDeviceIRStateChangedListener iOnDeviceIRStateChangedListener = this.f15053vA;
            if (iOnDeviceIRStateChangedListener != null) {
                iOnDeviceIR.setStateChangedListener(iOnDeviceIRStateChangedListener);
            }
        }
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        WeakReference<IOnDeviceIR> weakReference = this.f15052nz;
        if (weakReference != null) {
            weakReference.clear();
            this.f15052nz = null;
        }
        this.f15053vA = null;
    }

    @Override // com.baidu.p055ar.recg.IOnDeviceIR
    public void retry() {
        WeakReference<IOnDeviceIR> weakReference = this.f15052nz;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.f15052nz.get().retry();
    }

    @Override // com.baidu.p055ar.recg.IOnDeviceIR
    public void setStateChangedListener(IOnDeviceIRStateChangedListener iOnDeviceIRStateChangedListener) {
        WeakReference<IOnDeviceIR> weakReference;
        this.f15053vA = iOnDeviceIRStateChangedListener;
        if (iOnDeviceIRStateChangedListener == null || (weakReference = this.f15052nz) == null || weakReference.get() == null) {
            return;
        }
        this.f15052nz.get().setStateChangedListener(this.f15053vA);
    }
}
