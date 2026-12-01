package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class kg0 extends C8908dw implements mg0 {
    public kg0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IAdapterCreator");
    }

    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: F */
    public final boolean mo50731F(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        Parcel parcelM48400X = m48400X(4, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }

    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: S */
    public final ji0 mo50732S(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        Parcel parcelM48400X = m48400X(3, parcelM48399P);
        ji0 ji0VarM50743a6 = ii0.m50743a6(parcelM48400X.readStrongBinder());
        parcelM48400X.recycle();
        return ji0VarM50743a6;
    }

    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: h */
    public final pg0 mo50733h(String str) throws RemoteException {
        pg0 ng0Var;
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            ng0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationAdapter");
            ng0Var = iInterfaceQueryLocalInterface instanceof pg0 ? (pg0) iInterfaceQueryLocalInterface : new ng0(strongBinder);
        }
        parcelM48400X.recycle();
        return ng0Var;
    }

    @Override // com.google.android.gms.internal.ads.mg0
    /* JADX INFO: renamed from: o */
    public final boolean mo50734o(String str) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        parcelM48399P.writeString(str);
        Parcel parcelM48400X = m48400X(2, parcelM48399P);
        boolean zM49463a = C8983fw.m49463a(parcelM48400X);
        parcelM48400X.recycle();
        return zM49463a;
    }
}
