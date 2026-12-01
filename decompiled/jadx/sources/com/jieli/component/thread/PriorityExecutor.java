package com.jieli.component.thread;

import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import p270d0.C12938c;

/* JADX INFO: loaded from: classes4.dex */
public class PriorityExecutor extends ThreadPoolExecutor implements AutoCloseable {
    public static final int CORE_POOL_SIZE = 10;
    private static final int KEEP_ALIVE = 1;
    private static final int MAXIMUM_POOL_SIZE = 256;
    private static final AtomicLong TASK_SEQ = new AtomicLong(0);
    private static final ThreadFactory threadFactory = new ThreadFactory() { // from class: com.jieli.component.thread.PriorityExecutor.1
        private final AtomicInteger mCount = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "priorityThread#" + this.mCount.getAndIncrement());
        }
    };
    private static final Comparator<Runnable> FIFO = new Comparator<Runnable>() { // from class: com.jieli.component.thread.PriorityExecutor.2
        @Override // java.util.Comparator
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof PriorityRunnable) || !(runnable2 instanceof PriorityRunnable)) {
                return 0;
            }
            PriorityRunnable priorityRunnable = (PriorityRunnable) runnable;
            PriorityRunnable priorityRunnable2 = (PriorityRunnable) runnable2;
            int iOrdinal = priorityRunnable.priority.ordinal() - priorityRunnable2.priority.ordinal();
            return iOrdinal == 0 ? (int) (priorityRunnable.seq - priorityRunnable2.seq) : iOrdinal;
        }
    };
    private static final Comparator<Runnable> LIFO = new Comparator<Runnable>() { // from class: com.jieli.component.thread.PriorityExecutor.3
        @Override // java.util.Comparator
        public int compare(Runnable runnable, Runnable runnable2) {
            if (!(runnable instanceof PriorityRunnable) || !(runnable2 instanceof PriorityRunnable)) {
                return 0;
            }
            PriorityRunnable priorityRunnable = (PriorityRunnable) runnable;
            PriorityRunnable priorityRunnable2 = (PriorityRunnable) runnable2;
            int iOrdinal = priorityRunnable.priority.ordinal() - priorityRunnable2.priority.ordinal();
            return iOrdinal == 0 ? (int) (priorityRunnable2.seq - priorityRunnable.seq) : iOrdinal;
        }
    };

    public PriorityExecutor(int i10, boolean z10) {
        this(i10, 256, 1L, TimeUnit.SECONDS, new PriorityBlockingQueue(256, z10 ? FIFO : LIFO), threadFactory);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable instanceof PriorityRunnable) {
            ((PriorityRunnable) runnable).seq = TASK_SEQ.getAndIncrement();
        }
        super.execute(runnable);
    }

    public boolean isBusy() {
        return getActiveCount() >= getCorePoolSize();
    }

    public PriorityExecutor(boolean z10) {
        this(10, z10);
    }

    public PriorityExecutor() {
        this(true);
    }

    public PriorityExecutor(int i10, int i11, long j10, TimeUnit timeUnit, BlockingQueue<Runnable> blockingQueue, ThreadFactory threadFactory2) {
        super(i10, i11, j10, timeUnit, blockingQueue, threadFactory2);
    }
}
