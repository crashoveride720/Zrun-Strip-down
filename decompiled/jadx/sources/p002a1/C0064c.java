package p002a1;

import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: a1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C0064c {

    /* JADX INFO: renamed from: a1.c$a */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public Object f183a;

        /* JADX INFO: renamed from: b */
        public d<T> f184b;

        /* JADX INFO: renamed from: c */
        public C0065d<Void> f185c = C0065d.m271s();

        /* JADX INFO: renamed from: d */
        public boolean f186d;

        /* JADX INFO: renamed from: a */
        public void m262a(Runnable runnable, Executor executor) {
            C0065d<Void> c0065d = this.f185c;
            if (c0065d != null) {
                c0065d.mo245e(runnable, executor);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m263b() {
            this.f183a = null;
            this.f184b = null;
            this.f185c.mo250p(null);
        }

        /* JADX INFO: renamed from: c */
        public boolean m264c(T t10) {
            this.f186d = true;
            d<T> dVar = this.f184b;
            boolean z10 = dVar != null && dVar.m269b(t10);
            if (z10) {
                m266e();
            }
            return z10;
        }

        /* JADX INFO: renamed from: d */
        public boolean m265d() {
            this.f186d = true;
            d<T> dVar = this.f184b;
            boolean z10 = dVar != null && dVar.m268a(true);
            if (z10) {
                m266e();
            }
            return z10;
        }

        /* JADX INFO: renamed from: e */
        public final void m266e() {
            this.f183a = null;
            this.f184b = null;
            this.f185c = null;
        }

        /* JADX INFO: renamed from: f */
        public boolean m267f(Throwable th2) {
            this.f186d = true;
            d<T> dVar = this.f184b;
            boolean z10 = dVar != null && dVar.m270c(th2);
            if (z10) {
                m266e();
            }
            return z10;
        }

        public void finalize() {
            C0065d<Void> c0065d;
            d<T> dVar = this.f184b;
            if (dVar != null && !dVar.isDone()) {
                dVar.m270c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f183a));
            }
            if (this.f186d || (c0065d = this.f185c) == null) {
                return;
            }
            c0065d.mo250p(null);
        }
    }

    /* JADX INFO: renamed from: a1.c$b */
    public static final class b extends Throwable {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: a1.c$c */
    public interface c<T> {
        /* JADX INFO: renamed from: a */
        Object mo138a(a<T> aVar) throws Exception;
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceFutureC16850n<T> m261a(c<T> cVar) {
        a<T> aVar = new a<>();
        d<T> dVar = new d<>(aVar);
        aVar.f184b = dVar;
        aVar.f183a = cVar.getClass();
        try {
            Object objMo138a = cVar.mo138a(aVar);
            if (objMo138a == null) {
                return dVar;
            }
            aVar.f183a = objMo138a;
            return dVar;
        } catch (Exception e10) {
            dVar.m270c(e10);
            return dVar;
        }
    }

    /* JADX INFO: renamed from: a1.c$d */
    public static final class d<T> implements InterfaceFutureC16850n<T> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<a<T>> f187a;

        /* JADX INFO: renamed from: b */
        public final AbstractC0062a<T> f188b = new a();

        /* JADX INFO: renamed from: a1.c$d$a */
        public class a extends AbstractC0062a<T> {
            public a() {
            }

            @Override // p002a1.AbstractC0062a
            /* JADX INFO: renamed from: m */
            public String mo248m() {
                a<T> aVar = d.this.f187a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f183a + "]";
            }
        }

        public d(a<T> aVar) {
            this.f187a = new WeakReference<>(aVar);
        }

        /* JADX INFO: renamed from: a */
        public boolean m268a(boolean z10) {
            return this.f188b.cancel(z10);
        }

        /* JADX INFO: renamed from: b */
        public boolean m269b(T t10) {
            return this.f188b.mo250p(t10);
        }

        /* JADX INFO: renamed from: c */
        public boolean m270c(Throwable th2) {
            return this.f188b.mo251q(th2);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a<T> aVar = this.f187a.get();
            boolean zCancel = this.f188b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.m263b();
            }
            return zCancel;
        }

        @Override // p518og.InterfaceFutureC16850n
        /* JADX INFO: renamed from: e */
        public void mo245e(Runnable runnable, Executor executor) {
            this.f188b.mo245e(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public T get() throws ExecutionException, InterruptedException {
            return this.f188b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f188b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f188b.isDone();
        }

        public String toString() {
            return this.f188b.toString();
        }

        @Override // java.util.concurrent.Future
        public T get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.f188b.get(j10, timeUnit);
        }
    }
}
