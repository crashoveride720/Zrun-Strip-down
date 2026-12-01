package p472m3;

import p631t2.C18598a;

/* JADX INFO: renamed from: m3.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C15892q0 {

    /* JADX INFO: renamed from: a */
    public final byte[] f84329a;

    /* JADX INFO: renamed from: b */
    public final int f84330b;

    /* JADX INFO: renamed from: c */
    public int f84331c;

    /* JADX INFO: renamed from: d */
    public int f84332d;

    public C15892q0(byte[] bArr) {
        this.f84329a = bArr;
        this.f84330b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final void m81274a() {
        int i10;
        int i11 = this.f84331c;
        C18598a.m90018g(i11 >= 0 && (i11 < (i10 = this.f84330b) || (i11 == i10 && this.f84332d == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m81275b() {
        return (this.f84331c * 8) + this.f84332d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m81276c() {
        boolean z10 = (((this.f84329a[this.f84331c] & 255) >> this.f84332d) & 1) == 1;
        m81278e(1);
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public int m81277d(int i10) {
        int i11 = this.f84331c;
        int iMin = Math.min(i10, 8 - this.f84332d);
        int i12 = i11 + 1;
        int i13 = ((this.f84329a[i11] & 255) >> this.f84332d) & (255 >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f84329a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        m81278e(i10);
        return i14;
    }

    /* JADX INFO: renamed from: e */
    public void m81278e(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f84331c + i11;
        this.f84331c = i12;
        int i13 = this.f84332d + (i10 - (i11 * 8));
        this.f84332d = i13;
        if (i13 > 7) {
            this.f84331c = i12 + 1;
            this.f84332d = i13 - 8;
        }
        m81274a();
    }
}
