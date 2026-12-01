package com.baidu.p055ar;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.baidu.ar.ge */
/* JADX INFO: loaded from: classes.dex */
public class C3153ge {

    /* JADX INFO: renamed from: uw */
    private static volatile C3153ge f14991uw;

    /* JADX INFO: renamed from: ux */
    private int f14992ux = -1;

    /* JADX INFO: renamed from: uy */
    private Set<InterfaceC3152gd> f14993uy = new HashSet();

    private C3153ge() {
    }

    /* JADX INFO: renamed from: ew */
    public static C3153ge m13827ew() {
        if (f14991uw == null) {
            synchronized (C3153ge.class) {
                try {
                    if (f14991uw == null) {
                        f14991uw = new C3153ge();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f14991uw;
    }

    /* JADX INFO: renamed from: F */
    public void m13828F(int i10) {
        this.f14992ux = i10;
        C3264kf.m14459c("MultEngineManager", "setupEngine sdkType:" + i10 + " " + this.f14993uy.size());
        Set<InterfaceC3152gd> set = this.f14993uy;
        if (set == null || set.isEmpty()) {
            return;
        }
        for (InterfaceC3152gd interfaceC3152gd : this.f14993uy) {
            if (interfaceC3152gd != null) {
                interfaceC3152gd.onEngineCreate(i10);
            }
        }
    }

    /* JADX INFO: renamed from: ex */
    public void m13829ex() {
        C3264kf.m14459c("MultEngineManager", "clearListeners");
        this.f14993uy.clear();
    }

    /* JADX INFO: renamed from: ey */
    public boolean m13830ey() {
        return this.f14992ux == 2;
    }

    public void release() {
        C3264kf.m14459c("MultEngineManager", "release");
        this.f14992ux = -1;
        m13829ex();
    }
}
