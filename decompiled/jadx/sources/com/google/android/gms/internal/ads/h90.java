package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19451u2;
import p680vd.AbstractBinderC19469x2;
import p680vd.InterfaceC19457v2;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class h90 extends C8908dw implements j90 {
    public h90(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: C */
    public final InterfaceC19457v2 mo50252C() throws RemoteException {
        Parcel parcelM48400X = m48400X(31, m48399P());
        InterfaceC19457v2 interfaceC19457v2M93594a6 = AbstractBinderC19451u2.m93594a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19457v2M93594a6;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: G0 */
    public final List mo50253G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        ArrayList arrayListM49468f = C8983fw.m49468f(parcelM48400X);
        parcelM48400X.recycle();
        return arrayListM49468f;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: H0 */
    public final t70 mo50254H0() throws RemoteException {
        t70 r70Var;
        Parcel parcelM48400X = m48400X(5, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            r70Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            r70Var = iInterfaceQueryLocalInterface instanceof t70 ? (t70) iInterfaceQueryLocalInterface : new r70(strongBinder);
        }
        parcelM48400X.recycle();
        return r70Var;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: I0 */
    public final String mo50255I0() throws RemoteException {
        Parcel parcelM48400X = m48400X(7, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: J0 */
    public final double mo50256J0() throws RemoteException {
        Parcel parcelM48400X = m48400X(8, m48399P());
        double d10 = parcelM48400X.readDouble();
        parcelM48400X.recycle();
        return d10;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: K0 */
    public final String mo50257K0() throws RemoteException {
        Parcel parcelM48400X = m48400X(9, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: L0 */
    public final String mo50258L0() throws RemoteException {
        Parcel parcelM48400X = m48400X(6, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: M0 */
    public final String mo50259M0() throws RemoteException {
        Parcel parcelM48400X = m48400X(10, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: N0 */
    public final l70 mo50260N0() throws RemoteException {
        l70 j70Var;
        Parcel parcelM48400X = m48400X(14, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            j70Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            j70Var = iInterfaceQueryLocalInterface instanceof l70 ? (l70) iInterfaceQueryLocalInterface : new j70(strongBinder);
        }
        parcelM48400X.recycle();
        return j70Var;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: O0 */
    public final InterfaceC19475y2 mo50261O0() throws RemoteException {
        Parcel parcelM48400X = m48400X(11, m48399P());
        InterfaceC19475y2 interfaceC19475y2M93632a6 = AbstractBinderC19469x2.m93632a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19475y2M93632a6;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: e */
    public final String mo50262e() throws RemoteException {
        Parcel parcelM48400X = m48400X(4, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: i */
    public final String mo50263i() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        String string = parcelM48400X.readString();
        parcelM48400X.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: m */
    public final InterfaceC19071a mo50264m() throws RemoteException {
        Parcel parcelM48400X = m48400X(18, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: q */
    public final List mo50265q() throws RemoteException {
        Parcel parcelM48400X = m48400X(23, m48399P());
        ArrayList arrayListM49468f = C8983fw.m49468f(parcelM48400X);
        parcelM48400X.recycle();
        return arrayListM49468f;
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: w2 */
    public final void mo50266w2(Bundle bundle) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, bundle);
        m48402z0(33, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.j90
    /* JADX INFO: renamed from: z */
    public final InterfaceC19071a mo50267z() throws RemoteException {
        Parcel parcelM48400X = m48400X(19, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }
}
