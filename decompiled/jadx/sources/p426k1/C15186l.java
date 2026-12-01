package p426k1;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: k1.l */
/* JADX INFO: loaded from: classes.dex */
public final class C15186l {

    /* JADX INFO: renamed from: k */
    public static final C15186l f81996k = m78432k(C15176b.f81961c, (float) ((((double) C15176b.m78347h(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* JADX INFO: renamed from: a */
    public final float f81997a;

    /* JADX INFO: renamed from: b */
    public final float f81998b;

    /* JADX INFO: renamed from: c */
    public final float f81999c;

    /* JADX INFO: renamed from: d */
    public final float f82000d;

    /* JADX INFO: renamed from: e */
    public final float f82001e;

    /* JADX INFO: renamed from: f */
    public final float f82002f;

    /* JADX INFO: renamed from: g */
    public final float[] f82003g;

    /* JADX INFO: renamed from: h */
    public final float f82004h;

    /* JADX INFO: renamed from: i */
    public final float f82005i;

    /* JADX INFO: renamed from: j */
    public final float f82006j;

    public C15186l(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f82002f = f10;
        this.f81997a = f11;
        this.f81998b = f12;
        this.f81999c = f13;
        this.f82000d = f14;
        this.f82001e = f15;
        this.f82003g = fArr;
        this.f82004h = f16;
        this.f82005i = f17;
        this.f82006j = f18;
    }

    /* JADX INFO: renamed from: k */
    public static C15186l m78432k(float[] fArr, float f10, float f11, float f12, boolean z10) {
        float[][] fArr2 = C15176b.f81959a;
        float f13 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f14 = fArr3[0] * f13;
        float f15 = fArr[1];
        float f16 = f14 + (fArr3[1] * f15);
        float f17 = fArr[2];
        float f18 = f16 + (fArr3[2] * f17);
        float[] fArr4 = fArr2[1];
        float f19 = (fArr4[0] * f13) + (fArr4[1] * f15) + (fArr4[2] * f17);
        float[] fArr5 = fArr2[2];
        float f20 = (f13 * fArr5[0]) + (f15 * fArr5[1]) + (f17 * fArr5[2]);
        float f21 = (f12 / 10.0f) + 0.8f;
        float fM78343d = ((double) f21) >= 0.9d ? C15176b.m78343d(0.59f, 0.69f, (f21 - 0.9f) * 10.0f) : C15176b.m78343d(0.525f, 0.59f, (f21 - 0.8f) * 10.0f);
        float fExp = z10 ? 1.0f : (1.0f - (((float) Math.exp(((-f10) - 42.0f) / 92.0f)) * 0.2777778f)) * f21;
        double d10 = fExp;
        if (d10 > 1.0d) {
            fExp = 1.0f;
        } else if (d10 < 0.0d) {
            fExp = LlmConfig.TEMPERATURE_MIN;
        }
        float[] fArr6 = {(((100.0f / f18) * fExp) + 1.0f) - fExp, (((100.0f / f19) * fExp) + 1.0f) - fExp, (((100.0f / f20) * fExp) + 1.0f) - fExp};
        float f22 = 1.0f / ((5.0f * f10) + 1.0f);
        float f23 = f22 * f22 * f22 * f22;
        float f24 = 1.0f - f23;
        float fCbrt = (f23 * f10) + (0.1f * f24 * f24 * ((float) Math.cbrt(((double) f10) * 5.0d)));
        float fM78347h = C15176b.m78347h(f11) / fArr[1];
        double d11 = fM78347h;
        float fSqrt = ((float) Math.sqrt(d11)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d11, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f18)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f19)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f20)) / 100.0d, 0.42d)};
        float f25 = fArr7[0];
        float f26 = (f25 * 400.0f) / (f25 + 27.13f);
        float f27 = fArr7[1];
        float f28 = (f27 * 400.0f) / (f27 + 27.13f);
        float f29 = fArr7[2];
        float[] fArr8 = {f26, f28, (400.0f * f29) / (f29 + 27.13f)};
        return new C15186l(fM78347h, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fM78343d, f21, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    /* JADX INFO: renamed from: a */
    public float m78433a() {
        return this.f81997a;
    }

    /* JADX INFO: renamed from: b */
    public float m78434b() {
        return this.f82000d;
    }

    /* JADX INFO: renamed from: c */
    public float m78435c() {
        return this.f82004h;
    }

    /* JADX INFO: renamed from: d */
    public float m78436d() {
        return this.f82005i;
    }

    /* JADX INFO: renamed from: e */
    public float m78437e() {
        return this.f82002f;
    }

    /* JADX INFO: renamed from: f */
    public float m78438f() {
        return this.f81998b;
    }

    /* JADX INFO: renamed from: g */
    public float m78439g() {
        return this.f82001e;
    }

    /* JADX INFO: renamed from: h */
    public float m78440h() {
        return this.f81999c;
    }

    /* JADX INFO: renamed from: i */
    public float[] m78441i() {
        return this.f82003g;
    }

    /* JADX INFO: renamed from: j */
    public float m78442j() {
        return this.f82006j;
    }
}
