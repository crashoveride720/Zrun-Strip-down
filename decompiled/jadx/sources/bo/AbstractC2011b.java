package bo;

import bo.InterfaceC2018i.b;
import no.InterfaceC16567l;

/* JADX INFO: renamed from: bo.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC2011b<B extends InterfaceC2018i.b, E extends B> implements InterfaceC2018i.c<E> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16567l<InterfaceC2018i.b, E> f9271a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC2018i.c<?> f9272b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [bo.i$c<?>] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, no.l<? super bo.i$b, ? extends E extends B>, no.l<bo.i$b, E extends B>] */
    public AbstractC2011b(InterfaceC2018i.c<B> cVar, InterfaceC16567l<? super InterfaceC2018i.b, ? extends E> interfaceC16567l) {
        cVar.getClass();
        interfaceC16567l.getClass();
        this.f9271a = interfaceC16567l;
        this.f9272b = cVar instanceof AbstractC2011b ? (InterfaceC2018i.c<B>) ((AbstractC2011b) cVar).f9272b : cVar;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8607a(InterfaceC2018i.c<?> cVar) {
        cVar.getClass();
        return cVar == this || this.f9272b == cVar;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lbo/i$b;)TE; */
    /* JADX INFO: renamed from: b */
    public final InterfaceC2018i.b m8608b(InterfaceC2018i.b bVar) {
        bVar.getClass();
        return (InterfaceC2018i.b) this.f9271a.invoke(bVar);
    }
}
