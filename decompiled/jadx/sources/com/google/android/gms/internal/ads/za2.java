package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzba;
import java.util.Objects;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class za2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zzcbq f60955a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ tl0 f60956b;

    public za2(qb2 qb2Var, tl0 tl0Var, zzcbq zzcbqVar) {
        this.f60956b = tl0Var;
        this.f60955a = zzcbqVar;
        Objects.requireNonNull(qb2Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        tl0 tl0Var = this.f60956b;
        if (tl0Var != null) {
            try {
                tl0Var.m56171e4(zzba.zza(th2));
            } catch (RemoteException e10) {
                C21183m1.m98903l("Service can't call client", e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        tl0 tl0Var = this.f60956b;
        String str = (String) obj;
        if (tl0Var != null) {
            try {
                tl0Var.m56170R1(str, this.f60955a);
            } catch (RemoteException e10) {
                C21183m1.m98903l("Service can't call client", e10);
            }
        }
    }
}
