package p287di;

import android.graphics.Rect;

/* JADX INFO: renamed from: di.q */
/* JADX INFO: loaded from: classes4.dex */
public class C13109q {

    /* JADX INFO: renamed from: a */
    public byte[] f73796a;

    /* JADX INFO: renamed from: b */
    public int f73797b;

    /* JADX INFO: renamed from: c */
    public int f73798c;

    public C13109q(byte[] bArr, int i10, int i11) {
        this.f73796a = bArr;
        this.f73797b = i10;
        this.f73798c = i11;
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m70460e(byte[] bArr, int i10, int i11) {
        int i12 = i10 * i11;
        byte[] bArr2 = new byte[i12];
        int i13 = i12 - 1;
        for (int i14 = 0; i14 < i12; i14++) {
            bArr2[i13] = bArr[i14];
            i13--;
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m70461f(byte[] bArr, int i10, int i11) {
        int i12 = i10 * i11;
        byte[] bArr2 = new byte[i12];
        int i13 = i12 - 1;
        for (int i14 = 0; i14 < i10; i14++) {
            for (int i15 = i11 - 1; i15 >= 0; i15--) {
                bArr2[i13] = bArr[(i15 * i10) + i14];
                i13--;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: g */
    public static byte[] m70462g(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i10 * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            for (int i14 = i11 - 1; i14 >= 0; i14--) {
                bArr2[i12] = bArr[(i14 * i10) + i13];
                i12++;
            }
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public C13109q m70463a(Rect rect, int i10) {
        int iWidth = rect.width() / i10;
        int iHeight = rect.height() / i10;
        int i11 = rect.top;
        byte[] bArr = new byte[iWidth * iHeight];
        int i12 = this.f73797b;
        if (i10 == 1) {
            int i13 = (i11 * i12) + rect.left;
            for (int i14 = 0; i14 < iHeight; i14++) {
                System.arraycopy(this.f73796a, i13, bArr, i14 * iWidth, iWidth);
                i13 += this.f73797b;
            }
        } else {
            int i15 = (i11 * i12) + rect.left;
            for (int i16 = 0; i16 < iHeight; i16++) {
                int i17 = i16 * iWidth;
                int i18 = i15;
                for (int i19 = 0; i19 < iWidth; i19++) {
                    bArr[i17] = this.f73796a[i18];
                    i18 += i10;
                    i17++;
                }
                i15 += this.f73797b * i10;
            }
        }
        return new C13109q(bArr, iWidth, iHeight);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m70464b() {
        return this.f73796a;
    }

    /* JADX INFO: renamed from: c */
    public int m70465c() {
        return this.f73798c;
    }

    /* JADX INFO: renamed from: d */
    public int m70466d() {
        return this.f73797b;
    }

    /* JADX INFO: renamed from: h */
    public C13109q m70467h(int i10) {
        if (i10 == 90) {
            return new C13109q(m70462g(this.f73796a, this.f73797b, this.f73798c), this.f73798c, this.f73797b);
        }
        if (i10 != 180) {
            return i10 != 270 ? this : new C13109q(m70461f(this.f73796a, this.f73797b, this.f73798c), this.f73798c, this.f73797b);
        }
        return new C13109q(m70460e(this.f73796a, this.f73797b, this.f73798c), this.f73797b, this.f73798c);
    }
}
