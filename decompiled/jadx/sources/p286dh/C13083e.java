package p286dh;

import java.util.Arrays;

/* JADX INFO: renamed from: dh.e */
/* JADX INFO: loaded from: classes4.dex */
public class C13083e {

    /* JADX INFO: renamed from: a */
    public final CharSequence f73734a;

    /* JADX INFO: renamed from: b */
    public final int f73735b;

    /* JADX INFO: renamed from: c */
    public final int f73736c;

    /* JADX INFO: renamed from: d */
    public final byte[] f73737d;

    public C13083e(CharSequence charSequence, int i10, int i11) {
        this.f73734a = charSequence;
        this.f73736c = i10;
        this.f73735b = i11;
        byte[] bArr = new byte[i10 * i11];
        this.f73737d = bArr;
        Arrays.fill(bArr, (byte) -1);
    }

    /* JADX INFO: renamed from: a */
    public final void m70373a(int i10) {
        m70378f(this.f73735b - 1, 0, i10, 1);
        m70378f(this.f73735b - 1, 1, i10, 2);
        m70378f(this.f73735b - 1, 2, i10, 3);
        m70378f(0, this.f73736c - 2, i10, 4);
        m70378f(0, this.f73736c - 1, i10, 5);
        m70378f(1, this.f73736c - 1, i10, 6);
        m70378f(2, this.f73736c - 1, i10, 7);
        m70378f(3, this.f73736c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: b */
    public final void m70374b(int i10) {
        m70378f(this.f73735b - 3, 0, i10, 1);
        m70378f(this.f73735b - 2, 0, i10, 2);
        m70378f(this.f73735b - 1, 0, i10, 3);
        m70378f(0, this.f73736c - 4, i10, 4);
        m70378f(0, this.f73736c - 3, i10, 5);
        m70378f(0, this.f73736c - 2, i10, 6);
        m70378f(0, this.f73736c - 1, i10, 7);
        m70378f(1, this.f73736c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: c */
    public final void m70375c(int i10) {
        m70378f(this.f73735b - 3, 0, i10, 1);
        m70378f(this.f73735b - 2, 0, i10, 2);
        m70378f(this.f73735b - 1, 0, i10, 3);
        m70378f(0, this.f73736c - 2, i10, 4);
        m70378f(0, this.f73736c - 1, i10, 5);
        m70378f(1, this.f73736c - 1, i10, 6);
        m70378f(2, this.f73736c - 1, i10, 7);
        m70378f(3, this.f73736c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: d */
    public final void m70376d(int i10) {
        m70378f(this.f73735b - 1, 0, i10, 1);
        m70378f(this.f73735b - 1, this.f73736c - 1, i10, 2);
        m70378f(0, this.f73736c - 3, i10, 3);
        m70378f(0, this.f73736c - 2, i10, 4);
        m70378f(0, this.f73736c - 1, i10, 5);
        m70378f(1, this.f73736c - 3, i10, 6);
        m70378f(1, this.f73736c - 2, i10, 7);
        m70378f(1, this.f73736c - 1, i10, 8);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m70377e(int i10, int i11) {
        return this.f73737d[(i11 * this.f73736c) + i10] == 1;
    }

    /* JADX INFO: renamed from: f */
    public final void m70378f(int i10, int i11, int i12, int i13) {
        if (i10 < 0) {
            int i14 = this.f73735b;
            i10 += i14;
            i11 += 4 - ((i14 + 4) % 8);
        }
        if (i11 < 0) {
            int i15 = this.f73736c;
            i11 += i15;
            i10 += 4 - ((i15 + 4) % 8);
        }
        m70381i(i11, i10, (this.f73734a.charAt(i12) & (1 << (8 - i13))) != 0);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m70379g(int i10, int i11) {
        return this.f73737d[(i11 * this.f73736c) + i10] < 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m70380h() {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 4;
        while (true) {
            if (i14 == this.f73735b && i12 == 0) {
                m70373a(i13);
                i13++;
            }
            if (i14 == this.f73735b - 2 && i12 == 0 && this.f73736c % 4 != 0) {
                m70374b(i13);
                i13++;
            }
            if (i14 == this.f73735b - 2 && i12 == 0 && this.f73736c % 8 == 4) {
                m70375c(i13);
                i13++;
            }
            if (i14 == this.f73735b + 4 && i12 == 2 && this.f73736c % 8 == 0) {
                m70376d(i13);
                i13++;
            }
            while (true) {
                if (i14 < this.f73735b && i12 >= 0 && m70379g(i12, i14)) {
                    m70382j(i14, i12, i13);
                    i13++;
                }
                int i15 = i14 - 2;
                int i16 = i12 + 2;
                if (i15 < 0 || i16 >= this.f73736c) {
                    break;
                }
                i14 = i15;
                i12 = i16;
            }
            int i17 = i14 - 1;
            int i18 = i12 + 5;
            while (true) {
                if (i17 >= 0 && i18 < this.f73736c && m70379g(i18, i17)) {
                    m70382j(i17, i18, i13);
                    i13++;
                }
                int i19 = i17 + 2;
                int i20 = i18 - 2;
                i10 = this.f73735b;
                if (i19 >= i10 || i20 < 0) {
                    break;
                }
                i17 = i19;
                i18 = i20;
            }
            i14 = i17 + 5;
            i12 = i18 - 1;
            if (i14 >= i10 && i12 >= (i11 = this.f73736c)) {
                break;
            }
        }
        if (m70379g(i11 - 1, i10 - 1)) {
            m70381i(this.f73736c - 1, this.f73735b - 1, true);
            m70381i(this.f73736c - 2, this.f73735b - 2, true);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m70381i(int i10, int i11, boolean z10) {
        this.f73737d[(i11 * this.f73736c) + i10] = z10 ? (byte) 1 : (byte) 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m70382j(int i10, int i11, int i12) {
        int i13 = i10 - 2;
        int i14 = i11 - 2;
        m70378f(i13, i14, i12, 1);
        int i15 = i11 - 1;
        m70378f(i13, i15, i12, 2);
        int i16 = i10 - 1;
        m70378f(i16, i14, i12, 3);
        m70378f(i16, i15, i12, 4);
        m70378f(i16, i11, i12, 5);
        m70378f(i10, i14, i12, 6);
        m70378f(i10, i15, i12, 7);
        m70378f(i10, i11, i12, 8);
    }
}
