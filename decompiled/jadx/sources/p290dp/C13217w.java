package p290dp;

import bo.InterfaceC2018i;
import p739xn.C20221e0;
import p766yo.AbstractC20858j0;
import p766yo.C20901t0;
import p766yo.InterfaceC20844g1;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20913w0;

/* JADX INFO: renamed from: dp.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C13217w extends AbstractC20858j0 implements InterfaceC20913w0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC20913w0 f74336c;

    /* JADX INFO: renamed from: d */
    public final AbstractC20858j0 f74337d;

    /* JADX INFO: renamed from: e */
    public final String f74338e;

    /* JADX WARN: Multi-variable type inference failed */
    public C13217w(AbstractC20858j0 abstractC20858j0, String str) {
        InterfaceC20913w0 interfaceC20913w0 = abstractC20858j0 instanceof InterfaceC20913w0 ? (InterfaceC20913w0) abstractC20858j0 : null;
        this.f74336c = interfaceC20913w0 == null ? C20901t0.m98050a() : interfaceC20913w0;
        this.f74337d = abstractC20858j0;
        this.f74338e = str;
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: I0 */
    public InterfaceC20844g1 mo70890I0(long j10, Runnable runnable, InterfaceC2018i interfaceC2018i) {
        return this.f74336c.mo70890I0(j10, runnable, interfaceC2018i);
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: p0 */
    public void mo70892p0(long j10, InterfaceC20867l<? super C20221e0> interfaceC20867l) {
        this.f74336c.mo70892p0(j10, interfaceC20867l);
    }

    @Override // p766yo.AbstractC20858j0
    public String toString() {
        return this.f74338e;
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        this.f74337d.mo70893w1(interfaceC2018i, runnable);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: x1 */
    public void mo70894x1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        this.f74337d.mo70894x1(interfaceC2018i, runnable);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: y1 */
    public boolean mo70973y1(InterfaceC2018i interfaceC2018i) {
        return this.f74337d.mo70973y1(interfaceC2018i);
    }
}
