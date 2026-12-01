package p711wm;

import bo.InterfaceC2014e;
import co.C2524c;
import java.util.List;
import ml.InterfaceC16081h2;
import nl.C16514m;
import p739xn.C20221e0;
import p765yn.C20803r;

/* JADX INFO: renamed from: wm.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C19764m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16081h2 f98493a;

    public C19764m(InterfaceC16081h2 interfaceC16081h2) {
        interfaceC16081h2.getClass();
        this.f98493a = interfaceC16081h2;
    }

    /* JADX INFO: renamed from: a */
    public final Object m94283a(InterfaceC2014e<? super List<C16514m>> interfaceC2014e) {
        return this.f98493a.mo81862b(interfaceC2014e);
    }

    /* JADX INFO: renamed from: b */
    public final List<C16514m> m94284b() {
        return C20803r.m97730q(new C16514m(1, "drink_type_1", 8, 0, 0, true), new C16514m(2, "drink_type_2", 9, 0, 0, true), new C16514m(3, "drink_type_8", 11, 30, 0, true), new C16514m(4, "drink_type_3", 13, 0, 0, true), new C16514m(5, "drink_type_4", 15, 0, 0, true), new C16514m(6, "drink_type_5", 17, 0, 0, true), new C16514m(7, "drink_type_6", 19, 0, 0, true), new C16514m(8, "drink_type_7", 21, 0, 0, true));
    }

    /* JADX INFO: renamed from: c */
    public final Object m94285c(List<C16514m> list, InterfaceC2014e<? super C20221e0> interfaceC2014e) {
        Object objMo81861a = this.f98493a.mo81861a(list, interfaceC2014e);
        return objMo81861a == C2524c.m10689f() ? objMo81861a : C20221e0.f100007a;
    }
}
