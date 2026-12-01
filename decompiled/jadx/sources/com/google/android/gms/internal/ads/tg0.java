package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class tg0 extends C8908dw implements vg0 {
    public tg0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
    }

    @Override // com.google.android.gms.internal.ads.vg0
    /* JADX INFO: renamed from: G0 */
    public final boolean mo56128G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.vg0
    /* JADX INFO: renamed from: i */
    public final InterfaceC19071a mo56129i() throws RemoteException {
        Parcel parcelM48400X = m48400X(1, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }
}
