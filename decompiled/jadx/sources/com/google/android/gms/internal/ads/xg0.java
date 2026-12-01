package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19469x2;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class xg0 extends C8908dw implements IInterface {
    public xg0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    /* JADX INFO: renamed from: A0 */
    public final void m57826A0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(10, parcelM48399P);
    }

    /* JADX INFO: renamed from: G0 */
    public final List m57827G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        ArrayList arrayListM49468f = C8983fw.m49468f(parcelM48400X);
        parcelM48400X.recycle();
        return arrayListM49468f;
    }

    /* JADX INFO: renamed from: H0 */
    public final t70 m57828H0() throws RemoteException {
        Parcel parcelM48400X = m48400X(5, m48399P());
        t70 t70VarM55552a6 = s70.m55552a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return t70VarM55552a6;
    }

    /* JADX INFO: renamed from: I0 */
    public final String m57829I0() throws RemoteException {
        Parcel parcelM48400X = m48400X(7, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: J0 */
    public final void m57830J0() throws RemoteException {
        m48402z0(8, m48399P());
    }

    /* JADX INFO: renamed from: J5 */
    public final void m57831J5(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(9, parcelM48399P);
    }

    /* JADX INFO: renamed from: L0 */
    public final String m57832L0() throws RemoteException {
        Parcel parcelM48400X = m48400X(6, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: O0 */
    public final boolean m57833O0() throws RemoteException {
        Parcel parcelM48400X = m48400X(11, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    /* JADX INFO: renamed from: P0 */
    public final boolean m57834P0() throws RemoteException {
        Parcel parcelM48400X = m48400X(12, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    /* JADX INFO: renamed from: R1 */
    public final Bundle m57835R1() throws RemoteException {
        Parcel parcelM48400X = m48400X(13, m48399P());
        Bundle bundle = (Bundle) C8983fw.m49464b(parcelM48400X, Bundle.CREATOR);
        parcelM48400X.recycle();
        return bundle;
    }

    /* JADX INFO: renamed from: b2 */
    public final InterfaceC19475y2 m57836b2() throws RemoteException {
        Parcel parcelM48400X = m48400X(16, m48399P());
        InterfaceC19475y2 interfaceC19475y2M93632a6 = AbstractBinderC19469x2.m93632a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19475y2M93632a6;
    }

    /* JADX INFO: renamed from: e */
    public final String m57837e() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: e2 */
    public final void m57838e2(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(14, parcelM48399P);
    }

    /* JADX INFO: renamed from: i */
    public final String m57839i() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC19071a m57840l() throws RemoteException {
        Parcel parcelM48400X = m48400X(15, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC19071a m57841m() throws RemoteException {
        Parcel parcelM48400X = m48400X(20, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: o2 */
    public final l70 m57842o2() throws RemoteException {
        Parcel parcelM48400X = m48400X(19, m48399P());
        l70 l70VarM51681a6 = k70.m51681a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return l70VarM51681a6;
    }

    /* JADX INFO: renamed from: v3 */
    public final void m57843v3(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2, InterfaceC19071a interfaceC19071a3) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a2);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a3);
        m48402z0(22, parcelM48399P);
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceC19071a m57844z() throws RemoteException {
        Parcel parcelM48400X = m48400X(21, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }
}
