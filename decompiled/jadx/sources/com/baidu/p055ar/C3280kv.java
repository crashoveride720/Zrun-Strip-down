package com.baidu.p055ar;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.baidu.ar.kv */
/* JADX INFO: loaded from: classes.dex */
public class C3280kv {

    /* JADX INFO: renamed from: De */
    private static Handler f15576De = new Handler(Looper.getMainLooper());

    public static boolean isOnUiThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void postDelayed(Runnable runnable, long j10) {
        f15576De.postDelayed(runnable, j10);
    }

    public static void runOnUiThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (isOnUiThread()) {
            runnable.run();
        } else {
            f15576De.post(runnable);
        }
    }
}
