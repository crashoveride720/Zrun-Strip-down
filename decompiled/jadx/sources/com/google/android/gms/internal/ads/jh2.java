package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class jh2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f50816a;

    /* JADX INFO: renamed from: b */
    public final qp1 f50817b;

    public jh2(Context context, qp1 qp1Var) {
        this.f50816a = context;
        this.f50817b = qp1Var;
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        eh2 eh2Var = new eh2(z43Var, (ji0) hf2Var.f49243b, EnumC16748c.INTERSTITIAL);
        jo1 jo1VarMo54782d = this.f50817b.mo54782d(new w91(l53Var, z43Var, hf2Var.f49242a), new mo1(eh2Var, null));
        eh2Var.m48730b(jo1VarMo54782d.mo47426d());
        ((ug2) hf2Var.f49244c).m56591b6(jo1VarMo54782d.mo47428g());
        return jo1VarMo54782d.mo51443h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        try {
            ji0 ji0Var = (ji0) hf2Var.f49243b;
            ji0Var.mo50359o0(z43Var.f60740Z);
            ji0Var.mo50357S2(z43Var.f60735U, z43Var.f60783v.toString(), l53Var.f51865a.f49108a.f56827d, BinderC19072b.m92462n1(this.f50816a), new ih2(this, hf2Var, null), (sg0) hf2Var.f49244c);
        } catch (RemoteException e10) {
            C21183m1.m98903l("Remote exception loading a interstitial RTB ad", e10);
            wz1.m57650a(e10);
        }
    }
}
