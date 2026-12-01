package com.google.android.gms.internal.ads;

import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class d23 implements o23 {

    /* JADX INFO: renamed from: a */
    public yd1 f45683a;

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ InterfaceFutureC16850n mo45923a(p23 p23Var, n23 n23Var, Object obj) {
        return m48019c(p23Var, n23Var, null);
    }

    @Override // com.google.android.gms.internal.ads.o23
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final synchronized yd1 mo45926j() {
        return this.f45683a;
    }

    /* JADX INFO: renamed from: c */
    public final synchronized InterfaceFutureC16850n m48019c(p23 p23Var, n23 n23Var, yd1 yd1Var) {
        na1 na1VarMo48457k;
        try {
            if (yd1Var != null) {
                this.f45683a = yd1Var;
            } else {
                this.f45683a = (yd1) n23Var.mo45892a(p23Var.f54180b).mo47999H0();
            }
            na1VarMo48457k = this.f45683a.mo48457k();
        } catch (Throwable th2) {
            throw th2;
        }
        return na1VarMo48457k.m53328c(na1VarMo48457k.m53327b());
    }
}
