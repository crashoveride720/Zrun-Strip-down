package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class zm0 extends C8908dw implements bn0 {
    public zm0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.bn0
    /* JADX INFO: renamed from: G0 */
    public final int mo47159G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        int i10 = parcelM48400X.readInt();
        parcelM48400X.recycle();
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.bn0
    /* JADX INFO: renamed from: i */
    public final String mo47160i() throws RemoteException {
        Parcel parcelM48400X = m48400X(1, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }
}
