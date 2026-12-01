package p676v7;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: v7.f */
/* JADX INFO: loaded from: classes.dex */
public class ThreadFactoryC19221f implements ThreadFactory {

    /* JADX INFO: renamed from: d */
    public static final AtomicInteger f97150d = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    public final ThreadGroup f97151a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f97152b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    public final String f97153c;

    public ThreadFactoryC19221f() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f97151a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f97153c = "lottie-" + f97150d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f97151a, runnable, this.f97153c + this.f97152b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
