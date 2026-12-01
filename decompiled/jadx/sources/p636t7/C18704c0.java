package p636t7;

import android.graphics.PointF;
import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import p554p7.C17401b;
import p554p7.InterfaceC17414o;
import p572q7.C17626k;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.c0 */
/* JADX INFO: loaded from: classes.dex */
public class C18704c0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95095a = AbstractC18971c.a.m92191a("nm", "sy", "pt", "p", "r", "or", C11807bt.f67116x, "ir", C11807bt.f67047ae, "hd", "d");

    /* JADX INFO: renamed from: a */
    public static C17626k m90797a(AbstractC18971c abstractC18971c, C2547j c2547j, int i10) throws IOException {
        boolean zMo92189n = false;
        boolean z10 = i10 == 3;
        String strMo92178W = null;
        C17626k.a aVarM86085b = null;
        C17401b c17401bM90803f = null;
        InterfaceC17414o<PointF, PointF> interfaceC17414oM90783b = null;
        C17401b c17401bM90803f2 = null;
        C17401b c17401bM90802e = null;
        C17401b c17401bM90802e2 = null;
        C17401b c17401bM90803f3 = null;
        C17401b c17401bM90803f4 = null;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95095a)) {
                case 0:
                    strMo92178W = abstractC18971c.mo92178W();
                    break;
                case 1:
                    aVarM86085b = C17626k.a.m86085b(abstractC18971c.mo92176F());
                    break;
                case 2:
                    c17401bM90803f = C18705d.m90803f(abstractC18971c, c2547j, false);
                    break;
                case 3:
                    interfaceC17414oM90783b = C18699a.m90783b(abstractC18971c, c2547j);
                    break;
                case 4:
                    c17401bM90803f2 = C18705d.m90803f(abstractC18971c, c2547j, false);
                    break;
                case 5:
                    c17401bM90802e2 = C18705d.m90802e(abstractC18971c, c2547j);
                    break;
                case 6:
                    c17401bM90803f4 = C18705d.m90803f(abstractC18971c, c2547j, false);
                    break;
                case 7:
                    c17401bM90802e = C18705d.m90802e(abstractC18971c, c2547j);
                    break;
                case 8:
                    c17401bM90803f3 = C18705d.m90803f(abstractC18971c, c2547j, false);
                    break;
                case 9:
                    zMo92189n = abstractC18971c.mo92189n();
                    break;
                case 10:
                    z10 = abstractC18971c.mo92176F() == 3;
                    break;
                default:
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        return new C17626k(strMo92178W, aVarM86085b, c17401bM90803f, interfaceC17414oM90783b, c17401bM90803f2, c17401bM90802e, c17401bM90802e2, c17401bM90803f3, c17401bM90803f4, zMo92189n, z10);
    }
}
