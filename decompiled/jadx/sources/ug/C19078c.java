package ug;

import com.baidu.p055ar.C3050d0;
import p490n6.C16412h0;
import p732xg.C20164a;
import p732xg.C20165b;
import p784zg.C21248a;
import p784zg.C21251d;

/* JADX INFO: renamed from: ug.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C19078c {

    /* JADX INFO: renamed from: a */
    public static final int[] f96740a = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    /* JADX INFO: renamed from: a */
    public static int[] m92476a(C20164a c20164a, int i10, int i11) {
        int[] iArr = new int[i11];
        int iM95405l = c20164a.m95405l() / i10;
        for (int i12 = 0; i12 < iM95405l; i12++) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                i13 |= c20164a.m95401h((i12 * i10) + i14) ? 1 << ((i10 - i14) - 1) : 0;
            }
            iArr[i12] = i13;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static void m92477b(C20165b c20165b, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12 += 2) {
            int i13 = i10 - i12;
            int i14 = i13;
            while (true) {
                int i15 = i10 + i12;
                if (i14 <= i15) {
                    c20165b.m95425n(i14, i13);
                    c20165b.m95425n(i14, i15);
                    c20165b.m95425n(i13, i14);
                    c20165b.m95425n(i15, i14);
                    i14++;
                }
            }
        }
        int i16 = i10 - i11;
        c20165b.m95425n(i16, i16);
        int i17 = i16 + 1;
        c20165b.m95425n(i17, i16);
        c20165b.m95425n(i16, i17);
        int i18 = i10 + i11;
        c20165b.m95425n(i18, i16);
        c20165b.m95425n(i18, i17);
        c20165b.m95425n(i18, i18 - 1);
    }

    /* JADX INFO: renamed from: c */
    public static void m92478c(C20165b c20165b, boolean z10, int i10, C20164a c20164a) {
        int i11 = i10 / 2;
        int i12 = 0;
        if (z10) {
            while (i12 < 7) {
                int i13 = (i11 - 3) + i12;
                if (c20164a.m95401h(i12)) {
                    c20165b.m95425n(i13, i11 - 5);
                }
                if (c20164a.m95401h(i12 + 7)) {
                    c20165b.m95425n(i11 + 5, i13);
                }
                if (c20164a.m95401h(20 - i12)) {
                    c20165b.m95425n(i13, i11 + 5);
                }
                if (c20164a.m95401h(27 - i12)) {
                    c20165b.m95425n(i11 - 5, i13);
                }
                i12++;
            }
            return;
        }
        while (i12 < 10) {
            int i14 = (i11 - 5) + i12 + (i12 / 5);
            if (c20164a.m95401h(i12)) {
                c20165b.m95425n(i14, i11 - 7);
            }
            if (c20164a.m95401h(i12 + 10)) {
                c20165b.m95425n(i11 + 7, i14);
            }
            if (c20164a.m95401h(29 - i12)) {
                c20165b.m95425n(i14, i11 + 7);
            }
            if (c20164a.m95401h(39 - i12)) {
                c20165b.m95425n(i11 - 7, i14);
            }
            i12++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static C19076a m92479d(byte[] bArr, int i10, int i11) {
        C20164a c20164aM92483h;
        int i12;
        boolean z10;
        int iAbs;
        int iM92484i;
        int i13;
        C20164a c20164aM92488a = new C19079d(bArr).m92488a();
        int iM95405l = ((c20164aM92488a.m95405l() * i10) / 100) + 11;
        int iM95405l2 = c20164aM92488a.m95405l() + iM95405l;
        int i14 = 1;
        if (i11 != 0) {
            boolean z11 = i11 < 0;
            iAbs = Math.abs(i11);
            if (iAbs > (z11 ? 4 : 32)) {
                C3050d0.m13405a("Illegal value %s for layers", new Object[]{Integer.valueOf(i11)});
                return null;
            }
            iM92484i = m92484i(iAbs, z11);
            i12 = f96740a[iAbs];
            int i15 = iM92484i - (iM92484i % i12);
            c20164aM92483h = m92483h(c20164aM92488a, i12);
            z10 = z11;
            if (c20164aM92483h.m95405l() + iM95405l > i15) {
                C16412h0.m82600a("Data to large for user specified layer");
                return null;
            }
            if (z11) {
                z10 = z11;
                if (c20164aM92483h.m95405l() > (i12 << 6)) {
                    C16412h0.m82600a("Data to large for user specified layer");
                    return null;
                }
            }
        } else {
            C20164a c20164aM92483h2 = null;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                if (i16 > 32) {
                    C16412h0.m82600a("Data too large for an Aztec code");
                    return null;
                }
                boolean z12 = i16 <= 3 ? i14 : 0;
                int i18 = z12 != 0 ? i16 + 1 : i16;
                int iM92484i2 = m92484i(i18, z12);
                if (iM95405l2 <= iM92484i2) {
                    if (c20164aM92483h2 == null || i17 != f96740a[i18]) {
                        int i19 = f96740a[i18];
                        i17 = i19;
                        c20164aM92483h2 = m92483h(c20164aM92488a, i19);
                    }
                    int i20 = iM92484i2 - (iM92484i2 % i17);
                    if ((z12 == 0 || c20164aM92483h2.m95405l() <= (i17 << 6)) && c20164aM92483h2.m95405l() + iM95405l <= i20) {
                        c20164aM92483h = c20164aM92483h2;
                        i12 = i17;
                        z10 = z12;
                        iAbs = i18;
                        iM92484i = iM92484i2;
                        break;
                    }
                }
                i16++;
                i14 = i14;
            }
        }
        C20164a c20164aM92480e = m92480e(c20164aM92483h, iM92484i, i12);
        int iM95405l3 = c20164aM92483h.m95405l() / i12;
        C20164a c20164aM92481f = m92481f(z10, iAbs, iM95405l3);
        int i21 = (z10 ? 11 : 14) + (iAbs << 2);
        int[] iArr = new int[i21];
        int i22 = 2;
        if (z10) {
            for (int i23 = 0; i23 < i21; i23++) {
                iArr[i23] = i23;
            }
            i13 = i21;
        } else {
            int i24 = i21 / 2;
            i13 = i21 + 1 + (((i24 - 1) / 15) * 2);
            int i25 = i13 / 2;
            for (int i26 = 0; i26 < i24; i26++) {
                int i27 = (i26 / 15) + i26;
                iArr[(i24 - i26) - i14] = (i25 - i27) - 1;
                iArr[i24 + i26] = i27 + i25 + i14;
            }
        }
        C20165b c20165b = new C20165b(i13);
        int i28 = 0;
        for (int i29 = 0; i29 < iAbs; i29++) {
            int i30 = ((iAbs - i29) << i22) + (z10 ? 9 : 12);
            for (int i31 = 0; i31 < i30; i31++) {
                int i32 = i31 << 1;
                int i33 = 0;
                while (i33 < i22) {
                    int i34 = i14;
                    if (c20164aM92480e.m95401h(i28 + i32 + i33)) {
                        int i35 = i29 << 1;
                        c20165b.m95425n(iArr[i35 + i33], iArr[i35 + i31]);
                    }
                    if (c20164aM92480e.m95401h((i30 << 1) + i28 + i32 + i33)) {
                        int i36 = i29 << 1;
                        c20165b.m95425n(iArr[i36 + i31], iArr[((i21 - 1) - i36) - i33]);
                    }
                    if (c20164aM92480e.m95401h((i30 << 2) + i28 + i32 + i33)) {
                        int i37 = (i21 - 1) - (i29 << 1);
                        c20165b.m95425n(iArr[i37 - i33], iArr[i37 - i31]);
                    }
                    if (c20164aM92480e.m95401h((i30 * 6) + i28 + i32 + i33)) {
                        int i38 = i29 << 1;
                        c20165b.m95425n(iArr[((i21 - 1) - i38) - i31], iArr[i38 + i33]);
                    }
                    i33++;
                    i14 = i34;
                    i22 = i22;
                }
            }
            i28 += i30 << 3;
        }
        m92478c(c20165b, z10, i13, c20164aM92481f);
        if (z10) {
            m92477b(c20165b, i13 / 2, 5);
        } else {
            int i39 = i13 / 2;
            m92477b(c20165b, i39, 7);
            int i40 = 0;
            int i41 = 0;
            while (i41 < (i21 / 2) - 1) {
                for (int i42 = i39 & 1; i42 < i13; i42 += 2) {
                    int i43 = i39 - i40;
                    c20165b.m95425n(i43, i42);
                    int i44 = i39 + i40;
                    c20165b.m95425n(i44, i42);
                    c20165b.m95425n(i42, i43);
                    c20165b.m95425n(i42, i44);
                }
                i41 += 15;
                i40 += 16;
            }
        }
        C19076a c19076a = new C19076a();
        c19076a.m92471c(z10);
        c19076a.m92474f(i13);
        c19076a.m92472d(iAbs);
        c19076a.m92470b(iM95405l3);
        c19076a.m92473e(c20165b);
        return c19076a;
    }

    /* JADX INFO: renamed from: e */
    public static C20164a m92480e(C20164a c20164a, int i10, int i11) {
        int iM95405l = c20164a.m95405l() / i11;
        C21251d c21251d = new C21251d(m92482g(i11));
        int i12 = i10 / i11;
        int[] iArrM92476a = m92476a(c20164a, i11, i12);
        c21251d.m99092b(iArrM92476a, i12 - iM95405l);
        C20164a c20164a2 = new C20164a();
        c20164a2.m95397c(0, i10 % i11);
        for (int i13 : iArrM92476a) {
            c20164a2.m95397c(i13, i11);
        }
        return c20164a2;
    }

    /* JADX INFO: renamed from: f */
    public static C20164a m92481f(boolean z10, int i10, int i11) {
        C20164a c20164a = new C20164a();
        if (z10) {
            c20164a.m95397c(i10 - 1, 2);
            c20164a.m95397c(i11 - 1, 6);
            return m92480e(c20164a, 28, 4);
        }
        c20164a.m95397c(i10 - 1, 5);
        c20164a.m95397c(i11 - 1, 11);
        return m92480e(c20164a, 40, 4);
    }

    /* JADX INFO: renamed from: g */
    public static C21248a m92482g(int i10) {
        if (i10 == 4) {
            return C21248a.f102989k;
        }
        if (i10 == 6) {
            return C21248a.f102988j;
        }
        if (i10 == 8) {
            return C21248a.f102992n;
        }
        if (i10 == 10) {
            return C21248a.f102987i;
        }
        if (i10 == 12) {
            return C21248a.f102986h;
        }
        C16412h0.m82600a("Unsupported word size ".concat(String.valueOf(i10)));
        return null;
    }

    /* JADX INFO: renamed from: h */
    public static C20164a m92483h(C20164a c20164a, int i10) {
        C20164a c20164a2 = new C20164a();
        int iM95405l = c20164a.m95405l();
        int i11 = (1 << i10) - 2;
        int i12 = 0;
        while (i12 < iM95405l) {
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int i15 = i12 + i14;
                if (i15 >= iM95405l || c20164a.m95401h(i15)) {
                    i13 |= 1 << ((i10 - 1) - i14);
                }
            }
            int i16 = i13 & i11;
            if (i16 == i11) {
                c20164a2.m95397c(i16, i10);
            } else {
                if (i16 == 0) {
                    c20164a2.m95397c(i13 | 1, i10);
                } else {
                    c20164a2.m95397c(i13, i10);
                }
                i12 += i10;
            }
            i12--;
            i12 += i10;
        }
        return c20164a2;
    }

    /* JADX INFO: renamed from: i */
    public static int m92484i(int i10, boolean z10) {
        return ((z10 ? 88 : 112) + (i10 << 4)) * i10;
    }
}
