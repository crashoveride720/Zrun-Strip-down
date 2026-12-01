package p636t7;

import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import java.io.IOException;
import p554p7.C17400a;
import p554p7.C17401b;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.k */
/* JADX INFO: loaded from: classes.dex */
public class C18719k {

    /* JADX INFO: renamed from: f */
    public static final AbstractC18971c.a f95116f = AbstractC18971c.a.m92191a("ef");

    /* JADX INFO: renamed from: g */
    public static final AbstractC18971c.a f95117g = AbstractC18971c.a.m92191a("nm", C11807bt.f67027aK);

    /* JADX INFO: renamed from: a */
    public C17400a f95118a;

    /* JADX INFO: renamed from: b */
    public C17401b f95119b;

    /* JADX INFO: renamed from: c */
    public C17401b f95120c;

    /* JADX INFO: renamed from: d */
    public C17401b f95121d;

    /* JADX INFO: renamed from: e */
    public C17401b f95122e;

    /* JADX INFO: renamed from: a */
    public final void m90827a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        abstractC18971c.mo92185j();
        String strMo92178W = "";
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95117g);
            if (iMo92181e0 != 0) {
                if (iMo92181e0 == 1) {
                    strMo92178W.getClass();
                    switch (strMo92178W) {
                        case "Distance":
                            this.f95121d = C18705d.m90802e(abstractC18971c, c2547j);
                            break;
                        case "Opacity":
                            this.f95119b = C18705d.m90803f(abstractC18971c, c2547j, false);
                            break;
                        case "Direction":
                            this.f95120c = C18705d.m90803f(abstractC18971c, c2547j, false);
                            break;
                        case "Shadow Color":
                            this.f95118a = C18705d.m90800c(abstractC18971c, c2547j);
                            break;
                        case "Softness":
                            this.f95122e = C18705d.m90802e(abstractC18971c, c2547j);
                            break;
                        default:
                            abstractC18971c.mo92184h0();
                            break;
                    }
                } else {
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                }
            } else {
                strMo92178W = abstractC18971c.mo92178W();
            }
        }
        abstractC18971c.mo92187l();
    }

    /* JADX INFO: renamed from: b */
    public C18717j m90828b(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        C17401b c17401b;
        C17401b c17401b2;
        C17401b c17401b3;
        C17401b c17401b4;
        while (abstractC18971c.mo92188m()) {
            if (abstractC18971c.mo92181e0(f95116f) != 0) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                abstractC18971c.mo92183g();
                while (abstractC18971c.mo92188m()) {
                    m90827a(abstractC18971c, c2547j);
                }
                abstractC18971c.mo92186k();
            }
        }
        C17400a c17400a = this.f95118a;
        if (c17400a == null || (c17401b = this.f95119b) == null || (c17401b2 = this.f95120c) == null || (c17401b3 = this.f95121d) == null || (c17401b4 = this.f95122e) == null) {
            return null;
        }
        return new C18717j(c17400a, c17401b, c17401b2, c17401b3, c17401b4);
    }
}
