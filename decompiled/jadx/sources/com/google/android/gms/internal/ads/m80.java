package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class m80 extends C8908dw implements o80 {
    public m80(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnAppInstallAdLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.o80
    /* JADX INFO: renamed from: F3 */
    public final void mo52674F3(f80 f80Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, f80Var);
        m48402z0(1, parcelM48399P);
    }
}
