package gh;

import com.umeng.analytics.pro.C11843d0;
import java.util.Collection;
import java.util.Collections;
import p490n6.C16412h0;
import p580qg.EnumC17666a;

/* JADX INFO: renamed from: gh.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C13970f extends AbstractC13983s {
    /* JADX INFO: renamed from: h */
    public static void m73814h(int i10, int[] iArr) {
        for (int i11 = 0; i11 < 9; i11++) {
            int i12 = 1;
            if (((1 << (8 - i11)) & i10) != 0) {
                i12 = 2;
            }
            iArr[i11] = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX INFO: renamed from: i */
    public static String m73815i(String str) {
        int length = str.length();
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == 0) {
                sb2.append("%U");
            } else if (cCharAt == ' ') {
                sb2.append(cCharAt);
            } else if (cCharAt == '@') {
                sb2.append("%V");
            } else if (cCharAt == '`') {
                sb2.append("%W");
            } else if (cCharAt == '-' || cCharAt == '.') {
                sb2.append(cCharAt);
            } else if (cCharAt <= 26) {
                sb2.append('$');
                sb2.append((char) (cCharAt + '@'));
            } else if (cCharAt < ' ') {
                sb2.append('%');
                sb2.append((char) (cCharAt + '&'));
            } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                sb2.append('/');
                sb2.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb2.append(cCharAt);
            } else if (cCharAt <= '?') {
                sb2.append('%');
                sb2.append((char) (cCharAt + 11));
            } else if (cCharAt <= 'Z') {
                sb2.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb2.append('%');
                sb2.append((char) (cCharAt - 16));
            } else if (cCharAt <= 'z') {
                sb2.append('+');
                sb2.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i10) + "'");
                }
                sb2.append('%');
                sb2.append((char) (cCharAt - '+'));
            }
        }
        return sb2.toString();
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: d */
    public boolean[] mo73804d(String str) {
        int length = str.length();
        if (length > 80) {
            C16412h0.m82600a("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
            return null;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i10)) < 0) {
                str = m73815i(str);
                length = str.length();
                if (length <= 80) {
                    break;
                }
                C11843d0.m64994a("Requested contents should be less than 80 digits long, but got ", length, " (extended full ASCII mode)");
                return null;
            }
        }
        int[] iArr = new int[9];
        boolean[] zArr = new boolean[(length * 13) + 25];
        m73814h(148, iArr);
        int iM73840b = AbstractC13983s.m73840b(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iM73840b2 = iM73840b + AbstractC13983s.m73840b(zArr, iM73840b, iArr2, false);
        for (int i11 = 0; i11 < length; i11++) {
            m73814h(C13969e.f77411e["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i11))], iArr);
            int iM73840b3 = iM73840b2 + AbstractC13983s.m73840b(zArr, iM73840b2, iArr, true);
            iM73840b2 = iM73840b3 + AbstractC13983s.m73840b(zArr, iM73840b3, iArr2, false);
        }
        m73814h(148, iArr);
        AbstractC13983s.m73840b(zArr, iM73840b2, iArr, true);
        return zArr;
    }

    @Override // gh.AbstractC13983s
    /* JADX INFO: renamed from: f */
    public Collection<EnumC17666a> mo73805f() {
        return Collections.singleton(EnumC17666a.CODE_39);
    }
}
