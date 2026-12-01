package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzba;

/* JADX INFO: loaded from: classes4.dex */
public final class tl0 extends C8908dw implements IInterface {
    public tl0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
    }

    /* JADX INFO: renamed from: R1 */
    public final void m56170R1(String str, zzcbq zzcbqVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49465c(parcelM48399P, zzcbqVar);
        m48402z0(1, parcelM48399P);
    }

    /* JADX INFO: renamed from: e4 */
    public final void m56171e4(zzba zzbaVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzbaVar);
        m48402z0(2, parcelM48399P);
    }
}
