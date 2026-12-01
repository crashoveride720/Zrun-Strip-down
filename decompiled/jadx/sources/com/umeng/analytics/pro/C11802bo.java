package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bo */
/* JADX INFO: loaded from: classes3.dex */
public class C11802bo implements InterfaceC11792be {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bo$a */
    public static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f66984a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f66985b;

        private a() {
            this.f66984a = false;
            this.f66985b = new LinkedBlockingQueue<>();
        }

        /* JADX INFO: renamed from: a */
        public IBinder m64694a() throws InterruptedException {
            if (this.f66984a) {
                C11759a0.m64510a();
                return null;
            }
            this.f66984a = true;
            return this.f66985b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f66985b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        a aVar = new a();
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (context.bindService(intent, aVar, 1)) {
            try {
                return InterfaceC11842d.b.m64990a(aVar.m64694a()).mo64987a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(aVar);
            }
        }
        return null;
    }
}
