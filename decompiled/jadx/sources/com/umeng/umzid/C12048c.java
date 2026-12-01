package com.umeng.umzid;

import android.util.Log;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.umeng.umzid.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12048c {

    /* JADX INFO: renamed from: a */
    public static volatile ScheduledThreadPoolExecutor f68768a;

    /* JADX INFO: renamed from: b */
    public static ThreadFactory f68769b = new a();

    /* JADX INFO: renamed from: com.umeng.umzid.c$a */
    public static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public AtomicInteger f68770a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("ZIDThreadPoolExecutor" + this.f68770a.addAndGet(1));
            return thread;
        }
    }

    /* JADX INFO: renamed from: a */
    public static ScheduledThreadPoolExecutor m66074a() {
        if (f68768a == null) {
            synchronized (C12048c.class) {
                try {
                    if (f68768a == null) {
                        f68768a = new ScheduledThreadPoolExecutor(Runtime.getRuntime().availableProcessors() * 4, f68769b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f68768a;
    }

    /* JADX INFO: renamed from: a */
    public static void m66075a(Runnable runnable) {
        try {
            m66074a().execute(runnable);
        } catch (Throwable unused) {
            Log.e("com.umeng.umzid.c", "UmengThreadPoolExecutorFactory execute exception");
        }
    }
}
