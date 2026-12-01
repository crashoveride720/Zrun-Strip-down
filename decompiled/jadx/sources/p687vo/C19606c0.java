package p687vo;

import java.nio.ByteBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.util.Comparator;
import kotlin.jvm.internal.C15518n0;
import p614rp.C18239n;
import p765yn.AbstractC20776d;
import to.C18912h;

/* JADX INFO: renamed from: vo.c0 */
/* JADX INFO: loaded from: classes5.dex */
public class C19606c0 extends C19604b0 {
    /* JADX INFO: renamed from: A */
    public static String m93808A(char[] cArr, int i10, int i11) {
        cArr.getClass();
        AbstractC20776d.f101994a.m97572a(i10, i11, cArr.length);
        return new String(cArr, i10, i11 - i10);
    }

    /* JADX INFO: renamed from: B */
    public static String m93809B(byte[] bArr) {
        bArr.getClass();
        return new String(bArr, C19605c.f98122b);
    }

    /* JADX INFO: renamed from: C */
    public static final String m93810C(byte[] bArr, int i10, int i11, boolean z10) {
        bArr.getClass();
        AbstractC20776d.f101994a.m97572a(i10, i11, bArr.length);
        if (!z10) {
            return new String(bArr, i10, i11 - i10, C19605c.f98122b);
        }
        CharsetDecoder charsetDecoderNewDecoder = C19605c.f98122b.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
        String string = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(bArr, i10, i11 - i10)).toString();
        string.getClass();
        return string;
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ String m93811D(byte[] bArr, int i10, int i11, boolean z10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = bArr.length;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        return m93810C(bArr, i10, i11, z10);
    }

    /* JADX INFO: renamed from: E */
    public static byte[] m93812E(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(C19605c.f98122b);
        bytes.getClass();
        return bytes;
    }

    /* JADX INFO: renamed from: F */
    public static boolean m93813F(String str, String str2, boolean z10) {
        str.getClass();
        str2.getClass();
        return !z10 ? str.endsWith(str2) : m93818K(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }

    /* JADX INFO: renamed from: G */
    public static /* synthetic */ boolean m93814G(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93813F(str, str2, z10);
    }

    /* JADX INFO: renamed from: H */
    public static boolean m93815H(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ boolean m93816I(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93815H(str, str2, z10);
    }

    /* JADX INFO: renamed from: J */
    public static Comparator<String> m93817J(C15518n0 c15518n0) {
        c15518n0.getClass();
        Comparator<String> comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        return comparator;
    }

    /* JADX INFO: renamed from: K */
    public static boolean m93818K(String str, int i10, String str2, int i11, int i12, boolean z10) {
        str.getClass();
        str2.getClass();
        return !z10 ? str.regionMatches(i10, str2, i11, i12) : str.regionMatches(z10, i10, str2, i11, i12);
    }

    /* JADX INFO: renamed from: L */
    public static /* synthetic */ boolean m93819L(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 16) != 0) {
            z10 = false;
        }
        return m93818K(str, i10, str2, i11, i12, z10);
    }

    /* JADX INFO: renamed from: M */
    public static String m93820M(CharSequence charSequence, int i10) {
        charSequence.getClass();
        if (i10 < 0) {
            C18239n.m88708a("Count 'n' must be non-negative, but was ", i10, 46);
            return null;
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length != 1) {
            StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
            if (1 <= i10) {
                while (true) {
                    sb2.append(charSequence);
                    if (i11 == i10) {
                        break;
                    }
                    i11++;
                }
            }
            return sb2.toString();
        }
        char cCharAt = charSequence.charAt(0);
        char[] cArr = new char[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            cArr[i12] = cCharAt;
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: N */
    public static final String m93821N(String str, char c10, char c11, boolean z10) {
        str.getClass();
        if (!z10) {
            String strReplace = str.replace(c10, c11);
            strReplace.getClass();
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (C19603b.m93800d(cCharAt, c10, z10)) {
                cCharAt = c11;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: O */
    public static final String m93822O(String str, String str2, String str3, boolean z10) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        int i10 = 0;
        int iM93911i0 = C19614g0.m93911i0(str, str2, 0, z10);
        if (iM93911i0 < 0) {
            return str;
        }
        int length = str2.length();
        int iM91892d = C18912h.m91892d(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i10, iM93911i0);
            sb2.append(str3);
            i10 = iM93911i0 + length;
            if (iM93911i0 >= str.length()) {
                break;
            }
            iM93911i0 = C19614g0.m93911i0(str, str2, iM93911i0 + iM91892d, z10);
        } while (iM93911i0 > 0);
        sb2.append((CharSequence) str, i10, str.length());
        return sb2.toString();
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ String m93823P(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return m93821N(str, c10, c11, z10);
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ String m93824Q(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return m93822O(str, str2, str3, z10);
    }

    /* JADX INFO: renamed from: R */
    public static boolean m93825R(String str, String str2, int i10, boolean z10) {
        str.getClass();
        str2.getClass();
        return !z10 ? str.startsWith(str2, i10) : m93818K(str, i10, str2, 0, str2.length(), z10);
    }

    /* JADX INFO: renamed from: S */
    public static boolean m93826S(String str, String str2, boolean z10) {
        str.getClass();
        str2.getClass();
        return !z10 ? str.startsWith(str2) : m93818K(str, 0, str2, 0, str2.length(), z10);
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ boolean m93827T(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m93825R(str, str2, i10, z10);
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ boolean m93828U(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m93826S(str, str2, z10);
    }

    /* JADX INFO: renamed from: z */
    public static String m93829z(char[] cArr) {
        cArr.getClass();
        return new String(cArr);
    }
}
