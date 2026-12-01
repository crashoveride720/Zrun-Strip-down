package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Build;
import android.os.Debug;
import com.efs.sdk.memleaksdk.monitor.UMonitor;
import com.efs.sdk.memleaksdk.monitor.UMonitorJNI;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.j */
/* JADX INFO: loaded from: classes3.dex */
class C8441j {

    /* JADX INFO: renamed from: a */
    private boolean f41127a;

    /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final C8441j f41128a = new C8441j(0);
    }

    public /* synthetic */ C8441j(byte b10) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m44654a(String str) {
        C8438g.m44643b("UMonitor.Dump", "dump " + str);
        if (UMonitor.isNotSupport()) {
            throw new UnsupportedOperationException("not supported! android sdk version: " + Build.VERSION.SDK_INT);
        }
        m44653a();
        boolean zResumeVM = false;
        if (!this.f41127a) {
            C8438g.m44646d("UMonitor.Dump", "failed, so not load.");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C8438g.m44643b("UMonitor.Dump", "before suspend.");
            int iSuspendVM = UMonitorJNI.suspendVM();
            if (iSuspendVM == 0) {
                Debug.dumpHprofData(str);
                UMonitorJNI.exit();
            } else if (iSuspendVM > 0) {
                zResumeVM = UMonitorJNI.resumeVM(iSuspendVM);
                C8438g.m44643b("UMonitor.Dump", "dump hprof result: " + zResumeVM + ", from pid:" + iSuspendVM + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms");
            }
        } catch (Throwable th2) {
            C8438g.m44644b("UMonitor.Dump", "dump hprof failed.", th2);
        }
        return zResumeVM;
    }

    private C8441j() {
    }

    /* JADX INFO: renamed from: a */
    private void m44653a() {
        if (!this.f41127a && UMonitorJNI.f40316a) {
            this.f41127a = true;
            UMonitorJNI.init();
        }
    }
}
