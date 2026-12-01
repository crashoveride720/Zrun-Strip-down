package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class mi2 extends hi2 {

    /* JADX INFO: renamed from: a */
    public final ly0 f52630a;

    /* JADX INFO: renamed from: b */
    public final zd1 f52631b;

    /* JADX INFO: renamed from: c */
    public final zk2 f52632c;

    /* JADX INFO: renamed from: d */
    public final xk1 f52633d;

    /* JADX INFO: renamed from: e */
    public final si2 f52634e;

    /* JADX INFO: renamed from: f */
    public final jf2 f52635f;

    public mi2(ly0 ly0Var, zd1 zd1Var, zk2 zk2Var, xk1 xk1Var, si2 si2Var, jf2 jf2Var) {
        this.f52630a = ly0Var;
        this.f52631b = zd1Var;
        this.f52632c = zk2Var;
        this.f52633d = xk1Var;
        this.f52634e = si2Var;
        this.f52635f = jf2Var;
    }

    @Override // com.google.android.gms.internal.ads.hi2
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo49268c(t53 t53Var, Bundle bundle, z43 z43Var, l53 l53Var) {
        zd1 zd1Var = this.f52631b;
        zd1Var.m58621b(t53Var);
        zd1Var.m58622c(bundle);
        zd1Var.m58623d(new td1(l53Var, z43Var, this.f52634e));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43525K4)).booleanValue()) {
            zd1Var.m58626g(this.f52635f);
        }
        pp1 pp1VarMo46782u = this.f52630a.mo46782u();
        pp1VarMo46782u.mo54350j(zd1Var.m58624e());
        pp1VarMo46782u.mo54348c(this.f52633d);
        pp1VarMo46782u.mo54349i(this.f52632c);
        na1 na1VarMo54780b = pp1VarMo46782u.mo54351k().mo54780b();
        return na1VarMo54780b.m53328c(na1VarMo54780b.m53327b());
    }
}
