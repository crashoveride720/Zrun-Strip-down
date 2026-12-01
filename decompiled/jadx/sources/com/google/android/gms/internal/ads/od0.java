package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class od0 extends C8908dw implements qd0 {
    public od0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.qd0
    /* JADX INFO: renamed from: J1 */
    public final void mo53807J1(kd0 kd0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, kd0Var);
        m48402z0(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.qd0
    /* JADX INFO: renamed from: a */
    public final void mo53808a(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(3, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.qd0
    /* JADX INFO: renamed from: c */
    public final void mo53809c(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(2, parcelM48399P);
    }
}
