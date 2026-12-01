package com.baidu.tts;

import com.baidu.tts.chainofresponsibility.logger.LoggerProxy;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p270d0.C12938c;

/* JADX INFO: renamed from: com.baidu.tts.d1 */
/* JADX INFO: loaded from: classes3.dex */
public class C8002d1 extends ThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: com.baidu.tts.d1$a */
    public static class a implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            LoggerProxy.m42870d("LimitQueueThreadPoolExecutor", "rejectedExecution");
            if (threadPoolExecutor.isShutdown()) {
                return;
            }
            try {
                threadPoolExecutor.getQueue().put(runnable);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public C8002d1(int i10, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        this(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(i10), threadFactory, rejectedExecutionHandler);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    public C8002d1(int i10, String str, RejectedExecutionHandler rejectedExecutionHandler) {
        this(i10, new ThreadFactoryC7983a3(str), rejectedExecutionHandler);
    }

    public C8002d1(int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i10, i11, j10, timeUnit, blockingQueue, threadFactory, rejectedExecutionHandler);
    }
}
