package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ez */
/* JADX INFO: loaded from: classes4.dex */
public final class C8948ez extends C8908dw implements IInterface {
    public C8948ez(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.cache.ICacheService");
    }

    /* JADX INFO: renamed from: R1 */
    public final zzbhz m48986R1(zzbic zzbicVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzbicVar);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        zzbhz zzbhzVar = (zzbhz) C8983fw.m49464b(parcelM48400X, zzbhz.CREATOR);
        parcelM48400X.recycle();
        return zzbhzVar;
    }

    /* JADX INFO: renamed from: b2 */
    public final zzbhz m48987b2(zzbic zzbicVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzbicVar);
        Parcel parcelM48400X = m48400X(2, parcelM48399P);
        zzbhz zzbhzVar = (zzbhz) C8983fw.m49464b(parcelM48400X, zzbhz.CREATOR);
        parcelM48400X.recycle();
        return zzbhzVar;
    }

    /* JADX INFO: renamed from: o2 */
    public final long m48988o2(zzbic zzbicVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzbicVar);
        Parcel parcelM48400X = m48400X(3, parcelM48399P);
        long j10 = parcelM48400X.readLong();
        parcelM48400X.recycle();
        return j10;
    }
}
