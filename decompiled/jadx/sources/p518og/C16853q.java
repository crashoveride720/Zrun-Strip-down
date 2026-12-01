package p518og;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p416jg.C14892o;

/* JADX INFO: renamed from: og.q */
/* JADX INFO: loaded from: classes4.dex */
public final class C16853q {

    /* JADX INFO: renamed from: og.q$a */
    public static class a extends AbstractC16838b {

        /* JADX INFO: renamed from: a */
        public final ExecutorService f87255a;

        public a(ExecutorService executorService) {
            this.f87255a = (ExecutorService) C14892o.m77294l(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
            return this.f87255a.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f87255a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f87255a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f87255a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f87255a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            return this.f87255a.shutdownNow();
        }

        public final String toString() {
            return super.toString() + "[" + this.f87255a + "]";
        }
    }

    /* JADX INFO: renamed from: og.q$b */
    public static final class b extends a implements ScheduledExecutorService, InterfaceExecutorServiceC16852p {

        /* JADX INFO: renamed from: b */
        public final ScheduledExecutorService f87256b;

        /* JADX INFO: renamed from: og.q$b$a */
        public static final class a<V> extends AbstractC16842f.a<V> implements InterfaceScheduledFutureC16851o<V> {

            /* JADX INFO: renamed from: b */
            public final ScheduledFuture<?> f87257b;

            public a(InterfaceFutureC16850n<V> interfaceFutureC16850n, ScheduledFuture<?> scheduledFuture) {
                super(interfaceFutureC16850n);
                this.f87257b = scheduledFuture;
            }

            @Override // p518og.AbstractFutureC16841e, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f87257b.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f87257b.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f87257b.getDelay(timeUnit);
            }
        }

        /* JADX INFO: renamed from: og.q$b$b, reason: collision with other inner class name */
        public static final class RunnableC21755b extends AbstractC16837a.j<Void> implements Runnable {

            /* JADX INFO: renamed from: h */
            public final Runnable f87258h;

            public RunnableC21755b(Runnable runnable) {
                this.f87258h = (Runnable) C14892o.m77294l(runnable);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f87258h.run();
                } catch (Throwable th2) {
                    mo84162A(th2);
                    throw th2;
                }
            }

            @Override // p518og.AbstractC16837a
            /* JADX INFO: renamed from: w */
            public String mo84173w() {
                return "task=[" + this.f87258h + "]";
            }
        }

        public b(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f87256b = (ScheduledExecutorService) C14892o.m77294l(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC16851o<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            RunnableFutureC16858v runnableFutureC16858vM84217C = RunnableFutureC16858v.m84217C(runnable, null);
            return new a(runnableFutureC16858vM84217C, this.f87256b.schedule(runnableFutureC16858vM84217C, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public <V> InterfaceScheduledFutureC16851o<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
            RunnableFutureC16858v runnableFutureC16858vM84218D = RunnableFutureC16858v.m84218D(callable);
            return new a(runnableFutureC16858vM84218D, this.f87256b.schedule(runnableFutureC16858vM84218D, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC16851o<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            RunnableC21755b runnableC21755b = new RunnableC21755b(runnable);
            return new a(runnableC21755b, this.f87256b.scheduleAtFixedRate(runnableC21755b, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC16851o<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            RunnableC21755b runnableC21755b = new RunnableC21755b(runnable);
            return new a(runnableC21755b, this.f87256b.scheduleWithFixedDelay(runnableC21755b, j10, j11, timeUnit));
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m84205a() {
        return EnumC16839c.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceExecutorServiceC16852p m84206b(ExecutorService executorService) {
        if (executorService instanceof InterfaceExecutorServiceC16852p) {
            return (InterfaceExecutorServiceC16852p) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new b((ScheduledExecutorService) executorService) : new a(executorService);
    }
}
