package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class vc4 {
    /* JADX INFO: renamed from: a */
    public static long m56926a(double d10) {
        g64.m49631b(m56927b(d10), "not a normal value");
        int exponent = Math.getExponent(d10);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d10) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits + jDoubleToRawLongBits : jDoubleToRawLongBits | 4503599627370496L;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m56927b(double d10) {
        return Math.getExponent(d10) <= 1023;
    }
}
