package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class ep0 extends C8908dw implements gp0 {
    public ep0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGenerator");
    }

    @Override // com.google.android.gms.internal.ads.gp0
    /* JADX INFO: renamed from: k1 */
    public final void mo48803k1(InterfaceC19071a interfaceC19071a, zzcfu zzcfuVar, dp0 dp0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzcfuVar);
        C8983fw.m49467e(parcelM48399P, dp0Var);
        m48402z0(1, parcelM48399P);
    }
}
