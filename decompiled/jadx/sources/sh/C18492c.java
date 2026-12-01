package sh;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.bouncycastle.i18n.LocalizedMessage;
import p580qg.C17688w;
import p580qg.EnumC17672g;
import p581qh.C17698j;
import p581qh.EnumC17694f;
import p581qh.EnumC17696h;
import p732xg.C20164a;
import p732xg.EnumC20167d;
import p784zg.C21248a;
import p784zg.C21251d;

/* JADX INFO: renamed from: sh.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C18492c {

    /* JADX INFO: renamed from: a */
    public static final int[] f94198a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: sh.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f94199a;

        static {
            int[] iArr = new int[EnumC17696h.values().length];
            f94199a = iArr;
            try {
                iArr[EnumC17696h.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f94199a[EnumC17696h.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f94199a[EnumC17696h.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f94199a[EnumC17696h.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89699a(String str, C20164a c20164a, String str2) throws C17688w {
        try {
            for (byte b10 : str.getBytes(str2)) {
                c20164a.m95397c(b10, 8);
            }
        } catch (UnsupportedEncodingException e10) {
            throw new C17688w(e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m89700b(CharSequence charSequence, C20164a c20164a) throws C17688w {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iM89714p = m89714p(charSequence.charAt(i10));
            if (iM89714p == -1) {
                throw new C17688w();
            }
            int i11 = i10 + 1;
            if (i11 < length) {
                int iM89714p2 = m89714p(charSequence.charAt(i11));
                if (iM89714p2 == -1) {
                    throw new C17688w();
                }
                c20164a.m95397c((iM89714p * 45) + iM89714p2, 11);
                i10 += 2;
            } else {
                c20164a.m95397c(iM89714p, 6);
                i10 = i11;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m89701c(String str, EnumC17696h enumC17696h, C20164a c20164a, String str2) throws C17688w {
        int i10 = a.f94199a[enumC17696h.ordinal()];
        if (i10 == 1) {
            m89706h(str, c20164a);
            return;
        }
        if (i10 == 2) {
            m89700b(str, c20164a);
        } else if (i10 == 3) {
            m89699a(str, c20164a, str2);
        } else {
            if (i10 != 4) {
                throw new C17688w("Invalid mode: ".concat(String.valueOf(enumC17696h)));
            }
            m89703e(str, c20164a);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m89702d(EnumC20167d enumC20167d, C20164a c20164a) {
        c20164a.m95397c(EnumC17696h.ECI.m86298b(), 4);
        c20164a.m95397c(enumC20167d.m95435c(), 8);
    }

    /* JADX INFO: renamed from: e */
    public static void m89703e(String str, C20164a c20164a) throws C17688w {
        int i10;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            if (bytes.length % 2 != 0) {
                throw new C17688w("Kanji byte size not even");
            }
            int length = bytes.length - 1;
            for (int i11 = 0; i11 < length; i11 += 2) {
                int i12 = ((bytes[i11] & 255) << 8) | (bytes[i11 + 1] & 255);
                int i13 = 33088;
                if (i12 >= 33088 && i12 <= 40956) {
                    i10 = i12 - i13;
                } else if (i12 < 57408 || i12 > 60351) {
                    i10 = -1;
                } else {
                    i13 = 49472;
                    i10 = i12 - i13;
                }
                if (i10 == -1) {
                    throw new C17688w("Invalid byte sequence");
                }
                c20164a.m95397c(((i10 >> 8) * 192) + (i10 & 255), 13);
            }
        } catch (UnsupportedEncodingException e10) {
            throw new C17688w(e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m89704f(int i10, C17698j c17698j, EnumC17696h enumC17696h, C20164a c20164a) throws C17688w {
        int iM86299c = enumC17696h.m86299c(c17698j);
        int i11 = 1 << iM86299c;
        if (i10 < i11) {
            c20164a.m95397c(i10, iM86299c);
            return;
        }
        throw new C17688w(i10 + " is bigger than " + (i11 - 1));
    }

    /* JADX INFO: renamed from: g */
    public static void m89705g(EnumC17696h enumC17696h, C20164a c20164a) {
        c20164a.m95397c(enumC17696h.m86298b(), 4);
    }

    /* JADX INFO: renamed from: h */
    public static void m89706h(CharSequence charSequence, C20164a c20164a) {
        int length = charSequence.length();
        int i10 = 0;
        while (i10 < length) {
            int iCharAt = charSequence.charAt(i10) - '0';
            int i11 = i10 + 2;
            if (i11 < length) {
                c20164a.m95397c((iCharAt * 100) + ((charSequence.charAt(i10 + 1) - '0') * 10) + (charSequence.charAt(i11) - '0'), 10);
                i10 += 3;
            } else {
                i10++;
                if (i10 < length) {
                    c20164a.m95397c((iCharAt * 10) + (charSequence.charAt(i10) - '0'), 7);
                    i10 = i11;
                } else {
                    c20164a.m95397c(iCharAt, 4);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static int m89707i(EnumC17696h enumC17696h, C20164a c20164a, C20164a c20164a2, C17698j c17698j) {
        return c20164a.m95405l() + enumC17696h.m86299c(c17698j) + c20164a2.m95405l();
    }

    /* JADX INFO: renamed from: j */
    public static int m89708j(C18491b c18491b) {
        return C18493d.m89721a(c18491b) + C18493d.m89723c(c18491b) + C18493d.m89724d(c18491b) + C18493d.m89725e(c18491b);
    }

    /* JADX INFO: renamed from: k */
    public static int m89709k(C20164a c20164a, EnumC17694f enumC17694f, C17698j c17698j, C18491b c18491b) throws C17688w {
        int i10 = Integer.MAX_VALUE;
        int i11 = -1;
        for (int i12 = 0; i12 < 8; i12++) {
            C18494e.m89729a(c20164a, enumC17694f, c17698j, i12, c18491b);
            int iM89708j = m89708j(c18491b);
            if (iM89708j < i10) {
                i11 = i12;
                i10 = iM89708j;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: l */
    public static EnumC17696h m89710l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && m89717s(str)) {
            return EnumC17696h.KANJI;
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z11 = true;
            } else {
                if (m89714p(cCharAt) == -1) {
                    return EnumC17696h.BYTE;
                }
                z10 = true;
            }
        }
        if (z10) {
            return EnumC17696h.ALPHANUMERIC;
        }
        return z11 ? EnumC17696h.NUMERIC : EnumC17696h.BYTE;
    }

    /* JADX INFO: renamed from: m */
    public static C17698j m89711m(int i10, EnumC17694f enumC17694f) throws C17688w {
        for (int i11 = 1; i11 <= 40; i11++) {
            C17698j c17698jM86304i = C17698j.m86304i(i11);
            if (m89720v(i10, c17698jM86304i, enumC17694f)) {
                return c17698jM86304i;
            }
        }
        throw new C17688w("Data too big");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089  */
    /* JADX WARN: Code duplicated, block: B:43:0x00f7  */
    /* JADX INFO: renamed from: n */
    public static C18495f m89712n(String str, EnumC17694f enumC17694f, Map<EnumC17672g, ?> map) throws C17688w {
        C17698j c17698jM89718t;
        int iM89709k;
        EnumC20167d enumC20167dM95433a;
        boolean z10 = map != null && map.containsKey(EnumC17672g.CHARACTER_SET);
        String string = z10 ? map.get(EnumC17672g.CHARACTER_SET).toString() : LocalizedMessage.DEFAULT_ENCODING;
        EnumC17696h enumC17696hM89710l = m89710l(str, string);
        C20164a c20164a = new C20164a();
        EnumC17696h enumC17696h = EnumC17696h.BYTE;
        if (enumC17696hM89710l == enumC17696h && z10 && (enumC20167dM95433a = EnumC20167d.m95433a(string)) != null) {
            m89702d(enumC20167dM95433a, c20164a);
        }
        if (map != null) {
            EnumC17672g enumC17672g = EnumC17672g.GS1_FORMAT;
            if (map.containsKey(enumC17672g) && Boolean.parseBoolean(map.get(enumC17672g).toString())) {
                m89705g(EnumC17696h.FNC1_FIRST_POSITION, c20164a);
            }
        }
        m89705g(enumC17696hM89710l, c20164a);
        C20164a c20164a2 = new C20164a();
        m89701c(str, enumC17696hM89710l, c20164a2, string);
        if (map != null) {
            EnumC17672g enumC17672g2 = EnumC17672g.QR_VERSION;
            if (map.containsKey(enumC17672g2)) {
                c17698jM89718t = C17698j.m86304i(Integer.parseInt(map.get(enumC17672g2).toString()));
                if (!m89720v(m89707i(enumC17696hM89710l, c20164a, c20164a2, c17698jM89718t), c17698jM89718t, enumC17694f)) {
                    throw new C17688w("Data too big for requested version");
                }
            } else {
                c17698jM89718t = m89718t(enumC17694f, enumC17696hM89710l, c20164a, c20164a2);
            }
        } else {
            c17698jM89718t = m89718t(enumC17694f, enumC17696hM89710l, c20164a, c20164a2);
        }
        C20164a c20164a3 = new C20164a();
        c20164a3.m95396b(c20164a);
        m89704f(enumC17696hM89710l == enumC17696h ? c20164a2.m95406m() : str.length(), c17698jM89718t, enumC17696hM89710l, c20164a3);
        c20164a3.m95396b(c20164a2);
        C17698j.b bVarM86308f = c17698jM89718t.m86308f(enumC17694f);
        int iM86309h = c17698jM89718t.m86309h() - bVarM86308f.m86316d();
        m89719u(iM86309h, c20164a3);
        C20164a c20164aM89716r = m89716r(c20164a3, c17698jM89718t.m86309h(), iM86309h, bVarM86308f.m86315c());
        C18495f c18495f = new C18495f();
        c18495f.m89750c(enumC17694f);
        c18495f.m89753f(enumC17696hM89710l);
        c18495f.m89754g(c17698jM89718t);
        int iM86307e = c17698jM89718t.m86307e();
        C18491b c18491b = new C18491b(iM86307e, iM86307e);
        if (map != null) {
            EnumC17672g enumC17672g3 = EnumC17672g.QR_MASK_PATTERN;
            if (map.containsKey(enumC17672g3)) {
                iM89709k = Integer.parseInt(map.get(enumC17672g3).toString());
                if (!C18495f.m89748b(iM89709k)) {
                    iM89709k = -1;
                }
            } else {
                iM89709k = -1;
            }
        } else {
            iM89709k = -1;
        }
        if (iM89709k == -1) {
            iM89709k = m89709k(c20164aM89716r, enumC17694f, c17698jM89718t, c18491b);
        }
        c18495f.m89751d(iM89709k);
        C18494e.m89729a(c20164aM89716r, enumC17694f, c17698jM89718t, iM89709k, c18491b);
        c18495f.m89752e(c18491b);
        return c18495f;
    }

    /* JADX INFO: renamed from: o */
    public static byte[] m89713o(byte[] bArr, int i10) {
        int length = bArr.length;
        int[] iArr = new int[length + i10];
        for (int i11 = 0; i11 < length; i11++) {
            iArr[i11] = bArr[i11] & 255;
        }
        new C21251d(C21248a.f102990l).m99092b(iArr, i10);
        byte[] bArr2 = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            bArr2[i12] = (byte) iArr[length + i12];
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: p */
    public static int m89714p(int i10) {
        int[] iArr = f94198a;
        if (i10 < iArr.length) {
            return iArr[i10];
        }
        return -1;
    }

    /* JADX INFO: renamed from: q */
    public static void m89715q(int i10, int i11, int i12, int i13, int[] iArr, int[] iArr2) throws C17688w {
        if (i13 >= i12) {
            throw new C17688w("Block ID too large");
        }
        int i14 = i10 % i12;
        int i15 = i12 - i14;
        int i16 = i10 / i12;
        int i17 = i16 + 1;
        int i18 = i11 / i12;
        int i19 = i18 + 1;
        int i20 = i16 - i18;
        int i21 = i17 - i19;
        if (i20 != i21) {
            throw new C17688w("EC bytes mismatch");
        }
        if (i12 != i15 + i14) {
            throw new C17688w("RS blocks mismatch");
        }
        if (i10 != ((i18 + i20) * i15) + ((i19 + i21) * i14)) {
            throw new C17688w("Total bytes mismatch");
        }
        if (i13 < i15) {
            iArr[0] = i18;
            iArr2[0] = i20;
        } else {
            iArr[0] = i19;
            iArr2[0] = i21;
        }
    }

    /* JADX INFO: renamed from: r */
    public static C20164a m89716r(C20164a c20164a, int i10, int i11, int i12) throws C17688w {
        if (c20164a.m95406m() != i11) {
            throw new C17688w("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i12);
        int i13 = 0;
        int i14 = 0;
        int iMax = 0;
        int iMax2 = 0;
        while (i13 < i12) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int i15 = i10;
            int i16 = i11;
            int i17 = i12;
            m89715q(i15, i16, i17, i13, iArr, iArr2);
            int i18 = iArr[0];
            byte[] bArr = new byte[i18];
            c20164a.m95411s(i14 << 3, bArr, 0, i18);
            byte[] bArrM89713o = m89713o(bArr, iArr2[0]);
            arrayList.add(new C18490a(bArr, bArrM89713o));
            iMax = Math.max(iMax, i18);
            iMax2 = Math.max(iMax2, bArrM89713o.length);
            i14 += iArr[0];
            i13++;
            i10 = i15;
            i11 = i16;
            i12 = i17;
        }
        int i19 = i10;
        if (i11 != i14) {
            throw new C17688w("Data bytes does not match offset");
        }
        C20164a c20164a2 = new C20164a();
        for (int i20 = 0; i20 < iMax; i20++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrM89690a = ((C18490a) it.next()).m89690a();
                if (i20 < bArrM89690a.length) {
                    c20164a2.m95397c(bArrM89690a[i20], 8);
                }
            }
        }
        for (int i21 = 0; i21 < iMax2; i21++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrM89691b = ((C18490a) it2.next()).m89691b();
                if (i21 < bArrM89691b.length) {
                    c20164a2.m95397c(bArrM89691b[i21], 8);
                }
            }
        }
        if (i19 == c20164a2.m95406m()) {
            return c20164a2;
        }
        throw new C17688w("Interleaving error: " + i19 + " and " + c20164a2.m95406m() + " differ.");
    }

    /* JADX INFO: renamed from: s */
    public static boolean m89717s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i10 = 0; i10 < length; i10 += 2) {
                int i11 = bytes[i10] & 255;
                if ((i11 < 129 || i11 > 159) && (i11 < 224 || i11 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    public static C17698j m89718t(EnumC17694f enumC17694f, EnumC17696h enumC17696h, C20164a c20164a, C20164a c20164a2) throws C17688w {
        return m89711m(m89707i(enumC17696h, c20164a, c20164a2, m89711m(m89707i(enumC17696h, c20164a, c20164a2, C17698j.m86304i(1)), enumC17694f)), enumC17694f);
    }

    /* JADX INFO: renamed from: u */
    public static void m89719u(int i10, C20164a c20164a) throws C17688w {
        int i11 = i10 << 3;
        if (c20164a.m95405l() > i11) {
            throw new C17688w("data bits cannot fit in the QR Code" + c20164a.m95405l() + " > " + i11);
        }
        for (int i12 = 0; i12 < 4 && c20164a.m95405l() < i11; i12++) {
            c20164a.m95395a(false);
        }
        int iM95405l = c20164a.m95405l() & 7;
        if (iM95405l > 0) {
            while (iM95405l < 8) {
                c20164a.m95395a(false);
                iM95405l++;
            }
        }
        int iM95406m = i10 - c20164a.m95406m();
        for (int i13 = 0; i13 < iM95406m; i13++) {
            c20164a.m95397c((i13 & 1) == 0 ? 236 : 17, 8);
        }
        if (c20164a.m95405l() != i11) {
            throw new C17688w("Bits size does not equal capacity");
        }
    }

    /* JADX INFO: renamed from: v */
    public static boolean m89720v(int i10, C17698j c17698j, EnumC17694f enumC17694f) {
        return c17698j.m86309h() - c17698j.m86308f(enumC17694f).m86316d() >= (i10 + 7) / 8;
    }
}
