package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class ij2 extends fi0 {

    /* JADX INFO: renamed from: a */
    public final hf2 f49936a;

    public /* synthetic */ ij2(jj2 jj2Var, hf2 hf2Var, byte[] bArr) {
        Objects.requireNonNull(jj2Var);
        this.f49936a = hf2Var;
    }

    @Override // com.google.android.gms.internal.ads.gi0
    /* JADX INFO: renamed from: a */
    public final void mo48735a(zze zzeVar) throws RemoteException {
        ((ug2) this.f49936a.f49244c).mo53498a1(zzeVar);
    }

    @Override // com.google.android.gms.internal.ads.gi0
    /* JADX INFO: renamed from: i */
    public final void mo49729i() throws RemoteException {
        ((ug2) this.f49936a.f49244c).mo53492I0();
    }

    @Override // com.google.android.gms.internal.ads.gi0
    /* JADX INFO: renamed from: n */
    public final void mo49730n(String str) throws RemoteException {
        ((ug2) this.f49936a.f49244c).mo53497V5(0, str);
    }
}
