package bh;

import p490n6.C16412h0;
import p580qg.C17673h;
import p732xg.C20165b;

/* JADX INFO: renamed from: bh.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C1601a {

    /* JADX INFO: renamed from: a */
    public final C20165b f7272a;

    /* JADX INFO: renamed from: b */
    public final C20165b f7273b;

    /* JADX INFO: renamed from: c */
    public final C1605e f7274c;

    public C1601a(C20165b c20165b) throws C17673h {
        int iM95420i = c20165b.m95420i();
        if (iM95420i < 8 || iM95420i > 144 || (iM95420i & 1) != 0) {
            throw C17673h.m86239a();
        }
        this.f7274c = m8292j(c20165b);
        C20165b c20165bM8293a = m8293a(c20165b);
        this.f7272a = c20165bM8293a;
        this.f7273b = new C20165b(c20165bM8293a.m95423l(), c20165bM8293a.m95420i());
    }

    /* JADX INFO: renamed from: j */
    public static C1605e m8292j(C20165b c20165b) throws C17673h {
        return C1605e.m8317h(c20165b.m95420i(), c20165b.m95423l());
    }

    /* JADX INFO: renamed from: a */
    public final C20165b m8293a(C20165b c20165b) {
        int iM8322f = this.f7274c.m8322f();
        int iM8321e = this.f7274c.m8321e();
        if (c20165b.m95420i() != iM8322f) {
            C16412h0.m82600a("Dimension of bitMatrix must match the version size");
            return null;
        }
        int iM8319c = this.f7274c.m8319c();
        int iM8318b = this.f7274c.m8318b();
        int i10 = iM8322f / iM8319c;
        int i11 = iM8321e / iM8318b;
        C20165b c20165b2 = new C20165b(i11 * iM8318b, i10 * iM8319c);
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = i12 * iM8319c;
            for (int i14 = 0; i14 < i11; i14++) {
                int i15 = i14 * iM8318b;
                for (int i16 = 0; i16 < iM8319c; i16++) {
                    int i17 = ((iM8319c + 2) * i12) + 1 + i16;
                    int i18 = i13 + i16;
                    for (int i19 = 0; i19 < iM8318b; i19++) {
                        if (c20165b.m95417f(((iM8318b + 2) * i14) + 1 + i19, i17)) {
                            c20165b2.m95425n(i15 + i19, i18);
                        }
                    }
                }
            }
        }
        return c20165b2;
    }

    /* JADX INFO: renamed from: b */
    public C1605e m8294b() {
        return this.f7274c;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m8295c() throws C17673h {
        byte[] bArr = new byte[this.f7274c.m8323g()];
        int iM95420i = this.f7272a.m95420i();
        int iM95423l = this.f7272a.m95423l();
        int i10 = 0;
        boolean z10 = false;
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        int i12 = 4;
        while (true) {
            if (i12 == iM95420i && i10 == 0 && !z10) {
                bArr[i11] = (byte) m8296d(iM95420i, iM95423l);
                i12 -= 2;
                i10 += 2;
                i11++;
                z10 = true;
            } else {
                int i13 = iM95420i - 2;
                if (i12 == i13 && i10 == 0 && (iM95423l & 3) != 0 && !z11) {
                    bArr[i11] = (byte) m8297e(iM95420i, iM95423l);
                    i12 -= 2;
                    i10 += 2;
                    i11++;
                    z11 = true;
                } else if (i12 == iM95420i + 4 && i10 == 2 && (iM95423l & 7) == 0 && !z12) {
                    bArr[i11] = (byte) m8298f(iM95420i, iM95423l);
                    i12 -= 2;
                    i10 += 2;
                    i11++;
                    z12 = true;
                } else if (i12 == i13 && i10 == 0 && (iM95423l & 7) == 4 && !z13) {
                    bArr[i11] = (byte) m8299g(iM95420i, iM95423l);
                    i12 -= 2;
                    i10 += 2;
                    i11++;
                    z13 = true;
                } else {
                    while (true) {
                        if (i12 < iM95420i && i10 >= 0 && !this.f7273b.m95417f(i10, i12)) {
                            bArr[i11] = (byte) m8301i(i12, i10, iM95420i, iM95423l);
                            i11++;
                        }
                        int i14 = i12 - 2;
                        int i15 = i10 + 2;
                        if (i14 < 0 || i15 >= iM95423l) {
                            break;
                        }
                        i12 = i14;
                        i10 = i15;
                    }
                    int i16 = i12 - 1;
                    int i17 = i10 + 5;
                    while (true) {
                        if (i16 >= 0 && i17 < iM95423l && !this.f7273b.m95417f(i17, i16)) {
                            bArr[i11] = (byte) m8301i(i16, i17, iM95420i, iM95423l);
                            i11++;
                        }
                        int i18 = i16 + 2;
                        int i19 = i17 - 2;
                        if (i18 >= iM95420i || i19 < 0) {
                            break;
                        }
                        i16 = i18;
                        i17 = i19;
                    }
                    i12 = i16 + 5;
                    i10 = i17 - 1;
                }
            }
            if (i12 >= iM95420i && i10 >= iM95423l) {
                break;
            }
        }
        if (i11 == this.f7274c.m8323g()) {
            return bArr;
        }
        throw C17673h.m86239a();
    }

    /* JADX INFO: renamed from: d */
    public final int m8296d(int i10, int i11) {
        int i12 = i10 - 1;
        int i13 = (m8300h(i12, 0, i10, i11) ? 1 : 0) << 1;
        if (m8300h(i12, 1, i10, i11)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m8300h(i12, 2, i10, i11)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m8300h(0, i11 - 2, i10, i11)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        int i17 = i11 - 1;
        if (m8300h(0, i17, i10, i11)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        if (m8300h(1, i17, i10, i11)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        if (m8300h(2, i17, i10, i11)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        return m8300h(3, i17, i10, i11) ? i20 | 1 : i20;
    }

    /* JADX INFO: renamed from: e */
    public final int m8297e(int i10, int i11) {
        int i12 = (m8300h(i10 + (-3), 0, i10, i11) ? 1 : 0) << 1;
        if (m8300h(i10 - 2, 0, i10, i11)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m8300h(i10 - 1, 0, i10, i11)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m8300h(0, i11 - 4, i10, i11)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        if (m8300h(0, i11 - 3, i10, i11)) {
            i15 |= 1;
        }
        int i16 = i15 << 1;
        if (m8300h(0, i11 - 2, i10, i11)) {
            i16 |= 1;
        }
        int i17 = i16 << 1;
        int i18 = i11 - 1;
        if (m8300h(0, i18, i10, i11)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        return m8300h(1, i18, i10, i11) ? i19 | 1 : i19;
    }

    /* JADX INFO: renamed from: f */
    public final int m8298f(int i10, int i11) {
        int i12 = i10 - 1;
        int i13 = (m8300h(i12, 0, i10, i11) ? 1 : 0) << 1;
        int i14 = i11 - 1;
        if (m8300h(i12, i14, i10, i11)) {
            i13 |= 1;
        }
        int i15 = i13 << 1;
        int i16 = i11 - 3;
        if (m8300h(0, i16, i10, i11)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        int i18 = i11 - 2;
        if (m8300h(0, i18, i10, i11)) {
            i17 |= 1;
        }
        int i19 = i17 << 1;
        if (m8300h(0, i14, i10, i11)) {
            i19 |= 1;
        }
        int i20 = i19 << 1;
        if (m8300h(1, i16, i10, i11)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (m8300h(1, i18, i10, i11)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        return m8300h(1, i14, i10, i11) ? i22 | 1 : i22;
    }

    /* JADX INFO: renamed from: g */
    public final int m8299g(int i10, int i11) {
        int i12 = (m8300h(i10 + (-3), 0, i10, i11) ? 1 : 0) << 1;
        if (m8300h(i10 - 2, 0, i10, i11)) {
            i12 |= 1;
        }
        int i13 = i12 << 1;
        if (m8300h(i10 - 1, 0, i10, i11)) {
            i13 |= 1;
        }
        int i14 = i13 << 1;
        if (m8300h(0, i11 - 2, i10, i11)) {
            i14 |= 1;
        }
        int i15 = i14 << 1;
        int i16 = i11 - 1;
        if (m8300h(0, i16, i10, i11)) {
            i15 |= 1;
        }
        int i17 = i15 << 1;
        if (m8300h(1, i16, i10, i11)) {
            i17 |= 1;
        }
        int i18 = i17 << 1;
        if (m8300h(2, i16, i10, i11)) {
            i18 |= 1;
        }
        int i19 = i18 << 1;
        return m8300h(3, i16, i10, i11) ? i19 | 1 : i19;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m8300h(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            i10 += i12;
            i11 += 4 - ((i12 + 4) & 7);
        }
        if (i11 < 0) {
            i11 += i13;
            i10 += 4 - ((i13 + 4) & 7);
        }
        this.f7273b.m95425n(i11, i10);
        return this.f7272a.m95417f(i11, i10);
    }

    /* JADX INFO: renamed from: i */
    public final int m8301i(int i10, int i11, int i12, int i13) {
        int i14 = i10 - 2;
        int i15 = i11 - 2;
        int i16 = (m8300h(i14, i15, i12, i13) ? 1 : 0) << 1;
        int i17 = i11 - 1;
        if (m8300h(i14, i17, i12, i13)) {
            i16 |= 1;
        }
        int i18 = i16 << 1;
        int i19 = i10 - 1;
        if (m8300h(i19, i15, i12, i13)) {
            i18 |= 1;
        }
        int i20 = i18 << 1;
        if (m8300h(i19, i17, i12, i13)) {
            i20 |= 1;
        }
        int i21 = i20 << 1;
        if (m8300h(i19, i11, i12, i13)) {
            i21 |= 1;
        }
        int i22 = i21 << 1;
        if (m8300h(i10, i15, i12, i13)) {
            i22 |= 1;
        }
        int i23 = i22 << 1;
        if (m8300h(i10, i17, i12, i13)) {
            i23 |= 1;
        }
        int i24 = i23 << 1;
        return m8300h(i10, i11, i12, i13) ? i24 | 1 : i24;
    }
}
