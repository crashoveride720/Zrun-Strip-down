package p387i6;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: i6.k */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC14502k implements Executor {

    /* JADX INFO: renamed from: b */
    public final Executor f79655b;

    /* JADX INFO: renamed from: d */
    public volatile Runnable f79657d;

    /* JADX INFO: renamed from: a */
    public final ArrayDeque<a> f79654a = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final Object f79656c = new Object();

    /* JADX INFO: renamed from: i6.k$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final ExecutorC14502k f79658a;

        /* JADX INFO: renamed from: b */
        public final Runnable f79659b;

        public a(ExecutorC14502k executorC14502k, Runnable runnable) {
            this.f79658a = executorC14502k;
            this.f79659b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f79659b.run();
            } finally {
                this.f79658a.m75847b();
            }
        }
    }

    public ExecutorC14502k(Executor executor) {
        this.f79655b = executor;
    }

    /* JADX INFO: renamed from: a */
    public boolean m75846a() {
        boolean z10;
        synchronized (this.f79656c) {
            z10 = !this.f79654a.isEmpty();
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public void m75847b() {
        synchronized (this.f79656c) {
            try {
                a aVarPoll = this.f79654a.poll();
                this.f79657d = aVarPoll;
                if (aVarPoll != null) {
                    this.f79655b.execute(this.f79657d);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f79656c) {
            try {
                this.f79654a.add(new a(this, runnable));
                if (this.f79657d == null) {
                    m75847b();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
