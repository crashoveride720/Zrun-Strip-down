package p022b0;

import p038c0.C2081o;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: renamed from: b0.k2 */
/* JADX INFO: loaded from: classes.dex */
public class C1386k2 extends C1360e1 {

    /* JADX INFO: renamed from: c */
    public final InterfaceC1349c0 f6395c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1406p2 f6396d;

    public C1386k2(InterfaceC1349c0 interfaceC1349c0, InterfaceC1406p2 interfaceC1406p2) {
        super(interfaceC1349c0);
        this.f6395c = interfaceC1349c0;
        this.f6396d = interfaceC1406p2;
    }

    @Override // p022b0.C1360e1, p742y.InterfaceC20321m
    /* JADX INFO: renamed from: f */
    public InterfaceFutureC16850n<Void> mo7209f(boolean z10) {
        return !C2081o.m8932a(this.f6396d, 6) ? C13238n.m71007n(new IllegalStateException("Torch is not supported")) : this.f6395c.mo7209f(z10);
    }
}
