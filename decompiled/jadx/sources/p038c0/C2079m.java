package p038c0;

import android.opengl.Matrix;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: c0.m */
/* JADX INFO: loaded from: classes.dex */
public final class C2079m {

    /* JADX INFO: renamed from: a */
    public static final float[] f9555a = new float[16];

    /* JADX INFO: renamed from: a */
    public static void m8927a(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, -f10, -f11, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: b */
    public static void m8928b(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, f10, f11, LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: c */
    public static void m8929c(float[] fArr, float f10, float f11, float f12) {
        m8928b(fArr, f11, f12);
        Matrix.rotateM(fArr, 0, f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        m8927a(fArr, f11, f12);
    }

    /* JADX INFO: renamed from: d */
    public static void m8930d(float[] fArr, float f10) {
        m8928b(fArr, LlmConfig.TEMPERATURE_MIN, f10);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        m8927a(fArr, LlmConfig.TEMPERATURE_MIN, f10);
    }
}
