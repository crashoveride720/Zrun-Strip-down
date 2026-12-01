package com.baidu.mapframework.nirvana;

import com.baidu.mapframework.common.logger.Level;
import com.baidu.mapframework.common.logger.LogManager;
import com.baidu.mapframework.common.logger.Logger;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p270d0.C12938c;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaThreadPoolExecutor extends ThreadPoolExecutor implements AutoCloseable {
    public static final String TAG = "NirvanaThreadPool";

    /* JADX INFO: renamed from: d */
    private static final ConcurrentMap<String, ThreadPoolProfile> f20103d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final ThreadLocal<Long> f20104a;

    /* JADX INFO: renamed from: b */
    private final AtomicLong f20105b;

    /* JADX INFO: renamed from: c */
    private final AtomicLong f20106c;

    public NirvanaThreadPoolExecutor(int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        super(i10, i11, j10, timeUnit, blockingQueue, threadFactory);
        this.f20104a = new ThreadLocal<>();
        this.f20105b = new AtomicLong();
        this.f20106c = new AtomicLong();
    }

    public static void dumpProfile() {
        Logger logger = LogManager.getLogger(Level.DEBUG, "Profile");
        for (Map.Entry<String, ThreadPoolProfile> entry : f20103d.entrySet()) {
            logger.debug(String.valueOf(entry.getKey()) + SystemInfoUtil.COLON + entry.getValue() + "\n");
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th2) {
        try {
            long jNanoTime = System.nanoTime();
            long jLongValue = jNanoTime - this.f20104a.get().longValue();
            this.f20105b.incrementAndGet();
            this.f20106c.addAndGet(jLongValue);
            Utils.logi(TAG, String.format(Locale.getDefault(), "Thread %s : end task %s, time = %d ms, executed task num: %d", Thread.currentThread(), runnable, Long.valueOf(jLongValue / 1000000), Long.valueOf(this.f20105b.get())));
            ThreadPoolProfile threadPoolProfile = f20103d.get(Thread.currentThread().getName());
            if (threadPoolProfile != null) {
                ThreadPoolProfile.ProfileItem profileItem = new ThreadPoolProfile.ProfileItem();
                profileItem.name = runnable.toString();
                profileItem.startTime = this.f20104a.get().longValue();
                profileItem.endTime = jNanoTime;
                threadPoolProfile.f20112a.add(profileItem);
            }
        } finally {
            super.afterExecute(runnable, th2);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        this.f20104a.set(Long.valueOf(System.nanoTime()));
        Utils.logi(TAG, String.format("Thread %s : start task %s at: %s", thread, runnable, Long.valueOf(this.f20104a.get().longValue() / 1000000)).concat(""));
        ConcurrentMap<String, ThreadPoolProfile> concurrentMap = f20103d;
        if (concurrentMap.get(thread.getName()) == null) {
            concurrentMap.put(thread.getName(), new ThreadPoolProfile());
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void terminated() {
        try {
            if (this.f20105b.get() != 0) {
                Utils.logi(TAG, String.format(Locale.getDefault(), "Terminated : total time=%d, avg time=%dns", Long.valueOf(this.f20106c.get()), Long.valueOf(this.f20106c.get() / this.f20105b.get())));
            }
        } finally {
            super.terminated();
        }
    }
}
