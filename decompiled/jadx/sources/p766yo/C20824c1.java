package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import p290dp.C13192i;
import p290dp.C13194j;
import p290dp.C13199l0;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;

/* JADX INFO: renamed from: yo.c1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20824c1 {
    /* JADX INFO: renamed from: a */
    public static final <T> void m97787a(AbstractC20819b1<? super T> abstractC20819b1, int i10) {
        InterfaceC2014e<? super T> interfaceC2014eMo70865c = abstractC20819b1.mo70865c();
        boolean z10 = i10 == 4;
        if (z10 || !(interfaceC2014eMo70865c instanceof C13192i) || m97788b(i10) != m97788b(abstractC20819b1.f102023c)) {
            m97790d(abstractC20819b1, interfaceC2014eMo70865c, z10);
            return;
        }
        C13192i c13192i = (C13192i) interfaceC2014eMo70865c;
        AbstractC20858j0 abstractC20858j0 = c13192i.f74291d;
        InterfaceC2018i context = c13192i.getContext();
        if (C13194j.m70878d(abstractC20858j0, context)) {
            C13194j.m70877c(abstractC20858j0, context, abstractC20819b1);
        } else {
            m97791e(abstractC20819b1);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m97788b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m97789c(int i10) {
        return i10 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> void m97790d(AbstractC20819b1<? super T> abstractC20819b1, InterfaceC2014e<? super T> interfaceC2014e, boolean z10) {
        Object objMo97771e;
        Object objMo70866j = abstractC20819b1.mo70866j();
        Throwable thMo97770d = abstractC20819b1.mo97770d(objMo70866j);
        if (thMo97770d != null) {
            C20233o.a aVar = C20233o.f100018b;
            objMo97771e = C20234p.m95620a(thMo97770d);
        } else {
            C20233o.a aVar2 = C20233o.f100018b;
            objMo97771e = abstractC20819b1.mo97771e(objMo70866j);
        }
        Object objM95611b = C20233o.m95611b(objMo97771e);
        if (!z10) {
            interfaceC2014e.resumeWith(objM95611b);
            return;
        }
        interfaceC2014e.getClass();
        C13192i c13192i = (C13192i) interfaceC2014e;
        InterfaceC2014e<T> interfaceC2014e2 = c13192i.f74292e;
        Object obj = c13192i.f74294g;
        InterfaceC2018i context = interfaceC2014e2.getContext();
        Object objM70900f = C13199l0.m70900f(context, obj);
        C20851h3<?> c20851h3M97857j = objM70900f != C13199l0.f74306a ? C20848h0.m97857j(interfaceC2014e2, context, objM70900f) : null;
        try {
            c13192i.f74292e.resumeWith(objM95611b);
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            if (c20851h3M97857j == null || c20851h3M97857j.m97859W0()) {
                C13199l0.m70898d(context, objM70900f);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m97791e(AbstractC20819b1<?> abstractC20819b1) {
        AbstractC20864k1 abstractC20864k1M97780b = C20821b3.f102026a.m97780b();
        if (abstractC20864k1M97780b.m97952J1()) {
            abstractC20864k1M97780b.m97949F1(abstractC20819b1);
            return;
        }
        abstractC20864k1M97780b.m97951H1(true);
        try {
            m97790d(abstractC20819b1, abstractC20819b1.mo70865c(), true);
            do {
            } while (abstractC20864k1M97780b.m97955M1());
        } catch (Throwable th2) {
            try {
                abstractC20819b1.m97772f(th2);
            } finally {
                abstractC20864k1M97780b.m97947C1(true);
            }
        }
    }
}
