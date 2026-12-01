package p633t4;

import p631t2.C18615i0;

/* JADX INFO: renamed from: t4.m0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18674m0 {
    /* JADX INFO: renamed from: a */
    public static int m90616a(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] != 71) {
            i10++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m90617b(byte[] bArr, int i10, int i11, int i12) {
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
    public static long m90618c(C18615i0 c18615i0, int i10, int i11) {
        c18615i0.m90112a0(i10);
        if (c18615i0.m90111a() < 5) {
            return -9223372036854775807L;
        }
        int iM90132u = c18615i0.m90132u();
        if ((8388608 & iM90132u) != 0 || ((2096896 & iM90132u) >> 8) != i11 || (iM90132u & 32) == 0 || c18615i0.m90096L() < 7 || c18615i0.m90111a() < 7 || (c18615i0.m90096L() & 16) != 16) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[6];
        c18615i0.m90128q(bArr, 0, 6);
        return m90619d(bArr);
    }

    /* JADX INFO: renamed from: d */
    public static long m90619d(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }
}
