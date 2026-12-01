package org.repackage.com.zui.deviceidservice;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public interface IDeviceidInterface extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo84939a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo84940a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo84941b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo84942b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo84943c() throws RemoteException;

    /* JADX INFO: renamed from: c */
    boolean mo84944c(String str) throws RemoteException;

    public static abstract class Stub extends Binder implements IDeviceidInterface {

        /* JADX INFO: renamed from: a */
        static final int f88733a = 1;

        /* JADX INFO: renamed from: b */
        static final int f88734b = 2;

        /* JADX INFO: renamed from: c */
        static final int f88735c = 3;

        /* JADX INFO: renamed from: d */
        static final int f88736d = 4;

        /* JADX INFO: renamed from: e */
        static final int f88737e = 5;

        /* JADX INFO: renamed from: f */
        static final int f88738f = 6;

        /* JADX INFO: renamed from: g */
        private static final String f88739g = "org.repackage.com.zui.deviceidservice.IDeviceidInterface";

        public Stub() {
            attachInterface(this, f88739g);
        }

        /* JADX INFO: renamed from: a */
        public static IDeviceidInterface m84945a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f88739g);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IDeviceidInterface)) ? new Proxy(iBinder) : (IDeviceidInterface) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1598968902) {
                parcel2.writeString(f88739g);
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface(f88739g);
                    String strMo84939a = mo84939a();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo84939a);
                    return true;
                case 2:
                    parcel.enforceInterface(f88739g);
                    String strMo84941b = mo84941b();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo84941b);
                    return true;
                case 3:
                    parcel.enforceInterface(f88739g);
                    boolean zMo84943c = mo84943c();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo84943c ? 1 : 0);
                    return true;
                case 4:
                    parcel.enforceInterface(f88739g);
                    String strMo84940a = mo84940a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo84940a);
                    return true;
                case 5:
                    parcel.enforceInterface(f88739g);
                    String strMo84942b = mo84942b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo84942b);
                    return true;
                case 6:
                    parcel.enforceInterface(f88739g);
                    boolean zMo84944c = mo84944c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo84944c ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        public static class Proxy implements IDeviceidInterface {

            /* JADX INFO: renamed from: a */
            private IBinder f88740a;

            public Proxy(IBinder iBinder) {
                this.f88740a = iBinder;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* JADX INFO: renamed from: a */
            public String mo84940a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f88739g);
                    parcelObtain.writeString(str);
                    this.f88740a.transact(4, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f88740a;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* JADX INFO: renamed from: b */
            public String mo84942b(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f88739g);
                    parcelObtain.writeString(str);
                    this.f88740a.transact(5, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* JADX INFO: renamed from: c */
            public boolean mo84944c(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f88739g);
                    parcelObtain.writeString(str);
                    this.f88740a.transact(6, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX INFO: renamed from: d */
            public String m84946d() {
                return Stub.f88739g;
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* JADX INFO: renamed from: a */
            public String mo84939a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f88739g);
                    this.f88740a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* JADX INFO: renamed from: b */
            public String mo84941b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f88739g);
                    this.f88740a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // org.repackage.com.zui.deviceidservice.IDeviceidInterface
            /* JADX INFO: renamed from: c */
            public boolean mo84943c() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(Stub.f88739g);
                    this.f88740a.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
