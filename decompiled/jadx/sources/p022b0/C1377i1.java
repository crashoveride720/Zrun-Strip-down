package p022b0;

import androidx.camera.core.ImageCapture;
import java.util.concurrent.Executor;
import p318f0.InterfaceC13462h;
import p484n0.C16373c;
import p742y.InterfaceC20283c1;

/* JADX INFO: renamed from: b0.i1 */
/* JADX INFO: loaded from: classes.dex */
public final class C1377i1 implements InterfaceC1357d3<ImageCapture>, InterfaceC1385k1, InterfaceC13462h {

    /* JADX INFO: renamed from: J */
    public static final InterfaceC1420t0.a<Integer> f6349J;

    /* JADX INFO: renamed from: K */
    public static final InterfaceC1420t0.a<Integer> f6350K;

    /* JADX INFO: renamed from: L */
    public static final InterfaceC1420t0.a<InterfaceC1408q0> f6351L;

    /* JADX INFO: renamed from: M */
    public static final InterfaceC1420t0.a<Integer> f6352M;

    /* JADX INFO: renamed from: N */
    public static final InterfaceC1420t0.a<Integer> f6353N;

    /* JADX INFO: renamed from: O */
    public static final InterfaceC1420t0.a<Integer> f6354O;

    /* JADX INFO: renamed from: P */
    public static final InterfaceC1420t0.a<InterfaceC20283c1> f6355P;

    /* JADX INFO: renamed from: Q */
    public static final InterfaceC1420t0.a<Boolean> f6356Q;

    /* JADX INFO: renamed from: R */
    public static final InterfaceC1420t0.a<Integer> f6357R;

    /* JADX INFO: renamed from: S */
    public static final InterfaceC1420t0.a<Integer> f6358S;

    /* JADX INFO: renamed from: T */
    public static final InterfaceC1420t0.a<ImageCapture.InterfaceC0661g> f6359T;

    /* JADX INFO: renamed from: U */
    public static final InterfaceC1420t0.a<C16373c> f6360U;

    /* JADX INFO: renamed from: V */
    public static final InterfaceC1420t0.a<Boolean> f6361V;

    /* JADX INFO: renamed from: I */
    public final C1445z1 f6362I;

    static {
        Class cls = Integer.TYPE;
        f6349J = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.captureMode", cls);
        f6350K = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.flashMode", cls);
        f6351L = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.captureBundle", InterfaceC1408q0.class);
        f6352M = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.bufferFormat", Integer.class);
        f6353N = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.outputFormat", Integer.class);
        f6354O = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        f6355P = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.imageReaderProxyProvider", InterfaceC20283c1.class);
        f6356Q = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        f6357R = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.flashType", cls);
        f6358S = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        f6359T = InterfaceC1420t0.a.m7581a("camerax.core.imageCapture.screenFlash", ImageCapture.InterfaceC0661g.class);
        f6360U = InterfaceC1420t0.a.m7581a("camerax.core.useCase.postviewResolutionSelector", C16373c.class);
        f6361V = InterfaceC1420t0.a.m7581a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public C1377i1(C1445z1 c1445z1) {
        this.f6362I = c1445z1;
    }

    /* JADX INFO: renamed from: Y */
    public InterfaceC1408q0 m7338Y(InterfaceC1408q0 interfaceC1408q0) {
        return (InterfaceC1408q0) mo7353h(f6351L, interfaceC1408q0);
    }

    /* JADX INFO: renamed from: Z */
    public int m7339Z() {
        return ((Integer) mo7351f(f6349J)).intValue();
    }

    /* JADX INFO: renamed from: a0 */
    public int m7340a0(int i10) {
        return ((Integer) mo7353h(f6350K, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: b0 */
    public int m7341b0(int i10) {
        return ((Integer) mo7353h(f6357R, Integer.valueOf(i10))).intValue();
    }

    @Override // p022b0.InterfaceC1381j1
    /* JADX INFO: renamed from: c */
    public int mo7212c() {
        return ((Integer) mo7351f(InterfaceC1381j1.f6377h)).intValue();
    }

    /* JADX INFO: renamed from: c0 */
    public InterfaceC20283c1 m7342c0() {
        return (InterfaceC20283c1) mo7353h(f6355P, null);
    }

    /* JADX INFO: renamed from: d0 */
    public Executor m7343d0(Executor executor) {
        return (Executor) mo7353h(InterfaceC13462h.f75417E, executor);
    }

    /* JADX INFO: renamed from: e0 */
    public int m7344e0() {
        return ((Integer) mo7351f(f6358S)).intValue();
    }

    /* JADX INFO: renamed from: f0 */
    public ImageCapture.InterfaceC0661g m7345f0() {
        return (ImageCapture.InterfaceC0661g) mo7353h(f6359T, null);
    }

    /* JADX INFO: renamed from: g0 */
    public boolean m7346g0() {
        return mo7350e(f6349J);
    }

    @Override // p022b0.InterfaceC1378i2
    /* JADX INFO: renamed from: q */
    public InterfaceC1420t0 mo7186q() {
        return this.f6362I;
    }
}
