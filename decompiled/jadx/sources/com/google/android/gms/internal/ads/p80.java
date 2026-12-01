package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class p80 extends C8908dw implements r80 {
    public p80(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnContentAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.r80
    /* JADX INFO: renamed from: V2 */
    public final void mo54141V2(h80 h80Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, h80Var);
        m48402z0(1, parcelM48399P);
    }
}
