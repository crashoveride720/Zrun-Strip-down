package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p680vd.InterfaceC19449u0;

/* JADX INFO: loaded from: classes4.dex */
public final class z80 extends C8908dw implements b90 {
    public z80(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IOnPublisherAdViewLoadedListener");
    }

    @Override // com.google.android.gms.internal.ads.b90
    /* JADX INFO: renamed from: x5 */
    public final void mo46880x5(InterfaceC19449u0 interfaceC19449u0, InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19449u0);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(1, parcelM48399P);
    }
}
