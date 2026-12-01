package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class k70 extends BinderC8945ew implements l70 {
    public k70() {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
    }

    /* JADX INFO: renamed from: a6 */
    public static l70 m51681a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        return iInterfaceQueryLocalInterface instanceof l70 ? (l70) iInterfaceQueryLocalInterface : new j70(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 2) {
            String strMo46854k = mo46854k();
            parcel2.writeNoException();
            parcel2.writeString(strMo46854k);
            return true;
        }
        if (i10 != 3) {
            return false;
        }
        List listMo46855p = mo46855p();
        parcel2.writeNoException();
        parcel2.writeList(listMo46855p);
        return true;
    }
}
