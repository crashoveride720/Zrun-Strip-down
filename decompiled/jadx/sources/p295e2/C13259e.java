package p295e2;

import com.zijun.voicelib.llm.LlmConfig;
import p614rp.C18237m;

/* JADX INFO: renamed from: e2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13259e extends AbstractC13256b<C13259e> {

    /* JADX INFO: renamed from: A */
    public C13260f f74698A;

    /* JADX INFO: renamed from: B */
    public float f74699B;

    /* JADX INFO: renamed from: C */
    public boolean f74700C;

    public C13259e(C13258d c13258d) {
        super(c13258d);
        this.f74698A = null;
        this.f74699B = Float.MAX_VALUE;
        this.f74700C = false;
    }

    @Override // p295e2.AbstractC13256b
    /* JADX INFO: renamed from: o */
    public void mo71343o(float f10) {
    }

    @Override // p295e2.AbstractC13256b
    /* JADX INFO: renamed from: p */
    public void mo71344p() {
        m71383u();
        this.f74698A.m71391g(m71335f());
        super.mo71344p();
    }

    @Override // p295e2.AbstractC13256b
    /* JADX INFO: renamed from: r */
    public boolean mo71346r(long j10) {
        boolean z10 = this.f74700C;
        float f10 = this.f74699B;
        if (z10) {
            if (f10 != Float.MAX_VALUE) {
                this.f74698A.m71389e(f10);
                this.f74699B = Float.MAX_VALUE;
            }
            this.f74681b = this.f74698A.m71385a();
            this.f74680a = LlmConfig.TEMPERATURE_MIN;
            this.f74700C = false;
            return true;
        }
        C13260f c13260f = this.f74698A;
        if (f10 != Float.MAX_VALUE) {
            c13260f.m71385a();
            long j11 = j10 / 2;
            AbstractC13256b.p pVarM71392h = this.f74698A.m71392h(this.f74681b, this.f74680a, j11);
            this.f74698A.m71389e(this.f74699B);
            this.f74699B = Float.MAX_VALUE;
            AbstractC13256b.p pVarM71392h2 = this.f74698A.m71392h(pVarM71392h.f74694a, pVarM71392h.f74695b, j11);
            this.f74681b = pVarM71392h2.f74694a;
            this.f74680a = pVarM71392h2.f74695b;
        } else {
            AbstractC13256b.p pVarM71392h3 = c13260f.m71392h(this.f74681b, this.f74680a, j10);
            this.f74681b = pVarM71392h3.f74694a;
            this.f74680a = pVarM71392h3.f74695b;
        }
        float fMax = Math.max(this.f74681b, this.f74687h);
        this.f74681b = fMax;
        float fMin = Math.min(fMax, this.f74686g);
        this.f74681b = fMin;
        if (!m71382t(fMin, this.f74680a)) {
            return false;
        }
        this.f74681b = this.f74698A.m71385a();
        this.f74680a = LlmConfig.TEMPERATURE_MIN;
        return true;
    }

    /* JADX INFO: renamed from: s */
    public void m71381s(float f10) {
        if (m71336g()) {
            this.f74699B = f10;
            return;
        }
        if (this.f74698A == null) {
            this.f74698A = new C13260f(f10);
        }
        this.f74698A.m71389e(f10);
        mo71344p();
    }

    /* JADX INFO: renamed from: t */
    public boolean m71382t(float f10, float f11) {
        return this.f74698A.m71387c(f10, f11);
    }

    /* JADX INFO: renamed from: u */
    public final void m71383u() {
        C13260f c13260f = this.f74698A;
        if (c13260f == null) {
            C18237m.m88688a("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double dM71385a = c13260f.m71385a();
        if (dM71385a > this.f74686g) {
            C18237m.m88688a("Final position of the spring cannot be greater than the max value.");
        } else {
            if (dM71385a >= this.f74687h) {
                return;
            }
            C18237m.m88688a("Final position of the spring cannot be less than the min value.");
        }
    }

    /* JADX INFO: renamed from: v */
    public C13259e m71384v(C13260f c13260f) {
        this.f74698A = c13260f;
        return this;
    }
}
