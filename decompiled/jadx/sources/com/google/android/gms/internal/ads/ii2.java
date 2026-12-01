package com.google.android.gms.internal.ads;

import android.os.Bundle;
import p518og.InterfaceFutureC16850n;
import p680vd.C19327a0;

/* JADX INFO: loaded from: classes4.dex */
public final class ii2 extends hi2 {

    /* JADX INFO: renamed from: a */
    public final ly0 f49926a;

    /* JADX INFO: renamed from: b */
    public final zd1 f49927b;

    /* JADX INFO: renamed from: c */
    public final xk1 f49928c;

    /* JADX INFO: renamed from: d */
    public final si2 f49929d;

    /* JADX INFO: renamed from: e */
    public final jf2 f49930e;

    public ii2(ly0 ly0Var, zd1 zd1Var, xk1 xk1Var, si2 si2Var, jf2 jf2Var) {
        this.f49926a = ly0Var;
        this.f49927b = zd1Var;
        this.f49928c = xk1Var;
        this.f49929d = si2Var;
        this.f49930e = jf2Var;
    }

    @Override // com.google.android.gms.internal.ads.hi2
    /* JADX INFO: renamed from: c */
    public final InterfaceFutureC16850n mo49268c(t53 t53Var, Bundle bundle, z43 z43Var, l53 l53Var) {
        zd1 zd1Var = this.f49927b;
        zd1Var.m58621b(t53Var);
        zd1Var.m58622c(bundle);
        zd1Var.m58623d(new td1(l53Var, z43Var, this.f49929d));
        if (((Boolean) C19327a0.m93451c().m58502d(b40.f43525K4)).booleanValue()) {
            zd1Var.m58626g(this.f49930e);
        }
        i61 i61VarMo46780s = this.f49926a.mo46780s();
        i61VarMo46780s.mo48001b(zd1Var.m58624e());
        i61VarMo46780s.mo48000a(this.f49928c);
        na1 na1VarMo48457k = i61VarMo46780s.mo48003k().mo48457k();
        return na1VarMo48457k.m53328c(na1VarMo48457k.m53327b());
    }
}
