package p687vo;

import com.jieli.jl_rcsp.util.CHexConver;
import p765yn.AbstractC20776d;
import to.C18912h;

/* JADX INFO: renamed from: vo.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C19609e {

    /* JADX INFO: renamed from: a */
    public static final int[] f98140a;

    /* JADX INFO: renamed from: b */
    public static final int[] f98141b;

    /* JADX INFO: renamed from: c */
    public static final int[] f98142c;

    /* JADX INFO: renamed from: d */
    public static final long[] f98143d;

    static {
        int[] iArr = new int[256];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            iArr[i11] = "0123456789abcdef".charAt(i11 & 15) | ("0123456789abcdef".charAt(i11 >> 4) << '\b');
        }
        f98140a = iArr;
        int[] iArr2 = new int[256];
        for (int i12 = 0; i12 < 256; i12++) {
            iArr2[i12] = CHexConver.f65630a.charAt(i12 & 15) | (CHexConver.f65630a.charAt(i12 >> 4) << '\b');
        }
        f98141b = iArr2;
        int[] iArr3 = new int[256];
        for (int i13 = 0; i13 < 256; i13++) {
            iArr3[i13] = -1;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i14)] = i15;
            i14++;
            i15++;
        }
        int i16 = 0;
        int i17 = 0;
        while (i16 < CHexConver.f65630a.length()) {
            iArr3[CHexConver.f65630a.charAt(i16)] = i17;
            i16++;
            i17++;
        }
        f98142c = iArr3;
        long[] jArr = new long[256];
        for (int i18 = 0; i18 < 256; i18++) {
            jArr[i18] = -1;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i19)] = i20;
            i19++;
            i20++;
        }
        int i21 = 0;
        while (i10 < CHexConver.f65630a.length()) {
            jArr[CHexConver.f65630a.charAt(i10)] = i21;
            i10++;
            i21++;
        }
        f98143d = jArr;
    }

    /* JADX INFO: renamed from: a */
    public static final void m93837a(String str, int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if (i13 < 1) {
            m93846j(str, i10, i11, "at least", 1);
        } else if (i13 > i12) {
            m93839c(str, i10, (i13 + i10) - i12);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m93838b(String str, int i10, int i11, String str2, String str3, boolean z10, int i12) {
        if ((i11 - i10) - str2.length() <= str3.length()) {
            m93847k(str, i10, i11, str2, str3);
        }
        if (str2.length() != 0) {
            int length = str2.length();
            for (int i13 = 0; i13 < length; i13++) {
                if (!C19603b.m93800d(str2.charAt(i13), str.charAt(i10 + i13), z10)) {
                    m93848l(str, i10, i11, str2, "prefix");
                }
            }
            i10 += str2.length();
        }
        int length2 = i11 - str3.length();
        if (str3.length() != 0) {
            int length3 = str3.length();
            for (int i14 = 0; i14 < length3; i14++) {
                if (!C19603b.m93800d(str3.charAt(i14), str.charAt(length2 + i14), z10)) {
                    m93848l(str, length2, i11, str3, "suffix");
                }
            }
        }
        m93837a(str, i10, length2, i12);
    }

    /* JADX INFO: renamed from: c */
    public static final void m93839c(String str, int i10, int i11) {
        while (i10 < i11) {
            if (str.charAt(i10) != '0') {
                throw new NumberFormatException("Expected the hexadecimal digit '0' at index " + i10 + ", but was '" + str.charAt(i10) + "'.\nThe result won't fit the type being parsed.");
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final int[] m93840d() {
        return f98140a;
    }

    /* JADX INFO: renamed from: e */
    public static final long m93841e(String str, int i10, int i11, C19611f c19611f) {
        str.getClass();
        c19611f.getClass();
        return m93843g(str, i10, i11, c19611f, 16);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m93842f(String str, int i10, int i11, C19611f c19611f, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = str.length();
        }
        if ((i12 & 4) != 0) {
            c19611f = C19611f.f98146d.m93854a();
        }
        return m93841e(str, i10, i11, c19611f);
    }

    /* JADX INFO: renamed from: g */
    public static final long m93843g(String str, int i10, int i11, C19611f c19611f, int i12) {
        AbstractC20776d.f101994a.m97572a(i10, i11, str.length());
        C19611f.c cVarM93850b = c19611f.m93850b();
        if (cVarM93850b.m93860f()) {
            m93837a(str, i10, i11, i12);
            return m93844h(str, i10, i11);
        }
        String strM93858d = cVarM93850b.m93858d();
        String strM93859e = cVarM93850b.m93859e();
        m93838b(str, i10, i11, strM93858d, strM93859e, cVarM93850b.m93857c(), i12);
        return m93844h(str, i10 + strM93858d.length(), i11 - strM93859e.length());
    }

    /* JADX INFO: renamed from: h */
    public static final long m93844h(String str, int i10, int i11) {
        long j10 = 0;
        while (i10 < i11) {
            long j11 = j10 << 4;
            char cCharAt = str.charAt(i10);
            if ((cCharAt >>> '\b') == 0) {
                long j12 = f98143d[cCharAt];
                if (j12 >= 0) {
                    j10 = j11 | j12;
                    i10++;
                }
            }
            m93845i(str, i10);
            C19620j0.m93943a();
            return 0L;
        }
        return j10;
    }

    /* JADX INFO: renamed from: i */
    public static final Void m93845i(String str, int i10) {
        throw new NumberFormatException("Expected a hexadecimal digit at index " + i10 + ", but was " + str.charAt(i10));
    }

    /* JADX INFO: renamed from: j */
    public static final void m93846j(String str, int i10, int i11, String str2, int i12) {
        str.getClass();
        throw new NumberFormatException("Expected " + str2 + ' ' + i12 + " hexadecimal digits at index " + i10 + ", but was \"" + str.substring(i10, i11) + "\" of length " + (i11 - i10));
    }

    /* JADX INFO: renamed from: k */
    public static final void m93847k(String str, int i10, int i11, String str2, String str3) {
        str.getClass();
        throw new NumberFormatException("Expected a hexadecimal number with prefix \"" + str2 + "\" and suffix \"" + str3 + "\", but was " + str.substring(i10, i11));
    }

    /* JADX INFO: renamed from: l */
    public static final void m93848l(String str, int i10, int i11, String str2, String str3) {
        int iM91896h = C18912h.m91896h(str2.length() + i10, i11);
        str.getClass();
        throw new NumberFormatException("Expected " + str3 + " \"" + str2 + "\" at index " + i10 + ", but was " + str.substring(i10, iM91896h));
    }
}
