package p636t7;

import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p554p7.C17401b;
import p554p7.C17402c;
import p554p7.C17403d;
import p554p7.C17405f;
import p572q7.C17621f;
import p572q7.C17634s;
import p572q7.EnumC17622g;
import p652u7.AbstractC18971c;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.q */
/* JADX INFO: loaded from: classes.dex */
public class C18729q {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95134a = AbstractC18971c.a.m92191a("nm", "g", "o", C11807bt.f67031aO, "s", "e", "w", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95135b = AbstractC18971c.a.m92191a("p", "k");

    /* JADX INFO: renamed from: c */
    public static final AbstractC18971c.a f95136c = AbstractC18971c.a.m92191a("n", C11807bt.f67027aK);

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0027. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    public static C17621f m90841a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        C17403d c17403d;
        ArrayList arrayList = new ArrayList();
        EnumC17622g enumC17622g = null;
        String strMo92178W = null;
        C17402c c17402cM90804g = null;
        C17405f c17405fM90806i = null;
        C17405f c17405fM90806i2 = null;
        C17401b c17401bM90802e = null;
        C17634s.a aVar = null;
        C17634s.b bVar = null;
        C17401b c17401b = null;
        float fMo92175D = 0.0f;
        boolean zMo92189n = false;
        C17403d c17403dM90805h = null;
        while (abstractC18971c.mo92188m()) {
            EnumC17622g enumC17622g2 = enumC17622g;
            switch (abstractC18971c.mo92181e0(f95134a)) {
                case 0:
                    strMo92178W = abstractC18971c.mo92178W();
                    enumC17622g = enumC17622g2;
                    break;
                case 1:
                    c17403d = c17403dM90805h;
                    abstractC18971c.mo92185j();
                    int iMo92176F = -1;
                    while (abstractC18971c.mo92188m()) {
                        int iMo92181e0 = abstractC18971c.mo92181e0(f95135b);
                        if (iMo92181e0 == 0) {
                            iMo92176F = abstractC18971c.mo92176F();
                        } else if (iMo92181e0 != 1) {
                            abstractC18971c.mo92182f0();
                            abstractC18971c.mo92184h0();
                        } else {
                            c17402cM90804g = C18705d.m90804g(abstractC18971c, c2547j, iMo92176F);
                        }
                    }
                    abstractC18971c.mo92187l();
                    enumC17622g = enumC17622g2;
                    c17403dM90805h = c17403d;
                    break;
                case 2:
                    c17403dM90805h = C18705d.m90805h(abstractC18971c, c2547j);
                    enumC17622g = enumC17622g2;
                    break;
                case 3:
                    c17403d = c17403dM90805h;
                    enumC17622g = abstractC18971c.mo92176F() == 1 ? EnumC17622g.LINEAR : EnumC17622g.RADIAL;
                    c17403dM90805h = c17403d;
                    break;
                case 4:
                    c17405fM90806i = C18705d.m90806i(abstractC18971c, c2547j);
                    enumC17622g = enumC17622g2;
                    break;
                case 5:
                    c17405fM90806i2 = C18705d.m90806i(abstractC18971c, c2547j);
                    enumC17622g = enumC17622g2;
                    break;
                case 6:
                    c17401bM90802e = C18705d.m90802e(abstractC18971c, c2547j);
                    enumC17622g = enumC17622g2;
                    break;
                case 7:
                    c17403d = c17403dM90805h;
                    aVar = C17634s.a.values()[abstractC18971c.mo92176F() - 1];
                    enumC17622g = enumC17622g2;
                    c17403dM90805h = c17403d;
                    break;
                case 8:
                    c17403d = c17403dM90805h;
                    bVar = C17634s.b.values()[abstractC18971c.mo92176F() - 1];
                    enumC17622g = enumC17622g2;
                    c17403dM90805h = c17403d;
                    break;
                case 9:
                    c17403d = c17403dM90805h;
                    fMo92175D = (float) abstractC18971c.mo92175D();
                    enumC17622g = enumC17622g2;
                    c17403dM90805h = c17403d;
                    break;
                case 10:
                    zMo92189n = abstractC18971c.mo92189n();
                    enumC17622g = enumC17622g2;
                    break;
                case 11:
                    abstractC18971c.mo92183g();
                    while (abstractC18971c.mo92188m()) {
                        abstractC18971c.mo92185j();
                        String strMo92178W2 = null;
                        C17401b c17401bM90802e2 = null;
                        while (abstractC18971c.mo92188m()) {
                            int iMo92181e1 = abstractC18971c.mo92181e0(f95136c);
                            if (iMo92181e1 != 0) {
                                C17403d c17403d2 = c17403dM90805h;
                                if (iMo92181e1 != 1) {
                                    abstractC18971c.mo92182f0();
                                    abstractC18971c.mo92184h0();
                                } else {
                                    c17401bM90802e2 = C18705d.m90802e(abstractC18971c, c2547j);
                                }
                                c17403dM90805h = c17403d2;
                            } else {
                                strMo92178W2 = abstractC18971c.mo92178W();
                            }
                        }
                        C17403d c17403d3 = c17403dM90805h;
                        abstractC18971c.mo92187l();
                        if (strMo92178W2.equals("o")) {
                            c17401b = c17401bM90802e2;
                        } else {
                            if (strMo92178W2.equals("d") || strMo92178W2.equals("g")) {
                                c2547j.m10853u(true);
                                arrayList.add(c17401bM90802e2);
                            }
                            c17403dM90805h = c17403d3;
                        }
                        c17403dM90805h = c17403d3;
                    }
                    c17403d = c17403dM90805h;
                    abstractC18971c.mo92186k();
                    if (arrayList.size() == 1) {
                        arrayList.add((C17401b) arrayList.get(0));
                    }
                    enumC17622g = enumC17622g2;
                    c17403dM90805h = c17403d;
                    break;
                default:
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                    enumC17622g = enumC17622g2;
                    break;
            }
        }
        C17403d c17403d4 = c17403dM90805h;
        return new C17621f(strMo92178W, enumC17622g, c17402cM90804g, c17403d4 == null ? new C17403d(Collections.singletonList(new C19677a(100))) : c17403d4, c17405fM90806i, c17405fM90806i2, c17401bM90802e, aVar, bVar, fMo92175D, arrayList, c17401b, zMo92189n);
    }
}
