package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class jj2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f50845a;

    /* JADX INFO: renamed from: b */
    public final ky1 f50846b;

    public jj2(Context context, ky1 ky1Var) {
        this.f50845a = context;
        this.f50846b = ky1Var;
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        eh2 eh2Var = new eh2(z43Var, (ji0) hf2Var.f49243b, EnumC16748c.REWARDED);
        fy1 fy1VarMo49539a = this.f50846b.mo49539a(new w91(l53Var, z43Var, hf2Var.f49242a), new gy1(eh2Var));
        eh2Var.m48730b(fy1VarMo49539a.mo47426d());
        ((ug2) hf2Var.f49244c).m56591b6(fy1VarMo49539a.mo48480n());
        return fy1VarMo49539a.mo48474h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        try {
            ji0 ji0Var = (ji0) hf2Var.f49243b;
            ji0Var.mo50359o0(z43Var.f60740Z);
            t53 t53Var = l53Var.f51865a.f49108a;
            int i10 = t53Var.f56839p.f48157a;
            String str = z43Var.f60735U;
            if (i10 == 3) {
                ji0Var.mo50353M4(str, z43Var.f60783v.toString(), t53Var.f56827d, BinderC19072b.m92462n1(this.f50845a), new ij2(this, hf2Var, null), (sg0) hf2Var.f49244c);
            } else {
                ji0Var.mo50362z3(str, z43Var.f60783v.toString(), t53Var.f56827d, BinderC19072b.m92462n1(this.f50845a), new ij2(this, hf2Var, null), (sg0) hf2Var.f49244c);
            }
        } catch (RemoteException e10) {
            C21183m1.m98903l("Remote exception loading a rewarded RTB ad", e10);
        }
    }
}
