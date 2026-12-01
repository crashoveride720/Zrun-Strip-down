package com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint;

import com.baidu.navisdk.module.routeresultbase.logic.longdistance.InterfaceC5287a;
import com.baidu.nplatform.comapi.basestruct.C7505c;

/* JADX INFO: renamed from: com.baidu.navisdk.module.routeresultbase.logic.longdistance.checkpoint.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5290a implements InterfaceC5287a {

    /* JADX INFO: renamed from: a */
    public String f25798a = null;

    /* JADX INFO: renamed from: b */
    public int f25799b = 0;

    /* JADX INFO: renamed from: c */
    public int f25800c = 0;

    /* JADX INFO: renamed from: d */
    public C7505c f25801d = null;

    /* JADX INFO: renamed from: e */
    public boolean f25802e = true;

    /* JADX INFO: renamed from: a */
    public void m25154a(InterfaceC5287a interfaceC5287a) {
        if (interfaceC5287a instanceof C5290a) {
            C5290a c5290a = (C5290a) interfaceC5287a;
            this.f25798a = c5290a.f25798a;
            this.f25799b = c5290a.f25799b;
            this.f25800c = c5290a.f25800c;
            C7505c c7505c = c5290a.f25801d;
            if (c7505c != null) {
                this.f25801d = new C7505c(c7505c.m39801c(), c5290a.f25801d.m39802d());
            }
        }
    }

    public String toString() {
        return String.format("%s,%d,%d,%b", this.f25798a, Integer.valueOf(this.f25799b), Integer.valueOf(this.f25800c), Boolean.valueOf(this.f25802e));
    }
}
