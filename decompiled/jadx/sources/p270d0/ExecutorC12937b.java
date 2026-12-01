package p270d0;

import java.util.concurrent.Executor;

/* JADX INFO: renamed from: d0.b */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC12937b implements Executor {

    /* JADX INFO: renamed from: a */
    public static volatile ExecutorC12937b f73230a;

    /* JADX INFO: renamed from: a */
    public static Executor m69830a() {
        if (f73230a != null) {
            return f73230a;
        }
        synchronized (ExecutorC12937b.class) {
            try {
                if (f73230a == null) {
                    f73230a = new ExecutorC12937b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return f73230a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
