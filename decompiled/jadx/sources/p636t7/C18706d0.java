package p636t7;

import android.graphics.PointF;
import com.airbnb.lottie.C2547j;
import java.io.IOException;
import p554p7.C17401b;
import p554p7.C17405f;
import p554p7.InterfaceC17414o;
import p572q7.C17627l;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.d0 */
/* JADX INFO: loaded from: classes.dex */
public class C18706d0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95096a = AbstractC18971c.a.m92191a("nm", "p", "s", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static C17627l m90809a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        String strMo92178W = null;
        InterfaceC17414o<PointF, PointF> interfaceC17414oM90783b = null;
        C17405f c17405fM90806i = null;
        C17401b c17401bM90802e = null;
        boolean zMo92189n = false;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95096a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                interfaceC17414oM90783b = C18699a.m90783b(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 2) {
                c17405fM90806i = C18705d.m90806i(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 3) {
                c17401bM90802e = C18705d.m90802e(abstractC18971c, c2547j);
            } else if (iMo92181e0 != 4) {
                abstractC18971c.mo92184h0();
            } else {
                zMo92189n = abstractC18971c.mo92189n();
            }
        }
        return new C17627l(strMo92178W, interfaceC17414oM90783b, c17405fM90806i, c17401bM90802e, zMo92189n);
    }
}
