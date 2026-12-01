package p346g5;

import bo.InterfaceC2018i;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: g5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C13851a implements InterfaceC2018i.b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC2018i.c<C13851a> f77030a;

    /* JADX INFO: renamed from: b */
    public final C13866p f77031b;

    public C13851a(InterfaceC2018i.c<C13851a> cVar, C13866p c13866p) {
        cVar.getClass();
        c13866p.getClass();
        this.f77030a = cVar;
        this.f77031b = c13866p;
    }

    /* JADX INFO: renamed from: a */
    public final C13866p m73544a() {
        return this.f77031b;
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
    public InterfaceC2018i.c<C13851a> getKey() {
        return this.f77030a;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        return (E) InterfaceC2018i.b.a.m8621b(this, cVar);
    }
}
