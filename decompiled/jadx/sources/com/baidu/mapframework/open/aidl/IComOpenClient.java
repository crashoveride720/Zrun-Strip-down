package com.baidu.mapframework.open.aidl;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public interface IComOpenClient extends IInterface {
    /* JADX INFO: renamed from: a */
    String mo17436a(String str) throws RemoteException;

    /* JADX INFO: renamed from: a */
    boolean mo17437a(String str, String str2, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: com.baidu.mapframework.open.aidl.IComOpenClient$a */
    public static abstract class AbstractBinderC4061a extends Binder implements IComOpenClient {
        /* JADX INFO: renamed from: a */
        public static IComOpenClient m17438a() {
            return a.f20207a;
        }

        /* JADX INFO: renamed from: b */
        public static IComOpenClient m17439b(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.baidu.mapframework.open.aidl.IComOpenClient");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IComOpenClient)) ? new a(iBinder) : (IComOpenClient) iInterfaceQueryLocalInterface;
        }

        /* JADX INFO: renamed from: com.baidu.mapframework.open.aidl.IComOpenClient$a$a */
        public static class a implements IComOpenClient {

            /* JADX INFO: renamed from: a */
            public static IComOpenClient f20207a;

            /* JADX INFO: renamed from: b */
            private IBinder f20208b;

            public a(IBinder iBinder) {
                this.f20208b = iBinder;
            }

            @Override // com.baidu.mapframework.open.aidl.IComOpenClient
            /* JADX INFO: renamed from: a */
            public boolean mo17437a(String str, String str2, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IComOpenClient");
                    parcelObtain.writeString(str);
                    parcelObtain.writeString(str2);
                    if (bundle != null) {
                        parcelObtain.writeInt(1);
                        bundle.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f20208b.transact(2, parcelObtain, parcelObtain2, 0) && AbstractBinderC4061a.m17438a() != null) {
                        return AbstractBinderC4061a.m17438a().mo17437a(str, str2, bundle);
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
                return this.f20208b;
            }

            @Override // com.baidu.mapframework.open.aidl.IComOpenClient
            /* JADX INFO: renamed from: a */
            public String mo17436a(String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.baidu.mapframework.open.aidl.IComOpenClient");
                    parcelObtain.writeString(str);
                    if (!this.f20208b.transact(1, parcelObtain, parcelObtain2, 0) && AbstractBinderC4061a.m17438a() != null) {
                        return AbstractBinderC4061a.m17438a().mo17436a(str);
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
