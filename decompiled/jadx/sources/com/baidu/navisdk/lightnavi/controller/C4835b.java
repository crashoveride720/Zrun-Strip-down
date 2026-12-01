package com.baidu.navisdk.lightnavi.controller;

import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;

/* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.controller.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4835b {

    /* JADX INFO: renamed from: b */
    private static volatile C4835b f22812b;

    /* JADX INFO: renamed from: a */
    private volatile boolean f22813a = false;

    private C4835b() {
    }

    /* JADX INFO: renamed from: c */
    public static C4835b m21777c() {
        if (f22812b == null) {
            synchronized (C4835b.class) {
                try {
                    if (f22812b == null) {
                        f22812b = new C4835b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f22812b;
    }

    /* JADX INFO: renamed from: a */
    public int m21778a(int i10) {
        return BNRouteGuider.getInstance().naviSwitchingCalcRoute(i10);
    }

    /* JADX INFO: renamed from: b */
    public void m21781b() {
        this.f22813a = false;
    }

    /* JADX INFO: renamed from: a */
    public void m21779a(boolean z10) {
        this.f22813a = z10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m21780a() {
        return this.f22813a;
    }
}
