package p713wo;

import com.baidu.platform.comapi.UIMsg;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.p259uc.crashsdk.export.CrashStatKey;
import java.io.IOException;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import okhttp3.internal.http2.Http2Connection;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: renamed from: wo.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C19793o {

    /* JADX INFO: renamed from: a */
    public static final int[] f98565a = {1, 10, 100, 1000, 10000, ComplexPt.TEN_THOUSAND, CrashStatKey.STATS_REPORT_FINISHED, 10000000, 100000000, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};

    /* JADX INFO: renamed from: b */
    public static final int[] f98566b = {1, 2, 4, 5, 7, 8, 10, 11, 13, 14};

    /* JADX INFO: renamed from: c */
    public static final int[] f98567c = {3, 6};

    /* JADX INFO: renamed from: d */
    public static final int[] f98568d = {1, 2, 4, 5, 7, 8};

    /* JADX INFO: renamed from: a */
    public static boolean m94402a(char c10) {
        return c10 == ':';
    }

    /* JADX INFO: renamed from: b */
    public static boolean m94403b(char c10) {
        return c10 == '-';
    }

    /* JADX INFO: renamed from: c */
    public static boolean m94404c(char c10) {
        return c10 == 'T' || c10 == 't';
    }

    /* JADX INFO: renamed from: d */
    public static boolean m94405d(char c10) {
        return '0' <= c10 && c10 < ':';
    }

    /* JADX INFO: renamed from: e */
    public static boolean m94406e(char c10) {
        return c10 == '-';
    }

    /* JADX INFO: renamed from: f */
    public static boolean m94407f(char c10) {
        return c10 == ':';
    }

    /* JADX INFO: renamed from: j */
    public static final String m94411j(C19785g c19785g) throws IOException {
        int[] iArr;
        StringBuilder sb2 = new StringBuilder();
        C19795q c19795qM94427a = C19795q.f98573h.m94427a(c19785g);
        int iM94426g = c19795qM94427a.m94426g();
        int i10 = 0;
        if (Math.abs(iM94426g) < 1000) {
            StringBuilder sb3 = new StringBuilder();
            if (iM94426g >= 0) {
                sb3.append(iM94426g + 10000);
                sb3.deleteCharAt(0).getClass();
            } else {
                sb3.append(iM94426g - 10000);
                sb3.deleteCharAt(1).getClass();
            }
            sb2.append((CharSequence) sb3);
        } else {
            if (iM94426g >= 10000) {
                sb2.append('+');
            }
            sb2.append(iM94426g);
        }
        sb2.append('-');
        m94412k(sb2, sb2, c19795qM94427a.m94423d());
        sb2.append('-');
        m94412k(sb2, sb2, c19795qM94427a.m94420a());
        sb2.append('T');
        m94412k(sb2, sb2, c19795qM94427a.m94421b());
        sb2.append(':');
        m94412k(sb2, sb2, c19795qM94427a.m94422c());
        sb2.append(':');
        m94412k(sb2, sb2, c19795qM94427a.m94425f());
        if (c19795qM94427a.m94424e() != 0) {
            sb2.append('.');
            while (true) {
                int iM94424e = c19795qM94427a.m94424e();
                iArr = f98565a;
                int i11 = i10 + 1;
                if (iM94424e % iArr[i11] != 0) {
                    break;
                }
                i10 = i11;
            }
            int i12 = i10 - (i10 % 3);
            String strValueOf = String.valueOf((c19795qM94427a.m94424e() / iArr[i12]) + iArr[9 - i12]);
            strValueOf.getClass();
            sb2.append(strValueOf.substring(1));
        }
        sb2.append(Matrix.MATRIX_TYPE_ZERO);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: k */
    public static final void m94412k(Appendable appendable, StringBuilder sb2, int i10) throws IOException {
        if (i10 < 10) {
            appendable.append('0');
        }
        sb2.append(i10);
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m94413l(int i10) {
        if ((i10 & 3) == 0) {
            return i10 % 100 != 0 || i10 % UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE == 0;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final int m94414m(int i10, boolean z10) {
        if (i10 != 2) {
            return (i10 == 4 || i10 == 6 || i10 == 9 || i10 == 11) ? 30 : 31;
        }
        return z10 ? 29 : 28;
    }

    /* JADX INFO: renamed from: n */
    public static final InterfaceC19794p m94415n(CharSequence charSequence) {
        int i10;
        int i11;
        int i12;
        int i13;
        char cCharAt;
        char cCharAt2;
        if (charSequence.length() == 0) {
            return new InterfaceC19794p.a("An empty string is not a valid Instant", charSequence);
        }
        char cCharAt3 = charSequence.charAt(0);
        if (cCharAt3 == '+' || cCharAt3 == '-') {
            i10 = 1;
        } else {
            i10 = 0;
            cCharAt3 = ' ';
        }
        int iCharAt = 0;
        int i14 = i10;
        while (i14 < charSequence.length() && '0' <= (cCharAt2 = charSequence.charAt(i14)) && cCharAt2 < ':') {
            iCharAt = (iCharAt * 10) + (charSequence.charAt(i14) - '0');
            i14++;
        }
        int i15 = i14 - i10;
        if (i15 > 10) {
            return m94417p(charSequence, "Expected at most 10 digits for the year number, got " + i15 + " digits");
        }
        if (i15 == 10 && C15526s.m79939c(charSequence.charAt(i10), 50) >= 0) {
            return m94417p(charSequence, "Expected at most 9 digits for the year number or year 1000000000, got " + i15 + " digits");
        }
        if (i15 < 4) {
            return m94417p(charSequence, "The year number must be padded to 4 digits, got " + i15 + " digits");
        }
        if (cCharAt3 == '+' && i15 == 4) {
            return m94417p(charSequence, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
        }
        if (cCharAt3 == ' ' && i15 != 4) {
            return m94417p(charSequence, "A '+' or '-' sign is required for year numbers longer than 4 digits");
        }
        if (cCharAt3 == '-') {
            iCharAt = -iCharAt;
        }
        int i16 = iCharAt;
        int i17 = i14 + 16;
        if (charSequence.length() < i17) {
            return m94417p(charSequence, "The input string is too short");
        }
        InterfaceC19794p.a aVarM94416o = m94416o(charSequence, "'-'", i14, new InterfaceC16567l() { // from class: wo.i
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C19793o.m94403b(((Character) obj).charValue()));
            }
        });
        if (aVarM94416o != null) {
            return aVarM94416o;
        }
        InterfaceC19794p.a aVarM94416o2 = m94416o(charSequence, "'-'", i14 + 3, new InterfaceC16567l() { // from class: wo.j
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C19793o.m94406e(((Character) obj).charValue()));
            }
        });
        if (aVarM94416o2 != null) {
            return aVarM94416o2;
        }
        InterfaceC19794p.a aVarM94416o3 = m94416o(charSequence, "'T' or 't'", i14 + 6, new InterfaceC16567l() { // from class: wo.k
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C19793o.m94404c(((Character) obj).charValue()));
            }
        });
        if (aVarM94416o3 != null) {
            return aVarM94416o3;
        }
        InterfaceC19794p.a aVarM94416o4 = m94416o(charSequence, "':'", i14 + 9, new InterfaceC16567l() { // from class: wo.l
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C19793o.m94402a(((Character) obj).charValue()));
            }
        });
        if (aVarM94416o4 != null) {
            return aVarM94416o4;
        }
        InterfaceC19794p.a aVarM94416o5 = m94416o(charSequence, "':'", i14 + 12, new InterfaceC16567l() { // from class: wo.m
            @Override // no.InterfaceC16567l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C19793o.m94407f(((Character) obj).charValue()));
            }
        });
        if (aVarM94416o5 != null) {
            return aVarM94416o5;
        }
        for (int i18 : f98566b) {
            InterfaceC19794p.a aVarM94416o6 = m94416o(charSequence, "an ASCII digit", i18 + i14, new InterfaceC16567l() { // from class: wo.n
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C19793o.m94405d(((Character) obj).charValue()));
                }
            });
            if (aVarM94416o6 != null) {
                return aVarM94416o6;
            }
        }
        int iM94418q = m94418q(charSequence, i14 + 1);
        int iM94418q2 = m94418q(charSequence, i14 + 4);
        int iM94418q3 = m94418q(charSequence, i14 + 7);
        int iM94418q4 = m94418q(charSequence, i14 + 10);
        int iM94418q5 = m94418q(charSequence, i14 + 13);
        int i19 = i14 + 15;
        if (charSequence.charAt(i19) == '.') {
            i19 = i17;
            int iCharAt2 = 0;
            while (i19 < charSequence.length() && '0' <= (cCharAt = charSequence.charAt(i19)) && cCharAt < ':') {
                iCharAt2 = (iCharAt2 * 10) + (charSequence.charAt(i19) - '0');
                i19++;
            }
            int i20 = i19 - i17;
            if (1 > i20 || i20 >= 10) {
                return m94417p(charSequence, "1..9 digits are supported for the fraction of the second, got " + i20 + " digits");
            }
            i11 = iCharAt2 * f98565a[9 - i20];
        } else {
            i11 = 0;
        }
        if (i19 >= charSequence.length()) {
            return m94417p(charSequence, "The UTC offset at the end of the string is missing");
        }
        char cCharAt4 = charSequence.charAt(i19);
        if (cCharAt4 == '+' || cCharAt4 == '-') {
            int length = charSequence.length() - i19;
            if (length > 9) {
                return m94417p(charSequence, "The UTC offset string \"" + m94419r(charSequence.subSequence(i19, charSequence.length()).toString(), 16) + "\" is too long");
            }
            if (length % 3 != 0) {
                return m94417p(charSequence, "Invalid UTC offset string \"" + charSequence.subSequence(i19, charSequence.length()).toString() + '\"');
            }
            for (int i21 : f98567c) {
                int i22 = i19 + i21;
                if (i22 >= charSequence.length()) {
                    break;
                }
                if (charSequence.charAt(i22) != ':') {
                    return m94417p(charSequence, "Expected ':' at index " + i22 + ", got '" + charSequence.charAt(i22) + '\'');
                }
            }
            int[] iArr = f98568d;
            int length2 = iArr.length;
            int i23 = 0;
            while (i23 < length2) {
                int i24 = iArr[i23] + i19;
                if (i24 >= charSequence.length()) {
                    break;
                }
                char cCharAt5 = charSequence.charAt(i24);
                int[] iArr2 = iArr;
                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                    return m94417p(charSequence, "Expected an ASCII digit at index " + i24 + ", got '" + charSequence.charAt(i24) + '\'');
                }
                i23++;
                iArr = iArr2;
            }
            int iM94418q6 = m94418q(charSequence, i19 + 1);
            i12 = 3;
            int iM94418q7 = length > 3 ? m94418q(charSequence, i19 + 4) : 0;
            int iM94418q8 = length > 6 ? m94418q(charSequence, i19 + 7) : 0;
            if (iM94418q7 > 59) {
                return m94417p(charSequence, "Expected offset-minute-of-hour in 0..59, got " + iM94418q7);
            }
            if (iM94418q8 > 59) {
                return m94417p(charSequence, "Expected offset-second-of-minute in 0..59, got " + iM94418q8);
            }
            if (iM94418q6 > 17 && (iM94418q6 != 18 || iM94418q7 != 0 || iM94418q8 != 0)) {
                return m94417p(charSequence, "Expected an offset in -18:00..+18:00, got " + charSequence.subSequence(i19, charSequence.length()).toString());
            }
            i13 = (cCharAt4 == '-' ? -1 : 1) * ((iM94418q6 * 3600) + (iM94418q7 * 60) + iM94418q8);
        } else {
            if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                return m94417p(charSequence, "Expected the UTC offset at position " + i19 + ", got '" + cCharAt4 + '\'');
            }
            int i25 = i19 + 1;
            if (charSequence.length() != i25) {
                return m94417p(charSequence, "Extra text after the instant at position " + i25);
            }
            i13 = 0;
            i12 = 3;
        }
        if (1 > iM94418q || iM94418q >= 13) {
            return m94417p(charSequence, "Expected a month number in 1..12, got " + iM94418q);
        }
        if (1 > iM94418q2 || iM94418q2 > m94414m(iM94418q, m94413l(i16))) {
            return m94417p(charSequence, "Expected a valid day-of-month for month " + iM94418q + " of year " + i16 + ", got " + iM94418q2);
        }
        if (iM94418q3 > 23) {
            return m94417p(charSequence, "Expected hour in 0..23, got " + iM94418q3);
        }
        if (iM94418q4 > 59) {
            return m94417p(charSequence, "Expected minute-of-hour in 0..59, got " + iM94418q4);
        }
        if (iM94418q5 > 59) {
            return m94417p(charSequence, "Expected second-of-minute in 0..59, got " + iM94418q5);
        }
        C19795q c19795q = new C19795q(i16, iM94418q, iM94418q2, iM94418q3, iM94418q4, iM94418q5, i11);
        long jM94426g = c19795q.m94426g();
        long j10 = ((long) 365) * jM94426g;
        long jM94423d = (jM94426g >= 0 ? j10 + (((((long) i12) + jM94426g) / ((long) 4)) - ((((long) 99) + jM94426g) / ((long) 100))) + ((jM94426g + ((long) 399)) / ((long) UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE)) : j10 - (((jM94426g / ((long) (-4))) - (jM94426g / ((long) (-100)))) + (jM94426g / ((long) (-400))))) + ((long) (((c19795q.m94423d() * 367) - 362) / 12)) + ((long) (c19795q.m94420a() - 1));
        if (c19795q.m94423d() > 2) {
            jM94423d = !m94413l(c19795q.m94426g()) ? jM94423d - 2 : (-1) + jM94423d;
        }
        return new InterfaceC19794p.b((((jM94423d - ((long) 719528)) * ((long) 86400)) + ((long) (((c19795q.m94421b() * 3600) + (c19795q.m94422c() * 60)) + c19795q.m94425f()))) - ((long) i13), c19795q.m94424e());
    }

    /* JADX INFO: renamed from: o */
    public static final InterfaceC19794p.a m94416o(CharSequence charSequence, String str, int i10, InterfaceC16567l<? super Character, Boolean> interfaceC16567l) {
        char cCharAt = charSequence.charAt(i10);
        if (interfaceC16567l.invoke(Character.valueOf(cCharAt)).booleanValue()) {
            return null;
        }
        return m94417p(charSequence, "Expected " + str + ", but got '" + cCharAt + "' at position " + i10);
    }

    /* JADX INFO: renamed from: p */
    public static final InterfaceC19794p.a m94417p(CharSequence charSequence, String str) {
        return new InterfaceC19794p.a(str + " when parsing an Instant from \"" + m94419r(charSequence, 64) + '\"', charSequence);
    }

    /* JADX INFO: renamed from: q */
    public static final int m94418q(CharSequence charSequence, int i10) {
        return ((charSequence.charAt(i10) - '0') * 10) + (charSequence.charAt(i10 + 1) - '0');
    }

    /* JADX INFO: renamed from: r */
    public static final String m94419r(CharSequence charSequence, int i10) {
        if (charSequence.length() <= i10) {
            return charSequence.toString();
        }
        return charSequence.subSequence(0, i10).toString() + "...";
    }
}
