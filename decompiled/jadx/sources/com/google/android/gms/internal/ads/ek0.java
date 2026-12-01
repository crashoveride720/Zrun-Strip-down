package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class ek0 extends C8908dw implements gk0 {
    public ek0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlayCreator");
    }

    @Override // com.google.android.gms.internal.ads.gk0
    /* JADX INFO: renamed from: G */
    public final IBinder mo48752G(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        parcelM48400X.recycle();
        return strongBinder;
    }
}
