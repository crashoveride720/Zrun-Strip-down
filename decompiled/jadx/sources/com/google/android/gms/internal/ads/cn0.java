package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zzm;
import p658ue.InterfaceC19071a;
import p680vd.AbstractBinderC19451u2;
import p680vd.InterfaceC19457v2;

/* JADX INFO: loaded from: classes4.dex */
public final class cn0 extends C8908dw implements en0 {
    public cn0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: K0 */
    public final InterfaceC19457v2 mo47862K0() throws RemoteException {
        Parcel parcelM48400X = m48400X(12, m48399P());
        InterfaceC19457v2 interfaceC19457v2M93594a6 = AbstractBinderC19451u2.m93594a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return interfaceC19457v2M93594a6;
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: T3 */
    public final void mo47863T3(hn0 hn0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, hn0Var);
        m48402z0(2, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: e1 */
    public final void mo47864e1(zzm zzmVar, ln0 ln0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, ln0Var);
        m48402z0(14, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: n0 */
    public final void mo47865n0(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.en0
    /* JADX INFO: renamed from: t1 */
    public final void mo47866t1(zzm zzmVar, ln0 ln0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzmVar);
        C8983fw.m49467e(parcelM48399P, ln0Var);
        m48402z0(1, parcelM48399P);
    }
}
