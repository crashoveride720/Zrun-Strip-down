package gh;

import java.util.EnumMap;
import java.util.Map;
import p580qg.C17678m;
import p580qg.C17683r;
import p580qg.C17685t;
import p580qg.EnumC17666a;
import p580qg.EnumC17684s;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.v */
/* JADX INFO: loaded from: classes4.dex */
public final class C13986v {

    /* JADX INFO: renamed from: a */
    public final int[] f77441a = new int[4];

    /* JADX INFO: renamed from: b */
    public final StringBuilder f77442b = new StringBuilder();

    /* JADX INFO: renamed from: c */
    public static Map<EnumC17684s, Object> m73846c(String str) {
        if (str.length() != 2) {
            return null;
        }
        EnumMap enumMap = new EnumMap(EnumC17684s.class);
        enumMap.put(EnumC17684s.ISSUE_NUMBER, Integer.valueOf(str));
        return enumMap;
    }

    /* JADX INFO: renamed from: a */
    public final int m73847a(C20164a c20164a, int[] iArr, StringBuilder sb2) throws C17678m {
        int[] iArr2 = this.f77441a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM95405l = c20164a.m95405l();
        int iM95404k = iArr[1];
        int i10 = 0;
        for (int i11 = 0; i11 < 2 && iM95404k < iM95405l; i11++) {
            int iM73857j = AbstractC13989y.m73857j(c20164a, iArr2, iM95404k, AbstractC13989y.f77453h);
            sb2.append((char) ((iM73857j % 10) + 48));
            for (int i12 : iArr2) {
                iM95404k += i12;
            }
            if (iM73857j >= 10) {
                i10 |= 1 << (1 - i11);
            }
            if (i11 != 1) {
                iM95404k = c20164a.m95404k(c20164a.m95403j(iM95404k));
            }
        }
        if (sb2.length() != 2) {
            throw C17678m.m86252a();
        }
        if (Integer.parseInt(sb2.toString()) % 4 == i10) {
            return iM95404k;
        }
        throw C17678m.m86252a();
    }

    /* JADX INFO: renamed from: b */
    public C17683r m73848b(int i10, C20164a c20164a, int[] iArr) throws C17678m {
        StringBuilder sb2 = this.f77442b;
        sb2.setLength(0);
        int iM73847a = m73847a(c20164a, iArr, sb2);
        String string = sb2.toString();
        Map<EnumC17684s, Object> mapM73846c = m73846c(string);
        float f10 = i10;
        C17683r c17683r = new C17683r(string, null, new C17685t[]{new C17685t((iArr[0] + iArr[1]) / 2.0f, f10), new C17685t(iM73847a, f10)}, EnumC17666a.UPC_EAN_EXTENSION);
        if (mapM73846c != null) {
            c17683r.m86260g(mapM73846c);
        }
        return c17683r;
    }
}
