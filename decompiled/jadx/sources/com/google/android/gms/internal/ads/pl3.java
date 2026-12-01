package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class pl3 extends C8908dw implements rl3 {
    public pl3(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.android.gms.internal.ads.rl3
    /* JADX INFO: renamed from: B */
    public final void mo54301B(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(7, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.rl3
    /* JADX INFO: renamed from: O1 */
    public final void mo54302O1(InterfaceC19071a interfaceC19071a, String str, String str2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(null);
        m48402z0(8, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.rl3
    /* JADX INFO: renamed from: d */
    public final void mo54303d(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(6, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.rl3
    /* JADX INFO: renamed from: i */
    public final void mo54304i() throws RemoteException {
        m48402z0(3, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.rl3
    /* JADX INFO: renamed from: j2 */
    public final void mo54305j2(byte[] bArr) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeByteArray(bArr);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.rl3
    /* JADX INFO: renamed from: x3 */
    public final void mo54306x3(int[] iArr) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeIntArray(null);
        m48402z0(4, parcelM48399P);
    }
}
