package p636t7;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.C2547j;
import com.umeng.analytics.pro.C11807bt;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p554p7.C17401b;
import p554p7.C17409j;
import p554p7.C17410k;
import p554p7.C17413n;
import p572q7.C17616a;
import p572q7.EnumC17623h;
import p572q7.InterfaceC17618c;
import p598r7.C18017e;
import p652u7.AbstractC18971c;
import p676v7.C19239x;
import p697w7.C19677a;

/* JADX INFO: renamed from: t7.v */
/* JADX INFO: loaded from: classes.dex */
public class C18734v {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95145a = AbstractC18971c.a.m92191a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", C11807bt.f67031aO, "ef", "sr", "st", "w", C11807bt.f67029aM, "ip", "op", "tm", "cl", "hd", "ao", "bm");

    /* JADX INFO: renamed from: b */
    public static final AbstractC18971c.a f95146b = AbstractC18971c.a.m92191a("d", C11807bt.f67018aB);

    /* JADX INFO: renamed from: c */
    public static final AbstractC18971c.a f95147c = AbstractC18971c.a.m92191a("ty", "nm");

    /* JADX INFO: renamed from: t7.v$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f95148a;

        static {
            int[] iArr = new int[C18017e.b.values().length];
            f95148a = iArr;
            try {
                iArr[C18017e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f95148a[C18017e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C18017e m90860a(C2547j c2547j) {
        Rect rectM10834b = c2547j.m10834b();
        List list = Collections.EMPTY_LIST;
        return new C18017e(list, c2547j, "__container", -1L, C18017e.a.PRE_COMP, -1L, null, list, new C17413n(), 0, 0, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, rectM10834b.width(), rectM10834b.height(), null, null, list, C18017e.b.NONE, null, false, null, null, EnumC17623h.NORMAL);
    }

    /* JADX INFO: renamed from: b */
    public static C18017e m90861b(AbstractC18971c abstractC18971c, C2547j c2547j) throws IOException {
        float f10;
        Float fValueOf = Float.valueOf(LlmConfig.TEMPERATURE_MIN);
        Float fValueOf2 = Float.valueOf(1.0f);
        C18017e.b bVar = C18017e.b.NONE;
        EnumC17623h enumC17623h = EnumC17623h.NORMAL;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        abstractC18971c.mo92185j();
        boolean z10 = false;
        C18017e.b bVar2 = bVar;
        EnumC17623h enumC17623h2 = enumC17623h;
        float fMo92175D = 0.0f;
        float fM10838f = 0.0f;
        float fMo92175D2 = 0.0f;
        float fMo92175D3 = 0.0f;
        float fMo92175D4 = 0.0f;
        String strMo92178W = null;
        C17409j c17409jM90801d = null;
        C17410k c17410kM90786a = null;
        C17401b c17401bM90803f = null;
        C17616a c17616aM90811b = null;
        C18717j c18717jM90828b = null;
        long jMo92176F = 0;
        int iMo92176F = 0;
        int iMo92176F2 = 0;
        int color = 0;
        boolean zMo92189n = false;
        long jMo92176F2 = -1;
        float fMo92175D5 = 1.0f;
        String strMo92178W2 = "UNSET";
        String strMo92178W3 = null;
        C17413n c17413n = null;
        C18017e.a aVar = null;
        boolean z11 = false;
        while (abstractC18971c.mo92188m()) {
            switch (abstractC18971c.mo92181e0(f95145a)) {
                case 0:
                    strMo92178W2 = abstractC18971c.mo92178W();
                    z10 = false;
                    break;
                case 1:
                    jMo92176F = abstractC18971c.mo92176F();
                    z10 = false;
                    break;
                case 2:
                    strMo92178W = abstractC18971c.mo92178W();
                    z10 = false;
                    break;
                case 3:
                    f10 = fMo92175D5;
                    int iMo92176F3 = abstractC18971c.mo92176F();
                    aVar = C18017e.a.UNKNOWN;
                    if (iMo92176F3 < aVar.ordinal()) {
                        aVar = C18017e.a.values()[iMo92176F3];
                    }
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 4:
                    jMo92176F2 = abstractC18971c.mo92176F();
                    z10 = false;
                    break;
                case 5:
                    iMo92176F = (int) (abstractC18971c.mo92176F() * C19239x.m92871e());
                    z10 = false;
                    break;
                case 6:
                    iMo92176F2 = (int) (abstractC18971c.mo92176F() * C19239x.m92871e());
                    z10 = false;
                    break;
                case 7:
                    color = Color.parseColor(abstractC18971c.mo92178W());
                    z10 = false;
                    break;
                case 8:
                    c17413n = C18703c.m90796g(abstractC18971c, c2547j);
                    z10 = false;
                    break;
                case 9:
                    f10 = fMo92175D5;
                    int iMo92176F4 = abstractC18971c.mo92176F();
                    if (iMo92176F4 >= C18017e.b.values().length) {
                        c2547j.m10833a("Unsupported matte type: " + iMo92176F4);
                    } else {
                        bVar2 = C18017e.b.values()[iMo92176F4];
                        int i10 = a.f95148a[bVar2.ordinal()];
                        if (i10 == 1) {
                            c2547j.m10833a("Unsupported matte type: Luma");
                        } else if (i10 == 2) {
                            c2547j.m10833a("Unsupported matte type: Luma Inverted");
                        }
                        c2547j.m10850r(1);
                    }
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 10:
                    f10 = fMo92175D5;
                    abstractC18971c.mo92183g();
                    while (abstractC18971c.mo92188m()) {
                        arrayList.add(C18736x.m90868a(abstractC18971c, c2547j));
                    }
                    c2547j.m10850r(arrayList.size());
                    abstractC18971c.mo92186k();
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 11:
                    f10 = fMo92175D5;
                    abstractC18971c.mo92183g();
                    while (abstractC18971c.mo92188m()) {
                        InterfaceC17618c interfaceC17618cM90817a = C18713h.m90817a(abstractC18971c, c2547j);
                        if (interfaceC17618cM90817a != null) {
                            arrayList2.add(interfaceC17618cM90817a);
                        }
                    }
                    abstractC18971c.mo92186k();
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 12:
                    f10 = fMo92175D5;
                    abstractC18971c.mo92185j();
                    while (abstractC18971c.mo92188m()) {
                        int iMo92181e0 = abstractC18971c.mo92181e0(f95146b);
                        if (iMo92181e0 == 0) {
                            c17409jM90801d = C18705d.m90801d(abstractC18971c, c2547j);
                        } else if (iMo92181e0 != 1) {
                            abstractC18971c.mo92182f0();
                            abstractC18971c.mo92184h0();
                        } else {
                            abstractC18971c.mo92183g();
                            if (abstractC18971c.mo92188m()) {
                                c17410kM90786a = C18701b.m90786a(abstractC18971c, c2547j);
                            }
                            while (abstractC18971c.mo92188m()) {
                                abstractC18971c.mo92184h0();
                            }
                            abstractC18971c.mo92186k();
                        }
                    }
                    abstractC18971c.mo92187l();
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 13:
                    f10 = fMo92175D5;
                    abstractC18971c.mo92183g();
                    ArrayList arrayList3 = new ArrayList();
                    while (abstractC18971c.mo92188m()) {
                        abstractC18971c.mo92185j();
                        while (abstractC18971c.mo92188m()) {
                            int iMo92181e1 = abstractC18971c.mo92181e0(f95147c);
                            if (iMo92181e1 == 0) {
                                int iMo92176F5 = abstractC18971c.mo92176F();
                                if (iMo92176F5 == 29) {
                                    c17616aM90811b = C18707e.m90811b(abstractC18971c, c2547j);
                                } else if (iMo92176F5 == 25) {
                                    c18717jM90828b = new C18719k().m90828b(abstractC18971c, c2547j);
                                }
                            } else if (iMo92181e1 != 1) {
                                abstractC18971c.mo92182f0();
                                abstractC18971c.mo92184h0();
                            } else {
                                arrayList3.add(abstractC18971c.mo92178W());
                            }
                        }
                        abstractC18971c.mo92187l();
                    }
                    abstractC18971c.mo92186k();
                    c2547j.m10833a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 14:
                    fMo92175D5 = (float) abstractC18971c.mo92175D();
                    z10 = false;
                    break;
                case 15:
                    fMo92175D4 = (float) abstractC18971c.mo92175D();
                    z10 = false;
                    break;
                case 16:
                    f10 = fMo92175D5;
                    fMo92175D2 = (float) (abstractC18971c.mo92175D() * ((double) C19239x.m92871e()));
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 17:
                    f10 = fMo92175D5;
                    fMo92175D3 = (float) (abstractC18971c.mo92175D() * ((double) C19239x.m92871e()));
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
                case 18:
                    fMo92175D = (float) abstractC18971c.mo92175D();
                    break;
                case 19:
                    fM10838f = (float) abstractC18971c.mo92175D();
                    break;
                case 20:
                    c17401bM90803f = C18705d.m90803f(abstractC18971c, c2547j, z10);
                    break;
                case 21:
                    strMo92178W3 = abstractC18971c.mo92178W();
                    break;
                case 22:
                    zMo92189n = abstractC18971c.mo92189n();
                    break;
                case 23:
                    z11 = abstractC18971c.mo92176F() != 1 ? z10 : true;
                    break;
                case 24:
                    int iMo92176F6 = abstractC18971c.mo92176F();
                    if (iMo92176F6 < EnumC17623h.values().length) {
                        enumC17623h2 = EnumC17623h.values()[iMo92176F6];
                    } else {
                        c2547j.m10833a("Unsupported Blend Mode: " + iMo92176F6);
                        enumC17623h2 = EnumC17623h.NORMAL;
                    }
                    break;
                default:
                    abstractC18971c.mo92182f0();
                    abstractC18971c.mo92184h0();
                    f10 = fMo92175D5;
                    fMo92175D5 = f10;
                    z10 = false;
                    break;
            }
        }
        float f11 = fMo92175D5;
        abstractC18971c.mo92187l();
        ArrayList arrayList4 = new ArrayList();
        if (fMo92175D > LlmConfig.TEMPERATURE_MIN) {
            arrayList4.add(new C19677a(c2547j, fValueOf, fValueOf, null, LlmConfig.TEMPERATURE_MIN, Float.valueOf(fMo92175D)));
        }
        if (fM10838f <= LlmConfig.TEMPERATURE_MIN) {
            fM10838f = c2547j.m10838f();
        }
        arrayList4.add(new C19677a(c2547j, fValueOf2, fValueOf2, null, fMo92175D, Float.valueOf(fM10838f)));
        arrayList4.add(new C19677a(c2547j, fValueOf, fValueOf, null, fM10838f, Float.valueOf(Float.MAX_VALUE)));
        if (strMo92178W2.endsWith(".ai") || "ai".equals(strMo92178W3)) {
            c2547j.m10833a("Convert your Illustrator layers to shape layers.");
        }
        if (z11 != 0) {
            if (c17413n == null) {
                c17413n = new C17413n();
            }
            c17413n.m85169m(z11);
        }
        return new C18017e(arrayList2, c2547j, strMo92178W2, jMo92176F, aVar, jMo92176F2, strMo92178W, arrayList, c17413n, iMo92176F, iMo92176F2, color, f11, fMo92175D4, fMo92175D2, fMo92175D3, c17409jM90801d, c17410kM90786a, arrayList4, bVar2, c17401bM90803f, zMo92189n, c17616aM90811b, c18717jM90828b, enumC17623h2);
    }
}
