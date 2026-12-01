package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class kn0 extends BinderC8945ew implements ln0 {
    public kn0() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            mo50165i();
        } else if (i10 == 2) {
            int i12 = parcel.readInt();
            C8983fw.m49470h(parcel);
            mo50164c(i12);
        } else {
            if (i10 != 3) {
                return false;
            }
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo50163a(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
