package androidx.media3.effect;

import android.graphics.Matrix;
import com.zijun.voicelib.llm.LlmConfig;
import p631t2.C18598a;
import p631t2.C18617j0;
import p718x2.InterfaceC19928y1;

/* JADX INFO: renamed from: androidx.media3.effect.n */
/* JADX INFO: loaded from: classes.dex */
public final class C1089n implements InterfaceC19928y1 {

    /* JADX INFO: renamed from: a */
    public final float f4998a;

    /* JADX INFO: renamed from: b */
    public final float f4999b;

    /* JADX INFO: renamed from: c */
    public final float f5000c;

    /* JADX INFO: renamed from: d */
    public final Matrix f5001d;

    /* JADX INFO: renamed from: e */
    public Matrix f5002e;

    /* JADX INFO: renamed from: androidx.media3.effect.n$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public float f5003a = 1.0f;

        /* JADX INFO: renamed from: b */
        public float f5004b = 1.0f;

        /* JADX INFO: renamed from: c */
        public float f5005c = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: a */
        public C1089n m5747a() {
            return new C1089n(this.f5003a, this.f5004b, this.f5005c);
        }

        /* JADX INFO: renamed from: b */
        public b m5748b(float f10) {
            float f11 = f10 % 360.0f;
            this.f5005c = f11;
            if (f11 < LlmConfig.TEMPERATURE_MIN) {
                this.f5005c = f11 + 360.0f;
            }
            return this;
        }
    }

    public C1089n(float f10, float f11, float f12) {
        this.f4998a = f10;
        this.f4999b = f11;
        this.f5000c = f12;
        Matrix matrix = new Matrix();
        this.f5001d = matrix;
        matrix.postScale(f10, f11);
        matrix.postRotate(f12);
    }

    @Override // p718x2.InterfaceC19924x1
    /* JADX INFO: renamed from: d */
    public C18617j0 mo5744d(int i10, int i11) {
        C18598a.m90013b(i10 > 0, "inputWidth must be positive");
        C18598a.m90013b(i11 > 0, "inputHeight must be positive");
        this.f5002e = new Matrix(this.f5001d);
        if (this.f5001d.isIdentity()) {
            return new C18617j0(i10, i11);
        }
        float f10 = i10;
        float f11 = i11;
        float f12 = f10 / f11;
        this.f5002e.preScale(f12, 1.0f);
        this.f5002e.postScale(1.0f / f12, 1.0f);
        float[][] fArr = {new float[]{-1.0f, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{-1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{1.0f, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}, new float[]{1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f}};
        float fMax = Float.MIN_VALUE;
        float fMin = Float.MAX_VALUE;
        float fMin2 = Float.MAX_VALUE;
        float fMax2 = Float.MIN_VALUE;
        for (int i12 = 0; i12 < 4; i12++) {
            float[] fArr2 = fArr[i12];
            this.f5002e.mapPoints(fArr2);
            fMin = Math.min(fMin, fArr2[0]);
            fMax = Math.max(fMax, fArr2[0]);
            fMin2 = Math.min(fMin2, fArr2[1]);
            fMax2 = Math.max(fMax2, fArr2[1]);
        }
        float f13 = (fMax - fMin) / 2.0f;
        float f14 = (fMax2 - fMin2) / 2.0f;
        this.f5002e.postScale(1.0f / f13, 1.0f / f14);
        return new C18617j0(Math.round(f10 * f13), Math.round(f11 * f14));
    }

    @Override // p718x2.InterfaceC19920w1
    /* JADX INFO: renamed from: g */
    public boolean mo5745g(int i10, int i11) {
        C18617j0 c18617j0Mo5744d = mo5744d(i10, i11);
        return ((Matrix) C18598a.m90020i(this.f5002e)).isIdentity() && i10 == c18617j0Mo5744d.m90172b() && i11 == c18617j0Mo5744d.m90171a();
    }

    @Override // p718x2.InterfaceC19928y1
    /* JADX INFO: renamed from: h */
    public Matrix mo5746h(long j10) {
        return (Matrix) C18598a.m90021j(this.f5002e, "configure must be called first");
    }
}
