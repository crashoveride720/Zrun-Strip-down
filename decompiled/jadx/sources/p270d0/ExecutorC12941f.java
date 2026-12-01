package p270d0;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: d0.f */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC12941f implements Executor {

    /* JADX INFO: renamed from: b */
    public static volatile Executor f73246b;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f73247a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: renamed from: d0.f$a */
    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        public final AtomicInteger f73248a = new AtomicInteger(0);

        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f73248a.getAndIncrement())));
            return thread;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m69837a() {
        if (f73246b != null) {
            return f73246b;
        }
        synchronized (ExecutorC12941f.class) {
            try {
                if (f73246b == null) {
                    f73246b = new ExecutorC12941f();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f73246b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f73247a.execute(runnable);
    }
}
