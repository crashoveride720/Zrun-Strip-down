package com.umeng.crash;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.umeng.crash.b */
/* JADX INFO: loaded from: classes5.dex */
class C12003b {

    /* JADX INFO: renamed from: a */
    private static volatile ScheduledThreadPoolExecutor f68571a;

    /* JADX INFO: renamed from: b */
    private static final ThreadFactory f68572b = new ThreadFactory() { // from class: com.umeng.crash.b.1

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f68573a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "UCrash #" + this.f68573a.addAndGet(1));
        }
    };

    /* JADX INFO: renamed from: a */
    private static ScheduledThreadPoolExecutor m65941a() {
        if (f68571a == null) {
            synchronized (C12003b.class) {
                try {
                    if (f68571a == null) {
                        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, f68572b);
                        f68571a = scheduledThreadPoolExecutor;
                        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f68571a;
    }

    /* JADX INFO: renamed from: b */
    public static void m65943b(Runnable runnable) {
        try {
            m65941a().schedule(runnable, 3L, TimeUnit.SECONDS);
        } catch (Throwable th2) {
            UCrash.m65937a().mo65952a("UCrash.Executor", "schedule", th2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m65942a(Runnable runnable) {
        try {
            m65941a().execute(runnable);
        } catch (Throwable th2) {
            UCrash.m65937a().mo65952a("UCrash.Executor", "execute", th2);
        }
    }
}
