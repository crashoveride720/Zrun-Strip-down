package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.ad */
/* JADX INFO: loaded from: classes4.dex */
public final class C8778ad {

    /* JADX INFO: renamed from: a */
    public final C9634xc f42694a;

    /* JADX INFO: renamed from: b */
    public final int f42695b;

    /* JADX INFO: renamed from: c */
    public final long[] f42696c;

    /* JADX INFO: renamed from: d */
    public final int[] f42697d;

    /* JADX INFO: renamed from: e */
    public final int f42698e;

    /* JADX INFO: renamed from: f */
    public final long[] f42699f;

    /* JADX INFO: renamed from: g */
    public final int[] f42700g;

    /* JADX INFO: renamed from: h */
    public final int[] f42701h;

    /* JADX INFO: renamed from: i */
    public final long f42702i;

    /* JADX INFO: renamed from: j */
    public final boolean f42703j;

    public C8778ad(C9634xc c9634xc, long[] jArr, int[] iArr, int i10, long[] jArr2, int[] iArr2, int[] iArr3, boolean z10, long j10, int i11) {
        int length = iArr.length;
        int length2 = jArr2.length;
        g64.m49630a(length == length2);
        g64.m49630a(jArr.length == length2);
        int length3 = iArr2.length;
        g64.m49630a(length3 == length2);
        this.f42694a = c9634xc;
        this.f42696c = jArr;
        this.f42697d = iArr;
        this.f42698e = i10;
        this.f42699f = jArr2;
        this.f42700g = iArr2;
        this.f42701h = iArr3;
        this.f42703j = z10;
        this.f42702i = j10;
        this.f42695b = i11;
        if (length3 > 0) {
            int i12 = length3 - 1;
            iArr2[i12] = iArr2[i12] | 536870912;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m46193a() {
        return this.f42699f.length > 0;
    }

    /* JADX INFO: renamed from: b */
    public final int m46194b(long j10) {
        if (m46193a()) {
            int i10 = 0;
            if (this.f42703j) {
                return m93.m52694O(this.f42699f, j10, true, false);
            }
            int[] iArr = this.f42701h;
            int length = iArr.length - 1;
            int i11 = -1;
            while (i10 <= length) {
                int i12 = ((length - i10) / 2) + i10;
                if (this.f42699f[iArr[i12]] <= j10) {
                    i10 = i12 + 1;
                    i11 = i12;
                } else {
                    length = i12 - 1;
                }
            }
            if (i11 != -1) {
                long[] jArr = this.f42699f;
                long j11 = jArr[iArr[i11]];
                if (j11 == j10) {
                    while (i11 > 0) {
                        int i13 = i11 - 1;
                        if (jArr[iArr[i13]] != j11) {
                            break;
                        }
                        i11 = i13;
                    }
                }
                return iArr[i11];
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final int m46195c(long j10) {
        if (m46193a()) {
            int i10 = 0;
            if (this.f42703j) {
                return m93.m52696Q(this.f42699f, j10, true, false);
            }
            int[] iArr = this.f42701h;
            int length = iArr.length - 1;
            int i11 = -1;
            while (i10 <= length) {
                int i12 = ((length - i10) / 2) + i10;
                if (this.f42699f[iArr[i12]] >= j10) {
                    length = i12 - 1;
                    i11 = i12;
                } else {
                    i10 = i12 + 1;
                }
            }
            if (i11 != -1) {
                long[] jArr = this.f42699f;
                long j11 = jArr[iArr[i11]];
                if (j11 == j10) {
                    while (i11 < iArr.length - 1) {
                        int i13 = i11 + 1;
                        if (jArr[iArr[i13]] != j11) {
                            break;
                        }
                        i11 = i13;
                    }
                }
                return iArr[i11];
            }
        }
        return -1;
    }
}
