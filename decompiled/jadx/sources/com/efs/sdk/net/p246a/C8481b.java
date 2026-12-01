package com.efs.sdk.net.p246a;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.net.a.b */
/* JADX INFO: loaded from: classes3.dex */
public class C8481b {

    /* JADX INFO: renamed from: a */
    private static final String f41282a = "com.efs.sdk.net.a.b";

    /* JADX INFO: renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f41283b;

    /* JADX INFO: renamed from: c */
    private static ThreadFactory f41284c = new ThreadFactory() { // from class: com.efs.sdk.net.a.b.1

        /* JADX INFO: renamed from: a */
        private AtomicInteger f41285a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("NetThreadPoolExecutor" + this.f41285a.addAndGet(1));
            return thread;
        }
    };

    /* JADX INFO: renamed from: a */
    private static ScheduledThreadPoolExecutor m44782a() {
        if (f41283b == null) {
            synchronized (C8481b.class) {
                try {
                    if (f41283b == null) {
                        f41283b = new ScheduledThreadPoolExecutor(4, f41284c);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f41283b;
    }

    /* JADX INFO: renamed from: a */
    public static void m44783a(Runnable runnable) {
        try {
            m44782a().execute(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
