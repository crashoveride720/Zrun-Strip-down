package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.C0762c1;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.core.widget.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC0864a implements View.OnTouchListener {

    /* JADX INFO: renamed from: r */
    public static final int f3861r = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: c */
    public final View f3864c;

    /* JADX INFO: renamed from: d */
    public Runnable f3865d;

    /* JADX INFO: renamed from: g */
    public int f3868g;

    /* JADX INFO: renamed from: h */
    public int f3869h;

    /* JADX INFO: renamed from: l */
    public boolean f3873l;

    /* JADX INFO: renamed from: m */
    public boolean f3874m;

    /* JADX INFO: renamed from: n */
    public boolean f3875n;

    /* JADX INFO: renamed from: o */
    public boolean f3876o;

    /* JADX INFO: renamed from: p */
    public boolean f3877p;

    /* JADX INFO: renamed from: q */
    public boolean f3878q;

    /* JADX INFO: renamed from: a */
    public final a f3862a = new a();

    /* JADX INFO: renamed from: b */
    public final Interpolator f3863b = new AccelerateInterpolator();

    /* JADX INFO: renamed from: e */
    public float[] f3866e = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: f */
    public float[] f3867f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: i */
    public float[] f3870i = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: j */
    public float[] f3871j = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};

    /* JADX INFO: renamed from: k */
    public float[] f3872k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: androidx.core.widget.a$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f3879a;

        /* JADX INFO: renamed from: b */
        public int f3880b;

        /* JADX INFO: renamed from: c */
        public float f3881c;

        /* JADX INFO: renamed from: d */
        public float f3882d;

        /* JADX INFO: renamed from: j */
        public float f3888j;

        /* JADX INFO: renamed from: k */
        public int f3889k;

        /* JADX INFO: renamed from: e */
        public long f3883e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i */
        public long f3887i = -1;

        /* JADX INFO: renamed from: f */
        public long f3884f = 0;

        /* JADX INFO: renamed from: g */
        public int f3885g = 0;

        /* JADX INFO: renamed from: h */
        public int f3886h = 0;

        /* JADX INFO: renamed from: a */
        public void m4363a() {
            if (this.f3884f == 0) {
                C3552j.m15396a("Cannot compute scroll delta before calling start()");
                return;
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM4369g = m4369g(m4367e(jCurrentAnimationTimeMillis));
            long j10 = jCurrentAnimationTimeMillis - this.f3884f;
            this.f3884f = jCurrentAnimationTimeMillis;
            float f10 = j10 * fM4369g;
            this.f3885g = (int) (this.f3881c * f10);
            this.f3886h = (int) (f10 * this.f3882d);
        }

        /* JADX INFO: renamed from: b */
        public int m4364b() {
            return this.f3885g;
        }

        /* JADX INFO: renamed from: c */
        public int m4365c() {
            return this.f3886h;
        }

        /* JADX INFO: renamed from: d */
        public int m4366d() {
            float f10 = this.f3881c;
            return (int) (f10 / Math.abs(f10));
        }

        /* JADX INFO: renamed from: e */
        public final float m4367e(long j10) {
            long j11 = this.f3883e;
            if (j10 < j11) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            long j12 = this.f3887i;
            if (j12 < 0 || j10 < j12) {
                return AbstractViewOnTouchListenerC0864a.m4341e((j10 - j11) / this.f3879a, LlmConfig.TEMPERATURE_MIN, 1.0f) * 0.5f;
            }
            float f10 = this.f3888j;
            return (1.0f - f10) + (f10 * AbstractViewOnTouchListenerC0864a.m4341e((j10 - j12) / this.f3889k, LlmConfig.TEMPERATURE_MIN, 1.0f));
        }

        /* JADX INFO: renamed from: f */
        public int m4368f() {
            float f10 = this.f3882d;
            return (int) (f10 / Math.abs(f10));
        }

        /* JADX INFO: renamed from: g */
        public final float m4369g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        /* JADX INFO: renamed from: h */
        public boolean m4370h() {
            return this.f3887i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f3887i + ((long) this.f3889k);
        }

        /* JADX INFO: renamed from: i */
        public void m4371i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3889k = AbstractViewOnTouchListenerC0864a.m4342f((int) (jCurrentAnimationTimeMillis - this.f3883e), 0, this.f3880b);
            this.f3888j = m4367e(jCurrentAnimationTimeMillis);
            this.f3887i = jCurrentAnimationTimeMillis;
        }

        /* JADX INFO: renamed from: j */
        public void m4372j(int i10) {
            this.f3880b = i10;
        }

        /* JADX INFO: renamed from: k */
        public void m4373k(int i10) {
            this.f3879a = i10;
        }

        /* JADX INFO: renamed from: l */
        public void m4374l(float f10, float f11) {
            this.f3881c = f10;
            this.f3882d = f11;
        }

        /* JADX INFO: renamed from: m */
        public void m4375m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3883e = jCurrentAnimationTimeMillis;
            this.f3887i = -1L;
            this.f3884f = jCurrentAnimationTimeMillis;
            this.f3888j = 0.5f;
            this.f3885g = 0;
            this.f3886h = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractViewOnTouchListenerC0864a abstractViewOnTouchListenerC0864a = AbstractViewOnTouchListenerC0864a.this;
            if (abstractViewOnTouchListenerC0864a.f3876o) {
                if (abstractViewOnTouchListenerC0864a.f3874m) {
                    abstractViewOnTouchListenerC0864a.f3874m = false;
                    abstractViewOnTouchListenerC0864a.f3862a.m4375m();
                }
                a aVar = AbstractViewOnTouchListenerC0864a.this.f3862a;
                if (aVar.m4370h() || !AbstractViewOnTouchListenerC0864a.this.m4361u()) {
                    AbstractViewOnTouchListenerC0864a.this.f3876o = false;
                    return;
                }
                AbstractViewOnTouchListenerC0864a abstractViewOnTouchListenerC0864a2 = AbstractViewOnTouchListenerC0864a.this;
                if (abstractViewOnTouchListenerC0864a2.f3875n) {
                    abstractViewOnTouchListenerC0864a2.f3875n = false;
                    abstractViewOnTouchListenerC0864a2.m4345c();
                }
                aVar.m4363a();
                AbstractViewOnTouchListenerC0864a.this.mo4350j(aVar.m4364b(), aVar.m4365c());
                C0762c1.m4003g0(AbstractViewOnTouchListenerC0864a.this.f3864c, this);
            }
        }
    }

    public AbstractViewOnTouchListenerC0864a(View view) {
        this.f3864c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        m4355o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        m4356p(f12, f12);
        m4352l(1);
        m4354n(Float.MAX_VALUE, Float.MAX_VALUE);
        m4359s(0.2f, 0.2f);
        m4360t(1.0f, 1.0f);
        m4351k(f3861r);
        m4358r(500);
        m4357q(500);
    }

    /* JADX INFO: renamed from: e */
    public static float m4341e(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        return f10 < f11 ? f11 : f10;
    }

    /* JADX INFO: renamed from: f */
    public static int m4342f(int i10, int i11, int i12) {
        if (i10 > i12) {
            return i12;
        }
        return i10 < i11 ? i11 : i10;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo4343a(int i10);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo4344b(int i10);

    /* JADX INFO: renamed from: c */
    public void m4345c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
        this.f3864c.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: d */
    public final float m4346d(int i10, float f10, float f11, float f12) {
        float fM4348h = m4348h(this.f3866e[i10], f11, this.f3867f[i10], f10);
        if (fM4348h == LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f13 = this.f3870i[i10];
        float f14 = this.f3871j[i10];
        float f15 = this.f3872k[i10];
        float f16 = f13 * f12;
        return fM4348h > LlmConfig.TEMPERATURE_MIN ? m4341e(fM4348h * f16, f14, f15) : -m4341e((-fM4348h) * f16, f14, f15);
    }

    /* JADX INFO: renamed from: g */
    public final float m4347g(float f10, float f11) {
        if (f11 == LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        int i10 = this.f3868g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= LlmConfig.TEMPERATURE_MIN) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f3876o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < LlmConfig.TEMPERATURE_MIN) {
            return f10 / (-f11);
        }
        return LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: h */
    public final float m4348h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float fM4341e = m4341e(f10 * f11, LlmConfig.TEMPERATURE_MIN, f12);
        float fM4347g = m4347g(f11 - f13, fM4341e) - m4347g(f13, fM4341e);
        if (fM4347g < LlmConfig.TEMPERATURE_MIN) {
            interpolation = -this.f3863b.getInterpolation(-fM4347g);
        } else {
            if (fM4347g <= LlmConfig.TEMPERATURE_MIN) {
                return LlmConfig.TEMPERATURE_MIN;
            }
            interpolation = this.f3863b.getInterpolation(fM4347g);
        }
        return m4341e(interpolation, -1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: i */
    public final void m4349i() {
        if (this.f3874m) {
            this.f3876o = false;
        } else {
            this.f3862a.m4371i();
        }
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo4350j(int i10, int i11);

    /* JADX INFO: renamed from: k */
    public AbstractViewOnTouchListenerC0864a m4351k(int i10) {
        this.f3869h = i10;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public AbstractViewOnTouchListenerC0864a m4352l(int i10) {
        this.f3868g = i10;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public AbstractViewOnTouchListenerC0864a m4353m(boolean z10) {
        if (this.f3877p && !z10) {
            m4349i();
        }
        this.f3877p = z10;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public AbstractViewOnTouchListenerC0864a m4354n(float f10, float f11) {
        float[] fArr = this.f3867f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public AbstractViewOnTouchListenerC0864a m4355o(float f10, float f11) {
        float[] fArr = this.f3872k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f3877p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m4349i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m4349i();
                }
            }
            return !this.f3878q && this.f3876o;
        }
        this.f3875n = true;
        this.f3873l = false;
        this.f3862a.m4374l(m4346d(0, motionEvent.getX(), view.getWidth(), this.f3864c.getWidth()), m4346d(1, motionEvent.getY(), view.getHeight(), this.f3864c.getHeight()));
        if (!this.f3876o && m4361u()) {
            m4362v();
        }
        if (this.f3878q) {
        }
    }

    /* JADX INFO: renamed from: p */
    public AbstractViewOnTouchListenerC0864a m4356p(float f10, float f11) {
        float[] fArr = this.f3871j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public AbstractViewOnTouchListenerC0864a m4357q(int i10) {
        this.f3862a.m4372j(i10);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public AbstractViewOnTouchListenerC0864a m4358r(int i10) {
        this.f3862a.m4373k(i10);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public AbstractViewOnTouchListenerC0864a m4359s(float f10, float f11) {
        float[] fArr = this.f3866e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AbstractViewOnTouchListenerC0864a m4360t(float f10, float f11) {
        float[] fArr = this.f3870i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: u */
    public boolean m4361u() {
        a aVar = this.f3862a;
        int iM4368f = aVar.m4368f();
        int iM4366d = aVar.m4366d();
        if (iM4368f == 0 || !mo4344b(iM4368f)) {
            return iM4366d != 0 && mo4343a(iM4366d);
        }
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m4362v() {
        int i10;
        if (this.f3865d == null) {
            this.f3865d = new b();
        }
        this.f3876o = true;
        this.f3874m = true;
        if (this.f3873l || (i10 = this.f3869h) <= 0) {
            this.f3865d.run();
        } else {
            C0762c1.m4005h0(this.f3864c, this.f3865d, i10);
        }
        this.f3873l = true;
    }
}
