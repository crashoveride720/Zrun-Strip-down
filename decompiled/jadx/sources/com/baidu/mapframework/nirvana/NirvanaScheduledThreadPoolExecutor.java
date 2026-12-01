package com.baidu.mapframework.nirvana;

import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import p270d0.C12938c;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaScheduledThreadPoolExecutor extends ScheduledThreadPoolExecutor implements AutoCloseable {
    public static final String TAG = "NirvanaScheduledThreadPool";

    /* JADX INFO: renamed from: a */
    private final ThreadLocal<Long> f20094a;

    /* JADX INFO: renamed from: b */
    private final AtomicLong f20095b;

    /* JADX INFO: renamed from: c */
    private final AtomicLong f20096c;

    public NirvanaScheduledThreadPoolExecutor(int i10, ThreadFactory threadFactory) {
        super(i10, threadFactory);
        this.f20094a = new ThreadLocal<>();
        this.f20095b = new AtomicLong();
        this.f20096c = new AtomicLong();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th2) {
        try {
            long jNanoTime = System.nanoTime() - this.f20094a.get().longValue();
            this.f20095b.incrementAndGet();
            this.f20096c.addAndGet(jNanoTime);
            Utils.logi(TAG, String.format(Locale.getDefault(), "Thread %s : end task %s, time = %d ms, executed task num: %d", Thread.currentThread(), runnable, Long.valueOf(jNanoTime / 1000000), Long.valueOf(this.f20095b.get())));
        } finally {
            super.afterExecute(runnable, th2);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        this.f20094a.set(Long.valueOf(System.nanoTime()));
        Utils.logi(TAG, String.format("Thread %s : start task %s at: %s", thread, runnable, Long.valueOf(this.f20094a.get().longValue() / 1000000)).concat(""));
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void terminated() {
        try {
            if (this.f20095b.get() != 0) {
                Utils.logi(TAG, String.format(Locale.getDefault(), "Terminated : total time=%d, avg time=%dns", Long.valueOf(this.f20096c.get()), Long.valueOf(this.f20096c.get() / this.f20095b.get())));
            }
        } finally {
            super.terminated();
        }
    }
}
