package com.baidu.navisdk.framework.vmsr;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.framework.vmsr.f */
/* JADX INFO: loaded from: classes2.dex */
public class C4786f {

    /* JADX INFO: renamed from: a */
    public C4781a f22610a;

    /* JADX INFO: renamed from: b */
    public C4781a f22611b;

    /* JADX INFO: renamed from: c */
    public C4787g f22612c;

    /* JADX INFO: renamed from: d */
    public float f22613d;

    /* JADX INFO: renamed from: e */
    public float f22614e;

    public C4786f(C4781a c4781a, C4781a c4781a2, C4787g c4787g, float f10, float f11) throws Exception {
        if (f10 < LlmConfig.TEMPERATURE_MIN || f11 < LlmConfig.TEMPERATURE_MIN) {
            throw new Exception("Learning rate and MOMENTUM must be positive.");
        }
        this.f22610a = c4781a;
        this.f22611b = c4781a2;
        this.f22612c = c4787g;
        this.f22613d = f10;
        this.f22614e = f11;
    }
}
