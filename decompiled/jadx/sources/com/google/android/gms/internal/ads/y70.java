package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class y70 extends C8908dw implements a80 {
    public y70(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegateCreator");
    }

    @Override // com.google.android.gms.internal.ads.a80
    /* JADX INFO: renamed from: U2 */
    public final IBinder mo46066U2(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2, InterfaceC19071a interfaceC19071a3, int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a2);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a3);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        parcelM48400X.recycle();
        return strongBinder;
    }
}
