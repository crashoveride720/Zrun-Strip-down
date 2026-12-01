package p636t7;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.lang.ref.WeakReference;
import p652u7.AbstractC18971c;
import p670v1.C19174a;
import p676v7.C19226k;
import p676v7.C19239x;
import p697w7.C19677a;
import p743y0.C20375m;

/* JADX INFO: renamed from: t7.t */
/* JADX INFO: loaded from: classes.dex */
public class C18732t {

    /* JADX INFO: renamed from: b */
    public static C20375m<WeakReference<Interpolator>> f95141b;

    /* JADX INFO: renamed from: a */
    public static final Interpolator f95140a = new LinearInterpolator();

    /* JADX INFO: renamed from: c */
    public static AbstractC18971c.a f95142c = AbstractC18971c.a.m92191a(C11807bt.f67031aO, "s", "e", "o", C11807bt.f67025aI, C11807bt.f67029aM, "to", "ti");

    /* JADX INFO: renamed from: d */
    public static AbstractC18971c.a f95143d = AbstractC18971c.a.m92191a("x", "y");

    /* JADX INFO: renamed from: a */
    public static WeakReference<Interpolator> m90850a(int i10) {
        WeakReference<Interpolator> weakReferenceM96051d;
        synchronized (C18732t.class) {
            weakReferenceM96051d = m90856g().m96051d(i10);
        }
        return weakReferenceM96051d;
    }

    /* JADX INFO: renamed from: b */
    public static Interpolator m90851b(PointF pointF, PointF pointF2) {
        Interpolator interpolatorM92670a;
        pointF.x = C19226k.m92830b(pointF.x, -1.0f, 1.0f);
        pointF.y = C19226k.m92830b(pointF.y, -100.0f, 100.0f);
        pointF2.x = C19226k.m92830b(pointF2.x, -1.0f, 1.0f);
        float fM92830b = C19226k.m92830b(pointF2.y, -100.0f, 100.0f);
        pointF2.y = fM92830b;
        int iM92875i = C19239x.m92875i(pointF.x, pointF.y, pointF2.x, fM92830b);
        WeakReference<Interpolator> weakReferenceM90850a = C2537e.m10725e() ? null : m90850a(iM92875i);
        Interpolator interpolator = weakReferenceM90850a != null ? weakReferenceM90850a.get() : null;
        if (weakReferenceM90850a != null && interpolator != null) {
            return interpolator;
        }
        try {
            interpolatorM92670a = C19174a.m92670a(pointF.x, pointF.y, pointF2.x, pointF2.y);
        } catch (IllegalArgumentException e10) {
            interpolatorM92670a = "The Path cannot loop back on itself.".equals(e10.getMessage()) ? C19174a.m92670a(Math.min(pointF.x, 1.0f), pointF.y, Math.max(pointF2.x, LlmConfig.TEMPERATURE_MIN), pointF2.y) : new LinearInterpolator();
        }
        if (!C2537e.m10725e()) {
            try {
                m90857h(iM92875i, new WeakReference(interpolatorM92670a));
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
        }
        return interpolatorM92670a;
    }

    /* JADX INFO: renamed from: c */
    public static <T> C19677a<T> m90852c(AbstractC18971c abstractC18971c, C2547j c2547j, float f10, InterfaceC18726n0<T> interfaceC18726n0, boolean z10, boolean z11) throws IOException {
        if (z10 && z11) {
            return m90854e(c2547j, abstractC18971c, f10, interfaceC18726n0);
        }
        return z10 ? m90853d(c2547j, abstractC18971c, f10, interfaceC18726n0) : m90855f(abstractC18971c, f10, interfaceC18726n0);
    }

    /* JADX INFO: renamed from: d */
    public static <T> C19677a<T> m90853d(C2547j c2547j, AbstractC18971c abstractC18971c, float f10, InterfaceC18726n0<T> interfaceC18726n0) throws IOException {
        Interpolator interpolatorM90851b;
        T t10;
        abstractC18971c.mo92185j();
        PointF pointFM90847e = null;
        T tMo90784a = null;
        T tMo90784a2 = null;
        PointF pointFM90847e2 = null;
        PointF pointFM90847e3 = null;
        float fMo92175D = 0.0f;
        boolean z10 = false;
        PointF pointFM90847e4 = null;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95142c)) {
                case 0:
                    fMo92175D = (float) abstractC18971c.mo92175D();
                    break;
                case 1:
                    tMo90784a2 = interfaceC18726n0.mo90784a(abstractC18971c, f10);
                    break;
                case 2:
                    tMo90784a = interfaceC18726n0.mo90784a(abstractC18971c, f10);
                    break;
                case 3:
                    pointFM90847e = C18731s.m90847e(abstractC18971c, 1.0f);
                    break;
                case 4:
                    pointFM90847e4 = C18731s.m90847e(abstractC18971c, 1.0f);
                    break;
                case 5:
                    z10 = abstractC18971c.mo92176F() == 1;
                    break;
                case 6:
                    pointFM90847e2 = C18731s.m90847e(abstractC18971c, f10);
                    break;
                case 7:
                    pointFM90847e3 = C18731s.m90847e(abstractC18971c, f10);
                    break;
                default:
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        abstractC18971c.mo92187l();
        if (z10) {
            interpolatorM90851b = f95140a;
            t10 = tMo90784a2;
        } else {
            interpolatorM90851b = (pointFM90847e == null || pointFM90847e4 == null) ? f95140a : m90851b(pointFM90847e, pointFM90847e4);
            t10 = tMo90784a;
        }
        C19677a<T> c19677a = new C19677a<>(c2547j, tMo90784a2, t10, interpolatorM90851b, fMo92175D, null);
        c19677a.f98326o = pointFM90847e2;
        c19677a.f98327p = pointFM90847e3;
        return c19677a;
    }

