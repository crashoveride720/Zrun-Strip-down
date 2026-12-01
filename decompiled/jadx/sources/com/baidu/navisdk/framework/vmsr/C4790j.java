package com.baidu.navisdk.framework.vmsr;

import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.j */
/* JADX INFO: loaded from: classes2.dex */
public class C4790j {
    /* JADX INFO: renamed from: a */
    public static float m21583a(float[][] fArr) {
        float[] fArrM21514a = C4782b.m21514a(-126.0f, 3);
        float[] fArrM21514a2 = C4782b.m21514a(127.0f, 3);
        int length = fArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            for (int i11 = 1; i11 < 4; i11++) {
                float[] fArr2 = fArr[i10];
                float f10 = fArr2[i11];
                int i12 = i11 - 1;
                if (f10 > fArrM21514a[i12]) {
                    fArrM21514a[i12] = f10;
                }
                float f11 = fArr2[i11];
                if (f11 < fArrM21514a2[i12]) {
                    fArrM21514a2[i12] = f11;
                }
            }
            i10++;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("Vmsr", "xDiff:" + (fArrM21514a[0] - fArrM21514a2[0]) + ", yDiff:" + (fArrM21514a[1] - fArrM21514a2[1]) + ",zDiff:" + (fArrM21514a[2] - fArrM21514a2[2]));
        }
        return Math.max(Math.max(fArrM21514a[0] - fArrM21514a2[0], fArrM21514a[1] - fArrM21514a2[1]), fArrM21514a[2] - fArrM21514a2[2]);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m21584a(float[][] fArr, float f10) {
        return m21583a(fArr) <= f10;
    }
}
