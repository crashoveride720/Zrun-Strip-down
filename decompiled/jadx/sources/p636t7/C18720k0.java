package p636t7;

import com.airbnb.lottie.C2547j;
import java.io.IOException;
import p554p7.C17407h;
import p572q7.C17633r;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.k0 */
/* JADX INFO: loaded from: classes.dex */
public class C18720k0 {

    /* JADX INFO: renamed from: a */
    public static AbstractC18971c.a f95123a = AbstractC18971c.a.m92191a("nm", "ind", "ks", "hd");

    /* JADX INFO: renamed from: a */
    public static C17633r m90829a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        String strMo92178W = null;
        int iMo92176F = 0;
        boolean zMo92189n = false;
        C17407h c17407hM90808k = null;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95123a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                iMo92176F = abstractC18971c.mo92176F();
            } else if (iMo92181e0 == 2) {
                c17407hM90808k = C18705d.m90808k(abstractC18971c, c2547j);
            } else if (iMo92181e0 != 3) {
                abstractC18971c.mo92184h0();
            } else {
                zMo92189n = abstractC18971c.mo92189n();
            }
        }
        return new C17633r(strMo92178W, iMo92176F, c17407hM90808k, zMo92189n);
    }
}
