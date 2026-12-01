package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class bk0 extends C8908dw implements dk0 {
    public bk0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: A0 */
    public final void mo47013A0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(13, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: G0 */
    public final boolean mo47014G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(11, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: H0 */
    public final void mo47015H0() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: I0 */
    public final void mo47016I0() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: J0 */
    public final void mo47017J0() throws RemoteException {
        m48402z0(5, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: L0 */
    public final void mo47018L0() throws RemoteException {
        m48402z0(3, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: O3 */
    public final void mo47019O3(Bundle bundle) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, bundle);
        m48402z0(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: P0 */
    public final void mo47020P0() throws RemoteException {
        m48402z0(7, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: g */
    public final void mo47021g() throws RemoteException {
        m48402z0(8, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: i */
    public final void mo47022i() throws RemoteException {
        m48402z0(14, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: i0 */
    public final void mo47023i0(Bundle bundle) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, bundle);
        Parcel parcelM48400X = m48400X(6, parcelM48399P);
        if (parcelM48400X.readInt() != 0) {
            bundle.readFromParcel(parcelM48400X);
        }
        parcelM48400X.recycle();
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: j */
    public final void mo47024j() throws RemoteException {
        m48402z0(10, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: l */
    public final void mo47025l() throws RemoteException {
        m48402z0(9, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: q3 */
    public final void mo47026q3(int i10, int i11, Intent intent) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        parcelM48399P.writeInt(i11);
        C8983fw.m49465c(parcelM48399P, intent);
        m48402z0(12, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.dk0
    /* JADX INFO: renamed from: u4 */
    public final void mo47027u4(int i10, String[] strArr, int[] iArr) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        parcelM48399P.writeStringArray(strArr);
        parcelM48399P.writeIntArray(iArr);
        m48402z0(15, parcelM48399P);
    }
}
