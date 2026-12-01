package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ih2 extends yh0 {

    /* JADX INFO: renamed from: a */
    public final hf2 f49917a;

    public /* synthetic */ ih2(jh2 jh2Var, hf2 hf2Var, byte[] bArr) {
        Objects.requireNonNull(jh2Var);
        this.f49917a = hf2Var;
    }

    @Override // com.google.android.gms.internal.ads.zh0
    /* JADX INFO: renamed from: a */
    public final void mo50740a(zze zzeVar) throws RemoteException {
        ((ug2) this.f49917a.f49244c).mo53498a1(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.zh0
    /* JADX INFO: renamed from: i */
    public final void mo50741i() throws RemoteException {
        ((ug2) this.f49917a.f49244c).mo53492I0();
    }

    @Override // com.google.android.gms.internal.ads.zh0
    /* JADX INFO: renamed from: n */
    public final void mo50742n(String str) throws RemoteException {
        ((ug2) this.f49917a.f49244c).mo53497V5(0, str);
    }
}
