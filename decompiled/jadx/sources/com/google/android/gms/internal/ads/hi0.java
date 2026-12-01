package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19469x2;
import p680vd.InterfaceC19475y2;

/* JADX INFO: loaded from: classes4.dex */
public final class hi0 extends C8908dw implements ji0 {
    public hi0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: A0 */
    public final boolean mo50348A0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        Parcel parcelM48400X = m48400X(17, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: D3 */
    public final void mo50349D3(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, wh0 wh0Var, sg0 sg0Var, zzr zzrVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, wh0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        m48402z0(13, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: G0 */
    public final zzbyu mo50350G0() throws RemoteException {
        Parcel parcelM48400X = m48400X(2, m48399P());
        zzbyu zzbyuVar = (zzbyu) C8983fw.m49464b(parcelM48400X, zzbyu.CREATOR);
        parcelM48400X.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: H0 */
    public final InterfaceC19475y2 mo50351H0() throws RemoteException {
        Parcel parcelM48400X = m48400X(5, m48399P());
        InterfaceC19475y2 interfaceC19475y2M93632a6 = AbstractBinderC19469x2.m93632a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19475y2M93632a6;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: I1 */
    public final void mo50352I1(InterfaceC19071a interfaceC19071a, String str, Bundle bundle, Bundle bundle2, zzr zzrVar, mi0 mi0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        parcelM48399P.writeString(str);
        C8983fw.m49465c(parcelM48399P, bundle);
        C8983fw.m49465c(parcelM48399P, bundle2);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        C8983fw.m49467e(parcelM48399P, mi0Var);
        m48402z0(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: M4 */
    public final void mo50353M4(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, gi0 gi0Var, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, gi0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(20, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: M5 */
    public final void mo50354M5(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, wh0 wh0Var, sg0 sg0Var, zzr zzrVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, wh0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        C8983fw.m49465c(parcelM48399P, zzrVar);
        m48402z0(21, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: O5 */
    public final void mo50355O5(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, th0 th0Var, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, th0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(23, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: P3 */
    public final void mo50356P3(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, ci0 ci0Var, sg0 sg0Var, zzbmv zzbmvVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, ci0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        C8983fw.m49465c(parcelM48399P, zzbmvVar);
        m48402z0(22, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: S2 */
    public final void mo50357S2(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, zh0 zh0Var, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, zh0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(14, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: e */
    public final zzbyu mo50358e() throws RemoteException {
        Parcel parcelM48400X = m48400X(3, m48399P());
        zzbyu zzbyuVar = (zzbyu) C8983fw.m49464b(parcelM48400X, zzbyu.CREATOR);
        parcelM48400X.recycle();
        return zzbyuVar;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: o0 */
    public final void mo50359o0(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        m48402z0(19, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: q0 */
    public final boolean mo50360q0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        Parcel parcelM48400X = m48400X(24, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: s5 */
    public final boolean mo50361s5(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        Parcel parcelM48400X = m48400X(15, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: z3 */
    public final void mo50362z3(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, gi0 gi0Var, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, gi0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(16, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ji0
    /* JADX INFO: renamed from: z5 */
    public final void mo50363z5(String str, String str2, zzm zzmVar, InterfaceC19071a interfaceC19071a, ci0 ci0Var, sg0 sg0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, ci0Var);
        C8983fw.m49467e(parcelM48399P, sg0Var);
        m48402z0(18, parcelM48399P);
    }
}
