package androidx.room;

import bo.InterfaceC2014e;
import co.C2524c;
import no.InterfaceC16567l;
import p451l5.InterfaceC15635d;
import p739xn.C20221e0;

/* JADX INFO: renamed from: androidx.room.w0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1229w0 {
    /* JADX INFO: renamed from: a */
    public static boolean m6617a(InterfaceC15635d interfaceC15635d) {
        interfaceC15635d.getClass();
        return interfaceC15635d.mo73568r1();
    }

    /* JADX INFO: renamed from: b */
    public static final Object m6618b(InterfaceC1224u interfaceC1224u, String str, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo6611d = interfaceC1224u.mo6611d(str, new InterfaceC16567l() { // from class: androidx.room.v0
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C1229w0.m6617a((InterfaceC15635d) obj));
            }
        }, interfaceC2014e);
        return objMo6611d == C2524c.m10689f() ? objMo6611d : C20221e0.f100007a;
    }
}
