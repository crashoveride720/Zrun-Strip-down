package p290dp;

import bo.InterfaceC2018i;
import no.InterfaceC16571p;
import p766yo.InterfaceC20927z2;

/* JADX INFO: renamed from: dp.l0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C13199l0 {

    /* JADX INFO: renamed from: a */
    public static final C13185e0 f74306a = new C13185e0("NO_THREAD_ELEMENTS");

    /* JADX INFO: renamed from: b */
    public static final InterfaceC16571p<Object, InterfaceC2018i.b, Object> f74307b = new InterfaceC16571p() { // from class: dp.i0
        @Override // no.InterfaceC16571p
        public final Object invoke(Object obj, Object obj2) {
            return C13199l0.m70896b(obj, (InterfaceC2018i.b) obj2);
        }
    };

    /* JADX INFO: renamed from: c */
    public static final InterfaceC16571p<InterfaceC20927z2<?>, InterfaceC2018i.b, InterfaceC20927z2<?>> f74308c = new InterfaceC16571p() { // from class: dp.j0
        @Override // no.InterfaceC16571p
        public final Object invoke(Object obj, Object obj2) {
            return C13199l0.m70895a((InterfaceC20927z2) obj, (InterfaceC2018i.b) obj2);
        }
    };

    /* JADX INFO: renamed from: d */
    public static final InterfaceC16571p<C13211r0, InterfaceC2018i.b, C13211r0> f74309d = new InterfaceC16571p() { // from class: dp.k0
        @Override // no.InterfaceC16571p
        public final Object invoke(Object obj, Object obj2) {
            return C13199l0.m70897c((C13211r0) obj, (InterfaceC2018i.b) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    public static InterfaceC20927z2 m70895a(InterfaceC20927z2 interfaceC20927z2, InterfaceC2018i.b bVar) {
        if (interfaceC20927z2 != null) {
            return interfaceC20927z2;
        }
        if (bVar instanceof InterfaceC20927z2) {
            return (InterfaceC20927z2) bVar;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static Object m70896b(Object obj, InterfaceC2018i.b bVar) {
        if (!(bVar instanceof InterfaceC20927z2)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: renamed from: c */
    public static C13211r0 m70897c(C13211r0 c13211r0, InterfaceC2018i.b bVar) {
        if (bVar instanceof InterfaceC20927z2) {
            InterfaceC20927z2<?> interfaceC20927z2 = (InterfaceC20927z2) bVar;
            c13211r0.m70962a(interfaceC20927z2, interfaceC20927z2.mo70903P(c13211r0.f74330a));
        }
        return c13211r0;
    }

    /* JADX INFO: renamed from: d */
    public static final void m70898d(InterfaceC2018i interfaceC2018i, Object obj) {
        if (obj == f74306a) {
            return;
        }
        if (obj instanceof C13211r0) {
            ((C13211r0) obj).m70963b(interfaceC2018i);
            return;
        }
        Object objMo6502d = interfaceC2018i.mo6502d(null, f74308c);
        objMo6502d.getClass();
        ((InterfaceC20927z2) objMo6502d).mo70904m(interfaceC2018i, obj);
    }

    /* JADX INFO: renamed from: e */
    public static final Object m70899e(InterfaceC2018i interfaceC2018i) {
        Object objMo6502d = interfaceC2018i.mo6502d(0, f74307b);
        objMo6502d.getClass();
        return objMo6502d;
    }

    /* JADX INFO: renamed from: f */
    public static final Object m70900f(InterfaceC2018i interfaceC2018i, Object obj) {
        if (obj == null) {
            obj = m70899e(interfaceC2018i);
        }
        if (obj == 0) {
            return f74306a;
        }
        if (obj instanceof Integer) {
            return interfaceC2018i.mo6502d(new C13211r0(interfaceC2018i, ((Number) obj).intValue()), f74309d);
        }
        obj.getClass();
        return ((InterfaceC20927z2) obj).mo70903P(interfaceC2018i);
    }
}
