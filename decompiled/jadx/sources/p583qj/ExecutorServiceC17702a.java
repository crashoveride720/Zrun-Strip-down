package p583qj;

import android.os.Looper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p270d0.C12938c;
import p739xn.C20221e0;

/* JADX INFO: renamed from: qj.a */
/* JADX INFO: loaded from: classes3.dex */
public final class ExecutorServiceC17702a implements ExecutorService, Executor, AutoCloseable {

    /* JADX INFO: renamed from: b */
    public RunnableC17706e f90416b;

    /* JADX INFO: renamed from: a */
    public final ArrayDeque<RunnableC17706e> f90415a = new ArrayDeque<>();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap<Integer, C17704c> f90417c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: qj.a$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C20221e0> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ Runnable f90419g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Runnable runnable) {
            super(0);
            this.f90419g = runnable;
        }

        /* JADX INFO: renamed from: b */
        public final void m86325b() {
            if (C17709h.m86344l()) {
                ExecutorServiceC17702a.this.m86323j().remove(Integer.valueOf(this.f90419g.hashCode()));
            }
            ExecutorServiceC17702a.this.m86324m();
        }

        @Override // no.InterfaceC16556a
        public /* bridge */ /* synthetic */ C20221e0 invoke() {
            m86325b();
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: n */
    public static final void m86321n(ExecutorServiceC17702a executorServiceC17702a) {
        RunnableC17706e runnableC17706ePoll = executorServiceC17702a.f90415a.poll();
        RunnableC17706e runnableC17706e = runnableC17706ePoll;
        executorServiceC17702a.f90416b = runnableC17706e;
        if (runnableC17706ePoll != null) {
            if (runnableC17706e != null && C17709h.m86344l()) {
                executorServiceC17702a.f90417c.put(Integer.valueOf(runnableC17706e.m86332a().hashCode()), new C17704c(runnableC17706e.m86333b()));
            }
            C17712k.f90451i.execute(executorServiceC17702a.f90416b);
            executorServiceC17702a.f90416b = null;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        timeUnit.getClass();
        return C17712k.f90451i.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        C12938c.m69831a(this);
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        String strM86368j;
        try {
            runnable.getClass();
            ArrayDeque<RunnableC17706e> arrayDeque = this.f90415a;
            if (C17709h.m86344l()) {
                m86322g();
                StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
                stackTrace.getClass();
                strM86368j = C17712k.m86368j(stackTrace);
            } else {
                strM86368j = "";
            }
            arrayDeque.offer(new RunnableC17706e(runnable, strM86368j, new a(runnable)));
            if (this.f90416b == null) {
                m86324m();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m86322g() {
        Collection<C17704c> collectionValues = this.f90417c.values();
        collectionValues.getClass();
        for (C17704c c17704c : collectionValues) {
            boolean z10 = System.nanoTime() - c17704c.m86327a() < C17712k.m86366h() * 1000;
            C17710i.m86355h(z10, "ThreadPool", "执行该任务耗时过久，有可能是此任务耗时，或者当前线程池中其他任务都很耗时，请优化逻辑\n当前任务被创建时间为" + c17704c.m86327a() + "此时时间为" + System.nanoTime() + "\n" + c17704c.m86328b());
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws InterruptedException {
        List<Future<T>> listInvokeAll;
        collection.getClass();
        timeUnit.getClass();
        listInvokeAll = C17712k.f90451i.invokeAll(collection, j10, timeUnit);
        listInvokeAll.getClass();
        return listInvokeAll;
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        collection.getClass();
        timeUnit.getClass();
        return (T) C17712k.f90451i.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized boolean isShutdown() {
        return C17712k.f90451i.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized boolean isTerminated() {
        return C17712k.f90451i.isTerminated();
    }

    /* JADX INFO: renamed from: j */
    public final ConcurrentHashMap<Integer, C17704c> m86323j() {
        return this.f90417c;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m86324m() {
        try {
            if (C15526s.m79938b(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                m86321n(this);
            } else {
                int activeCount = C17712k.f90451i.getActiveCount();
                int size = C17712k.f90451i.getQueue().size();
                if (this.f90415a.size() > C17712k.m86367i() * 100) {
                    C17712k.f90451i.setCorePoolSize(C17712k.f90446d);
                } else if (this.f90415a.size() > C17712k.m86367i() * 10) {
                    C17712k.f90451i.setCorePoolSize(C17712k.f90445c);
                } else {
                    C17712k.f90451i.setCorePoolSize(C17712k.f90444b);
                }
                if (size <= C17712k.m86367i() && activeCount < C17712k.f90451i.getCorePoolSize()) {
                    m86321n(this);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized void shutdown() {
        C17712k.f90451i.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized List<Runnable> shutdownNow() {
        List<Runnable> listShutdownNow;
        listShutdownNow = C17712k.f90451i.shutdownNow();
        listShutdownNow.getClass();
        return listShutdownNow;
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized <T> Future<T> submit(Callable<T> callable) {
        Future<T> futureSubmit;
        callable.getClass();
        futureSubmit = C17712k.f90451i.submit(callable);
        futureSubmit.getClass();
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        collection.getClass();
        return (T) C17712k.f90451i.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized <T> Future<T> submit(Runnable runnable, T t10) {
        Future<T> futureSubmit;
        runnable.getClass();
        futureSubmit = C17712k.f90451i.submit(runnable, t10);
        futureSubmit.getClass();
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized Future<?> submit(Runnable runnable) {
        Future<?> futureSubmit;
        runnable.getClass();
        futureSubmit = C17712k.f90451i.submit(runnable);
        futureSubmit.getClass();
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public synchronized <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        List<Future<T>> listInvokeAll;
        collection.getClass();
        listInvokeAll = C17712k.f90451i.invokeAll(collection);
        listInvokeAll.getClass();
        return listInvokeAll;
    }
}
