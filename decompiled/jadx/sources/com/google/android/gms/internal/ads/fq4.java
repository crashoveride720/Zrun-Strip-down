package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public class fq4 implements hh4 {

    /* JADX INFO: renamed from: a */
    public final String f47705a;

    /* JADX INFO: renamed from: b */
    public final Class f47706b;

    /* JADX INFO: renamed from: c */
    public final int f47707c;

    public fq4(String str, Class cls, int i10, ya5 ya5Var) {
        this.f47705a = str;
        this.f47706b = cls;
        this.f47707c = i10;
    }

    /* JADX INFO: renamed from: c */
    public static zh4 m49420c(String str, Class cls, ya5 ya5Var) {
        return new eq4(str, cls, ya5Var);
    }

    /* JADX INFO: renamed from: d */
    public static hh4 m49421d(String str, Class cls, int i10, ya5 ya5Var) {
        return new fq4(str, cls, i10, ya5Var);
    }

    @Override // com.google.android.gms.internal.ads.hh4
    /* JADX INFO: renamed from: a */
    public final ax4 mo49422a(c85 c85Var) throws GeneralSecurityException {
        ci4 ci4VarM47236h = br4.m47229a().m47236h(rq4.m55280a().m55283c(br4.m47229a().m47238j(ei4.m48738a(this.f47705a, bi4.f44493e, c85Var)), null), eh4.m48731a());
        zw4 zw4VarM46680h0 = ax4.m46680h0();
        zw4VarM46680h0.m58817A(ci4VarM47236h.m47805b());
        zw4VarM46680h0.m58818B(ci4VarM47236h.m47806c());
        zw4VarM46680h0.m58819C(xr4.m57960b(ci4VarM47236h.m47807d()));
        return (ax4) zw4VarM46680h0.m48133v();
    }

    @Override // com.google.android.gms.internal.ads.hh4
    /* JADX INFO: renamed from: b */
    public final Object mo49423b(c85 c85Var) throws GeneralSecurityException {
        return xq4.m57946a().m57949d(br4.m47229a().m47235g(ci4.m47804a(this.f47705a, c85Var, xr4.m57961c(this.f47707c), xr4.m57962d(5), null), eh4.m48731a()), this.f47706b);
    }

    @Override // com.google.android.gms.internal.ads.hh4
    /* JADX INFO: renamed from: p */
    public final String mo49424p() {
        return this.f47705a;
    }

    @Override // com.google.android.gms.internal.ads.hh4
    public final Class zzc() {
        return this.f47706b;
    }
}
