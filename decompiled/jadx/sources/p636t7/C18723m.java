package p636t7;

import com.airbnb.lottie.C2547j;
import com.baidu.navisdk.util.jar.style.StyleAttr;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.IOException;
import java.util.ArrayList;
import p509o7.C16696d;
import p572q7.C17632q;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.m */
/* JADX INFO: loaded from: classes.dex */
public class C18723m {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95127a = AbstractC18971c.a.m92191a("ch", MapBundleKey.OfflineMapKey.OFFLINE_TOTAL_SIZE, "w", StyleAttr.NAME_STYLE, "fFamily", "data");

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95128b = AbstractC18971c.a.m92191a("shapes");

    /* JADX INFO: renamed from: a */
    public static C16696d m90832a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        ArrayList arrayList = new ArrayList();
        abstractC18971c.mo92185j();
        double dMo92175D = 0.0d;
        String strMo92178W = null;
        String strMo92178W2 = null;
        char cCharAt = 0;
        double dMo92175D2 = 0.0d;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95127a);
            if (iMo92181e0 == 0) {
                cCharAt = abstractC18971c.mo92178W().charAt(0);
            } else if (iMo92181e0 == 1) {
                dMo92175D2 = abstractC18971c.mo92175D();
            } else if (iMo92181e0 == 2) {
                dMo92175D = abstractC18971c.mo92175D();
            } else if (iMo92181e0 == 3) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 4) {
                strMo92178W2 = abstractC18971c.mo92178W();
            } else if (iMo92181e0 != 5) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                abstractC18971c.mo92185j();
                while (abstractC18971c.mo92188m()) {
                    if (abstractC18971c.mo92181e0(f95128b) != 0) {
                        abstractC18971c.mo92182f0();
                        abstractC18971c.mo92184h0();
                    } else {
                        abstractC18971c.mo92183g();
                        while (abstractC18971c.mo92188m()) {
                            arrayList.add((C17632q) C18713h.m90817a(abstractC18971c, c2547j));
                        }
                        abstractC18971c.mo92186k();
                    }
                }
                abstractC18971c.mo92187l();
            }
        }
        abstractC18971c.mo92187l();
        return new C16696d(arrayList, cCharAt, dMo92175D2, dMo92175D, strMo92178W, strMo92178W2);
    }
}
