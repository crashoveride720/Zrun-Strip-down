package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.jw */
/* JADX INFO: loaded from: classes4.dex */
public final class C9131jw extends C8908dw implements InterfaceC9206lw {
    public C9131jw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.clearcut.IClearcut");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9206lw
    /* JADX INFO: renamed from: B */
    public final void mo51497B(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(0);
        m48402z0(6, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9206lw
    /* JADX INFO: renamed from: G0 */
    public final void mo51498G0() throws RemoteException {
        m48402z0(3, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9206lw
    /* JADX INFO: renamed from: H3 */
    public final void mo51499H3(InterfaceC19071a interfaceC19071a, String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeString("GMA_SDK");
        m48402z0(2, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9206lw
    /* JADX INFO: renamed from: J2 */
    public final void mo51500J2(byte[] bArr) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeByteArray(bArr);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9206lw
    /* JADX INFO: renamed from: N */
    public final void mo51501N(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(7, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9206lw
    /* JADX INFO: renamed from: n2 */
    public final void mo51502n2(int[] iArr) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeIntArray(null);
        m48402z0(4, parcelM48399P);
    }
}
