package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import p781zd.C21195q0;

/* JADX INFO: loaded from: classes4.dex */
public final class gh2 implements kf2 {

    /* JADX INFO: renamed from: a */
    public final Context f48337a;

    /* JADX INFO: renamed from: b */
    public final qp1 f48338b;

    /* JADX INFO: renamed from: c */
    public final VersionInfoParcel f48339c;

    /* JADX INFO: renamed from: d */
    public final Executor f48340d;

    public gh2(Context context, VersionInfoParcel versionInfoParcel, qp1 qp1Var, Executor executor) {
        this.f48337a = context;
        this.f48339c = versionInfoParcel;
        this.f48338b = qp1Var;
        this.f48340d = executor;
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ Object mo47031a(l53 l53Var, z43 z43Var, hf2 hf2Var) throws wi2, a63 {
        jo1 jo1VarMo54782d = this.f48338b.mo54782d(new w91(l53Var, z43Var, hf2Var.f49242a), new mo1(new fh2(this, hf2Var, z43Var), null));
        jo1VarMo54782d.mo47425a().m56994E0(new h41((s63) hf2Var.f49243b), this.f48340d);
        ((ug2) hf2Var.f49244c).m56591b6(jo1VarMo54782d.mo47427f());
        return jo1VarMo54782d.mo51443h();
    }

    @Override // com.google.android.gms.internal.ads.kf2
    /* JADX INFO: renamed from: b */
    public final void mo47032b(l53 l53Var, z43 z43Var, hf2 hf2Var) throws a63 {
        s63 s63Var = (s63) hf2Var.f49243b;
        t53 t53Var = l53Var.f51865a.f49108a;
        String string = z43Var.f60783v.toString();
        String strM98963m = C21195q0.m98963m(z43Var.f60777s);
        s63Var.m55538m(this.f48337a, t53Var.f56827d, string, strM98963m, (sg0) hf2Var.f49244c);
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ VersionInfoParcel m49725c() {
        return this.f48339c;
    }
}
