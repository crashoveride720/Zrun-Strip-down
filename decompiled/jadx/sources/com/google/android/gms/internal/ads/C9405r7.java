package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.r7 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9405r7 {

    /* JADX INFO: renamed from: a */
    public final List f55382a;

    /* JADX INFO: renamed from: b */
    public final int f55383b;

    /* JADX INFO: renamed from: c */
    public final String f55384c;

    /* JADX INFO: renamed from: d */
    public final int f55385d;

    public C9405r7(List list, int i10, String str, int i11) {
        this.f55382a = list;
        this.f55383b = i10;
        this.f55384c = str;
        this.f55385d = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C9405r7 m54975a(rq2 rq2Var) throws C8896dj {
        int iM55249R;
        int iM55249R2;
        int i10;
        int i11;
        int i12;
        try {
            if (rq2Var.m55258b() != 0) {
                throw C8896dj.m48237b("Unsupported VVC version", null);
            }
            int iM55249R3 = rq2Var.m55249R();
            int i13 = iM55249R3 >> 1;
            int i14 = 1;
            String str = "L";
            if ((iM55249R3 & 1) != 0) {
                rq2Var.m55241J(1);
                int iM55249R4 = rq2Var.m55249R() >> 4;
                iM55249R = rq2Var.m55249R() >> 5;
                int iM55249R5 = rq2Var.m55249R() & 63;
                int iM55249R6 = rq2Var.m55249R();
                i10 = iM55249R6 >> 1;
                str = (iM55249R6 & 1) != 0 ? "H" : "L";
                iM55249R2 = rq2Var.m55249R();
                rq2Var.m55241J(iM55249R5);
                int i15 = iM55249R4 & 7;
                if (i15 > 1) {
                    int iM55249R7 = rq2Var.m55249R();
                    for (int i16 = 0; i16 < i15 - 1; i16++) {
                        if (((iM55249R7 >> (7 - i16)) & 1) != 0) {
                            rq2Var.m55241J(1);
                        }
                    }
                }
                rq2Var.m55241J(rq2Var.m55249R() * 4);
                rq2Var.m55241J(6);
            } else {
                iM55249R = 0;
                iM55249R2 = 0;
                i10 = 0;
            }
            int iM55249R8 = rq2Var.m55249R();
            int iM55237F = rq2Var.m55237F();
            int i17 = 0;
            int i18 = 0;
            while (true) {
                i11 = 12;
                i12 = 13;
                if (i17 >= iM55249R8) {
                    break;
                }
                int iM55249R9 = rq2Var.m55249R() & 31;
                int iM55250S = (iM55249R9 == 13 || iM55249R9 == 12) ? 1 : rq2Var.m55250S();
                for (int i19 = 0; i19 < iM55250S; i19++) {
                    int iM55250S2 = rq2Var.m55250S();
                    i18 += iM55250S2 + 4;
                    rq2Var.m55241J(iM55250S2);
                }
                i17++;
            }
            rq2Var.m55238G(iM55237F);
            byte[] bArr = new byte[i18];
            int i20 = 0;
            int i21 = 0;
            while (i20 < iM55249R8) {
                int iM55249R10 = rq2Var.m55249R() & 31;
                int iM55250S3 = (iM55249R10 == i12 || iM55249R10 == i11) ? i14 : rq2Var.m55250S();
                int i22 = i14;
                for (int i23 = 0; i23 < iM55250S3; i23++) {
                    int iM55250S4 = rq2Var.m55250S();
                    System.arraycopy(g54.f48158a, 0, bArr, i21, 4);
                    int i24 = i21 + 4;
                    rq2Var.m55243L(bArr, i24, iM55250S4);
                    i21 = i24 + iM55250S4;
                }
                i20++;
                i14 = i22;
                i11 = 12;
                i12 = 13;
            }
            return new C9405r7(m94.m52736s(bArr), (i13 & 3) + 1, String.format(Locale.US, "vvc1.%d.%s%d", Integer.valueOf(i10), str, Integer.valueOf(iM55249R2)), iM55249R + 8);
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw C8896dj.m48237b("Error parsing VVC configuration", e10);
        }
    }
}
