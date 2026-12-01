package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class oi2 extends hi2 {

    /* JADX INFO: renamed from: a */
    public final ly0 f53907a;

    /* JADX INFO: renamed from: b */
    public final zd1 f53908b;

    /* JADX INFO: renamed from: c */
    public final xk1 f53909c;

    /* JADX INFO: renamed from: d */
    public final si2 f53910d;

    /* JADX INFO: renamed from: e */
    public final m53 f53911e;

    /* JADX INFO: renamed from: f */
    public final jf2 f53912f;

    public oi2(ly0 ly0Var, zd1 zd1Var, xk1 xk1Var, m53 m53Var, si2 si2Var, jf2 jf2Var) {
        this.f53907a = ly0Var;
        this.f53908b = zd1Var;
        this.f53909c = xk1Var;
        this.f53911e = m53Var;
        this.f53910d = si2Var;
        this.f53912f = jf2Var;
    }

    @Override // com.google.android.gms.internal.ads.hi2
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo49268c(t53 t53Var, Bundle bundle, z43 z43Var, l53 l53Var) {
        m53 m53Var;
        zd1 zd1Var = this.f53908b;
        zd1Var.m58621b(t53Var);
        zd1Var.m58622c(bundle);
        zd1Var.m58623d(new td1(l53Var, z43Var, this.f53910d));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43508J4)).booleanValue() && (m53Var = this.f53911e) != null) {
            zd1Var.m58625f(m53Var);
        }
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43525K4)).booleanValue()) {
            zd1Var.m58626g(this.f53912f);
        }
        jy1 jy1VarMo46785y = this.f53907a.mo46785y();
        jy1VarMo46785y.mo49021b(zd1Var.m58624e());
        jy1VarMo46785y.mo49020a(this.f53909c);
        na1 na1VarMo48457k = jy1VarMo46785y.mo49022k().mo48457k();
        return na1VarMo48457k.m53328c(na1VarMo48457k.m53327b());
    }
}
