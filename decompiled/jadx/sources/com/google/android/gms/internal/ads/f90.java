package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class f90 extends C8908dw implements g90 {
    public f90(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnconfirmedClickListener");
    }

    @Override // com.google.android.gms.internal.ads.g90
    /* JADX INFO: renamed from: G0 */
    public final void mo49142G0() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.g90
    /* JADX INFO: renamed from: s */
    public final void mo49143s(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(1, parcelM48399P);
    }
}
