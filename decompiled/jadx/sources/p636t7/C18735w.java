package p636t7;

import android.graphics.Rect;
import com.airbnb.lottie.C2547j;
import com.airbnb.lottie.C2552l0;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p509o7.C16695c;
import p509o7.C16696d;
import p509o7.C16700h;
import p598r7.C18017e;
import p652u7.AbstractC18971c;
import p676v7.C19220e;
import p676v7.C19239x;
import p743y0.C20371i;
import p743y0.C20375m;

/* JADX INFO: renamed from: t7.w */
/* JADX INFO: loaded from: classes.dex */
public class C18735w {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95149a = AbstractC18971c.a.m92191a("w", C11807bt.f67029aM, "ip", "op", "fr", C11807bt.f67027aK, "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: b */
    public static AbstractC18971c.a f95150b = AbstractC18971c.a.m92191a("id", "layers", "w", C11807bt.f67029aM, "p", C11807bt.f67030aN);

    /* JADX INFO: renamed from: c */
    public static final AbstractC18971c.a f95151c = AbstractC18971c.a.m92191a("list");

    /* JADX INFO: renamed from: d */
    public static final AbstractC18971c.a f95152d = AbstractC18971c.a.m92191a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* JADX INFO: renamed from: a */
    public static C2547j m90862a(AbstractC18971c abstractC18971c) throws IOException {
        abstractC18971c = abstractC18971c;
        float fM92871e = C19239x.m92871e();
        C20371i<C18017e> c20371i = new C20371i<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C20375m<C16696d> c20375m = new C20375m<>();
        C2547j c2547j = new C2547j();
        abstractC18971c.mo92185j();
        float fMo92175D = LlmConfig.TEMPERATURE_MIN;
        float fMo92175D2 = 0.0f;
        float fMo92175D3 = 0.0f;
        int iMo92175D = 0;
        int iMo92175D2 = 0;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95149a)) {
                case 0:
                    iMo92175D2 = (int) abstractC18971c.mo92175D();
                    fM92871e = fM92871e;
                    break;
                case 1:
                    iMo92175D = (int) abstractC18971c.mo92175D();
                    fM92871e = fM92871e;
                    break;
                case 2:
                    fMo92175D = (float) abstractC18971c.mo92175D();
                    fM92871e = fM92871e;
                    break;
                case 3:
                    fMo92175D2 = ((float) abstractC18971c.mo92175D()) - 0.01f;
                    fM92871e = fM92871e;
                    break;
                case 4:
                    fMo92175D3 = (float) abstractC18971c.mo92175D();
                    fM92871e = fM92871e;
                    break;
                case 5:
                    String[] strArrSplit = abstractC18971c.mo92178W().split("\\.");
                    if (!C19239x.m92876j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c2547j.m10833a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    break;
                case 6:
                    m90866e(abstractC18971c, c2547j, arrayList, c20371i);
                    break;
                case 7:
                    m90863b(abstractC18971c, c2547j, map, map2);
                    break;
                case 8:
                    m90865d(abstractC18971c, map3);
                    break;
                case 9:
                    m90864c(abstractC18971c, c2547j, c20375m);
                    break;
                case 10:
                    m90867f(abstractC18971c, arrayList2);
                    break;
                default:
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                    break;
            }
        }
        float f10 = fM92871e;
        c2547j.m10851s(new Rect(0, 0, (int) (iMo92175D2 * f10), (int) (iMo92175D * f10)), fMo92175D, fMo92175D2, fMo92175D3, arrayList, c20371i, map, map2, C19239x.m92871e(), c20375m, map3, arrayList2, iMo92175D2, iMo92175D);
        return c2547j;
    }

    /* JADX INFO: renamed from: b */
    public static void m90863b(AbstractC18971c abstractC18971c, C2547j c2547j, Map<String, List<C18017e>> map, Map<String, C2552l0> map2) throws IOException {
        abstractC18971c.mo92183g();
        while (abstractC18971c.mo92188m()) {
            ArrayList arrayList = new ArrayList();
            C20371i c20371i = new C20371i();
            abstractC18971c.mo92185j();
            int iMo92176F = 0;
            int iMo92176F2 = 0;
            String strMo92178W = null;
            String strMo92178W2 = null;
            String strMo92178W3 = null;
            while (abstractC18971c.mo92188m()) {
                int iMo92181e0 = abstractC18971c.mo92181e0(f95150b);
                if (iMo92181e0 == 0) {
                    strMo92178W = abstractC18971c.mo92178W();
                } else if (iMo92181e0 == 1) {
                    abstractC18971c.mo92183g();
                    while (abstractC18971c.mo92188m()) {
                        C18017e c18017eM90861b = C18734v.m90861b(abstractC18971c, c2547j);
                        c20371i.m96028i(c18017eM90861b.m87835e(), c18017eM90861b);
                        arrayList.add(c18017eM90861b);
                    }
                    abstractC18971c.mo92186k();
                } else if (iMo92181e0 == 2) {
                    iMo92176F = abstractC18971c.mo92176F();
                } else if (iMo92181e0 == 3) {
                    iMo92176F2 = abstractC18971c.mo92176F();
                } else if (iMo92181e0 == 4) {
                    strMo92178W2 = abstractC18971c.mo92178W();
                } else if (iMo92181e0 != 5) {
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                } else {
                    strMo92178W3 = abstractC18971c.mo92178W();
                }
            }
            abstractC18971c.mo92187l();
            if (strMo92178W2 != null) {
                C2552l0 c2552l0 = new C2552l0(iMo92176F, iMo92176F2, strMo92178W, strMo92178W2, strMo92178W3);
                map2.put(c2552l0.m10862e(), c2552l0);
            } else {
                map.put(strMo92178W, arrayList);
            }
        }
        abstractC18971c.mo92186k();
    }

    /* JADX INFO: renamed from: c */
    public static void m90864c(AbstractC18971c abstractC18971c, C2547j c2547j, C20375m<C16696d> c20375m) throws IOException {
        abstractC18971c.mo92183g();
        while (abstractC18971c.mo92188m()) {
            C16696d c16696dM90832a = C18723m.m90832a(abstractC18971c, c2547j);
            c20375m.m96054h(c16696dM90832a.hashCode(), c16696dM90832a);
        }
        abstractC18971c.mo92186k();
    }

    /* JADX INFO: renamed from: d */
    public static void m90865d(AbstractC18971c abstractC18971c, Map<String, C16695c> map) throws IOException {
        abstractC18971c.mo92185j();
        while (abstractC18971c.mo92188m()) {
            if (abstractC18971c.mo92181e0(f95151c) != 0) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                abstractC18971c.mo92183g();
                while (abstractC18971c.mo92188m()) {
                    C16695c c16695cM90834a = C18725n.m90834a(abstractC18971c);
                    map.put(c16695cM90834a.m83553b(), c16695cM90834a);
                }
                abstractC18971c.mo92186k();
            }
        }
        abstractC18971c.mo92187l();
    }

    /* JADX INFO: renamed from: e */
    public static void m90866e(AbstractC18971c abstractC18971c, C2547j c2547j, List<C18017e> list, C20371i<C18017e> c20371i) throws IOException {
        abstractC18971c.mo92183g();
        int i10 = 0;
        while (abstractC18971c.mo92188m()) {
            C18017e c18017eM90861b = C18734v.m90861b(abstractC18971c, c2547j);
            if (c18017eM90861b.m87837g() == C18017e.a.IMAGE) {
                i10++;
            }
            list.add(c18017eM90861b);
            c20371i.m96028i(c18017eM90861b.m87835e(), c18017eM90861b);
            if (i10 > 4) {
                C19220e.m92798c("You have " + i10 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        abstractC18971c.mo92186k();
    }

    /* JADX INFO: renamed from: f */
    public static void m90867f(AbstractC18971c abstractC18971c, List<C16700h> list) throws IOException {
        abstractC18971c.mo92183g();
        while (abstractC18971c.mo92188m()) {
            abstractC18971c.mo92185j();
            float fMo92175D = LlmConfig.TEMPERATURE_MIN;
            String strMo92178W = null;
            float fMo92175D2 = 0.0f;
            while (abstractC18971c.mo92188m()) {
                int iMo92181e0 = abstractC18971c.mo92181e0(f95152d);
                if (iMo92181e0 == 0) {
                    strMo92178W = abstractC18971c.mo92178W();
                } else if (iMo92181e0 == 1) {
                    fMo92175D = (float) abstractC18971c.mo92175D();
                } else if (iMo92181e0 != 2) {
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                } else {
                    fMo92175D2 = (float) abstractC18971c.mo92175D();
                }
            }
            abstractC18971c.mo92187l();
            list.add(new C16700h(strMo92178W, fMo92175D, fMo92175D2));
        }
        abstractC18971c.mo92186k();
    }
}
