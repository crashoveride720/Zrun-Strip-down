package com.baidu.navisdk.framework.vmsr;

import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4782b {
    /* JADX INFO: renamed from: a */
    public static float[][] m21518a(float[][] fArr, float[][] fArr2) {
        if (fArr == null) {
            return fArr2;
        }
        if (fArr2 == null) {
            return fArr;
        }
        int length = fArr.length + fArr2.length;
        int iMax = Math.max(fArr[0].length, fArr2[0].length);
        float[][] fArr3 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, length, iMax);
        int length2 = fArr.length;
        for (int i10 = 0; i10 < length2; i10++) {
            for (int i11 = 0; i11 < iMax; i11++) {
                fArr3[i10][i11] = fArr[i10][i11];
            }
        }
        for (int i12 = 0; i12 < fArr2.length; i12++) {
            for (int i13 = 0; i13 < iMax; i13++) {
                fArr3[fArr.length + i12][i13] = fArr2[i12][i13];
            }
        }
        return fArr3;
    }

    /* JADX INFO: renamed from: b */
    public static float m21520b(float[][] fArr, int i10, int i11) {
        float f10 = LlmConfig.TEMPERATURE_MIN;
        float f11 = 0.0f;
        for (int i12 = 0; i12 < i10; i12++) {
            f11 += fArr[i12][i11];
        }
        float f12 = i10;
        float f13 = f11 / f12;
        for (int i13 = 0; i13 < i10; i13++) {
            float f14 = fArr[i13][i11];
            f10 += (f14 - f13) * (f14 - f13);
        }
        return (float) Math.sqrt(f10 / f12);
    }

    /* JADX INFO: renamed from: c */
    public static void m21521c(float[][] fArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            float fAbs = Math.abs(fArr[0][i12]);
            fArr[0][i12] = 0.0f;
            for (int i13 = 1; i13 < i10; i13++) {
                float[] fArr2 = fArr[i13];
                fArr2[i12] = Math.abs(fArr2[i12]) - fAbs;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static float m21522d(float[][] fArr, int i10, int i11) {
        float fAbs = Math.abs(fArr[0][i11]);
        int iMin = Math.min(i10, fArr.length);
        float fMin = fAbs;
        for (int i12 = 1; i12 < iMin; i12++) {
            float fAbs2 = Math.abs(fArr[i12][i11]);
            fAbs = Math.max(fAbs, fAbs2);
            fMin = Math.min(fMin, fAbs2);
        }
        return fAbs - fMin;
    }

    /* JADX INFO: renamed from: b */
    public static float m21519b(float[] fArr) {
        float f10 = fArr[0];
        int length = fArr.length;
        for (int i10 = 1; i10 < length; i10++) {
            float f11 = fArr[i10];
            if (f10 > f11) {
                f10 = f11;
            }
        }
        return f10;
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static float[][] m21517a(float[] fArr, int i10) {
        float[][] fArr2 = new float[i10][];
        Arrays.fill(fArr2, fArr);
        return fArr2;
    }

    /* JADX INFO: renamed from: a */
    public static float[][] m21516a(float f10, int i10, int i11) {
        int[] iArr = {i10, i11};
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, iArr);
        for (int i12 = 0; i12 < i10; i12++) {
            Arrays.fill(fArr[i12], f10);
        }
        return fArr;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m21515a(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        if (fArr4 == null) {
            fArr4 = new float[fArr.length + fArr2.length + fArr3.length];
        }
        System.arraycopy(fArr, 0, fArr4, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr4, fArr.length, fArr2.length);
        System.arraycopy(fArr3, 0, fArr4, fArr.length + fArr2.length, fArr3.length);
        return fArr4;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m21514a(float f10, int i10) {
        float[] fArr = new float[i10];
        Arrays.fill(fArr, f10);
        return fArr;
    }

    /* JADX INFO: renamed from: a */
    public static float m21510a(float[] fArr) {
        float f10 = fArr[0];
        int length = fArr.length;
        for (int i10 = 1; i10 < length; i10++) {
            float f11 = fArr[i10];
            if (f10 < f11) {
                f10 = f11;
            }
        }
        return f10;
    }

    /* JADX INFO: renamed from: a */
    public static int m21511a(float[] fArr, float f10) {
        int length = fArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (fArr[i10] == f10) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m21512a(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (objArr[i10].equals(obj)) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static String m21513a(float[][] fArr, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        int length = fArr[0].length;
        while (i10 < i11) {
            for (int i12 = 0; i12 < length; i12++) {
                sb2.append(String.format("%f", Float.valueOf(fArr[i10][i12])));
                sb2.append(SystemInfoUtil.COMMA);
            }
            sb2.append("\n");
            i10++;
        }
        return sb2.toString();
    }
}
