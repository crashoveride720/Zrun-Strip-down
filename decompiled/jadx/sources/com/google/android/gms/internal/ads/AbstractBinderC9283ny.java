package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ny */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractBinderC9283ny extends BinderC8945ew implements InterfaceC9320oy {
    public AbstractBinderC9283ny() {
        super("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
    }

    /* JADX INFO: renamed from: a6 */
    public static InterfaceC9320oy m53656a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAdLoadCallback");
        return iInterfaceQueryLocalInterface instanceof InterfaceC9320oy ? (InterfaceC9320oy) iInterfaceQueryLocalInterface : new C9245my(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        InterfaceC9208ly c9133jy;
        if (i10 == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                c9133jy = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.appopen.client.IAppOpenAd");
                c9133jy = iInterfaceQueryLocalInterface instanceof InterfaceC9208ly ? (InterfaceC9208ly) iInterfaceQueryLocalInterface : new C9133jy(strongBinder);
            }
            C8983fw.m49470h(parcel);
            mo49700z1(c9133jy);
        } else if (i10 == 2) {
            int i12 = parcel.readInt();
            C8983fw.m49470h(parcel);
            mo49699b(i12);
        } else {
            if (i10 != 3) {
                return false;
            }
            zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
            C8983fw.m49470h(parcel);
            mo49698Z(zzeVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
