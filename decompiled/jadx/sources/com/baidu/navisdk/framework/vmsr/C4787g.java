package com.baidu.navisdk.framework.vmsr;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4787g {

    /* JADX INFO: renamed from: a */
    final int f22615a;

    private C4787g(int i10) {
        this.f22615a = i10;
    }

    /* JADX INFO: renamed from: a */
    public float m21579a(Float f10, Float f11) {
        int i10 = this.f22615a;
        if (i10 != 0) {
            return i10 != 1 ? LlmConfig.TEMPERATURE_MIN : (f10.floatValue() - f11.floatValue()) / ((1.0f - f10.floatValue()) * f10.floatValue());
        }
        return f10.floatValue() - f11.floatValue();
    }

    /* JADX INFO: renamed from: a */
    public float m21580a(float[] fArr, float[] fArr2) {
        if (this.f22615a != 0) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        int iMin = Math.min(fArr.length, fArr2.length) - 1;
        float f10 = fArr[iMin];
        float f11 = fArr2[iMin];
        return ((f10 - f11) * (f10 - f11)) / 2.0f;
    }

    /* JADX INFO: renamed from: a */
    public static C4787g m21578a(int i10) {
        return new C4787g(i10);
    }
}
