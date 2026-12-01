package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import p782ze.BinderC21237n;
import p782ze.C21238o;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.g1 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractBinderC8683g1 extends BinderC21237n implements InterfaceC8684h {
    public AbstractBinderC8683g1() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // p782ze.BinderC21237n
    /* JADX INFO: renamed from: P */
    public final boolean mo45769P(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            int i12 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) C21238o.m99051a(parcel, Bundle.CREATOR);
            C21238o.m99053c(parcel);
            mo45781i2(i12, strongBinder, bundle);
        } else if (i10 == 2) {
            int i13 = parcel.readInt();
            Bundle bundle2 = (Bundle) C21238o.m99051a(parcel, Bundle.CREATOR);
            C21238o.m99053c(parcel);
            mo45782s4(i13, bundle2);
        } else {
            if (i10 != 3) {
                return false;
            }
            int i14 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) C21238o.m99051a(parcel, zzj.CREATOR);
            C21238o.m99053c(parcel);
            mo45780X4(i14, strongBinder2, zzjVar);
        }
        parcel2.writeNoException();
        return true;
    }
}
