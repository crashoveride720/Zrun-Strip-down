package p039c1;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: c1.k */
/* JADX INFO: loaded from: classes.dex */
public class C2094k implements InterfaceC2096m {

    /* JADX INFO: renamed from: c */
    public double f9647c;

    /* JADX INFO: renamed from: d */
    public double f9648d;

    /* JADX INFO: renamed from: e */
    public double f9649e;

    /* JADX INFO: renamed from: f */
    public float f9650f;

    /* JADX INFO: renamed from: g */
    public float f9651g;

    /* JADX INFO: renamed from: h */
    public float f9652h;

    /* JADX INFO: renamed from: i */
    public float f9653i;

    /* JADX INFO: renamed from: j */
    public float f9654j;

    /* JADX INFO: renamed from: a */
    public double f9645a = 0.5d;

    /* JADX INFO: renamed from: b */
    public boolean f9646b = false;

    /* JADX INFO: renamed from: k */
    public int f9655k = 0;

    @Override // p039c1.InterfaceC2096m
    /* JADX INFO: renamed from: a */
    public float mo9014a() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p039c1.InterfaceC2096m
    /* JADX INFO: renamed from: b */
    public boolean mo9015b() {
        double d10 = ((double) this.f9651g) - this.f9648d;
        double d11 = this.f9647c;
        double d12 = this.f9652h;
        return Math.sqrt((((d12 * d12) * ((double) this.f9653i)) + ((d11 * d10) * d10)) / d11) <= ((double) this.f9654j);
    }

    /* JADX INFO: renamed from: c */
    public final void m9016c(double d10) {
        if (d10 <= 0.0d) {
            return;
        }
        double d11 = this.f9647c;
        double d12 = this.f9645a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d11 / ((double) this.f9653i)) * d10) * 4.0d)) + 1.0d);
        double d13 = d10 / ((double) iSqrt);
        int i10 = 0;
        while (i10 < iSqrt) {
            float f10 = this.f9651g;
            double d14 = this.f9648d;
            float f11 = this.f9652h;
            double d15 = d11;
            double d16 = ((-d11) * (((double) f10) - d14)) - (((double) f11) * d12);
            float f12 = this.f9653i;
            double d17 = d12;
            double d18 = ((double) f11) + (((d16 / ((double) f12)) * d13) / 2.0d);
            double d19 = ((((-((((double) f10) + ((d13 * d18) / 2.0d)) - d14)) * d15) - (d18 * d17)) / ((double) f12)) * d13;
            double d20 = ((double) f11) + (d19 / 2.0d);
            float f13 = f11 + ((float) d19);
            this.f9652h = f13;
            float f14 = f10 + ((float) (d20 * d13));
            this.f9651g = f14;
            int i11 = this.f9655k;
            if (i11 > 0) {
                if (f14 < LlmConfig.TEMPERATURE_MIN && (i11 & 1) == 1) {
                    this.f9651g = -f14;
                    this.f9652h = -f13;
                }
                float f15 = this.f9651g;
                if (f15 > 1.0f && (i11 & 2) == 2) {
                    this.f9651g = 2.0f - f15;
                    this.f9652h = -this.f9652h;
                }
            }
            i10++;
            d11 = d15;
            d12 = d17;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m9017d(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        this.f9648d = f11;
        this.f9645a = f15;
        this.f9646b = false;
        this.f9651g = f10;
        this.f9649e = f12;
        this.f9647c = f14;
        this.f9653i = f13;
        this.f9654j = f16;
        this.f9655k = i10;
        this.f9650f = LlmConfig.TEMPERATURE_MIN;
    }

    @Override // p039c1.InterfaceC2096m
    public float getInterpolation(float f10) {
        m9016c(f10 - this.f9650f);
        this.f9650f = f10;
        if (mo9015b()) {
            this.f9651g = (float) this.f9648d;
        }
        return this.f9651g;
    }
}
