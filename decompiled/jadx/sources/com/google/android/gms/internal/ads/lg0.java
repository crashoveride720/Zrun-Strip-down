package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class lg0 extends BinderC8945ew implements mg0 {
    public lg0() {
        super("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    /* JADX INFO: renamed from: a6 */
    public static mg0 m52283a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
        return iInterfaceQueryLocalInterface instanceof mg0 ? (mg0) iInterfaceQueryLocalInterface : new kg0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            String string = parcel.readString();
            C8983fw.m49470h(parcel);
            pg0 pg0VarMo50733h = mo50733h(string);
            parcel2.writeNoException();
            C8983fw.m49467e(parcel2, pg0VarMo50733h);
        } else if (i10 == 2) {
            String string2 = parcel.readString();
            C8983fw.m49470h(parcel);
            boolean zMo50734o = mo50734o(string2);
            parcel2.writeNoException();
            parcel2.writeInt(zMo50734o ? 1 : 0);
        } else if (i10 == 3) {
            String string3 = parcel.readString();
            C8983fw.m49470h(parcel);
            ji0 ji0VarMo50732S = mo50732S(string3);
            parcel2.writeNoException();
            C8983fw.m49467e(parcel2, ji0VarMo50732S);
        } else {
            if (i10 != 4) {
                return false;
            }
            String string4 = parcel.readString();
            C8983fw.m49470h(parcel);
            boolean zMo50731F = mo50731F(string4);
            parcel2.writeNoException();
            parcel2.writeInt(zMo50731F ? 1 : 0);
        }
        return true;
    }
}
