package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import p658ue.BinderC19072b;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class j42 implements u32 {

    /* JADX INFO: renamed from: a */
    public final long f50623a;

    /* JADX INFO: renamed from: b */
    public final y32 f50624b;

    /* JADX INFO: renamed from: c */
    public final q43 f50625c;

    public j42(long j10, Context context, y32 y32Var, ly0 ly0Var, String str) {
        this.f50623a = j10;
        this.f50624b = y32Var;
        s43 s43VarMo46786z = ly0Var.mo46786z();
        s43VarMo46786z.mo47501a(context);
        s43VarMo46786z.mo47503o(str);
        this.f50625c = s43VarMo46786z.mo47502k().mo48009p();
    }

    @Override // com.google.android.gms.internal.ads.u32
    /* JADX INFO: renamed from: a */
    public final void mo49050a(zzm zzmVar) {
        try {
            this.f50625c.mo47866t1(zzmVar, new h42(this));
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long m51101b() {
        return this.f50623a;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ y32 m51102c() {
        return this.f50624b;
    }

    @Override // com.google.android.gms.internal.ads.u32
    /* JADX INFO: renamed from: p */
    public final void mo49052p() {
        try {
            q43 q43Var = this.f50625c;
            q43Var.mo47863T3(new i42(this));
            q43Var.mo47865n0(BinderC19072b.m92462n1(null));
        } catch (RemoteException e10) {
            int i10 = C21183m1.f102850b;
            C0195o.m910i("#007 Could not call remote method.", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.u32
    public final void zzc() {
    }
}
