package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ol0 extends BinderC8945ew implements pl0 {
    public ol0() {
        super("com.google.android.gms.ads.internal.request.IAdRequestService");
    }

    @Override // com.google.android.gms.internal.ads.BinderC8945ew
    /* JADX INFO: renamed from: Z5 */
    public final boolean mo45561Z5(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        sl0 ql0Var = null;
        tl0 tl0Var = null;
        sl0 ql0Var2 = null;
        sl0 ql0Var3 = null;
        sl0 ql0Var4 = null;
        switch (i10) {
            case 1:
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                C8983fw.m49466d(parcel2, null);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.request.IAdResponseListener");
                }
                C8983fw.m49470h(parcel);
                parcel2.writeNoException();
                return true;
            case 3:
            default:
                return false;
            case 4:
                zzcch zzcchVar = (zzcch) C8983fw.m49464b(parcel, zzcch.CREATOR);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    ql0Var = iInterfaceQueryLocalInterface instanceof sl0 ? (sl0) iInterfaceQueryLocalInterface : new ql0(strongBinder2);
                }
                C8983fw.m49470h(parcel);
                mo53510v2(zzcchVar, ql0Var);
                parcel2.writeNoException();
                return true;
            case 5:
                zzcch zzcchVar2 = (zzcch) C8983fw.m49464b(parcel, zzcch.CREATOR);
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    ql0Var4 = iInterfaceQueryLocalInterface2 instanceof sl0 ? (sl0) iInterfaceQueryLocalInterface2 : new ql0(strongBinder3);
                }
                C8983fw.m49470h(parcel);
                mo53506A3(zzcchVar2, ql0Var4);
                parcel2.writeNoException();
                return true;
            case 6:
                zzcch zzcchVar3 = (zzcch) C8983fw.m49464b(parcel, zzcch.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    ql0Var3 = iInterfaceQueryLocalInterface3 instanceof sl0 ? (sl0) iInterfaceQueryLocalInterface3 : new ql0(strongBinder4);
                }
                C8983fw.m49470h(parcel);
                mo53509n3(zzcchVar3, ql0Var3);
                parcel2.writeNoException();
                return true;
            case 7:
                String string = parcel.readString();
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
                    ql0Var2 = iInterfaceQueryLocalInterface4 instanceof sl0 ? (sl0) iInterfaceQueryLocalInterface4 : new ql0(strongBinder5);
                }
                C8983fw.m49470h(parcel);
                mo53507H5(string, ql0Var2);
                parcel2.writeNoException();
                return true;
            case 8:
                zzcbq zzcbqVar = (zzcbq) C8983fw.m49464b(parcel, zzcbq.CREATOR);
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.request.ITrustlessTokenListener");
                    tl0Var = iInterfaceQueryLocalInterface5 instanceof tl0 ? (tl0) iInterfaceQueryLocalInterface5 : new tl0(strongBinder6);
                }
                C8983fw.m49470h(parcel);
                mo54298F1(zzcbqVar, tl0Var);
                parcel2.writeNoException();
                return true;
            case 9:
                String string2 = parcel.readString();
                C8983fw.m49470h(parcel);
                mo53508K(string2);
                parcel2.writeNoException();
                return true;
        }
    }
}
