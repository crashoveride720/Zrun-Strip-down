package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.c */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC11814c extends IInterface {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.c$a */
    public static class a implements InterfaceC11814c {
        @Override // com.umeng.analytics.pro.InterfaceC11814c
        /* JADX INFO: renamed from: a */
        public void mo64814a(int i10, long j10, boolean z10, float f10, double d10, String str) throws RemoteException {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11814c
        /* JADX INFO: renamed from: a */
        public void mo64815a(InterfaceC11786b interfaceC11786b) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // com.umeng.analytics.pro.InterfaceC11814c
        /* JADX INFO: renamed from: b */
        public void mo64816b(InterfaceC11786b interfaceC11786b) throws RemoteException {
        }
    }

    /* JADX INFO: renamed from: a */
    void mo64814a(int i10, long j10, boolean z10, float f10, double d10, String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo64815a(InterfaceC11786b interfaceC11786b) throws RemoteException;

    /* JADX INFO: renamed from: b */
    void mo64816b(InterfaceC11786b interfaceC11786b) throws RemoteException;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.c$b */
    public static abstract class b extends Binder implements InterfaceC11814c {

        /* JADX INFO: renamed from: a */
        static final int f67205a = 1;

        /* JADX INFO: renamed from: b */
        static final int f67206b = 2;

        /* JADX INFO: renamed from: c */
        static final int f67207c = 3;

        /* JADX INFO: renamed from: d */
        private static final String f67208d = "com.hihonor.cloudservice.oaid.IOAIDService";

        public b() {
            attachInterface(this, f67208d);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC11814c m64818a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f67208d);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC11814c)) ? new a(iBinder) : (InterfaceC11814c) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                parcel.enforceInterface(f67208d);
                mo64814a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i10 == 2) {
                parcel.enforceInterface(f67208d);
                mo64815a(InterfaceC11786b.b.m64636a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            }
            if (i10 != 3) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString(f67208d);
                return true;
            }
            parcel.enforceInterface(f67208d);
            mo64816b(InterfaceC11786b.b.m64636a(parcel.readStrongBinder()));
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m64819a(InterfaceC11814c interfaceC11814c) {
            if (a.f67209a != null || interfaceC11814c == null) {
                return false;
            }
            a.f67209a = interfaceC11814c;
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC11814c m64817a() {
            return a.f67209a;
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.c$b$a */
        public static class a implements InterfaceC11814c {

            /* JADX INFO: renamed from: a */
            public static InterfaceC11814c f67209a;

            /* JADX INFO: renamed from: b */
            private IBinder f67210b;

            public a(IBinder iBinder) {
                this.f67210b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11814c
            /* JADX INFO: renamed from: a */
            public void mo64814a(int i10, long j10, boolean z10, float f10, double d10, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f67208d);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeLong(j10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeFloat(f10);
                    parcelObtain.writeDouble(d10);
                    parcelObtain.writeString(str);
                    if (this.f67210b.transact(1, parcelObtain, parcelObtain2, 0) || b.m64817a() == null) {
                        parcelObtain2.readException();
                    } else {
                        b.m64817a().mo64814a(i10, j10, z10, f10, d10, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f67210b;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11814c
            /* JADX INFO: renamed from: b */
            public void mo64816b(InterfaceC11786b interfaceC11786b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f67208d);
                    parcelObtain.writeStrongBinder(interfaceC11786b != null ? interfaceC11786b.asBinder() : null);
                    if (this.f67210b.transact(3, parcelObtain, parcelObtain2, 0) || b.m64817a() == null) {
                        parcelObtain2.readException();
                    } else {
                        b.m64817a().mo64816b(interfaceC11786b);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            /* JADX INFO: renamed from: a */
            public String m64820a() {
                return b.f67208d;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11814c
            /* JADX INFO: renamed from: a */
            public void mo64815a(InterfaceC11786b interfaceC11786b) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f67208d);
                    parcelObtain.writeStrongBinder(interfaceC11786b != null ? interfaceC11786b.asBinder() : null);
                    if (!this.f67210b.transact(2, parcelObtain, parcelObtain2, 0) && b.m64817a() != null) {
                        b.m64817a().mo64815a(interfaceC11786b);
                    } else {
                        parcelObtain2.readException();
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
