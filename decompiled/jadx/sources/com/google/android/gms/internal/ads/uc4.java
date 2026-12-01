package com.google.android.gms.internal.ads;

import com.baidu.p057b.p058a.C3531m;
import java.math.RoundingMode;
import p643tp.C18913a;

/* JADX INFO: loaded from: classes4.dex */
public final class uc4 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f57890a = 0;

    static {
        Math.log(2.0d);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x007e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX INFO: renamed from: a */
    public static long m56520a(double d10, RoundingMode roundingMode) {
        double dRint;
        long j10;
        long j11;
        boolean z10;
        if (!vc4.m56927b(d10)) {
            C18913a.m91905a("input is infinite or NaN");
            return 0L;
        }
        switch (tc4.f56951a[roundingMode.ordinal()]) {
            case 1:
                ad4.m46202b(m56523d(d10));
                dRint = d10;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf = String.valueOf(roundingMode);
                StringBuilder sb2 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf.length());
                sb2.append("rounded value is out of range for input ");
                sb2.append(d10);
                sb2.append(" and rounding mode ");
                sb2.append(strValueOf);
                throw new ArithmeticException(sb2.toString());
            case 2:
                if (d10 >= 0.0d || m56523d(d10)) {
                    dRint = d10;
                } else {
                    j10 = (long) d10;
                    j11 = -1;
                    dRint = j10 + j11;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf2 = String.valueOf(roundingMode);
                StringBuilder sb3 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf2.length());
                sb3.append("rounded value is out of range for input ");
                sb3.append(d10);
                sb3.append(" and rounding mode ");
                sb3.append(strValueOf2);
                throw new ArithmeticException(sb3.toString());
            case 3:
                if (d10 <= 0.0d || m56523d(d10)) {
                    dRint = d10;
                } else {
                    j10 = (long) d10;
                    j11 = 1;
                    dRint = j10 + j11;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf3 = String.valueOf(roundingMode);
                StringBuilder sb4 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf3.length());
                sb4.append("rounded value is out of range for input ");
                sb4.append(d10);
                sb4.append(" and rounding mode ");
                sb4.append(strValueOf3);
                throw new ArithmeticException(sb4.toString());
            case 4:
                dRint = d10;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf4 = String.valueOf(roundingMode);
                StringBuilder sb5 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf4.length());
                sb5.append("rounded value is out of range for input ");
                sb5.append(d10);
                sb5.append(" and rounding mode ");
                sb5.append(strValueOf4);
                throw new ArithmeticException(sb5.toString());
            case 5:
                if (m56523d(d10)) {
                    dRint = d10;
                } else {
                    dRint = ((long) d10) + ((long) (d10 > 0.0d ? 1 : -1));
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf5 = String.valueOf(roundingMode);
                StringBuilder sb6 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf5.length());
                sb6.append("rounded value is out of range for input ");
                sb6.append(d10);
                sb6.append(" and rounding mode ");
                sb6.append(strValueOf5);
                throw new ArithmeticException(sb6.toString());
            case 6:
                dRint = Math.rint(d10);
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf6 = String.valueOf(roundingMode);
                StringBuilder sb7 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf6.length());
                sb7.append("rounded value is out of range for input ");
                sb7.append(d10);
                sb7.append(" and rounding mode ");
                sb7.append(strValueOf6);
                throw new ArithmeticException(sb7.toString());
            case 7:
                dRint = Math.rint(d10);
                if (Math.abs(d10 - dRint) == 0.5d) {
                    dRint = Math.copySign(0.5d, d10) + d10;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf7 = String.valueOf(roundingMode);
                StringBuilder sb8 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf7.length());
                sb8.append("rounded value is out of range for input ");
                sb8.append(d10);
                sb8.append(" and rounding mode ");
                sb8.append(strValueOf7);
                throw new ArithmeticException(sb8.toString());
            case 8:
                dRint = Math.rint(d10);
                if (Math.abs(d10 - dRint) == 0.5d) {
                    dRint = d10;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                String strValueOf8 = String.valueOf(roundingMode);
                StringBuilder sb9 = new StringBuilder(String.valueOf(d10).length() + 59 + strValueOf8.length());
                sb9.append("rounded value is out of range for input ");
                sb9.append(d10);
                sb9.append(" and rounding mode ");
                sb9.append(strValueOf8);
                throw new ArithmeticException(sb9.toString());
            default:
                C3531m.m15300a();
                return 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m56521b(double d10) {
        if (d10 > 0.0d && vc4.m56927b(d10)) {
            long jM56926a = vc4.m56926a(d10);
            if ((jM56926a & ((-1) + jM56926a)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static int m56522c(double d10, RoundingMode roundingMode) {
        boolean zM56521b;
        boolean z10 = false;
        g64.m49631b(d10 > 0.0d && vc4.m56927b(d10), "x must be positive and finite");
        int exponent = Math.getExponent(d10);
        if (Math.getExponent(d10) < -1022) {
            return m56522c(d10 * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (tc4.f56951a[roundingMode.ordinal()]) {
            case 1:
                ad4.m46202b(m56521b(d10));
                return exponent;
            case 2:
                return exponent;
            case 3:
                z10 = !m56521b(d10);
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z10 = exponent < 0;
                zM56521b = m56521b(d10);
                z10 &= !zM56521b;
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z10 = exponent >= 0;
                zM56521b = m56521b(d10);
                z10 &= !zM56521b;
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d10) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z10 = true;
                }
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            default:
                C3531m.m15300a();
                return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m56523d(double d10) {
        if (vc4.m56927b(d10)) {
            return d10 == 0.0d || 52 - Long.numberOfTrailingZeros(vc4.m56926a(d10)) <= Math.getExponent(d10);
        }
        return false;
    }
}
