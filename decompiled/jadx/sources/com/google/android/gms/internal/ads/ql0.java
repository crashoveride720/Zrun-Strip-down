package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzba;

/* JADX INFO: loaded from: classes4.dex */
public final class ql0 extends C8908dw implements sl0 {
    public ql0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: e4 */
    public final void mo49153e4(zzba zzbaVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, zzbaVar);
        m48402z0(2, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: k5 */
    public final void mo49154k5(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, parcelFileDescriptor);
        m48402z0(1, parcelM48399P);
    }

    @Override // com.google.android.gms.internal.ads.sl0
    /* JADX INFO: renamed from: z4 */
    public final void mo49155z4(ParcelFileDescriptor parcelFileDescriptor, zzcch zzcchVar) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49465c(parcelM48399P, parcelFileDescriptor);
        C8983fw.m49465c(parcelM48399P, zzcchVar);
        m48402z0(3, parcelM48399P);
    }
}
