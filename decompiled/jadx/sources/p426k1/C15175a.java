package p426k1;

import com.zijun.voicelib.llm.LlmConfig;
import p447l1.C15608c;

/* JADX INFO: renamed from: k1.a */
/* JADX INFO: loaded from: classes.dex */
public class C15175a {

    /* JADX INFO: renamed from: a */
    public final float f81950a;

    /* JADX INFO: renamed from: b */
    public final float f81951b;

    /* JADX INFO: renamed from: c */
    public final float f81952c;

    /* JADX INFO: renamed from: d */
    public final float f81953d;

    /* JADX INFO: renamed from: e */
    public final float f81954e;

    /* JADX INFO: renamed from: f */
    public final float f81955f;

    /* JADX INFO: renamed from: g */
    public final float f81956g;

    /* JADX INFO: renamed from: h */
    public final float f81957h;

    /* JADX INFO: renamed from: i */
    public final float f81958i;

    public C15175a(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        this.f81950a = f10;
        this.f81951b = f11;
        this.f81952c = f12;
        this.f81953d = f13;
        this.f81954e = f14;
        this.f81955f = f15;
        this.f81956g = f16;
        this.f81957h = f17;
        this.f81958i = f18;
    }

    /* JADX INFO: renamed from: b */
    public static C15175a m78324b(float f10, float f11, float f12) {
        float f13 = 100.0f;
        float f14 = 1000.0f;
        float f15 = 0.0f;
        C15175a c15175a = null;
        float f16 = 1000.0f;
        while (Math.abs(f15 - f13) > 0.01f) {
            float f17 = ((f13 - f15) / 2.0f) + f15;
            int iM78339p = m78327e(f17, f11, f10).m78339p();
            float fM78341b = C15176b.m78341b(iM78339p);
            float fAbs = Math.abs(f12 - fM78341b);
            if (fAbs < 0.2f) {
                C15175a c15175aM78325c = m78325c(iM78339p);
                float fM78331a = c15175aM78325c.m78331a(m78327e(c15175aM78325c.m78336k(), c15175aM78325c.m78334i(), f10));
                if (fM78331a <= 1.0f) {
                    c15175a = c15175aM78325c;
                    f14 = fAbs;
                    f16 = fM78331a;
                }
            }
            if (f14 == LlmConfig.TEMPERATURE_MIN && f16 == LlmConfig.TEMPERATURE_MIN) {
                return c15175a;
            }
            if (fM78341b < f12) {
                f15 = f17;
            } else {
                f13 = f17;
            }
        }
        return c15175a;
    }

