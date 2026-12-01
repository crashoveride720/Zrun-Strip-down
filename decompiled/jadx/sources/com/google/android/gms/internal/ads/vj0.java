package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class vj0 extends C8908dw implements zj0 {
    public vj0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.offline.IOfflineUtilsCreator");
    }

    @Override // com.google.android.gms.internal.ads.zj0
    /* JADX INFO: renamed from: Y */
    public final uj0 mo56990Y(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) throws RemoteException {
        uj0 sj0Var;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(1, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            sj0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.offline.IOfflineUtils");
            sj0Var = iInterfaceQueryLocalInterface instanceof uj0 ? (uj0) iInterfaceQueryLocalInterface : new sj0(strongBinder);
        }
        parcelM48400X.recycle();
        return sj0Var;
    }
}
