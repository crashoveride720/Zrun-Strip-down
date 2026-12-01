package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.zzba;

/* JADX INFO: loaded from: classes4.dex */
public abstract class rl0 extends BinderC8945ew implements sl0 {
    public rl0() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) C8983fw.m49464b(parcel, ParcelFileDescriptor.CREATOR);
            C8983fw.m49470h(parcel);
            mo49154k5(parcelFileDescriptor);
        } else if (i10 == 2) {
            zzba zzbaVar = (zzba) C8983fw.m49464b(parcel, zzba.CREATOR);
            C8983fw.m49470h(parcel);
            mo49153e4(zzbaVar);
        } else {
            if (i10 != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) C8983fw.m49464b(parcel, ParcelFileDescriptor.CREATOR);
            zzcch zzcchVar = (zzcch) C8983fw.m49464b(parcel, zzcch.CREATOR);
            C8983fw.m49470h(parcel);
            mo49155z4(parcelFileDescriptor2, zzcchVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
