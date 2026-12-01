package p293e0;

import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p742y.C20303h1;

/* JADX INFO: renamed from: e0.o */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13239o<V> implements InterfaceFutureC16850n<V> {

    /* JADX INFO: renamed from: e0.o$a */
    public static class a<V> extends AbstractC13239o<V> {

        /* JADX INFO: renamed from: a */
        public final Throwable f74391a;

        public a(Throwable th2) {
            this.f74391a = th2;
        }

        @Override // p293e0.AbstractC13239o, java.util.concurrent.Future
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f74391a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f74391a + "]]";
        }
    }

    /* JADX INFO: renamed from: e0.o$b */
    public static final class b<V> extends a<V> implements ScheduledFuture<V> {
        public b(Throwable th2) {
            super(th2);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: e0.o$c */
    public static final class c<V> extends AbstractC13239o<V> {

        /* JADX INFO: renamed from: b */
        public static final AbstractC13239o<Object> f74392b = new c(null);

        /* JADX INFO: renamed from: a */
        public final V f74393a;

        public c(V v10) {
            this.f74393a = v10;
        }

        @Override // p293e0.AbstractC13239o, java.util.concurrent.Future
        public V get() {
            return this.f74393a;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f74393a + "]]";
        }
    }

    /* JADX INFO: renamed from: a */
    public static <V> InterfaceFutureC16850n<V> m71020a() {
        return c.f74392b;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return false;
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public void mo245e(Runnable runnable, Executor executor) {
        C18595i.m90007g(runnable);
        C18595i.m90007g(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            C20303h1.m95787d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e10);
        }
    }

    @Override // java.util.concurrent.Future
    public abstract V get() throws ExecutionException;

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException {
        C18595i.m90007g(timeUnit);
        return get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }
}
