package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class qg0 extends C8908dw implements sg0 {
    public qg0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: E0 */
    public final void mo52312E0(bn0 bn0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, bn0Var);
        m48402z0(16, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: G0 */
    public final void mo53490G0() throws RemoteException {
        m48402z0(2, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: H0 */
    public final void mo53491H0() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: I0 */
    public final void mo53492I0() throws RemoteException {
        m48402z0(6, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: J0 */
    public final void mo49751J0() throws RemoteException {
        m48402z0(8, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: L0 */
    public final void mo53493L0() throws RemoteException {
        m48402z0(5, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: M */
    public final void mo53494M(int i10) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: N0 */
    public final void mo53495N0() throws RemoteException {
        m48402z0(15, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: O0 */
    public final void mo52313O0() throws RemoteException {
        m48402z0(11, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: P0 */
    public final void mo52314P0() throws RemoteException {
        m48402z0(13, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: Q */
    public final void mo53496Q(String str) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: Q0 */
    public final void mo52315Q0() throws RemoteException {
        m48402z0(18, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: V5 */
    public final void mo53497V5(int i10, String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        parcelM48399P.writeString(str);
        m48402z0(22, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: a1 */
    public final void mo53498a1(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(23, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: g3 */
    public final void mo52316g3(zzcdf zzcdfVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: i */
    public final void mo53499i() throws RemoteException {
        m48402z0(1, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: j3 */
    public final void mo53500j3(String str, String str2) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        parcelM48399P.writeString(str2);
        m48402z0(9, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: m */
    public final void mo53501m() throws RemoteException {
        m48402z0(20, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: m1 */
    public final void mo53502m1(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(24, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: q */
    public final void mo52317q() throws RemoteException {
        m48402z0(25, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: r0 */
    public final void mo53503r0(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(3, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sg0
    /* JADX INFO: renamed from: t5 */
    public final void mo53504t5(k80 k80Var, String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, k80Var);
        parcelM48399P.writeString(str);
        m48402z0(10, parcelM48399P);
    }
}
