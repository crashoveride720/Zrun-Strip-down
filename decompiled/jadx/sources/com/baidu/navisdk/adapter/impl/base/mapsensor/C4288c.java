package com.baidu.navisdk.adapter.impl.base.mapsensor;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.adapter.impl.base.mapsensor.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4288c {
    /* JADX INFO: renamed from: a */
    public static void m18884a(float[] fArr, float[] fArr2) {
        float fSqrt;
        float f10 = fArr2[0];
        float f11 = fArr2[1];
        float f12 = fArr2[2];
        if (fArr2.length >= 4) {
            fSqrt = fArr2[3];
        } else {
            float f13 = ((1.0f - (f10 * f10)) - (f11 * f11)) - (f12 * f12);
            fSqrt = f13 > LlmConfig.TEMPERATURE_MIN ? (float) Math.sqrt(f13) : 0.0f;
        }
        float f14 = f10 * 2.0f;
        float f15 = f10 * f14;
        float f16 = f11 * 2.0f;
        float f17 = f16 * f11;
        float f18 = 2.0f * f12;
        float f19 = f18 * f12;
        float f20 = f11 * f14;
        float f21 = f18 * fSqrt;
        float f22 = f14 * f12;
        float f23 = f16 * fSqrt;
        float f24 = f16 * f12;
        float f25 = f14 * fSqrt;
        if (fArr.length == 9) {
            fArr[0] = (1.0f - f17) - f19;
            fArr[1] = f20 - f21;
            fArr[2] = f22 + f23;
            fArr[3] = f20 + f21;
            float f26 = 1.0f - f15;
            fArr[4] = f26 - f19;
            fArr[5] = f24 - f25;
            fArr[6] = f22 - f23;
            fArr[7] = f24 + f25;
            fArr[8] = f26 - f17;
            return;
        }
        if (fArr.length == 16) {
            fArr[0] = (1.0f - f17) - f19;
            fArr[1] = f20 - f21;
            fArr[2] = f22 + f23;
            fArr[3] = 0.0f;
            fArr[4] = f20 + f21;
            float f27 = 1.0f - f15;
            fArr[5] = f27 - f19;
            fArr[6] = f24 - f25;
            fArr[7] = 0.0f;
            fArr[8] = f22 - f23;
            fArr[9] = f24 + f25;
            fArr[10] = f27 - f17;
            fArr[11] = 0.0f;
            fArr[14] = 0.0f;
            fArr[13] = 0.0f;
            fArr[12] = 0.0f;
            fArr[15] = 1.0f;
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m18883a(float f10, float f11) {
        return f11 + ((f10 - f11) * 0.1f);
    }
}
