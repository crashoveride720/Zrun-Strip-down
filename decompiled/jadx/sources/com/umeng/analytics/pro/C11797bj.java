package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bj */
/* JADX INFO: loaded from: classes3.dex */
class C11797bj implements InterfaceC11792be {

    /* JADX INFO: renamed from: a */
    private static final String f66972a = "com.uodis.opendevice.aidl.OpenDeviceIdentifierService";

    /* JADX INFO: renamed from: b */
    private static final int f66973b = 1;

    /* JADX INFO: renamed from: c */
    private static final int f66974c = 2;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bj$a */
    public static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f66975a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f66976b;

        private a() {
            this.f66975a = false;
            this.f66976b = new LinkedBlockingQueue<>();
        }

        /* JADX INFO: renamed from: a */
        public IBinder m64691a() throws InterruptedException {
            if (this.f66975a) {
                C11759a0.m64510a();
                return null;
            }
            this.f66975a = true;
            return this.f66976b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f66976b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bj$b */
    public static final class b implements IInterface {

        /* JADX INFO: renamed from: a */
        private IBinder f66977a;

        public b(IBinder iBinder) {
            this.f66977a = iBinder;
        }

        /* JADX INFO: renamed from: a */
        public String m64692a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C11797bj.f66972a);
                this.f66977a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f66977a;
        }

        /* JADX INFO: renamed from: b */
        public boolean m64693b() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken(C11797bj.f66972a);
                this.f66977a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        a aVar = new a();
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        if (context.bindService(intent, aVar, 1)) {
            try {
                return new b(aVar.m64691a()).m64692a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(aVar);
            }
        }
        return null;
    }
}
