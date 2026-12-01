package p456ld;

/* JADX INFO: renamed from: ld.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15683c0 {

    /* JADX INFO: renamed from: a */
    public byte[] f83774a;

    /* JADX INFO: renamed from: b */
    public int f83775b;

    /* JADX INFO: renamed from: c */
    public int f83776c;

    /* JADX INFO: renamed from: d */
    public int f83777d;

    public C15683c0(byte[] bArr, int i10, int i11) {
        m80476i(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m80468a() {
        int i10;
        int i11 = this.f83776c;
        C15678a.m80394f(i11 >= 0 && (i11 < (i10 = this.f83775b) || (i11 == i10 && this.f83777d == 0)));
    }

    /* JADX INFO: renamed from: b */
    public boolean m80469b(int i10) {
        int i11 = this.f83776c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        int i14 = (this.f83777d + i10) - (i12 * 8);
        if (i14 > 7) {
            i13++;
            i14 -= 8;
        }
        while (true) {
            i11++;
            if (i11 > i13 || i13 >= this.f83775b) {
                break;
            }
            if (m80477j(i11)) {
                i13++;
                i11 += 2;
            }
        }
        int i15 = this.f83775b;
        if (i13 >= i15) {
            return i13 == i15 && i14 == 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m80470c() {
        int i10 = this.f83776c;
        int i11 = this.f83777d;
        int i12 = 0;
        while (this.f83776c < this.f83775b && !m80471d()) {
            i12++;
        }
        boolean z10 = this.f83776c == this.f83775b;
        this.f83776c = i10;
        this.f83777d = i11;
        return !z10 && m80469b((i12 * 2) + 1);
    }

    /* JADX INFO: renamed from: d */
    public boolean m80471d() {
        boolean z10 = (this.f83774a[this.f83776c] & (128 >> this.f83777d)) != 0;
        m80478k();
        return z10;
    }

    /* JADX INFO: renamed from: e */
    public int m80472e(int i10) {
        int i11;
        this.f83777d += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f83777d;
            int i13 = 2;
            if (i11 <= 8) {
                break;
            }
            int i14 = i11 - 8;
            this.f83777d = i14;
            byte[] bArr = this.f83774a;
            int i15 = this.f83776c;
            i12 |= (bArr[i15] & 255) << i14;
            if (!m80477j(i15 + 1)) {
                i13 = 1;
            }
            this.f83776c = i15 + i13;
        }
        byte[] bArr2 = this.f83774a;
        int i16 = this.f83776c;
        int i17 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i16] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f83777d = 0;
            this.f83776c = i16 + (m80477j(i16 + 1) ? 2 : 1);
        }
        m80468a();
        return i17;
    }

    /* JADX INFO: renamed from: f */
    public final int m80473f() {
        int i10 = 0;
        while (!m80471d()) {
            i10++;
        }
        return ((1 << i10) - 1) + (i10 > 0 ? m80472e(i10) : 0);
    }

    /* JADX INFO: renamed from: g */
    public int m80474g() {
        int iM80473f = m80473f();
        return (iM80473f % 2 == 0 ? -1 : 1) * ((iM80473f + 1) / 2);
    }

    /* JADX INFO: renamed from: h */
    public int m80475h() {
        return m80473f();
    }

    /* JADX INFO: renamed from: i */
    public void m80476i(byte[] bArr, int i10, int i11) {
        this.f83774a = bArr;
        this.f83776c = i10;
        this.f83775b = i11;
        this.f83777d = 0;
        m80468a();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m80477j(int i10) {
        if (2 > i10 || i10 >= this.f83775b) {
            return false;
        }
        byte[] bArr = this.f83774a;
        return bArr[i10] == 3 && bArr[i10 + (-2)] == 0 && bArr[i10 - 1] == 0;
    }

    /* JADX INFO: renamed from: k */
    public void m80478k() {
        int i10 = this.f83777d + 1;
        this.f83777d = i10;
        if (i10 == 8) {
            this.f83777d = 0;
            int i11 = this.f83776c;
            this.f83776c = i11 + (m80477j(i11 + 1) ? 2 : 1);
        }
        m80468a();
    }

    /* JADX INFO: renamed from: l */
    public void m80479l(int i10) {
        int i11 = this.f83776c;
        int i12 = i10 / 8;
        int i13 = i11 + i12;
        this.f83776c = i13;
        int i14 = this.f83777d + (i10 - (i12 * 8));
        this.f83777d = i14;
        if (i14 > 7) {
            this.f83776c = i13 + 1;
            this.f83777d = i14 - 8;
        }
        while (true) {
            i11++;
            if (i11 > this.f83776c) {
                m80468a();
                return;
            } else if (m80477j(i11)) {
                this.f83776c++;
                i11 += 2;
            }
        }
    }
}
