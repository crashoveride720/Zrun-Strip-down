package p293e0;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p002a1.C0064c;
import p483n.InterfaceC16370a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;

/* JADX INFO: renamed from: e0.d */
/* JADX INFO: loaded from: classes.dex */
public class C13228d<V> implements InterfaceFutureC16850n<V> {

    /* JADX INFO: renamed from: a */
    public final InterfaceFutureC16850n<V> f74361a;

    /* JADX INFO: renamed from: b */
    public C0064c.a<V> f74362b;

    /* JADX INFO: renamed from: e0.d$a */
    public class a implements C0064c.c<V> {
        public a() {
        }

        @Override // p002a1.C0064c.c
        /* JADX INFO: renamed from: a */
        public Object mo138a(C0064c.a<V> aVar) {
            C18595i.m90010j(C13228d.this.f74362b == null, "The result can only set once!");
            C13228d.this.f74362b = aVar;
            return "FutureChain[" + C13228d.this + "]";
        }
    }

    public C13228d() {
        this.f74361a = C0064c.m261a(new a());
    }

    /* JADX INFO: renamed from: a */
    public static <V> C13228d<V> m70989a(InterfaceFutureC16850n<V> interfaceFutureC16850n) {
        return interfaceFutureC16850n instanceof C13228d ? (C13228d) interfaceFutureC16850n : new C13228d<>(interfaceFutureC16850n);
    }

    /* JADX INFO: renamed from: b */
    public boolean m70990b(V v10) {
        C0064c.a<V> aVar = this.f74362b;
        if (aVar != null) {
            return aVar.m264c(v10);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public boolean m70991c(Throwable th2) {
        C0064c.a<V> aVar = this.f74362b;
        if (aVar != null) {
            return aVar.m267f(th2);
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f74361a.cancel(z10);
    }

    /* JADX INFO: renamed from: d */
    public final <T> C13228d<T> m70992d(InterfaceC16370a<? super V, T> interfaceC16370a, Executor executor) {
        return (C13228d) C13238n.m71017x(this, interfaceC16370a, executor);
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public void mo245e(Runnable runnable, Executor executor) {
        this.f74361a.mo245e(runnable, executor);
    }

    /* JADX INFO: renamed from: f */
    public final <T> C13228d<T> m70993f(InterfaceC13225a<? super V, T> interfaceC13225a, Executor executor) {
        return (C13228d) C13238n.m71018y(this, interfaceC13225a, executor);
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return this.f74361a.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f74361a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f74361a.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f74361a.get(j10, timeUnit);
    }

    public C13228d(InterfaceFutureC16850n<V> interfaceFutureC16850n) {
        this.f74361a = (InterfaceFutureC16850n) C18595i.m90007g(interfaceFutureC16850n);
    }
}
