package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class bx3 implements sh5 {

    /* JADX INFO: renamed from: a */
    public final bi5 f44790a;

    /* JADX INFO: renamed from: b */
    public final bi5 f44791b;

    /* JADX INFO: renamed from: c */
    public final bi5 f44792c;

    /* JADX INFO: renamed from: d */
    public final bi5 f44793d;

    public bx3(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        this.f44790a = bi5Var;
        this.f44791b = bi5Var2;
        this.f44792c = bi5Var3;
        this.f44793d = bi5Var4;
    }

    /* JADX INFO: renamed from: a */
    public static bx3 m47388a(bi5 bi5Var, bi5 bi5Var2, bi5 bi5Var3, bi5 bi5Var4) {
        return new bx3(bi5Var, bi5Var2, bi5Var3, bi5Var4);
    }

    @Override // com.google.android.gms.internal.ads.gi5
    /* JADX INFO: renamed from: p */
    public final /* bridge */ /* synthetic */ Object mo45900p() {
        bi5 bi5Var = this.f44793d;
        bi5 bi5Var2 = this.f44792c;
        bi5 bi5Var3 = this.f44791b;
        lh5 lh5VarM55123b = rh5.m55123b(this.f44790a);
        lh5 lh5VarM55123b2 = rh5.m55123b(bi5Var3);
        lh5 lh5VarM55123b3 = rh5.m55123b(bi5Var2);
        np3 np3Var = (np3) bi5Var.mo45900p();
        return new ax3(lh5VarM55123b, lh5VarM55123b2, lh5VarM55123b3, np3Var.m53550H0().m52413f0(), np3Var.m53550H0().m52416i0(), np3Var.m53543A0(), np3Var.m53562T0());
    }
}
