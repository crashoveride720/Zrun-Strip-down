package p766yo;

import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import p290dp.C13177a0;
import p290dp.C13199l0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20238t;

/* JADX INFO: renamed from: yo.h3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20851h3<T> extends C13177a0<T> {

    /* JADX INFO: renamed from: e */
    public final ThreadLocal<C20232n<InterfaceC2018i, Object>> f102054e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C20851h3(InterfaceC2018i interfaceC2018i, InterfaceC2014e<? super T> interfaceC2014e) {
        C20856i3 c20856i3 = C20856i3.f102067a;
        super(interfaceC2018i.mo6504j(c20856i3) == null ? interfaceC2018i.mo6503f1(c20856i3) : interfaceC2018i, interfaceC2014e);
        this.f102054e = new ThreadLocal<>();
        if (interfaceC2014e.getContext().mo6504j(InterfaceC2015f.f9275h1) instanceof AbstractC20858j0) {
            return;
        }
        Object objM70900f = C13199l0.m70900f(interfaceC2018i, null);
        C13199l0.m70898d(interfaceC2018i, objM70900f);
        m97861Y0(interfaceC2018i, objM70900f);
    }

    @Override // p290dp.C13177a0, p766yo.AbstractC20812a
    /* JADX INFO: renamed from: R0 */
    public void mo70814R0(Object obj) {
        m97860X0();
        Object objM97784a = C20823c0.m97784a(obj, this.f74276d);
        InterfaceC2014e<T> interfaceC2014e = this.f74276d;
        InterfaceC2018i context = interfaceC2014e.getContext();
        Object objM70900f = C13199l0.m70900f(context, null);
        C20851h3<?> c20851h3M97857j = objM70900f != C13199l0.f74306a ? C20848h0.m97857j(interfaceC2014e, context, objM70900f) : null;
        try {
            this.f74276d.resumeWith(objM97784a);
            C20221e0 c20221e0 = C20221e0.f100007a;
        } finally {
            if (c20851h3M97857j == null || c20851h3M97857j.m97859W0()) {
                C13199l0.m70898d(context, objM70900f);
            }
        }
    }

    @Override // p290dp.C13177a0
    /* JADX INFO: renamed from: V0 */
    public void mo70815V0() {
        m97860X0();
    }

    /* JADX INFO: renamed from: W0 */
    public final boolean m97859W0() {
        boolean z10 = this.threadLocalIsSet && this.f102054e.get() == null;
        this.f102054e.remove();
        return !z10;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m97860X0() {
        if (this.threadLocalIsSet) {
            C20232n<InterfaceC2018i, Object> c20232n = this.f102054e.get();
            if (c20232n != null) {
                C13199l0.m70898d(c20232n.m95606a(), c20232n.m95607b());
            }
            this.f102054e.remove();
        }
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m97861Y0(InterfaceC2018i interfaceC2018i, Object obj) {
        this.threadLocalIsSet = true;
        this.f102054e.set(C20238t.m95628a(interfaceC2018i, obj));
    }
}
