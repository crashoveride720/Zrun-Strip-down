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
public final class wg0 extends C8908dw implements IInterface {
    public wg0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
    }

    /* JADX INFO: renamed from: G0 */
    public final List m57380G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        ArrayList arrayListM49468f = C8983fw.m49468f(parcelM48400X);
        parcelM48400X.recycle();
        return arrayListM49468f;
    }

    /* JADX INFO: renamed from: H0 */
    public final t70 m57381H0() throws RemoteException {
        Parcel parcelM48400X = m48400X(5, m48399P());
        t70 t70VarM55552a6 = s70.m55552a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return t70VarM55552a6;
    }

    /* JADX INFO: renamed from: J0 */
    public final String m57382J0() throws RemoteException {
        Parcel parcelM48400X = m48400X(8, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: K0 */
    public final String m57383K0() throws RemoteException {
        Parcel parcelM48400X = m48400X(9, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: L0 */
    public final String m57384L0() throws RemoteException {
        Parcel parcelM48400X = m48400X(6, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: M0 */
    public final void m57385M0() throws RemoteException {
        m48402z0(10, m48399P());
    }

    /* JADX INFO: renamed from: N0 */
    public final boolean m57386N0() throws RemoteException {
        Parcel parcelM48400X = m48400X(14, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    /* JADX INFO: renamed from: Q3 */
    public final l70 m57387Q3() throws RemoteException {
        Parcel parcelM48400X = m48400X(19, m48399P());
        l70 l70VarM51681a6 = k70.m51681a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return l70VarM51681a6;
    }

    /* JADX INFO: renamed from: R1 */
    public final double m57388R1() throws RemoteException {
        Parcel parcelM48400X = m48400X(7, m48399P());
        double d10 = parcelM48400X.readDouble();
        parcelM48400X.recycle();
        return d10;
    }

    /* JADX INFO: renamed from: U3 */
    public final InterfaceC19071a m57389U3() throws RemoteException {
        Parcel parcelM48400X = m48400X(20, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: b2 */
    public final Bundle m57390b2() throws RemoteException {
        Parcel parcelM48400X = m48400X(15, m48399P());
        Bundle bundle = (Bundle) C8983fw.m49464b(parcelM48400X, Bundle.CREATOR);
        parcelM48400X.recycle();
        return bundle;
    }

    /* JADX INFO: renamed from: d0 */
    public final void m57391d0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(11, parcelM48399P);
    }

    /* JADX INFO: renamed from: d4 */
    public final InterfaceC19071a m57392d4() throws RemoteException {
        Parcel parcelM48400X = m48400X(21, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: e */
    public final String m57393e() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m57394g() throws RemoteException {
        Parcel parcelM48400X = m48400X(13, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m57395g0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(12, parcelM48399P);
    }

    /* JADX INFO: renamed from: i */
    public final String m57396i() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    /* JADX INFO: renamed from: i4 */
    public final void m57397i4(InterfaceC19071a interfaceC19071a, InterfaceC19071a interfaceC19071a2, InterfaceC19071a interfaceC19071a3) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a2);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a3);
        m48402z0(22, parcelM48399P);
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC19071a m57398m() throws RemoteException {
        Parcel parcelM48400X = m48400X(18, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    /* JADX INFO: renamed from: o2 */
    public final void m57399o2(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(16, parcelM48399P);
    }

    /* JADX INFO: renamed from: v3 */
    public final InterfaceC19475y2 m57400v3() throws RemoteException {
        Parcel parcelM48400X = m48400X(17, m48399P());
        InterfaceC19475y2 interfaceC19475y2M93632a6 = AbstractBinderC19469x2.m93632a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19475y2M93632a6;
    }
}
