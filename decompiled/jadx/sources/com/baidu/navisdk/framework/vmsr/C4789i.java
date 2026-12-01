package com.baidu.navisdk.framework.vmsr;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4789i {
    /* JADX INFO: renamed from: a */
    public static void m21581a(float[] fArr, int i10, float[] fArr2, int i11, float[] fArr3, int i12, int i13, int i14, int i15) {
        for (int i16 = 0; i16 < i14; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                double d10 = 0.0d;
                for (int i18 = 0; i18 < i15; i18++) {
                    d10 += ((double) fArr[(i17 * i15) + i18]) * ((double) fArr2[(i18 * i14) + i16]);
                }
                fArr3[(i17 * i14) + i16] = (float) d10;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21582a(float[] fArr, float[] fArr2, int i10, int i11, int i12, int i13) {
        int length = fArr.length;
        for (int i14 = 0; i14 < length; i14++) {
            fArr2[i14] = fArr[i14];
        }
    }
}
