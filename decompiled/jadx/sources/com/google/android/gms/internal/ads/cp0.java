package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class cp0 extends BinderC8945ew implements dp0 {
    public cp0() {
        super("com.google.android.gms.ads.internal.signals.ISignalCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            parcel.readString();
            parcel.readString();
            C8983fw.m49470h(parcel);
        } else if (i10 == 2) {
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            mo47185h(string);
        } else {
            if (i10 != 3) {
                return false;
            }
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
            C8983fw.m49470h(parcel);
            mo47184K1(string2, string3, bundle);
        }
        parcel2.writeNoException();
        return true;
    }
}
