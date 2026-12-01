package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class s80 extends C8908dw implements u80 {
    public s80(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnCustomClickListener");
    }

    @Override // com.google.android.gms.internal.ads.u80
    /* JADX INFO: renamed from: h3 */
    public final void mo53762h3(k80 k80Var, String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, k80Var);
        parcelM48399P.writeString(str);
        m48402z0(1, parcelM48399P);
    }
}
