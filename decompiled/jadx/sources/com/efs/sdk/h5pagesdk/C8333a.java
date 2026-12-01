package com.efs.sdk.h5pagesdk;

import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.h5pagesdk.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8333a {
    private static final String TAG = "com.efs.sdk.h5pagesdk.a";

    /* JADX INFO: renamed from: i */
    private static volatile ScheduledThreadPoolExecutor f40279i;

    /* JADX INFO: renamed from: j */
    private static ThreadFactory f40280j = new ThreadFactory() { // from class: com.efs.sdk.h5pagesdk.a.1

        /* JADX INFO: renamed from: k */
        private AtomicInteger f40281k = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("H5ThreadPoolExecutor" + this.f40281k.addAndGet(1));
            return thread;
        }
    };

    /* JADX INFO: renamed from: a */
    private static ScheduledThreadPoolExecutor m44090a() {
        if (f40279i == null) {
            synchronized (C8333a.class) {
                try {
                    if (f40279i == null) {
                        f40279i = new ScheduledThreadPoolExecutor(4, f40280j);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f40279i;
    }

    public static void execute(Runnable runnable) {
        try {
            m44090a().execute(runnable);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
