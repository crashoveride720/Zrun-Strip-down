package p518og;

import java.util.concurrent.Executor;
import p416jg.C14892o;

/* JADX INFO: renamed from: og.f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16842f<V> extends AbstractFutureC16841e<V> implements InterfaceFutureC16850n<V> {

    /* JADX INFO: renamed from: og.f$a */
    public static abstract class a<V> extends AbstractC16842f<V> {

        /* JADX INFO: renamed from: a */
        public final InterfaceFutureC16850n<V> f87246a;

        public a(InterfaceFutureC16850n<V> interfaceFutureC16850n) {
            this.f87246a = (InterfaceFutureC16850n) C14892o.m77294l(interfaceFutureC16850n);
        }

        @Override // p518og.AbstractFutureC16841e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public final InterfaceFutureC16850n<V> mo84190b() {
            return this.f87246a;
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract InterfaceFutureC16850n<? extends V> mo79274a();

    @Override // p518og.InterfaceFutureC16850n
    /* JADX INFO: renamed from: e */
    public void mo245e(Runnable runnable, Executor executor) {
        mo79274a().mo245e(runnable, executor);
    }
}
