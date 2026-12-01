package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class fi2 extends hi2 {

    /* JADX INFO: renamed from: a */
    public final ly0 f47584a;

    /* JADX INFO: renamed from: b */
    public final iq1 f47585b;

    /* JADX INFO: renamed from: c */
    public final zd1 f47586c;

    /* JADX INFO: renamed from: d */
    public final xk1 f47587d;

    /* JADX INFO: renamed from: e */
    public final si2 f47588e;

    /* JADX INFO: renamed from: f */
    public final jf2 f47589f;

    public fi2(ly0 ly0Var, iq1 iq1Var, zd1 zd1Var, xk1 xk1Var, si2 si2Var, jf2 jf2Var) {
        this.f47584a = ly0Var;
        this.f47585b = iq1Var;
        this.f47586c = zd1Var;
        this.f47587d = xk1Var;
        this.f47588e = si2Var;
        this.f47589f = jf2Var;
    }

    @Override // com.google.android.gms.internal.ads.hi2
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo49268c(t53 t53Var, Bundle bundle, z43 z43Var, l53 l53Var) {
        zd1 zd1Var = this.f47586c;
        zd1Var.m58621b(t53Var);
        zd1Var.m58622c(bundle);
        zd1Var.m58623d(new td1(l53Var, z43Var, this.f47588e));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43525K4)).booleanValue()) {
            zd1Var.m58626g(this.f47589f);
        }
        mq1 mq1VarMo46784x = this.f47584a.mo46784x();
        mq1VarMo46784x.mo53066h(zd1Var.m58624e());
        mq1VarMo46784x.mo53069s(this.f47587d);
        mq1VarMo46784x.mo53068n(this.f47585b);
        mq1VarMo46784x.mo53065f(new s61(null));
        na1 na1VarMo53598a = mq1VarMo46784x.mo53067k().mo53598a();
        return na1VarMo53598a.m53328c(na1VarMo53598a.m53327b());
    }
}
