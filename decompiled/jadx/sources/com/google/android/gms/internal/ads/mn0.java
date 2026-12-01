package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class mn0 extends C8908dw implements IInterface {
    public mn0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
    }

    /* JADX INFO: renamed from: R1 */
    public final void m52980R1(bn0 bn0Var, String str, String str2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, bn0Var);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        m48402z0(2, parcelM48399P);
    }
}
