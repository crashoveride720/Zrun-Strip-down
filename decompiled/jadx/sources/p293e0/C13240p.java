package p293e0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p002a1.C0064c;
import p270d0.C12936a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;

/* JADX INFO: renamed from: e0.p */
/* JADX INFO: loaded from: classes.dex */
public class C13240p<V> implements InterfaceFutureC16850n<List<V>> {

    /* JADX INFO: renamed from: a */
    public List<? extends InterfaceFutureC16850n<? extends V>> f74394a;

    /* JADX INFO: renamed from: b */
    public List<V> f74395b;

    /* JADX INFO: renamed from: c */
    public final boolean f74396c;

    /* JADX INFO: renamed from: d */
    public final AtomicInteger f74397d;

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n<List<V>> f74398e = C0064c.m261a(new a());

    /* JADX INFO: renamed from: f */
    public C0064c.a<List<V>> f74399f;

    /* JADX INFO: renamed from: e0.p$a */
    public class a implements C0064c.c<List<V>> {
        public a() {
        }

        @Override // p002a1.C0064c.c
        /* JADX INFO: renamed from: a */
        public Object mo138a(C0064c.a<List<V>> aVar) {
            C18595i.m90010j(C13240p.this.f74399f == null, "The result can only set once!");
            C13240p.this.f74399f = aVar;
            return "ListFuture[" + this + "]";
        }
    }

    /* JADX INFO: renamed from: e0.p$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C13240p c13240p = C13240p.this;
            c13240p.f74395b = null;
            c13240p.f74394a = null;
        }
    }

    /* JADX INFO: renamed from: e0.p$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f74402a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceFutureC16850n f74403b;

        public c(int i10, InterfaceFutureC16850n interfaceFutureC16850n) {
            this.f74402a = i10;
            this.f74403b = interfaceFutureC16850n;
        }

        @Override // java.lang.Runnable
        public void run() {
            C13240p.this.m71026f(this.f74402a, this.f74403b);
        }
    }

    public C13240p(List<? extends InterfaceFutureC16850n<? extends V>> list, boolean z10, Executor executor) {
        this.f74394a = (List) C18595i.m90007g(list);
        this.f74395b = new ArrayList(list.size());
        this.f74396c = z10;
        this.f74397d = new AtomicInteger(list.size());
        m71025d(executor);
    }

    /* JADX INFO: renamed from: a */
    public final void m71022a() throws InterruptedException {
        List<? extends InterfaceFutureC16850n<? extends V>> list = this.f74394a;
        if (list == null || isDone()) {
            return;
        }
        for (InterfaceFutureC16850n<? extends V> interfaceFutureC16850n : list) {
            while (!interfaceFutureC16850n.isDone()) {
                try {
                    interfaceFutureC16850n.get();
                } catch (Error e10) {
                    throw e10;
                } catch (InterruptedException e11) {
                    throw e11;
                } catch (Throwable unused) {
                    if (this.f74396c) {
                        return;
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<V> get() throws ExecutionException, InterruptedException {
        m71022a();
        return this.f74398e.get();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<V> get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f74398e.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        List<? extends InterfaceFutureC16850n<? extends V>> list = this.f74394a;
        if (list != null) {
            Iterator<? extends InterfaceFutureC16850n<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z10);
            }
        }
        return this.f74398e.cancel(z10);
    }

    /* JADX INFO: renamed from: d */
    public final void m71025d(Executor executor) {
        mo245e(new b(), C12936a.m69824a());
        if (this.f74394a.isEmpty()) {
            this.f74399f.m264c(new ArrayList(this.f74395b));
            return;
        }
        for (int i10 = 0; i10 < this.f74394a.size(); i10++) {
            this.f74395b.add(null);
        }
        List<? extends InterfaceFutureC16850n<? extends V>> list = this.f74394a;
        for (int i11 = 0; i11 < list.size(); i11++) {
            InterfaceFutureC16850n<? extends V> interfaceFutureC16850n = list.get(i11);
            interfaceFutureC16850n.mo245e(new c(i11, interfaceFutureC16850n), executor);
        }
    }

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public void mo245e(Runnable runnable, Executor executor) {
        this.f74398e.mo245e(runnable, executor);
    }

    /* JADX INFO: renamed from: f */
    public void m71026f(int i10, Future<? extends V> future) {
        C0064c.a<List<V>> aVar;
        ArrayList arrayList;
        List<V> list = this.f74395b;
        if (isDone() || list == null) {
            C18595i.m90010j(this.f74396c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            C18595i.m90010j(future.isDone(), "Tried to set value from future which is not done");
                            list.set(i10, (V) C13238n.m71006m(future));
                            int iDecrementAndGet = this.f74397d.decrementAndGet();
                            C18595i.m90010j(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet == 0) {
                                List<V> list2 = this.f74395b;
                                if (list2 != null) {
                                    this.f74399f.m264c(new ArrayList(list2));
                                } else {
                                    C18595i.m90009i(isDone());
                                }
                            }
                        } catch (ExecutionException e10) {
                            if (this.f74396c) {
                                this.f74399f.m267f(e10.getCause());
                            }
                            int iDecrementAndGet2 = this.f74397d.decrementAndGet();
                            C18595i.m90010j(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                            if (iDecrementAndGet2 == 0) {
                                List<V> list3 = this.f74395b;
                                if (list3 != null) {
                                    aVar = this.f74399f;
                                    arrayList = new ArrayList(list3);
                                    aVar.m264c(arrayList);
                                    return;
                                }
                                C18595i.m90009i(isDone());
                            }
                        }
                    } catch (CancellationException unused) {
                        if (this.f74396c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.f74397d.decrementAndGet();
                        C18595i.m90010j(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List<V> list4 = this.f74395b;
                            if (list4 != null) {
                                aVar = this.f74399f;
                                arrayList = new ArrayList(list4);
                                aVar.m264c(arrayList);
                                return;
                            }
                            C18595i.m90009i(isDone());
                        }
                    }
                } catch (Error e11) {
                    this.f74399f.m267f(e11);
                    int iDecrementAndGet4 = this.f74397d.decrementAndGet();
                    C18595i.m90010j(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List<V> list5 = this.f74395b;
                        if (list5 != null) {
                            aVar = this.f74399f;
                            arrayList = new ArrayList(list5);
                            aVar.m264c(arrayList);
                            return;
                        }
                        C18595i.m90009i(isDone());
                    }
                }
            } catch (RuntimeException e12) {
                if (this.f74396c) {
                    this.f74399f.m267f(e12);
                }
                int iDecrementAndGet5 = this.f74397d.decrementAndGet();
                C18595i.m90010j(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list6 = this.f74395b;
                    if (list6 != null) {
                        aVar = this.f74399f;
                        arrayList = new ArrayList(list6);
                        aVar.m264c(arrayList);
                        return;
                    }
                    C18595i.m90009i(isDone());
                }
            }
        } catch (Throwable th2) {
            int iDecrementAndGet6 = this.f74397d.decrementAndGet();
            C18595i.m90010j(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.f74395b;
                if (list7 != null) {
                    this.f74399f.m264c(new ArrayList(list7));
                } else {
                    C18595i.m90009i(isDone());
                }
            }
            throw th2;
        }
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f74398e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f74398e.isDone();
    }
}
