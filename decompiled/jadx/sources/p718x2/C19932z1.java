package p718x2;

import android.graphics.Matrix;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import java.util.List;
import kg.AbstractC15407z;
import p631t2.C18598a;
import p631t2.C18617j0;

/* JADX INFO: renamed from: x2.z1 */
/* JADX INFO: loaded from: classes.dex */
public final class C19932z1 {

    /* JADX INFO: renamed from: a */
    public static final float[][] f98831a = {new float[]{1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{-1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{LlmConfig.TEMPERATURE_MIN, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f}, new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, -1.0f, 1.0f}};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static AbstractC15407z<float[]> m94558a(AbstractC15407z<float[]> abstractC15407z) {
        C18598a.m90013b(abstractC15407z.size() >= 3, "A polygon must have at least 3 vertices.");
        AbstractC15407z.a aVarM79745k = new AbstractC15407z.a().m79745k(abstractC15407z);
        float[][] fArr = f98831a;
        int length = fArr.length;
        int i10 = 0;
        while (i10 < length) {
            float[] fArr2 = fArr[i10];
            AbstractC15407z abstractC15407zM79747m = aVarM79745k.m79747m();
            AbstractC15407z.a aVar = new AbstractC15407z.a();
            for (int i11 = 0; i11 < abstractC15407zM79747m.size(); i11++) {
                float[] fArr3 = (float[]) abstractC15407zM79747m.get(i11);
                float[] fArr4 = (float[]) abstractC15407zM79747m.get(((abstractC15407zM79747m.size() + i11) - 1) % abstractC15407zM79747m.size());
                if (m94563f(fArr3, fArr2)) {
                    if (!m94563f(fArr4, fArr2)) {
                        float[] fArrM94559b = m94559b(fArr2, fArr2, fArr4, fArr3);
                        if (!Arrays.equals(fArr3, fArrM94559b)) {
                            aVar.mo79454a(fArrM94559b);
                        }
                    }
                    aVar.mo79454a(fArr3);
                } else if (m94563f(fArr4, fArr2)) {
                    float[] fArrM94559b2 = m94559b(fArr2, fArr2, fArr4, fArr3);
                    if (!Arrays.equals(fArr4, fArrM94559b2)) {
                        aVar.mo79454a(fArrM94559b2);
                    }
                }
            }
            i10++;
            aVarM79745k = aVar;
        }
        return aVarM79745k.m79747m();
    }

    /* JADX INFO: renamed from: b */
    public static float[] m94559b(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4) {
        C18598a.m90013b(fArr2.length == 4, "Expecting 4 plane parameters");
        float f10 = fArr[0];
        float f11 = fArr3[0];
        float f12 = fArr2[0];
        float f13 = fArr[1];
        float f14 = fArr3[1];
        float f15 = fArr2[1];
        float f16 = fArr[2];
        float f17 = fArr3[2];
        float f18 = fArr2[2];
        float f19 = ((f10 - f11) * f12) + ((f13 - f14) * f15) + ((f16 - f17) * f18);
        float f20 = fArr4[0];
        float f21 = (f20 - f11) * f12;
        float f22 = fArr4[1];
        float f23 = fArr4[2];
        float f24 = f19 / ((f21 + ((f22 - f14) * f15)) + ((f23 - f17) * f18));
        return new float[]{f11 + ((f20 - f11) * f24), f14 + ((f22 - f14) * f24), f17 + ((f23 - f17) * f24), 1.0f};
    }

    /* JADX INFO: renamed from: c */
    public static C18617j0 m94560c(int i10, int i11, List<InterfaceC19924x1> list) {
        C18598a.m90013b(i10 > 0, "inputWidth must be positive");
        C18598a.m90013b(i11 > 0, "inputHeight must be positive");
        C18617j0 c18617j0 = new C18617j0(i10, i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            c18617j0 = list.get(i12).mo5744d(c18617j0.m90172b(), c18617j0.m90171a());
        }
        return c18617j0;
    }

    /* JADX INFO: renamed from: d */
    public static float[] m94561d(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float[] fArrM94562e = m94562e(fArr);
        float[] fArr2 = new float[16];
        android.opengl.Matrix.transposeM(fArr2, 0, fArrM94562e, 0);
        return fArr2;
    }

    /* JADX INFO: renamed from: e */
    public static float[] m94562e(float[] fArr) {
        float[] fArr2 = new float[16];
        fArr2[10] = 1.0f;
        int i10 = 0;
        while (i10 < 3) {
            int i11 = 0;
            while (i11 < 3) {
                fArr2[((i10 == 2 ? 3 : i10) * 4) + (i11 == 2 ? 3 : i11)] = fArr[(i10 * 3) + i11];
                i11++;
            }
            i10++;
        }
        return fArr2;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m94563f(float[] fArr, float[] fArr2) {
        C18598a.m90013b(fArr2.length == 4, "Expecting 4 plane parameters");
        return ((fArr2[0] * fArr[0]) + (fArr2[1] * fArr[1])) + (fArr2[2] * fArr[2]) <= fArr2[3];
    }

    /* JADX INFO: renamed from: g */
    public static AbstractC15407z<float[]> m94564g(float[] fArr, AbstractC15407z<float[]> abstractC15407z) {
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        int i10 = 0;
        while (i10 < abstractC15407z.size()) {
            float[] fArr2 = new float[4];
            float[] fArr3 = fArr;
            android.opengl.Matrix.multiplyMV(fArr2, 0, fArr3, 0, abstractC15407z.get(i10), 0);
            float f10 = fArr2[0];
            float f11 = fArr2[3];
            fArr2[0] = f10 / f11;
            fArr2[1] = fArr2[1] / f11;
            fArr2[2] = fArr2[2] / f11;
            fArr2[3] = 1.0f;
            aVar.mo79454a(fArr2);
            i10++;
            fArr = fArr3;
        }
        return aVar.m79747m();
    }
}
