package p636t7;

import android.graphics.PointF;
import com.airbnb.lottie.C2547j;
import java.io.IOException;
import java.util.ArrayList;
import p554p7.C17401b;
import p554p7.C17404e;
import p554p7.C17408i;
import p554p7.InterfaceC17414o;
import p652u7.AbstractC18971c;
import p676v7.C19239x;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.a */
/* JADX INFO: loaded from: classes.dex */
public class C18699a {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95087a = AbstractC18971c.a.m92191a("k", "x", "y");

    /* JADX INFO: renamed from: a */
    public static C17404e m90782a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_ARRAY) {
            abstractC18971c.mo92183g();
            while (abstractC18971c.mo92188m()) {
                arrayList.add(C18738z.m90870a(abstractC18971c, c2547j));
            }
            abstractC18971c.mo92186k();
            C18733u.m90859b(arrayList);
        } else {
            arrayList.add(new C19677a(C18731s.m90847e(abstractC18971c, C19239x.m92871e())));
        }
        return new C17404e(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC17414o<PointF, PointF> m90783b(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        abstractC18971c.mo92185j();
        C17404e c17404eM90782a = null;
        C17401b c17401bM90802e = null;
        boolean z10 = false;
        C17401b c17401bM90802e2 = null;
        while (abstractC18971c.mo92179a0() != AbstractC18971c.b.END_OBJECT) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95087a);
            if (iMo92181e0 == 0) {
                c17404eM90782a = m90782a(abstractC18971c, c2547j);
            } else if (iMo92181e0 != 1) {
                if (iMo92181e0 != 2) {
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                } else if (abstractC18971c.mo92179a0() == AbstractC18971c.b.STRING) {
                    abstractC18971c.mo92184h0();
                    z10 = true;
                } else {
                    c17401bM90802e = C18705d.m90802e(abstractC18971c, c2547j);
                }
            } else if (abstractC18971c.mo92179a0() == AbstractC18971c.b.STRING) {
                abstractC18971c.mo92184h0();
                z10 = true;
            } else {
                c17401bM90802e2 = C18705d.m90802e(abstractC18971c, c2547j);
            }
        }
        abstractC18971c.mo92187l();
        if (z10) {
            c2547j.m10833a("Lottie doesn't support expressions.");
        }
        return c17404eM90782a != null ? c17404eM90782a : new C17408i(c17401bM90802e2, c17401bM90802e);
    }
}
