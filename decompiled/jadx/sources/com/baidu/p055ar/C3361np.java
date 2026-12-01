package com.baidu.p055ar;

import com.baidu.p055ar.arplay.representation.Matrix;
import com.baidu.p055ar.arplay.representation.Quaternion;
import com.baidu.p055ar.arplay.representation.Vector4f;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.ar.np */
/* JADX INFO: loaded from: classes.dex */
public class C3361np {
    /* JADX INFO: renamed from: a */
    public static double m14816a(double d10, double d11) {
        C3351nf c3351nf = new C3351nf(d10, d11);
        if ((c3351nf.m14773iN() == 0.0d && c3351nf.m14774iO() == 0.0d) || (c3351nf.m14773iN() == 0.0d && c3351nf.m14774iO() > 0.0d)) {
            return 0.0d;
        }
        if (c3351nf.m14773iN() == 0.0d && c3351nf.m14774iO() < 0.0d) {
            return 180.0d;
        }
        if (c3351nf.m14774iO() == 0.0d && c3351nf.m14773iN() > 0.0d) {
            return 90.0d;
        }
        if (c3351nf.m14774iO() == 0.0d && c3351nf.m14773iN() < 0.0d) {
            return 270.0d;
        }
        if (c3351nf.m14773iN() > 0.0d && c3351nf.m14774iO() > 0.0d) {
            return (Math.atan(c3351nf.m14773iN() / c3351nf.m14774iO()) / 3.141592653589793d) * 180.0d;
        }
        if (c3351nf.m14773iN() > 0.0d && c3351nf.m14774iO() < 0.0d) {
            return ((Math.atan((-c3351nf.m14774iO()) / c3351nf.m14773iN()) / 3.141592653589793d) * 180.0d) + 90.0d;
        }
        if (c3351nf.m14773iN() < 0.0d && c3351nf.m14774iO() < 0.0d) {
            return ((Math.atan(c3351nf.m14773iN() / c3351nf.m14774iO()) / 3.141592653589793d) * 180.0d) + 180.0d;
        }
        if (c3351nf.m14773iN() >= 0.0d || c3351nf.m14774iO() <= 0.0d) {
            return 0.0d;
        }
        return ((Math.atan(c3351nf.m14774iO() / (-c3351nf.m14773iN())) / 3.141592653589793d) * 180.0d) + 270.0d;
    }

    /* JADX INFO: renamed from: a */
    public static Vector4f m14817a(double d10, double d11, int i10) throws Throwable {
        double dM14816a = m14816a(d10, d11);
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        Matrix.rotateM(fArr, 0, (float) (-dM14816a), LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        Quaternion quaternion = new Quaternion();
        if (i10 == 1) {
            float[] fArr2 = new float[16];
            Matrix.setIdentityM(fArr2, 0);
            Matrix.rotateM(fArr2, 0, -90.0f, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN);
            float[] fArr3 = new float[16];
            Matrix.setIdentityM(fArr3, 0);
            Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
            quaternion.setRowMajor(fArr3);
        } else {
            quaternion.setRowMajor(fArr);
        }
        return new Vector4f(quaternion.getX(), quaternion.getY(), quaternion.getZ(), quaternion.getW());
    }
}
