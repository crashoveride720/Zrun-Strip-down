package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class bp0 extends C8908dw implements dp0 {
    public bp0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.dp0
    /* JADX INFO: renamed from: K1 */
    public final void mo47184K1(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, bundle);
        m48402z0(3, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.dp0
    /* JADX INFO: renamed from: h */
    public final void mo47185h(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(2, parcelM48399P);
    }
}
