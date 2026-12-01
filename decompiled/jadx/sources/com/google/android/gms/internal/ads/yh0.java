package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class yh0 extends BinderC8945ew implements zh0 {
    public yh0() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.IInterstitialCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 2) {
            mo50741i();
        } else if (i10 == 3) {
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            mo50742n(string);
        } else {
            if (i10 != 4) {
                return false;
            }
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo50740a(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
