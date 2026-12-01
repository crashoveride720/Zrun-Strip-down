package p718x2;

import android.graphics.Bitmap;
import android.graphics.Gainmap;
import p631t2.C18630q;
import p631t2.C18632r;

/* JADX INFO: renamed from: x2.v1 */
/* JADX INFO: loaded from: classes.dex */
public class C19916v1 {
    /* JADX INFO: renamed from: a */
    public static String m94539a(String str, int i10) {
        if (i10 == -1) {
            return str;
        }
        return str + i10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m94540b(float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        return f10 == f11 && f11 == fArr[2];
    }

    /* JADX INFO: renamed from: c */
    public static boolean m94541c(Gainmap gainmap, Gainmap gainmap2) {
        return gainmap.getGamma() == gainmap2.getGamma() && gainmap.getRatioMax() == gainmap2.getRatioMax() && gainmap.getRatioMin() == gainmap2.getRatioMin() && gainmap.getEpsilonHdr() == gainmap2.getEpsilonHdr() && gainmap.getEpsilonSdr() == gainmap2.getEpsilonSdr() && gainmap.getDisplayRatioForFullHdr() == gainmap2.getDisplayRatioForFullHdr() && gainmap.getMinDisplayRatioForHdrTransition() == gainmap2.getMinDisplayRatioForHdrTransition() && gainmap.getGainmapContents() == gainmap2.getGainmapContents() && gainmap.getGainmapContents().getGenerationId() == gainmap2.getGainmapContents().getGenerationId();
    }

    /* JADX INFO: renamed from: d */
    public static float[] m94542d(float[] fArr) {
        return new float[]{(float) Math.log(fArr[0]), (float) Math.log(fArr[1]), (float) Math.log(fArr[2])};
    }

    /* JADX INFO: renamed from: e */
    public static void m94543e(C18630q c18630q, Gainmap gainmap, int i10) throws C18632r.a {
        int i11 = 0;
        int i12 = gainmap.getGainmapContents().getConfig() == Bitmap.Config.ALPHA_8 ? 1 : 0;
        float[] gamma = gainmap.getGamma();
        int i13 = (gamma[0] == 1.0f && gamma[1] == 1.0f && gamma[2] == 1.0f) ? 1 : 0;
        if (m94540b(gamma) && m94540b(gainmap.getRatioMax()) && m94540b(gainmap.getRatioMin())) {
            i11 = 1;
        }
        c18630q.m90257o(m94539a("uGainmapIsAlpha", i10), i12);
        c18630q.m90257o(m94539a("uNoGamma", i10), i13);
        c18630q.m90257o(m94539a("uSingleChannel", i10), i11);
        c18630q.m90255m(m94539a("uLogRatioMin", i10), m94542d(gainmap.getRatioMin()));
        c18630q.m90255m(m94539a("uLogRatioMax", i10), m94542d(gainmap.getRatioMax()));
        c18630q.m90255m(m94539a("uEpsilonSdr", i10), gainmap.getEpsilonSdr());
        c18630q.m90255m(m94539a("uEpsilonHdr", i10), gainmap.getEpsilonHdr());
        c18630q.m90255m(m94539a("uGainmapGamma", i10), gamma);
        c18630q.m90254l(m94539a("uDisplayRatioHdr", i10), gainmap.getDisplayRatioForFullHdr());
        c18630q.m90254l(m94539a("uDisplayRatioSdr", i10), gainmap.getMinDisplayRatioForHdrTransition());
        C18632r.m90294d();
    }
}
