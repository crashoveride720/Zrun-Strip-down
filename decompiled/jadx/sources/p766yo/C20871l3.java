package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import co.C2523b;
import co.C2524c;
import p290dp.C13192i;
import p290dp.C13194j;
import p314eo.C13437h;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.l3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20871l3 {
    /* JADX INFO: renamed from: a */
    public static final Object m97980a(InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objM10689f;
        InterfaceC2018i context = interfaceC2014e.getContext();
        C20835e2.m97812f(context);
        InterfaceC2014e interfaceC2014eM10686c = C2523b.m10686c(interfaceC2014e);
        C13192i c13192i = interfaceC2014eM10686c instanceof C13192i ? (C13192i) interfaceC2014eM10686c : null;
        if (c13192i == null) {
            objM10689f = C20221e0.f100007a;
        } else {
            if (C13194j.m70878d(c13192i.f74291d, context)) {
                c13192i.m70869n(context, C20221e0.f100007a);
            } else {
                C20866k3 c20866k3 = new C20866k3();
                InterfaceC2018i interfaceC2018iMo6503f1 = context.mo6503f1(c20866k3);
                C20221e0 c20221e0 = C20221e0.f100007a;
                c13192i.m70869n(interfaceC2018iMo6503f1, c20221e0);
                objM10689f = (!c20866k3.f102086b || C13194j.m70879e(c13192i)) ? C2524c.m10689f() : c20221e0;
            }
            objM10689f = C2524c.m10689f();
        }
        if (objM10689f == C2524c.m10689f()) {
            C13437h.m71971c(interfaceC2014e);
        }
        return objM10689f == C2524c.m10689f() ? objM10689f : C20221e0.f100007a;
    }
}
