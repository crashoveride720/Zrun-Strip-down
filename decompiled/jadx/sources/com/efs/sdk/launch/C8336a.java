package com.efs.sdk.launch;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.launch.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8336a {

    /* JADX INFO: renamed from: a */
    private static final String f40296a = "com.efs.sdk.launch.a";

    /* JADX INFO: renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f40297b;

    /* JADX INFO: renamed from: c */
    private static ThreadFactory f40298c = new ThreadFactory() { // from class: com.efs.sdk.launch.a.1

        /* JADX INFO: renamed from: a */
        private AtomicInteger f40299a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("LaunchThreadPoolExecutor" + this.f40299a.addAndGet(1));
            return thread;
        }
    };

    /* JADX INFO: renamed from: a */
    private static ScheduledThreadPoolExecutor m44094a() {
        if (f40297b == null) {
            synchronized (C8336a.class) {
                try {
                    if (f40297b == null) {
                        f40297b = new ScheduledThreadPoolExecutor(4, f40298c);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f40297b;
    }

    /* JADX INFO: renamed from: a */
    public static void m44095a(Runnable runnable) {
        try {
            m44094a().execute(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
