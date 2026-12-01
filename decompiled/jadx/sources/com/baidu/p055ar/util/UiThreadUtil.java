package com.baidu.p055ar.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class UiThreadUtil {

    /* JADX INFO: renamed from: De */
    private static Handler f16167De = new Handler(Looper.getMainLooper());

    public static boolean isOnUiThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void postDelayed(Runnable runnable, long j10) {
        f16167De.postDelayed(runnable, j10);
    }

    public static void removeCallbacks(Runnable runnable) {
        f16167De.removeCallbacks(runnable);
    }

    public static void removeCallbacksAndMessages() {
        f16167De.removeCallbacksAndMessages(null);
    }

    public static void runOnUiThread(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (isOnUiThread()) {
            runnable.run();
        } else {
            f16167De.post(runnable);
        }
    }
}
