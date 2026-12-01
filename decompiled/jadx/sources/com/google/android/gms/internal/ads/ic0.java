package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ic0 extends BinderC8945ew implements jc0 {
    public ic0() {
        super("com.google.android.gms.ads.internal.h5.client.IH5AdsManager");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            mo46017s(string);
        } else {
            if (i10 != 2) {
                return false;
            }
            mo46016G0();
        }
        parcel2.writeNoException();
        return true;
    }
}
