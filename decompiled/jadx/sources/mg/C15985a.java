package mg;

import com.baidu.p057b.p058a.C3531m;
import java.math.RoundingMode;
import p416jg.C14892o;
import p643tp.C18913a;

/* JADX INFO: renamed from: mg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C15985a {

    /* JADX INFO: renamed from: a */
    public static final double f84658a = Math.log(2.0d);

    /* JADX INFO: renamed from: b */
    public static final double[] f84659b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: renamed from: mg.a$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f84660a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f84660a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f84660a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f84660a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f84660a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f84660a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f84660a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f84660a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f84660a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81605a(double d10, double d11, double d12) {
        C15989e.m81625d("tolerance", d12);
        if (Math.copySign(d10 - d11, 1.0d) <= d12 || d10 == d11) {
            return true;
        }
        return Double.isNaN(d10) && Double.isNaN(d11);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m81606b(double d10) {
        if (C15986b.m81612b(d10)) {
            return d10 == 0.0d || 52 - Long.numberOfTrailingZeros(C15986b.m81611a(d10)) <= Math.getExponent(d10);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m81607c(double d10) {
        if (d10 > 0.0d && C15986b.m81612b(d10)) {
            long jM81611a = C15986b.m81611a(d10);
            if ((jM81611a & (jM81611a - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public static int m81608d(double d10, RoundingMode roundingMode) {
        boolean zM81607c;
        boolean z10 = false;
        C14892o.m77287e(d10 > 0.0d && C15986b.m81612b(d10), "x must be positive and finite");
        int exponent = Math.getExponent(d10);
        if (!C15986b.m81613c(d10)) {
            return m81608d(d10 * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (a.f84660a[roundingMode.ordinal()]) {
            case 1:
                C15989e.m81627f(m81607c(d10));
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z10 = !m81607c(d10);
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z10 = exponent < 0;
                zM81607c = m81607c(d10);
                z10 &= !zM81607c;
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z10 = exponent >= 0;
                zM81607c = m81607c(d10);
                z10 &= !zM81607c;
                if (z10) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dM81614d = C15986b.m81614d(d10);
                if (dM81614d * dM81614d > 2.0d) {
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

    /* JADX INFO: renamed from: e */
    public static double m81609e(double d10, RoundingMode roundingMode) {
        if (!C15986b.m81612b(d10)) {
            C18913a.m91905a("input is infinite or NaN");
            return 0.0d;
        }
        switch (a.f84660a[roundingMode.ordinal()]) {
            case 1:
                C15989e.m81627f(m81606b(d10));
                return d10;
            case 2:
                return (d10 >= 0.0d || m81606b(d10)) ? d10 : ((long) d10) - 1;
            case 3:
                return (d10 <= 0.0d || m81606b(d10)) ? d10 : ((long) d10) + 1;
            case 4:
                return d10;
            case 5:
                if (m81606b(d10)) {
                    return d10;
                }
                return ((long) d10) + ((long) (d10 > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(d10);
            case 7:
                double dRint = Math.rint(d10);
                return Math.abs(d10 - dRint) == 0.5d ? d10 + Math.copySign(0.5d, d10) : dRint;
            case 8:
                double dRint2 = Math.rint(d10);
                return Math.abs(d10 - dRint2) == 0.5d ? d10 : dRint2;
            default:
                C3531m.m15300a();
                return 0.0d;
        }
    }

    /* JADX INFO: renamed from: f */
    public static long m81610f(double d10, RoundingMode roundingMode) {
        double dM81609e = m81609e(d10, roundingMode);
        C15989e.m81622a(((-9.223372036854776E18d) - dM81609e < 1.0d) & (dM81609e < 9.223372036854776E18d), d10, roundingMode);
        return (long) dM81609e;
    }
}
