package p293e0;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p002a1.C0064c;
import p270d0.C12936a;
import p483n.InterfaceC16370a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;

/* JADX INFO: renamed from: e0.n */
/* JADX INFO: loaded from: classes.dex */
public final class C13238n {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC16370a<?, ?> f74384a = new b();

    /* JADX INFO: Add missing generic type declarations: [I, O] */
    /* JADX INFO: renamed from: e0.n$a */
    public class a<I, O> implements InterfaceC13225a<I, O> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16370a f74385a;

        public a(InterfaceC16370a interfaceC16370a) {
            this.f74385a = interfaceC16370a;
        }

        @Override // p293e0.InterfaceC13225a
        public InterfaceFutureC16850n<O> apply(I i10) {
            return C13238n.m71009p(this.f74385a.apply(i10));
        }
    }

    /* JADX INFO: renamed from: e0.n$b */
    public class b implements InterfaceC16370a<Object, Object> {
        @Override // p483n.InterfaceC16370a
        public Object apply(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: renamed from: e0.n$c */
    public class c<I> implements InterfaceC13227c<I> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0064c.a f74386a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC16370a f74387b;

        public c(C0064c.a aVar, InterfaceC16370a interfaceC16370a) {
            this.f74386a = aVar;
            this.f74387b = interfaceC16370a;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            this.f74386a.m267f(th2);
        }

        @Override // p293e0.InterfaceC13227c
        public void onSuccess(I i10) {
            try {
                this.f74386a.m264c(this.f74387b.apply(i10));
            } catch (Throwable th2) {
                this.f74386a.m267f(th2);
            }
        }
    }

    /* JADX INFO: renamed from: e0.n$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC16850n f74388a;

        public d(InterfaceFutureC16850n interfaceFutureC16850n) {
            this.f74388a = interfaceFutureC16850n;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f74388a.cancel(true);
        }
    }

    /* JADX INFO: renamed from: e0.n$e */
    public static final class e<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Future<V> f74389a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13227c<? super V> f74390b;

        public e(Future<V> future, InterfaceC13227c<? super V> interfaceC13227c) {
            this.f74389a = future;
            this.f74390b = interfaceC13227c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f74390b.onSuccess(C13238n.m71005l(this.f74389a));
            } catch (Error e10) {
                e = e10;
                this.f74390b.mo190a(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f74390b.mo190a(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                InterfaceC13227c<? super V> interfaceC13227c = this.f74390b;
                if (cause == null) {
                    interfaceC13227c.mo190a(e12);
                } else {
                    interfaceC13227c.mo190a(cause);
                }
            }
        }

        public String toString() {
            return e.class.getSimpleName() + SystemInfoUtil.COMMA + this.f74390b;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m70994a(final InterfaceFutureC16850n interfaceFutureC16850n, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z10, long j10, final C0064c.a aVar) {
        m71013t(interfaceFutureC16850n, aVar);
        if (!interfaceFutureC16850n.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: e0.k
                @Override // java.lang.Runnable
                public final void run() {
                    C13238n.m71001h(aVar, obj, z10, interfaceFutureC16850n);
                }
            }, j10, TimeUnit.MILLISECONDS);
            interfaceFutureC16850n.mo245e(new Runnable() { // from class: e0.l
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, C12936a.m69824a());
        }
        return "TimeoutFuture[" + interfaceFutureC16850n + "]";
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m70996c(InterfaceFutureC16850n interfaceFutureC16850n, C0064c.a aVar) {
        m71015v(false, interfaceFutureC16850n, f74384a, aVar, C12936a.m69824a());
        return "nonCancellationPropagating[" + interfaceFutureC16850n + "]";
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Object m70997d(final InterfaceFutureC16850n interfaceFutureC16850n, ScheduledExecutorService scheduledExecutorService, final long j10, final C0064c.a aVar) {
        m71013t(interfaceFutureC16850n, aVar);
        if (!interfaceFutureC16850n.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: e0.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(aVar.m267f(new TimeoutException("Future[" + interfaceFutureC16850n + "] is not done within " + j10 + " ms.")));
                }
            }, j10, TimeUnit.MILLISECONDS);
            interfaceFutureC16850n.mo245e(new Runnable() { // from class: e0.g
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, C12936a.m69824a());
        }
        return "TimeoutFuture[" + interfaceFutureC16850n + "]";
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Object m70999f(InterfaceFutureC16850n interfaceFutureC16850n, final C0064c.a aVar) {
        interfaceFutureC16850n.mo245e(new Runnable() { // from class: e0.j
            @Override // java.lang.Runnable
            public final void run() {
                aVar.m264c(null);
            }
        }, C12936a.m69824a());
        return "transformVoidFuture [" + interfaceFutureC16850n + "]";
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m71001h(C0064c.a aVar, Object obj, boolean z10, InterfaceFutureC16850n interfaceFutureC16850n) {
        aVar.m264c(obj);
        if (z10) {
            interfaceFutureC16850n.cancel(true);
        }
    }

    /* JADX INFO: renamed from: j */
    public static <V> void m71003j(InterfaceFutureC16850n<V> interfaceFutureC16850n, InterfaceC13227c<? super V> interfaceC13227c, Executor executor) {
        C18595i.m90007g(interfaceC13227c);
        interfaceFutureC16850n.mo245e(new e(interfaceFutureC16850n, interfaceC13227c), executor);
    }

    /* JADX INFO: renamed from: k */
    public static <V> InterfaceFutureC16850n<List<V>> m71004k(Collection<? extends InterfaceFutureC16850n<? extends V>> collection) {
        return new C13240p(new ArrayList(collection), true, C12936a.m69824a());
    }

    /* JADX INFO: renamed from: l */
    public static <V> V m71005l(Future<V> future) throws ExecutionException {
        C18595i.m90010j(future.isDone(), "Future was expected to be done, " + future);
        return (V) m71006m(future);
    }

    /* JADX INFO: renamed from: m */
    public static <V> V m71006m(Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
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
        return v10;
    }

    /* JADX INFO: renamed from: n */
    public static <V> InterfaceFutureC16850n<V> m71007n(Throwable th2) {
        return new AbstractC13239o.a(th2);
    }

    /* JADX INFO: renamed from: o */
    public static <V> ScheduledFuture<V> m71008o(Throwable th2) {
        return new AbstractC13239o.b(th2);
    }

    /* JADX INFO: renamed from: p */
    public static <V> InterfaceFutureC16850n<V> m71009p(V v10) {
        return v10 == null ? AbstractC13239o.m71020a() : new AbstractC13239o.c(v10);
    }

    /* JADX INFO: renamed from: q */
    public static <V> InterfaceFutureC16850n<V> m71010q(final long j10, final ScheduledExecutorService scheduledExecutorService, final V v10, final boolean z10, final InterfaceFutureC16850n<V> interfaceFutureC16850n) {
        return C0064c.m261a(new C0064c.c() { // from class: e0.i
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C13238n.m70994a(interfaceFutureC16850n, scheduledExecutorService, v10, z10, j10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: r */
    public static <V> InterfaceFutureC16850n<V> m71011r(final long j10, final ScheduledExecutorService scheduledExecutorService, final InterfaceFutureC16850n<V> interfaceFutureC16850n) {
        return C0064c.m261a(new C0064c.c() { // from class: e0.e
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C13238n.m70997d(interfaceFutureC16850n, scheduledExecutorService, j10, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public static <V> InterfaceFutureC16850n<V> m71012s(final InterfaceFutureC16850n<V> interfaceFutureC16850n) {
        C18595i.m90007g(interfaceFutureC16850n);
        return interfaceFutureC16850n.isDone() ? interfaceFutureC16850n : C0064c.m261a(new C0064c.c() { // from class: e0.m
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C13238n.m70996c(interfaceFutureC16850n, aVar);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static <V> void m71013t(InterfaceFutureC16850n<V> interfaceFutureC16850n, C0064c.a<V> aVar) {
        m71014u(interfaceFutureC16850n, f74384a, aVar, C12936a.m69824a());
    }

    /* JADX INFO: renamed from: u */
    public static <I, O> void m71014u(InterfaceFutureC16850n<I> interfaceFutureC16850n, InterfaceC16370a<? super I, ? extends O> interfaceC16370a, C0064c.a<O> aVar, Executor executor) {
        m71015v(true, interfaceFutureC16850n, interfaceC16370a, aVar, executor);
    }

    /* JADX INFO: renamed from: v */
    public static <I, O> void m71015v(boolean z10, InterfaceFutureC16850n<I> interfaceFutureC16850n, InterfaceC16370a<? super I, ? extends O> interfaceC16370a, C0064c.a<O> aVar, Executor executor) {
        C18595i.m90007g(interfaceFutureC16850n);
        C18595i.m90007g(interfaceC16370a);
        C18595i.m90007g(aVar);
        C18595i.m90007g(executor);
        m71003j(interfaceFutureC16850n, new c(aVar, interfaceC16370a), executor);
        if (z10) {
            aVar.m262a(new d(interfaceFutureC16850n), C12936a.m69824a());
        }
    }

    /* JADX INFO: renamed from: w */
    public static <V> InterfaceFutureC16850n<List<V>> m71016w(Collection<? extends InterfaceFutureC16850n<? extends V>> collection) {
        return new C13240p(new ArrayList(collection), false, C12936a.m69824a());
    }

    /* JADX INFO: renamed from: x */
    public static <I, O> InterfaceFutureC16850n<O> m71017x(InterfaceFutureC16850n<I> interfaceFutureC16850n, InterfaceC16370a<? super I, ? extends O> interfaceC16370a, Executor executor) {
        C18595i.m90007g(interfaceC16370a);
        return m71018y(interfaceFutureC16850n, new a(interfaceC16370a), executor);
    }

    /* JADX INFO: renamed from: y */
    public static <I, O> InterfaceFutureC16850n<O> m71018y(InterfaceFutureC16850n<I> interfaceFutureC16850n, InterfaceC13225a<? super I, ? extends O> interfaceC13225a, Executor executor) {
        RunnableC13226b runnableC13226b = new RunnableC13226b(interfaceC13225a, interfaceFutureC16850n);
        interfaceFutureC16850n.mo245e(runnableC13226b, executor);
        return runnableC13226b;
    }

    /* JADX INFO: renamed from: z */
    public static <V> InterfaceFutureC16850n<Void> m71019z(final InterfaceFutureC16850n<V> interfaceFutureC16850n) {
        return C0064c.m261a(new C0064c.c() { // from class: e0.h
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C13238n.m70999f(interfaceFutureC16850n, aVar);
            }
        });
    }
}
