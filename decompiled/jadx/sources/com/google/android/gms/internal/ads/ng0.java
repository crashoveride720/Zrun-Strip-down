package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.List;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19469x2;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class ng0 extends C8908dw implements pg0 {
    public ng0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: A */
    public final ah0 mo52791A() throws RemoteException {
        ah0 yg0Var;
        Parcel parcelM48400X = m48400X(27, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            yg0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            yg0Var = iInterfaceQueryLocalInterface instanceof ah0 ? (ah0) iInterfaceQueryLocalInterface : new yg0(strongBinder);
        }
        parcelM48400X.recycle();
        return yg0Var;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: A5 */
    public final void mo52792A5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, String str2, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(7, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: C */
    public final zzbyu mo52793C() throws RemoteException {
        Parcel parcelM48400X = m48400X(33, m48399P());
        zzbyu zzbyuVar = (zzbyu) C8983fw.m49464b(parcelM48400X, zzbyu.CREATOR);
        parcelM48400X.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: D */
    public final zzbyu mo52794D() throws RemoteException {
        Parcel parcelM48400X = m48400X(34, m48399P());
        zzbyu zzbyuVar = (zzbyu) C8983fw.m49464b(parcelM48400X, zzbyu.CREATOR);
        parcelM48400X.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: F5 */
    public final void mo52795F5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(32, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: G0 */
    public final InterfaceC19071a mo52796G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19071aM92461X;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: H0 */
    public final void mo52797H0() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: I */
    public final InterfaceC19475y2 mo52798I() throws RemoteException {
        Parcel parcelM48400X = m48400X(26, m48399P());
        InterfaceC19475y2 interfaceC19475y2M93632a6 = AbstractBinderC19469x2.m93632a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19475y2M93632a6;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: J3 */
    public final void mo52799J3(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(38, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: K0 */
    public final void mo52800K0() throws RemoteException {
        m48402z0(8, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: L0 */
    public final void mo52801L0() throws RemoteException {
        m48402z0(5, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: M0 */
    public final void mo52802M0() throws RemoteException {
        m48402z0(9, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: N0 */
    public final boolean mo52803N0() throws RemoteException {
        Parcel parcelM48400X = m48400X(13, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: P1 */
    public final void mo52804P1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(39, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: R0 */
    public final boolean mo52806R0() throws RemoteException {
        Parcel parcelM48400X = m48400X(22, m48399P());
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: V1 */
    public final void mo52808V1(boolean z10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        ClassLoader classLoader = C8983fw.f47756a;
        parcelM48399P.writeInt(z10 ? 1 : 0);
        m48402z0(25, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: V3 */
    public final void mo52809V3(zzm zzmVar, String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        m48402z0(11, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: a2 */
    public final void mo52810a2(InterfaceC19071a interfaceC19071a, zzr zzrVar, zzm zzmVar, String str, String str2, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(35, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: a5 */
    public final void mo52811a5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, String str2, sg0 sg0Var, zzbmv zzbmvVar, List list) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        C8983fw.m49465c(parcelM48399P, zzbmvVar);
        parcelM48399P.writeStringList(list);
        m48402z0(14, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: b0 */
    public final xg0 mo52813b0() throws RemoteException {
        xg0 xg0Var;
        Parcel parcelM48400X = m48400X(16, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            xg0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            xg0Var = iInterfaceQueryLocalInterface instanceof xg0 ? (xg0) iInterfaceQueryLocalInterface : new xg0(strongBinder);
        }
        parcelM48400X.recycle();
        return xg0Var;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: c2 */
    public final void mo52817c2(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(28, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: d1 */
    public final void mo52818d1(InterfaceC19071a interfaceC19071a, xm0 xm0Var, List list) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, xm0Var);
        parcelM48399P.writeStringList(list);
        m48402z0(23, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: g */
    public final void mo52821g() throws RemoteException {
        m48402z0(12, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: i1 */
    public final void mo52822i1(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(37, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: q2 */
    public final void mo52825q2(InterfaceC19071a interfaceC19071a, zzr zzrVar, zzm zzmVar, String str, String str2, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(6, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: q5 */
    public final void mo52826q5(InterfaceC19071a interfaceC19071a, zzm zzmVar, String str, xm0 xm0Var, String str2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        parcelM48399P.writeString(null);
        C8983fw.m49467e(parcelM48399P, xm0Var);
        parcelM48399P.writeString(str2);
        m48402z0(10, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: r */
    public final vg0 mo52827r() throws RemoteException {
        vg0 tg0Var;
        Parcel parcelM48400X = m48400X(36, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            tg0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            tg0Var = iInterfaceQueryLocalInterface instanceof vg0 ? (vg0) iInterfaceQueryLocalInterface : new tg0(strongBinder);
        }
        parcelM48400X.recycle();
        return tg0Var;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: t4 */
    public final void mo52828t4(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(30, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: u0 */
    public final wg0 mo52829u0() throws RemoteException {
        wg0 wg0Var;
        Parcel parcelM48400X = m48400X(15, m48399P());
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            wg0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            wg0Var = iInterfaceQueryLocalInterface instanceof wg0 ? (wg0) iInterfaceQueryLocalInterface : new wg0(strongBinder);
        }
        parcelM48400X.recycle();
        return wg0Var;
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: u2 */
    public final void mo52830u2(InterfaceC19071a interfaceC19071a, ad0 ad0Var, List list) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, ad0Var);
        parcelM48399P.writeTypedList(list);
        m48402z0(31, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.pg0
    /* JADX INFO: renamed from: v0 */
    public final void mo52831v0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(21, parcelM48399P);
    }
}
