package mg;

import java.math.RoundingMode;
import p643tp.C18913a;

/* JADX INFO: renamed from: mg.e */
/* JADX INFO: loaded from: classes4.dex */
public final class C15989e {
    /* JADX INFO: renamed from: a */
    public static void m81622a(boolean z10, double d10, RoundingMode roundingMode) {
        if (z10) {
            return;
        }
        throw new ArithmeticException("rounded value is out of range for input " + d10 + " and rounding mode " + roundingMode);
    }

    /* JADX INFO: renamed from: b */
    public static void m81623b(boolean z10, String str, int i10, int i11) {
        if (z10) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + i10 + ", " + i11 + ")");
    }

    /* JADX INFO: renamed from: c */
    public static void m81624c(boolean z10, String str, long j10, long j11) {
        if (z10) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j10 + ", " + j11 + ")");
    }

    /* JADX INFO: renamed from: d */
    public static double m81625d(String str, double d10) {
        if (d10 >= 0.0d) {
            return d10;
        }
        throw new IllegalArgumentException(str + " (" + d10 + ") must be >= 0");
    }

    /* JADX INFO: renamed from: e */
    public static long m81626e(String str, long j10) {
        if (j10 >= 0) {
            return j10;
        }
        throw new IllegalArgumentException(str + " (" + j10 + ") must be >= 0");
    }

    /* JADX INFO: renamed from: f */
    public static void m81627f(boolean z10) {
        if (z10) {
            return;
        }
        C18913a.m91905a("mode was UNNECESSARY, but rounding was necessary");
    }
}
