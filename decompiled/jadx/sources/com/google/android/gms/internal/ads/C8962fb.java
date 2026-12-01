package com.google.android.gms.internal.ads;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.fb */
/* JADX INFO: loaded from: classes4.dex */
public final class C8962fb implements InterfaceC8924eb {

    /* JADX INFO: renamed from: a */
    public final long[] f47446a;

    /* JADX INFO: renamed from: b */
    public final long[] f47447b;

    /* JADX INFO: renamed from: c */
    public final long f47448c;

    /* JADX INFO: renamed from: d */
    public final long f47449d;

    /* JADX INFO: renamed from: e */
    public final int f47450e;

    public C8962fb(long[] jArr, long[] jArr2, long j10, long j11, long j12) {
        this.f47446a = jArr;
        this.f47447b = jArr2;
        this.f47448c = j10;
        this.f47449d = j12;
        this.f47450e = C8850cb.m47707a(j12 - j11, j10);
    }

    /* JADX INFO: renamed from: c */
    public static C8962fb m49164c(long j10, long j11, C9665y6 c9665y6, rq2 rq2Var) {
        int iM55249R;
        rq2Var.m55241J(6);
        int iM55258b = rq2Var.m55258b();
        long j12 = c9665y6.f60107c;
        long j13 = iM55258b;
        int iM55258b2 = rq2Var.m55258b();
        if (iM55258b2 <= 0) {
            return null;
        }
        long jM52700U = m93.m52700U((((long) iM55258b2) * ((long) c9665y6.f60111g)) - 1, c9665y6.f60108d);
        int iM55250S = rq2Var.m55250S();
        int iM55250S2 = rq2Var.m55250S();
        int iM55250S3 = rq2Var.m55250S();
        rq2Var.m55241J(2);
        long[] jArr = new long[iM55250S];
        long[] jArr2 = new long[iM55250S];
        int i10 = 0;
        long j14 = j11 + ((long) c9665y6.f60107c);
        while (i10 < iM55250S) {
            long[] jArr3 = jArr2;
            int i11 = i10;
            jArr[i11] = (((long) i10) * jM52700U) / ((long) iM55250S);
            jArr3[i11] = j14;
            if (iM55250S3 == 1) {
                iM55249R = rq2Var.m55249R();
            } else if (iM55250S3 == 2) {
                iM55249R = rq2Var.m55250S();
            } else if (iM55250S3 == 3) {
                iM55249R = rq2Var.m55254W();
            } else {
                if (iM55250S3 != 4) {
                    return null;
                }
                iM55249R = rq2Var.m55264h();
            }
            j14 += ((long) iM55249R) * ((long) iM55250S2);
            i10 = i11 + 1;
            jArr2 = jArr3;
        }
        long[] jArr4 = jArr2;
        long j15 = j11 + j12;
        long jMax = j13 + j15;
        if (j10 != -1 && j10 != jMax) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 27 + String.valueOf(jMax).length());
            sb2.append("VBRI data size mismatch: ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(jMax);
            t82.m56035c("VbriSeeker", sb2.toString());
        }
        if (jMax != j14) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(jMax).length() + 43 + String.valueOf(j14).length() + 28);
            sb3.append("VBRI bytes and ToC mismatch (using max): ");
            sb3.append(jMax);
            sb3.append(", ");
            sb3.append(j14);
            sb3.append("\nSeeking will be inaccurate.");
            t82.m56035c("VbriSeeker", sb3.toString());
            jMax = Math.max(jMax, j14);
        }
        return new C8962fb(jArr, jArr4, jM52700U, j15, jMax);
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: I0 */
    public final long mo48141I0() {
        return this.f47449d;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: J0 */
    public final int mo48142J0() {
        return this.f47450e;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: a */
    public final C8846c7 mo46908a(long j10) {
        long[] jArr = this.f47446a;
        int iM52694O = m93.m52694O(jArr, j10, true, true);
        long j11 = jArr[iM52694O];
        long[] jArr2 = this.f47447b;
        C8958f7 c8958f7 = new C8958f7(j11, jArr2[iM52694O]);
        if (c8958f7.f47380a >= j10 || iM52694O == jArr.length - 1) {
            return new C8846c7(c8958f7, c8958f7);
        }
        int i10 = iM52694O + 1;
        return new C8846c7(c8958f7, new C8958f7(jArr[i10], jArr2[i10]));
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8924eb
    /* JADX INFO: renamed from: b */
    public final long mo48143b(long j10) {
        return this.f47446a[m93.m52694O(this.f47447b, j10, true, true)];
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: k */
    public final long mo46909k() {
        return this.f47448c;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC8920e7
    /* JADX INFO: renamed from: p */
    public final boolean mo46910p() {
        return true;
    }
}
