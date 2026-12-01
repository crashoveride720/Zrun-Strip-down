package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zc0 extends BinderC8945ew implements ad0 {
    public zc0() {
        super("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
    }

    /* JADX INFO: renamed from: a6 */
    public static ad0 m58615a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.initialization.IAdapterInitializationCallback");
        return iInterfaceQueryLocalInterface instanceof ad0 ? (ad0) iInterfaceQueryLocalInterface : new yc0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 2) {
            mo46196i();
        } else {
            if (i10 != 3) {
                return false;
            }
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            mo46197n(string);
        }
        parcel2.writeNoException();
        return true;
    }
}
