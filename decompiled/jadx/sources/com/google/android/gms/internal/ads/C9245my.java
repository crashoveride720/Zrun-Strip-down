package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.my */
/* JADX INFO: loaded from: classes4.dex */
public final class C9245my extends C8908dw implements InterfaceC9320oy {
    public C9245my(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: Z */
    public final void mo49698Z(zze zzeVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzeVar);
        m48402z0(3, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: b */
    public final void mo49699b(int i10) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeInt(i10);
        m48402z0(2, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9320oy
    /* JADX INFO: renamed from: z1 */
    public final void mo49700z1(InterfaceC9208ly interfaceC9208ly) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC9208ly);
        m48402z0(1, parcelM48399P);
    }
}
