package com.umeng.commonsdk.statistics.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import com.baidu.p055ar.C2923a0;
import com.umeng.analytics.pro.C11759a0;
import com.umeng.commonsdk.utils.C11994b;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.umeng.commonsdk.statistics.common.a */
/* JADX INFO: loaded from: classes3.dex */
public class C11960a {

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.common.a$b */
    public static final class b implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f68259a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f68260b;

        private b() {
            this.f68259a = false;
            this.f68260b = new LinkedBlockingQueue<>(1);
        }

        /* JADX INFO: renamed from: a */
        public IBinder m65627a() throws InterruptedException {
            if (this.f68259a) {
                C11759a0.m64510a();
                return null;
            }
            this.f68259a = true;
            return this.f68260b.take();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f68260b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m65621a(Context context) {
        try {
            a aVarM65623c = m65623c(context);
            if (aVarM65623c != null && !aVarM65623c.m65626a()) {
                return aVarM65623c.m65625b();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m65622b(Context context) {
        try {
            a aVarM65623c = m65623c(context);
            if (aVarM65623c == null) {
                return null;
            }
            return aVarM65623c.m65625b();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static a m65623c(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper() || C11994b.m65918a().m65919a(context, "com.android.vending", 0) == null) {
            return null;
        }
        b bVar = new b();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, bVar, 1)) {
            C2923a0.m12816a("Google Play connection failed");
            return null;
        }
        try {
            try {
                c cVar = new c(bVar.m65627a());
                boolean zM65629a = cVar.m65629a(true);
                a aVar = new a(zM65629a ? "" : cVar.m65628a(), zM65629a);
                context.unbindService(bVar);
                return aVar;
            } catch (Exception e10) {
                throw e10;
            }
        } catch (Throwable th2) {
            context.unbindService(bVar);
            throw th2;
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.common.a$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f68257a;

        /* JADX INFO: renamed from: b */
        private final boolean f68258b;

        public a(String str, boolean z10) {
            this.f68257a = str;
            this.f68258b = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public String m65625b() {
            return this.f68257a;
        }

        /* JADX INFO: renamed from: a */
        public boolean m65626a() {
            return this.f68258b;
        }
    }

    /* JADX INFO: renamed from: com.umeng.commonsdk.statistics.common.a$c */
    public static final class c implements IInterface {

        /* JADX INFO: renamed from: a */
        private IBinder f68261a;

        public c(IBinder iBinder) {
            this.f68261a = iBinder;
        }

        /* JADX INFO: renamed from: a */
        public boolean m65629a(boolean z10) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z10 ? 1 : 0);
                this.f68261a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readInt() != 0;
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f68261a;
        }

        /* JADX INFO: renamed from: a */
        public String m65628a() throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f68261a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.readString();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        }
    }
}
