package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bg */
/* JADX INFO: loaded from: classes3.dex */
public class C11794bg implements InterfaceC11792be {

    /* JADX INFO: renamed from: a */
    private static final String f66958a = "Coolpad";

    /* JADX INFO: renamed from: b */
    private static final String f66959b = "com.coolpad.deviceidsupport";

    /* JADX INFO: renamed from: c */
    private static final String f66960c = "com.coolpad.deviceidsupport.DeviceIdService";

    /* JADX INFO: renamed from: d */
    private static InterfaceC11758a f66961d;

    /* JADX INFO: renamed from: f */
    private CountDownLatch f66963f;

    /* JADX INFO: renamed from: g */
    private Context f66964g;

    /* JADX INFO: renamed from: e */
    private String f66962e = "";

    /* JADX INFO: renamed from: h */
    private final ServiceConnection f66965h = new ServiceConnection() { // from class: com.umeng.analytics.pro.bg.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                InterfaceC11758a unused = C11794bg.f66961d = InterfaceC11758a.b.m64506a(iBinder);
                C11794bg.this.f66962e = C11794bg.f66961d.mo64502b(C11794bg.this.f66964g.getPackageName());
                Log.d(C11794bg.f66958a, "onServiceConnected: oaid = " + C11794bg.this.f66962e);
            } catch (RemoteException | NullPointerException e10) {
                Log.e(C11794bg.f66958a, "onServiceConnected failed e=" + e10.getMessage());
            }
            C11794bg.this.f66963f.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C11794bg.f66958a, "onServiceDisconnected");
            InterfaceC11758a unused = C11794bg.f66961d = null;
        }
    };

    /* JADX INFO: renamed from: b */
    private void m64683b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(f66959b, f66960c));
            if (context.bindService(intent, this.f66965h, 1)) {
                return;
            }
            Log.e(f66958a, "bindService return false");
        } catch (Throwable th2) {
            Log.e(f66958a, "bindService failed. e=" + th2.getMessage());
            this.f66963f.countDown();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m64685c(Context context) {
        try {
            Log.d(f66958a, "call unbindService.");
            context.unbindService(this.f66965h);
        } catch (Throwable th2) {
            Log.e(f66958a, "unbindService failed. e=" + th2.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        if (context == null) {
            return null;
        }
        this.f66964g = context.getApplicationContext();
        this.f66963f = new CountDownLatch(1);
        try {
            m64683b(context);
            if (!this.f66963f.await(500L, TimeUnit.MILLISECONDS)) {
                Log.e(f66958a, "getOAID time-out");
            }
            return this.f66962e;
        } catch (InterruptedException e10) {
            Log.e(f66958a, "getOAID interrupted. e=" + e10.getMessage());
            return null;
        } finally {
            m64685c(context);
        }
    }
}
