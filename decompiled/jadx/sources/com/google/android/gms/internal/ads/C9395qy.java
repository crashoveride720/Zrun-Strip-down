package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.qy */
/* JADX INFO: loaded from: classes4.dex */
public final class C9395qy extends C8908dw implements InterfaceC9469sy {
    public C9395qy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9469sy
    /* JADX INFO: renamed from: G0 */
    public final void mo50966G0() throws RemoteException {
        m48402z0(5, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9469sy
    /* JADX INFO: renamed from: h0 */
    public final void mo50968h0(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(3, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9469sy
    /* JADX INFO: renamed from: i */
    public final void mo50969i() throws RemoteException {
        m48402z0(4, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9469sy
    /* JADX INFO: renamed from: p */
    public final void mo50970p() throws RemoteException {
        m48402z0(1, m48399P());
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9469sy
    public final void zzc() throws RemoteException {
        m48402z0(2, m48399P());
    }
}
