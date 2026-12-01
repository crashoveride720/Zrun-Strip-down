package p528op;

import java.util.ArrayList;
import kotlin.jvm.internal.C15526s;
import p508o6.C16666h;
import p614rp.C18237m;
import p687vo.C19614g0;
import p687vo.C19620j0;
import p739xn.C20224g;
import p765yn.C20771a0;
import p765yn.C20808w;

/* JADX INFO: renamed from: op.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC17004a {

    /* JADX INFO: renamed from: a */
    public int f87574a;

    /* JADX INFO: renamed from: c */
    public String f87576c;

    /* JADX INFO: renamed from: b */
    public final C17044x f87575b = new C17044x();

    /* JADX INFO: renamed from: d */
    public StringBuilder f87577d = new StringBuilder();

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ boolean m84466O(AbstractC17004a abstractC17004a, boolean z10, int i10, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: tryConsumeNull");
            return false;
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return abstractC17004a.m84483N(z10);
    }

    /* JADX INFO: renamed from: o */
    public static final double m84468o(long j10, boolean z10) {
        if (!z10) {
            return Math.pow(10.0d, -j10);
        }
        if (z10) {
            return Math.pow(10.0d, j10);
        }
        C16666h.m83504a();
        return 0.0d;
    }

    /* JADX INFO: renamed from: z */
    public static /* synthetic */ Void m84469z(AbstractC17004a abstractC17004a, String str, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: fail");
            return null;
        }
        if ((i11 & 2) != 0) {
            i10 = abstractC17004a.f87574a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return abstractC17004a.m84508y(str, i10, str2);
    }

    /* JADX INFO: renamed from: A */
    public final void m84470A(String str) {
        str.getClass();
        int iM93928s0 = C19614g0.m93928s0(m84480K(0, this.f87574a), str, 0, false, 6, null);
        throw new C17036q("Encountered an unknown key '" + str + "' at offset " + iM93928s0 + " at path: " + this.f87575b.m84644a() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) C17041u.m84627h(mo84472C(), iM93928s0)));
    }

    /* JADX INFO: renamed from: B */
    public final int m84471B(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        m84469z(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        C19620j0.m93943a();
        return 0;
    }

    /* JADX INFO: renamed from: C */
    public abstract CharSequence mo84472C();

    /* JADX INFO: renamed from: D */
    public final boolean m84473D(char c10) {
        return (c10 == ',' || c10 == ':' || c10 == ']' || c10 == '}') ? false : true;
    }

    /* JADX INFO: renamed from: E */
    public abstract String mo84474E(String str, boolean z10);

    /* JADX INFO: renamed from: F */
    public byte mo84475F() {
        CharSequence charSequenceMo84472C = mo84472C();
        int i10 = this.f87574a;
        while (true) {
            int iMo84477H = mo84477H(i10);
            if (iMo84477H == -1) {
                this.f87574a = iMo84477H;
                return (byte) 10;
            }
            char cCharAt = charSequenceMo84472C.charAt(iMo84477H);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f87574a = iMo84477H;
                return C17006b.m84510a(cCharAt);
            }
            i10 = iMo84477H + 1;
        }
    }

    /* JADX INFO: renamed from: G */
    public final String m84476G(boolean z10) {
        String strM84500q;
        byte bMo84475F = mo84475F();
        if (z10) {
            if (bMo84475F != 1 && bMo84475F != 0) {
                return null;
            }
            strM84500q = m84502s();
        } else {
            if (bMo84475F != 1) {
                return null;
            }
            strM84500q = m84500q();
        }
        this.f87576c = strM84500q;
        return strM84500q;
    }

    /* JADX INFO: renamed from: H */
    public abstract int mo84477H(int i10);

    /* JADX INFO: renamed from: I */
    public final void m84478I(boolean z10) {
        ArrayList arrayList = new ArrayList();
        byte bMo84475F = mo84475F();
        if (bMo84475F != 8 && bMo84475F != 6) {
            m84502s();
            return;
        }
        while (true) {
            byte bMo84475F2 = mo84475F();
            if (bMo84475F2 != 1) {
                if (bMo84475F2 == 8 || bMo84475F2 == 6) {
                    arrayList.add(Byte.valueOf(bMo84475F2));
                } else if (bMo84475F2 == 9) {
                    if (((Number) C20771a0.m97544j0(arrayList)).byteValue() != 8) {
                        throw C17041u.m84624e(this.f87574a, "found ] instead of } at path: " + this.f87575b, mo84472C());
                    }
                    C20808w.m97748I(arrayList);
                } else if (bMo84475F2 == 7) {
                    if (((Number) C20771a0.m97544j0(arrayList)).byteValue() != 6) {
                        throw C17041u.m84624e(this.f87574a, "found } instead of ] at path: " + this.f87575b, mo84472C());
                    }
                    C20808w.m97748I(arrayList);
                } else if (bMo84475F2 == 10) {
                    m84469z(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    C19620j0.m93943a();
                    return;
                }
                mo84495k();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z10) {
                m84502s();
            } else {
                mo84494j();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public abstract int mo84479J();

    /* JADX INFO: renamed from: K */
    public String m84480K(int i10, int i11) {
        return mo84472C().subSequence(i10, i11).toString();
    }

    /* JADX INFO: renamed from: L */
    public final String m84481L() {
        String str = this.f87576c;
        str.getClass();
        this.f87576c = null;
        return str;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m84482M() {
        int iMo84479J = mo84479J();
        CharSequence charSequenceMo84472C = mo84472C();
        if (iMo84479J >= charSequenceMo84472C.length() || iMo84479J == -1 || charSequenceMo84472C.charAt(iMo84479J) != ',') {
            return false;
        }
        this.f87574a++;
        return true;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m84483N(boolean z10) {
        int iMo84477H = mo84477H(mo84479J());
        int length = mo84472C().length() - iMo84477H;
        if (length < 4 || iMo84477H == -1) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != mo84472C().charAt(iMo84477H + i10)) {
                return false;
            }
        }
        if (length > 4 && C17006b.m84510a(mo84472C().charAt(iMo84477H + 4)) == 0) {
            return false;
        }
        if (!z10) {
            return true;
        }
        this.f87574a = iMo84477H + 4;
        return true;
    }

    /* JADX INFO: renamed from: P */
    public final void m84484P(char c10) {
        int i10 = this.f87574a;
        if (i10 > 0 && c10 == '\"') {
            try {
                this.f87574a = i10 - 1;
                String strM84502s = m84502s();
                this.f87574a = i10;
                if (C15526s.m79938b(strM84502s, "null")) {
                    m84508y("Expected string literal but 'null' literal was found", this.f87574a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new C20224g();
                }
            } catch (Throwable th2) {
                this.f87574a = i10;
                throw th2;
            }
        }
        String strM84512c = C17006b.m84512c(C17006b.m84510a(c10));
        int i11 = this.f87574a;
        int i12 = i11 - 1;
        m84469z(this, "Expected " + strM84512c + ", but had '" + ((i11 == mo84472C().length() || i12 < 0) ? "EOF" : String.valueOf(mo84472C().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new C20224g();
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m84485Q() {
        return mo84472C().charAt(this.f87574a - 1) != '\"';
    }

    /* JADX INFO: renamed from: b */
    public final int m84486b(int i10) {
        int iMo84477H = mo84477H(i10);
        if (iMo84477H == -1) {
            m84469z(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            C19620j0.m93943a();
            return 0;
        }
        int i11 = iMo84477H + 1;
        char cCharAt = mo84472C().charAt(iMo84477H);
        if (cCharAt == 'u') {
            return m84488d(mo84472C(), i11);
        }
        char cM84511b = C17006b.m84511b(cCharAt);
        if (cM84511b != 0) {
            this.f87577d.append(cM84511b);
            return i11;
        }
        m84469z(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        C19620j0.m93943a();
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m84487c(int i10, int i11) {
        m84489e(i10, i11);
        return m84486b(i11 + 1);
    }

    /* JADX INFO: renamed from: d */
    public final int m84488d(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.f87577d.append((char) ((m84471B(charSequence, i10) << 12) + (m84471B(charSequence, i10 + 1) << 8) + (m84471B(charSequence, i10 + 2) << 4) + m84471B(charSequence, i10 + 3)));
            return i11;
        }
        this.f87574a = i10;
        m84506w();
        if (this.f87574a + 4 < charSequence.length()) {
            return m84488d(charSequence, this.f87574a);
        }
        m84469z(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        C19620j0.m93943a();
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public void m84489e(int i10, int i11) {
        this.f87577d.append(mo84472C(), i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public abstract boolean mo84490f();

    /* JADX INFO: renamed from: g */
    public final boolean m84491g(int i10) {
        int iMo84477H = mo84477H(i10);
        if (iMo84477H >= mo84472C().length() || iMo84477H == -1) {
            m84469z(this, "EOF", 0, null, 6, null);
            C19620j0.m93943a();
            return false;
        }
        int i11 = iMo84477H + 1;
        int iCharAt = mo84472C().charAt(iMo84477H) | ' ';
        if (iCharAt == 102) {
            m84493i("alse", i11);
            return false;
        }
        if (iCharAt == 116) {
            m84493i("rue", i11);
            return true;
        }
        m84469z(this, "Expected valid boolean literal prefix, but had '" + m84502s() + '\'', 0, null, 6, null);
        C19620j0.m93943a();
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m84492h() {
        boolean z10;
        int iMo84479J = mo84479J();
        if (iMo84479J == mo84472C().length()) {
            m84469z(this, "EOF", 0, null, 6, null);
            C19620j0.m93943a();
            return false;
        }
        if (mo84472C().charAt(iMo84479J) == '\"') {
            iMo84479J++;
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zM84491g = m84491g(iMo84479J);
        if (!z10) {
            return zM84491g;
        }
        if (this.f87574a == mo84472C().length()) {
            m84469z(this, "EOF", 0, null, 6, null);
            C19620j0.m93943a();
            return false;
        }
        if (mo84472C().charAt(this.f87574a) == '\"') {
            this.f87574a++;
            return zM84491g;
        }
        m84469z(this, "Expected closing quotation mark", 0, null, 6, null);
        C19620j0.m93943a();
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m84493i(String str, int i10) {
        if (mo84472C().length() - i10 < str.length()) {
            m84469z(this, "Unexpected end of boolean literal", 0, null, 6, null);
            C19620j0.m93943a();
            return;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (mo84472C().charAt(i10 + i11) | ' ')) {
                m84469z(this, "Expected valid boolean literal prefix, but had '" + m84502s() + '\'', 0, null, 6, null);
                C19620j0.m93943a();
                return;
            }
        }
        this.f87574a = i10 + str.length();
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo84494j();

    /* JADX INFO: renamed from: k */
    public abstract byte mo84495k();

    /* JADX INFO: renamed from: l */
    public final byte m84496l(byte b10) {
        byte bMo84495k = mo84495k();
        if (bMo84495k == b10) {
            return bMo84495k;
        }
        String strM84512c = C17006b.m84512c(b10);
        int i10 = this.f87574a;
        int i11 = i10 - 1;
        m84469z(this, "Expected " + strM84512c + ", but had '" + ((i10 == mo84472C().length() || i11 < 0) ? "EOF" : String.valueOf(mo84472C().charAt(i11))) + "' instead", i11, null, 4, null);
        C19620j0.m93943a();
        return (byte) 0;
    }

    /* JADX INFO: renamed from: m */
    public abstract void mo84497m(char c10);

    /* JADX INFO: renamed from: n */
    public final long m84498n() {
        boolean z10;
        boolean z11;
        int iMo84477H = mo84477H(mo84479J());
        if (iMo84477H >= mo84472C().length() || iMo84477H == -1) {
            m84469z(this, "EOF", 0, null, 6, null);
            C19620j0.m93943a();
            return 0L;
        }
        if (mo84472C().charAt(iMo84477H) == '\"') {
            iMo84477H++;
            if (iMo84477H == mo84472C().length()) {
                m84469z(this, "EOF", 0, null, 6, null);
                C19620j0.m93943a();
                return 0L;
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = iMo84477H;
        boolean z12 = false;
        boolean z13 = false;
        long j10 = 0;
        long j11 = 0;
        loop0: while (true) {
            z11 = false;
            while (true) {
                if (i10 == mo84472C().length()) {
                    break loop0;
                }
                char cCharAt = mo84472C().charAt(i10);
                if ((cCharAt == 'e' || cCharAt == 'E') && !z12) {
                    if (i10 == iMo84477H) {
                        m84469z(this, "Unexpected symbol " + cCharAt + " in numeric literal", 0, null, 6, null);
                        C19620j0.m93943a();
                        return 0L;
                    }
                    i10++;
                    z12 = true;
                } else if (cCharAt != '-' || !z12) {
                    if (cCharAt != '+' || !z12) {
                        if (cCharAt != '-') {
                            if (C17006b.m84510a(cCharAt) != 0) {
                                break loop0;
                            }
                            i10++;
                            int i11 = cCharAt - '0';
                            if (i11 < 0 || i11 >= 10) {
                                m84469z(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                                C19620j0.m93943a();
                                return 0L;
                            }
                            if (z12) {
                                j11 = (j11 * ((long) 10)) + ((long) i11);
                            } else {
                                j10 = (j10 * ((long) 10)) - ((long) i11);
                                if (j10 > 0) {
                                    m84469z(this, "Numeric value overflow", 0, null, 6, null);
                                    C19620j0.m93943a();
                                    return 0L;
                                }
                            }
                        } else {
                            if (i10 != iMo84477H) {
                                m84469z(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                                C19620j0.m93943a();
                                return 0L;
                            }
                            i10++;
                            z13 = true;
                        }
                    } else {
                        if (i10 == iMo84477H) {
                            m84469z(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                            C19620j0.m93943a();
                            return 0L;
                        }
                        i10++;
                    }
                }
                z11 = true;
            }
            if (i10 == iMo84477H) {
                m84469z(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                C19620j0.m93943a();
                return 0L;
            }
            i10++;
        }
        boolean z14 = i10 != iMo84477H;
        if (iMo84477H == i10 || (z13 && iMo84477H == i10 - 1)) {
            m84469z(this, "Expected numeric literal", 0, null, 6, null);
            C19620j0.m93943a();
            return 0L;
        }
        if (z10) {
            if (!z14) {
                m84469z(this, "EOF", 0, null, 6, null);
                C19620j0.m93943a();
                return 0L;
            }
            if (mo84472C().charAt(i10) != '\"') {
                m84469z(this, "Expected closing quotation mark", 0, null, 6, null);
                C19620j0.m93943a();
                return 0L;
            }
            i10++;
        }
        this.f87574a = i10;
        if (z12) {
            double dM84468o = j10 * m84468o(j11, z11);
            if (dM84468o > 9.223372036854776E18d || dM84468o < -9.223372036854776E18d) {
                m84469z(this, "Numeric value overflow", 0, null, 6, null);
                C19620j0.m93943a();
                return 0L;
            }
            if (Math.floor(dM84468o) != dM84468o) {
                m84469z(this, "Can't convert " + dM84468o + " to Long", 0, null, 6, null);
                C19620j0.m93943a();
                return 0L;
            }
            j10 = (long) dM84468o;
        }
        if (z13) {
            return j10;
        }
        if (j10 != Long.MIN_VALUE) {
            return -j10;
        }
        m84469z(this, "Numeric value overflow", 0, null, 6, null);
        C19620j0.m93943a();
        return 0L;
    }

    /* JADX INFO: renamed from: p */
    public final long m84499p() {
        long jM84498n = m84498n();
        if (mo84495k() == 10) {
            return jM84498n;
        }
        C17006b.m84512c((byte) 10);
        int i10 = this.f87574a;
        int i11 = i10 - 1;
        m84469z(this, "Expected input to contain a single valid number, but got '" + ((i10 == mo84472C().length() || i11 < 0) ? "EOF" : String.valueOf(mo84472C().charAt(i11))) + "' after it", i11, null, 4, null);
        C19620j0.m93943a();
        return 0L;
    }

    /* JADX INFO: renamed from: q */
    public final String m84500q() {
        return this.f87576c != null ? m84481L() : mo84494j();
    }

    /* JADX INFO: renamed from: r */
    public final String m84501r(CharSequence charSequence, int i10, int i11) {
        charSequence.getClass();
        char cCharAt = charSequence.charAt(i11);
        boolean z10 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iMo84477H = mo84477H(m84487c(i10, i11));
                if (iMo84477H == -1) {
                    m84469z(this, "Unexpected EOF", iMo84477H, null, 4, null);
                    C19620j0.m93943a();
                    return null;
                }
                z10 = true;
                i10 = iMo84477H;
                i11 = i10;
            } else {
                i11++;
                if (i11 >= charSequence.length()) {
                    m84489e(i10, i11);
                    int iMo84477H2 = mo84477H(i11);
                    if (iMo84477H2 == -1) {
                        m84469z(this, "Unexpected EOF", iMo84477H2, null, 4, null);
                        C19620j0.m93943a();
                        return null;
                    }
                    i10 = iMo84477H2;
                    i11 = i10;
                    z10 = true;
                } else {
                    continue;
                }
            }
            cCharAt = charSequence.charAt(i11);
        }
        String strM84480K = !z10 ? m84480K(i10, i11) : m84504u(i10, i11);
        this.f87574a = i11 + 1;
        return strM84480K;
    }

    /* JADX INFO: renamed from: s */
    public final String m84502s() {
        if (this.f87576c != null) {
            return m84481L();
        }
        int iMo84479J = mo84479J();
        if (iMo84479J >= mo84472C().length() || iMo84479J == -1) {
            m84469z(this, "EOF", iMo84479J, null, 4, null);
            C19620j0.m93943a();
            return null;
        }
        byte bM84510a = C17006b.m84510a(mo84472C().charAt(iMo84479J));
        if (bM84510a == 1) {
            return m84500q();
        }
        if (bM84510a != 0) {
            m84469z(this, "Expected beginning of the string, but got " + mo84472C().charAt(iMo84479J), 0, null, 6, null);
            C19620j0.m93943a();
            return null;
        }
        boolean z10 = false;
        while (C17006b.m84510a(mo84472C().charAt(iMo84479J)) == 0) {
            iMo84479J++;
            if (iMo84479J >= mo84472C().length()) {
                m84489e(this.f87574a, iMo84479J);
                int iMo84477H = mo84477H(iMo84479J);
                if (iMo84477H == -1) {
                    this.f87574a = iMo84479J;
                    return m84504u(0, 0);
                }
                iMo84479J = iMo84477H;
                z10 = true;
            }
        }
        int i10 = this.f87574a;
        String strM84480K = !z10 ? m84480K(i10, iMo84479J) : m84504u(i10, iMo84479J);
        this.f87574a = iMo84479J;
        return strM84480K;
    }

    /* JADX INFO: renamed from: t */
    public final String m84503t() {
        String strM84502s = m84502s();
        if (!C15526s.m79938b(strM84502s, "null") || !m84485Q()) {
            return strM84502s;
        }
        m84469z(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        C19620j0.m93943a();
        return null;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) mo84472C()) + "', currentPosition=" + this.f87574a + ')';
    }

    /* JADX INFO: renamed from: u */
    public final String m84504u(int i10, int i11) {
        m84489e(i10, i11);
        String string = this.f87577d.toString();
        this.f87577d.setLength(0);
        return string;
    }

    /* JADX INFO: renamed from: v */
    public final void m84505v() {
        this.f87576c = null;
    }

    /* JADX INFO: renamed from: w */
    public void m84506w() {
    }

    /* JADX INFO: renamed from: x */
    public final void m84507x() {
        if (mo84495k() == 10) {
            return;
        }
        m84469z(this, "Expected EOF after parsing, but had " + mo84472C().charAt(this.f87574a - 1) + " instead", 0, null, 6, null);
        C19620j0.m93943a();
    }

    /* JADX INFO: renamed from: y */
    public final Void m84508y(String str, int i10, String str2) {
        String str3;
        str.getClass();
        str2.getClass();
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = "\n" + str2;
        }
        throw C17041u.m84624e(i10, str + " at path: " + this.f87575b.m84644a() + str3, mo84472C());
    }
}
