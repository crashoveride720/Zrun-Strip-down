package com.baidu.p055ar;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.lj */
/* JADX INFO: loaded from: classes.dex */
public class C3298lj implements InterfaceC3300ll {

    /* JADX INFO: renamed from: Eg */
    protected static final float[] f15614Eg = {1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};

    /* JADX INFO: renamed from: DF */
    protected InterfaceC3301lm f15615DF;
    protected int mPreviewHeight;
    protected int mPreviewWidth;

    public C3298lj(InterfaceC3301lm interfaceC3301lm, int i10, int i11) {
        this.f15615DF = interfaceC3301lm;
        this.mPreviewWidth = i10;
        this.mPreviewHeight = i11;
    }

    @Override // com.baidu.p055ar.InterfaceC3300ll
    /* JADX INFO: renamed from: i */
    public boolean mo14601i(float[] fArr) {
        InterfaceC3301lm interfaceC3301lm = this.f15615DF;
        interfaceC3301lm.mo14604a(interfaceC3301lm.mo14602a((C3287lb) null), this.mPreviewWidth / 2, this.mPreviewHeight / 2, f15614Eg, 1000.0f);
        return true;
    }
}
