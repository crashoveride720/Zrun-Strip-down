package com.google.android.gms.internal.ads;

import com.umeng.ccg.C11902a;
import p680vd.C19327a0;
import p781zd.C21141c;

/* JADX INFO: loaded from: classes4.dex */
public final class y71 implements lf1 {

    /* JADX INFO: renamed from: a */
    public final sv0 f60128a;

    /* JADX INFO: renamed from: b */
    public final j22 f60129b;

    /* JADX INFO: renamed from: c */
    public final z43 f60130c;

    public y71(sv0 sv0Var, j22 j22Var, z43 z43Var) {
        this.f60128a = sv0Var;
        this.f60129b = j22Var;
        this.f60130c = z43Var;
    }

    @Override // com.google.android.gms.internal.ads.lf1
    /* JADX INFO: renamed from: F */
    public final void mo46223F() {
        sv0 sv0Var;
        if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43773Ye)).booleanValue() || (sv0Var = this.f60128a) == null) {
            return;
        }
        String str = true != C21141c.m98790a(sv0Var.mo54455y()) ? "0" : "1";
        i22 i22VarM51083a = this.f60129b.m51083a();
        i22VarM51083a.m50570c(C11902a.f67838w, "hcp");
        i22VarM51083a.m50570c("hcp", str);
        i22VarM51083a.m50569b(this.f60130c);
        i22VarM51083a.m50571d();
    }
}
