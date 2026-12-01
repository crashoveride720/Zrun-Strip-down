package p456ld;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: ld.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15679a0 {

    /* JADX INFO: renamed from: a */
    public byte[] f83766a;

    /* JADX INFO: renamed from: b */
    public int f83767b;

    /* JADX INFO: renamed from: c */
    public int f83768c;

    /* JADX INFO: renamed from: d */
    public int f83769d;

    public C15679a0() {
        this.f83766a = C15703m0.f83827f;
    }

    /* JADX INFO: renamed from: a */
    public final void m80398a() {
        int i10;
        int i11 = this.f83767b;
        C15678a.m80394f(i11 >= 0 && (i11 < (i10 = this.f83769d) || (i11 == i10 && this.f83768c == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m80399b() {
        return ((this.f83769d - this.f83767b) * 8) - this.f83768c;
    }

    /* JADX INFO: renamed from: c */
    public void m80400c() {
        if (this.f83768c == 0) {
            return;
        }
        this.f83768c = 0;
        this.f83767b++;
        m80398a();
    }

    /* JADX INFO: renamed from: d */
    public int m80401d() {
        C15678a.m80394f(this.f83768c == 0);
        return this.f83767b;
    }

    /* JADX INFO: renamed from: e */
    public int m80402e() {
        return (this.f83767b * 8) + this.f83768c;
    }

    /* JADX INFO: renamed from: f */
    public void m80403f(int i10, int i11) {
        if (i11 < 32) {
            i10 &= (1 << i11) - 1;
        }
        int iMin = Math.min(8 - this.f83768c, i11);
        int i12 = this.f83768c;
        int i13 = (8 - i12) - iMin;
        byte[] bArr = this.f83766a;
        int i14 = this.f83767b;
        byte b10 = (byte) (((65280 >> i12) | ((1 << i13) - 1)) & bArr[i14]);
        bArr[i14] = b10;
        int i15 = i11 - iMin;
        bArr[i14] = (byte) (b10 | ((i10 >>> i15) << i13));
        int i16 = i14 + 1;
        while (true) {
            byte[] bArr2 = this.f83766a;
            if (i15 <= 8) {
                int i17 = 8 - i15;
                byte b11 = (byte) (bArr2[i16] & ((1 << i17) - 1));
                bArr2[i16] = b11;
                bArr2[i16] = (byte) (((i10 & ((1 << i15) - 1)) << i17) | b11);
                m80415r(i11);
                m80398a();
                return;
            }
            bArr2[i16] = (byte) (i10 >>> (i15 - 8));
            i15 -= 8;
            i16++;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m80404g() {
        boolean z10 = (this.f83766a[this.f83767b] & (128 >> this.f83768c)) != 0;
        m80414q();
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public int m80405h(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f83768c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f83768c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f83768c = i13;
            byte[] bArr = this.f83766a;
            int i14 = this.f83767b;
            this.f83767b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f83766a;
        int i15 = this.f83767b;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f83768c = 0;
            this.f83767b = i15 + 1;
        }
        m80398a();
        return i16;
    }

    /* JADX INFO: renamed from: i */
    public void m80406i(byte[] bArr, int i10, int i11) {
        int i12 = (i11 >> 3) + i10;
        while (i10 < i12) {
            byte[] bArr2 = this.f83766a;
            int i13 = this.f83767b;
            int i14 = i13 + 1;
            this.f83767b = i14;
            byte b10 = bArr2[i13];
            int i15 = this.f83768c;
            byte b11 = (byte) (b10 << i15);
            bArr[i10] = b11;
            bArr[i10] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b11);
            i10++;
        }
        int i16 = i11 & 7;
        if (i16 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i12] & (255 >> i16));
        bArr[i12] = b12;
        int i17 = this.f83768c;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f83766a;
            int i18 = this.f83767b;
            this.f83767b = i18 + 1;
            bArr[i12] = (byte) (b12 | ((bArr3[i18] & 255) << i17));
            this.f83768c = i17 - 8;
        }
        int i19 = this.f83768c + i16;
        this.f83768c = i19;
        byte[] bArr4 = this.f83766a;
        int i20 = this.f83767b;
        bArr[i12] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i12]);
        if (i19 == 8) {
            this.f83768c = 0;
            this.f83767b = i20 + 1;
        }
        m80398a();
    }

    /* JADX INFO: renamed from: j */
    public long m80407j(int i10) {
        return i10 <= 32 ? C15703m0.m80598L0(m80405h(i10)) : C15703m0.m80596K0(m80405h(i10 - 32), m80405h(32));
    }

    /* JADX INFO: renamed from: k */
    public void m80408k(byte[] bArr, int i10, int i11) {
        C15678a.m80394f(this.f83768c == 0);
        System.arraycopy(this.f83766a, this.f83767b, bArr, i10, i11);
        this.f83767b += i11;
        m80398a();
    }

    /* JADX INFO: renamed from: l */
    public String m80409l(int i10, Charset charset) {
        byte[] bArr = new byte[i10];
        m80408k(bArr, 0, i10);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: m */
    public void m80410m(C15681b0 c15681b0) {
        m80412o(c15681b0.m80439d(), c15681b0.m80441f());
        m80413p(c15681b0.m80440e() * 8);
    }

    /* JADX INFO: renamed from: n */
    public void m80411n(byte[] bArr) {
        m80412o(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: o */
    public void m80412o(byte[] bArr, int i10) {
        this.f83766a = bArr;
        this.f83767b = 0;
        this.f83768c = 0;
        this.f83769d = i10;
    }

    /* JADX INFO: renamed from: p */
    public void m80413p(int i10) {
        int i11 = i10 / 8;
        this.f83767b = i11;
        this.f83768c = i10 - (i11 * 8);
        m80398a();
    }

    /* JADX INFO: renamed from: q */
    public void m80414q() {
        int i10 = this.f83768c + 1;
        this.f83768c = i10;
        if (i10 == 8) {
            this.f83768c = 0;
            this.f83767b++;
        }
        m80398a();
    }

    /* JADX INFO: renamed from: r */
    public void m80415r(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f83767b + i11;
        this.f83767b = i12;
        int i13 = this.f83768c + (i10 - (i11 * 8));
        this.f83768c = i13;
        if (i13 > 7) {
            this.f83767b = i12 + 1;
            this.f83768c = i13 - 8;
        }
        m80398a();
    }

    /* JADX INFO: renamed from: s */
    public void m80416s(int i10) {
        C15678a.m80394f(this.f83768c == 0);
        this.f83767b += i10;
        m80398a();
    }

    public C15679a0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C15679a0(byte[] bArr, int i10) {
        this.f83766a = bArr;
        this.f83769d = i10;
    }
}
