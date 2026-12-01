package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class an0 extends BinderC8945ew implements bn0 {
    public an0() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
    }

    /* JADX INFO: renamed from: a6 */
    public static bn0 m46346a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
        return iInterfaceQueryLocalInterface instanceof bn0 ? (bn0) iInterfaceQueryLocalInterface : new zm0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String strMo47160i = mo47160i();
            parcel2.writeNoException();
            parcel2.writeString(strMo47160i);
        } else {
            if (i10 != 2) {
                return false;
            }
            int iMo47159G0 = mo47159G0();
            parcel2.writeNoException();
            parcel2.writeInt(iMo47159G0);
        }
        return true;
    }
}
