package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class lm0 extends BinderC8945ew implements mm0 {
    public lm0() {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String strMo51404k = mo51404k();
            parcel2.writeNoException();
            parcel2.writeString(strMo51404k);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iMo51405p = mo51405p();
            parcel2.writeNoException();
            parcel2.writeInt(iMo51405p);
        }
        return true;
    }
}
