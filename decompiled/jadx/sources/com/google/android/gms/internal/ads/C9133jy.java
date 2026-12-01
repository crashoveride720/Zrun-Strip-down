package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19451u2;
import p680vd.InterfaceC19457v2;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jy */
/* JADX INFO: loaded from: classes4.dex */
public final class C9133jy extends C8908dw implements InterfaceC9208ly {
    public C9133jy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: C3 */
    public final void mo51532C3(InterfaceC19071a interfaceC19071a, InterfaceC9469sy interfaceC9469sy) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, interfaceC9469sy);
        m48402z0(4, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9208ly
    /* JADX INFO: renamed from: e */
    public final InterfaceC19457v2 mo51533e() throws RemoteException {
        Parcel parcelM48400X = m48400X(5, m48399P());
        InterfaceC19457v2 interfaceC19457v2M93594a6 = AbstractBinderC19451u2.m93594a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19457v2M93594a6;
    }
}
