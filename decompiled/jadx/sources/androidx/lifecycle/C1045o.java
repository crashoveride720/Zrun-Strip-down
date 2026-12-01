package androidx.lifecycle;

import p629t0.C18570g;
import p766yo.C20834e1;
import p766yo.C20923y2;

/* JADX INFO: renamed from: androidx.lifecycle.o */
/* JADX INFO: loaded from: classes.dex */
public final class C1045o {
    /* JADX INFO: renamed from: a */
    public static final AbstractC1037k m5324a(AbstractC1035j abstractC1035j) {
        C1039l c1039l;
        abstractC1035j.getClass();
        do {
            C1039l c1039l2 = (C1039l) abstractC1035j.m5295c().get();
            if (c1039l2 != null) {
                return c1039l2;
            }
            c1039l = new C1039l(abstractC1035j, C20923y2.m98072b(null, 1, null).mo6503f1(C20834e1.m97805c().mo97983C1()));
        } while (!C18570g.m89983a(abstractC1035j.m5295c(), null, c1039l));
        c1039l.m5314b();
        return c1039l;
    }
}
