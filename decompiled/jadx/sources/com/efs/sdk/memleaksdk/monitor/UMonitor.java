package com.efs.sdk.memleaksdk.monitor;

import android.app.Application;
import android.os.Build;
import com.efs.sdk.memleaksdk.monitor.internal.C8437f;
import com.efs.sdk.memleaksdk.monitor.internal.C8456y;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes3.dex */
public class UMonitor {
    public static final String TAG = "UMonitor";
    private static Application sApp;

    public static Application getContext() {
        Application application = sApp;
        if (application != null) {
            return application;
        }
        C18248r0.m88772a("UMonitor not init");
        return null;
    }

    public static void init(Application application) {
        if (application != null) {
            sApp = application;
            C8437f.m44637a().m44638a(application);
        }
    }

    public static void initJavaMonitor(UMonitorConfigJava uMonitorConfigJava) {
        C8456y.f41160b.mo44339a(uMonitorConfigJava);
    }

    public static boolean isNotSupport() {
        return Build.VERSION.SDK_INT > 34;
    }

    public static void startJavaMonitor(long j10) {
        C8456y.f41160b.mo44428a(j10);
    }

    public static void stopJavaMonitor() {
        C8456y.f41160b.mo44430c();
    }
}
