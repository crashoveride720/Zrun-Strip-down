package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public final class jn0 extends C8908dw implements ln0 {
    public jn0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: a */
    public final void mo50163a(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(3, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: c */
    public final void mo50164c(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(2, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.ln0
    /* JADX INFO: renamed from: i */
    public final void mo50165i() throws RemoteException {
        m48402z0(1, m48399P());
    }
}
