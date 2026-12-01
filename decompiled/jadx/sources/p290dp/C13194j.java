package p290dp;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import java.util.concurrent.CancellationException;
import p739xn.C20221e0;
import p739xn.C20233o;
import p739xn.C20234p;
import p766yo.AbstractC20858j0;
import p766yo.AbstractC20864k1;
import p766yo.C20821b3;
import p766yo.C20823c0;
import p766yo.C20848h0;
import p766yo.C20851h3;
import p766yo.C20925z0;
import p766yo.InterfaceC20820b2;

/* JADX INFO: renamed from: dp.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13194j {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f74295a = new C13185e0("UNDEFINED");

    /* JADX INFO: renamed from: b */
    public static final C13185e0 f74296b = new C13185e0("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: b */
    public static final <T> void m70876b(InterfaceC2014e<? super T> interfaceC2014e, Object obj) {
        if (!(interfaceC2014e instanceof C13192i)) {
            interfaceC2014e.resumeWith(obj);
            return;
        }
        C13192i c13192i = (C13192i) interfaceC2014e;
        Object objM97785b = C20823c0.m97785b(obj);
        if (m70878d(c13192i.f74291d, c13192i.getContext())) {
            c13192i.f74293f = objM97785b;
            c13192i.f102023c = 1;
            m70877c(c13192i.f74291d, c13192i.getContext(), c13192i);
            return;
        }
        AbstractC20864k1 abstractC20864k1M97780b = C20821b3.f102026a.m97780b();
        if (abstractC20864k1M97780b.m97952J1()) {
            c13192i.f74293f = objM97785b;
            c13192i.f102023c = 1;
            abstractC20864k1M97780b.m97949F1(c13192i);
            return;
        }
        abstractC20864k1M97780b.m97951H1(true);
        try {
            InterfaceC20820b2 interfaceC20820b2 = (InterfaceC20820b2) c13192i.getContext().mo6504j(InterfaceC20820b2.f102024q1);
            if (interfaceC20820b2 == null || interfaceC20820b2.isActive()) {
                InterfaceC2014e<T> interfaceC2014e2 = c13192i.f74292e;
                Object obj2 = c13192i.f74294g;
                InterfaceC2018i context = interfaceC2014e2.getContext();
                Object objM70900f = C13199l0.m70900f(context, obj2);
                C20851h3<?> c20851h3M97857j = objM70900f != C13199l0.f74306a ? C20848h0.m97857j(interfaceC2014e2, context, objM70900f) : null;
                try {
                    c13192i.f74292e.resumeWith(obj);
                    C20221e0 c20221e0 = C20221e0.f100007a;
                    if (c20851h3M97857j == null || c20851h3M97857j.m97859W0()) {
                        C13199l0.m70898d(context, objM70900f);
                    }
                } catch (Throwable th2) {
                    if (c20851h3M97857j == null || c20851h3M97857j.m97859W0()) {
                        C13199l0.m70898d(context, objM70900f);
                    }
                    throw th2;
                }
            } else {
                CancellationException cancellationExceptionMo76747F = interfaceC20820b2.mo76747F();
                c13192i.mo97769b(objM97785b, cancellationExceptionMo76747F);
                C20233o.a aVar = C20233o.f100018b;
                c13192i.resumeWith(C20233o.m95611b(C20234p.m95620a(cancellationExceptionMo76747F)));
            }
            while (abstractC20864k1M97780b.m97955M1()) {
            }
        } catch (Throwable th3) {
            try {
                c13192i.m97772f(th3);
            } finally {
                abstractC20864k1M97780b.m97947C1(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m70877c(AbstractC20858j0 abstractC20858j0, InterfaceC2018i interfaceC2018i, Runnable runnable) {
        try {
            abstractC20858j0.mo70893w1(interfaceC2018i, runnable);
        } catch (Throwable th2) {
            throw new C20925z0(th2, abstractC20858j0, interfaceC2018i);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m70878d(AbstractC20858j0 abstractC20858j0, InterfaceC2018i interfaceC2018i) throws C20925z0 {
        try {
            return abstractC20858j0.mo70973y1(interfaceC2018i);
        } catch (Throwable th2) {
            throw new C20925z0(th2, abstractC20858j0, interfaceC2018i);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m70879e(C13192i<? super C20221e0> c13192i) {
        C20221e0 c20221e0 = C20221e0.f100007a;
        AbstractC20864k1 abstractC20864k1M97780b = C20821b3.f102026a.m97780b();
        if (abstractC20864k1M97780b.m97953K1()) {
            return false;
        }
        if (abstractC20864k1M97780b.m97952J1()) {
            c13192i.f74293f = c20221e0;
            c13192i.f102023c = 1;
            abstractC20864k1M97780b.m97949F1(c13192i);
            return true;
        }
        abstractC20864k1M97780b.m97951H1(true);
        try {
            c13192i.run();
            do {
            } while (abstractC20864k1M97780b.m97955M1());
        } catch (Throwable th2) {
            try {
                c13192i.m97772f(th2);
            } finally {
                abstractC20864k1M97780b.m97947C1(true);
            }
        }
        return false;
    }
}
