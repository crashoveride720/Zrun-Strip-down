package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzba;
import java.util.Objects;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class bb2 implements ff4 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ zzcch f44383a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ sl0 f44384b;

    public bb2(qb2 qb2Var, zzcch zzcchVar, sl0 sl0Var) {
        this.f44383a = zzcchVar;
        this.f44384b = sl0Var;
        Objects.requireNonNull(qb2Var);
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: a */
    public final void mo46076a(Throwable th2) {
        try {
            this.f44384b.mo49153e4(zzba.zza(th2));
        } catch (RemoteException e10) {
            C21183m1.m98903l("Service can't call client", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.ff4
    /* JADX INFO: renamed from: b */
    public final /* bridge */ /* synthetic */ void mo46077b(Object obj) {
        Bundle bundle;
        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
        try {
            if (!((Boolean) C19327a0.m93451c().m58502d(b40.f43710V2)).booleanValue()) {
                this.f44384b.mo49154k5(parcelFileDescriptor);
                return;
            }
            if (((Boolean) C19327a0.m93451c().m58502d(b40.f43727W2)).booleanValue() && (bundle = this.f44383a.zzm) != null) {
                bundle.putLong(s12.BINDER_CALL_START.m55406a(), C19070s.m92449o().mo89628b());
            }
            this.f44384b.mo49155z4(parcelFileDescriptor, this.f44383a);
        } catch (RemoteException e10) {
            C21183m1.m98903l("Service can't call client", e10);
        }
    }
}
