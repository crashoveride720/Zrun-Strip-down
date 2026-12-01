package p481mi;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.zijun.voicelib.llm.LlmConfig;
import dj.C13120f;
import ki.C15413a;
import li.InterfaceC15738b;

/* JADX INFO: renamed from: mi.d */
/* JADX INFO: loaded from: classes2.dex */
public class C15996d extends View {

    /* JADX INFO: renamed from: a */
    public int f84687a;

    /* JADX INFO: renamed from: b */
    public int f84688b;

    /* JADX INFO: renamed from: c */
    public int f84689c;

    /* JADX INFO: renamed from: d */
    public int f84690d;

    /* JADX INFO: renamed from: e */
    public int f84691e;

    /* JADX INFO: renamed from: f */
    public float f84692f;

    /* JADX INFO: renamed from: g */
    public Paint f84693g;

    /* JADX INFO: renamed from: h */
    public float f84694h;

    /* JADX INFO: renamed from: i */
    public int f84695i;

    /* JADX INFO: renamed from: j */
    public int f84696j;

    /* JADX INFO: renamed from: k */
    public float f84697k;

    /* JADX INFO: renamed from: l */
    public float f84698l;

    /* JADX INFO: renamed from: m */
    public float f84699m;

    /* JADX INFO: renamed from: n */
    public float f84700n;

    /* JADX INFO: renamed from: o */
    public float f84701o;

    /* JADX INFO: renamed from: p */
    public int f84702p;

    /* JADX INFO: renamed from: q */
    public float f84703q;

    /* JADX INFO: renamed from: r */
    public int f84704r;

    /* JADX INFO: renamed from: s */
    public int f84705s;

    /* JADX INFO: renamed from: t */
    public int f84706t;

    /* JADX INFO: renamed from: u */
    public RectF f84707u;

    /* JADX INFO: renamed from: v */
    public c f84708v;

    /* JADX INFO: renamed from: w */
    public InterfaceC15738b f84709w;

    /* JADX INFO: renamed from: x */
    public d f84710x;

