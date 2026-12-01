package p039c1;

import java.util.Arrays;

/* JADX INFO: renamed from: c1.c */
/* JADX INFO: loaded from: classes.dex */
public class C2086c {

    /* JADX INFO: renamed from: b */
    public static C2086c f9581b = new C2086c();

    /* JADX INFO: renamed from: c */
    public static String[] f9582c = {"standard", "accelerate", "decelerate", "linear"};

    /* JADX INFO: renamed from: a */
    public String f9583a = "identity";

    /* JADX INFO: renamed from: c1.c$a */
    public static class a extends C2086c {

        /* JADX INFO: renamed from: h */
        public static double f9584h = 0.01d;

        /* JADX INFO: renamed from: i */
        public static double f9585i = 1.0E-4d;

        /* JADX INFO: renamed from: d */
        public double f9586d;

        /* JADX INFO: renamed from: e */
        public double f9587e;

        /* JADX INFO: renamed from: f */
        public double f9588f;

        /* JADX INFO: renamed from: g */
        public double f9589g;

        public a(String str) {
            this.f9583a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f9586d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i10 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i10);
            this.f9587e = Double.parseDouble(str.substring(i10, iIndexOf3).trim());
            int i11 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i11);
            this.f9588f = Double.parseDouble(str.substring(i11, iIndexOf4).trim());
            int i12 = iIndexOf4 + 1;
            this.f9589g = Double.parseDouble(str.substring(i12, str.indexOf(41, i12)).trim());
        }

        @Override // p039c1.C2086c
        /* JADX INFO: renamed from: a */
        public double mo8977a(double d10) {
            if (d10 <= 0.0d) {
                return 0.0d;
            }
            if (d10 >= 1.0d) {
                return 1.0d;
            }
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f9584h) {
                d11 *= 0.5d;
                d12 = m8979d(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double dM8979d = m8979d(d13);
            double d14 = d12 + d11;
            double dM8979d2 = m8979d(d14);
            double dM8980e = m8980e(d13);
            return (((m8980e(d14) - dM8980e) * (d10 - dM8979d)) / (dM8979d2 - dM8979d)) + dM8980e;
        }

        @Override // p039c1.C2086c
        /* JADX INFO: renamed from: b */
        public double mo8978b(double d10) {
            double d11 = 0.5d;
            double d12 = 0.5d;
            while (d11 > f9585i) {
                d11 *= 0.5d;
                d12 = m8979d(d12) < d10 ? d12 + d11 : d12 - d11;
            }
            double d13 = d12 - d11;
            double d14 = d12 + d11;
            return (m8980e(d14) - m8980e(d13)) / (m8979d(d14) - m8979d(d13));
        }

        /* JADX INFO: renamed from: d */
        public final double m8979d(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.f9586d * d11 * d12 * d10) + (this.f9588f * d12 * d10 * d10) + (d10 * d10 * d10);
        }

        /* JADX INFO: renamed from: e */
        public final double m8980e(double d10) {
            double d11 = 1.0d - d10;
            double d12 = 3.0d * d11;
            return (this.f9587e * d11 * d12 * d10) + (this.f9589g * d12 * d10 * d10) + (d10 * d10 * d10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C2086c m8976c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new C2095l(str);
        }
        if (str.startsWith("Schlick")) {
            return new C2092i(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "anticipate":
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "overshoot":
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f9582c));
                return f9581b;
        }
    }

    /* JADX INFO: renamed from: a */
    public double mo8977a(double d10) {
        return d10;
    }

    /* JADX INFO: renamed from: b */
    public double mo8978b(double d10) {
        return 1.0d;
    }

    public String toString() {
        return this.f9583a;
    }
}
