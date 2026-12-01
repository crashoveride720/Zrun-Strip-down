package p495nd;

import android.opengl.Matrix;
import com.zijun.voicelib.llm.LlmConfig;
import p456ld.C15695i0;

/* JADX INFO: renamed from: nd.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C16452c {

    /* JADX INFO: renamed from: a */
    public final float[] f85856a = new float[16];

    /* JADX INFO: renamed from: b */
    public final float[] f85857b = new float[16];

    /* JADX INFO: renamed from: c */
    public final C15695i0<float[]> f85858c = new C15695i0<>();

    /* JADX INFO: renamed from: d */
    public boolean f85859d;

    /* JADX INFO: renamed from: a */
    public static void m82715a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr2[10];
        fArr[0] = f12 / fSqrt;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12 / fSqrt;
    }

    /* JADX INFO: renamed from: b */
    public static void m82716b(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != LlmConfig.TEMPERATURE_MIN) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m82717c(float[] fArr, long j10) {
        float[] fArrM80539j = this.f85858c.m80539j(j10);
        if (fArrM80539j == null) {
            return false;
        }
        m82716b(this.f85857b, fArrM80539j);
        if (!this.f85859d) {
            m82715a(this.f85856a, this.f85857b);
            this.f85859d = true;
        }
        Matrix.multiplyMM(fArr, 0, this.f85856a, 0, this.f85857b, 0);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m82718d() {
        this.f85858c.m80533c();
        this.f85859d = false;
    }

    /* JADX INFO: renamed from: e */
    public void m82719e(long j10, float[] fArr) {
        this.f85858c.m80531a(j10, fArr);
    }
}
