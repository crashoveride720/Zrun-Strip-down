package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class nm0 extends C8908dw implements IInterface {
    public nm0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.reward.client.IRewardedAdSkuListener");
    }

    /* JADX INFO: renamed from: R1 */
    public final void m53515R1(mm0 mm0Var, String str, String str2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, mm0Var);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        m48402z0(2, parcelM48399P);
    }
}
