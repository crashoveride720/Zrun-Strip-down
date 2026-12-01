package p518og;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p416jg.C14886i;
import p416jg.C14892o;
import pg.AbstractC17459a;
import pg.C17460b;

/* JADX INFO: renamed from: og.h */
/* JADX INFO: loaded from: classes4.dex */
public final class C16844h extends AbstractC16846j {

    /* JADX INFO: renamed from: og.h$a */
    public static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a */
        public final Future<V> f87247a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC16843g<? super V> f87248b;

        public a(Future<V> future, InterfaceC16843g<? super V> interfaceC16843g) {
            this.f87247a = future;
            this.f87248b = interfaceC16843g;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM85405a;
            Future<V> future = this.f87247a;
            if ((future instanceof AbstractC17459a) && (thM85405a = C17460b.m85405a((AbstractC17459a) future)) != null) {
                this.f87248b.mo72458a(thM85405a);
                return;
            }
            try {
                this.f87248b.onSuccess(C16844h.m84193b(this.f87247a));
            } catch (ExecutionException e10) {
                this.f87248b.mo72458a(e10.getCause());
            } catch (Throwable th2) {
                this.f87248b.mo72458a(th2);
            }
        }

        public String toString() {
            return C14886i.m77270b(this).m77274c(this.f87248b).toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static <V> void m84192a(InterfaceFutureC16850n<V> interfaceFutureC16850n, InterfaceC16843g<? super V> interfaceC16843g, Executor executor) {
        C14892o.m77294l(interfaceC16843g);
        interfaceFutureC16850n.mo245e(new a(interfaceFutureC16850n, interfaceC16843g), executor);
    }

    /* JADX INFO: renamed from: b */
    public static <V> V m84193b(Future<V> future) throws ExecutionException {
        C14892o.m77301s(future.isDone(), "Future was expected to be done: %s", future);
        return (V) C16859w.m84219a(future);
    }

    /* JADX INFO: renamed from: c */
    public static <V> InterfaceFutureC16850n<V> m84194c(Throwable th2) {
        C14892o.m77294l(th2);
        return new C16847k(th2);
    }
}
