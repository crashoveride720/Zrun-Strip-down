package mg;

import p416jg.C14892o;

/* JADX INFO: renamed from: mg.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C15986b {
    /* JADX INFO: renamed from: a */
    public static long m81611a(double d10) {
        C14892o.m77287e(m81612b(d10), "not a normal value");
        int exponent = Math.getExponent(d10);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81612b(double d10) {
        return Math.getExponent(d10) <= 1023;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81613c(double d10) {
        return Math.getExponent(d10) >= -1022;
    }

    /* JADX INFO: renamed from: d */
    public static double m81614d(double d10) {
        return Double.longBitsToDouble((Double.doubleToRawLongBits(d10) & 4503599627370495L) | 4607182418800017408L);
    }
}
