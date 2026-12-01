package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class wh2 extends bi0 {

    /* JADX INFO: renamed from: a */
    public final hf2 f59088a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xh2 f59089b;

    public /* synthetic */ wh2(xh2 xh2Var, hf2 hf2Var, byte[] bArr) {
        Objects.requireNonNull(xh2Var);
        this.f59089b = xh2Var;
        this.f59088a = hf2Var;
    }

    @Override // com.google.android.gms.internal.ads.ci0
    /* JADX INFO: renamed from: a */
    public final void mo46268a(zze zzeVar) throws RemoteException {
        ((ug2) this.f59088a.f49244c).mo53498a1(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.ci0
    /* JADX INFO: renamed from: n */
    public final void mo47791n(String str) throws RemoteException {
        ((ug2) this.f59088a.f49244c).mo53497V5(0, str);
    }

    @Override // com.google.android.gms.internal.ads.ci0
    /* JADX INFO: renamed from: u5 */
    public final void mo47792u5(ah0 ah0Var) throws RemoteException {
        this.f59089b.m57860c(ah0Var);
        ((ug2) this.f59088a.f49244c).mo53492I0();
    }
}
