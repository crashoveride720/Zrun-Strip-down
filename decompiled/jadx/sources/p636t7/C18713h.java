package p636t7;

import com.airbnb.lottie.C2547j;
import java.io.IOException;
import p572q7.InterfaceC17618c;
import p652u7.AbstractC18971c;
import p676v7.C19220e;

/* JADX INFO: renamed from: t7.h */
/* JADX INFO: loaded from: classes.dex */
public class C18713h {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95104a = AbstractC18971c.a.m92191a("ty", "d");

    /* JADX INFO: renamed from: a */
    public static InterfaceC17618c m90817a(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        InterfaceC17618c interfaceC17618cM90813a;
        String strMo92178W;
        abstractC18971c.mo92185j();
        byte b10 = 2;
        int iMo92176F = 2;
        while (true) {
            interfaceC17618cM90813a = null;
            if (!abstractC18971c.mo92188m()) {
                strMo92178W = null;
                break;
            }
            int iMo92181e0 = abstractC18971c.mo92181e0(f95104a);
            if (iMo92181e0 == 0) {
                strMo92178W = abstractC18971c.mo92178W();
                break;
            }
            if (iMo92181e0 != 1) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                iMo92176F = abstractC18971c.mo92176F();
            }
        }
        if (strMo92178W == null) {
            return null;
        }
        switch (strMo92178W.hashCode()) {
            case 3239:
                b10 = !strMo92178W.equals("el") ? (byte) -1 : (byte) 0;
                break;
            case 3270:
                b10 = !strMo92178W.equals("fl") ? (byte) -1 : (byte) 1;
                break;
            case 3295:
                if (!strMo92178W.equals("gf")) {
                    b10 = -1;
                }
                break;
            case 3307:
                b10 = !strMo92178W.equals("gr") ? (byte) -1 : (byte) 3;
                break;
            case 3308:
                b10 = !strMo92178W.equals("gs") ? (byte) -1 : (byte) 4;
                break;
            case 3488:
                b10 = !strMo92178W.equals("mm") ? (byte) -1 : (byte) 5;
                break;
            case 3633:
                b10 = !strMo92178W.equals("rc") ? (byte) -1 : (byte) 6;
                break;
            case 3634:
                b10 = !strMo92178W.equals("rd") ? (byte) -1 : (byte) 7;
                break;
            case 3646:
                b10 = !strMo92178W.equals("rp") ? (byte) -1 : (byte) 8;
                break;
            case 3669:
                b10 = !strMo92178W.equals("sh") ? (byte) -1 : (byte) 9;
                break;
            case 3679:
                b10 = !strMo92178W.equals("sr") ? (byte) -1 : (byte) 10;
                break;
            case 3681:
                b10 = !strMo92178W.equals("st") ? (byte) -1 : (byte) 11;
                break;
            case 3705:
                b10 = !strMo92178W.equals("tm") ? (byte) -1 : (byte) 12;
                break;
            case 3710:
                b10 = !strMo92178W.equals("tr") ? (byte) -1 : (byte) 13;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                interfaceC17618cM90813a = C18709f.m90813a(abstractC18971c, c2547j, iMo92176F);
                break;
            case 1:
                interfaceC17618cM90813a = C18716i0.m90820a(abstractC18971c, c2547j);
                break;
            case 2:
                interfaceC17618cM90813a = C18728p.m90840a(abstractC18971c, c2547j);
                break;
            case 3:
                interfaceC17618cM90813a = C18718j0.m90826a(abstractC18971c, c2547j);
                break;
            case 4:
                interfaceC17618cM90813a = C18729q.m90841a(abstractC18971c, c2547j);
                break;
            case 5:
                interfaceC17618cM90813a = C18737y.m90869a(abstractC18971c);
                c2547j.m10833a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                break;
            case 6:
                interfaceC17618cM90813a = C18706d0.m90809a(abstractC18971c, c2547j);
                break;
            case 7:
                interfaceC17618cM90813a = C18710f0.m90814a(abstractC18971c, c2547j);
                break;
            case 8:
                interfaceC17618cM90813a = C18708e0.m90812a(abstractC18971c, c2547j);
                break;
            case 9:
                interfaceC17618cM90813a = C18720k0.m90829a(abstractC18971c, c2547j);
                break;
            case 10:
                interfaceC17618cM90813a = C18704c0.m90797a(abstractC18971c, c2547j, iMo92176F);
                break;
            case 11:
                interfaceC17618cM90813a = C18722l0.m90831a(abstractC18971c, c2547j);
                break;
            case 12:
                interfaceC17618cM90813a = C18724m0.m90833a(abstractC18971c, c2547j);
                break;
            case 13:
                interfaceC17618cM90813a = C18703c.m90796g(abstractC18971c, c2547j);
                break;
            default:
                C19220e.m92798c("Unknown shape type ".concat(strMo92178W));
                break;
        }
        while (abstractC18971c.mo92188m()) {
            abstractC18971c.mo92184h0();
        }
        abstractC18971c.mo92187l();
        return interfaceC17618cM90813a;
    }
}
