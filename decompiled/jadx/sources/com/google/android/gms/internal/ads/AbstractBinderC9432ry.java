package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ry */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC9432ry extends BinderC8945ew implements InterfaceC9469sy {
    public AbstractBinderC9432ry() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            mo50970p();
        } else if (i10 == 2) {
            zzc();
        } else if (i10 == 3) {
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo50968h0(zzeVar);
        } else if (i10 == 4) {
            mo50969i();
        } else {
            if (i10 != 5) {
                return false;
            }
            mo50966G0();
        }
        parcel2.writeNoException();
        return true;
    }
}
