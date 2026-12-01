package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.dw */
/* JADX INFO: loaded from: classes4.dex */
public class C8908dw implements IInterface {

    /* JADX INFO: renamed from: a */
    public final IBinder f46229a;

    /* JADX INFO: renamed from: b */
    public final String f46230b;

    public C8908dw(IBinder iBinder, String str) {
        this.f46229a = iBinder;
        this.f46230b = str;
    }

    /* JADX INFO: renamed from: P */
    public final Parcel m48399P() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f46230b);
        return parcelObtain;
    }

    /* JADX INFO: renamed from: X */
    public final Parcel m48400X(int i10, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f46229a.transact(i10, parcel, parcelObtain, 0);
                parcelObtain.readException();
                parcel.recycle();
                return parcelObtain;
            } catch (RuntimeException e10) {
                parcelObtain.recycle();
                throw e10;
            }
        } catch (Throwable th2) {
            parcel.recycle();
            throw th2;
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f46229a;
    }

    /* JADX INFO: renamed from: n1 */
    public final void m48401n1(int i10, Parcel parcel) throws RemoteException {
        try {
            this.f46229a.transact(i10, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m48402z0(int i10, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f46229a.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
