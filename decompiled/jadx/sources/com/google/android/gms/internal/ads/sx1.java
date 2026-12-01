package com.google.android.gms.internal.ads;

import p680vd.InterfaceC19326a;
import p756yd.InterfaceC20626c0;
import p756yd.InterfaceC20629e;

/* JADX INFO: loaded from: classes4.dex */
public final class sx1 extends cx1 implements gn1 {

    /* JADX INFO: renamed from: f */
    public gn1 f56681f;

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: E */
    public final synchronized void mo47612E() {
        gn1 gn1Var = this.f56681f;
        if (gn1Var != null) {
            gn1Var.mo47612E();
        }
    }

    @Override // com.google.android.gms.internal.ads.gn1
    /* JADX INFO: renamed from: T */
    public final synchronized void mo47621T() {
        gn1 gn1Var = this.f56681f;
        if (gn1Var != null) {
            gn1Var.mo47621T();
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m55909e(InterfaceC19326a interfaceC19326a, t90 t90Var, InterfaceC20626c0 interfaceC20626c0, v90 v90Var, InterfaceC20629e interfaceC20629e, gn1 gn1Var) throws Throwable {
        try {
            try {
                super.m47975a(interfaceC19326a, t90Var, interfaceC20626c0, v90Var, interfaceC20629e);
                this.f56681f = gn1Var;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }
}
