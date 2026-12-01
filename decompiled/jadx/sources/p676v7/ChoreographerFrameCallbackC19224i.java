package p676v7;

import android.view.Choreographer;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.C2547j;
import com.baidu.p055ar.C3050d0;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: v7.i */
/* JADX INFO: loaded from: classes.dex */
public class ChoreographerFrameCallbackC19224i extends AbstractC19216a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l */
    public C2547j f97166l;

    /* JADX INFO: renamed from: d */
    public float f97158d = 1.0f;

    /* JADX INFO: renamed from: e */
    public boolean f97159e = false;

    /* JADX INFO: renamed from: f */
    public long f97160f = 0;

    /* JADX INFO: renamed from: g */
    public float f97161g = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: h */
    public float f97162h = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: i */
    public int f97163i = 0;

    /* JADX INFO: renamed from: j */
    public float f97164j = -2.14748365E9f;

    /* JADX INFO: renamed from: k */
    public float f97165k = 2.14748365E9f;

    /* JADX INFO: renamed from: m */
    public boolean f97167m = false;

    /* JADX INFO: renamed from: n */
    public boolean f97168n = false;

    /* JADX INFO: renamed from: A */
    public void m92803A(float f10) {
        if (this.f97161g == f10) {
            return;
        }
        float fM92830b = C19226k.m92830b(f10, m92817p(), m92816o());
        this.f97161g = fM92830b;
        if (this.f97168n) {
            fM92830b = (float) Math.floor(fM92830b);
        }
        this.f97162h = fM92830b;
        this.f97160f = 0L;
        m92780h();
    }

    /* JADX INFO: renamed from: B */
    public void m92804B(float f10) {
        m92805C(this.f97164j, f10);
    }

    /* JADX INFO: renamed from: C */
    public void m92805C(float f10, float f11) {
        if (f10 > f11) {
            C3050d0.m13405a("minFrame (%s) must be <= maxFrame (%s)", new Object[]{Float.valueOf(f10), Float.valueOf(f11)});
            return;
        }
        C2547j c2547j = this.f97166l;
        float fM10848p = c2547j == null ? -3.4028235E38f : c2547j.m10848p();
        C2547j c2547j2 = this.f97166l;
        float fM10838f = c2547j2 == null ? Float.MAX_VALUE : c2547j2.m10838f();
        float fM92830b = C19226k.m92830b(f10, fM10848p, fM10838f);
        float fM92830b2 = C19226k.m92830b(f11, fM10848p, fM10838f);
        if (fM92830b == this.f97164j && fM92830b2 == this.f97165k) {
            return;
        }
        this.f97164j = fM92830b;
        this.f97165k = fM92830b2;
        m92803A((int) C19226k.m92830b(this.f97162h, fM92830b, fM92830b2));
    }

    /* JADX INFO: renamed from: D */
    public void m92806D(int i10) {
        m92805C(i10, (int) this.f97165k);
    }

    /* JADX INFO: renamed from: E */
    public void m92807E(float f10) {
        this.f97158d = f10;
    }

    /* JADX INFO: renamed from: F */
    public void m92808F(boolean z10) {
        this.f97168n = z10;
    }

    /* JADX INFO: renamed from: G */
    public final void m92809G() {
        if (this.f97166l == null) {
            return;
        }
        float f10 = this.f97162h;
        float f11 = this.f97164j;
        if (f10 < f11 || f10 > this.f97165k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(f11), Float.valueOf(this.f97165k), Float.valueOf(this.f97162h)));
        }
    }

    @Override // p676v7.AbstractC19216a
    /* JADX INFO: renamed from: a */
    public void mo92774a() {
        super.mo92774a();
        m92775b(m92819r());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        mo92774a();
        m92823v();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        m92822u();
        if (this.f97166l == null || !isRunning()) {
            return;
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("LottieValueAnimator#doFrame");
        }
        long j11 = this.f97160f;
        float fM92815n = (j11 != 0 ? j10 - j11 : 0L) / m92815n();
        float f10 = this.f97161g;
        if (m92819r()) {
            fM92815n = -fM92815n;
        }
        float f11 = f10 + fM92815n;
        boolean zM92832d = C19226k.m92832d(f11, m92817p(), m92816o());
        float f12 = this.f97161g;
        float fM92830b = C19226k.m92830b(f11, m92817p(), m92816o());
        this.f97161g = fM92830b;
        if (this.f97168n) {
            fM92830b = (float) Math.floor(fM92830b);
        }
        this.f97162h = fM92830b;
        this.f97160f = j10;
        if (zM92832d) {
            m92810i(f12);
        } else if (getRepeatCount() == -1 || this.f97163i < getRepeatCount()) {
            if (getRepeatMode() == 2) {
                this.f97159e = !this.f97159e;
                m92826y();
            } else {
                float fM92816o = m92819r() ? m92816o() : m92817p();
                this.f97161g = fM92816o;
                this.f97162h = fM92816o;
            }
            this.f97160f = j10;
            m92810i(f12);
            m92777d();
            this.f97163i++;
        } else {
            float fM92817p = this.f97158d < LlmConfig.TEMPERATURE_MIN ? m92817p() : m92816o();
            this.f97161g = fM92817p;
            this.f97162h = fM92817p;
            m92823v();
            m92810i(f12);
            m92775b(m92819r());
        }
        m92809G();
        if (C2537e.m10728h()) {
            C2537e.m10723c("LottieValueAnimator#doFrame");
        }
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float fM92817p;
        float fM92816o;
        float fM92817p2;
        if (this.f97166l == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (m92819r()) {
            fM92817p = m92816o() - this.f97162h;
            fM92816o = m92816o();
            fM92817p2 = m92817p();
        } else {
            fM92817p = this.f97162h - m92817p();
            fM92816o = m92816o();
            fM92817p2 = m92817p();
        }
        return fM92817p / (fM92816o - fM92817p2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(m92813l());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        C2547j c2547j = this.f97166l;
        if (c2547j == null) {
            return 0L;
        }
        return (long) c2547j.m10836d();
    }

    /* JADX INFO: renamed from: i */
    public final void m92810i(float f10) {
        if (this.f97168n && this.f97161g == f10) {
            return;
        }
        m92780h();
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f97167m;
    }

    /* JADX INFO: renamed from: j */
    public void m92811j() {
        this.f97166l = null;
        this.f97164j = -2.14748365E9f;
        this.f97165k = 2.14748365E9f;
    }

    /* JADX INFO: renamed from: k */
    public void m92812k() {
        m92823v();
        m92775b(m92819r());
    }

    /* JADX INFO: renamed from: l */
    public float m92813l() {
        C2547j c2547j = this.f97166l;
        return c2547j == null ? LlmConfig.TEMPERATURE_MIN : (this.f97162h - c2547j.m10848p()) / (this.f97166l.m10838f() - this.f97166l.m10848p());
    }

    /* JADX INFO: renamed from: m */
    public float m92814m() {
        return this.f97162h;
    }

    /* JADX INFO: renamed from: n */
    public final float m92815n() {
        C2547j c2547j = this.f97166l;
        if (c2547j == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / c2547j.m10841i()) / Math.abs(this.f97158d);
    }

    /* JADX INFO: renamed from: o */
    public float m92816o() {
        C2547j c2547j = this.f97166l;
        if (c2547j == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f10 = this.f97165k;
        return f10 == 2.14748365E9f ? c2547j.m10838f() : f10;
    }

    /* JADX INFO: renamed from: p */
    public float m92817p() {
        C2547j c2547j = this.f97166l;
        if (c2547j == null) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f10 = this.f97164j;
        return f10 == -2.14748365E9f ? c2547j.m10848p() : f10;
    }

    /* JADX INFO: renamed from: q */
    public float m92818q() {
        return this.f97158d;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m92819r() {
        return m92818q() < LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: s */
    public void m92820s() {
        m92823v();
        m92776c();
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f97159e) {
            return;
        }
        this.f97159e = false;
        m92826y();
    }

    /* JADX INFO: renamed from: t */
    public void m92821t() {
        this.f97167m = true;
        m92779g(m92819r());
        m92803A((int) (m92819r() ? m92816o() : m92817p()));
        this.f97160f = 0L;
        this.f97163i = 0;
        m92822u();
    }

    /* JADX INFO: renamed from: u */
    public void m92822u() {
        if (isRunning()) {
            m92824w(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m92823v() {
        m92824w(true);
    }

    /* JADX INFO: renamed from: w */
    public void m92824w(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f97167m = false;
        }
    }

    /* JADX INFO: renamed from: x */
    public void m92825x() {
        this.f97167m = true;
        m92822u();
        this.f97160f = 0L;
        if (m92819r() && m92814m() == m92817p()) {
            m92803A(m92816o());
        } else if (!m92819r() && m92814m() == m92816o()) {
            m92803A(m92817p());
        }
        m92778f();
    }

    /* JADX INFO: renamed from: y */
    public void m92826y() {
        m92807E(-m92818q());
    }

    /* JADX INFO: renamed from: z */
    public void m92827z(C2547j c2547j) {
        boolean z10 = this.f97166l == null;
        this.f97166l = c2547j;
        if (z10) {
            m92805C(Math.max(this.f97164j, c2547j.m10848p()), Math.min(this.f97165k, c2547j.m10838f()));
        } else {
            m92805C((int) c2547j.m10848p(), (int) c2547j.m10838f());
        }
        float f10 = this.f97162h;
        this.f97162h = LlmConfig.TEMPERATURE_MIN;
        this.f97161g = LlmConfig.TEMPERATURE_MIN;
        m92803A((int) f10);
        m92780h();
    }
}
