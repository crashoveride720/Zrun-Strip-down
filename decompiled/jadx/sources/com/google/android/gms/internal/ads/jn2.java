package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import p680vd.InterfaceC19371h0;

/* JADX INFO: loaded from: classes4.dex */
public final class jn2 {

    /* JADX INFO: renamed from: a */
    public final qs1 f50917a;

    /* JADX INFO: renamed from: b */
    public final vm2 f50918b;

    /* JADX INFO: renamed from: c */
    public final ue1 f50919c;

    public jn2(qs1 qs1Var, j22 j22Var) {
        this.f50917a = qs1Var;
        final vm2 vm2Var = new vm2(j22Var);
        this.f50918b = vm2Var;
        final qd0 qd0VarM54829e = qs1Var.m54829e();
        this.f50919c = new ue1() { // from class: com.google.android.gms.internal.ads.hn2
            @Override // com.google.android.gms.internal.ads.ue1
            /* JADX INFO: renamed from: q */
            public final /* synthetic */ void mo47630q(zze zzeVar) {
                vm2Var.mo47630q(zzeVar);
                qd0 qd0Var = qd0VarM54829e;
                if (qd0Var != null) {
                    try {
                        qd0Var.mo53808a(zzeVar);
                    } catch (RemoteException e10) {
                        C0195o.m910i("#007 Could not call remote method.", e10);
                    }
                }
                if (qd0Var != null) {
                    try {
                        qd0Var.mo53809c(zzeVar.zza);
                    } catch (RemoteException e11) {
                        C0195o.m910i("#007 Could not call remote method.", e11);
                    }
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m51436a(InterfaceC19371h0 interfaceC19371h0) {
        this.f50918b.m57015J(interfaceC19371h0);
    }

    /* JADX INFO: renamed from: b */
    public final iq1 m51437b() {
        return new iq1(this.f50917a, this.f50918b.m57021a());
    }

    /* JADX INFO: renamed from: c */
    public final vm2 m51438c() {
        return this.f50918b;
    }

    /* JADX INFO: renamed from: d */
    public final gg1 m51439d() {
        return this.f50918b;
    }

    /* JADX INFO: renamed from: e */
    public final ue1 m51440e() {
        return this.f50919c;
    }
}
