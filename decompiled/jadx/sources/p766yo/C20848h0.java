package p766yo;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15510j0;
import no.InterfaceC16571p;
import p314eo.InterfaceC13434e;

/* JADX INFO: renamed from: yo.h0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20848h0 {
    /* JADX WARN: Type inference failed for: r3v3, types: [T, bo.i] */
    /* JADX INFO: renamed from: a */
    public static InterfaceC2018i m97848a(C15510j0 c15510j0, boolean z10, InterfaceC2018i interfaceC2018i, InterfaceC2018i.b bVar) {
        if (!(bVar instanceof InterfaceC20828d0)) {
            return interfaceC2018i.mo6503f1(bVar);
        }
        InterfaceC2018i.b bVarMo6504j = ((InterfaceC2018i) c15510j0.f83335a).mo6504j(bVar.getKey());
        if (bVarMo6504j == null) {
            return interfaceC2018i.mo6503f1(z10 ? ((InterfaceC20828d0) bVar).m97798a0() : (InterfaceC20828d0) bVar);
        }
        c15510j0.f83335a = ((InterfaceC2018i) c15510j0.f83335a).mo6501c(bVar.getKey());
        return interfaceC2018i.mo6503f1(((InterfaceC20828d0) bVar).m97797W(bVarMo6504j));
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC2018i m97849b(InterfaceC2018i interfaceC2018i, InterfaceC2018i.b bVar) {
        return bVar instanceof InterfaceC20828d0 ? interfaceC2018i.mo6503f1(((InterfaceC20828d0) bVar).m97798a0()) : interfaceC2018i.mo6503f1(bVar);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m97850c(boolean z10, InterfaceC2018i.b bVar) {
        return z10 || (bVar instanceof InterfaceC20828d0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, java.lang.Object] */
    /* JADX INFO: renamed from: d */
    public static final InterfaceC2018i m97851d(InterfaceC2018i interfaceC2018i, InterfaceC2018i interfaceC2018i2, final boolean z10) {
        boolean zM97853f = m97853f(interfaceC2018i);
        boolean zM97853f2 = m97853f(interfaceC2018i2);
        if (!zM97853f && !zM97853f2) {
            return interfaceC2018i.mo6503f1(interfaceC2018i2);
        }
        final C15510j0 c15510j0 = new C15510j0();
        c15510j0.f83335a = interfaceC2018i2;
        C2019j c2019j = C2019j.f9277a;
        InterfaceC2018i interfaceC2018i3 = (InterfaceC2018i) interfaceC2018i.mo6502d(c2019j, new InterfaceC16571p() { // from class: yo.f0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return C20848h0.m97848a(c15510j0, z10, (InterfaceC2018i) obj, (InterfaceC2018i.b) obj2);
            }
        });
        if (zM97853f2) {
            c15510j0.f83335a = ((InterfaceC2018i) c15510j0.f83335a).mo6502d(c2019j, new InterfaceC16571p() { // from class: yo.g0
                @Override // no.InterfaceC16571p
                public final Object invoke(Object obj, Object obj2) {
                    return C20848h0.m97849b((InterfaceC2018i) obj, (InterfaceC2018i.b) obj2);
                }
            });
        }
        return interfaceC2018i3.mo6503f1((InterfaceC2018i) c15510j0.f83335a);
    }

    /* JADX INFO: renamed from: e */
    public static final String m97852e(InterfaceC2018i interfaceC2018i) {
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m97853f(InterfaceC2018i interfaceC2018i) {
        return ((Boolean) interfaceC2018i.mo6502d(Boolean.FALSE, new InterfaceC16571p() { // from class: yo.e0
            @Override // no.InterfaceC16571p
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(C20848h0.m97850c(((Boolean) obj).booleanValue(), (InterfaceC2018i.b) obj2));
            }
        })).booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC2018i m97854g(InterfaceC2018i interfaceC2018i, InterfaceC2018i interfaceC2018i2) {
        return !m97853f(interfaceC2018i2) ? interfaceC2018i.mo6503f1(interfaceC2018i2) : m97851d(interfaceC2018i, interfaceC2018i2, false);
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC2018i m97855h(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i) {
        InterfaceC2018i interfaceC2018iM97851d = m97851d(interfaceC20877n0.mo5312Z(), interfaceC2018i, true);
        return (interfaceC2018iM97851d == C20834e1.m97803a() || interfaceC2018iM97851d.mo6504j(InterfaceC2015f.f9275h1) != null) ? interfaceC2018iM97851d : interfaceC2018iM97851d.mo6503f1(C20834e1.m97803a());
    }

    /* JADX INFO: renamed from: i */
    public static final C20851h3<?> m97856i(InterfaceC13434e interfaceC13434e) {
        while (!(interfaceC13434e instanceof C20814a1) && (interfaceC13434e = interfaceC13434e.getCallerFrame()) != null) {
            if (interfaceC13434e instanceof C20851h3) {
                return (C20851h3) interfaceC13434e;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final C20851h3<?> m97857j(InterfaceC2014e<?> interfaceC2014e, InterfaceC2018i interfaceC2018i, Object obj) {
        if (!(interfaceC2014e instanceof InterfaceC13434e) || interfaceC2018i.mo6504j(C20856i3.f102067a) == null) {
            return null;
        }
        C20851h3<?> c20851h3M97856i = m97856i((InterfaceC13434e) interfaceC2014e);
        if (c20851h3M97856i != null) {
            c20851h3M97856i.m97861Y0(interfaceC2018i, obj);
        }
        return c20851h3M97856i;
    }
}
