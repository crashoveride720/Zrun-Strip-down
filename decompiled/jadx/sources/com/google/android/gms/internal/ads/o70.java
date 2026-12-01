package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class o70 extends C8908dw implements q70 {
    public o70(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent");
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: J0 */
    public final boolean mo53607J0() throws RemoteException {
        Parcel parcelM48400X = m48400X(8, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: K0 */
    public final boolean mo53608K0() throws RemoteException {
        Parcel parcelM48400X = m48400X(10, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.q70
    /* JADX INFO: renamed from: e */
    public final InterfaceC19071a mo53610e() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }
}
