package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class yc0 extends C8908dw implements ad0 {
    public yc0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    @Override // com.google.android.gms.internal.ads.ad0
    /* JADX INFO: renamed from: i */
    public final void mo46196i() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.ad0
    /* JADX INFO: renamed from: n */
    public final void mo46197n(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(3, parcelM48399P);
    }
}
