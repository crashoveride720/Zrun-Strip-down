package p636t7;

import android.graphics.PointF;
import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import p554p7.C17401b;
import p554p7.C17403d;
import p554p7.C17404e;
import p554p7.C17406g;
import p554p7.C17408i;
import p554p7.C17413n;
import p554p7.InterfaceC17414o;
import p652u7.AbstractC18971c;
import p697w7.C19677a;
import p697w7.C19680d;

/* JADX INFO: renamed from: t7.c */
/* JADX INFO: loaded from: classes.dex */
public class C18703c {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95093a = AbstractC18971c.a.m92191a(C11807bt.f67018aB, "p", "s", "rz", "r", "o", "so", "eo", "sk", "sa");

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95094b = AbstractC18971c.a.m92191a("k");

    /* JADX INFO: renamed from: a */
    public static boolean m90790a(C17404e c17404e) {
        if (c17404e != null) {
            return c17404e.mo85150c() && c17404e.mo85149b().get(0).f98313b.equals(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m90791b(InterfaceC17414o<PointF, PointF> interfaceC17414o) {
        if (interfaceC17414o != null) {
            return !(interfaceC17414o instanceof C17408i) && interfaceC17414o.mo85150c() && interfaceC17414o.mo85149b().get(0).f98313b.equals(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public static boolean m90792c(C17401b c17401b) {
        if (c17401b != null) {
            return c17401b.mo85150c() && ((Float) ((C19677a) c17401b.mo85149b().get(0)).f98313b).floatValue() == LlmConfig.TEMPERATURE_MIN;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static boolean m90793d(C17406g c17406g) {
        if (c17406g != null) {
            return c17406g.mo85150c() && ((C19680d) ((C19677a) c17406g.mo85149b().get(0)).f98313b).m94154a(1.0f, 1.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static boolean m90794e(C17401b c17401b) {
        if (c17401b != null) {
            return c17401b.mo85150c() && ((Float) ((C19677a) c17401b.mo85149b().get(0)).f98313b).floatValue() == LlmConfig.TEMPERATURE_MIN;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static boolean m90795f(C17401b c17401b) {
        if (c17401b != null) {
            return c17401b.mo85150c() && ((Float) ((C19677a) c17401b.mo85149b().get(0)).f98313b).floatValue() == LlmConfig.TEMPERATURE_MIN;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX INFO: renamed from: g */
    public static C17413n m90796g(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        C17401b c17401bM90803f;
        C2547j c2547j2 = c2547j;
        Float fValueOf = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        boolean z10 = abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_OBJECT;
        if (z10) {
            abstractC18971c.mo92185j();
        }
        C17401b c17401b = null;
        C17404e c17404eM90782a = null;
        InterfaceC17414o<PointF, PointF> interfaceC17414oM90783b = null;
        C17406g c17406gM90807j = null;
        C17401b c17401bM90803f2 = null;
        C17401b c17401bM90803f3 = null;
        C17403d c17403dM90805h = null;
        C17401b c17401bM90803f4 = null;
        C17401b c17401bM90803f5 = null;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95093a)) {
                case 0:
                    abstractC18971c.mo92185j();
                    while (abstractC18971c.mo92188m()) {
                        if (abstractC18971c.mo92181e0(f95094b) != 0) {
                            abstractC18971c.mo92182f0();
                            abstractC18971c.mo92184h0();
                        } else {
                            c17404eM90782a = C18699a.m90782a(abstractC18971c, c2547j);
                        }
                    }
                    abstractC18971c.mo92187l();
                    c2547j2 = c2547j;
                    break;
                case 1:
                    interfaceC17414oM90783b = C18699a.m90783b(abstractC18971c, c2547j);
                    c2547j2 = c2547j;
                    break;
                case 2:
                    c17406gM90807j = C18705d.m90807j(abstractC18971c, c2547j);
                    c2547j2 = c2547j;
                    break;
                case 3:
                    c2547j2.m10833a("Lottie doesn't support 3D layers.");
                    c17401bM90803f = C18705d.m90803f(abstractC18971c, c2547j2, false);
                    if (c17401bM90803f.mo85149b().isEmpty()) {
                        c17401bM90803f.mo85149b().add(new C19677a(c2547j2, fValueOf, fValueOf, null, LlmConfig.TEMPERATURE_MIN, Float.valueOf(c2547j2.m10838f())));
                    } else if (((C19677a) c17401bM90803f.mo85149b().get(0)).f98313b == 0) {
                        c17401bM90803f.mo85149b().set(0, new C19677a(c2547j, fValueOf, fValueOf, null, LlmConfig.TEMPERATURE_MIN, Float.valueOf(c2547j.m10838f())));
                    }
                    c2547j2 = c2547j;
                    c17401b = c17401bM90803f;
                    break;
                case 4:
                    c17401bM90803f = C18705d.m90803f(abstractC18971c, c2547j2, false);
                    if (c17401bM90803f.mo85149b().isEmpty()) {
                        c17401bM90803f.mo85149b().add(new C19677a(c2547j2, fValueOf, fValueOf, null, LlmConfig.TEMPERATURE_MIN, Float.valueOf(c2547j2.m10838f())));
                    } else if (((C19677a) c17401bM90803f.mo85149b().get(0)).f98313b == 0) {
                        c17401bM90803f.mo85149b().set(0, new C19677a(c2547j, fValueOf, fValueOf, null, LlmConfig.TEMPERATURE_MIN, Float.valueOf(c2547j.m10838f())));
                    }
                    c2547j2 = c2547j;
                    c17401b = c17401bM90803f;
                    break;
                case 5:
                    c17403dM90805h = C18705d.m90805h(abstractC18971c, c2547j);
                    break;
                case 6:
                    c17401bM90803f4 = C18705d.m90803f(abstractC18971c, c2547j2, false);
                    break;
                case 7:
                    c17401bM90803f5 = C18705d.m90803f(abstractC18971c, c2547j2, false);
                    break;
                case 8:
                    c17401bM90803f2 = C18705d.m90803f(abstractC18971c, c2547j2, false);
                    break;
                case 9:
                    c17401bM90803f3 = C18705d.m90803f(abstractC18971c, c2547j2, false);
                    break;
                default:
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        if (z10) {
            abstractC18971c.mo92187l();
        }
        C17404e c17404e = m90790a(c17404eM90782a) ? null : c17404eM90782a;
        if (m90791b(interfaceC17414oM90783b)) {
            interfaceC17414oM90783b = null;
        }
        return new C17413n(c17404e, interfaceC17414oM90783b, m90793d(c17406gM90807j) ? null : c17406gM90807j, m90792c(c17401b) ? null : c17401b, c17403dM90805h, c17401bM90803f4, c17401bM90803f5, m90795f(c17401bM90803f2) ? null : c17401bM90803f2, m90794e(c17401bM90803f3) ? null : c17401bM90803f3);
    }
}
