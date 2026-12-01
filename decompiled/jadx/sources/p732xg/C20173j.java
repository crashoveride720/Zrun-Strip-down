package p732xg;

import java.lang.reflect.Array;
import p580qg.AbstractC17667b;
import p580qg.AbstractC17675j;
import p580qg.C17678m;

/* JADX INFO: renamed from: xg.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C20173j extends C20171h {

    /* JADX INFO: renamed from: e */
    public C20165b f99857e;

    public C20173j(AbstractC17675j abstractC17675j) {
        super(abstractC17675j);
    }

    /* JADX INFO: renamed from: i */
    public static int[][] m95457i(byte[] bArr, int i10, int i11, int i12, int i13) {
        int i14 = 8;
        int i15 = i13 - 8;
        int i16 = i12 - 8;
        char c10 = 2;
        boolean z10 = true;
        int i17 = 0;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11, i10);
        int i18 = 0;
        while (i18 < i11) {
            int i19 = i18 << 3;
            if (i19 > i15) {
                i19 = i15;
            }
            int i20 = i17;
            while (i20 < i10) {
                int i21 = i20 << 3;
                if (i21 > i16) {
                    i21 = i16;
                }
                int i22 = (i19 * i12) + i21;
                char c11 = c10;
                boolean z11 = z10;
                int i23 = i17;
                int i24 = i23;
                int i25 = i24;
                int i26 = 255;
                while (i23 < i14) {
                    int i27 = i17;
                    int i28 = i25;
                    while (i27 < i14) {
                        int i29 = bArr[i22 + i27] & 255;
                        i24 += i29;
                        if (i29 < i26) {
                            i26 = i29;
                        }
                        if (i29 > i28) {
                            i28 = i29;
                        }
                        i27++;
                        i14 = 8;
                    }
                    if (i28 - i26 > 24) {
                        while (true) {
                            i23++;
                            i22 += i12;
                            if (i23 < 8) {
                                int i30 = 0;
                                for (int i31 = 8; i30 < i31; i31 = 8) {
                                    i24 += bArr[i22 + i30] & 255;
                                    i30++;
                                }
                            }
                        }
                    }
                    i23++;
                    i22 += i12;
                    i25 = i28;
                    i14 = 8;
                    i17 = 0;
                }
                int i32 = i24 >> 6;
                if (i25 - i26 <= 24) {
                    i32 = i26 / 2;
                    if (i18 > 0 && i20 > 0) {
                        int[] iArr2 = iArr[i18 - 1];
                        int i33 = i20 - 1;
                        int i34 = ((iArr2[i20] + (iArr[i18][i33] * 2)) + iArr2[i33]) / 4;
                        if (i26 < i34) {
                            i32 = i34;
                        }
                    }
                }
                iArr[i18][i20] = i32;
                i20++;
                c10 = c11;
                z10 = z11;
                i14 = 8;
                i17 = 0;
            }
            i18++;
            i14 = 8;
            i17 = 0;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    public static void m95458j(byte[] bArr, int i10, int i11, int i12, int i13, int[][] iArr, C20165b c20165b) {
        int i14 = i13 - 8;
        int i15 = i12 - 8;
        for (int i16 = 0; i16 < i11; i16++) {
            int i17 = i16 << 3;
            int i18 = i17 > i14 ? i14 : i17;
            int iM95459k = m95459k(i16, i11 - 3);
            for (int i19 = 0; i19 < i10; i19++) {
                int i20 = i19 << 3;
                int i21 = i20 > i15 ? i15 : i20;
                int iM95459k2 = m95459k(i19, i10 - 3);
                int i22 = 0;
                for (int i23 = -2; i23 <= 2; i23++) {
                    int[] iArr2 = iArr[iM95459k + i23];
                    i22 += iArr2[iM95459k2 - 2] + iArr2[iM95459k2 - 1] + iArr2[iM95459k2] + iArr2[iM95459k2 + 1] + iArr2[2 + iM95459k2];
                }
                m95460l(bArr, i21, i18, i22 / 25, i12, c20165b);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static int m95459k(int i10, int i11) {
        if (i10 < 2) {
            return 2;
        }
        return Math.min(i10, i11);
    }

    /* JADX INFO: renamed from: l */
    public static void m95460l(byte[] bArr, int i10, int i11, int i12, int i13, C20165b c20165b) {
        int i14 = (i11 * i13) + i10;
        int i15 = 0;
        while (i15 < 8) {
            for (int i16 = 0; i16 < 8; i16++) {
                if ((bArr[i14 + i16] & 255) <= i12) {
                    c20165b.m95425n(i10 + i16, i11 + i15);
                }
            }
            i15++;
            i14 += i13;
        }
    }

    @Override // p732xg.C20171h, p580qg.AbstractC17667b
    /* JADX INFO: renamed from: a */
    public AbstractC17667b mo86223a(AbstractC17675j abstractC17675j) {
        return new C20173j(abstractC17675j);
    }

    @Override // p732xg.C20171h, p580qg.AbstractC17667b
    /* JADX INFO: renamed from: b */
    public C20165b mo86224b() throws C17678m {
        C20165b c20165b = this.f99857e;
        if (c20165b != null) {
            return c20165b;
        }
        AbstractC17675j abstractC17675jM86227e = m86227e();
        int iM86247d = abstractC17675jM86227e.m86247d();
        int iM86246a = abstractC17675jM86227e.m86246a();
        if (iM86247d < 40 || iM86246a < 40) {
            this.f99857e = super.mo86224b();
        } else {
            byte[] bArrMo86241b = abstractC17675jM86227e.mo86241b();
            int i10 = iM86247d >> 3;
            if ((iM86247d & 7) != 0) {
                i10++;
            }
            int i11 = i10;
            int i12 = iM86246a >> 3;
            if ((iM86246a & 7) != 0) {
                i12++;
            }
            int i13 = i12;
            int[][] iArrM95457i = m95457i(bArrMo86241b, i11, i13, iM86247d, iM86246a);
            C20165b c20165b2 = new C20165b(iM86247d, iM86246a);
            m95458j(bArrMo86241b, i11, i13, iM86247d, iM86246a, iArrM95457i, c20165b2);
            this.f99857e = c20165b2;
        }
        return this.f99857e;
    }
}
