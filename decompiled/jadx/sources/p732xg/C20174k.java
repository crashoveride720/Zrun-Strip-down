package p732xg;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: xg.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C20174k {

    /* JADX INFO: renamed from: a */
    public final float f99858a;

    /* JADX INFO: renamed from: b */
    public final float f99859b;

    /* JADX INFO: renamed from: c */
    public final float f99860c;

    /* JADX INFO: renamed from: d */
    public final float f99861d;

    /* JADX INFO: renamed from: e */
    public final float f99862e;

    /* JADX INFO: renamed from: f */
    public final float f99863f;

    /* JADX INFO: renamed from: g */
    public final float f99864g;

    /* JADX INFO: renamed from: h */
    public final float f99865h;

    /* JADX INFO: renamed from: i */
    public final float f99866i;

    public C20174k(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f99858a = f10;
        this.f99859b = f13;
        this.f99860c = f16;
        this.f99861d = f11;
        this.f99862e = f14;
        this.f99863f = f17;
        this.f99864g = f12;
        this.f99865h = f15;
        this.f99866i = f18;
    }

    /* JADX INFO: renamed from: b */
    public static C20174k m95461b(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) {
        return m95463d(f18, f19, f20, f21, f22, f23, f24, f25).m95465e(m95462c(f10, f11, f12, f13, f14, f15, f16, f17));
    }

    /* JADX INFO: renamed from: c */
    public static C20174k m95462c(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        return m95463d(f10, f11, f12, f13, f14, f15, f16, f17).m95464a();
    }

    /* JADX INFO: renamed from: d */
    public static C20174k m95463d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        float f18 = ((f10 - f12) + f14) - f16;
        float f19 = ((f11 - f13) + f15) - f17;
        if (f18 == LlmConfig.TEMPERATURE_MIN && f19 == LlmConfig.TEMPERATURE_MIN) {
            return new C20174k(f12 - f10, f14 - f12, f10, f13 - f11, f15 - f13, f11, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f);
        }
        float f20 = f12 - f14;
        float f21 = f16 - f14;
        float f22 = f13 - f15;
        float f23 = f17 - f15;
        float f24 = (f20 * f23) - (f21 * f22);
        float f25 = ((f23 * f18) - (f21 * f19)) / f24;
        float f26 = ((f20 * f19) - (f18 * f22)) / f24;
        return new C20174k((f12 - f10) + (f25 * f12), (f16 - f10) + (f26 * f16), f10, (f13 - f11) + (f25 * f13), (f17 - f11) + (f26 * f17), f11, f25, f26, 1.0f);
    }

    /* JADX INFO: renamed from: a */
    public C20174k m95464a() {
        float f10 = this.f99862e;
        float f11 = this.f99866i;
        float f12 = this.f99863f;
        float f13 = this.f99865h;
        float f14 = (f10 * f11) - (f12 * f13);
        float f15 = this.f99864g;
        float f16 = this.f99861d;
        float f17 = (f12 * f15) - (f16 * f11);
        float f18 = (f16 * f13) - (f10 * f15);
        float f19 = this.f99860c;
        float f20 = this.f99859b;
        float f21 = (f19 * f13) - (f20 * f11);
        float f22 = this.f99858a;
        return new C20174k(f14, f17, f18, f21, (f11 * f22) - (f19 * f15), (f15 * f20) - (f13 * f22), (f20 * f12) - (f19 * f10), (f19 * f16) - (f12 * f22), (f22 * f10) - (f20 * f16));
    }

    /* JADX INFO: renamed from: e */
    public C20174k m95465e(C20174k c20174k) {
        float f10 = this.f99858a;
        float f11 = c20174k.f99858a;
        float f12 = this.f99861d;
        float f13 = c20174k.f99859b;
        float f14 = this.f99864g;
        float f15 = c20174k.f99860c;
        float f16 = (f10 * f11) + (f12 * f13) + (f14 * f15);
        float f17 = c20174k.f99861d;
        float f18 = c20174k.f99862e;
        float f19 = c20174k.f99863f;
        float f20 = (f10 * f17) + (f12 * f18) + (f14 * f19);
        float f21 = c20174k.f99864g;
        float f22 = c20174k.f99865h;
        float f23 = c20174k.f99866i;
        float f24 = (f10 * f21) + (f12 * f22) + (f14 * f23);
        float f25 = this.f99859b;
        float f26 = this.f99862e;
        float f27 = (f25 * f11) + (f26 * f13);
        float f28 = this.f99865h;
        float f29 = f27 + (f28 * f15);
        float f30 = (f25 * f17) + (f26 * f18) + (f28 * f19);
        float f31 = (f25 * f21) + (f26 * f22) + (f28 * f23);
        float f32 = this.f99860c;
        float f33 = f11 * f32;
        float f34 = this.f99863f;
        float f35 = f33 + (f13 * f34);
        float f36 = this.f99866i;
        return new C20174k(f16, f20, f24, f29, f30, f31, f35 + (f15 * f36), (f32 * f17) + (f18 * f34) + (f19 * f36), (f32 * f21) + (f34 * f22) + (f36 * f23));
    }

    /* JADX INFO: renamed from: f */
    public void m95466f(float[] fArr) {
        float f10 = this.f99858a;
        float f11 = this.f99859b;
        float f12 = this.f99860c;
        float f13 = this.f99861d;
        float f14 = this.f99862e;
        float f15 = this.f99863f;
        float f16 = this.f99864g;
        float f17 = this.f99865h;
        float f18 = this.f99866i;
        int length = fArr.length - 1;
        for (int i10 = 0; i10 < length; i10 += 2) {
            float f19 = fArr[i10];
            int i11 = i10 + 1;
            float f20 = fArr[i11];
            float f21 = (f12 * f19) + (f15 * f20) + f18;
            fArr[i10] = (((f10 * f19) + (f13 * f20)) + f16) / f21;
            fArr[i11] = (((f19 * f11) + (f20 * f14)) + f17) / f21;
        }
    }
}
