package com.baidu.mapframework.nirvana;

import com.baidu.mapframework.nirvana.looper.LooperBuffer;
import com.baidu.mapframework.nirvana.monitor.NirvanaMonitor;
import com.baidu.mapframework.nirvana.schedule.LifecycleManager;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaFramework {

    /* JADX INFO: renamed from: a */
    private static boolean f20089a = false;

    /* JADX INFO: renamed from: b */
    private static NirvanaExceptionHandler f20090b;

    /* JADX INFO: renamed from: c */
    private static NirvanaMonitor f20091c = new NirvanaMonitor(false);

    /* JADX INFO: renamed from: d */
    private static LooperBuffer f20092d = new LooperBuffer(true);

    /* JADX INFO: renamed from: e */
    private static LifecycleManager f20093e = new LifecycleManager();

    public static LifecycleManager getLifecycleManager() {
        return f20093e;
    }

    public static LooperBuffer getLooperBuffer() {
        return f20092d;
    }

    public static NirvanaMonitor getMonitor() {
        return f20091c;
    }

    public static boolean isDebug() {
        return f20089a;
    }

    public static void onUncaughtException(String str, Exception exc) {
        NirvanaExceptionHandler nirvanaExceptionHandler = f20090b;
        if (nirvanaExceptionHandler != null) {
            nirvanaExceptionHandler.onException(str, exc);
        }
    }

    public static void setDebug(boolean z10) {
        f20089a = z10;
    }

    public static void setExceptionHandler(NirvanaExceptionHandler nirvanaExceptionHandler) {
        f20090b = nirvanaExceptionHandler;
    }
}
