package com.efs.sdk.memleaksdk.monitor.internal;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.d */
/* JADX INFO: loaded from: classes3.dex */
public class C8429d {

    /* JADX INFO: renamed from: a */
    private static final Handler f41086a;

    /* JADX INFO: renamed from: b */
    private static volatile ScheduledThreadPoolExecutor f41087b;

    /* JADX INFO: renamed from: c */
    private static final ThreadFactory f41088c;

    static {
        HandlerThread handlerThread = new HandlerThread("UMonitor Loop");
        handlerThread.start();
        f41086a = new Handler(handlerThread.getLooper());
        f41088c = new ThreadFactory() { // from class: com.efs.sdk.memleaksdk.monitor.internal.d.1

            /* JADX INFO: renamed from: a */
            private final AtomicInteger f41089a = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "UMonitor #" + this.f41089a.addAndGet(1));
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public static void m44577a(Runnable runnable, long j10) {
        try {
            m44578b().schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            C8438g.m44644b("UMonitor.Executor", "schedule", th2);
        }
    }

    /* JADX INFO: renamed from: b */
    private static ScheduledThreadPoolExecutor m44578b() {
        if (f41087b == null) {
            synchronized (C8429d.class) {
                try {
                    if (f41087b == null) {
                        f41087b = new ScheduledThreadPoolExecutor(2, f41088c);
                        f41087b.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f41087b;
    }

    /* JADX INFO: renamed from: a */
    public static Handler m44576a() {
        return f41086a;
    }
}
