package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class fn0 extends C8908dw implements hn0 {
    public fn0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.hn0
    /* JADX INFO: renamed from: G0 */
    public final void mo49387G0() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.hn0
    /* JADX INFO: renamed from: I0 */
    public final void mo49388I0() throws RemoteException {
        m48402z0(6, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.hn0
    /* JADX INFO: renamed from: J0 */
    public final void mo49389J0() throws RemoteException {
        m48402z0(7, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.hn0
    /* JADX INFO: renamed from: d */
    public final void mo49390d(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(4, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.hn0
    /* JADX INFO: renamed from: e3 */
    public final void mo49391e3(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.hn0
    /* JADX INFO: renamed from: i */
    public final void mo49392i() throws RemoteException {
        m48402z0(1, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.hn0
    /* JADX INFO: renamed from: r4 */
    public final void mo49393r4(bn0 bn0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, bn0Var);
        m48402z0(3, parcelM48399P);
    }
}
