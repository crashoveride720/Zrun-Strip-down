package com.baidu.p055ar;

import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.p055ar.camera.CameraManager;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.x */
/* JADX INFO: loaded from: classes.dex */
public class C3515x {

    /* JADX INFO: renamed from: eU */
    private static C3515x f16258eU;

    /* JADX INFO: renamed from: eV */
    private static C3515x f16259eV;

    /* JADX INFO: renamed from: eW */
    private static C3515x f16260eW;

    /* JADX INFO: renamed from: eX */
    private float[] f16261eX;

    /* JADX INFO: renamed from: eY */
    private float[] f16262eY;

    /* JADX INFO: renamed from: eZ */
    private boolean f16263eZ;
    public int height;
    private float scale;
    public int width;

    static {
        C3515x c3515x = new C3515x();
        f16258eU = c3515x;
        c3515x.width = 1280;
        c3515x.height = CameraManager.DEFAULTHEIGHT;
        c3515x.f16263eZ = true;
        c3515x.f16261eX = new float[]{1110.8284f, LlmConfig.TEMPERATURE_MIN, 640.0f, LlmConfig.TEMPERATURE_MIN, 1111.2183f, 360.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        c3515x.f16262eY = new float[]{1.0E-5f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
        C3515x c3515x2 = new C3515x();
        f16259eV = c3515x2;
        c3515x2.width = ScreenUtil.SCREEN_SIZE_Y_LARGE;
        c3515x2.height = 480;
        f16258eU.f16263eZ = true;
        c3515x2.f16261eX = new float[]{594.25995f, LlmConfig.TEMPERATURE_MIN, 313.4141f, LlmConfig.TEMPERATURE_MIN, 594.826f, 237.53111f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        c3515x2.f16262eY = new float[]{0.184825f, -0.433983f, -0.003168f, -0.010542f, LlmConfig.TEMPERATURE_MIN};
        C3515x c3515x3 = new C3515x();
        f16260eW = c3515x3;
        c3515x3.width = ScreenUtil.SCREEN_SIZE_Y_LARGE;
        c3515x3.height = 360;
        c3515x3.f16263eZ = true;
        c3515x3.f16261eX = new float[]{585.7661f, LlmConfig.TEMPERATURE_MIN, 310.29126f, LlmConfig.TEMPERATURE_MIN, 585.70685f, 174.72643f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        c3515x3.f16262eY = new float[]{0.170531f, -0.380857f, -0.005316f, 0.011078f, LlmConfig.TEMPERATURE_MIN};
    }

    public C3515x(int i10, int i11) {
        this.scale = 1.0f;
        this.f16263eZ = false;
        this.width = i10;
        this.height = i11;
        this.scale = i10 > 640 ? 0.5f : 1.0f;
    }

    /* JADX INFO: renamed from: a */
    public static C3515x m15234a(int i10, int i11, boolean z10) {
        if (!z10) {
            return m15236d(i10, i11);
        }
        C3515x c3515x = new C3515x(i10, i11);
        float f10 = i10;
        C3515x c3515x2 = f16260eW;
        if (Math.abs((f10 / i11) - (c3515x2.width / c3515x2.height)) < 0.03d) {
            C3515x c3515x3 = f16260eW;
            c3515x.m15235a(c3515x3, f10 / c3515x3.width);
        }
        return c3515x;
    }

    /* JADX INFO: renamed from: d */
    public static C3515x m15236d(int i10, int i11) {
        C3515x c3515x;
        C3515x c3515x2 = new C3515x(i10, i11);
        float f10 = i10;
        float f11 = f10 / i11;
        C3515x c3515x3 = f16258eU;
        if (Math.abs(f11 - (c3515x3.width / c3515x3.height)) < 0.03d) {
            c3515x = f16258eU;
        } else {
            C3515x c3515x4 = f16259eV;
            if (Math.abs(f11 - (c3515x4.width / c3515x4.height)) >= 0.03d) {
                return c3515x2;
            }
            c3515x = f16259eV;
        }
        c3515x2.m15235a(c3515x, f10 / c3515x.width);
        return c3515x2;
    }

    /* JADX INFO: renamed from: aw */
    public float[] m15237aw() {
        return this.f16261eX;
    }

    /* JADX INFO: renamed from: ax */
    public float[] m15238ax() {
        return this.f16262eY;
    }

    public float getScale() {
        return 1.0f;
    }

    private C3515x() {
        this.scale = 1.0f;
        this.f16263eZ = false;
    }

    /* JADX INFO: renamed from: a */
    private void m15235a(C3515x c3515x, float f10) {
        this.f16261eX = new float[9];
        this.f16262eY = new float[5];
        this.f16263eZ = true;
        for (int i10 = 0; i10 < 8; i10++) {
            this.f16261eX[i10] = c3515x.f16261eX[i10] * f10;
        }
        for (int i11 = 0; i11 < 5; i11++) {
            this.f16262eY[i11] = c3515x.f16262eY[i11];
        }
    }
}
