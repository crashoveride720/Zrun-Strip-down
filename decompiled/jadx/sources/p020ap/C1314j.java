package p020ap;

import no.InterfaceC16567l;
import p490n6.C16412h0;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ap.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C1314j {
    /* JADX INFO: renamed from: a */
    public static final <E> InterfaceC1311g<E> m7103a(int i10, EnumC1304a enumC1304a, InterfaceC16567l<? super E, C20221e0> interfaceC16567l) {
        if (i10 == -2) {
            return enumC1304a == EnumC1304a.SUSPEND ? new C1309e(InterfaceC1311g.f6198f1.m7099a(), interfaceC16567l) : new C1322r(1, enumC1304a, interfaceC16567l);
        }
        if (i10 == -1) {
            if (enumC1304a == EnumC1304a.SUSPEND) {
                return new C1322r(1, EnumC1304a.DROP_OLDEST, interfaceC16567l);
            }
            C16412h0.m82600a("CONFLATED capacity cannot be used with non-default onBufferOverflow");
            return null;
        }
        if (i10 == 0) {
            return enumC1304a == EnumC1304a.SUSPEND ? new C1309e(0, interfaceC16567l) : new C1322r(1, enumC1304a, interfaceC16567l);
        }
        if (i10 != Integer.MAX_VALUE) {
            return enumC1304a == EnumC1304a.SUSPEND ? new C1309e(i10, interfaceC16567l) : new C1322r(i10, enumC1304a, interfaceC16567l);
        }
        return new C1309e(Integer.MAX_VALUE, interfaceC16567l);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC1311g m7104b(int i10, EnumC1304a enumC1304a, InterfaceC16567l interfaceC16567l, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            enumC1304a = EnumC1304a.SUSPEND;
        }
        if ((i11 & 4) != 0) {
            interfaceC16567l = null;
        }
        return m7103a(i10, enumC1304a, interfaceC16567l);
    }
}
