package p290dp;

import bo.C2019j;
import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p766yo.InterfaceC20927z2;

/* JADX INFO: renamed from: dp.m0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C13201m0<T> implements InterfaceC20927z2<T> {

    /* JADX INFO: renamed from: a */
    public final T f74310a;

    /* JADX INFO: renamed from: b */
    public final ThreadLocal<T> f74311b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC2018i.c<?> f74312c;

    public C13201m0(T t10, ThreadLocal<T> threadLocal) {
        this.f74310a = t10;
        this.f74311b = threadLocal;
        this.f74312c = new C13203n0(threadLocal);
    }

    @Override // p766yo.InterfaceC20927z2
    /* JADX INFO: renamed from: P */
    public T mo70903P(InterfaceC2018i interfaceC2018i) {
        T t10 = this.f74311b.get();
        this.f74311b.set(this.f74310a);
        return t10;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        return C15526s.m79938b(getKey(), cVar) ? C2019j.f9277a : this;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: d */
    public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
        return (R) InterfaceC20927z2.a.m98079a(this, r10, interfaceC16571p);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: f1 */
    public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
        return InterfaceC20927z2.a.m98080b(this, interfaceC2018i);
    }

    @Override // bo.InterfaceC2018i.b
    public InterfaceC2018i.c<?> getKey() {
        return this.f74312c;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        if (C15526s.m79938b(getKey(), cVar)) {
            return this;
        }
        return null;
    }

    @Override // p766yo.InterfaceC20927z2
    /* JADX INFO: renamed from: m */
    public void mo70904m(InterfaceC2018i interfaceC2018i, T t10) {
        this.f74311b.set(t10);
    }

    public String toString() {
        return "ThreadLocal(value=" + this.f74310a + ", threadLocal = " + this.f74311b + ')';
    }
}
