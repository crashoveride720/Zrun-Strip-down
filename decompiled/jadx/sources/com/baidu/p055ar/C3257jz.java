package com.baidu.p055ar;

import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.baidu.ar.jz */
/* JADX INFO: loaded from: classes.dex */
public class C3257jz extends AbstractC3090e implements InterfaceC3255jx {

    /* JADX INFO: renamed from: BB */
    private InterfaceC3256jy f15442BB;

    /* JADX INFO: renamed from: nz */
    private WeakReference<InterfaceC3255jx> f15443nz;

    @Override // com.baidu.p055ar.InterfaceC3255jx
    /* JADX INFO: renamed from: a */
    public void mo14345a(InterfaceC3256jy interfaceC3256jy) {
        WeakReference<InterfaceC3255jx> weakReference;
        this.f15442BB = interfaceC3256jy;
        if (interfaceC3256jy == null || (weakReference = this.f15443nz) == null || weakReference.get() == null) {
            return;
        }
        this.f15443nz.get().mo14345a(this.f15442BB);
    }

    @Override // com.baidu.p055ar.AbstractC3090e
    public void release() {
        WeakReference<InterfaceC3255jx> weakReference = this.f15443nz;
        if (weakReference != null) {
            weakReference.clear();
            this.f15443nz = null;
        }
        this.f15442BB = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.p055ar.AbstractC3090e
    /* JADX INFO: renamed from: a */
    public void mo13331a(AbstractC3049d abstractC3049d) {
        if (abstractC3049d instanceof InterfaceC3255jx) {
            InterfaceC3255jx interfaceC3255jx = (InterfaceC3255jx) abstractC3049d;
            this.f15443nz = new WeakReference<>(interfaceC3255jx);
            InterfaceC3256jy interfaceC3256jy = this.f15442BB;
            if (interfaceC3256jy != null) {
                interfaceC3255jx.mo14345a(interfaceC3256jy);
            }
        }
    }
}
