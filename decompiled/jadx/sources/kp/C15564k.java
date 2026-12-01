package kp;

import kotlin.jvm.internal.C15526s;
import mp.C16325p2;
import no.InterfaceC16567l;
import p490n6.C16412h0;
import p687vo.C19614g0;
import p739xn.C20221e0;
import p765yn.C20796n;

/* JADX INFO: renamed from: kp.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C15564k {
    /* JADX INFO: renamed from: a */
    public static C20221e0 m79999a(C15554a c15554a) {
        c15554a.getClass();
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f m80000b(String str, AbstractC15558e abstractC15558e) {
        str.getClass();
        abstractC15558e.getClass();
        if (!C19614g0.m93923o0(str)) {
            return C16325p2.m82387a(str, abstractC15558e);
        }
        C16412h0.m82600a("Blank serial names are prohibited");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC15559f m80001c(String str, InterfaceC15559f[] interfaceC15559fArr, InterfaceC16567l<? super C15554a, C20221e0> interfaceC16567l) {
        str.getClass();
        interfaceC15559fArr.getClass();
        interfaceC16567l.getClass();
        if (C19614g0.m93923o0(str)) {
            C16412h0.m82600a("Blank serial names are prohibited");
            return null;
        }
        C15554a c15554a = new C15554a(str);
        interfaceC16567l.invoke(c15554a);
        return new C15561h(str, AbstractC15566m.a.f83418a, c15554a.m79977f().size(), C20796n.m97695k0(interfaceC15559fArr), c15554a);
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC15559f m80002d(String str, AbstractC15565l abstractC15565l, InterfaceC15559f[] interfaceC15559fArr, InterfaceC16567l<? super C15554a, C20221e0> interfaceC16567l) {
        str.getClass();
        abstractC15565l.getClass();
        interfaceC15559fArr.getClass();
        interfaceC16567l.getClass();
        if (C19614g0.m93923o0(str)) {
            C16412h0.m82600a("Blank serial names are prohibited");
            return null;
        }
        if (C15526s.m79938b(abstractC15565l, AbstractC15566m.a.f83418a)) {
            C16412h0.m82600a("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        C15554a c15554a = new C15554a(str);
        interfaceC16567l.invoke(c15554a);
        return new C15561h(str, abstractC15565l, c15554a.m79977f().size(), C20796n.m97695k0(interfaceC15559fArr), c15554a);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ InterfaceC15559f m80003e(String str, AbstractC15565l abstractC15565l, InterfaceC15559f[] interfaceC15559fArr, InterfaceC16567l interfaceC16567l, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            interfaceC16567l = new InterfaceC16567l() { // from class: kp.j
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj2) {
                    return C15564k.m79999a((C15554a) obj2);
                }
            };
        }
        return m80002d(str, abstractC15565l, interfaceC15559fArr, interfaceC16567l);
    }
}
