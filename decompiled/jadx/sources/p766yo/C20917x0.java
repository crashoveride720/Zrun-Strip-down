package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import p314eo.C13437h;
import p508o6.C16666h;
import p713wo.C19779a;
import p713wo.C19781c;
import p713wo.EnumC19782d;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.x0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20917x0 {
    /* JADX INFO: renamed from: a */
    public static final Object m98062a(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        if (j10 <= 0) {
            return C20221e0.f100007a;
        }
        C20876n c20876n = new C20876n(C2523b.m10686c(interfaceC2014e), 1);
        c20876n.m97993G();
        if (j10 < Long.MAX_VALUE) {
            m98064c(c20876n.getContext()).mo70892p0(j10, c20876n);
        }
        Object objM97990A = c20876n.m97990A();
        if (objM97990A == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM97990A == C2524c.m10689f() ? objM97990A : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m98063b(long j10, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM98062a = m98062a(m98065d(j10), interfaceC2014e);
        return objM98062a == C2524c.m10689f() ? objM98062a : C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20913w0 m98064c(InterfaceC2018i interfaceC2018i) {
        InterfaceC2018i.b bVarMo6504j = interfaceC2018i.mo6504j(InterfaceC2015f.f9275h1);
        InterfaceC20913w0 interfaceC20913w0 = bVarMo6504j instanceof InterfaceC20913w0 ? (InterfaceC20913w0) bVarMo6504j : null;
        return interfaceC20913w0 == null ? C20901t0.m98050a() : interfaceC20913w0;
    }

    /* JADX INFO: renamed from: d */
    public static final long m98065d(long j10) {
        boolean zM94332F = C19779a.m94332F(j10);
        if (zM94332F) {
            return C19779a.m94350r(C19779a.m94333G(j10, C19781c.m94384t(999999L, EnumC19782d.NANOSECONDS)));
        }
        if (!zM94332F) {
            return 0L;
        }
        C16666h.m83504a();
        return 0L;
    }
}
