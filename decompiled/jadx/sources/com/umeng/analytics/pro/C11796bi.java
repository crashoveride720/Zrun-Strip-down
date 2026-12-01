package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bi */
/* JADX INFO: loaded from: classes3.dex */
class C11796bi implements InterfaceC11792be {

    /* JADX INFO: renamed from: a */
    private static String f66967a = "";

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$a */
    public static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: a */
        boolean f66968a;

        /* JADX INFO: renamed from: b */
        private final LinkedBlockingQueue<IBinder> f66969b;

        private a() {
            this.f66968a = false;
            this.f66969b = new LinkedBlockingQueue<>();
        }

        /* JADX INFO: renamed from: a */
        public IBinder m64690a() throws InterruptedException {
            if (this.f66968a) {
                C11759a0.m64510a();
                return null;
            }
            this.f66968a = true;
            return this.f66969b.poll(5L, TimeUnit.SECONDS);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f66969b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$c */
    public interface c {

        /* JADX INFO: renamed from: a */
        public static final int f66970a = 0;

        /* JADX INFO: renamed from: b */
        public static final String f66971b = "oa_id_flag";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static boolean m64689c(String str) {
        return (TextUtils.isEmpty(str) || str.equalsIgnoreCase("00000000-0000-0000-0000-000000000000")) ? false : true;
    }

    @Override // com.umeng.analytics.pro.InterfaceC11792be
    /* JADX INFO: renamed from: a */
    public String mo64673a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (!Boolean.parseBoolean(Settings.Secure.getString(context.getContentResolver(), "oaid_limit_state"))) {
                String string = Settings.Global.getString(context.getContentResolver(), "oaid");
                if (m64689c(string)) {
                    f66967a = string;
                    return string;
                }
            }
        } catch (Throwable unused) {
        }
        a aVar = new a();
        Intent intent = new Intent();
        intent.setAction("com.hihonor.id.HnOaIdService");
        intent.setPackage("com.hihonor.id");
        if (context.bindService(intent, aVar, 1)) {
            try {
                InterfaceC11814c.b.m64818a(aVar.m64690a()).mo64815a(new b());
                return f66967a;
            } catch (Exception unused2) {
            } finally {
                context.unbindService(aVar);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$b */
    public static final class b extends InterfaceC11786b.b {
        @Override // com.umeng.analytics.pro.InterfaceC11786b
        /* JADX INFO: renamed from: a */
        public void mo64634a(int i10, Bundle bundle) throws RemoteException {
            if (i10 != 0 || bundle == null) {
                return;
            }
            String string = bundle.getString(c.f66971b);
            if (C11796bi.m64689c(string)) {
                String unused = C11796bi.f66967a = string;
            }
        }

        private b() {
        }

        @Override // com.umeng.analytics.pro.InterfaceC11786b
        /* JADX INFO: renamed from: a */
        public void mo64633a(int i10, long j10, boolean z10, float f10, double d10, String str) throws RemoteException {
        }
    }
}
