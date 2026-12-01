package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import java.util.concurrent.Executor;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class bk2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f44501a;

    /* JADX INFO: renamed from: b */
    public final Executor f44502b;

    /* JADX INFO: renamed from: c */
    public final ky1 f44503c;

    public bk2(Context context, Executor executor, ky1 ky1Var) {
        this.f44501a = context;
        this.f44502b = executor;
        this.f44503c = ky1Var;
    }

    /* JADX INFO: renamed from: e */
    public static final void m47030e(l53 l53Var, z43 z43Var, hf2 hf2Var) {
        try {
            ((s63) hf2Var.f49243b).m55542q(l53Var.f51865a.f49108a.f56827d, z43Var.f60783v.toString());
        } catch (Exception e10) {
            String str = hf2Var.f49242a;
            int i10 = C21183m1.f102850b;
            C0195o.m908g("Fail to load ad from adapter ".concat(String.valueOf(str)), e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        fy1 fy1VarMo49539a = this.f44503c.mo49539a(new w91(l53Var, z43Var, hf2Var.f49242a), new gy1(new zj2(this, hf2Var, z43Var)));
        fy1VarMo49539a.mo47425a().m56994E0(new h41((s63) hf2Var.f49243b), this.f44502b);
        zf1 zf1VarMo48472b = fy1VarMo49539a.mo48472b();
        pe1 pe1VarMo48473c = fy1VarMo49539a.mo48473c();
        ((vg2) hf2Var.f49244c).m56964b6(new ak2(this, fy1VarMo49539a.mo48475i(), pe1VarMo48473c, zf1VarMo48472b, fy1VarMo49539a.mo48477k()));
        return fy1VarMo49539a.mo48474h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        s63 s63Var = (s63) hf2Var.f49243b;
        if (s63Var.m55544s()) {
            m47030e(l53Var, z43Var, hf2Var);
            return;
        }
        yj2 yj2Var = new yj2(this, l53Var, z43Var, hf2Var);
        cg1 cg1Var = hf2Var.f49244c;
        ((vg2) cg1Var).m56965c6(yj2Var);
        Context context = this.f44501a;
        t53 t53Var = l53Var.f51865a.f49108a;
        String string = z43Var.f60783v.toString();
        s63Var.m55541p(context, t53Var.f56827d, null, (xm0) cg1Var, string);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Executor m47033c() {
        return this.f44502b;
    }
}
