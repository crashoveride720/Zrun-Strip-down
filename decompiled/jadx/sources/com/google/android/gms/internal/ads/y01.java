package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class y01 implements qa2 {

    /* JADX INFO: renamed from: a */
    public final b01 f60022a;

    /* JADX INFO: renamed from: b */
    public final y01 f60023b = this;

    /* JADX INFO: renamed from: c */
    public final bi5 f60024c;

    /* JADX INFO: renamed from: d */
    public final bi5 f60025d;

    public y01(b01 b01Var, Context context) {
        this.f60022a = b01Var;
        ac2 ac2VarM46164b = ac2.m46164b(b01Var.f43190K0);
        this.f60024c = ac2VarM46164b;
        this.f60025d = rb2.m55084a(b01Var.f43244i, x83.m57769a(), uz0.f58244a, b01Var.f43188J0, ac2VarM46164b, b01Var.f43192L0, rz0.f55910a, b01Var.f43187J, b01Var.f43185I);
    }

    @Override // com.google.android.gms.internal.ads.qa2
    /* JADX INFO: renamed from: k */
    public final ua2 mo54643k() {
        b01 b01Var = this.f60022a;
        bi5 bi5Var = b01Var.f43274s;
        ny0 ny0VarM46764J = b01Var.m46764J();
        return va2.m56894a(uy0.m56800c(b01Var.m46764J()), d93.m48122b(), x83.m57770b(), rh5.m55123b(this.f60025d), lz0.m52553c(ny0VarM46764J), this, (j22) bi5Var.mo45900p());
    }

    @Override // com.google.android.gms.internal.ads.qa2
    /* JADX INFO: renamed from: p */
    public final xa2 mo54644p() {
        return new a11(this.f60022a, this.f60023b, null);
    }
}
