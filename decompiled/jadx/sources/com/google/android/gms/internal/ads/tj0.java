package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class tj0 extends BinderC8945ew implements uj0 {
    public tj0() {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
    }

    /* JADX INFO: renamed from: a6 */
    public static uj0 m56152a6(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        return iInterfaceQueryLocalInterface instanceof uj0 ? (uj0) iInterfaceQueryLocalInterface : new sj0(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        switch (i10) {
            case 1:
                Intent intent = (Intent) C8983fw.m49464b(parcel, Intent.CREATOR);
                C8983fw.m49470h(parcel);
                mo47746B0(intent);
                break;
            case 2:
                InterfaceC19071a interfaceC19071aM92461X = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                String string = parcel.readString();
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo47751c3(interfaceC19071aM92461X, string, string2);
                break;
            case 3:
                mo47752e();
                break;
            case 4:
                InterfaceC19071a interfaceC19071aM92461X2 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47747T(interfaceC19071aM92461X2);
                break;
            case 5:
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                InterfaceC19071a interfaceC19071aM92461X3 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                C8983fw.m49470h(parcel);
                mo47748T2(strArrCreateStringArray, iArrCreateIntArray, interfaceC19071aM92461X3);
                break;
            case 6:
                InterfaceC19071a interfaceC19071aM92461X4 = InterfaceC19071a.a.m92461X(parcel.readStrongBinder());
                zza zzaVar = (zza) C8983fw.m49464b(parcel, zza.CREATOR);
                C8983fw.m49470h(parcel);
                mo47749Y5(interfaceC19071aM92461X4, zzaVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
