package com.baidu.navisdk.util.common;

import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.util.common.q */
/* JADX INFO: loaded from: classes3.dex */
public class C7284q {
    /* JADX INFO: renamed from: a */
    public static int[] m38232a(List<Integer> list) {
        if (list == null) {
            return null;
        }
        int[] iArr = new int[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            iArr[i10] = list.get(i10).intValue();
        }
        return iArr;
    }

    /* JADX INFO: renamed from: a */
    public static long[] m38233a(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        long[] jArr = new long[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            jArr[i10] = iArr[i10];
        }
        return jArr;
    }
}
