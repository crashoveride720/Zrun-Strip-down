package p022b0;

import android.util.Range;
import p318f0.InterfaceC13467m;
import p742y.AbstractC20312j2;
import p742y.InterfaceC20290e0;

/* JADX INFO: renamed from: b0.d3 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1357d3<T extends AbstractC20312j2> extends InterfaceC13467m<T>, InterfaceC1381j1 {

    /* JADX INFO: renamed from: A */
    public static final InterfaceC1420t0.a<Boolean> f6275A;

    /* JADX INFO: renamed from: B */
    public static final InterfaceC1420t0.a<InterfaceC1362e3.b> f6276B;

    /* JADX INFO: renamed from: C */
    public static final InterfaceC1420t0.a<Integer> f6277C;

    /* JADX INFO: renamed from: D */
    public static final InterfaceC1420t0.a<Integer> f6278D;

    /* JADX INFO: renamed from: t */
    public static final InterfaceC1420t0.a<C1398n2> f6279t = InterfaceC1420t0.a.m7581a("camerax.core.useCase.defaultSessionConfig", C1398n2.class);

    /* JADX INFO: renamed from: u */
    public static final InterfaceC1420t0.a<C1412r0> f6280u = InterfaceC1420t0.a.m7581a("camerax.core.useCase.defaultCaptureConfig", C1412r0.class);

    /* JADX INFO: renamed from: v */
    public static final InterfaceC1420t0.a<C1398n2.e> f6281v = InterfaceC1420t0.a.m7581a("camerax.core.useCase.sessionConfigUnpacker", C1398n2.e.class);

    /* JADX INFO: renamed from: w */
    public static final InterfaceC1420t0.a<C1412r0.b> f6282w = InterfaceC1420t0.a.m7581a("camerax.core.useCase.captureConfigUnpacker", C1412r0.b.class);

    /* JADX INFO: renamed from: x */
    public static final InterfaceC1420t0.a<Integer> f6283x;

    /* JADX INFO: renamed from: y */
    public static final InterfaceC1420t0.a<Range<Integer>> f6284y;

    /* JADX INFO: renamed from: z */
    public static final InterfaceC1420t0.a<Boolean> f6285z;

    /* JADX INFO: renamed from: b0.d3$a */
    public interface a<T extends AbstractC20312j2, C extends InterfaceC1357d3<T>, B> extends InterfaceC20290e0<T> {
        /* JADX INFO: renamed from: b */
        C mo3050b();
    }

    static {
        Class cls = Integer.TYPE;
        f6283x = InterfaceC1420t0.a.m7581a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        f6284y = InterfaceC1420t0.a.m7581a("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        f6285z = InterfaceC1420t0.a.m7581a("camerax.core.useCase.zslDisabled", cls2);
        f6275A = InterfaceC1420t0.a.m7581a("camerax.core.useCase.highResolutionDisabled", cls2);
        f6276B = InterfaceC1420t0.a.m7581a("camerax.core.useCase.captureType", InterfaceC1362e3.b.class);
        f6277C = InterfaceC1420t0.a.m7581a("camerax.core.useCase.previewStabilizationMode", cls);
        f6278D = InterfaceC1420t0.a.m7581a("camerax.core.useCase.videoStabilizationMode", cls);
    }

    /* JADX INFO: renamed from: A */
    default int m7249A(int i10) {
        return ((Integer) mo7353h(f6283x, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: C */
    default int m7250C() {
        return ((Integer) mo7353h(f6277C, 0)).intValue();
    }

    /* JADX INFO: renamed from: D */
    default C1412r0 m7251D(C1412r0 c1412r0) {
        return (C1412r0) mo7353h(f6280u, c1412r0);
    }

    /* JADX INFO: renamed from: H */
    default C1398n2 m7252H(C1398n2 c1398n2) {
        return (C1398n2) mo7353h(f6279t, c1398n2);
    }

    /* JADX INFO: renamed from: K */
    default C1398n2 m7253K() {
        return (C1398n2) mo7351f(f6279t);
    }

    /* JADX INFO: renamed from: L */
    default boolean m7254L(boolean z10) {
        return ((Boolean) mo7353h(f6285z, Boolean.valueOf(z10))).booleanValue();
    }

    /* JADX INFO: renamed from: O */
    default InterfaceC1362e3.b mo7255O() {
        return (InterfaceC1362e3.b) mo7351f(f6276B);
    }

    /* JADX INFO: renamed from: V */
    default boolean m7256V(boolean z10) {
        return ((Boolean) mo7353h(f6275A, Boolean.valueOf(z10))).booleanValue();
    }

    /* JADX INFO: renamed from: l */
    default C1412r0.b m7257l(C1412r0.b bVar) {
        return (C1412r0.b) mo7353h(f6282w, bVar);
    }

    /* JADX INFO: renamed from: r */
    default C1398n2.e m7258r(C1398n2.e eVar) {
        return (C1398n2.e) mo7353h(f6281v, eVar);
    }

    /* JADX INFO: renamed from: w */
    default int m7259w() {
        return ((Integer) mo7353h(f6278D, 0)).intValue();
    }

    /* JADX INFO: renamed from: x */
    default Range<Integer> m7260x(Range<Integer> range) {
        return (Range) mo7353h(f6284y, range);
    }
}
