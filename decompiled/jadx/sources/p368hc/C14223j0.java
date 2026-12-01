package p368hc;

import p456ld.C15681b0;

/* JADX INFO: renamed from: hc.j0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14223j0 {
    /* JADX INFO: renamed from: a */
    public static int m74791a(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] != 71) {
            i10++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m74792b(byte[] bArr, int i10, int i11, int i12) {
        int i13 = 0;
        for (int i14 = -4; i14 <= 4; i14++) {
            int i15 = (i14 * 188) + i12;
            if (i15 < i10 || i15 >= i11 || bArr[i15] != 71) {
                i13 = 0;
            } else {
                i13++;
                if (i13 == 5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static long m74793c(C15681b0 c15681b0, int i10, int i11) {
        c15681b0.m80434P(i10);
        if (c15681b0.m80436a() < 5) {
            return -9223372036854775807L;
        }
        int iM80449n = c15681b0.m80449n();
        if ((8388608 & iM80449n) != 0 || ((2096896 & iM80449n) >> 8) != i11 || (iM80449n & 32) == 0 || c15681b0.m80422D() < 7 || c15681b0.m80436a() < 7 || (c15681b0.m80422D() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        c15681b0.m80445j(bArr, 0, 6);
        return m74794d(bArr);
    }

    /* JADX INFO: renamed from: d */
    public static long m74794d(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
