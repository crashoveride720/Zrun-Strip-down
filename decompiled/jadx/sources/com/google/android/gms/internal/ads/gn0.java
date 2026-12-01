package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.client.zze;

/* JADX INFO: loaded from: classes4.dex */
public abstract class gn0 extends BinderC8945ew implements hn0 {
    public gn0() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        bn0 zm0Var;
        switch (i10) {
            case 1:
                mo49392i();
                break;
            case 2:
                mo49387G0();
                break;
            case 3:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    zm0Var = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
                    zm0Var = iInterfaceQueryLocalInterface instanceof bn0 ? (bn0) iInterfaceQueryLocalInterface : new zm0(strongBinder);
                }
                C8983fw.m49470h(parcel);
                mo49393r4(zm0Var);
                break;
            case 4:
                int i12 = parcel.readInt();
                C8983fw.m49470h(parcel);
                mo49390d(i12);
                break;
            case 5:
                zze zzeVar = (zze) C8983fw.m49464b(parcel, zze.CREATOR);
                C8983fw.m49470h(parcel);
                mo49391e3(zzeVar);
                break;
            case 6:
                mo49388I0();
                break;
            case 7:
                mo49389J0();
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
