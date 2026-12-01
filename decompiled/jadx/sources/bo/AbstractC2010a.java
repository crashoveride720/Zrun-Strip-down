package bo;

import no.InterfaceC16571p;

/* JADX INFO: renamed from: bo.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2010a implements InterfaceC2018i.b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i.c<?> f9270a;

    public AbstractC2010a(InterfaceC2018i.c<?> cVar) {
        cVar.getClass();
        this.f9270a = cVar;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        return InterfaceC2018i.b.a.m8622c(this, cVar);
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: d */
    public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
        return (R) InterfaceC2018i.b.a.m8620a(this, r10, interfaceC16571p);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: f1 */
    public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
        return InterfaceC2018i.b.a.m8623d(this, interfaceC2018i);
    }

    @Override // bo.InterfaceC2018i.b
    public InterfaceC2018i.c<?> getKey() {
        return this.f9270a;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        return (E) InterfaceC2018i.b.a.m8621b(this, cVar);
    }
}
