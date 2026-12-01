package p636t7;

import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import java.util.Collections;
import p554p7.C17400a;
import p554p7.C17401b;
import p554p7.C17403d;
import p554p7.C17410k;
import p554p7.C17411l;
import p554p7.C17412m;
import p572q7.EnumC17636u;
import p652u7.AbstractC18971c;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.b */
/* JADX INFO: loaded from: classes.dex */
public class C18701b {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95089a = AbstractC18971c.a.m92191a("s", C11807bt.f67018aB);

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95090b = AbstractC18971c.a.m92191a("s", "e", "o", "r");

    /* JADX INFO: renamed from: c */
    public static final AbstractC18971c.a f95091c = AbstractC18971c.a.m92191a("fc", "sc", "sw", C11807bt.f67031aO, "o");

    /* JADX INFO: renamed from: a */
    public static C17410k m90786a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        abstractC18971c.mo92185j();
        C17412m c17412mM90788c = null;
        C17411l c17411lM90787b = null;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95089a);
            if (iMo92181e0 == 0) {
                c17411lM90787b = m90787b(abstractC18971c, c2547j);
            } else if (iMo92181e0 != 1) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                c17412mM90788c = m90788c(abstractC18971c, c2547j);
            }
        }
        abstractC18971c.mo92187l();
        return new C17410k(c17412mM90788c, c17411lM90787b);
    }

    /* JADX INFO: renamed from: b */
    public static C17411l m90787b(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        abstractC18971c.mo92185j();
        C17403d c17403d = null;
        C17403d c17403dM90805h = null;
        C17403d c17403dM90805h2 = null;
        EnumC17636u enumC17636u = null;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95090b);
            if (iMo92181e0 == 0) {
                c17403d = C18705d.m90805h(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 1) {
                c17403dM90805h = C18705d.m90805h(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 2) {
                c17403dM90805h2 = C18705d.m90805h(abstractC18971c, c2547j);
            } else if (iMo92181e0 != 3) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                int iMo92176F = abstractC18971c.mo92176F();
                if (iMo92176F == 1 || iMo92176F == 2) {
                    enumC17636u = iMo92176F == 1 ? EnumC17636u.PERCENT : EnumC17636u.INDEX;
                } else {
                    c2547j.m10833a("Unsupported text range units: " + iMo92176F);
                    enumC17636u = EnumC17636u.INDEX;
                }
            }
        }
        abstractC18971c.mo92187l();
        if (c17403d == null && c17403dM90805h != null) {
            c17403d = new C17403d(Collections.singletonList(new C19677a(0)));
        }
        return new C17411l(c17403d, c17403dM90805h, c17403dM90805h2, enumC17636u);
    }

    /* JADX INFO: renamed from: c */
    public static C17412m m90788c(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        abstractC18971c.mo92185j();
        C17400a c17400aM90800c = null;
        C17400a c17400aM90800c2 = null;
        C17401b c17401bM90802e = null;
        C17401b c17401bM90802e2 = null;
        C17403d c17403dM90805h = null;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95091c);
            if (iMo92181e0 == 0) {
                c17400aM90800c = C18705d.m90800c(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 1) {
                c17400aM90800c2 = C18705d.m90800c(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 2) {
                c17401bM90802e = C18705d.m90802e(abstractC18971c, c2547j);
            } else if (iMo92181e0 == 3) {
                c17401bM90802e2 = C18705d.m90802e(abstractC18971c, c2547j);
            } else if (iMo92181e0 != 4) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                c17403dM90805h = C18705d.m90805h(abstractC18971c, c2547j);
            }
        }
        abstractC18971c.mo92187l();
        return new C17412m(c17400aM90800c, c17400aM90800c2, c17401bM90802e, c17401bM90802e2, c17403dM90805h);
    }
}
