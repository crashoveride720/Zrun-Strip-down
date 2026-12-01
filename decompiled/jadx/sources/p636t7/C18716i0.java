package p636t7;

import android.graphics.Path;
import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.Collections;
import p554p7.C17400a;
import p554p7.C17403d;
import p572q7.C17631p;
import p652u7.AbstractC18971c;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.i0 */
/* JADX INFO: loaded from: classes.dex */
public class C18716i0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95109a = AbstractC18971c.a.m92191a("nm", C11807bt.f67028aL, "o", "fillEnabled", "r", "hd");

    /* JADX INFO: renamed from: a */
    public static C17631p m90820a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        C17403d c17403d = null;
        String strMo92178W = null;
        C17400a c17400aM90800c = null;
        boolean zMo92189n = false;
        boolean zMo92189n2 = false;
        int iMo92176F = 1;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95109a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                c17400aM90800c = C18705d.m90800c(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 2) {
                c17403d = C18705d.m90805h(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 3) {
                zMo92189n = abstractC18971c.mo92189n();
            } else if (iMo92181e0 == 4) {
                iMo92176F = abstractC18971c.mo92176F();
            } else if (iMo92181e0 != 5) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                zMo92189n2 = abstractC18971c.mo92189n();
            }
        }
        if (c17403d == null) {
            c17403d = new C17403d(Collections.singletonList(new C19677a(100)));
        }
        return new C17631p(strMo92178W, zMo92189n, iMo92176F == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c17400aM90800c, c17403d, zMo92189n2);
    }
}
