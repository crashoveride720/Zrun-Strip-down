package p636t7;

import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import p572q7.C17616a;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.e */
/* JADX INFO: loaded from: classes.dex */
public class C18707e {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95097a = AbstractC18971c.a.m92191a("ef");

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95098b = AbstractC18971c.a.m92191a("ty", C11807bt.f67027aK);

    /* JADX INFO: renamed from: a */
    public static C17616a m90810a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        abstractC18971c.mo92185j();
        C17616a c17616a = null;
        while (true) {
            boolean z10 = false;
            while (true) {
                if (!abstractC18971c.mo92188m()) {
                    abstractC18971c.mo92187l();
                    return c17616a;
                }
                int iMo92181e0 = abstractC18971c.mo92181e0(f95098b);
                if (iMo92181e0 != 0) {
                    if (iMo92181e0 != 1) {
                        abstractC18971c.mo92182f0();
                        abstractC18971c.mo92184h0();
                    } else if (z10) {
                        c17616a = new C17616a(C18705d.m90802e(abstractC18971c, c2547j));
                    } else {
                        abstractC18971c.mo92184h0();
                    }
                } else if (abstractC18971c.mo92176F() == 0) {
                    z10 = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static C17616a m90811b(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        C17616a c17616a = null;
        while (abstractC18971c.mo92188m()) {
            if (abstractC18971c.mo92181e0(f95097a) != 0) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                abstractC18971c.mo92183g();
                while (abstractC18971c.mo92188m()) {
                    C17616a c17616aM90810a = m90810a(abstractC18971c, c2547j);
                    if (c17616aM90810a != null) {
                        c17616a = c17616aM90810a;
                    }
                }
                abstractC18971c.mo92186k();
            }
        }
        return c17616a;
    }
}
