package p039c1;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: c1.n */
/* JADX INFO: loaded from: classes.dex */
public class C2097n implements InterfaceC2096m {

    /* JADX INFO: renamed from: a */
    public float f9657a;

    /* JADX INFO: renamed from: b */
    public float f9658b;

    /* JADX INFO: renamed from: c */
    public float f9659c;

    /* JADX INFO: renamed from: d */
    public float f9660d;

    /* JADX INFO: renamed from: e */
    public float f9661e;

    /* JADX INFO: renamed from: f */
    public float f9662f;

    /* JADX INFO: renamed from: g */
    public float f9663g;

    /* JADX INFO: renamed from: h */
    public float f9664h;

    /* JADX INFO: renamed from: i */
    public float f9665i;

    /* JADX INFO: renamed from: j */
    public int f9666j;

    /* JADX INFO: renamed from: k */
    public String f9667k;

    /* JADX INFO: renamed from: m */
    public float f9669m;

    /* JADX INFO: renamed from: n */
    public float f9670n;

    /* JADX INFO: renamed from: o */
    public float f9671o;

    /* JADX INFO: renamed from: l */
    public boolean f9668l = false;

    /* JADX INFO: renamed from: p */
    public boolean f9672p = false;

    @Override // p039c1.InterfaceC2096m
    /* JADX INFO: renamed from: a */
    public float mo9014a() {
        boolean z10 = this.f9668l;
        float f10 = this.f9671o;
        return z10 ? -m9021e(f10) : m9021e(f10);
    }

