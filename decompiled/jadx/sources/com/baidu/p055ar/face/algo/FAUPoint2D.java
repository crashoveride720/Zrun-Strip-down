package com.baidu.p055ar.face.algo;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes.dex */
public class FAUPoint2D {

    /* JADX INFO: renamed from: x */
    float f14848x;

    /* JADX INFO: renamed from: y */
    float f14849y;

    public FAUPoint2D() {
        this.f14848x = LlmConfig.TEMPERATURE_MIN;
        this.f14849y = LlmConfig.TEMPERATURE_MIN;
    }

    public float getX() {
        return this.f14848x;
    }

    public float getY() {
        return this.f14849y;
    }

    public FAUPoint2D(float f10, float f11) {
        this.f14848x = f10;
        this.f14849y = f11;
    }
}
