package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.d */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC11842d extends IInterface {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.d$a */
    public static class a implements InterfaceC11842d {
        @Override // com.umeng.analytics.pro.InterfaceC11842d
        /* JADX INFO: renamed from: a */
        public String mo64987a() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11842d
        /* JADX INFO: renamed from: b */
        public String mo64989b(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11842d
        /* JADX INFO: renamed from: a */
        public String mo64988a(String str) throws RemoteException {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo64987a() throws RemoteException;

    /* JADX INFO: renamed from: a */
    String mo64988a(String str) throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo64989b(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.d$b */
    public static abstract class b extends Binder implements InterfaceC11842d {

        /* JADX INFO: renamed from: a */
        static final int f67283a = 1;

        /* JADX INFO: renamed from: b */
        static final int f67284b = 2;

        /* JADX INFO: renamed from: c */
        static final int f67285c = 3;

        /* JADX INFO: renamed from: d */
        private static final String f67286d = "com.samsung.android.deviceidservice.IDeviceIdService";

        public b() {
            attachInterface(this, f67286d);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC11842d m64990a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f67286d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC11842d)) ? new a(iBinder) : (InterfaceC11842d) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC11842d m64992b() {
            return a.f67287a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                parcel.enforceInterface(f67286d);
                String strMo64987a = mo64987a();
                parcel2.writeNoException();
                parcel2.writeString(strMo64987a);
                return true;
            }
            if (i10 == 2) {
                parcel.enforceInterface(f67286d);
                String strMo64988a = mo64988a(parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(strMo64988a);
                return true;
            }
            if (i10 != 3) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString(f67286d);
                return true;
            }
            parcel.enforceInterface(f67286d);
            String strMo64989b = mo64989b(parcel.readString());
            parcel2.writeNoException();
            parcel2.writeString(strMo64989b);
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m64991a(InterfaceC11842d interfaceC11842d) {
            if (a.f67287a != null || interfaceC11842d == null) {
                return false;
            }
            a.f67287a = interfaceC11842d;
            return true;
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.d$b$a */
        public static class a implements InterfaceC11842d {

            /* JADX INFO: renamed from: a */
            public static InterfaceC11842d f67287a;

            /* JADX INFO: renamed from: b */
            private IBinder f67288b;

            public a(IBinder iBinder) {
                this.f67288b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11842d
            /* JADX INFO: renamed from: a */
            public String mo64988a(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f67286d);
                    parcelObtain.writeString(str);
                    if (this.f67288b.transact(2, parcelObtain, parcelObtain2, 0) || b.m64992b() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m64992b().mo64988a(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f67288b;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11842d
            /* JADX INFO: renamed from: b */
            public String mo64989b(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f67286d);
                    parcelObtain.writeString(str);
                    if (this.f67288b.transact(3, parcelObtain, parcelObtain2, 0) || b.m64992b() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m64992b().mo64989b(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC11842d
            /* JADX INFO: renamed from: a */
            public String mo64987a() throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f67286d);
                    if (!this.f67288b.transact(1, parcelObtain, parcelObtain2, 0) && b.m64992b() != null) {
                        string = b.m64992b().mo64987a();
                    } else {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX INFO: renamed from: b */
            public String m64993b() {
                return b.f67286d;
            }
        }
    }
}
