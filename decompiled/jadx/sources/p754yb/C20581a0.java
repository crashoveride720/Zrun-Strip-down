package p754yb;

import p456ld.C15678a;

/* JADX INFO: renamed from: yb.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C20581a0 {

    /* JADX INFO: renamed from: a */
    public final byte[] f101277a;

    /* JADX INFO: renamed from: b */
    public final int f101278b;

    /* JADX INFO: renamed from: c */
    public int f101279c;

    /* JADX INFO: renamed from: d */
    public int f101280d;

    public C20581a0(byte[] bArr) {
        this.f101277a = bArr;
        this.f101278b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final void m97063a() {
        int i10;
        int i11 = this.f101279c;
        C15678a.m80394f(i11 >= 0 && (i11 < (i10 = this.f101278b) || (i11 == i10 && this.f101280d == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m97064b() {
        return (this.f101279c * 8) + this.f101280d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m97065c() {
        boolean z10 = (((this.f101277a[this.f101279c] & 255) >> this.f101280d) & 1) == 1;
        m97067e(1);
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public int m97066d(int i10) {
        int i11 = this.f101279c;
        int iMin = Math.min(i10, 8 - this.f101280d);
        int i12 = i11 + 1;
        int i13 = ((this.f101277a[i11] & 255) >> this.f101280d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f101277a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        m97067e(i10);
        return i14;
    }

    /* JADX INFO: renamed from: e */
    public void m97067e(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f101279c + i11;
        this.f101279c = i12;
        int i13 = this.f101280d + (i10 - (i11 * 8));
        this.f101280d = i13;
        if (i13 > 7) {
            this.f101279c = i12 + 1;
            this.f101280d = i13 - 8;
        }
        m97063a();
    }
}
