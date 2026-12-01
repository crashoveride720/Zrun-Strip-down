package p631t2;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: t2.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C18613h0 {

    /* JADX INFO: renamed from: a */
    public byte[] f94447a;

    /* JADX INFO: renamed from: b */
    public int f94448b;

    /* JADX INFO: renamed from: c */
    public int f94449c;

    /* JADX INFO: renamed from: d */
    public int f94450d;

    public C18613h0() {
        this.f94447a = C18643w0.f94552f;
    }

    /* JADX INFO: renamed from: a */
    public final void m90058a() {
        int i10;
        int i11 = this.f94448b;
        C18598a.m90018g(i11 >= 0 && (i11 < (i10 = this.f94450d) || (i11 == i10 && this.f94449c == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m90059b() {
        return ((this.f94450d - this.f94448b) * 8) - this.f94449c;
    }

    /* JADX INFO: renamed from: c */
    public void m90060c() {
        if (this.f94449c == 0) {
            return;
        }
        this.f94449c = 0;
        this.f94448b++;
        m90058a();
    }

    /* JADX INFO: renamed from: d */
    public int m90061d() {
        C18598a.m90018g(this.f94449c == 0);
        return this.f94448b;
    }

    /* JADX INFO: renamed from: e */
    public int m90062e() {
        return (this.f94448b * 8) + this.f94449c;
    }

    /* JADX INFO: renamed from: f */
    public void m90063f(int i10, int i11) {
        if (i11 < 32) {
            i10 &= (1 << i11) - 1;
        }
        int iMin = Math.min(8 - this.f94449c, i11);
        int i12 = this.f94449c;
        int i13 = (8 - i12) - iMin;
        byte[] bArr = this.f94447a;
        int i14 = this.f94448b;
        byte b10 = (byte) (((65280 >> i12) | ((1 << i13) - 1)) & bArr[i14]);
        bArr[i14] = b10;
        int i15 = i11 - iMin;
        bArr[i14] = (byte) (b10 | ((i10 >>> i15) << i13));
        int i16 = i14 + 1;
        while (true) {
            byte[] bArr2 = this.f94447a;
            if (i15 <= 8) {
                int i17 = 8 - i15;
                byte b11 = (byte) (bArr2[i16] & ((1 << i17) - 1));
                bArr2[i16] = b11;
                bArr2[i16] = (byte) (((i10 & ((1 << i15) - 1)) << i17) | b11);
                m90075r(i11);
                m90058a();
                return;
            }
            bArr2[i16] = (byte) (i10 >>> (i15 - 8));
            i15 -= 8;
            i16++;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m90064g() {
        boolean z10 = (this.f94447a[this.f94448b] & (128 >> this.f94449c)) != 0;
        m90074q();
        return z10;
    }

    /* JADX INFO: renamed from: h */
    public int m90065h(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f94449c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f94449c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f94449c = i13;
            byte[] bArr = this.f94447a;
            int i14 = this.f94448b;
            this.f94448b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f94447a;
        int i15 = this.f94448b;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f94449c = 0;
            this.f94448b = i15 + 1;
        }
        m90058a();
        return i16;
    }

    /* JADX INFO: renamed from: i */
    public void m90066i(byte[] bArr, int i10, int i11) {
        int i12 = (i11 >> 3) + i10;
        while (i10 < i12) {
            byte[] bArr2 = this.f94447a;
            int i13 = this.f94448b;
            int i14 = i13 + 1;
            this.f94448b = i14;
            byte b10 = bArr2[i13];
            int i15 = this.f94449c;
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
        int i17 = this.f94449c;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f94447a;
            int i18 = this.f94448b;
            this.f94448b = i18 + 1;
            bArr[i12] = (byte) (b12 | ((bArr3[i18] & 255) << i17));
            this.f94449c = i17 - 8;
        }
        int i19 = this.f94449c + i16;
        this.f94449c = i19;
        byte[] bArr4 = this.f94447a;
        int i20 = this.f94448b;
        bArr[i12] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i12]);
        if (i19 == 8) {
            this.f94449c = 0;
            this.f94448b = i20 + 1;
        }
        m90058a();
    }

    /* JADX INFO: renamed from: j */
    public long m90067j(int i10) {
        return i10 <= 32 ? C18643w0.m90422g1(m90065h(i10)) : C18643w0.m90419f1(m90065h(i10 - 32), m90065h(32));
    }

    /* JADX INFO: renamed from: k */
    public void m90068k(byte[] bArr, int i10, int i11) {
        C18598a.m90018g(this.f94449c == 0);
        System.arraycopy(this.f94447a, this.f94448b, bArr, i10, i11);
        this.f94448b += i11;
        m90058a();
    }

    /* JADX INFO: renamed from: l */
    public String m90069l(int i10, Charset charset) {
        byte[] bArr = new byte[i10];
        m90068k(bArr, 0, i10);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: m */
    public void m90070m(C18615i0 c18615i0) {
        m90072o(c18615i0.m90119f(), c18615i0.m90121j());
        m90073p(c18615i0.m90120g() * 8);
    }

    /* JADX INFO: renamed from: n */
    public void m90071n(byte[] bArr) {
        m90072o(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: o */
    public void m90072o(byte[] bArr, int i10) {
        this.f94447a = bArr;
        this.f94448b = 0;
        this.f94449c = 0;
        this.f94450d = i10;
    }

    /* JADX INFO: renamed from: p */
    public void m90073p(int i10) {
        int i11 = i10 / 8;
        this.f94448b = i11;
        this.f94449c = i10 - (i11 * 8);
        m90058a();
    }

    /* JADX INFO: renamed from: q */
    public void m90074q() {
        int i10 = this.f94449c + 1;
        this.f94449c = i10;
        if (i10 == 8) {
            this.f94449c = 0;
            this.f94448b++;
        }
        m90058a();
    }

    /* JADX INFO: renamed from: r */
    public void m90075r(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f94448b + i11;
        this.f94448b = i12;
        int i13 = this.f94449c + (i10 - (i11 * 8));
        this.f94449c = i13;
        if (i13 > 7) {
            this.f94448b = i12 + 1;
            this.f94449c = i13 - 8;
        }
        m90058a();
    }

    /* JADX INFO: renamed from: s */
    public void m90076s(int i10) {
        C18598a.m90018g(this.f94449c == 0);
        this.f94448b += i10;
        m90058a();
    }

    public C18613h0(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public C18613h0(byte[] bArr, int i10) {
        this.f94447a = bArr;
        this.f94450d = i10;
    }
}
