package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class qc0 extends C8908dw implements IInterface {
    public qc0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheService");
    }

    /* JADX INFO: renamed from: R1 */
    public final void m54659R1(zzbsg zzbsgVar, pc0 pc0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzbsgVar);
        C8983fw.m49467e(parcelM48399P, pc0Var);
        m48401n1(2, parcelM48399P);
    }
}
