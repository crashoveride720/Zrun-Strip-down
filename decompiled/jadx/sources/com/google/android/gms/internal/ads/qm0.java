package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class qm0 extends C8908dw implements sm0 {
    public qm0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: G0 */
    public final void mo54745G0() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: H0 */
    public final void mo54746H0() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: I0 */
    public final void mo54747I0() throws RemoteException {
        m48402z0(6, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: K0 */
    public final void mo54748K0() throws RemoteException {
        m48402z0(8, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: Q4 */
    public final void mo54749Q4(mm0 mm0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, mm0Var);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: S0 */
    public final void mo54750S0(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(7, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: e */
    public final void mo54751e() throws RemoteException {
        m48402z0(3, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sm0
    /* JADX INFO: renamed from: i */
    public final void mo54752i() throws RemoteException {
        m48402z0(1, m48399P());
    }
}
