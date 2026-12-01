package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s70 extends BinderC8945ew implements t70 {
    public s70() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
    }

    /* JADX INFO: renamed from: a6 */
    public static t70 m55552a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof t70 ? (t70) iInterfaceQueryLocalInterface : new r70(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                InterfaceC19071a interfaceC19071aMo48579k = mo48579k();
                parcel2.writeNoException();
                C8983fw.m49467e(parcel2, interfaceC19071aMo48579k);
                return true;
            case 2:
                Uri uriMo48580p = mo48580p();
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, uriMo48580p);
                return true;
            case 3:
                double dZzc = zzc();
                parcel2.writeNoException();
                parcel2.writeDouble(dZzc);
                return true;
            case 4:
                int iMo48578j = mo48578j();
                parcel2.writeNoException();
                parcel2.writeInt(iMo48578j);
                return true;
            case 5:
                int iMo48577i = mo48577i();
                parcel2.writeNoException();
                parcel2.writeInt(iMo48577i);
                return true;
            case 6:
                Map mapMo48576G0 = mo48576G0();
                parcel2.writeNoException();
                parcel2.writeMap(mapMo48576G0);
                return true;
            default:
                return false;
        }
    }
}
