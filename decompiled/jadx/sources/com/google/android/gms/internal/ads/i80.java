package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class i80 extends C8908dw implements k80 {
    public i80(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeCustomTemplateAd");
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: H0 */
    public final String mo50641H0() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: M0 */
    public final InterfaceC19071a mo50642M0() throws RemoteException {
        Parcel parcelM48400X = m48400X(9, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: d0 */
    public final boolean mo50643d0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        Parcel parcelM48400X = m48400X(10, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.k80
    /* JADX INFO: renamed from: q0 */
    public final boolean mo50644q0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        Parcel parcelM48400X = m48400X(17, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }
}
