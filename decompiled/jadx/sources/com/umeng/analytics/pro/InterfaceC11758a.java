package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC11758a extends IInterface {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.a$a */
    public static class a implements InterfaceC11758a {
        @Override // com.umeng.analytics.pro.InterfaceC11758a
        /* JADX INFO: renamed from: a */
        public String mo64499a(String str) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11758a
        /* JADX INFO: renamed from: b */
        public String mo64501b() throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11758a
        /* JADX INFO: renamed from: c */
        public String mo64503c(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11758a
        /* JADX INFO: renamed from: d */
        public String mo64504d(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11758a
        /* JADX INFO: renamed from: e */
        public String mo64505e(String str) throws RemoteException {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11758a
        /* JADX INFO: renamed from: a */
        public boolean mo64500a() throws RemoteException {
            return false;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11758a
        /* JADX INFO: renamed from: b */
        public String mo64502b(String str) throws RemoteException {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    String mo64499a(String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo64500a() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo64501b() throws RemoteException;

    /* JADX INFO: renamed from: b */
    String mo64502b(String str) throws RemoteException;

    /* JADX INFO: renamed from: c */
    String mo64503c(String str) throws RemoteException;

    /* JADX INFO: renamed from: d */
    String mo64504d(String str) throws RemoteException;

    /* JADX INFO: renamed from: e */
    String mo64505e(String str) throws RemoteException;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.a$b */
    public static abstract class b extends Binder implements InterfaceC11758a {

        /* JADX INFO: renamed from: a */
        static final int f66768a = 1;

        /* JADX INFO: renamed from: b */
        static final int f66769b = 2;

        /* JADX INFO: renamed from: c */
        static final int f66770c = 3;

        /* JADX INFO: renamed from: d */
        static final int f66771d = 4;

        /* JADX INFO: renamed from: e */
        static final int f66772e = 5;

        /* JADX INFO: renamed from: f */
        static final int f66773f = 6;

        /* JADX INFO: renamed from: g */
        static final int f66774g = 7;

        /* JADX INFO: renamed from: h */
        private static final String f66775h = "com.coolpad.deviceidsupport.IDeviceIdManager";

        public b() {
            attachInterface(this, f66775h);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC11758a m64506a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f66775h);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC11758a)) ? new a(iBinder) : (InterfaceC11758a) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC11758a m64508c() {
            return a.f66776a;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1598968902) {
                parcel2.writeString(f66775h);
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface(f66775h);
                    String strMo64499a = mo64499a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo64499a);
                    return true;
                case 2:
                    parcel.enforceInterface(f66775h);
                    String strMo64502b = mo64502b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo64502b);
                    return true;
                case 3:
                    parcel.enforceInterface(f66775h);
                    String strMo64503c = mo64503c(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo64503c);
                    return true;
                case 4:
                    parcel.enforceInterface(f66775h);
                    String strMo64504d = mo64504d(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo64504d);
                    return true;
                case 5:
                    parcel.enforceInterface(f66775h);
                    String strMo64505e = mo64505e(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(strMo64505e);
                    return true;
                case 6:
                    parcel.enforceInterface(f66775h);
                    boolean zMo64500a = mo64500a();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo64500a ? 1 : 0);
                    return true;
                case 7:
                    parcel.enforceInterface(f66775h);
                    String strMo64501b = mo64501b();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo64501b);
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        /* JADX INFO: renamed from: a */
        public static boolean m64507a(InterfaceC11758a interfaceC11758a) {
            if (a.f66776a != null || interfaceC11758a == null) {
                return false;
            }
            a.f66776a = interfaceC11758a;
            return true;
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.a$b$a */
        public static class a implements InterfaceC11758a {

            /* JADX INFO: renamed from: a */
            public static InterfaceC11758a f66776a;

            /* JADX INFO: renamed from: b */
            private IBinder f66777b;

            public a(IBinder iBinder) {
                this.f66777b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11758a
            /* JADX INFO: renamed from: a */
            public boolean mo64500a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66775h);
                    if (!this.f66777b.transact(6, parcelObtain, parcelObtain2, 0) && b.m64508c() != null) {
                        return b.m64508c().mo64500a();
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f66777b;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11758a
            /* JADX INFO: renamed from: b */
            public String mo64502b(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66775h);
                    parcelObtain.writeString(str);
                    if (this.f66777b.transact(2, parcelObtain, parcelObtain2, 0) || b.m64508c() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m64508c().mo64502b(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC11758a
            /* JADX INFO: renamed from: c */
            public String mo64503c(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66775h);
                    parcelObtain.writeString(str);
                    if (this.f66777b.transact(3, parcelObtain, parcelObtain2, 0) || b.m64508c() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m64508c().mo64503c(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC11758a
            /* JADX INFO: renamed from: d */
            public String mo64504d(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66775h);
                    parcelObtain.writeString(str);
                    if (this.f66777b.transact(4, parcelObtain, parcelObtain2, 0) || b.m64508c() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m64508c().mo64504d(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC11758a
            /* JADX INFO: renamed from: e */
            public String mo64505e(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66775h);
                    parcelObtain.writeString(str);
                    if (this.f66777b.transact(5, parcelObtain, parcelObtain2, 0) || b.m64508c() == null) {
                        parcelObtain2.readException();
                        string = parcelObtain2.readString();
                    } else {
                        string = b.m64508c().mo64505e(str);
                    }
                    return string;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // com.umeng.analytics.pro.InterfaceC11758a
            /* JADX INFO: renamed from: b */
            public String mo64501b() throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66775h);
                    if (!this.f66777b.transact(7, parcelObtain, parcelObtain2, 0) && b.m64508c() != null) {
                        string = b.m64508c().mo64501b();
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

            /* JADX INFO: renamed from: c */
            public String m64509c() {
                return b.f66775h;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11758a
            /* JADX INFO: renamed from: a */
            public String mo64499a(String str) throws RemoteException {
                String string;
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66775h);
                    parcelObtain.writeString(str);
                    if (!this.f66777b.transact(1, parcelObtain, parcelObtain2, 0) && b.m64508c() != null) {
                        string = b.m64508c().mo64499a(str);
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
        }
    }
}
