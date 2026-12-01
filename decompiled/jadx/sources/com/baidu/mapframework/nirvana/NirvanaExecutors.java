package com.baidu.mapframework.nirvana;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class NirvanaExecutors {

    /* JADX INFO: renamed from: a */
    private static final int f20086a;

    /* JADX INFO: renamed from: b */
    private static final int f20087b;

    /* JADX INFO: renamed from: c */
    private static ExecutorService f20088c;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f20086a = iAvailableProcessors;
        Math.max(2, Math.min(iAvailableProcessors - 1, 4));
        f20087b = Math.min((iAvailableProcessors * 2) + 1, 8);
        f20088c = newDefaultThreadPool("DEFAULT");
    }

    /* JADX INFO: renamed from: a */
    private static ThreadPoolExecutor m17380a(int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory) {
        return new ThreadPoolExecutor(i10, i11, j10, timeUnit, blockingQueue, threadFactory);
    }

    public static ExecutorService defaultThreadPool() {
        return f20088c;
    }

    public static int getDefaultThreadPoolSize(int i10) {
        return Math.min(f20087b, i10);
    }

    public static ExecutorService newCachedThreadPool(String str) {
        return m17380a(0, Integer.MAX_VALUE, 5L, TimeUnit.SECONDS, new SynchronousQueue(), new NirvanaThreadFactory(str));
    }

    public static ExecutorService newDefaultThreadPool(String str) {
        int i10 = f20087b;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        NirvanaThreadFactory nirvanaThreadFactory = new NirvanaThreadFactory(str);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutorM17380a = m17380a(i10, i10, 60L, timeUnit, linkedBlockingQueue, nirvanaThreadFactory);
        try {
            threadPoolExecutorM17380a.setKeepAliveTime(60L, timeUnit);
            threadPoolExecutorM17380a.allowCoreThreadTimeOut(true);
            return threadPoolExecutorM17380a;
        } catch (Exception e10) {
            Utils.loge("NirvanaExecutors newFixedThreadPool allowCoreThreadTimeOut", e10);
            return threadPoolExecutorM17380a;
        }
    }

    public static ExecutorService newFixedThreadPool(String str, int i10) {
        return m17380a(i10, i10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new NirvanaThreadFactory(str));
    }

    public static ScheduledThreadPoolExecutor newScheduledThreadPool(String str, int i10) {
        return m17379a(i10, new NirvanaThreadFactory(str));
    }

    /* JADX INFO: renamed from: a */
    private static ScheduledThreadPoolExecutor m17379a(int i10, ThreadFactory threadFactory) {
        return new ScheduledThreadPoolExecutor(i10, threadFactory);
    }
}
