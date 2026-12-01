package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class v70 extends C8908dw implements x70 {
    public v70(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: D2 */
    public final void mo47336D2(String str, InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: M1 */
    public final void mo47344M1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(7, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: N2 */
    public final void mo47346N2(q70 q70Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, q70Var);
        m48402z0(8, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: O */
    public final void mo47347O(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(3, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: S1 */
    public final void mo47350S1(InterfaceC19071a interfaceC19071a, int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeInt(i10);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: f1 */
    public final void mo47355f1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(6, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: o */
    public final InterfaceC19071a mo47357o(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        Parcel parcelM48400X = m48400X(2, parcelM48399P);
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.x70
    /* JADX INFO: renamed from: u1 */
    public final void mo47359u1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(9, parcelM48399P);
    }
}
