package com.baidu.location.p070b;

import android.os.HandlerThread;

/* JADX INFO: renamed from: com.baidu.location.b.w */
/* JADX INFO: loaded from: classes2.dex */
public class C3670w {

    /* JADX INFO: renamed from: a */
    private static HandlerThread f17346a;

    /* JADX INFO: renamed from: a */
    public static synchronized HandlerThread m16080a() {
        try {
            if (f17346a == null) {
                try {
                    HandlerThread handlerThread = new HandlerThread("ServiceStartArguments", 10);
                    f17346a = handlerThread;
                    handlerThread.start();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    f17346a = null;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
        return f17346a;
    }
}
