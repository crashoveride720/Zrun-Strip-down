package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.q0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9361q0 {

    /* JADX INFO: renamed from: a */
    public final int[] f54729a;

    /* JADX INFO: renamed from: b */
    public final n06[] f54730b;

    /* JADX INFO: renamed from: c */
    public final int[] f54731c;

    /* JADX INFO: renamed from: d */
    public final int[][][] f54732d;

    /* JADX INFO: renamed from: e */
    public final n06 f54733e;

    public C9361q0(String[] strArr, int[] iArr, n06[] n06VarArr, int[] iArr2, int[][][] iArr3, n06 n06Var) {
        this.f54729a = iArr;
        this.f54730b = n06VarArr;
        this.f54732d = iArr3;
        this.f54731c = iArr2;
        this.f54733e = n06Var;
    }

    /* JADX INFO: renamed from: a */
    public final int m54502a(int i10) {
        return this.f54729a[i10];
    }

    /* JADX INFO: renamed from: b */
    public final n06 m54503b(int i10) {
        return this.f54730b[i10];
    }

    /* JADX INFO: renamed from: c */
    public final int m54504c(int i10, int i11, int i12) {
        return this.f54732d[i10][i11][i12];
    }

    /* JADX INFO: renamed from: d */
    public final int m54505d(int i10, int i11, boolean z10) {
        n06[] n06VarArr = this.f54730b;
        int i12 = n06VarArr[i10].m53225a(i11).f60523a;
        int[] iArr = new int[i12];
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            if ((this.f54732d[i10][i11][i15] & 7) == 4) {
                iArr[i14] = i15;
                i14++;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, i14);
        String str = null;
        int i16 = 0;
        int iMin = 16;
        boolean z11 = false;
        while (i13 < iArrCopyOf.length) {
            String str2 = n06VarArr[i10].m53225a(i11).m58391a(iArrCopyOf[i13]).f52281p;
            int i17 = i16 + 1;
            if (i16 == 0) {
                str = str2;
            } else {
                z11 |= !Objects.equals(str, str2);
            }
            iMin = Math.min(iMin, this.f54732d[i10][i11][i13] & 24);
            i13++;
            i16 = i17;
        }
        return z11 ? Math.min(iMin, this.f54731c[i10]) : iMin;
    }

    /* JADX INFO: renamed from: e */
    public final n06 m54506e() {
        return this.f54733e;
    }
}
