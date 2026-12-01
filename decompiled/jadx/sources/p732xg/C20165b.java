package p732xg;

import java.util.Arrays;
import p490n6.C16412h0;

/* JADX INFO: renamed from: xg.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C20165b implements Cloneable {

    /* JADX INFO: renamed from: a */
    public final int f99802a;

    /* JADX INFO: renamed from: b */
    public final int f99803b;

    /* JADX INFO: renamed from: c */
    public final int f99804c;

    /* JADX INFO: renamed from: d */
    public final int[] f99805d;

    public C20165b(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            C16412h0.m82600a("Both dimensions must be greater than 0");
            throw null;
        }
        this.f99802a = i10;
        this.f99803b = i11;
        int i12 = (i10 + 31) / 32;
        this.f99804c = i12;
        this.f99805d = new int[i12 * i11];
    }

    /* JADX INFO: renamed from: a */
    public final String m95413a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f99803b * (this.f99802a + 1));
        for (int i10 = 0; i10 < this.f99803b; i10++) {
            for (int i11 = 0; i11 < this.f99802a; i11++) {
                sb2.append(m95417f(i11, i10) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public void m95414b() {
        int length = this.f99805d.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f99805d[i10] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C20165b clone() {
        return new C20165b(this.f99802a, this.f99803b, this.f99804c, (int[]) this.f99805d.clone());
    }

    /* JADX INFO: renamed from: d */
    public void m95416d(int i10, int i11) {
        int i12 = (i11 * this.f99804c) + (i10 / 32);
        int[] iArr = this.f99805d;
        iArr[i12] = (1 << (i10 & 31)) ^ iArr[i12];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20165b)) {
            return false;
        }
        C20165b c20165b = (C20165b) obj;
        return this.f99802a == c20165b.f99802a && this.f99803b == c20165b.f99803b && this.f99804c == c20165b.f99804c && Arrays.equals(this.f99805d, c20165b.f99805d);
    }

    /* JADX INFO: renamed from: f */
    public boolean m95417f(int i10, int i11) {
        return ((this.f99805d[(i11 * this.f99804c) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    /* JADX INFO: renamed from: g */
    public int[] m95418g() {
        int length = this.f99805d.length - 1;
        while (length >= 0 && this.f99805d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i10 = this.f99804c;
        int i11 = length / i10;
        int i12 = (length % i10) << 5;
        int i13 = 31;
        while ((this.f99805d[length] >>> i13) == 0) {
            i13--;
        }
        return new int[]{i12 + i13, i11};
    }

    /* JADX INFO: renamed from: h */
    public int[] m95419h() {
        int i10 = this.f99802a;
        int i11 = this.f99803b;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < this.f99803b; i14++) {
            int i15 = 0;
            while (true) {
                int i16 = this.f99804c;
                if (i15 < i16) {
                    int i17 = this.f99805d[(i16 * i14) + i15];
                    if (i17 != 0) {
                        if (i14 < i11) {
                            i11 = i14;
                        }
                        if (i14 > i13) {
                            i13 = i14;
                        }
                        int i18 = i15 << 5;
                        if (i18 < i10) {
                            int i19 = 0;
                            while ((i17 << (31 - i19)) == 0) {
                                i19++;
                            }
                            int i20 = i19 + i18;
                            if (i20 < i10) {
                                i10 = i20;
                            }
                        }
                        if (i18 + 31 > i12) {
                            int i21 = 31;
                            while ((i17 >>> i21) == 0) {
                                i21--;
                            }
                            int i22 = i18 + i21;
                            if (i22 > i12) {
                                i12 = i22;
                            }
                        }
                    }
                    i15++;
                }
            }
        }
        if (i12 < i10 || i13 < i11) {
            return null;
        }
        return new int[]{i10, i11, (i12 - i10) + 1, (i13 - i11) + 1};
    }

    public int hashCode() {
        int i10 = this.f99802a;
        return (((((((i10 * 31) + i10) * 31) + this.f99803b) * 31) + this.f99804c) * 31) + Arrays.hashCode(this.f99805d);
    }

    /* JADX INFO: renamed from: i */
    public int m95420i() {
        return this.f99803b;
    }

    /* JADX INFO: renamed from: j */
    public C20164a m95421j(int i10, C20164a c20164a) {
        if (c20164a == null || c20164a.m95405l() < this.f99802a) {
            c20164a = new C20164a(this.f99802a);
        } else {
            c20164a.m95398d();
        }
        int i11 = i10 * this.f99804c;
        for (int i12 = 0; i12 < this.f99804c; i12++) {
            c20164a.m95410r(i12 << 5, this.f99805d[i11 + i12]);
        }
        return c20164a;
    }

    /* JADX INFO: renamed from: k */
    public int[] m95422k() {
        int[] iArr;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            iArr = this.f99805d;
            if (i11 >= iArr.length || iArr[i11] != 0) {
                break;
            }
            i11++;
        }
        if (i11 == iArr.length) {
            return null;
        }
        int i12 = this.f99804c;
        int i13 = i11 / i12;
        int i14 = (i11 % i12) << 5;
        while ((iArr[i11] << (31 - i10)) == 0) {
            i10++;
        }
        return new int[]{i14 + i10, i13};
    }

    /* JADX INFO: renamed from: l */
    public int m95423l() {
        return this.f99802a;
    }

    /* JADX INFO: renamed from: m */
    public void m95424m() {
        C20164a c20164a = new C20164a(this.f99802a);
        C20164a c20164a2 = new C20164a(this.f99802a);
        int i10 = (this.f99803b + 1) / 2;
        for (int i11 = 0; i11 < i10; i11++) {
            c20164a = m95421j(i11, c20164a);
            int i12 = (this.f99803b - 1) - i11;
            c20164a2 = m95421j(i12, c20164a2);
            c20164a.m95408p();
            c20164a2.m95408p();
            m95427p(i11, c20164a2);
            m95427p(i12, c20164a);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m95425n(int i10, int i11) {
        int i12 = (i11 * this.f99804c) + (i10 / 32);
        int[] iArr = this.f99805d;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    /* JADX INFO: renamed from: o */
    public void m95426o(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            C16412h0.m82600a("Left and top must be nonnegative");
            return;
        }
        if (i13 <= 0 || i12 <= 0) {
            C16412h0.m82600a("Height and width must be at least 1");
            return;
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.f99803b || i14 > this.f99802a) {
            C16412h0.m82600a("The region must fit inside the matrix");
            return;
        }
        while (i11 < i15) {
            int i16 = this.f99804c * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int[] iArr = this.f99805d;
                int i18 = (i17 / 32) + i16;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: p */
    public void m95427p(int i10, C20164a c20164a) {
        int[] iArrM95402i = c20164a.m95402i();
        int[] iArr = this.f99805d;
        int i11 = this.f99804c;
        System.arraycopy(iArrM95402i, 0, iArr, i10 * i11, i11);
    }

    /* JADX INFO: renamed from: q */
    public String m95428q(String str, String str2) {
        return m95413a(str, str2, "\n");
    }

    public String toString() {
        return m95428q("X ", "  ");
    }

    public C20165b(int i10) {
        this(i10, i10);
    }

    public C20165b(int i10, int i11, int i12, int[] iArr) {
        this.f99802a = i10;
        this.f99803b = i11;
        this.f99804c = i12;
        this.f99805d = iArr;
    }
}