    /* JADX WARN: Code duplicated, block: B:93:0x01e2  */
    /* JADX INFO: renamed from: e */
    public static <T> C19677a<T> m90854e(C2547j c2547j, AbstractC18971c abstractC18971c, float f10, InterfaceC18726n0<T> interfaceC18726n0) throws IOException {
        Interpolator interpolatorM90851b;
        Interpolator interpolatorM90851b2;
        Interpolator interpolatorM90851b3;
        T t10;
        Interpolator interpolator;
        PointF pointF;
        C19677a<T> c19677a;
        PointF pointF2;
        boolean z10;
        float f11;
        abstractC18971c.mo92185j();
        boolean z11 = false;
        PointF pointFM90847e = null;
        PointF pointFM90847e2 = null;
        PointF pointF3 = null;
        T tMo90784a = null;
        PointF pointF4 = null;
        PointF pointF5 = null;
        PointF pointF6 = null;
        PointF pointFM90847e3 = null;
        PointF pointFM90847e4 = null;
        float fMo92175D = LlmConfig.TEMPERATURE_MIN;
        T tMo90784a2 = null;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95142c)) {
                case 0:
                    fMo92175D = (float) abstractC18971c.mo92175D();
                    break;
                case 1:
                    tMo90784a = interfaceC18726n0.mo90784a(abstractC18971c, f10);
                    break;
                case 2:
                    tMo90784a2 = interfaceC18726n0.mo90784a(abstractC18971c, f10);
                    break;
                case 3:
                    boolean z12 = z11;
                    if (abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_OBJECT) {
                        abstractC18971c.mo92185j();
                        float fMo92175D2 = LlmConfig.TEMPERATURE_MIN;
                        float fMo92175D3 = LlmConfig.TEMPERATURE_MIN;
                        float fMo92175D4 = LlmConfig.TEMPERATURE_MIN;
                        float fMo92175D5 = LlmConfig.TEMPERATURE_MIN;
                        while (abstractC18971c.mo92188m()) {
                            int iMo92181e0 = abstractC18971c.mo92181e0(f95143d);
                            if (iMo92181e0 == 0) {
                                pointF2 = pointF5;
                                AbstractC18971c.b bVarMo92179a0 = abstractC18971c.mo92179a0();
                                AbstractC18971c.b bVar = AbstractC18971c.b.NUMBER;
                                if (bVarMo92179a0 == bVar) {
                                    fMo92175D4 = (float) abstractC18971c.mo92175D();
                                    fMo92175D2 = fMo92175D4;
                                } else {
                                    abstractC18971c.mo92183g();
                                    fMo92175D2 = (float) abstractC18971c.mo92175D();
                                    fMo92175D4 = abstractC18971c.mo92179a0() == bVar ? (float) abstractC18971c.mo92175D() : fMo92175D2;
                                    abstractC18971c.mo92186k();
                                }
                            } else if (iMo92181e0 != 1) {
                                abstractC18971c.mo92184h0();
                            } else {
                                AbstractC18971c.b bVarMo92179a1 = abstractC18971c.mo92179a0();
                                AbstractC18971c.b bVar2 = AbstractC18971c.b.NUMBER;
                                if (bVarMo92179a1 == bVar2) {
                                    pointF2 = pointF5;
                                    fMo92175D5 = (float) abstractC18971c.mo92175D();
                                    fMo92175D3 = fMo92175D5;
                                } else {
                                    pointF2 = pointF5;
                                    abstractC18971c.mo92183g();
                                    fMo92175D3 = (float) abstractC18971c.mo92175D();
                                    fMo92175D5 = abstractC18971c.mo92179a0() == bVar2 ? (float) abstractC18971c.mo92175D() : fMo92175D3;
                                    abstractC18971c.mo92186k();
                                }
                            }
                            pointF5 = pointF2;
                        }
                        pointF3 = new PointF(fMo92175D2, fMo92175D3);
                        pointF4 = new PointF(fMo92175D4, fMo92175D5);
                        abstractC18971c.mo92187l();
                    } else {
                        pointFM90847e = C18731s.m90847e(abstractC18971c, f10);
                    }
                    z11 = z12;
                    break;
                case 4:
                    if (abstractC18971c.mo92179a0() != AbstractC18971c.b.BEGIN_OBJECT) {
                        pointFM90847e2 = C18731s.m90847e(abstractC18971c, f10);
                    } else {
                        abstractC18971c.mo92185j();
                        float f12 = LlmConfig.TEMPERATURE_MIN;
                        float f13 = LlmConfig.TEMPERATURE_MIN;
                        float fMo92175D6 = LlmConfig.TEMPERATURE_MIN;
                        float fMo92175D7 = LlmConfig.TEMPERATURE_MIN;
                        while (abstractC18971c.mo92188m()) {
                            int iMo92181e1 = abstractC18971c.mo92181e0(f95143d);
                            if (iMo92181e1 != 0) {
                                z10 = z11;
                                if (iMo92181e1 != 1) {
                                    abstractC18971c.mo92184h0();
                                } else {
                                    AbstractC18971c.b bVarMo92179a2 = abstractC18971c.mo92179a0();
                                    AbstractC18971c.b bVar3 = AbstractC18971c.b.NUMBER;
                                    if (bVarMo92179a2 == bVar3) {
                                        fMo92175D7 = (float) abstractC18971c.mo92175D();
                                        f13 = fMo92175D7;
                                    } else {
                                        abstractC18971c.mo92183g();
                                        PointF pointF7 = pointFM90847e3;
                                        float fMo92175D8 = (float) abstractC18971c.mo92175D();
                                        fMo92175D7 = abstractC18971c.mo92179a0() == bVar3 ? (float) abstractC18971c.mo92175D() : fMo92175D8;
                                        abstractC18971c.mo92186k();
                                        pointFM90847e3 = pointF7;
                                        f13 = fMo92175D8;
                                    }
                                }
                            } else {
                                z10 = z11;
                                PointF pointF8 = pointFM90847e3;
                                AbstractC18971c.b bVarMo92179a3 = abstractC18971c.mo92179a0();
                                AbstractC18971c.b bVar4 = AbstractC18971c.b.NUMBER;
                                if (bVarMo92179a3 == bVar4) {
                                    pointFM90847e3 = pointF8;
                                    fMo92175D6 = (float) abstractC18971c.mo92175D();
                                    f12 = fMo92175D6;
                                } else {
                                    pointFM90847e3 = pointF8;
                                    abstractC18971c.mo92183g();
                                    float fMo92175D9 = (float) abstractC18971c.mo92175D();
                                    if (abstractC18971c.mo92179a0() == bVar4) {
                                        f11 = fMo92175D9;
                                        fMo92175D6 = (float) abstractC18971c.mo92175D();
                                    } else {
                                        f11 = fMo92175D9;
                                        fMo92175D6 = f11;
                                    }
                                    abstractC18971c.mo92186k();
                                    f12 = f11;
                                }
                            }
                            z11 = z10;
                        }
                        PointF pointF9 = new PointF(f12, f13);
                        PointF pointF10 = new PointF(fMo92175D6, fMo92175D7);
                        abstractC18971c.mo92187l();
                        pointF6 = pointF10;
                        pointF5 = pointF9;
                    }
                    break;
                case 5:
                    z11 = abstractC18971c.mo92176F() == 1;
                    break;
                case 6:
                    pointFM90847e3 = C18731s.m90847e(abstractC18971c, f10);
                    break;
                case 7:
                    pointFM90847e4 = C18731s.m90847e(abstractC18971c, f10);
                    break;
                default:
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        boolean z13 = z11;
        PointF pointF11 = pointF5;
        abstractC18971c.mo92187l();
        if (z13) {
            interpolator = f95140a;
            t10 = tMo90784a;
        } else {
            if (pointFM90847e == null || pointFM90847e2 == null) {
                if (pointF3 == null || pointF4 == null || pointF11 == null || pointF6 == null) {
                    interpolatorM90851b = f95140a;
                } else {
                    interpolatorM90851b2 = m90851b(pointF3, pointF11);
                    interpolatorM90851b3 = m90851b(pointF4, pointF6);
                    t10 = tMo90784a2;
                    interpolator = null;
                }
                if (interpolatorM90851b2 != null || interpolatorM90851b3 == null) {
                    pointF = pointFM90847e4;
                    c19677a = new C19677a<>(c2547j, tMo90784a, t10, interpolator, fMo92175D, null);
                } else {
                    pointF = pointFM90847e4;
                    c19677a = new C19677a<>(c2547j, tMo90784a, t10, interpolatorM90851b2, interpolatorM90851b3, fMo92175D, null);
                }
                c19677a.f98326o = pointFM90847e3;
                c19677a.f98327p = pointF;
                return c19677a;
            }
            interpolatorM90851b = m90851b(pointFM90847e, pointFM90847e2);
            interpolator = interpolatorM90851b;
            t10 = tMo90784a2;
        }
        interpolatorM90851b2 = null;
        interpolatorM90851b3 = null;
        if (interpolatorM90851b2 != null) {
            pointF = pointFM90847e4;
            c19677a = new C19677a<>(c2547j, tMo90784a, t10, interpolator, fMo92175D, null);
        } else {
            pointF = pointFM90847e4;
            c19677a = new C19677a<>(c2547j, tMo90784a, t10, interpolator, fMo92175D, null);
        }
        c19677a.f98326o = pointFM90847e3;
        c19677a.f98327p = pointF;
        return c19677a;
    }

    /* JADX INFO: renamed from: f */
    public static <T> C19677a<T> m90855f(AbstractC18971c abstractC18971c, float f10, InterfaceC18726n0<T> interfaceC18726n0) throws IOException {
        return new C19677a<>(interfaceC18726n0.mo90784a(abstractC18971c, f10));
    }

    /* JADX INFO: renamed from: g */
    public static C20375m<WeakReference<Interpolator>> m90856g() {
        if (f95141b == null) {
            f95141b = new C20375m<>();
        }
        return f95141b;
    }

    /* JADX INFO: renamed from: h */
    public static void m90857h(int i10, WeakReference<Interpolator> weakReference) {
        synchronized (C18732t.class) {
            f95141b.m96054h(i10, weakReference);
        }
    }
}
