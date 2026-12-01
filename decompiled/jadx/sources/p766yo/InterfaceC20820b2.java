package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2018i;
import java.util.concurrent.CancellationException;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p614rp.C18237m;
import p739xn.C20221e0;

/* JADX INFO: renamed from: yo.b2 */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC20820b2 extends InterfaceC2018i.b {

    /* JADX INFO: renamed from: q1 */
    public static final b f102024q1 = b.f102025a;

    /* JADX INFO: renamed from: yo.b2$a */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m97774a(InterfaceC20820b2 interfaceC20820b2, CancellationException cancellationException, int i10, Object obj) {
            if (obj != null) {
                C18237m.m88688a("Super calls with default arguments not supported in this target, function: cancel");
                return;
            }
            if ((i10 & 1) != 0) {
                cancellationException = null;
            }
            interfaceC20820b2.mo7028e(cancellationException);
        }

        /* JADX INFO: renamed from: b */
        public static <R> R m97775b(InterfaceC20820b2 interfaceC20820b2, R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
            return (R) InterfaceC2018i.b.a.m8620a(interfaceC20820b2, r10, interfaceC16571p);
        }

        /* JADX INFO: renamed from: c */
        public static <E extends InterfaceC2018i.b> E m97776c(InterfaceC20820b2 interfaceC20820b2, InterfaceC2018i.c<E> cVar) {
            return (E) InterfaceC2018i.b.a.m8621b(interfaceC20820b2, cVar);
        }

        /* JADX INFO: renamed from: d */
        public static InterfaceC2018i m97777d(InterfaceC20820b2 interfaceC20820b2, InterfaceC2018i.c<?> cVar) {
            return InterfaceC2018i.b.a.m8622c(interfaceC20820b2, cVar);
        }

        /* JADX INFO: renamed from: e */
        public static InterfaceC2018i m97778e(InterfaceC20820b2 interfaceC20820b2, InterfaceC2018i interfaceC2018i) {
            return InterfaceC2018i.b.a.m8623d(interfaceC20820b2, interfaceC2018i);
        }
    }

    /* JADX INFO: renamed from: yo.b2$b */
    public static final class b implements InterfaceC2018i.c<InterfaceC20820b2> {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ b f102025a = new b();
    }

    /* JADX INFO: renamed from: D */
    Object mo76746D(InterfaceC2014e<? super C20221e0> interfaceC2014e);

    /* JADX INFO: renamed from: F */
    CancellationException mo76747F();

    /* JADX INFO: renamed from: e */
    void mo7028e(CancellationException cancellationException);

    /* JADX INFO: renamed from: g */
    boolean mo97773g();

    /* JADX INFO: renamed from: g1 */
    InterfaceC20896s mo76748g1(InterfaceC20904u interfaceC20904u);

    /* JADX INFO: renamed from: h1 */
    InterfaceC20844g1 mo76749h1(InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l);

    boolean isActive();

    boolean isCancelled();

    boolean start();

    /* JADX INFO: renamed from: x0 */
    InterfaceC20844g1 mo76752x0(boolean z10, boolean z11, InterfaceC16567l<? super Throwable, C20221e0> interfaceC16567l);
}
