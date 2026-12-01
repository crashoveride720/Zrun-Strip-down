package p295e2;

import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: renamed from: e2.f */
/* JADX INFO: loaded from: classes.dex */
public final class C13260f {

    /* JADX INFO: renamed from: a */
    public double f74701a;

    /* JADX INFO: renamed from: b */
    public double f74702b;

    /* JADX INFO: renamed from: c */
    public boolean f74703c;

    /* JADX INFO: renamed from: d */
    public double f74704d;

    /* JADX INFO: renamed from: e */
    public double f74705e;

    /* JADX INFO: renamed from: f */
    public double f74706f;

    /* JADX INFO: renamed from: g */
    public double f74707g;

    /* JADX INFO: renamed from: h */
    public double f74708h;

    /* JADX INFO: renamed from: i */
    public double f74709i;

    /* JADX INFO: renamed from: j */
    public final AbstractC13256b.p f74710j;

    public C13260f(float f10) {
        this.f74701a = Math.sqrt(1500.0d);
        this.f74702b = 0.5d;
        this.f74703c = false;
        this.f74709i = Double.MAX_VALUE;
        this.f74710j = new AbstractC13256b.p();
        this.f74709i = f10;
    }

    /* JADX INFO: renamed from: a */
    public float m71385a() {
        return (float) this.f74709i;
    }

    /* JADX INFO: renamed from: b */
    public final void m71386b() {
        if (this.f74703c) {
            return;
        }
        if (this.f74709i == Double.MAX_VALUE) {
            C18248r0.m88772a("Error: Final position of the spring must be set before the animation starts");
            return;
        }
        double d10 = this.f74702b;
        if (d10 > 1.0d) {
            double d11 = this.f74701a;
            this.f74706f = ((-d10) * d11) + (d11 * Math.sqrt((d10 * d10) - 1.0d));
            double d12 = this.f74702b;
            double d13 = this.f74701a;
            this.f74707g = ((-d12) * d13) - (d13 * Math.sqrt((d12 * d12) - 1.0d));
        } else if (d10 >= 0.0d && d10 < 1.0d) {
            this.f74708h = this.f74701a * Math.sqrt(1.0d - (d10 * d10));
        }
        this.f74703c = true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m71387c(float f10, float f11) {
        return ((double) Math.abs(f11)) < this.f74705e && ((double) Math.abs(f10 - m71385a())) < this.f74704d;
    }

    /* JADX INFO: renamed from: d */
    public C13260f m71388d(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            C16412h0.m82600a("Damping ratio must be non-negative");
            return null;
        }
        this.f74702b = f10;
        this.f74703c = false;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C13260f m71389e(float f10) {
        this.f74709i = f10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C13260f m71390f(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            C16412h0.m82600a("Spring stiffness constant must be positive.");
            return null;
        }
        this.f74701a = Math.sqrt(f10);
        this.f74703c = false;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m71391g(double d10) {
        double dAbs = Math.abs(d10);
        this.f74704d = dAbs;
        this.f74705e = dAbs * 62.5d;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC13256b.p m71392h(double d10, double d11, long j10) {
        double dPow;
        double dCos;
        m71386b();
        double d12 = j10 / 1000.0d;
        double d13 = d10 - this.f74709i;
        double d14 = this.f74702b;
        if (d14 > 1.0d) {
            double d15 = this.f74707g;
            double d16 = this.f74706f;
            double d17 = d13 - (((d15 * d13) - d11) / (d15 - d16));
            double d18 = ((d13 * d15) - d11) / (d15 - d16);
            dPow = (Math.pow(2.718281828459045d, d15 * d12) * d17) + (Math.pow(2.718281828459045d, this.f74706f * d12) * d18);
            double d19 = this.f74707g;
            double dPow2 = d17 * d19 * Math.pow(2.718281828459045d, d19 * d12);
            double d20 = this.f74706f;
            dCos = dPow2 + (d18 * d20 * Math.pow(2.718281828459045d, d20 * d12));
        } else if (d14 == 1.0d) {
            double d21 = this.f74701a;
            double d22 = d11 + (d21 * d13);
            double d23 = d13 + (d22 * d12);
            dPow = Math.pow(2.718281828459045d, (-d21) * d12) * d23;
            double dPow3 = d23 * Math.pow(2.718281828459045d, (-this.f74701a) * d12);
            double d24 = this.f74701a;
            dCos = (d22 * Math.pow(2.718281828459045d, (-d24) * d12)) + (dPow3 * (-d24));
        } else {
            double d25 = 1.0d / this.f74708h;
            double d26 = this.f74701a;
            double d27 = d25 * ((d14 * d26 * d13) + d11);
            dPow = Math.pow(2.718281828459045d, (-d14) * d26 * d12) * ((Math.cos(this.f74708h * d12) * d13) + (Math.sin(this.f74708h * d12) * d27));
            double d28 = this.f74701a;
            double d29 = this.f74702b;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d12);
            double d30 = this.f74708h;
            double dSin = (-d30) * d13 * Math.sin(d30 * d12);
            double d31 = this.f74708h;
            dCos = ((-d28) * dPow * d29) + (dPow4 * (dSin + (d27 * d31 * Math.cos(d31 * d12))));
        }
        AbstractC13256b.p pVar = this.f74710j;
        pVar.f74694a = (float) (dPow + this.f74709i);
        pVar.f74695b = (float) dCos;
        return pVar;
    }

    public C13260f() {
        this.f74701a = Math.sqrt(1500.0d);
        this.f74702b = 0.5d;
        this.f74703c = false;
        this.f74709i = Double.MAX_VALUE;
        this.f74710j = new AbstractC13256b.p();
    }
}
