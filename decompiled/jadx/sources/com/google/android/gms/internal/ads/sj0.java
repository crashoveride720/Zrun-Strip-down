package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class sj0 extends C8908dw implements uj0 {
    public sj0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: B0 */
    public final void mo47746B0(Intent intent) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, intent);
        m48402z0(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: T */
    public final void mo47747T(InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(4, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: T2 */
    public final void mo47748T2(String[] strArr, int[] iArr, InterfaceC19071a interfaceC19071a) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeStringArray(strArr);
        parcelM48399P.writeIntArray(iArr);
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        m48402z0(5, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: Y5 */
    public final void mo47749Y5(InterfaceC19071a interfaceC19071a, zza zzaVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49465c(parcelM48399P, zzaVar);
        m48402z0(6, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.uj0
    /* JADX INFO: renamed from: e */
    public final void mo47752e() throws RemoteException {
        m48402z0(3, m48399P());
    }
}
