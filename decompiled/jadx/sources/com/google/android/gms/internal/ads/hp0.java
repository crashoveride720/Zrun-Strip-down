package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import p658ue.InterfaceC19071a;

/* JADX INFO: loaded from: classes4.dex */
public final class hp0 extends C8908dw implements jp0 {
    public hp0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.signals.ISignalGeneratorCreator");
    }

    @Override // com.google.android.gms.internal.ads.jp0
    /* JADX INFO: renamed from: Y */
    public final gp0 mo50402Y(InterfaceC19071a interfaceC19071a, mg0 mg0Var, int i10) throws RemoteException {
        gp0 ep0Var;
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, interfaceC19071a);
        C8983fw.m49467e(parcelM48399P, mg0Var);
        parcelM48399P.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelM48400X = m48400X(2, parcelM48399P);
        IBinder strongBinder = parcelM48400X.readStrongBinder();
        if (strongBinder == null) {
            ep0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.signals.ISignalGenerator");
            ep0Var = iInterfaceQueryLocalInterface instanceof gp0 ? (gp0) iInterfaceQueryLocalInterface : new ep0(strongBinder);
        }
        parcelM48400X.recycle();
        return ep0Var;
    }
}
