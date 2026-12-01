package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ki2 extends hi2 {

    /* JADX INFO: renamed from: a */
    public final ly0 f51437a;

    /* JADX INFO: renamed from: b */
    public final zd1 f51438b;

    /* JADX INFO: renamed from: c */
    public final zk2 f51439c;

    /* JADX INFO: renamed from: d */
    public final xk1 f51440d;

    /* JADX INFO: renamed from: e */
    public final iq1 f51441e;

    /* JADX INFO: renamed from: f */
    public final vh1 f51442f;

    /* JADX INFO: renamed from: g */
    public final ViewGroup f51443g;

    /* JADX INFO: renamed from: h */
    public final ck1 f51444h;

    /* JADX INFO: renamed from: i */
    public final si2 f51445i;

    /* JADX INFO: renamed from: j */
    public final jf2 f51446j;

    public ki2(ly0 ly0Var, zd1 zd1Var, zk2 zk2Var, xk1 xk1Var, iq1 iq1Var, vh1 vh1Var, ViewGroup viewGroup, ck1 ck1Var, si2 si2Var, jf2 jf2Var) {
        this.f51437a = ly0Var;
        this.f51438b = zd1Var;
        this.f51439c = zk2Var;
        this.f51440d = xk1Var;
        this.f51441e = iq1Var;
        this.f51442f = vh1Var;
        this.f51443g = viewGroup;
        this.f51444h = ck1Var;
        this.f51445i = si2Var;
        this.f51446j = jf2Var;
    }

    @Override // com.google.android.gms.internal.ads.hi2
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo49268c(t53 t53Var, Bundle bundle, z43 z43Var, l53 l53Var) {
        zd1 zd1Var = this.f51438b;
        zd1Var.m58621b(t53Var);
        zd1Var.m58622c(bundle);
        zd1Var.m58623d(new td1(l53Var, z43Var, this.f51445i));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43525K4)).booleanValue()) {
            zd1Var.m58626g(this.f51446j);
        }
        a81 a81VarMo46778q = this.f51437a.mo46778q();
        a81VarMo46778q.mo46074r(zd1Var.m58624e());
        a81VarMo46778q.mo46071o(this.f51440d);
        a81VarMo46778q.mo46073q(this.f51439c);
        a81VarMo46778q.mo46072p(this.f51441e);
        a81VarMo46778q.mo46068g(new x81(this.f51442f, this.f51444h));
        a81VarMo46778q.mo46067e(new s61(this.f51443g));
        na1 na1VarMo46867b = a81VarMo46778q.mo46069k().mo46867b();
        return na1VarMo46867b.m53328c(na1VarMo46867b.m53327b());
    }
}
