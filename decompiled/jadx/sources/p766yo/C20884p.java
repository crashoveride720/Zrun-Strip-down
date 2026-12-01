package p766yo;

import bo.InterfaceC2014e;
import p290dp.C13192i;
import p614rp.C18237m;

/* JADX INFO: renamed from: yo.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C20884p {
    /* JADX INFO: renamed from: a */
    public static final void m98028a(InterfaceC20867l<?> interfaceC20867l, InterfaceC20844g1 interfaceC20844g1) {
        m98030c(interfaceC20867l, new C20849h1(interfaceC20844g1));
    }

    /* JADX INFO: renamed from: b */
    public static final <T> C20876n<T> m98029b(InterfaceC2014e<? super T> interfaceC2014e) {
        if (!(interfaceC2014e instanceof C13192i)) {
            return new C20876n<>(interfaceC2014e, 1);
        }
        C20876n<T> c20876nM70868m = ((C13192i) interfaceC2014e).m70868m();
        if (c20876nM70868m != null) {
            if (!c20876nM70868m.m98001P()) {
                c20876nM70868m = null;
            }
            if (c20876nM70868m != null) {
                return c20876nM70868m;
            }
        }
        return new C20876n<>(interfaceC2014e, 2);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> void m98030c(InterfaceC20867l<? super T> interfaceC20867l, InterfaceC20862k interfaceC20862k) {
        if (interfaceC20867l instanceof C20876n) {
            ((C20876n) interfaceC20867l).m97996J(interfaceC20862k);
        } else {
            C18237m.m88688a("third-party implementation of CancellableContinuation is not supported");
        }
    }
}
