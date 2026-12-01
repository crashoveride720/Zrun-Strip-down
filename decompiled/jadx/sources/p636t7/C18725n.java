package p636t7;

import java.io.IOException;
import p509o7.C16695c;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.n */
/* JADX INFO: loaded from: classes.dex */
public class C18725n {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95130a = AbstractC18971c.a.m92191a("fFamily", "fName", "fStyle", "ascent");

    /* JADX INFO: renamed from: a */
    public static C16695c m90834a(AbstractC18971c abstractC18971c) throws IOException {
        abstractC18971c.mo92185j();
        String strMo92178W = null;
        String strMo92178W2 = null;
        float fMo92175D = 0.0f;
        String strMo92178W3 = null;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95130a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 1) {
                strMo92178W3 = abstractC18971c.mo92178W();
            } else if (iMo92181e0 == 2) {
                strMo92178W2 = abstractC18971c.mo92178W();
            } else if (iMo92181e0 != 3) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                fMo92175D = (float) abstractC18971c.mo92175D();
            }
        }
        abstractC18971c.mo92187l();
        return new C16695c(strMo92178W, strMo92178W3, strMo92178W2, fMo92175D);
    }
}
