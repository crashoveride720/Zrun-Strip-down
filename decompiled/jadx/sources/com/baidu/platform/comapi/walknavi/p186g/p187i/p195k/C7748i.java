package com.baidu.platform.comapi.walknavi.p186g.p187i.p195k;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.g.i.k.i */
/* JADX INFO: loaded from: classes3.dex */
public class C7748i {

    /* JADX INFO: renamed from: a */
    private static Handler f37523a;

    /* JADX INFO: renamed from: a */
    public static void m41443a(Runnable runnable) {
        synchronized (C7748i.class) {
            try {
                if (f37523a == null) {
                    f37523a = new Handler(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f37523a.post(runnable);
    }
}
