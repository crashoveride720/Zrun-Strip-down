package com.baidu.p055ar;

import android.opengl.Matrix;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.nl */
/* JADX INFO: loaded from: classes.dex */
public class C3357nl extends C3326mh {

    /* JADX INFO: renamed from: HA */
    private long f15818HA;

    /* JADX INFO: renamed from: HB */
    private boolean f15819HB;

    /* JADX INFO: renamed from: HC */
    float[] f15820HC;

    /* JADX INFO: renamed from: Hw */
    private float[] f15821Hw;

    /* JADX INFO: renamed from: Hx */
    private float[] f15822Hx;

    /* JADX INFO: renamed from: Hy */
    private float[] f15823Hy;

    /* JADX INFO: renamed from: jf */
    private int f15824jf;

    public C3357nl(String str, int i10) {
        super(str, i10);
        this.f15818HA = 20L;
        this.f15819HB = true;
        this.f15820HC = new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        float[] fArr = new float[16];
        this.f15821Hw = fArr;
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(this.f15821Hw, 0, 90.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        float[] fArr2 = new float[16];
        this.f15822Hx = fArr2;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.rotateM(this.f15822Hx, 0, 180.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        float[] fArr3 = new float[16];
        Matrix.multiplyMM(fArr3, 0, this.f15822Hx, 0, this.f15821Hw, 0);
        float[] fArr4 = new float[16];
        this.f15823Hy = fArr4;
        Matrix.multiplyMM(fArr4, 0, this.f15822Hx, 0, fArr3, 0);
    }

    /* JADX INFO: renamed from: a */
    public float[] m14802a(int i10, float[] fArr) {
        this.f15824jf++;
        float[] fArr2 = new float[16];
        Matrix.multiplyMM(fArr2, 0, fArr, 0, this.f15820HC, 0);
        float[] fArr3 = new float[16];
        this.f15724FB = fArr3;
        Matrix.multiplyMM(fArr3, 0, this.f15823Hy, 0, fArr2, 0);
        boolean z10 = this.f15819HB;
        if (z10 && i10 == 0 && this.f15824jf >= this.f15818HA) {
            this.f15819HB = !z10;
            this.f15728Fx = true;
            this.f15725FC.mo14693il();
            this.f15725FC = null;
        }
        InterfaceC3336mr interfaceC3336mr = this.f15726FD;
        if (interfaceC3336mr != null) {
            interfaceC3336mr.mo14729a(this);
        }
        return this.f15724FB;
    }

    @Override // com.baidu.p055ar.C3326mh, com.baidu.p055ar.InterfaceC3335mq
    /* JADX INFO: renamed from: ir */
    public int mo14699ir() {
        return this.f15727Fr;
    }

    @Override // com.baidu.p055ar.C3326mh
    public void reset() {
        super.reset();
        this.f15819HB = true;
        this.f15728Fx = false;
        this.f15726FD = null;
    }
}
