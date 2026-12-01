package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class fi4 {

    /* JADX INFO: renamed from: a */
    public final byte[] f47594a;

    /* JADX INFO: renamed from: b */
    public final int f47595b;

    /* JADX INFO: renamed from: c */
    public int f47596c;

    /* JADX INFO: renamed from: d */
    public int f47597d;

    public fi4(byte[] bArr) {
        this.f47594a = bArr;
        this.f47595b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m49285a() {
        int i10 = (this.f47594a[this.f47596c] & 255) >> this.f47597d;
        m49287c(1);
        return 1 == (i10 & 1);
    }

    /* JADX INFO: renamed from: b */
    public final int m49286b(int i10) {
        int i11 = this.f47596c;
        int i12 = 8 - this.f47597d;
        int i13 = i11 + 1;
        byte[] bArr = this.f47594a;
        int iMin = Math.min(i10, i12);
        int i14 = ((bArr[i11] & 255) >> this.f47597d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i14 |= (bArr[i13] & 255) << iMin;
            iMin += 8;
            i13++;
        }
        int i15 = i14 & ((-1) >>> (32 - i10));
        m49287c(i10);
        return i15;
    }

    /* JADX INFO: renamed from: c */
    public final void m49287c(int i10) {
        int i11;
        int i12 = i10 / 8;
        int i13 = this.f47596c + i12;
        this.f47596c = i13;
        int i14 = this.f47597d + (i10 - (i12 * 8));
        this.f47597d = i14;
        if (i14 > 7) {
            i13++;
            this.f47596c = i13;
            i14 -= 8;
            this.f47597d = i14;
        }
        boolean z10 = false;
        if (i13 >= 0 && (i13 < (i11 = this.f47595b) || (i13 == i11 && i14 == 0))) {
            z10 = true;
        }
        g64.m49637h(z10);
    }

    /* JADX INFO: renamed from: d */
    public final int m49288d() {
        return (this.f47596c * 8) + this.f47597d;
    }
}
