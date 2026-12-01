package com.baidu.platform.comapi.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.baidu.platform.comapi.util.f */
/* JADX INFO: loaded from: classes3.dex */
class C7693f {

    /* JADX INFO: renamed from: a */
    private static final int f37269a;

    /* JADX INFO: renamed from: b */
    private static final int f37270b;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f37269a = iAvailableProcessors;
        f37270b = Math.min((iAvailableProcessors * 2) + 1, 8);
    }

    /* JADX INFO: renamed from: a */
    public static ExecutorService m40985a(String str) {
        int i10 = f37270b;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ThreadFactoryC7689b threadFactoryC7689b = new ThreadFactoryC7689b(str);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, timeUnit, linkedBlockingQueue, threadFactoryC7689b);
        try {
            threadPoolExecutor.setKeepAliveTime(60L, timeUnit);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        return threadPoolExecutor;
    }
}
