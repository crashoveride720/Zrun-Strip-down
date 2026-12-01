package p020ap;

import bo.C2019j;
import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p739xn.C20221e0;
import p766yo.C20848h0;
import p766yo.EnumC20885p0;
import p766yo.InterfaceC20877n0;

/* JADX INFO: renamed from: ap.s */
/* JADX INFO: loaded from: classes5.dex */
public final class C1323s {
    /* JADX INFO: renamed from: a */
    public static final <E> InterfaceC1327w<E> m7140a(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a, EnumC20885p0 enumC20885p0, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l, InterfaceC16571p<? super InterfaceC1325u<? super E>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        C1324t c1324t = new C1324t(C20848h0.m97855h(interfaceC20877n0, interfaceC2018i), C1314j.m7104b(i10, enumC1304a, null, 4, null));
        if (interfaceC16567l != null) {
            c1324t.mo76749h1(interfaceC16567l);
        }
        c1324t.m97755U0(enumC20885p0, c1324t, interfaceC16571p);
        return c1324t;
    }

    /* JADX INFO: renamed from: b */
    public static final <E> InterfaceC1327w<E> m7141b(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, int i10, InterfaceC16571p<? super InterfaceC1325u<? super E>, ? super InterfaceC2014e<? super C20221e0>, ? extends Object> interfaceC16571p) {
        return m7140a(interfaceC20877n0, interfaceC2018i, i10, EnumC1304a.SUSPEND, EnumC20885p0.DEFAULT, null, interfaceC16571p);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ InterfaceC1327w m7142c(InterfaceC20877n0 interfaceC20877n0, InterfaceC2018i interfaceC2018i, int i10, EnumC1304a enumC1304a, EnumC20885p0 enumC20885p0, InterfaceC16567l interfaceC16567l, InterfaceC16571p interfaceC16571p, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC2018i = C2019j.f9277a;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            enumC1304a = EnumC1304a.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            enumC20885p0 = EnumC20885p0.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            interfaceC16567l = null;
        }
        InterfaceC16567l interfaceC16567l2 = interfaceC16567l;
        return m7140a(interfaceC20877n0, interfaceC2018i, i10, enumC1304a, enumC20885p0, interfaceC16567l2, interfaceC16571p);
    }
}
