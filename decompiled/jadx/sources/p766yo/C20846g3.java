package p766yo;

import bo.InterfaceC2018i;
import p614rp.C18237m;

/* JADX INFO: renamed from: yo.g3 */
/* JADX INFO: loaded from: classes5.dex */
public final class C20846g3 extends AbstractC20858j0 {

    /* JADX INFO: renamed from: c */
    public static final C20846g3 f102052c = new C20846g3();

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: A1 */
    public AbstractC20858j0 mo70888A1(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        C20866k3 c20866k3 = (C20866k3) interfaceC2018i.mo6504j(C20866k3.f102085c);
        if (c20866k3 != null) {
            c20866k3.f102086b = true;
        } else {
            C18237m.m88688a("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: y1 */
    public boolean mo70973y1(InterfaceC2018i interfaceC2018i) {
        return false;
    }
}
