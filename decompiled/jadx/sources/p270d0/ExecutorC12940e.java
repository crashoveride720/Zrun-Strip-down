package p270d0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: d0.e */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC12940e implements Executor {

    /* JADX INFO: renamed from: b */
    public static volatile Executor f73243b;

    /* JADX INFO: renamed from: a */
    public final ExecutorService f73244a = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: renamed from: d0.e$a */
    public class a implements ThreadFactory {
        public a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m69836a() {
        if (f73243b != null) {
            return f73243b;
        }
        synchronized (ExecutorC12940e.class) {
            try {
                if (f73243b == null) {
                    f73243b = new ExecutorC12940e();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f73243b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f73244a.execute(runnable);
    }
}