    @Override // p039c1.InterfaceC2096m
    /* JADX INFO: renamed from: b */
    public boolean mo9015b() {
        return mo9014a() < 1.0E-5f && Math.abs(this.f9665i - this.f9670n) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: c */
    public final float m9019c(float f10) {
        this.f9672p = false;
        float f11 = this.f9660d;
        if (f10 <= f11) {
            float f12 = this.f9657a;
            return (f12 * f10) + ((((this.f9658b - f12) * f10) * f10) / (f11 * 2.0f));
        }
        int i10 = this.f9666j;
        if (i10 == 1) {
            return this.f9663g;
        }
        float f13 = f10 - f11;
        float f14 = this.f9661e;
        if (f13 < f14) {
            float f15 = this.f9663g;
            float f16 = this.f9658b;
            return f15 + (f16 * f13) + ((((this.f9659c - f16) * f13) * f13) / (f14 * 2.0f));
        }
        if (i10 == 2) {
            return this.f9664h;
        }
        float f17 = f13 - f14;
        float f18 = this.f9662f;
        if (f17 > f18) {
            this.f9672p = true;
            return this.f9665i;
        }
        float f19 = this.f9664h;
        float f20 = this.f9659c;
        return (f19 + (f20 * f17)) - (((f20 * f17) * f17) / (f18 * 2.0f));
    }

    /* JADX INFO: renamed from: d */
    public void m9020d(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f9672p = false;
        this.f9669m = f10;
        boolean z10 = f10 > f11;
        this.f9668l = z10;
        if (z10) {
            m9022f(-f12, f10 - f11, f14, f15, f13);
        } else {
            m9022f(f12, f11 - f10, f14, f15, f13);
        }
    }

    /* JADX INFO: renamed from: e */
    public float m9021e(float f10) {
        float f11 = this.f9660d;
        if (f10 <= f11) {
            float f12 = this.f9657a;
            return f12 + (((this.f9658b - f12) * f10) / f11);
        }
        int i10 = this.f9666j;
        if (i10 == 1) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f13 = f10 - f11;
        float f14 = this.f9661e;
        if (f13 < f14) {
            float f15 = this.f9658b;
            return f15 + (((this.f9659c - f15) * f13) / f14);
        }
        if (i10 == 2) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f16 = f13 - f14;
        float f17 = this.f9662f;
        if (f16 >= f17) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f18 = this.f9659c;
        return f18 - ((f16 * f18) / f17);
    }

    /* JADX INFO: renamed from: f */
    public final void m9022f(float f10, float f11, float f12, float f13, float f14) {
        this.f9672p = false;
        this.f9665i = f11;
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            f10 = 1.0E-4f;
        }
        float f15 = f10 / f12;
        float f16 = (f15 * f10) / 2.0f;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            float fSqrt = (float) Math.sqrt((f11 - ((((-f10) / f12) * f10) / 2.0f)) * f12);
            if (fSqrt < f13) {
                this.f9667k = "backward accelerate, decelerate";
                this.f9666j = 2;
                this.f9657a = f10;
                this.f9658b = fSqrt;
                this.f9659c = LlmConfig.TEMPERATURE_MIN;
                float f17 = (fSqrt - f10) / f12;
                this.f9660d = f17;
                this.f9661e = fSqrt / f12;
                this.f9663g = ((f10 + fSqrt) * f17) / 2.0f;
                this.f9664h = f11;
                this.f9665i = f11;
                return;
            }
            this.f9667k = "backward accelerate cruse decelerate";
            this.f9666j = 3;
            this.f9657a = f10;
            this.f9658b = f13;
            this.f9659c = f13;
            float f18 = (f13 - f10) / f12;
            this.f9660d = f18;
            float f19 = f13 / f12;
            this.f9662f = f19;
            float f20 = ((f10 + f13) * f18) / 2.0f;
            float f21 = (f19 * f13) / 2.0f;
            this.f9661e = ((f11 - f20) - f21) / f13;
            this.f9663g = f20;
            this.f9664h = f11 - f21;
            this.f9665i = f11;
            return;
        }
        if (f16 >= f11) {
            this.f9667k = "hard stop";
            this.f9666j = 1;
            this.f9657a = f10;
            this.f9658b = LlmConfig.TEMPERATURE_MIN;
            this.f9663g = f11;
            this.f9660d = (2.0f * f11) / f10;
            return;
        }
        float f22 = f11 - f16;
        float f23 = f22 / f10;
        if (f23 + f15 < f14) {
            this.f9667k = "cruse decelerate";
            this.f9666j = 2;
            this.f9657a = f10;
            this.f9658b = f10;
            this.f9659c = LlmConfig.TEMPERATURE_MIN;
            this.f9663g = f22;
            this.f9664h = f11;
            this.f9660d = f23;
            this.f9661e = f15;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f12 * f11) + ((f10 * f10) / 2.0f));
        float f24 = (fSqrt2 - f10) / f12;
        this.f9660d = f24;
        float f25 = fSqrt2 / f12;
        this.f9661e = f25;
        if (fSqrt2 < f13) {
            this.f9667k = "accelerate decelerate";
            this.f9666j = 2;
            this.f9657a = f10;
            this.f9658b = fSqrt2;
            this.f9659c = LlmConfig.TEMPERATURE_MIN;
            this.f9660d = f24;
            this.f9661e = f25;
            this.f9663g = ((f10 + fSqrt2) * f24) / 2.0f;
            this.f9664h = f11;
            return;
        }
        this.f9667k = "accelerate cruse decelerate";
        this.f9666j = 3;
        this.f9657a = f10;
        this.f9658b = f13;
        this.f9659c = f13;
        float f26 = (f13 - f10) / f12;
        this.f9660d = f26;
        float f27 = f13 / f12;
        this.f9662f = f27;
        float f28 = ((f10 + f13) * f26) / 2.0f;
        float f29 = (f27 * f13) / 2.0f;
        this.f9661e = ((f11 - f28) - f29) / f13;
        this.f9663g = f28;
        this.f9664h = f11 - f29;
        this.f9665i = f11;
    }

    @Override // p039c1.InterfaceC2096m
    public float getInterpolation(float f10) {
        float fM9019c = m9019c(f10);
        this.f9670n = fM9019c;
        this.f9671o = f10;
        boolean z10 = this.f9668l;
        float f11 = this.f9669m;
        return z10 ? f11 - fM9019c : f11 + fM9019c;
    }
}
