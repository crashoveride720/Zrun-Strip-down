package p636t7;

import com.airbnb.lottie.C2547j;
import java.io.IOException;
import p554p7.C17401b;
import p572q7.C17635t;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.m0 */
/* JADX INFO: loaded from: classes.dex */
public class C18724m0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95129a = AbstractC18971c.a.m92191a("s", "e", "o", "nm", "m", "hd");

    /* JADX INFO: renamed from: a */
    public static C17635t m90833a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        String strMo92178W = null;
        C17635t.a aVarM86136b = null;
        C17401b c17401bM90803f = null;
        C17401b c17401bM90803f2 = null;
        C17401b c17401bM90803f3 = null;
        boolean zMo92189n = false;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95129a);
            if (iMo92181e0 == 0) {
                c17401bM90803f = C18705d.m90803f(abstractC18971c, c2547j, false);
            } else if (iMo92181e0 == 1) {
                c17401bM90803f2 = C18705d.m90803f(abstractC18971c, c2547j, false);
            } else if (iMo92181e0 == 2) {
                c17401bM90803f3 = C18705d.m90803f(abstractC18971c, c2547j, false);
            } else if (iMo92181e0 == 3) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 4) {
                aVarM86136b = C17635t.a.m86136b(abstractC18971c.mo92176F());
            } else if (iMo92181e0 != 5) {
                abstractC18971c.mo92184h0();
            } else {
                zMo92189n = abstractC18971c.mo92189n();
            }
        }
        return new C17635t(strMo92178W, aVarM86136b, c17401bM90803f, c17401bM90803f2, c17401bM90803f3, zMo92189n);
    }
}
