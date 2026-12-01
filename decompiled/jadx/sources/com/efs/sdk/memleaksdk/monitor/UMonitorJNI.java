package com.efs.sdk.memleaksdk.monitor;

import com.efs.sdk.memleaksdk.monitor.internal.C8438g;

/* JADX INFO: loaded from: classes3.dex */
public class UMonitorJNI {

    /* JADX INFO: renamed from: a */
    public static final boolean f40316a;

    static {
        boolean z10;
        try {
            System.loadLibrary("umonitor");
            z10 = true;
        } catch (Throwable th2) {
            C8438g.m44644b("UMonitor.JNI", "loadLibrary failed", th2);
            z10 = false;
        }
        f40316a = z10;
    }

    public static native void exit();

    public static native void init();

    public static native void initStrip();

    public static native void initStripPath(String str, String str2);

    public static native boolean resumeVM(int i10);

    public static native int suspendVM();
}
