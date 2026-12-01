package p713wo;

import com.p259uc.crashsdk.export.CrashStatKey;
import p490n6.C16412h0;
import p562po.C17519b;
import p614rp.C18246q0;
import p687vo.C19606c0;
import p687vo.C19614g0;
import p687vo.C19618i0;
import to.C18912h;

/* JADX INFO: renamed from: wo.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C19781c {
    /* JADX INFO: renamed from: i */
    public static final long m94373i(long j10, int i10) {
        return C19779a.m94344h((j10 << 1) + ((long) i10));
    }

    /* JADX INFO: renamed from: j */
    public static final long m94374j(long j10) {
        return C19779a.m94344h((j10 << 1) + 1);
    }

    /* JADX INFO: renamed from: k */
    public static final long m94375k(long j10) {
        return (-4611686018426L > j10 || j10 >= 4611686018427L) ? m94374j(C18912h.m91901m(j10, -4611686018427387903L, 4611686018427387903L)) : m94376l(m94378n(j10));
    }

    /* JADX INFO: renamed from: l */
    public static final long m94376l(long j10) {
        return C19779a.m94344h(j10 << 1);
    }

    /* JADX INFO: renamed from: m */
    public static final long m94377m(long j10) {
        return (-4611686018426999999L > j10 || j10 >= 4611686018427000000L) ? m94374j(m94379o(j10)) : m94376l(j10);
    }

    /* JADX INFO: renamed from: n */
    public static final long m94378n(long j10) {
        return j10 * ((long) CrashStatKey.STATS_REPORT_FINISHED);
    }

    /* JADX INFO: renamed from: o */
    public static final long m94379o(long j10) {
        return j10 / ((long) CrashStatKey.STATS_REPORT_FINISHED);
    }

    /* JADX INFO: renamed from: p */
    public static final long m94380p(String str, boolean z10) {
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        int length = str.length();
        if (length == 0) {
            C16412h0.m82600a("The string is empty");
            return 0L;
        }
        C19779a.a aVar = C19779a.f98543b;
        long jM94362b = aVar.m94362b();
        int i10 = 0;
        char cCharAt4 = str.charAt(0);
        int length2 = (cCharAt4 == '+' || cCharAt4 == '-') ? 1 : 0;
        boolean z11 = length2 > 0;
        int i11 = 2;
        boolean z12 = z11 && C19614g0.m93882S0(str, '-', false, 2, null);
        if (length <= length2) {
            C16412h0.m82600a("No components");
            return 0L;
        }
        char c10 = '0';
        if (str.charAt(length2) == 'P') {
            int i12 = length2 + 1;
            if (i12 == length) {
                C18246q0.m88765a();
                return 0L;
            }
            boolean z13 = false;
            EnumC19782d enumC19782d = null;
            while (i12 < length) {
                if (str.charAt(i12) != 'T') {
                    int i13 = i12;
                    while (i13 < str.length() && (('0' <= (cCharAt3 = str.charAt(i13)) && cCharAt3 < ':') || C19614g0.m93893Z("+-.", cCharAt3, false, i11, null))) {
                        i13++;
                    }
                    String strSubstring = str.substring(i12, i13);
                    if (strSubstring.length() == 0) {
                        C18246q0.m88765a();
                        return 0L;
                    }
                    int length3 = i12 + strSubstring.length();
                    if (length3 < 0 || length3 >= str.length()) {
                        C16412h0.m82600a("Missing unit for value ".concat(strSubstring));
                        return 0L;
                    }
                    char cCharAt5 = str.charAt(length3);
                    i12 = length3 + 1;
                    EnumC19782d enumC19782dM94390d = C19784f.m94390d(cCharAt5, z13);
                    if (enumC19782d != null && enumC19782d.compareTo(enumC19782dM94390d) <= 0) {
                        C16412h0.m82600a("Unexpected order of duration components");
                        return 0L;
                    }
                    int iM93917l0 = C19614g0.m93917l0(strSubstring, '.', 0, false, 6, null);
                    jM94362b = (enumC19782dM94390d != EnumC19782d.SECONDS || iM93917l0 <= 0) ? C19779a.m94333G(jM94362b, m94384t(m94381q(strSubstring), enumC19782dM94390d)) : C19779a.m94333G(C19779a.m94333G(jM94362b, m94384t(m94381q(strSubstring.substring(0, iM93917l0)), enumC19782dM94390d)), m94382r(Double.parseDouble(strSubstring.substring(iM93917l0)), enumC19782dM94390d));
                    z13 = z13;
                    enumC19782d = enumC19782dM94390d;
                    i11 = 2;
                } else {
                    if (z13 || (i12 = i12 + 1) == length) {
                        C18246q0.m88765a();
                        return 0L;
                    }
                    z13 = true;
                }
            }
        } else {
            if (z10) {
                C18246q0.m88765a();
                return 0L;
            }
            if (C19606c0.m93818K(str, length2, "Infinity", 0, Math.max(length - length2, 8), true)) {
                jM94362b = aVar.m94361a();
            } else {
                boolean z14 = !z11;
                if (z11 && str.charAt(length2) == '(' && C19618i0.m93940s1(str) == ')') {
                    length2++;
                    length--;
                    if (length2 == length) {
                        C16412h0.m82600a("No components");
                        return 0L;
                    }
                    z14 = true;
                }
                EnumC19782d enumC19782d2 = null;
                while (length2 < length) {
                    if (i10 != 0 && z14) {
                        while (length2 < str.length() && str.charAt(length2) == ' ') {
                            length2++;
                        }
                    }
                    int i14 = length2;
                    while (i14 < str.length() && ((c10 <= (cCharAt2 = str.charAt(i14)) && cCharAt2 < ':') || cCharAt2 == '.')) {
                        i14++;
                    }
                    String strSubstring2 = str.substring(length2, i14);
                    if (strSubstring2.length() == 0) {
                        C18246q0.m88765a();
                        return 0L;
                    }
                    int length4 = length2 + strSubstring2.length();
                    int i15 = length4;
                    while (i15 < str.length() && 'a' <= (cCharAt = str.charAt(i15)) && cCharAt < '{') {
                        i15++;
                    }
                    String strSubstring3 = str.substring(length4, i15);
                    length2 = length4 + strSubstring3.length();
                    EnumC19782d enumC19782dM94391e = C19784f.m94391e(strSubstring3);
                    if (enumC19782d2 != null && enumC19782d2.compareTo(enumC19782dM94391e) <= 0) {
                        C16412h0.m82600a("Unexpected order of duration components");
                        return 0L;
                    }
                    int iM93917l1 = C19614g0.m93917l0(strSubstring2, '.', 0, false, 6, null);
                    if (iM93917l1 > 0) {
                        jM94362b = C19779a.m94333G(C19779a.m94333G(jM94362b, m94384t(Long.parseLong(strSubstring2.substring(i10, iM93917l1)), enumC19782dM94391e)), m94382r(Double.parseDouble(strSubstring2.substring(iM93917l1)), enumC19782dM94391e));
                        if (length2 < length) {
                            C16412h0.m82600a("Fractional component must be last");
                            return 0L;
                        }
                    } else {
                        jM94362b = C19779a.m94333G(jM94362b, m94384t(Long.parseLong(strSubstring2), enumC19782dM94391e));
                    }
                    enumC19782d2 = enumC19782dM94391e;
                    i10 = 1;
                    i10 = 0;
                    c10 = '0';
                }
            }
        }
        return z12 ? C19779a.m94337K(jM94362b) : jM94362b;
    }

    /* JADX INFO: renamed from: q */
    public static final long m94381q(String str) {
        char cCharAt;
        int length = str.length();
        int i10 = (length <= 0 || !C19614g0.m93893Z("+-", str.charAt(0), false, 2, null)) ? 0 : 1;
        if (length - i10 > 16) {
            int i11 = i10;
            while (true) {
                if (i10 >= length) {
                    if (length - i11 <= 16) {
                        break;
                    }
                    return str.charAt(0) == '-' ? Long.MIN_VALUE : Long.MAX_VALUE;
                }
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 == '0') {
                    if (i11 == i10) {
                        i11++;
                    }
                } else if ('1' > cCharAt2 || cCharAt2 >= ':') {
                    break;
                }
                i10++;
            }
        }
        return (!C19606c0.m93828U(str, "+", false, 2, null) || length <= 1 || '0' > (cCharAt = str.charAt(1)) || cCharAt >= ':') ? Long.parseLong(str) : Long.parseLong(C19618i0.m93937p1(str, 1));
    }

    /* JADX INFO: renamed from: r */
    public static final long m94382r(double d10, EnumC19782d enumC19782d) {
        enumC19782d.getClass();
        double dM94387a = C19783e.m94387a(d10, enumC19782d, EnumC19782d.NANOSECONDS);
        if (Double.isNaN(dM94387a)) {
            C16412h0.m82600a("Duration value cannot be NaN.");
            return 0L;
        }
        long jM85532c = C17519b.m85532c(dM94387a);
        return (-4611686018426999999L > jM85532c || jM85532c >= 4611686018427000000L) ? m94375k(C17519b.m85532c(C19783e.m94387a(d10, enumC19782d, EnumC19782d.MILLISECONDS))) : m94376l(jM85532c);
    }

    /* JADX INFO: renamed from: s */
    public static final long m94383s(int i10, EnumC19782d enumC19782d) {
        enumC19782d.getClass();
        return enumC19782d.compareTo(EnumC19782d.SECONDS) <= 0 ? m94376l(C19783e.m94389c(i10, enumC19782d, EnumC19782d.NANOSECONDS)) : m94384t(i10, enumC19782d);
    }

    /* JADX INFO: renamed from: t */
    public static final long m94384t(long j10, EnumC19782d enumC19782d) {
        enumC19782d.getClass();
        EnumC19782d enumC19782d2 = EnumC19782d.NANOSECONDS;
        long jM94389c = C19783e.m94389c(4611686018426999999L, enumC19782d2, enumC19782d);
        return ((-jM94389c) > j10 || j10 > jM94389c) ? m94374j(C18912h.m91901m(C19783e.m94388b(j10, enumC19782d, EnumC19782d.MILLISECONDS), -4611686018427387903L, 4611686018427387903L)) : m94376l(C19783e.m94389c(j10, enumC19782d, enumC19782d2));
    }
}
