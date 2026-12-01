package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.umeng.analytics.pro.av */
/* JADX INFO: loaded from: classes3.dex */
public class C11781av {

    /* JADX INFO: renamed from: a */
    private static final String f66871a = "UMExecutor";

    /* JADX INFO: renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f66872b;

    /* JADX INFO: renamed from: c */
    private static final ThreadFactory f66873c = new ThreadFactory() { // from class: com.umeng.analytics.pro.av.1

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f66874a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ccg-" + this.f66874a.incrementAndGet());
        }
    };

    /* JADX INFO: renamed from: a */
    private static ScheduledThreadPoolExecutor m64613a() {
        if (f66872b == null) {
            synchronized (C11781av.class) {
                try {
                    if (f66872b == null) {
                        f66872b = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f66873c);
                        f66872b.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f66872b.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f66872b;
    }

    /* JADX INFO: renamed from: a */
    public static void m64614a(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            m64613a().schedule(runnable, j10, timeUnit);
        } catch (Throwable th2) {
            UMRTLog.m65379e(UMRTLog.RTLOG_TAG, "schedule error:" + th2.getMessage());
        }
    }
}
