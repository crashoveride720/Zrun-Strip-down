package p022b0;

import p318f0.InterfaceC13468n;
import p742y.C20318l0;
import p742y.InterfaceC20283c1;

/* JADX INFO: renamed from: b0.h1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1373h1 implements InterfaceC1357d3<C20318l0>, InterfaceC1385k1, InterfaceC13468n {

    /* JADX INFO: renamed from: J */
    public static final InterfaceC1420t0.a<Integer> f6336J = InterfaceC1420t0.a.m7581a("camerax.core.imageAnalysis.backpressureStrategy", C20318l0.b.class);

    /* JADX INFO: renamed from: K */
    public static final InterfaceC1420t0.a<Integer> f6337K = InterfaceC1420t0.a.m7581a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);

    /* JADX INFO: renamed from: L */
    public static final InterfaceC1420t0.a<InterfaceC20283c1> f6338L = InterfaceC1420t0.a.m7581a("camerax.core.imageAnalysis.imageReaderProxyProvider", InterfaceC20283c1.class);

    /* JADX INFO: renamed from: M */
    public static final InterfaceC1420t0.a<Integer> f6339M = InterfaceC1420t0.a.m7581a("camerax.core.imageAnalysis.outputImageFormat", C20318l0.e.class);

    /* JADX INFO: renamed from: N */
    public static final InterfaceC1420t0.a<Boolean> f6340N = InterfaceC1420t0.a.m7581a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);

    /* JADX INFO: renamed from: O */
    public static final InterfaceC1420t0.a<Boolean> f6341O = InterfaceC1420t0.a.m7581a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);

    /* JADX INFO: renamed from: I */
    public final C1445z1 f6342I;

    public C1373h1(C1445z1 c1445z1) {
        this.f6342I = c1445z1;
    }

    /* JADX INFO: renamed from: Y */
    public int m7326Y(int i10) {
        return ((Integer) mo7353h(f6336J, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: Z */
    public int m7327Z(int i10) {
        return ((Integer) mo7353h(f6337K, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: a0 */
    public InterfaceC20283c1 m7328a0() {
        return (InterfaceC20283c1) mo7353h(f6338L, null);
    }

    /* JADX INFO: renamed from: b0 */
    public Boolean m7329b0(Boolean bool) {
        return (Boolean) mo7353h(f6340N, bool);
    }

    @Override // p022b0.InterfaceC1381j1
    /* JADX INFO: renamed from: c */
    public int mo7212c() {
        return 35;
    }

    /* JADX INFO: renamed from: c0 */
    public int m7330c0(int i10) {
        return ((Integer) mo7353h(f6339M, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: d0 */
    public Boolean m7331d0(Boolean bool) {
        return (Boolean) mo7353h(f6341O, bool);
    }

    @Override // p022b0.InterfaceC1378i2
    /* JADX INFO: renamed from: q */
    public InterfaceC1420t0 mo7186q() {
        return this.f6342I;
    }
}
