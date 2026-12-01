package com.google.android.gms.internal.consent_sdk;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.w1 */
/* JADX INFO: loaded from: classes4.dex */
public final class ExecutorC10179w1 implements Executor {

    /* JADX INFO: renamed from: b */
    public final ThreadPoolExecutor f62162b;

    /* JADX INFO: renamed from: a */
    public final AtomicInteger f62161a = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    public WeakReference f62163c = new WeakReference(null);

    public ExecutorC10179w1(String str) {
        final String str2 = "Google consent worker";
        ThreadFactory threadFactory = new ThreadFactory(str2) { // from class: com.google.android.gms.internal.consent_sdk.v1

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f62147b = "Google consent worker";

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return ExecutorC10179w1.m59426a(this.f62146a, this.f62147b, runnable);
            }
        };
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        this.f62162b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Thread m59426a(ExecutorC10179w1 executorC10179w1, String str, Runnable runnable) {
        Thread thread = new Thread(runnable, "Google consent worker #" + executorC10179w1.f62161a.getAndIncrement());
        executorC10179w1.f62163c = new WeakReference(thread);
        return thread;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (Thread.currentThread() == this.f62163c.get()) {
            runnable.run();
        } else {
            this.f62162b.execute(runnable);
        }
    }
}
