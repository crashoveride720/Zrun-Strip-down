package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.g0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8682g0 implements InterfaceC8686i {

    /* JADX INFO: renamed from: a */
    public final IBinder f42326a;

    public C8682g0(IBinder iBinder) {
        this.f42326a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f42326a;
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8686i
    /* JADX INFO: renamed from: c4 */
    public final void mo45779c4(InterfaceC8684h interfaceC8684h, GetServiceRequest getServiceRequest) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC8684h != null ? interfaceC8684h.asBinder() : null);
            if (getServiceRequest != null) {
                parcelObtain.writeInt(1);
                C8713v0.m45827a(getServiceRequest, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f42326a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
