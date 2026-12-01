package p742y;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p022b0.InterfaceC1359e0;
import p630t1.C18595i;

/* JADX INFO: renamed from: y.p */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC20330p implements Executor {

    /* JADX INFO: renamed from: c */
    public static final ThreadFactory f100281c = new a();

    /* JADX INFO: renamed from: a */
    public final Object f100282a = new Object();

    /* JADX INFO: renamed from: b */
    public ThreadPoolExecutor f100283b = m95940b();

    /* JADX INFO: renamed from: y.p$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f100284a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f100284a.getAndIncrement())));
            return thread;
        }
    }

    /* JADX INFO: renamed from: b */
    public static ThreadPoolExecutor m95940b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f100281c);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: y.o
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                C20303h1.m95786c("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: c */
    public void m95941c(InterfaceC1359e0 interfaceC1359e0) {
        ThreadPoolExecutor threadPoolExecutor;
        C18595i.m90007g(interfaceC1359e0);
        synchronized (this.f100282a) {
            try {
                if (this.f100283b.isShutdown()) {
                    this.f100283b = m95940b();
                }
                threadPoolExecutor = this.f100283b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iMax = Math.max(1, interfaceC1359e0.mo7263b().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        C18595i.m90007g(runnable);
        synchronized (this.f100282a) {
            this.f100283b.execute(runnable);
        }
    }
}
