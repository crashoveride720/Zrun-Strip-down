package p636t7;

import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import p554p7.C17401b;
import p554p7.C17413n;
import p572q7.C17628m;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.e0 */
/* JADX INFO: loaded from: classes.dex */
public class C18708e0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95099a = AbstractC18971c.a.m92191a("nm", C11807bt.f67028aL, "o", "tr", "hd");

    /* JADX INFO: renamed from: a */
    public static C17628m m90812a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        String strMo92178W = null;
        C17401b c17401bM90803f = null;
        C17401b c17401bM90803f2 = null;
        C17413n c17413nM90796g = null;
        boolean zMo92189n = false;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95099a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                c17401bM90803f = C18705d.m90803f(abstractC18971c, c2547j, false);
            } else if (iMo92181e0 == 2) {
                c17401bM90803f2 = C18705d.m90803f(abstractC18971c, c2547j, false);
            } else if (iMo92181e0 == 3) {
                c17413nM90796g = C18703c.m90796g(abstractC18971c, c2547j);
            } else if (iMo92181e0 != 4) {
                abstractC18971c.mo92184h0();
            } else {
                zMo92189n = abstractC18971c.mo92189n();
            }
        }
        return new C17628m(strMo92178W, c17401bM90803f, c17401bM90803f2, c17413nM90796g, zMo92189n);
    }
}
