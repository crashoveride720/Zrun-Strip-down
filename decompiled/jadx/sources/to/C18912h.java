package to;

/* JADX INFO: renamed from: to.h */
/* JADX INFO: loaded from: classes5.dex */
public class C18912h extends C18911g {
    /* JADX INFO: renamed from: b */
    public static double m91890b(double d10, double d11) {
        return d10 < d11 ? d11 : d10;
    }

    /* JADX INFO: renamed from: c */
    public static float m91891c(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: d */
    public static int m91892d(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: e */
    public static long m91893e(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    /* JADX INFO: renamed from: f */
    public static double m91894f(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }

    /* JADX INFO: renamed from: g */
    public static float m91895g(float f10, float f11) {
        return f10 > f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: h */
    public static int m91896h(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: i */
    public static long m91897i(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    /* JADX INFO: renamed from: j */
    public static double m91898j(double d10, double d11, double d12) {
        if (d11 <= d12) {
            if (d10 < d11) {
                return d11;
            }
            return d10 > d12 ? d12 : d10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d12 + " is less than minimum " + d11 + '.');
    }

    /* JADX INFO: renamed from: k */
    public static float m91899k(float f10, float f11, float f12) {
        if (f11 <= f12) {
            if (f10 < f11) {
                return f11;
            }
            return f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    /* JADX INFO: renamed from: l */
    public static int m91900l(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            return i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    /* JADX INFO: renamed from: m */
    public static long m91901m(long j10, long j11, long j12) {
        if (j11 <= j12) {
            if (j10 < j11) {
                return j11;
            }
            return j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + '.');
    }

    /* JADX INFO: renamed from: n */
    public static C18908d m91902n(int i10, int i11) {
        return C18908d.f96121d.m91883a(i10, i11, -1);
    }

    /* JADX INFO: renamed from: o */
    public static C18908d m91903o(C18908d c18908d, int i10) {
        c18908d.getClass();
        C18911g.m91889a(i10 > 0, Integer.valueOf(i10));
        C18908d.a aVar = C18908d.f96121d;
        int iM91879e = c18908d.m91879e();
        int iM91880g = c18908d.m91880g();
        if (c18908d.m91881h() <= 0) {
            i10 = -i10;
        }
        return aVar.m91883a(iM91879e, iM91880g, i10);
    }

    /* JADX INFO: renamed from: p */
    public static C18910f m91904p(int i10, int i11) {
        return i11 <= Integer.MIN_VALUE ? C18910f.f96129e.m91888a() : new C18910f(i10, i11 - 1);
    }
}
