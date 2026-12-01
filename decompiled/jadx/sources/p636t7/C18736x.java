package p636t7;

import com.airbnb.lottie.C2547j;
import java.io.IOException;
import p554p7.C17403d;
import p554p7.C17407h;
import p572q7.C17624i;
import p652u7.AbstractC18971c;
import p676v7.C19220e;

/* JADX INFO: renamed from: t7.x */
/* JADX INFO: loaded from: classes.dex */
public class C18736x {
    /* JADX INFO: renamed from: a */
    public static C17624i m90868a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        abstractC18971c.mo92185j();
        C17624i.a aVar = null;
        C17407h c17407hM90808k = null;
        C17403d c17403dM90805h = null;
        boolean zMo92189n = false;
        while (abstractC18971c.mo92188m()) {
            String strMo92177P = abstractC18971c.mo92177P();
            strMo92177P.getClass();
            switch (strMo92177P) {
                case "o":
                    c17403dM90805h = C18705d.m90805h(abstractC18971c, c2547j);
                    break;
                case "pt":
                    c17407hM90808k = C18705d.m90808k(abstractC18971c, c2547j);
                    break;
                case "inv":
                    zMo92189n = abstractC18971c.mo92189n();
                    break;
                case "mode":
                    String strMo92178W = abstractC18971c.mo92178W();
                    strMo92178W.getClass();
                    switch (strMo92178W) {
                        case "a":
                            aVar = C17624i.a.MASK_MODE_ADD;
                            break;
                        case "i":
                            c2547j.m10833a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            aVar = C17624i.a.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            aVar = C17624i.a.MASK_MODE_NONE;
                            break;
                        case "s":
                            aVar = C17624i.a.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            C19220e.m92798c("Unknown mask mode " + strMo92177P + ". Defaulting to Add.");
                            aVar = C17624i.a.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        abstractC18971c.mo92187l();
        return new C17624i(aVar, c17407hM90808k, c17403dM90805h, zMo92189n);
    }
}
