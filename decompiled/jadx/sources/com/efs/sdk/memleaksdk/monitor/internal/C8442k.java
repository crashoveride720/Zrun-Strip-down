package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Build;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorJNI;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.k */
/* JADX INFO: loaded from: classes3.dex */
public class C8442k {

    /* JADX INFO: renamed from: a */
    private boolean f41129a;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8442k f41130a = new C8442k(0);
    }

    public /* synthetic */ C8442k(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m44657a(String str, String str2) {
        C8438g.m44643b("UMonitor.Strip", "path: " + str + "\nstrip: " + str2);
        if (UMonitor.isNotSupport()) {
            throw new UnsupportedOperationException("not supported! android sdk version: " + Build.VERSION.SDK_INT);
        }
        m44656a();
        boolean zM44654a = false;
        if (!this.f41129a) {
            C8438g.m44646d("UMonitor.Strip", "dump failed caused by so not loaded!");
            return false;
        }
        try {
            UMonitorJNI.initStripPath(str, str2);
            zM44654a = C8441j.a.f41128a.m44654a(str);
            C8438g.m44643b("UMonitor.Strip", "dump result " + zM44654a);
        } catch (Exception e10) {
            C8438g.m44644b("UMonitor.Strip", "dump failed caused by ", e10);
        }
        return zM44654a;
    }

    private C8442k() {
    }

    /* JADX INFO: renamed from: a */
    private void m44656a() {
        if (!this.f41129a && UMonitorJNI.f40316a) {
            this.f41129a = true;
            UMonitorJNI.initStrip();
        }
    }
}
