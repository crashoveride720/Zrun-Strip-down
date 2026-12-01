package com.umeng.analytics.pro;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.b */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC11786b extends IInterface {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.b$a */
    public static class a implements InterfaceC11786b {
        @Override // com.umeng.analytics.pro.InterfaceC11786b
        /* JADX INFO: renamed from: a */
        public void mo64633a(int i10, long j10, boolean z10, float f10, double d10, String str) throws RemoteException {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11786b
        /* JADX INFO: renamed from: a */
        public void mo64634a(int i10, Bundle bundle) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo64633a(int i10, long j10, boolean z10, float f10, double d10, String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    void mo64634a(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.b$b */
    public static abstract class b extends Binder implements InterfaceC11786b {

        /* JADX INFO: renamed from: a */
        static final int f66897a = 1;

        /* JADX INFO: renamed from: b */
        static final int f66898b = 2;

        /* JADX INFO: renamed from: c */
        private static final String f66899c = "com.hihonor.cloudservice.oaid.IOAIDCallBack";

        public b() {
            attachInterface(this, f66899c);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC11786b m64636a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(f66899c);
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC11786b)) ? new a(iBinder) : (InterfaceC11786b) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1) {
                parcel.enforceInterface(f66899c);
                mo64633a(parcel.readInt(), parcel.readLong(), parcel.readInt() != 0, parcel.readFloat(), parcel.readDouble(), parcel.readString());
                parcel2.writeNoException();
                return true;
            }
            if (i10 != 2) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.writeString(f66899c);
                return true;
            }
            parcel.enforceInterface(f66899c);
            mo64634a(parcel.readInt(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m64637a(InterfaceC11786b interfaceC11786b) {
            if (a.f66900a != null || interfaceC11786b == null) {
                return false;
            }
            a.f66900a = interfaceC11786b;
            return true;
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC11786b m64635a() {
            return a.f66900a;
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.b$b$a */
        public static class a implements InterfaceC11786b {

            /* JADX INFO: renamed from: a */
            public static InterfaceC11786b f66900a;

            /* JADX INFO: renamed from: b */
            private IBinder f66901b;

            public a(IBinder iBinder) {
                this.f66901b = iBinder;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11786b
            /* JADX INFO: renamed from: a */
            public void mo64633a(int i10, long j10, boolean z10, float f10, double d10, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66899c);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeLong(j10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeFloat(f10);
                    parcelObtain.writeDouble(d10);
                    parcelObtain.writeString(str);
                    if (this.f66901b.transact(1, parcelObtain, parcelObtain2, 0) || b.m64635a() == null) {
                        parcelObtain2.readException();
                    } else {
                        b.m64635a().mo64633a(i10, j10, z10, f10, d10, str);
                    }
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f66901b;
            }

            /* JADX INFO: renamed from: a */
            public String m64638a() {
                return b.f66899c;
            }

            @Override // com.umeng.analytics.pro.InterfaceC11786b
            /* JADX INFO: renamed from: a */
            public void mo64634a(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(b.f66899c);
                    parcelObtain.writeInt(i10);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f66901b.transact(2, parcelObtain, parcelObtain2, 0) && b.m64635a() != null) {
                        b.m64635a().mo64634a(i10, bundle);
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
