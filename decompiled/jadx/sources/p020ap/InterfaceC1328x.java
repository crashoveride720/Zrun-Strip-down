package p020ap;

import bo.InterfaceC2014e;
import p614rp.C18237m;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ap.x */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC1328x<E> {

    /* JADX INFO: renamed from: ap.x$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m7147a(InterfaceC1328x interfaceC1328x, Throwable th2, int i10, Object obj) {
            if (obj != null) {
                C18237m.m88688a("Super calls with default arguments not supported in this target, function: close");
                return false;
            }
            if ((i10 & 1) != 0) {
                th2 = null;
            }
            return interfaceC1328x.mo7023b(th2);
        }
    }

    /* JADX INFO: renamed from: a */
    Object mo7021a(E e10);

    /* JADX INFO: renamed from: b */
    boolean mo7023b(Throwable th2);

    /* JADX INFO: renamed from: t */
    Object mo7048t(E e10, InterfaceC2014e<? super C20221e0> interfaceC2014e);
}
