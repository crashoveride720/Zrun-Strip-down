package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class g06 {

    /* JADX INFO: renamed from: a */
    public final Random f47823a;

    /* JADX INFO: renamed from: b */
    public final int[] f47824b;

    /* JADX INFO: renamed from: c */
    public final int[] f47825c;

    public g06(int[] iArr, Random random) {
        this.f47824b = iArr;
        this.f47823a = random;
        this.f47825c = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            this.f47825c[iArr[i10]] = i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m49531a() {
        return this.f47824b.length;
    }

    /* JADX INFO: renamed from: b */
    public final int m49532b(int i10) {
        int i11 = this.f47825c[i10] + 1;
        int[] iArr = this.f47824b;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final int m49533c(int i10) {
        int i11 = this.f47825c[i10] - 1;
        if (i11 >= 0) {
            return this.f47824b[i11];
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public final int m49534d() {
        int[] iArr = this.f47824b;
        int length = iArr.length;
        if (length > 0) {
            return iArr[length - 1];
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final int m49535e() {
        int[] iArr = this.f47824b;
        if (iArr.length > 0) {
            return iArr[0];
        }
        return -1;
    }

    /* JADX INFO: renamed from: f */
    public final g06 m49536f(int i10, int i11) {
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        int i12 = 0;
        while (i12 < i11) {
            Random random = this.f47823a;
            iArr[i12] = random.nextInt(this.f47824b.length + 1);
            int i13 = i12 + 1;
            int iNextInt = random.nextInt(i13);
            iArr2[i12] = iArr2[iNextInt];
            iArr2[iNextInt] = i12;
            i12 = i13;
        }
        Arrays.sort(iArr);
        int[] iArr3 = this.f47824b;
        int[] iArr4 = new int[iArr3.length + i11];
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < iArr3.length + i11; i16++) {
            if (i14 >= i11 || i15 != iArr[i14]) {
                int i17 = i15 + 1;
                int i18 = iArr3[i15];
                iArr4[i16] = i18;
                if (i18 >= 0) {
                    iArr4[i16] = i18 + i11;
                }
                i15 = i17;
            } else {
                iArr4[i16] = iArr2[i14];
                i14++;
            }
        }
        return new g06(iArr4, new Random(this.f47823a.nextLong()));
    }

    /* JADX INFO: renamed from: g */
    public final g06 m49537g() {
        return new g06(0, new Random(this.f47823a.nextLong()));
    }

    public g06(int i10, Random random) {
        this(new int[0], random);
    }

    public g06(int i10) {
        this(0, new Random());
    }
}
