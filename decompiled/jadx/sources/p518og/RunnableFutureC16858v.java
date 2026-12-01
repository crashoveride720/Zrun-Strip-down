package p518og;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import p416jg.C14892o;

/* JADX INFO: renamed from: og.v */
/* JADX INFO: loaded from: classes4.dex */
public class RunnableFutureC16858v<V> extends AbstractC16840d.a<V> implements RunnableFuture<V> {

    /* JADX INFO: renamed from: h */
    public volatile AbstractRunnableC16848l<?> f87259h;

    /* JADX INFO: renamed from: og.v$a */
    public final class a extends AbstractRunnableC16848l<V> {

        /* JADX INFO: renamed from: c */
        public final Callable<V> f87260c;

        public a(Callable<V> callable) {
            this.f87260c = (Callable) C14892o.m77294l(callable);
        }

        @Override // p518og.AbstractRunnableC16848l
        /* JADX INFO: renamed from: a */
        public void mo84195a(Throwable th2) {
            RunnableFutureC16858v.this.mo84162A(th2);
        }

        @Override // p518og.AbstractRunnableC16848l
        /* JADX INFO: renamed from: b */
        public void mo84196b(V v10) {
            RunnableFutureC16858v.this.mo84176z(v10);
        }

        @Override // p518og.AbstractRunnableC16848l
        /* JADX INFO: renamed from: d */
        public final boolean mo84198d() {
            return RunnableFutureC16858v.this.isDone();
        }

        @Override // p518og.AbstractRunnableC16848l
        /* JADX INFO: renamed from: e */
        public V mo84199e() throws Exception {
            return this.f87260c.call();
        }

        @Override // p518og.AbstractRunnableC16848l
        /* JADX INFO: renamed from: f */
        public String mo84200f() {
            return this.f87260c.toString();
        }
    }

    public RunnableFutureC16858v(Callable<V> callable) {
        this.f87259h = new a(callable);
    }

    /* JADX INFO: renamed from: C */
    public static <V> RunnableFutureC16858v<V> m84217C(Runnable runnable, V v10) {
        return new RunnableFutureC16858v<>(Executors.callable(runnable, v10));
    }

    /* JADX INFO: renamed from: D */
    public static <V> RunnableFutureC16858v<V> m84218D(Callable<V> callable) {
        return new RunnableFutureC16858v<>(callable);
    }

    @Override // p518og.AbstractC16837a
    /* JADX INFO: renamed from: l */
    public void mo84167l() {
        AbstractRunnableC16848l<?> abstractRunnableC16848l;
        super.mo84167l();
        if (m84163B() && (abstractRunnableC16848l = this.f87259h) != null) {
            abstractRunnableC16848l.m84197c();
        }
        this.f87259h = null;
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        AbstractRunnableC16848l<?> abstractRunnableC16848l = this.f87259h;
        if (abstractRunnableC16848l != null) {
            abstractRunnableC16848l.run();
        }
        this.f87259h = null;
    }

    @Override // p518og.AbstractC16837a
    /* JADX INFO: renamed from: w */
    public String mo84173w() {
        AbstractRunnableC16848l<?> abstractRunnableC16848l = this.f87259h;
        if (abstractRunnableC16848l == null) {
            return super.mo84173w();
        }
        return "task=[" + abstractRunnableC16848l + "]";
    }
}
