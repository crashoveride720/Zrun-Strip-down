package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class bl3 extends C8908dw implements IInterface {
    public bl3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    /* JADX INFO: renamed from: R1 */
    public final zzgbd m47061R1(zzgbb zzgbbVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzgbbVar);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        zzgbd zzgbdVar = (zzgbd) C8983fw.m49464b(parcelM48400X, zzgbd.CREATOR);
        parcelM48400X.recycle();
        return zzgbdVar;
    }

    /* JADX INFO: renamed from: b2 */
    public final void m47062b2(zzgay zzgayVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzgayVar);
        m48402z0(2, parcelM48399P);
    }

    /* JADX INFO: renamed from: o2 */
    public final zzgbm m47063o2(zzgbk zzgbkVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzgbkVar);
        Parcel parcelM48400X = m48400X(3, parcelM48399P);
        zzgbm zzgbmVar = (zzgbm) C8983fw.m49464b(parcelM48400X, zzgbm.CREATOR);
        parcelM48400X.recycle();
        return zzgbmVar;
    }
}
