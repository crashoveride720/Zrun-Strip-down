package p636t7;

import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import p554p7.C17400a;
import p554p7.C17401b;
import p554p7.C17403d;
import p572q7.C17634s;
import p652u7.AbstractC18971c;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.l0 */
/* JADX INFO: loaded from: classes.dex */
public class C18722l0 {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95125a = AbstractC18971c.a.m92191a("nm", C11807bt.f67028aL, "w", "o", "lc", "lj", "ml", "hd", "d");

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95126b = AbstractC18971c.a.m92191a("n", C11807bt.f67027aK);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static C17634s m90831a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        ArrayList arrayList = new ArrayList();
        String strMo92178W = null;
        C17634s.a aVar = null;
        C17634s.b bVar = null;
        Object obj = null;
        C17400a c17400aM90800c = null;
        C17401b c17401bM90802e = null;
        String str = null;
        float fMo92175D = 0.0f;
        boolean zMo92189n = false;
        C17403d c17403d = null;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95125a)) {
                case 0:
                    strMo92178W = abstractC18971c.mo92178W();
                    break;
                case 1:
                    c17400aM90800c = C18705d.m90800c(abstractC18971c, c2547j);
                    break;
                case 2:
                    c17401bM90802e = C18705d.m90802e(abstractC18971c, c2547j);
                    break;
                case 3:
                    c17403d = C18705d.m90805h(abstractC18971c, c2547j);
                    break;
                case 4:
                    aVar = C17634s.a.values()[abstractC18971c.mo92176F() - 1];
                    break;
                case 5:
                    bVar = C17634s.b.values()[abstractC18971c.mo92176F() - 1];
                    break;
                case 6:
                    fMo92175D = (float) abstractC18971c.mo92175D();
                    break;
                case 7:
                    zMo92189n = abstractC18971c.mo92189n();
                    break;
                case 8:
                    abstractC18971c.mo92183g();
                    while (abstractC18971c.mo92188m()) {
                        abstractC18971c.mo92185j();
                        String strMo92178W2 = str;
                        Object objM90802e = strMo92178W2;
                        while (abstractC18971c.mo92188m()) {
                            int iMo92181e0 = abstractC18971c.mo92181e0(f95126b);
                            if (iMo92181e0 == 0) {
                                strMo92178W2 = abstractC18971c.mo92178W();
                            } else if (iMo92181e0 != 1) {
                                abstractC18971c.mo92182f0();
                                abstractC18971c.mo92184h0();
                            } else {
                                objM90802e = C18705d.m90802e(abstractC18971c, c2547j);
                            }
                        }
                        abstractC18971c.mo92187l();
                        strMo92178W2.getClass();
                        switch (strMo92178W2) {
                            case "d":
                            case "g":
                                c2547j.m10853u(true);
                                arrayList.add(objM90802e);
                                break;
                            case "o":
                                obj = objM90802e;
                                break;
                        }
                        str = null;
                    }
                    abstractC18971c.mo92186k();
                    if (arrayList.size() == 1) {
                        arrayList.add((C17401b) arrayList.get(0));
                    }
                    break;
                default:
                    abstractC18971c.mo92184h0();
                    continue;
            }
            str = null;
        }
        if (c17403d == null) {
            c17403d = new C17403d(Collections.singletonList(new C19677a(100)));
        }
        if (aVar == null) {
            aVar = C17634s.a.BUTT;
        }
        if (bVar == null) {
            bVar = C17634s.b.MITER;
        }
        return new C17634s(strMo92178W, obj, arrayList, c17400aM90800c, c17403d, c17401bM90802e, aVar, bVar, fMo92175D, zMo92189n);
    }
}
