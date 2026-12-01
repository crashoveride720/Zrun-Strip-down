package p267cp;

import bo.InterfaceC2018i;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: cp.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C12893m implements InterfaceC2018i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2018i f73132a;

    /* JADX INFO: renamed from: b */
    public final Throwable f73133b;

    public C12893m(Throwable th2, InterfaceC2018i interfaceC2018i) {
        this.f73132a = interfaceC2018i;
        this.f73133b = th2;
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        return this.f73132a.mo6501c(cVar);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: d */
    public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
        return (R) this.f73132a.mo6502d(r10, interfaceC16571p);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: f1 */
    public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
        return this.f73132a.mo6503f1(interfaceC2018i);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        return (E) this.f73132a.mo6504j(cVar);
    }
}
