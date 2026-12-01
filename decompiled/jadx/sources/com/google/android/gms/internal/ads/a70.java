package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class a70 extends C8908dw implements IInterface {
    public a70(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
    }

    /* JADX INFO: renamed from: R1 */
    public final void m46054R1(gl0 gl0Var) throws RemoteException {
        Parcel parcelM48399P = m48399P();
        C8983fw.m49467e(parcelM48399P, gl0Var);
        m48402z0(1, parcelM48399P);
    }
}
