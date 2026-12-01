package p636t7;

import android.graphics.Color;
import android.graphics.PointF;
import com.baidu.p055ar.C2968b0;
import com.zijun.voicelib.llm.LlmConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p614rp.C18229i;
import p652u7.AbstractC18971c;

/* JADX INFO: renamed from: t7.s */
/* JADX INFO: loaded from: classes.dex */
public class C18731s {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18971c.a f95138a = AbstractC18971c.a.m92191a("x", "y");

    /* JADX INFO: renamed from: t7.s$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f95139a;

        static {
            int[] iArr = new int[AbstractC18971c.b.values().length];
            f95139a = iArr;
            try {
                iArr[AbstractC18971c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f95139a[AbstractC18971c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f95139a[AbstractC18971c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static PointF m90843a(AbstractC18971c abstractC18971c, float f10) throws IOException {
        abstractC18971c.mo92183g();
        float fMo92175D = (float) abstractC18971c.mo92175D();
        float fMo92175D2 = (float) abstractC18971c.mo92175D();
        while (abstractC18971c.mo92179a0() != AbstractC18971c.b.END_ARRAY) {
            abstractC18971c.mo92184h0();
        }
        abstractC18971c.mo92186k();
        return new PointF(fMo92175D * f10, fMo92175D2 * f10);
    }

    /* JADX INFO: renamed from: b */
    public static PointF m90844b(AbstractC18971c abstractC18971c, float f10) throws IOException {
        float fMo92175D = (float) abstractC18971c.mo92175D();
        float fMo92175D2 = (float) abstractC18971c.mo92175D();
        while (abstractC18971c.mo92188m()) {
            abstractC18971c.mo92184h0();
        }
        return new PointF(fMo92175D * f10, fMo92175D2 * f10);
    }

    /* JADX INFO: renamed from: c */
    public static PointF m90845c(AbstractC18971c abstractC18971c, float f10) throws IOException {
        abstractC18971c.mo92185j();
        float fM90849g = LlmConfig.TEMPERATURE_MIN;
        float fM90849g2 = 0.0f;
        while (abstractC18971c.mo92188m()) {
            int iMo92181e0 = abstractC18971c.mo92181e0(f95138a);
            if (iMo92181e0 == 0) {
                fM90849g = m90849g(abstractC18971c);
            } else if (iMo92181e0 != 1) {
                abstractC18971c.mo92182f0();
                abstractC18971c.mo92184h0();
            } else {
                fM90849g2 = m90849g(abstractC18971c);
            }
        }
        abstractC18971c.mo92187l();
        return new PointF(fM90849g * f10, fM90849g2 * f10);
    }

    /* JADX INFO: renamed from: d */
    public static int m90846d(AbstractC18971c abstractC18971c) throws IOException {
        abstractC18971c.mo92183g();
        int iMo92175D = (int) (abstractC18971c.mo92175D() * 255.0d);
        int iMo92175D2 = (int) (abstractC18971c.mo92175D() * 255.0d);
        int iMo92175D3 = (int) (abstractC18971c.mo92175D() * 255.0d);
        while (abstractC18971c.mo92188m()) {
            abstractC18971c.mo92184h0();
        }
        abstractC18971c.mo92186k();
        return Color.argb(255, iMo92175D, iMo92175D2, iMo92175D3);
    }

    /* JADX INFO: renamed from: e */
    public static PointF m90847e(AbstractC18971c abstractC18971c, float f10) throws IOException {
        int i10 = a.f95139a[abstractC18971c.mo92179a0().ordinal()];
        if (i10 == 1) {
            return m90844b(abstractC18971c, f10);
        }
        if (i10 == 2) {
            return m90843a(abstractC18971c, f10);
        }
        if (i10 == 3) {
            return m90845c(abstractC18971c, f10);
        }
        C18229i.m88596a("Unknown point starts with ", abstractC18971c.mo92179a0());
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static List<PointF> m90848f(AbstractC18971c abstractC18971c, float f10) throws IOException {
        ArrayList arrayList = new ArrayList();
        abstractC18971c.mo92183g();
        while (abstractC18971c.mo92179a0() == AbstractC18971c.b.BEGIN_ARRAY) {
            abstractC18971c.mo92183g();
            arrayList.add(m90847e(abstractC18971c, f10));
            abstractC18971c.mo92186k();
        }
        abstractC18971c.mo92186k();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static float m90849g(AbstractC18971c abstractC18971c) throws IOException {
        AbstractC18971c.b bVarMo92179a0 = abstractC18971c.mo92179a0();
        int i10 = a.f95139a[bVarMo92179a0.ordinal()];
        if (i10 == 1) {
            return (float) abstractC18971c.mo92175D();
        }
        if (i10 != 2) {
            C2968b0.m13077a("Unknown value for token of type ", bVarMo92179a0);
            return LlmConfig.TEMPERATURE_MIN;
        }
        abstractC18971c.mo92183g();
        float fMo92175D = (float) abstractC18971c.mo92175D();
        while (abstractC18971c.mo92188m()) {
            abstractC18971c.mo92184h0();
        }
        abstractC18971c.mo92186k();
        return fMo92175D;
    }
}
