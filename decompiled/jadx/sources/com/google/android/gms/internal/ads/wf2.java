package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import p515od.EnumC16748c;
import p658ue.BinderC19072b;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class wf2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f59072a;

    /* JADX INFO: renamed from: b */
    public final j61 f59073b;

    public wf2(Context context, j61 j61Var) {
        this.f59072a = context;
        this.f59073b = j61Var;
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        eh2 eh2Var = new eh2(z43Var, (ji0) hf2Var.f49243b, EnumC16748c.APP_OPEN_AD);
        g61 g61VarMo48453a = this.f59073b.mo48453a(new w91(l53Var, z43Var, hf2Var.f49242a), new mo1(eh2Var, null), new h61(z43Var.f60742a0));
        eh2Var.m48730b(g61VarMo48453a.mo47426d());
        ((ug2) hf2Var.f49244c).m56591b6(g61VarMo48453a.mo47428g());
        return g61VarMo48453a.mo47429h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        try {
            ji0 ji0Var = (ji0) hf2Var.f49243b;
            ji0Var.mo50359o0(z43Var.f60740Z);
            ji0Var.mo50355O5(z43Var.f60735U, z43Var.f60783v.toString(), l53Var.f51865a.f49108a.f56827d, BinderC19072b.m92462n1(this.f59072a), new vf2(hf2Var, null), (sg0) hf2Var.f49244c);
        } catch (RemoteException e10) {
            C21183m1.m98903l("Remote exception loading an app open RTB ad", e10);
            wz1.m57650a(e10);
        }
    }
}
