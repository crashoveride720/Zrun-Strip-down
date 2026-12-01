package p732xg;

import p490n6.C16412h0;

/* JADX INFO: renamed from: xg.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C20166c {

    /* JADX INFO: renamed from: a */
    public final byte[] f99806a;

    /* JADX INFO: renamed from: b */
    public int f99807b;

    /* JADX INFO: renamed from: c */
    public int f99808c;

    public C20166c(byte[] bArr) {
        this.f99806a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public int m95429a() {
        return ((this.f99806a.length - this.f99807b) * 8) - this.f99808c;
    }

    /* JADX INFO: renamed from: b */
    public int m95430b() {
        return this.f99808c;
    }

    /* JADX INFO: renamed from: c */
    public int m95431c() {
        return this.f99807b;
    }

    /* JADX INFO: renamed from: d */
    public int m95432d(int i10) {
        if (i10 <= 0 || i10 > 32 || i10 > m95429a()) {
            C16412h0.m82600a(String.valueOf(i10));
            return 0;
        }
        int i11 = this.f99808c;
        int i12 = 0;
        if (i11 > 0) {
            int i13 = 8 - i11;
            int iMin = Math.min(i10, i13);
            int i14 = i13 - iMin;
            byte[] bArr = this.f99806a;
            int i15 = this.f99807b;
            int i16 = (((255 >> (8 - iMin)) << i14) & bArr[i15]) >> i14;
            i10 -= iMin;
            int i17 = this.f99808c + iMin;
            this.f99808c = i17;
            if (i17 == 8) {
                this.f99808c = 0;
                this.f99807b = i15 + 1;
            }
            i12 = i16;
        }
        if (i10 > 0) {
            while (i10 >= 8) {
                int i18 = i12 << 8;
                byte[] bArr2 = this.f99806a;
                int i19 = this.f99807b;
                i12 = (bArr2[i19] & 255) | i18;
                this.f99807b = i19 + 1;
                i10 -= 8;
            }
            if (i10 > 0) {
                int i20 = 8 - i10;
                int i21 = ((((255 >> i20) << i20) & this.f99806a[this.f99807b]) >> i20) | (i12 << i10);
                this.f99808c += i10;
                return i21;
            }
        }
        return i12;
    }
}
