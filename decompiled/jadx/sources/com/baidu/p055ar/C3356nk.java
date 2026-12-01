package com.baidu.p055ar;

import android.content.Context;
import android.opengl.Matrix;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.nk */
/* JADX INFO: loaded from: classes.dex */
public class C3356nk extends C3326mh {

    /* JADX INFO: renamed from: HA */
    private long f15812HA;

    /* JADX INFO: renamed from: Hw */
    private float[] f15813Hw;

    /* JADX INFO: renamed from: Hx */
    private float[] f15814Hx;

    /* JADX INFO: renamed from: Hy */
    private float[] f15815Hy;

    /* JADX INFO: renamed from: Hz */
    private float[] f15816Hz;

    /* JADX INFO: renamed from: jf */
    private int f15817jf;

    public C3356nk(Context context) {
        super("IMU", EnumC3343my.Local3Dof.f15773Fr);
        this.f15812HA = 20L;
        float[] fArr = new float[16];
        this.f15813Hw = fArr;
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(this.f15813Hw, 0, 90.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        float[] fArr2 = new float[16];
        this.f15814Hx = fArr2;
        Matrix.setIdentityM(fArr2, 0);
        Matrix.rotateM(this.f15814Hx, 0, 180.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        float[] fArr3 = new float[16];
        this.f15815Hy = fArr3;
        Matrix.multiplyMM(fArr3, 0, this.f15814Hx, 0, this.f15813Hw, 0);
    }

    /* JADX INFO: renamed from: F */
    public float[] m14801F(float[] fArr) {
        float[] fArr2 = {fArr[0], fArr[4], fArr[8], LlmConfig.TEMPERATURE_MIN, fArr[1], fArr[5], fArr[9], LlmConfig.TEMPERATURE_MIN, fArr[2], fArr[6], fArr[10], LlmConfig.TEMPERATURE_MIN, fArr[3], fArr[7], fArr[11], 1.0f};
        this.f15728Fx = true;
        this.f15817jf++;
        float[] fArr3 = new float[16];
        this.f15816Hz = fArr3;
        Matrix.setIdentityM(fArr3, 0);
        Matrix.rotateM(this.f15816Hz, 0, -90.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        float[] fArr4 = new float[16];
        Matrix.multiplyMM(fArr4, 0, this.f15816Hz, 0, fArr2, 0);
        Matrix.multiplyMM(this.f15724FB, 0, this.f15815Hy, 0, fArr4, 0);
        InterfaceC3324mf interfaceC3324mf = this.f15725FC;
        if (interfaceC3324mf != null && this.f15817jf >= this.f15812HA) {
            interfaceC3324mf.mo14693il();
            this.f15725FC = null;
        }
        InterfaceC3336mr interfaceC3336mr = this.f15726FD;
        if (interfaceC3336mr != null) {
            interfaceC3336mr.mo14729a(this);
        }
        return this.f15724FB;
    }

    @Override // com.baidu.p055ar.C3326mh, com.baidu.p055ar.InterfaceC3333mo
    /* JADX INFO: renamed from: is */
    public boolean mo14702is() {
        return this.f15728Fx;
    }
}
