package com.baidu.platform.comapi.bmsdk;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.platform.comapi.bmsdk.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7587a {

    /* JADX INFO: renamed from: a */
    private C7591b f36608a;

    /* JADX INFO: renamed from: b */
    private float f36609b = 1.0f;

    /* JADX INFO: renamed from: c */
    private float f36610c = 1.0f;

    /* JADX INFO: renamed from: d */
    private float f36611d = 1.0f;

    /* JADX INFO: renamed from: e */
    private float f36612e = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: f */
    private float f36613f = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: g */
    private float f36614g = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: a */
    public void m40542a(float f10, float f11, float f12) {
        this.f36612e = f10;
        this.f36613f = f11;
        this.f36614g = f12;
    }

    /* JADX INFO: renamed from: a */
    public void m40543a(C7591b c7591b) {
        this.f36608a = c7591b;
    }

    /* JADX INFO: renamed from: a */
    public void m40541a(float f10) {
        this.f36609b = f10;
        this.f36610c = f10;
        this.f36611d = f10;
    }
}
