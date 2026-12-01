package com.google.android.gms.internal.ads;

import com.umeng.analytics.pro.C11759a0;

/* JADX INFO: loaded from: classes4.dex */
public final class qh5 implements sh5 {

    /* JADX INFO: renamed from: a */
    public bi5 f54997a;

    /* JADX INFO: renamed from: a */
    public static void m54704a(bi5 bi5Var, bi5 bi5Var2) {
        qh5 qh5Var = (qh5) bi5Var;
        if (qh5Var.f54997a == null) {
            qh5Var.f54997a = bi5Var2;
        } else {
            C11759a0.m64510a();
        }
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final Object mo45900p() {
        bi5 bi5Var = this.f54997a;
        if (bi5Var != null) {
            return bi5Var.mo45900p();
        }
        C11759a0.m64510a();
        return null;
    }
}
