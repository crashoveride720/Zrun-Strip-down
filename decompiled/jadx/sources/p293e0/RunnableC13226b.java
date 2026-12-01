package p293e0;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p270d0.C12936a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;

/* JADX INFO: renamed from: e0.b */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC13226b<I, O> extends C13228d<O> implements Runnable {

    /* JADX INFO: renamed from: c */
    public InterfaceC13225a<? super I, ? extends O> f74354c;

    /* JADX INFO: renamed from: d */
    public final BlockingQueue<Boolean> f74355d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e */
    public final CountDownLatch f74356e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f */
    public InterfaceFutureC16850n<? extends I> f74357f;

    /* JADX INFO: renamed from: g */
    public volatile InterfaceFutureC16850n<? extends O> f74358g;

    /* JADX INFO: renamed from: e0.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC16850n f74359a;

        public a(InterfaceFutureC16850n interfaceFutureC16850n) {
            this.f74359a = interfaceFutureC16850n;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        RunnableC13226b.this.m70990b(C13238n.m71006m(this.f74359a));
                    } catch (CancellationException unused) {
                        RunnableC13226b.this.cancel(false);
                    }
                } catch (ExecutionException e10) {
                    RunnableC13226b.this.m70991c(e10.getCause());
                }
            } finally {
                RunnableC13226b.this.f74358g = null;
            }
        }
    }

    public RunnableC13226b(InterfaceC13225a<? super I, ? extends O> interfaceC13225a, InterfaceFutureC16850n<? extends I> interfaceFutureC16850n) {
        this.f74354c = (InterfaceC13225a) C18595i.m90007g(interfaceC13225a);
        this.f74357f = (InterfaceFutureC16850n) C18595i.m90007g(interfaceFutureC16850n);
    }

    @Override // p293e0.C13228d, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        m70987h(this.f74355d, Boolean.valueOf(z10));
        m70986g(this.f74357f, z10);
        m70986g(this.f74358g, z10);
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m70986g(Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    @Override // p293e0.C13228d, java.util.concurrent.Future
    public O get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            InterfaceFutureC16850n<? extends I> interfaceFutureC16850n = this.f74357f;
            if (interfaceFutureC16850n != null) {
                long jNanoTime = System.nanoTime();
                interfaceFutureC16850n.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (!this.f74356e.await(j10, timeUnit)) {
                throw new TimeoutException();
            }
            j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
            InterfaceFutureC16850n<? extends O> interfaceFutureC16850n2 = this.f74358g;
            if (interfaceFutureC16850n2 != null) {
                interfaceFutureC16850n2.get(j10, timeUnit);
            }
        }
        return (O) super.get(j10, timeUnit);
    }

    /* JADX INFO: renamed from: h */
    public final <E> void m70987h(BlockingQueue<E> blockingQueue, E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: i */
    public final <E> E m70988i(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z10 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return eTake;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [e0.a<? super I, ? extends O>, og.n<? extends I>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [e0.a<? super I, ? extends O>, og.n<? extends I>] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [e0.a<? super I, ? extends O>, og.n<? extends I>] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r10;
        ?? r11 = (InterfaceC13225a<? super I, ? extends O>) null;
        try {
            try {
                InterfaceFutureC16850n<? extends O> interfaceFutureC16850nApply = this.f74354c.apply(C13238n.m71006m(this.f74357f));
                this.f74358g = interfaceFutureC16850nApply;
                if (isCancelled()) {
                    interfaceFutureC16850nApply.cancel(((Boolean) m70988i(this.f74355d)).booleanValue());
                    this.f74358g = null;
                } else {
                    interfaceFutureC16850nApply.mo245e(new a(interfaceFutureC16850nApply), C12936a.m69824a());
                }
            } catch (UndeclaredThrowableException e10) {
                m70991c(e10.getCause());
                r10 = r11;
            } catch (Exception e11) {
                m70991c(e11);
                r10 = r11;
            } catch (Error e12) {
                m70991c(e12);
                r10 = r11;
            } finally {
                this.f74354c = (InterfaceC13225a<? super I, ? extends O>) r11;
                this.f74357f = (InterfaceFutureC16850n<? extends I>) r11;
                this.f74356e.countDown();
            }
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e13) {
            m70991c(e13.getCause());
        }
    }

    @Override // p293e0.C13228d, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            InterfaceFutureC16850n<? extends I> interfaceFutureC16850n = this.f74357f;
            if (interfaceFutureC16850n != null) {
                interfaceFutureC16850n.get();
            }
            this.f74356e.await();
            InterfaceFutureC16850n<? extends O> interfaceFutureC16850n2 = this.f74358g;
            if (interfaceFutureC16850n2 != null) {
                interfaceFutureC16850n2.get();
            }
        }
        return (O) super.get();
    }
}
