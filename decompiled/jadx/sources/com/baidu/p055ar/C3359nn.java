package com.baidu.p055ar;

import android.opengl.Matrix;
import android.util.Log;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.ar.nn */
/* JADX INFO: loaded from: classes.dex */
public class C3359nn {
    /* JADX INFO: renamed from: G */
    public static float[] m14806G(float[] fArr) {
        fArr[12] = 0.0f;
        fArr[13] = 0.0f;
        fArr[14] = 0.0f;
        fArr[15] = 1.0f;
        return fArr;
    }

    /* JADX INFO: renamed from: H */
    public static Vector4f m14807H(float[] fArr) {
        return new Vector4f(fArr[12], fArr[13], fArr[14], LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: I */
    public static double m14808I(float[] fArr) {
        float[] fArrM14806G = m14806G(fArr);
        Log.e("GeoLocalTransform", "rotate：" + Arrays.toString(fArrM14806G));
        float[] fArr2 = new float[4];
        Matrix.multiplyMV(fArr2, 0, fArrM14806G, 0, new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, 1.0f}, 0);
        Vector4f vector4fM14819J = C3390nq.m14819J(fArr2);
        Log.e("GeoLocalTransform", "vector：" + Arrays.toString(vector4fM14819J.toArray()));
        if (vector4fM14819J.getX() == LlmConfig.TEMPERATURE_MIN && vector4fM14819J.getY() < LlmConfig.TEMPERATURE_MIN) {
            return 0.0d;
        }
        if (vector4fM14819J.getX() == LlmConfig.TEMPERATURE_MIN && vector4fM14819J.getY() > LlmConfig.TEMPERATURE_MIN) {
            return 3.141592653589793d;
        }
        if (vector4fM14819J.getX() > LlmConfig.TEMPERATURE_MIN && vector4fM14819J.getY() == LlmConfig.TEMPERATURE_MIN) {
            return 1.5707963267948966d;
        }
        if (vector4fM14819J.getX() < LlmConfig.TEMPERATURE_MIN && vector4fM14819J.getY() == LlmConfig.TEMPERATURE_MIN) {
            return 4.71238898038469d;
        }
        if (vector4fM14819J.getX() > LlmConfig.TEMPERATURE_MIN && vector4fM14819J.getY() < LlmConfig.TEMPERATURE_MIN) {
            return Math.atan(vector4fM14819J.getX() / (-vector4fM14819J.getY()));
        }
        if (vector4fM14819J.getX() > LlmConfig.TEMPERATURE_MIN && vector4fM14819J.getY() > LlmConfig.TEMPERATURE_MIN) {
            return Math.atan(vector4fM14819J.getY() / vector4fM14819J.getX()) + 1.5707963267948966d;
        }
        if (vector4fM14819J.getX() < LlmConfig.TEMPERATURE_MIN && vector4fM14819J.getY() > LlmConfig.TEMPERATURE_MIN) {
            return Math.atan((-vector4fM14819J.getX()) / vector4fM14819J.getY()) + 3.141592653589793d;
        }
        if (vector4fM14819J.getX() >= LlmConfig.TEMPERATURE_MIN || vector4fM14819J.getY() >= LlmConfig.TEMPERATURE_MIN) {
            return 0.0d;
        }
        return Math.atan(vector4fM14819J.getY() / vector4fM14819J.getX()) + 4.71238898038469d;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m14809a(Vector4f vector4f) {
        return new float[]{vector4f.getX(), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, vector4f.getY(), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, vector4f.getZ(), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
    }

    /* JADX INFO: renamed from: b */
    public static Vector4f m14811b(Vector4f vector4f) {
        return new Vector4f(-vector4f.getX(), -vector4f.getY(), -vector4f.getZ(), -vector4f.getW());
    }

    /* JADX INFO: renamed from: d */
    public static float m14812d(float f10, float f11, float f12, float f13) {
        float f14 = (float) ((((double) f11) * 3.141592653589793d) / 180.0d);
        float f15 = (float) ((((double) f13) * 3.141592653589793d) / 180.0d);
        return Math.round((((float) (Math.asin(Math.sqrt(Math.pow(Math.sin((f14 - f15) / 2.0f), 2.0d) + ((Math.cos(f14) * Math.cos(f15)) * Math.pow(Math.sin(((float) ((((double) (f10 - f12)) * 3.141592653589793d) / 180.0d)) / 2.0f), 2.0d)))) * 2.0d)) * 6378137.0f) * 10000.0f) / 10000.0f;
    }

    /* JADX INFO: renamed from: e */
    public static float[] m14813e(float[] fArr, float[] fArr2) {
        float[] fArr3 = {fArr2[0], fArr2[1], fArr2[2], fArr2[3], fArr2[4], fArr2[5], fArr2[6], fArr2[7], fArr2[8], fArr2[9], fArr2[10], fArr2[11], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        float[] fArr4 = {fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7], fArr[8], fArr[9], fArr[10], fArr[11], LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
        float[] fArr5 = new float[16];
        Matrix.invertM(fArr5, 0, fArr3, 0);
        float[] fArr6 = new float[16];
        Matrix.multiplyMM(fArr6, 0, fArr4, 0, fArr5, 0);
        return fArr6;
    }

    /* JADX INFO: renamed from: b */
    public static double m14810b(double d10) {
        while (d10 > 360.0d) {
            d10 -= 360.0d;
        }
        while (d10 < 0.0d) {
            d10 += 360.0d;
        }
        return d10;
    }
}
