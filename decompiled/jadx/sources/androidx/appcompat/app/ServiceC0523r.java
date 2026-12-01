package androidx.appcompat.app;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.IBinder;

/* JADX INFO: renamed from: androidx.appcompat.app.r */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceC0523r extends Service {

    /* JADX INFO: renamed from: androidx.appcompat.app.r$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static int m2016a() {
            return 512;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ServiceInfo m2015a(Context context) throws PackageManager.NameNotFoundException {
        return context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) ServiceC0523r.class), a.m2016a() | 128);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException();
    }
}
