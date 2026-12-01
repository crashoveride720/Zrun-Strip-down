package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class d34 extends C8908dw implements g34 {
    public d34(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.lmd.protocol.ILmdOverlayService");
    }

    @Override // com.google.android.gms.internal.ads.g34
    /* JADX INFO: renamed from: D1 */
    public final void mo48037D1(String str, Bundle bundle, i34 i34Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49465c(parcelM48399P, bundle);
        C8983fw.m49467e(parcelM48399P, i34Var);
        m48401n1(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.g34
    /* JADX INFO: renamed from: f3 */
    public final void mo48038f3(Bundle bundle, i34 i34Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, bundle);
        C8983fw.m49467e(parcelM48399P, i34Var);
        m48401n1(2, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.g34
    /* JADX INFO: renamed from: y3 */
    public final void mo48039y3(Bundle bundle, i34 i34Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, bundle);
        C8983fw.m49467e(parcelM48399P, i34Var);
        m48401n1(3, parcelM48399P);
    }
}
