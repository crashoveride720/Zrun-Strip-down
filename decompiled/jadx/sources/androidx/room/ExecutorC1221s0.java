package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import p739xn.C20221e0;

/* JADX INFO: renamed from: androidx.room.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class ExecutorC1221s0 implements Executor {

    /* JADX INFO: renamed from: a */
    public final Executor f5687a;

    /* JADX INFO: renamed from: b */
    public final ArrayDeque<Runnable> f5688b;

    /* JADX INFO: renamed from: c */
    public Runnable f5689c;

    /* JADX INFO: renamed from: d */
    public final Object f5690d;

    public ExecutorC1221s0(Executor executor) {
        executor.getClass();
        this.f5687a = executor;
        this.f5688b = new ArrayDeque<>();
        this.f5690d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public static void m6605a(Runnable runnable, ExecutorC1221s0 executorC1221s0) {
        try {
            runnable.run();
        } finally {
            executorC1221s0.m6606b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6606b() {
        synchronized (this.f5690d) {
            try {
                Runnable runnablePoll = this.f5688b.poll();
                Runnable runnable = runnablePoll;
                this.f5689c = runnable;
                if (runnablePoll != null) {
                    this.f5687a.execute(runnable);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        runnable.getClass();
        synchronized (this.f5690d) {
            try {
                this.f5688b.offer(new Runnable() { // from class: androidx.room.r0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ExecutorC1221s0.m6605a(runnable, this);
                    }
                });
                if (this.f5689c == null) {
                    m6606b();
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