    /* JADX INFO: renamed from: mi.d$a */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (C15996d.this.f84709w != null) {
                C15996d.this.f84709w.mo63507f();
            }
            C15996d.this.f84687a = 5;
        }
    }

    /* JADX INFO: renamed from: mi.d$b */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (C13120f.m70503a()) {
                return;
            }
            int i10 = C15996d.this.f84687a;
            C15996d c15996d = C15996d.this;
            if (i10 != 3) {
                c15996d.f84687a = 1;
                return;
            }
            if (c15996d.f84709w != null) {
                C15996d.this.f84709w.mo63504c();
            }
            C15996d.this.f84687a = 4;
            C15996d.this.f84710x.start();
        }
    }

    /* JADX INFO: renamed from: mi.d$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C15996d.this.f84687a = 3;
            if (C15413a.m79781a() != 1) {
                C15996d.this.f84687a = 1;
                if (C15996d.this.f84709w != null) {
                    C15996d.this.f84709w.mo63505d();
                    return;
                }
            }
            C15996d c15996d = C15996d.this;
            c15996d.m81673v(c15996d.f84700n, C15996d.this.f84700n + C15996d.this.f84695i, C15996d.this.f84701o, C15996d.this.f84701o - C15996d.this.f84696j);
        }
    }

    /* JADX INFO: renamed from: mi.d$d */
    public class d extends CountDownTimer {
        public d(long j10, long j11) {
            super(j10, j11);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            C15996d.this.m81669r();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j10) {
            C15996d.this.m81674w(j10);
        }
    }

    public C15996d(Context context, int i10) {
        super(context);
        this.f84689c = -300503530;
        this.f84690d = -287515428;
        this.f84691e = -1;
        this.f84702p = i10;
        float f10 = i10 / 2.0f;
        this.f84699m = f10;
        this.f84700n = f10;
        this.f84701o = f10 * 0.75f;
        this.f84694h = i10 / 15;
        int i11 = i10 / 8;
        this.f84695i = i11;
        this.f84696j = i11;
        Paint paint = new Paint();
        this.f84693g = paint;
        paint.setAntiAlias(true);
        this.f84703q = LlmConfig.TEMPERATURE_MIN;
        this.f84708v = new c();
        this.f84687a = 1;
        this.f84688b = BNMapObserver.EventMapView.EVENT_MAP_SAVE_SCREEN;
        this.f84704r = 10000;
        this.f84705s = 1500;
        int i12 = this.f84702p;
        int i13 = this.f84695i;
        this.f84697k = ((i13 * 2) + i12) / 2;
        this.f84698l = (i12 + (i13 * 2)) / 2;
        float f11 = this.f84697k;
        float f12 = this.f84699m;
        int i14 = this.f84695i;
        float f13 = this.f84694h;
        float f14 = this.f84698l;
        this.f84707u = new RectF(f11 - ((i14 + f12) - (f13 / 2.0f)), f14 - ((i14 + f12) - (f13 / 2.0f)), f11 + ((i14 + f12) - (f13 / 2.0f)), f14 + ((f12 + i14) - (f13 / 2.0f)));
        int i15 = this.f84704r;
        this.f84710x = new d(i15, i15 / 360);
    }

    public int getButtonFeatures() {
        return this.f84688b;
    }

    /* JADX INFO: renamed from: n */
    public final void m81665n() {
        int i10;
        removeCallbacks(this.f84708v);
        int i11 = this.f84687a;
        if (i11 != 2) {
            if (i11 == 3 || i11 == 4) {
                this.f84710x.cancel();
                m81669r();
            }
        } else if (this.f84709w == null || !((i10 = this.f84688b) == 257 || i10 == 259)) {
            this.f84687a = 1;
        } else {
            m81672u(this.f84701o);
        }
        this.f84687a = 1;
    }

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ void m81666o(ValueAnimator valueAnimator) {
        this.f84701o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f84693g.setStyle(Paint.Style.FILL);
        this.f84693g.setColor(this.f84690d);
        canvas.drawCircle(this.f84697k, this.f84698l, this.f84700n, this.f84693g);
        this.f84693g.setColor(this.f84691e);
        canvas.drawCircle(this.f84697k, this.f84698l, this.f84701o, this.f84693g);
        if (this.f84687a == 4) {
            this.f84693g.setColor(this.f84689c);
            this.f84693g.setStyle(Paint.Style.STROKE);
            this.f84693g.setStrokeWidth(this.f84694h);
            canvas.drawArc(this.f84707u, -90.0f, this.f84703q, false, this.f84693g);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f84702p;
        int i13 = this.f84695i;
        setMeasuredDimension((i13 * 2) + i12, i12 + (i13 * 2));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC15738b interfaceC15738b;
        int i10;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                m81665n();
            } else if (action == 2 && (interfaceC15738b = this.f84709w) != null && this.f84687a == 4 && ((i10 = this.f84688b) == 258 || i10 == 259)) {
                interfaceC15738b.mo63502a(this.f84692f - motionEvent.getY());
            }
        } else if (motionEvent.getPointerCount() <= 1 && this.f84687a == 1) {
            this.f84692f = motionEvent.getY();
            this.f84687a = 2;
            int i11 = this.f84688b;
            if (i11 == 258 || i11 == 259) {
                postDelayed(this.f84708v, 500L);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ void m81667p(ValueAnimator valueAnimator) {
        this.f84700n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ void m81668q(ValueAnimator valueAnimator) {
        this.f84701o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        invalidate();
    }

    /* JADX INFO: renamed from: r */
    public void m81669r() {
        InterfaceC15738b interfaceC15738b = this.f84709w;
        if (interfaceC15738b != null) {
            int i10 = this.f84706t;
            if (i10 < this.f84705s) {
                interfaceC15738b.mo63503b(i10);
            } else {
                interfaceC15738b.mo63506e(i10);
            }
        }
        m81670s();
    }

    /* JADX INFO: renamed from: s */
    public final void m81670s() {
        this.f84687a = 5;
        this.f84703q = LlmConfig.TEMPERATURE_MIN;
        invalidate();
        float f10 = this.f84700n;
        float f11 = this.f84699m;
        m81673v(f10, f11, this.f84701o, 0.75f * f11);
    }

    public void setButtonFeatures(int i10) {
        this.f84688b = i10;
    }

    public void setCaptureListener(InterfaceC15738b interfaceC15738b) {
        this.f84709w = interfaceC15738b;
    }

    public void setDuration(int i10) {
        this.f84704r = i10;
        this.f84710x = new d(i10, i10 / 360);
    }

    public void setMinDuration(int i10) {
        this.f84705s = i10;
    }

    /* JADX INFO: renamed from: t */
    public void m81671t() {
        this.f84687a = 1;
    }

    /* JADX INFO: renamed from: u */
    public final void m81672u(float f10) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, 0.75f * f10, f10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mi.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84686a.m81666o(valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new a());
        valueAnimatorOfFloat.setDuration(50L);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: v */
    public final void m81673v(float f10, float f11, float f12, float f13) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f12, f13);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mi.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84684a.m81667p(valueAnimator);
            }
        });
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: mi.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f84685a.m81668q(valueAnimator);
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.addListener(new b());
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(100L);
        animatorSet.start();
    }

    /* JADX INFO: renamed from: w */
    public final void m81674w(long j10) {
        int i10 = this.f84704r;
        this.f84706t = (int) (((long) i10) - j10);
        this.f84703q = 360.0f - ((j10 / i10) * 360.0f);
        invalidate();
    }
}