    /* JADX INFO: renamed from: c */
    public static C15175a m78325c(int i10) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        m78326d(i10, C15186l.f81996k, fArr, fArr2);
        return new C15175a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    /* JADX INFO: renamed from: d */
    public static void m78326d(int i10, C15186l c15186l, float[] fArr, float[] fArr2) {
        C15176b.m78345f(i10, fArr2);
        float[][] fArr3 = C15176b.f81959a;
        float f10 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f11 = fArr4[0] * f10;
        float f12 = fArr2[1];
        float f13 = f11 + (fArr4[1] * f12);
        float f14 = fArr2[2];
        float f15 = f13 + (fArr4[2] * f14);
        float[] fArr5 = fArr3[1];
        float f16 = (fArr5[0] * f10) + (fArr5[1] * f12) + (fArr5[2] * f14);
        float[] fArr6 = fArr3[2];
        float f17 = (f10 * fArr6[0]) + (f12 * fArr6[1]) + (f14 * fArr6[2]);
        float f18 = c15186l.m78441i()[0] * f15;
        float f19 = c15186l.m78441i()[1] * f16;
        float f20 = c15186l.m78441i()[2] * f17;
        float fPow = (float) Math.pow(((double) (c15186l.m78435c() * Math.abs(f18))) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow(((double) (c15186l.m78435c() * Math.abs(f19))) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow(((double) (c15186l.m78435c() * Math.abs(f20))) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f18) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f19) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f20) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d10 = fSignum3;
        float f21 = ((float) (((((double) fSignum) * 11.0d) + (((double) fSignum2) * (-12.0d))) + d10)) / 11.0f;
        float f22 = ((float) (((double) (fSignum + fSignum2)) - (d10 * 2.0d))) / 9.0f;
        float f23 = fSignum2 * 20.0f;
        float f24 = (((fSignum * 20.0f) + f23) + (21.0f * fSignum3)) / 20.0f;
        float f25 = (((fSignum * 40.0f) + f23) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f22, f21)) * 180.0f) / 3.1415927f;
        if (fAtan2 < LlmConfig.TEMPERATURE_MIN) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f26 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f25 * c15186l.m78438f()) / c15186l.m78433a(), c15186l.m78434b() * c15186l.m78442j())) * 100.0f;
        float fM78434b = (4.0f / c15186l.m78434b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (c15186l.m78433a() + 4.0f) * c15186l.m78436d();
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c15186l.m78437e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos(((((double) (((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2)) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c15186l.m78439g()) * c15186l.m78440h()) * ((float) Math.sqrt((f21 * f21) + (f22 * f22)))) / (f24 + 0.305f), 0.9d));
        float fSqrt = ((float) Math.sqrt(((double) fPow4) / 100.0d)) * fPow5;
        float fM78436d = c15186l.m78436d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((fPow5 * c15186l.m78434b()) / (c15186l.m78433a() + 4.0f))) * 50.0f;
        float f27 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fM78436d) + 1.0f)) * 43.85965f;
        double d11 = f26;
        float fCos = ((float) Math.cos(d11)) * fLog;
        float fSin = fLog * ((float) Math.sin(d11));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fM78434b;
            fArr[2] = fM78436d;
            fArr[3] = fSqrt2;
            fArr[4] = f27;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    /* JADX INFO: renamed from: e */
    public static C15175a m78327e(float f10, float f11, float f12) {
        return m78328f(f10, f11, f12, C15186l.f81996k);
    }

    /* JADX INFO: renamed from: f */
    public static C15175a m78328f(float f10, float f11, float f12, C15186l c15186l) {
        double d10 = ((double) f10) / 100.0d;
        float fM78434b = (4.0f / c15186l.m78434b()) * ((float) Math.sqrt(d10)) * (c15186l.m78433a() + 4.0f) * c15186l.m78436d();
        float fM78436d = c15186l.m78436d() * f11;
        float fSqrt = ((float) Math.sqrt(((f11 / ((float) Math.sqrt(d10))) * c15186l.m78434b()) / (c15186l.m78433a() + 4.0f))) * 50.0f;
        float f13 = (1.7f * f10) / ((0.007f * f10) + 1.0f);
        float fLog = ((float) Math.log((((double) fM78436d) * 0.0228d) + 1.0d)) * 43.85965f;
        double d11 = (3.1415927f * f12) / 180.0f;
        return new C15175a(f12, f11, f10, fM78434b, fM78436d, fSqrt, f13, ((float) Math.cos(d11)) * fLog, fLog * ((float) Math.sin(d11)));
    }

    /* JADX INFO: renamed from: m */
    public static int m78329m(float f10, float f11, float f12) {
        return m78330n(f10, f11, f12, C15186l.f81996k);
    }

    /* JADX INFO: renamed from: n */
    public static int m78330n(float f10, float f11, float f12, C15186l c15186l) {
        if (f11 < 1.0d || Math.round(f12) <= 0.0d || Math.round(f12) >= 100.0d) {
            return C15176b.m78340a(f12);
        }
        float fMin = f10 < LlmConfig.TEMPERATURE_MIN ? 0.0f : Math.min(360.0f, f10);
        C15175a c15175a = null;
        boolean z10 = true;
        float f13 = 0.0f;
        float f14 = f11;
        while (Math.abs(f13 - f11) >= 0.4f) {
            C15175a c15175aM78324b = m78324b(fMin, f14, f12);
            if (!z10) {
                if (c15175aM78324b == null) {
                    f11 = f14;
                } else {
                    f13 = f14;
                    c15175a = c15175aM78324b;
                }
                f14 = ((f11 - f13) / 2.0f) + f13;
            } else {
                if (c15175aM78324b != null) {
                    return c15175aM78324b.m78338o(c15186l);
                }
                f14 = ((f11 - f13) / 2.0f) + f13;
                z10 = false;
            }
        }
        return c15175a == null ? C15176b.m78340a(f12) : c15175a.m78338o(c15186l);
    }

    /* JADX INFO: renamed from: a */
    public float m78331a(C15175a c15175a) {
        float fM78337l = m78337l() - c15175a.m78337l();
        float fM78332g = m78332g() - c15175a.m78332g();
        float fM78333h = m78333h() - c15175a.m78333h();
        return (float) (Math.pow(Math.sqrt((fM78337l * fM78337l) + (fM78332g * fM78332g) + (fM78333h * fM78333h)), 0.63d) * 1.41d);
    }

    /* JADX INFO: renamed from: g */
    public float m78332g() {
        return this.f81957h;
    }

    /* JADX INFO: renamed from: h */
    public float m78333h() {
        return this.f81958i;
    }

    /* JADX INFO: renamed from: i */
    public float m78334i() {
        return this.f81951b;
    }

    /* JADX INFO: renamed from: j */
    public float m78335j() {
        return this.f81950a;
    }

    /* JADX INFO: renamed from: k */
    public float m78336k() {
        return this.f81952c;
    }

    /* JADX INFO: renamed from: l */
    public float m78337l() {
        return this.f81956g;
    }

    /* JADX INFO: renamed from: o */
    public int m78338o(C15186l c15186l) {
        float fPow = (float) Math.pow(((double) ((((double) m78334i()) == 0.0d || ((double) m78336k()) == 0.0d) ? LlmConfig.TEMPERATURE_MIN : m78334i() / ((float) Math.sqrt(((double) m78336k()) / 100.0d)))) / Math.pow(1.64d - Math.pow(0.29d, c15186l.m78437e()), 0.73d), 1.1111111111111112d);
        double dM78335j = (m78335j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dM78335j) + 3.8d)) * 0.25f;
        float fM78433a = c15186l.m78433a() * ((float) Math.pow(((double) m78336k()) / 100.0d, (1.0d / ((double) c15186l.m78434b())) / ((double) c15186l.m78442j())));
        float fM78439g = fCos * 3846.1538f * c15186l.m78439g() * c15186l.m78440h();
        float fM78438f = fM78433a / c15186l.m78438f();
        float fSin = (float) Math.sin(dM78335j);
        float fCos2 = (float) Math.cos(dM78335j);
        float f10 = (((0.305f + fM78438f) * 23.0f) * fPow) / (((fM78439g * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f11 = fCos2 * f10;
        float f12 = f10 * fSin;
        float f13 = fM78438f * 460.0f;
        float f14 = (((451.0f * f11) + f13) + (288.0f * f12)) / 1403.0f;
        float f15 = ((f13 - (891.0f * f11)) - (261.0f * f12)) / 1403.0f;
        float f16 = ((f13 - (f11 * 220.0f)) - (f12 * 6300.0f)) / 1403.0f;
        float fSignum = Math.signum(f14) * (100.0f / c15186l.m78435c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f14)) * 27.13d) / (400.0d - ((double) Math.abs(f14)))), 2.380952380952381d));
        float fSignum2 = Math.signum(f15) * (100.0f / c15186l.m78435c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f15)) * 27.13d) / (400.0d - ((double) Math.abs(f15)))), 2.380952380952381d));
        float fSignum3 = Math.signum(f16) * (100.0f / c15186l.m78435c()) * ((float) Math.pow((float) Math.max(0.0d, (((double) Math.abs(f16)) * 27.13d) / (400.0d - ((double) Math.abs(f16)))), 2.380952380952381d));
        float f17 = fSignum / c15186l.m78441i()[0];
        float f18 = fSignum2 / c15186l.m78441i()[1];
        float f19 = fSignum3 / c15186l.m78441i()[2];
        float[][] fArr = C15176b.f81960b;
        float[] fArr2 = fArr[0];
        float f20 = (fArr2[0] * f17) + (fArr2[1] * f18) + (fArr2[2] * f19);
        float[] fArr3 = fArr[1];
        float f21 = (fArr3[0] * f17) + (fArr3[1] * f18) + (fArr3[2] * f19);
        float[] fArr4 = fArr[2];
        return C15608c.m80121b(f20, f21, (f17 * fArr4[0]) + (f18 * fArr4[1]) + (f19 * fArr4[2]));
    }

    /* JADX INFO: renamed from: p */
    public int m78339p() {
        return m78338o(C15186l.f81996k);
    }
}
