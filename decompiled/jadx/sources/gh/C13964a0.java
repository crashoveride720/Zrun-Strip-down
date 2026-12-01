package gh;

import p580qg.C17673h;
import p580qg.C17678m;
import p580qg.EnumC17666a;
import p732xg.C20164a;

/* JADX INFO: renamed from: gh.a0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C13964a0 extends AbstractC13989y {

    /* JADX INFO: renamed from: j */
    public static final int[] f77398j = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: k */
    public static final int[][] f77399k = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: renamed from: i */
    public final int[] f77400i = new int[4];

    /* JADX INFO: renamed from: s */
    public static String m73798s(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb2 = new StringBuilder(12);
        sb2.append(str.charAt(0));
        char c10 = cArr[5];
        switch (c10) {
            case '0':
            case '1':
            case '2':
                sb2.append(cArr, 0, 2);
                sb2.append(c10);
                sb2.append("0000");
                sb2.append(cArr, 2, 3);
                break;
            case '3':
                sb2.append(cArr, 0, 3);
                sb2.append("00000");
                sb2.append(cArr, 3, 2);
                break;
            case '4':
                sb2.append(cArr, 0, 4);
                sb2.append("00000");
                sb2.append(cArr[4]);
                break;
            default:
                sb2.append(cArr, 0, 5);
                sb2.append("0000");
                sb2.append(c10);
                break;
        }
        if (str.length() >= 8) {
            sb2.append(str.charAt(7));
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: t */
    public static void m73799t(StringBuilder sb2, int i10) throws C17678m {
        for (int i11 = 0; i11 <= 1; i11++) {
            for (int i12 = 0; i12 < 10; i12++) {
                if (i10 == f77399k[i11][i12]) {
                    sb2.insert(0, (char) (i11 + 48));
                    sb2.append((char) (i12 + 48));
                    return;
                }
            }
        }
        throw C17678m.m86252a();
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: h */
    public boolean mo73800h(String str) throws C17673h {
        return super.mo73800h(m73798s(str));
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: k */
    public int[] mo73801k(C20164a c20164a, int i10) throws C17678m {
        return AbstractC13989y.m73858n(c20164a, i10, true, f77398j);
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: l */
    public int mo73802l(C20164a c20164a, int[] iArr, StringBuilder sb2) throws C17678m {
        int[] iArr2 = this.f77400i;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int iM95405l = c20164a.m95405l();
        int i10 = iArr[1];
        int i11 = 0;
        for (int i12 = 0; i12 < 6 && i10 < iM95405l; i12++) {
            int iM73857j = AbstractC13989y.m73857j(c20164a, iArr2, i10, AbstractC13989y.f77453h);
            sb2.append((char) ((iM73857j % 10) + 48));
            for (int i13 : iArr2) {
                i10 += i13;
            }
            if (iM73857j >= 10) {
                i11 |= 1 << (5 - i12);
            }
        }
        m73799t(sb2, i11);
        return i10;
    }

    @Override // gh.AbstractC13989y
    /* JADX INFO: renamed from: q */
    public EnumC17666a mo73803q() {
        return EnumC17666a.UPC_E;
    }
}
