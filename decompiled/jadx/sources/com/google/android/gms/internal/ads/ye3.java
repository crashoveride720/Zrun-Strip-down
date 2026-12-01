package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes4.dex */
public final class ye3 {
    /* JADX INFO: renamed from: a */
    public static int m58210a(int i10) {
        int[] iArr = {1, 2, 3};
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = iArr[i11];
            int i13 = i12 - 1;
            if (i12 == 0) {
                throw null;
            }
            if (i13 == i10) {
                return i12;
            }
        }
        return 2;
    }
}
