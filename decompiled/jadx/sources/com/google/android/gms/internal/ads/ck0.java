package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ck0 extends BinderC8945ew implements dk0 {
    public ck0() {
        super("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    /* JADX INFO: renamed from: a6 */
    public static dk0 m47815a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
        return iInterfaceQueryLocalInterface instanceof dk0 ? (dk0) iInterfaceQueryLocalInterface : new bk0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                Bundle bundle = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo47019O3(bundle);
                parcel2.writeNoException();
                return true;
            case 2:
                mo47015H0();
                parcel2.writeNoException();
                return true;
            case 3:
                mo47018L0();
                parcel2.writeNoException();
                return true;
            case 4:
                mo47016I0();
                parcel2.writeNoException();
                return true;
            case 5:
                mo47017J0();
                parcel2.writeNoException();
                return true;
            case 6:
                Bundle bundle2 = (Bundle) C8983fw.m49464b(parcel, Bundle.CREATOR);
                C8983fw.m49470h(parcel);
                mo47023i0(bundle2);
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, bundle2);
                return true;
            case 7:
                mo47020P0();
                parcel2.writeNoException();
                return true;
            case 8:
                mo47021g();
                parcel2.writeNoException();
                return true;
            case 9:
                mo47025l();
                parcel2.writeNoException();
                return true;
            case 10:
                mo47024j();
                parcel2.writeNoException();
                return true;
            case 11:
                boolean zMo47014G0 = mo47014G0();
                parcel2.writeNoException();
                ClassLoader classLoader = C8983fw.f47756a;
                parcel2.writeInt(zMo47014G0 ? 1 : 0);
                return true;
            case 12:
                int i12 = parcel.readInt();
                int i13 = parcel.readInt();
                Intent intent = (Intent) C8983fw.m49464b(parcel, Intent.CREATOR);
                C8983fw.m49470h(parcel);
                mo47026q3(i12, i13, intent);
                parcel2.writeNoException();
                return true;
            case 13:
                InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                return true;
            case 14:
                mo47022i();
                parcel2.writeNoException();
                return true;
            case 15:
                int i14 = parcel.readInt();
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                C8983fw.m49470h(parcel);
                mo47027u4(i14, strArrCreateStringArray, iArrCreateIntArray);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
