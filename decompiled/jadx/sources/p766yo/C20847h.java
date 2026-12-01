package p766yo;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: yo.h */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C20847h {
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX INFO: renamed from: a */
    public static final <T> T m97846a(InterfaceC2018i interfaceC2018i, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) throws InterruptedException {
        AbstractC20864k1 abstractC20864k1M97779a;
        InterfaceC2018i interfaceC2018iM97855h;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC2015f interfaceC2015f = (InterfaceC2015f) interfaceC2018i.mo6504j(InterfaceC2015f.f9275h1);
        if (interfaceC2015f == null) {
            abstractC20864k1M97779a = C20821b3.f102026a.m97780b();
            interfaceC2018iM97855h = C20848h0.m97855h(C20906u1.f102128a, interfaceC2018i.mo6503f1(abstractC20864k1M97779a));
        } else {
            AbstractC20864k1 abstractC20864k1 = interfaceC2015f instanceof AbstractC20864k1 ? (AbstractC20864k1) interfaceC2015f : null;
            if (abstractC20864k1 == null) {
                abstractC20864k1M97779a = C20821b3.f102026a.m97779a();
            } else {
                AbstractC20864k1 abstractC20864k2 = abstractC20864k1.m97956N1() ? abstractC20864k1 : null;
                if (abstractC20864k2 == null) {
                    abstractC20864k1M97779a = C20821b3.f102026a.m97779a();
                } else {
                    abstractC20864k1M97779a = abstractC20864k2;
                }
            }
            interfaceC2018iM97855h = C20848h0.m97855h(C20906u1.f102128a, interfaceC2018i);
        }
        C20832e c20832e = new C20832e(interfaceC2018iM97855h, threadCurrentThread, abstractC20864k1M97779a);
        c20832e.m97755U0(EnumC20885p0.DEFAULT, c20832e, interfaceC16571p);
        return (T) c20832e.m97802V0();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m97847b(InterfaceC2018i interfaceC2018i, InterfaceC16571p interfaceC16571p, int i10, Object obj) throws InterruptedException {
        if ((i10 & 1) != 0) {
            interfaceC2018i = C2019j.f9277a;
        }
        return C20842g.m97840e(interfaceC2018i, interfaceC16571p);
    }
}
