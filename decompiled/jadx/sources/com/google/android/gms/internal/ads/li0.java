package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class li0 extends BinderC8945ew implements mi0 {
    public li0() {
        super("com.google.android.gms.ads.internal.mediation.client.rtb.ISignalsCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            mo52841s(string);
        } else if (i10 == 2) {
            String string2 = parcel.readString();
            C8983fw.m49470h(parcel);
            mo52840n(string2);
        } else {
            if (i10 != 3) {
                return false;
            }
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo52839a(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
