package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19469x2;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class yg0 extends C8908dw implements ah0 {
    public yg0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: A */
    public final void mo46239A() throws RemoteException {
        m48402z0(26, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: C5 */
    public final void mo46240C5(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2, InterfaceC19071a interfaceC19071a3) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a2);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a3);
        m48402z0(21, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: G0 */
    public final List mo46241G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        ArrayList arrayListM49468f = C8983fw.m49468f(parcelM48400X);
        parcelM48400X.recycle();
        return arrayListM49468f;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: G4 */
    public final void mo46242G4(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(22, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: H0 */
    public final t70 mo46243H0() throws RemoteException {
        Parcel parcelM48400X = m48400X(5, m48399P());
        t70 t70VarM55552a6 = s70.m55552a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return t70VarM55552a6;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: I */
    public final float mo46244I() throws RemoteException {
        Parcel parcelM48400X = m48400X(25, m48399P());
        float f10 = parcelM48400X.readFloat();
        parcelM48400X.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: I0 */
    public final String mo46245I0() throws RemoteException {
        Parcel parcelM48400X = m48400X(7, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: J0 */
    public final double mo46246J0() throws RemoteException {
        Parcel parcelM48400X = m48400X(8, m48399P());
        double d10 = parcelM48400X.readDouble();
        parcelM48400X.recycle();
        return d10;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: K0 */
    public final String mo46247K0() throws RemoteException {
        Parcel parcelM48400X = m48400X(9, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: L0 */
    public final String mo46248L0() throws RemoteException {
        Parcel parcelM48400X = m48400X(6, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: M0 */
    public final String mo46249M0() throws RemoteException {
        Parcel parcelM48400X = m48400X(10, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: N0 */
    public final InterfaceC19071a mo46250N0() throws RemoteException {
        Parcel parcelM48400X = m48400X(14, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: O0 */
    public final InterfaceC19475y2 mo46251O0() throws RemoteException {
        Parcel parcelM48400X = m48400X(11, m48399P());
        InterfaceC19475y2 interfaceC19475y2M93632a6 = AbstractBinderC19469x2.m93632a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19475y2M93632a6;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: P0 */
    public final l70 mo46252P0() throws RemoteException {
        Parcel parcelM48400X = m48400X(12, m48399P());
        l70 l70VarM51681a6 = k70.m51681a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return l70VarM51681a6;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: Q0 */
    public final boolean mo46253Q0() throws RemoteException {
        Parcel parcelM48400X = m48400X(17, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: e */
    public final String mo46254e() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: f */
    public final Bundle mo46255f() throws RemoteException {
        Parcel parcelM48400X = m48400X(16, m48399P());
        Bundle bundle = (Bundle) C8983fw.m49464b(parcelM48400X, Bundle.CREATOR);
        parcelM48400X.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: g */
    public final InterfaceC19071a mo46256g() throws RemoteException {
        Parcel parcelM48400X = m48400X(13, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: i */
    public final String mo46257i() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: l */
    public final InterfaceC19071a mo46258l() throws RemoteException {
        Parcel parcelM48400X = m48400X(15, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: m */
    public final boolean mo46259m() throws RemoteException {
        Parcel parcelM48400X = m48400X(18, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: q */
    public final float mo46260q() throws RemoteException {
        Parcel parcelM48400X = m48400X(23, m48399P());
        float f10 = parcelM48400X.readFloat();
        parcelM48400X.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: u */
    public final float mo46261u() throws RemoteException {
        Parcel parcelM48400X = m48400X(24, m48399P());
        float f10 = parcelM48400X.readFloat();
        parcelM48400X.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: v0 */
    public final void mo46262v0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(20, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ah0
    /* JADX INFO: renamed from: z */
    public final void mo46263z() throws RemoteException {
        m48402z0(19, m48399P());
    }
}
