package p022b0;

import java.util.Set;

/* JADX INFO: renamed from: b0.i2 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1378i2 extends InterfaceC1420t0 {
    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: a */
    default Set<InterfaceC1420t0.a<?>> mo7347a() {
        return mo7186q().mo7347a();
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: b */
    default void mo7348b(String str, InterfaceC1420t0.b bVar) {
        mo7186q().mo7348b(str, bVar);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: d */
    default InterfaceC1420t0.c mo7349d(InterfaceC1420t0.a<?> aVar) {
        return mo7186q().mo7349d(aVar);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: e */
    default boolean mo7350e(InterfaceC1420t0.a<?> aVar) {
        return mo7186q().mo7350e(aVar);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: f */
    default <ValueT> ValueT mo7351f(InterfaceC1420t0.a<ValueT> aVar) {
        return (ValueT) mo7186q().mo7351f(aVar);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: g */
    default <ValueT> ValueT mo7352g(InterfaceC1420t0.a<ValueT> aVar, InterfaceC1420t0.c cVar) {
        return (ValueT) mo7186q().mo7352g(aVar, cVar);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: h */
    default <ValueT> ValueT mo7353h(InterfaceC1420t0.a<ValueT> aVar, ValueT valuet) {
        return (ValueT) mo7186q().mo7353h(aVar, valuet);
    }

    @Override // p022b0.InterfaceC1420t0
    /* JADX INFO: renamed from: i */
    default Set<InterfaceC1420t0.c> mo7354i(InterfaceC1420t0.a<?> aVar) {
        return mo7186q().mo7354i(aVar);
    }

    /* JADX INFO: renamed from: q */
    InterfaceC1420t0 mo7186q();
}
