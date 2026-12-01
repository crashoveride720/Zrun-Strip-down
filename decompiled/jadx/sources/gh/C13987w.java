package gh;

import java.util.EnumMap;
import java.util.Map;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17684s;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.w */
/* JADX INFO: loaded from: classes4.dex */
public final class C13987w {

    /* JADX INFO: renamed from: c */
    public static final int[] f77443c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* JADX INFO: renamed from: a */
    public final int[] f77444a = new int[4];

    /* JADX INFO: renamed from: b */
    public final StringBuilder f77445b = new StringBuilder();

    /* JADX INFO: renamed from: c */
    public static int m73849c(int i10) throws C17678m {
        for (int i11 = 0; i11 < 10; i11++) {
            if (i10 == f77443c[i11]) {
                return i11;
            }
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: d */
    public static int m73850d(CharSequence charSequence) {
        int length = charSequence.length();
        int iCharAt = 0;
        for (int i10 = length - 2; i10 >= 0; i10 -= 2) {
            iCharAt += charSequence.charAt(i10) - '0';
        }
        int iCharAt2 = iCharAt * 3;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            iCharAt2 += charSequence.charAt(i11) - '0';
        }
        return (iCharAt2 * 3) % 10;
    }

    /* JADX INFO: renamed from: e */
    public static String m73851e(String str) {
        String str2;
        byte b10 = 0;
        char cCharAt = str.charAt(0);
        if (cCharAt == '0') {
            str2 = "£";
        } else if (cCharAt != '5') {
            str2 = "";
            if (cCharAt == '9') {
                switch (str.hashCode()) {
                    case 54118329:
                        if (!str.equals("90000")) {
                            b10 = -1;
                        }
                        break;
                    case 54395376:
                        b10 = !str.equals("99990") ? (byte) -1 : (byte) 1;
                        break;
                    case 54395377:
                        b10 = !str.equals("99991") ? (byte) -1 : (byte) 2;
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        return null;
                    case 1:
                        return "Used";
                    case 2:
                        return "0.00";
                }
            }
        } else {
            str2 = "$";
        }
        int i10 = Integer.parseInt(str.substring(1));
        String strValueOf = String.valueOf(i10 / 100);
        int i11 = i10 % 100;
        return str2 + strValueOf + '.' + (i11 < 10 ? "0".concat(String.valueOf(i11)) : String.valueOf(i11));
    }

    /* JADX INFO: renamed from: f */
    public static Map<EnumC17684s, Object> m73852f(String str) {
        String strM73851e;
        if (str.length() != 5 || (strM73851e = m73851e(str)) == null) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC17684s.class);
        enumMap.put(EnumC17684s.SUGGESTED_PRICE, strM73851e);
        return enumMap;
    }

    /* JADX INFO: renamed from: a */
    public final int m73853a(C20164a c20164a, int[] iArr, StringBuilder sb2) throws C17678m {
        int[] iArr2 = this.f77444a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM95405l = c20164a.m95405l();
        int iM95404k = iArr[1];
        int i10 = 0;
        for (int i11 = 0; i11 < 5 && iM95404k < iM95405l; i11++) {
            int iM73857j = AbstractC13989y.m73857j(c20164a, iArr2, iM95404k, AbstractC13989y.f77453h);
            sb2.append((char) ((iM73857j % 10) + 48));
            for (int i12 : iArr2) {
                iM95404k += i12;
            }
            if (iM73857j >= 10) {
                i10 |= 1 << (4 - i11);
            }
            if (i11 != 4) {
                iM95404k = c20164a.m95404k(c20164a.m95403j(iM95404k));
            }
        }
        if (sb2.length() != 5) {
            throw C17678m.m86252a();
        }
        if (m73850d(sb2.toString()) == m73849c(i10)) {
            return iM95404k;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: b */
    public C17683r m73854b(int i10, C20164a c20164a, int[] iArr) throws C17678m {
        StringBuilder sb2 = this.f77445b;
        sb2.setLength(0);
        int iM73853a = m73853a(c20164a, iArr, sb2);
        String string = sb2.toString();
        Map<EnumC17684s, Object> mapM73852f = m73852f(string);
        float f10 = i10;
        C17683r c17683r = new C17683r(string, null, new C17685t[]{new C17685t((iArr[0] + iArr[1]) / 2.0f, f10), new C17685t(iM73853a, f10)}, EnumC17666a.UPC_EAN_EXTENSION);
        if (mapM73852f != null) {
            c17683r.m86260g(mapM73852f);
        }
        return c17683r;
    }
}
