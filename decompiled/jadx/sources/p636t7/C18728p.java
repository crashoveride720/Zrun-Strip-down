package p636t7;

import android.graphics.Path;
import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.Collections;
import p554p7.C17402c;
import p554p7.C17403d;
import p554p7.C17405f;
import p572q7.C17620e;
import p572q7.EnumC17622g;
import p652u7.AbstractC18971c;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.p */
/* JADX INFO: loaded from: classes.dex */
public class C18728p {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95132a = AbstractC18971c.a.m92191a("nm", "g", "o", C11807bt.f67031aO, "s", "e", "r", "hd");

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95133b = AbstractC18971c.a.m92191a("p", "k");

    /* JADX INFO: renamed from: a */
    public static C17620e m90840a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        C17403d c17403d = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strMo92178W = null;
        EnumC17622g enumC17622g = null;
        C17402c c17402cM90804g = null;
        C17405f c17405fM90806i = null;
        C17405f c17405fM90806i2 = null;
        boolean zMo92189n = false;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95132a)) {
                case 0:
                    strMo92178W = abstractC18971c.mo92178W();
                    break;
                case 1:
                    abstractC18971c.mo92185j();
                    int iMo92176F = -1;
                    while (abstractC18971c.mo92188m()) {
                        int iMo92181e0 = abstractC18971c.mo92181e0(f95133b);
                        if (iMo92181e0 == 0) {
                            iMo92176F = abstractC18971c.mo92176F();
                        } else if (iMo92181e0 != 1) {
                            abstractC18971c.mo92182f0();
                            abstractC18971c.mo92184h0();
                        } else {
                            c17402cM90804g = C18705d.m90804g(abstractC18971c, c2547j, iMo92176F);
                        }
                    }
                    abstractC18971c.mo92187l();
                    break;
                case 2:
                    c17403d = C18705d.m90805h(abstractC18971c, c2547j);
                    break;
                case 3:
                    enumC17622g = abstractC18971c.mo92176F() == 1 ? EnumC17622g.LINEAR : EnumC17622g.RADIAL;
                    break;
                case 4:
                    c17405fM90806i = C18705d.m90806i(abstractC18971c, c2547j);
                    break;
                case 5:
                    c17405fM90806i2 = C18705d.m90806i(abstractC18971c, c2547j);
                    break;
                case 6:
                    fillType = abstractC18971c.mo92176F() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo92189n = abstractC18971c.mo92189n();
                    break;
                default:
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        if (c17403d == null) {
            c17403d = new C17403d(Collections.singletonList(new C19677a(100)));
        }
        return new C17620e(strMo92178W, enumC17622g, fillType, c17402cM90804g, c17403d, c17405fM90806i, c17405fM90806i2, null, null, zMo92189n);
    }
}
