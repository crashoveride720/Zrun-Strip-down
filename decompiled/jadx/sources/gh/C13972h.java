package gh;

import java.util.Collection;
import java.util.Collections;
import p490n6.C16412h0;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.h */
/* JADX INFO: loaded from: classes4.dex */
public class C13972h extends AbstractC13983s {
    /* JADX INFO: renamed from: h */
    public static int m73822h(boolean[] zArr, int i10, int i11) {
        for (int i12 = 0; i12 < 9; i12++) {
            boolean z10 = true;
            int i13 = i10 + i12;
            if (((1 << (8 - i12)) & i11) == 0) {
                z10 = false;
            }
            zArr[i13] = z10;
        }
        return 9;
    }

    /* JADX INFO: renamed from: i */
    public static int m73823i(String str, int i10) {
        int iIndexOf = 0;
        int i11 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i11;
            i11++;
            if (i11 > i10) {
                i11 = 1;
            }
        }
        return iIndexOf % 47;
    }

    /* JADX INFO: renamed from: j */
    public static String m73824j(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder(length << 1);
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == 0) {
                sb2.append("bU");
            } else if (cCharAt <= 26) {
                sb2.append('a');
                sb2.append((char) (cCharAt + '@'));
            } else if (cCharAt <= 31) {
                sb2.append('b');
                sb2.append((char) (cCharAt + '&'));
            } else if (cCharAt == ' ' || cCharAt == '$' || cCharAt == '%' || cCharAt == '+') {
                sb2.append(cCharAt);
            } else if (cCharAt <= ',') {
                sb2.append('c');
                sb2.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb2.append(cCharAt);
            } else if (cCharAt == ':') {
                sb2.append("cZ");
            } else if (cCharAt <= '?') {
                sb2.append('b');
                sb2.append((char) (cCharAt + 11));
            } else if (cCharAt == '@') {
                sb2.append("bV");
            } else if (cCharAt <= 'Z') {
                sb2.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb2.append('b');
                sb2.append((char) (cCharAt - 16));
            } else if (cCharAt == '`') {
                sb2.append("bW");
            } else if (cCharAt <= 'z') {
                sb2.append('d');
                sb2.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
                }
                sb2.append('b');
                sb2.append((char) (cCharAt - '+'));
            }
        }
        return sb2.toString();
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        String strM73824j = m73824j(str);
        int length = strM73824j.length();
        if (length > 80) {
            C16412h0.m82600a("Requested contents should be less than 80 digits long after converting to extended encoding, but got ".concat(String.valueOf(length)));
            return null;
        }
        boolean[] zArr = new boolean[((strM73824j.length() + 4) * 9) + 1];
        int iM73822h = m73822h(zArr, 0, C13971g.f77418e);
        for (int i10 = 0; i10 < length; i10++) {
            iM73822h += m73822h(zArr, iM73822h, C13971g.f77417d["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(strM73824j.charAt(i10))]);
        }
        int iM73823i = m73823i(strM73824j, 20);
        int[] iArr = C13971g.f77417d;
        int iM73822h2 = iM73822h + m73822h(zArr, iM73822h, iArr[iM73823i]);
        int iM73822h3 = iM73822h2 + m73822h(zArr, iM73822h2, iArr[m73823i(strM73824j + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iM73823i), 15)]);
        zArr[iM73822h3 + m73822h(zArr, iM73822h3, C13971g.f77418e)] = true;
        return zArr;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.CODE_93);
    }
}
