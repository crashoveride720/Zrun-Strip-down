package com.baidu.mapframework.open.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.baidu.mapframework.open.aidl.a */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC4062a extends IInterface {

    /* JADX INFO: renamed from: com.baidu.mapframework.open.aidl.a$a */
    public static abstract class a extends Binder implements InterfaceC4062a {

        /* JADX INFO: renamed from: com.baidu.mapframework.open.aidl.a$a$a, reason: collision with other inner class name */
        public static class C21508a implements InterfaceC4062a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC4062a f20209a;

            /* JADX INFO: renamed from: b */
            private IBinder f20210b;

            public C21508a(IBinder iBinder) {
                this.f20210b = iBinder;
            }

            @Override // com.baidu.mapframework.open.aidl.InterfaceC4062a
            /* JADX INFO: renamed from: a */
            public void mo17440a(InterfaceC4063b interfaceC4063b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IMapOpenService");
                    parcelObtain.writeStrongBinder(interfaceC4063b != null ? interfaceC4063b.asBinder() : null);
                    if (this.f20210b.transact(1, parcelObtain, parcelObtain2, 0) || a.m17441a() == null) {
                        parcelObtain2.readException();
                    } else {
                        a.m17441a().mo17440a(interfaceC4063b);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f20210b;
            }
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC4062a m17441a() {
            return C21508a.f20209a;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC4062a m17442b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.baidu.mapframework.open.aidl.IMapOpenService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC4062a)) ? new C21508a(iBinder) : (InterfaceC4062a) iInterfaceQueryLocalInterface;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo17440a(InterfaceC4063b interfaceC4063b) throws RemoteException;
}
