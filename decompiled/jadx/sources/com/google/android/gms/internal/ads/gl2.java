package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class gl2 {

    /* JADX INFO: renamed from: a */
    public byte[] f48403a;

    /* JADX INFO: renamed from: b */
    public int f48404b;

    /* JADX INFO: renamed from: c */
    public int f48405c;

    /* JADX INFO: renamed from: d */
    public int f48406d;

    public gl2(byte[] bArr, int i10) {
        this.f48403a = bArr;
        this.f48406d = i10;
    }

    /* JADX INFO: renamed from: a */
    public final void m49757a(rq2 rq2Var) {
        m49758b(rq2Var.m55239H(), rq2Var.m55235D());
        m49762f(rq2Var.m55237F() * 8);
    }

    /* JADX INFO: renamed from: b */
    public final void m49758b(byte[] bArr, int i10) {
        this.f48403a = bArr;
        this.f48404b = 0;
        this.f48405c = 0;
        this.f48406d = i10;
    }

    /* JADX INFO: renamed from: c */
    public final int m49759c() {
        return ((this.f48406d - this.f48404b) * 8) - this.f48405c;
    }

    /* JADX INFO: renamed from: d */
    public final int m49760d() {
        return (this.f48404b * 8) + this.f48405c;
    }

    /* JADX INFO: renamed from: e */
    public final int m49761e() {
        g64.m49637h(this.f48405c == 0);
        return this.f48404b;
    }

    /* JADX INFO: renamed from: f */
    public final void m49762f(int i10) {
        int i11 = i10 / 8;
        this.f48404b = i11;
        this.f48405c = i10 - (i11 * 8);
        m49773q();
    }

    /* JADX INFO: renamed from: g */
    public final void m49763g() {
        int i10 = this.f48405c + 1;
        this.f48405c = i10;
        if (i10 == 8) {
            this.f48405c = 0;
            this.f48404b++;
        }
        m49773q();
    }

    /* JADX INFO: renamed from: h */
    public final void m49764h(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f48404b + i11;
        this.f48404b = i12;
        int i13 = this.f48405c + (i10 - (i11 * 8));
        this.f48405c = i13;
        if (i13 > 7) {
            this.f48404b = i12 + 1;
            this.f48405c = i13 - 8;
        }
        m49773q();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m49765i() {
        int i10 = this.f48403a[this.f48404b] & (128 >> this.f48405c);
        m49763g();
        return i10 != 0;
    }

    /* JADX INFO: renamed from: j */
    public final int m49766j(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f48405c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f48405c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f48405c = i13;
            byte[] bArr = this.f48403a;
            int i14 = this.f48404b;
            this.f48404b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f48403a;
        int i15 = this.f48404b;
        int i16 = i12 | ((bArr2[i15] & 255) >> (8 - i11));
        int i17 = 32 - i10;
        if (i11 == 8) {
            this.f48405c = 0;
            this.f48404b = i15 + 1;
        }
        int i18 = ((-1) >>> i17) & i16;
        m49773q();
        return i18;
    }

    /* JADX INFO: renamed from: k */
    public final long m49767k(int i10) {
        if (i10 <= 32) {
            int iM49766j = m49766j(i10);
            String str = m93.f52494a;
            return 4294967295L & ((long) iM49766j);
        }
        int iM49766j2 = m49766j(i10 - 32);
        int iM49766j3 = m49766j(32);
        String str2 = m93.f52494a;
        return (4294967295L & ((long) iM49766j3)) | ((((long) iM49766j2) & 4294967295L) << 32);
    }

    /* JADX INFO: renamed from: l */
    public final void m49768l(byte[] bArr, int i10, int i11) {
        int i12;
        int i13 = 0;
        while (true) {
            i12 = i11 >> 3;
            if (i13 >= i12) {
                break;
            }
            byte[] bArr2 = this.f48403a;
            int i14 = this.f48404b;
            int i15 = i14 + 1;
            this.f48404b = i15;
            byte b10 = bArr2[i14];
            int i16 = this.f48405c;
            byte b11 = (byte) (b10 << i16);
            bArr[i13] = b11;
            bArr[i13] = (byte) (((bArr2[i15] & 255) >> (8 - i16)) | b11);
            i13++;
        }
        int i17 = i11 & 7;
        if (i17 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i12] & (255 >> i17));
        bArr[i12] = b12;
        int i18 = this.f48405c;
        if (i18 + i17 > 8) {
            byte[] bArr3 = this.f48403a;
            int i19 = this.f48404b;
            this.f48404b = i19 + 1;
            b12 = (byte) (b12 | ((bArr3[i19] & 255) << i18));
            bArr[i12] = b12;
            i18 -= 8;
        }
        int i20 = i18 + i17;
        this.f48405c = i20;
        byte[] bArr4 = this.f48403a;
        int i21 = this.f48404b;
        bArr[i12] = (byte) (((byte) (((255 & bArr4[i21]) >> (8 - i20)) << (8 - i17))) | b12);
        if (i20 == 8) {
            this.f48405c = 0;
            this.f48404b = i21 + 1;
        }
        m49773q();
    }

    /* JADX INFO: renamed from: m */
    public final void m49769m() {
        if (this.f48405c == 0) {
            return;
        }
        this.f48405c = 0;
        this.f48404b++;
        m49773q();
    }

    /* JADX INFO: renamed from: n */
    public final void m49770n(byte[] bArr, int i10, int i11) {
        g64.m49637h(this.f48405c == 0);
        System.arraycopy(this.f48403a, this.f48404b, bArr, 0, i11);
        this.f48404b += i11;
        m49773q();
    }

    /* JADX INFO: renamed from: o */
    public final void m49771o(int i10) {
        g64.m49637h(this.f48405c == 0);
        this.f48404b += i10;
        m49773q();
    }

    /* JADX INFO: renamed from: p */
    public final void m49772p(int i10, int i11) {
        int iMin = Math.min(8 - this.f48405c, 14);
        int i12 = this.f48405c;
        int i13 = (8 - i12) - iMin;
        byte[] bArr = this.f48403a;
        int i14 = this.f48404b;
        byte b10 = (byte) (((65280 >> i12) | ((1 << i13) - 1)) & bArr[i14]);
        bArr[i14] = b10;
        int i15 = 14 - iMin;
        int i16 = i10 & 16383;
        bArr[i14] = (byte) (b10 | ((i16 >>> i15) << i13));
        int i17 = i14 + 1;
        while (true) {
            byte[] bArr2 = this.f48403a;
            if (i15 <= 8) {
                int i18 = 8 - i15;
                byte b11 = (byte) (bArr2[i17] & ((1 << i18) - 1));
                bArr2[i17] = b11;
                bArr2[i17] = (byte) (((i16 & ((1 << i15) - 1)) << i18) | b11);
                m49764h(14);
                m49773q();
                return;
            }
            i15 -= 8;
            bArr2[i17] = (byte) (i16 >>> i15);
            i17++;
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m49773q() {
        int i10;
        int i11 = this.f48404b;
        boolean z10 = false;
        if (i11 >= 0 && (i11 < (i10 = this.f48406d) || (i11 == i10 && this.f48405c == 0))) {
            z10 = true;
        }
        g64.m49637h(z10);
    }

    public gl2() {
        this.f48403a = m93.f52495b;
    }
}
