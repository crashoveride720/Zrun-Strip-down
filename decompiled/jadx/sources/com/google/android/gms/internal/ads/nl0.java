package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class nl0 extends C8908dw implements pl0 {
    public nl0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: A3 */
    public final void mo53506A3(zzcch zzcchVar, sl0 sl0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzcchVar);
        C8983fw.m49467e(parcelM48399P, sl0Var);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: H5 */
    public final void mo53507H5(String str, sl0 sl0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, sl0Var);
        m48402z0(7, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: K */
    public final void mo53508K(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(9, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: n3 */
    public final void mo53509n3(zzcch zzcchVar, sl0 sl0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzcchVar);
        C8983fw.m49467e(parcelM48399P, sl0Var);
        m48402z0(6, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pl0
    /* JADX INFO: renamed from: v2 */
    public final void mo53510v2(zzcch zzcchVar, sl0 sl0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzcchVar);
        C8983fw.m49467e(parcelM48399P, sl0Var);
        m48402z0(4, parcelM48399P);
    }
}
