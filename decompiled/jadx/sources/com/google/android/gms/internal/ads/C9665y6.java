package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.y6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9665y6 {

    /* JADX INFO: renamed from: a */
    public int f60105a;

    /* JADX INFO: renamed from: b */
    public String f60106b;

    /* JADX INFO: renamed from: c */
    public int f60107c;

    /* JADX INFO: renamed from: d */
    public int f60108d;

    /* JADX INFO: renamed from: e */
    public int f60109e;

    /* JADX INFO: renamed from: f */
    public int f60110f;

    /* JADX INFO: renamed from: g */
    public int f60111g;

    public C9665y6(C9665y6 c9665y6) {
        this.f60105a = c9665y6.f60105a;
        this.f60106b = c9665y6.f60106b;
        this.f60107c = c9665y6.f60107c;
        this.f60108d = c9665y6.f60108d;
        this.f60109e = c9665y6.f60109e;
        this.f60110f = c9665y6.f60110f;
        this.f60111g = c9665y6.f60111g;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m58138a(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (!C9702z6.m58540l(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return false;
        }
        int i15 = i13 - 1;
        this.f60105a = i11;
        this.f60106b = C9702z6.f60821a[3 - i12];
        int i16 = C9702z6.f60822b[i14];
        this.f60108d = i16;
        if (i11 == 2) {
            i16 /= 2;
            this.f60108d = i16;
        } else if (i11 == 0) {
            i16 /= 4;
            this.f60108d = i16;
        }
        int i17 = (i10 >>> 9) & 1;
        this.f60111g = C9702z6.m58541m(i11, i12);
        if (i12 == 3) {
            int i18 = i11 == 3 ? C9702z6.f60823c[i15] : C9702z6.f60824d[i15];
            this.f60110f = i18;
            this.f60107c = (((i18 * 12) / i16) + i17) * 4;
        } else {
            if (i11 == 3) {
                int i19 = i12 == 2 ? C9702z6.f60825e[i15] : C9702z6.f60826f[i15];
                this.f60110f = i19;
                this.f60107c = ((i19 * 144) / i16) + i17;
            } else {
                int i20 = C9702z6.f60827g[i15];
                this.f60110f = i20;
                this.f60107c = (((i12 == 1 ? 72 : 144) * i20) / i16) + i17;
            }
        }
        this.f60109e = ((i10 >> 6) & 3) == 3 ? 1 : 2;
        return true;
    }

    public C9665y6() {
    }
}
