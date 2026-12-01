package p338fp;

import bo.InterfaceC2018i;
import p290dp.C13200m;
import p766yo.AbstractC20858j0;

/* JADX INFO: renamed from: fp.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13794k extends AbstractC20858j0 {

    /* JADX INFO: renamed from: c */
    public static final C13794k f76742c = new C13794k();

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: A1 */
    public AbstractC20858j0 mo70888A1(int i10, String str) {
        C13200m.m70901a(i10);
        return i10 >= C13793j.f76739d ? C13200m.m70902b(this, str) : super.mo70888A1(i10, str);
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        return "Dispatchers.IO";
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        C13786c.f76726i.m73222E1(runnable, true, false);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: x1 */
    public void mo70894x1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        C13786c.f76726i.m73222E1(runnable, true, true);
    }
}
