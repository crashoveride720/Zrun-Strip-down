package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9021gw extends C8908dw implements InterfaceC9094iw {
    public C9021gw(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9094iw
    /* JADX INFO: renamed from: R */
    public final Bundle mo50053R(Bundle bundle) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, bundle);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        Bundle bundle2 = (Bundle) C8983fw.m49464b(parcelM48400X, Bundle.CREATOR);
        parcelM48400X.recycle();
        return bundle2;
    }
}
