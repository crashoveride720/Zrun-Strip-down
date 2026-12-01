package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import java.util.concurrent.Executor;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class gj2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f48378a;

    /* JADX INFO: renamed from: b */
    public final Executor f48379b;

    /* JADX INFO: renamed from: c */
    public final ky1 f48380c;

    public gj2(Context context, Executor executor, ky1 ky1Var) {
        this.f48378a = context;
        this.f48379b = executor;
        this.f48380c = ky1Var;
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        fy1 fy1VarMo49539a = this.f48380c.mo49539a(new w91(l53Var, z43Var, hf2Var.f49242a), new gy1(new fj2(this, hf2Var, z43Var)));
        fy1VarMo49539a.mo47425a().m56994E0(new h41((s63) hf2Var.f49243b), this.f48379b);
        ((ug2) hf2Var.f49244c).m56591b6(fy1VarMo49539a.mo48479m());
        return fy1VarMo49539a.mo48474h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        try {
            t53 t53Var = l53Var.f51865a.f49108a;
            if (t53Var.f56839p.f48157a == 3) {
                ((s63) hf2Var.f49243b).m55523C(this.f48378a, t53Var.f56827d, z43Var.f60783v.toString(), (sg0) hf2Var.f49244c);
            } else {
                ((s63) hf2Var.f49243b).m55521A(this.f48378a, t53Var.f56827d, z43Var.f60783v.toString(), (sg0) hf2Var.f49244c);
            }
        } catch (Exception e10) {
            String str = hf2Var.f49242a;
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Fail to load ad from adapter ".concat(String.valueOf(str)), e10);
        }
    }
}
