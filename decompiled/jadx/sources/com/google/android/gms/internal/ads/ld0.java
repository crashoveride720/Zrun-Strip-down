package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class ld0 extends C8908dw implements nd0 {
    public ld0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.instream.client.IInstreamAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.nd0
    /* JADX INFO: renamed from: c */
    public final void mo52269c(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(2, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.nd0
    /* JADX INFO: renamed from: i */
    public final void mo52270i() throws RemoteException {
        m48402z0(1, m48399P());
    }
}
