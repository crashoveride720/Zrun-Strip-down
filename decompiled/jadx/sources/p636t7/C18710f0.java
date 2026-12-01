package p636t7;

import com.airbnb.lottie.C2547j;
import java.io.IOException;
import p554p7.C17401b;
import p572q7.C17629n;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C18710f0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95101a = AbstractC18971c.a.m92191a("nm", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static C17629n m90814a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        boolean zMo92189n = false;
        String strMo92178W = null;
        C17401b c17401bM90803f = null;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95101a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                c17401bM90803f = C18705d.m90803f(abstractC18971c, c2547j, true);
            } else if (iMo92181e0 != 2) {
                abstractC18971c.mo92184h0();
            } else {
                zMo92189n = abstractC18971c.mo92189n();
            }
        }
        if (zMo92189n) {
            return null;
        }
        return new C17629n(strMo92178W, c17401bM90803f);
    }
}
