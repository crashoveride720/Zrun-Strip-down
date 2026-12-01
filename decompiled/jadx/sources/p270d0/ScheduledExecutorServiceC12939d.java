package p270d0;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import p002a1.C0064c;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: d0.d */
/* JADX INFO: loaded from: classes.dex */
public final class ScheduledExecutorServiceC12939d extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: b */
    public static ThreadLocal<ScheduledExecutorService> f73231b = new a();

    /* JADX INFO: renamed from: a */
    public final Handler f73232a;

    /* JADX INFO: renamed from: d0.d$a */
    public class a extends ThreadLocal<ScheduledExecutorService> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return C12936a.m69827d();
            }
            if (Looper.myLooper() != null) {
                return new ScheduledExecutorServiceC12939d(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: d0.d$b */
    public class b implements Callable<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f73233a;

        public b(Runnable runnable) {
            this.f73233a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.f73233a.run();
            return null;
        }
    }

    public ScheduledExecutorServiceC12939d(Handler handler) {
        this.f73232a = handler;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC12939d.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.f73232a.post(runnable)) {
            throw m69832g();
        }
    }

    /* JADX INFO: renamed from: g */
    public final RejectedExecutionException m69832g() {
        return new RejectedExecutionException(this.f73232a + " is shutting down");
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        c cVar = new c(this.f73232a, jUptimeMillis, callable);
        return this.f73232a.postAtTime(cVar, jUptimeMillis) ? cVar : C13238n.m71008o(m69832g());
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC12939d.class.getSimpleName().concat(" does not yet support fixed-rate scheduling."));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC12939d.class.getSimpleName().concat(" does not yet support fixed-delay scheduling."));
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC12939d.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException(ScheduledExecutorServiceC12939d.class.getSimpleName().concat(" cannot be shut down. Use Looper.quitSafely()."));
    }

    /* JADX INFO: renamed from: d0.d$c */
    public static class c<V> implements RunnableScheduledFuture<V> {

        /* JADX INFO: renamed from: a */
        public final AtomicReference<C0064c.a<V>> f73235a = new AtomicReference<>(null);

        /* JADX INFO: renamed from: b */
        public final long f73236b;

        /* JADX INFO: renamed from: c */
        public final Callable<V> f73237c;

        /* JADX INFO: renamed from: d */
        public final InterfaceFutureC16850n<V> f73238d;

        /* JADX INFO: renamed from: d0.d$c$a */
        public class a implements C0064c.c<V> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ Handler f73239a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ Callable f73240b;

            /* JADX INFO: renamed from: d0.d$c$a$a, reason: collision with other inner class name */
            public class RunnableC21700a implements Runnable {
                public RunnableC21700a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.this.f73235a.getAndSet(null) != null) {
                        a aVar = a.this;
                        aVar.f73239a.removeCallbacks(c.this);
                    }
                }
            }

            public a(Handler handler, Callable callable) {
                this.f73239a = handler;
                this.f73240b = callable;
            }

            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public Object mo138a(C0064c.a<V> aVar) throws RejectedExecutionException {
                aVar.m262a(new RunnableC21700a(), C12936a.m69824a());
                c.this.f73235a.set(aVar);
                return "HandlerScheduledFuture-" + this.f73240b.toString();
            }
        }

        public c(Handler handler, long j10, Callable<V> callable) {
            this.f73236b = j10;
            this.f73237c = callable;
            this.f73238d = C0064c.m261a(new a(handler, callable));
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return this.f73238d.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public V get() throws ExecutionException, InterruptedException {
            return this.f73238d.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.f73236b - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f73238d.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f73238d.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            C0064c.a andSet = this.f73235a.getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.m264c(this.f73237c.call());
                } catch (Exception e10) {
                    andSet.m267f(e10);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f73238d.get(j10, timeUnit);
        }
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return schedule(new b(runnable), j10, timeUnit);
    }
}
