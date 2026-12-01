package com.baidu.p055ar;

import android.opengl.Matrix;
import android.util.Log;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.ml */
/* JADX INFO: loaded from: classes.dex */
public class C3330ml {

    /* JADX INFO: renamed from: FM */
    public boolean f15740FM;

    /* JADX INFO: renamed from: FN */
    public float f15741FN;

    /* JADX INFO: renamed from: FO */
    private float[] f15742FO = new float[16];

    /* JADX INFO: renamed from: FP */
    private Vector4f f15743FP = new Vector4f();

    /* JADX INFO: renamed from: FQ */
    private Vector4f f15744FQ = new Vector4f();

    /* JADX INFO: renamed from: FR */
    private float[] f15745FR = new float[4];

    /* JADX INFO: renamed from: FS */
    public float[] f15746FS = new float[16];

    /* JADX INFO: renamed from: FT */
    public float[] f15747FT = new float[16];

    /* JADX WARN: Code duplicated, block: B:27:0x011a  */
    /* JADX WARN: Code duplicated, block: B:29:0x011e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0124  */
    /* JADX WARN: Code duplicated, block: B:32:0x012d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0131  */
    /* JADX WARN: Code duplicated, block: B:36:0x0137  */
    /* JADX WARN: Code duplicated, block: B:37:0x0141  */
    /* JADX WARN: Code duplicated, block: B:39:0x0145  */
    /* JADX WARN: Code duplicated, block: B:41:0x014b  */
    /* JADX INFO: renamed from: iv */
    private void m14708iv() {
        float f10;
        float f11;
        float f12;
        float[] fArr = this.f15746FS;
        float[] fArr2 = {fArrM14710u[0], fArrM14710u[1], fArrM14710u[2], fArrM14710u[3], fArrM14710u[0], fArrM14710u[1], fArrM14710u[2], fArrM14710u[3], fArrM14710u[0], fArrM14710u[1], fArrM14710u[2], fArrM14710u[3], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
        float[] fArrM14710u = m14710u(new float[]{fArr2[1], fArr2[2], fArr2[3], fArr2[4]});
        float[] fArrM14710u2 = m14710u(new float[]{fArr2[4], fArr2[5], fArr2[6], fArr2[7]});
        float[] fArrM14710u3 = m14710u(new float[]{fArr2[8], fArr2[9], fArr2[10], fArr2[11]});
        float[] fArr3 = new float[4];
        Matrix.multiplyMV(fArr3, 0, fArr2, 0, new Vector4f(LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f).toArray(), 0);
        float[] fArrM14711v = m14711v(new float[]{fArr3[0], fArr3[1]});
        float f13 = fArrM14711v[0];
        double dAtan = 0.0d;
        if (f13 != LlmConfig.TEMPERATURE_MIN || fArrM14711v[1] >= LlmConfig.TEMPERATURE_MIN) {
            if (f13 == LlmConfig.TEMPERATURE_MIN && fArrM14711v[1] > LlmConfig.TEMPERATURE_MIN) {
                dAtan = 3.141592653589793d;
            } else if (f13 > LlmConfig.TEMPERATURE_MIN && fArrM14711v[1] == LlmConfig.TEMPERATURE_MIN) {
                dAtan = 1.5707963267948966d;
            } else if (f13 < LlmConfig.TEMPERATURE_MIN && fArrM14711v[1] == LlmConfig.TEMPERATURE_MIN) {
                dAtan = 4.71238898038469d;
            } else if (f13 > LlmConfig.TEMPERATURE_MIN) {
                float f14 = fArrM14711v[1];
                if (f14 < LlmConfig.TEMPERATURE_MIN) {
                    dAtan = Math.atan(f13 / (-f14));
                } else if (f13 > LlmConfig.TEMPERATURE_MIN) {
                    f12 = fArrM14711v[1];
                    if (f12 > LlmConfig.TEMPERATURE_MIN) {
                        dAtan = Math.atan(f12 / f13) + 1.5707963267948966d;
                    } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                        f11 = fArrM14711v[1];
                        if (f11 > LlmConfig.TEMPERATURE_MIN) {
                            dAtan = Math.atan((-f13) / f11) + 3.141592653589793d;
                        } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                            f10 = fArrM14711v[1];
                            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                                dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                            }
                        }
                    } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                        f10 = fArrM14711v[1];
                        if (f10 < LlmConfig.TEMPERATURE_MIN) {
                            dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                        }
                    }
                } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                    f11 = fArrM14711v[1];
                    if (f11 > LlmConfig.TEMPERATURE_MIN) {
                        dAtan = Math.atan((-f13) / f11) + 3.141592653589793d;
                    } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                        f10 = fArrM14711v[1];
                        if (f10 < LlmConfig.TEMPERATURE_MIN) {
                            dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                        }
                    }
                } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                    f10 = fArrM14711v[1];
                    if (f10 < LlmConfig.TEMPERATURE_MIN) {
                        dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                    }
                }
            } else if (f13 > LlmConfig.TEMPERATURE_MIN) {
                f12 = fArrM14711v[1];
                if (f12 > LlmConfig.TEMPERATURE_MIN) {
                    dAtan = Math.atan(f12 / f13) + 1.5707963267948966d;
                } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                    f11 = fArrM14711v[1];
                    if (f11 > LlmConfig.TEMPERATURE_MIN) {
                        dAtan = Math.atan((-f13) / f11) + 3.141592653589793d;
                    } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                        f10 = fArrM14711v[1];
                        if (f10 < LlmConfig.TEMPERATURE_MIN) {
                            dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                        }
                    }
                } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                    f10 = fArrM14711v[1];
                    if (f10 < LlmConfig.TEMPERATURE_MIN) {
                        dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                    }
                }
            } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                f11 = fArrM14711v[1];
                if (f11 > LlmConfig.TEMPERATURE_MIN) {
                    dAtan = Math.atan((-f13) / f11) + 3.141592653589793d;
                } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                    f10 = fArrM14711v[1];
                    if (f10 < LlmConfig.TEMPERATURE_MIN) {
                        dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                    }
                }
            } else if (f13 < LlmConfig.TEMPERATURE_MIN) {
                f10 = fArrM14711v[1];
                if (f10 < LlmConfig.TEMPERATURE_MIN) {
                    dAtan = Math.atan(f10 / f13) + 4.71238898038469d;
                }
            }
        }
        this.f15741FN = (float) dAtan;
        Log.e("GeoLocalTransform", "angle: " + ((dAtan / 3.141592653589793d) * 180.0d));
    }

    private void normalize() {
        float[] fArr = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        float[] fArr2 = new float[16];
        Matrix.invertM(fArr2, 0, this.f15742FO, 0);
        Vector4f vector4fM14819J = C3390nq.m14819J(fArr);
        vector4fM14819J.subtract(this.f15743FP);
        float[] fArr3 = new float[4];
        Matrix.multiplyMV(fArr3, 0, fArr2, 0, vector4fM14819J.toArray(), 0);
        Vector4f vector4fM14819J2 = C3390nq.m14819J(fArr3);
        vector4fM14819J2.subdivide(C3390nq.m14819J(this.f15745FR));
        vector4fM14819J2.setY(-vector4fM14819J2.getY());
        vector4fM14819J2.setX(-vector4fM14819J2.getX());
        vector4fM14819J2.add(this.f15744FQ);
        float[] fArr4 = {vector4fM14819J2.getX(), vector4fM14819J2.getY()};
        this.f15744FQ = new Vector4f(vector4fM14819J2.getX(), vector4fM14819J2.getY(), LlmConfig.TEMPERATURE_MIN, 1.0f);
        this.f15743FP = new Vector4f(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        this.f15745FR = m14709t(fArr4);
        float[] fArr5 = new float[16];
        Matrix.invertM(fArr5, 0, this.f15742FO, 0);
        float[] fArr6 = this.f15745FR;
        float[] fArr7 = new float[16];
        Matrix.multiplyMM(fArr7, 0, C3359nn.m14809a(new Vector4f(1.0f / (-fArr6[0]), 1.0f / (-fArr6[1]), 1.0f, 1.0f)), 0, fArr5, 0);
        float[] fArr8 = {fArr7[0], fArr7[1], fArr7[2], fArr7[3], fArr7[4], fArr7[5], fArr7[6], fArr7[7], fArr7[8], fArr7[9], fArr7[10], fArr7[11], this.f15744FQ.getX(), this.f15744FQ.getY(), this.f15744FQ.getZ(), 1.0f};
        this.f15747FT = fArr8;
        Matrix.invertM(this.f15746FS, 0, fArr8, 0);
    }

    /* JADX INFO: renamed from: t */
    private float[] m14709t(float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float[] fArr2 = {f10, f11};
        float[] fArr3 = {f10, f11 + 1.0f};
        float[] fArr4 = {f10 + 1.0f, f11};
        return new float[]{C3359nn.m14812d(fArr4[0], fArr4[1], fArr2[0], fArr2[1]), C3359nn.m14812d(fArr3[0], fArr3[1], fArr2[0], fArr2[1]), LlmConfig.TEMPERATURE_MIN, 1.0f};
    }

    /* JADX INFO: renamed from: u */
    private float[] m14710u(float[] fArr) {
        float fSqrt = (float) Math.sqrt(Math.pow(fArr[0], 2.0d) + Math.pow(fArr[1], 2.0d) + Math.pow(fArr[2], 2.0d) + Math.pow(fArr[3], 2.0d));
        return new float[]{fArr[0] / fSqrt, fArr[1] / fSqrt, fArr[2] / fSqrt, fArr[3] / fSqrt};
    }

    /* JADX INFO: renamed from: v */
    private float[] m14711v(float[] fArr) {
        float fSqrt = (float) Math.sqrt(Math.pow(fArr[0], 2.0d) + Math.pow(fArr[1], 2.0d));
        return new float[]{fArr[0] / fSqrt, fArr[1] / fSqrt};
    }

    /* JADX INFO: renamed from: a */
    public void m14712a(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        this.f15742FO = fArr;
        this.f15743FP = C3390nq.m14819J(fArr2);
        this.f15744FQ = C3390nq.m14819J(fArr3);
        this.f15745FR = fArr4;
        normalize();
        m14708iv();
    }

    /* JADX INFO: renamed from: q */
    public void m14713q(float[] fArr) {
        this.f15746FS = fArr;
        Matrix.invertM(this.f15747FT, 0, fArr, 0);
        m14708iv();
    }

    /* JADX INFO: renamed from: r */
    public float[] m14714r(float[] fArr) {
        float[] fArr2 = {fArr[0], fArr[1], LlmConfig.TEMPERATURE_MIN, 1.0f};
        float[] fArr3 = this.f15746FS;
        double[] dArr = {fArr3[0], fArr3[1], fArr3[2], fArr3[3], fArr3[4], fArr3[5], fArr3[6], fArr3[7], fArr3[8], fArr3[9], fArr3[10], fArr3[11], fArr3[12], fArr3[13], fArr3[14], fArr3[15]};
        Vector4f vector4fM14819J = C3390nq.m14819J(fArr2);
        C3360no.m14814a(dArr, vector4fM14819J);
        return vector4fM14819J.toArray();
    }

    /* JADX INFO: renamed from: s */
    public float[] m14715s(float[] fArr) {
        float[] fArr2 = new float[4];
        Matrix.multiplyMV(fArr2, 0, this.f15747FT, 0, fArr, 0);
        return new float[]{fArr2[0], fArr2[1]};
    }
}
