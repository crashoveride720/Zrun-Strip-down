package p766yo;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import co.C2524c;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16571p;
import p290dp.C13177a0;
import p290dp.C13199l0;
import p314eo.C13437h;
import p315ep.C13443a;
import p315ep.C13444b;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.i */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class C20852i {
    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC20905u0<T> m97862a(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, EnumC20885p0 enumC20885p0, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p) {
        InterfaceC2018i interfaceC2018iM97855h = C20848h0.m97855h(interfaceC20877n0, interfaceC2018i);
        C20909v0 c20865k2 = enumC20885p0.m98033c() ? new C20865k2(interfaceC2018iM97855h, interfaceC16571p) : new C20909v0(interfaceC2018iM97855h, true);
        ((AbstractC20812a) c20865k2).m97755U0(enumC20885p0, c20865k2, interfaceC16571p);
        return (InterfaceC20905u0<T>) c20865k2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC20905u0 m97863b(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, EnumC20885p0 enumC20885p0, InterfaceC16571p interfaceC16571p, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC2018i = C2019j.f9277a;
        }
        if ((i10 & 2) != 0) {
            enumC20885p0 = EnumC20885p0.DEFAULT;
        }
        return C20842g.m97836a(interfaceC20877n0, interfaceC2018i, enumC20885p0, interfaceC16571p);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20820b2 m97864c(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, EnumC20885p0 enumC20885p0, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        InterfaceC2018i interfaceC2018iM97855h = C20848h0.m97855h(interfaceC20877n0, interfaceC2018i);
        AbstractC20812a c20870l2 = enumC20885p0.m98033c() ? new C20870l2(interfaceC2018iM97855h, interfaceC16571p) : new C20911v2(interfaceC2018iM97855h, true);
        c20870l2.m97755U0(enumC20885p0, c20870l2, interfaceC16571p);
        return c20870l2;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceC20820b2 m97865d(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, EnumC20885p0 enumC20885p0, InterfaceC16571p interfaceC16571p, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC2018i = C2019j.f9277a;
        }
        if ((i10 & 2) != 0) {
            enumC20885p0 = EnumC20885p0.DEFAULT;
        }
        return C20842g.m97838c(interfaceC20877n0, interfaceC2018i, enumC20885p0, interfaceC16571p);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Object m97866e(InterfaceC2018i interfaceC2018i, InterfaceC16571p<? super InterfaceC20877n0, ? super InterfaceC2014e<? super T>, ? extends Object> interfaceC16571p, InterfaceC2014e<? super T> interfaceC2014e) {
        Object objM97765W0;
        InterfaceC2018i context = interfaceC2014e.getContext();
        InterfaceC2018i interfaceC2018iM97854g = C20848h0.m97854g(context, interfaceC2018i);
        C20835e2.m97812f(interfaceC2018iM97854g);
        if (interfaceC2018iM97854g == context) {
            C13177a0 c13177a0 = new C13177a0(interfaceC2018iM97854g, interfaceC2014e);
            objM97765W0 = C13444b.m71981d(c13177a0, c13177a0, interfaceC16571p);
        } else {
            InterfaceC2015f.b bVar = InterfaceC2015f.f9275h1;
            if (C15526s.m79938b(interfaceC2018iM97854g.mo6504j(bVar), context.mo6504j(bVar))) {
                C20851h3 c20851h3 = new C20851h3(interfaceC2018iM97854g, interfaceC2014e);
                InterfaceC2018i context2 = c20851h3.getContext();
                Object objM70900f = C13199l0.m70900f(context2, null);
                try {
                    Object objM71981d = C13444b.m71981d(c20851h3, c20851h3, interfaceC16571p);
                    C13199l0.m70898d(context2, objM70900f);
                    objM97765W0 = objM71981d;
                } catch (Throwable th2) {
                    C13199l0.m70898d(context2, objM70900f);
                    throw th2;
                }
            } else {
                C20814a1 c20814a1 = new C20814a1(interfaceC2018iM97854g, interfaceC2014e);
                C13443a.m71977c(interfaceC16571p, c20814a1, c20814a1);
                objM97765W0 = c20814a1.m97765W0();
            }
        }
        if (objM97765W0 == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97765W0;
    }
}
