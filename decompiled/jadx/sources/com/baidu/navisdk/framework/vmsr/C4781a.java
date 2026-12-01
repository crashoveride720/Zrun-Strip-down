package com.baidu.navisdk.framework.vmsr;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4781a {

    /* JADX INFO: renamed from: a */
    int f22522a;

    private C4781a(int i10) {
        this.f22522a = i10;
    }

    /* JADX INFO: renamed from: a */
    public float m21509a(Float f10) {
        int i10 = this.f22522a;
        if (i10 == 0) {
            return f10.floatValue();
        }
        if (i10 == 1) {
            return Math.max(LlmConfig.TEMPERATURE_MIN, f10.floatValue());
        }
        if (i10 != 2) {
            return i10 != 3 ? LlmConfig.TEMPERATURE_MIN : (float) Math.tanh(f10.floatValue());
        }
        return (float) (1.0d / (Math.exp(-f10.floatValue()) + 1.0d));
    }

    /* JADX INFO: renamed from: a */
    public static C4781a m21507a(int i10) {
        return new C4781a(i10);
    }

    /* JADX INFO: renamed from: a */
    public float m21508a(float f10) {
        int i10 = this.f22522a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return i10 != 3 ? LlmConfig.TEMPERATURE_MIN : 1.0f - (f10 * f10);
                }
                return f10 * (1.0f - f10);
            }
            if (f10 == LlmConfig.TEMPERATURE_MIN) {
                return LlmConfig.TEMPERATURE_MIN;
            }
        }
        return 1.0f;
    }
}
