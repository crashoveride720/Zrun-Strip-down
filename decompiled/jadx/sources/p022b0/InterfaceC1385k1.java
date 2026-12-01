package p022b0;

import android.util.Pair;
import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import p484n0.C16373c;
import p490n6.C16412h0;
import p742y.C20285d;

/* JADX INFO: renamed from: b0.k1 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1385k1 extends InterfaceC1378i2 {

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1420t0.a<Integer> f6385j = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.targetAspectRatio", C20285d.class);

    /* JADX INFO: renamed from: k */
    public static final InterfaceC1420t0.a<Integer> f6386k;

    /* JADX INFO: renamed from: l */
    public static final InterfaceC1420t0.a<Integer> f6387l;

    /* JADX INFO: renamed from: m */
    public static final InterfaceC1420t0.a<Integer> f6388m;

    /* JADX INFO: renamed from: n */
    public static final InterfaceC1420t0.a<Size> f6389n;

    /* JADX INFO: renamed from: o */
    public static final InterfaceC1420t0.a<Size> f6390o;

    /* JADX INFO: renamed from: p */
    public static final InterfaceC1420t0.a<Size> f6391p;

    /* JADX INFO: renamed from: q */
    public static final InterfaceC1420t0.a<List<Pair<Integer, Size[]>>> f6392q;

    /* JADX INFO: renamed from: r */
    public static final InterfaceC1420t0.a<C16373c> f6393r;

    /* JADX INFO: renamed from: s */
    public static final InterfaceC1420t0.a<List<Size>> f6394s;

    static {
        Class cls = Integer.TYPE;
        f6386k = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.targetRotation", cls);
        f6387l = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.appTargetRotation", cls);
        f6388m = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.mirrorMode", cls);
        f6389n = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.targetResolution", Size.class);
        f6390o = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.defaultResolution", Size.class);
        f6391p = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.maxResolution", Size.class);
        f6392q = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.supportedResolutions", List.class);
        f6393r = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.resolutionSelector", C16373c.class);
        f6394s = InterfaceC1420t0.a.m7581a("camerax.core.imageOutput.customOrderedResolutions", List.class);
    }

    /* JADX INFO: renamed from: k */
    static void m7381k(InterfaceC1385k1 interfaceC1385k1) {
        boolean zM7393y = interfaceC1385k1.m7393y();
        boolean z10 = interfaceC1385k1.m7387N(null) != null;
        if (zM7393y && z10) {
            C16412h0.m82600a("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        } else if (interfaceC1385k1.m7385I(null) != null) {
            if (zM7393y || z10) {
                C16412h0.m82600a("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    /* JADX INFO: renamed from: B */
    default int m7382B() {
        return ((Integer) mo7351f(f6385j)).intValue();
    }

    /* JADX INFO: renamed from: E */
    default int m7383E(int i10) {
        return ((Integer) mo7353h(f6386k, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: G */
    default List<Size> m7384G(List<Size> list) {
        List list2 = (List) mo7353h(f6394s, list);
        if (list2 != null) {
            return new ArrayList(list2);
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    default C16373c m7385I(C16373c c16373c) {
        return (C16373c) mo7353h(f6393r, c16373c);
    }

    /* JADX INFO: renamed from: J */
    default Size m7386J(Size size) {
        return (Size) mo7353h(f6390o, size);
    }

    /* JADX INFO: renamed from: N */
    default Size m7387N(Size size) {
        return (Size) mo7353h(f6389n, size);
    }

    /* JADX INFO: renamed from: X */
    default int m7388X(int i10) {
        return ((Integer) mo7353h(f6388m, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: j */
    default Size m7389j(Size size) {
        return (Size) mo7353h(f6391p, size);
    }

    /* JADX INFO: renamed from: n */
    default List<Pair<Integer, Size[]>> m7390n(List<Pair<Integer, Size[]>> list) {
        return (List) mo7353h(f6392q, list);
    }

    /* JADX INFO: renamed from: p */
    default C16373c m7391p() {
        return (C16373c) mo7351f(f6393r);
    }

    /* JADX INFO: renamed from: s */
    default int m7392s(int i10) {
        return ((Integer) mo7353h(f6387l, Integer.valueOf(i10))).intValue();
    }

    /* JADX INFO: renamed from: y */
    default boolean m7393y() {
        return mo7350e(f6385j);
    }
}
