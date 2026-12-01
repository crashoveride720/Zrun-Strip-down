package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.C0762c1;
import com.baidu.p055ar.auth.FeatureCodes;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j */
/* JADX INFO: loaded from: classes.dex */
public class C1165j extends RecyclerView.AbstractC1133o implements RecyclerView.InterfaceC1138t {

    /* JADX INFO: renamed from: G */
    public static final int[] f5354G = {R.attr.state_pressed};

    /* JADX INFO: renamed from: H */
    public static final int[] f5355H = new int[0];

    /* JADX INFO: renamed from: C */
    public final ValueAnimator f5358C;

    /* JADX INFO: renamed from: D */
    public int f5359D;

    /* JADX INFO: renamed from: E */
    public final Runnable f5360E;

    /* JADX INFO: renamed from: F */
    public final RecyclerView.AbstractC1139u f5361F;

    /* JADX INFO: renamed from: d */
    public final int f5362d;

    /* JADX INFO: renamed from: e */
    public final int f5363e;

    /* JADX INFO: renamed from: f */
    public final StateListDrawable f5364f;

    /* JADX INFO: renamed from: g */
    public final Drawable f5365g;

    /* JADX INFO: renamed from: h */
    public final int f5366h;

    /* JADX INFO: renamed from: i */
    public final int f5367i;

    /* JADX INFO: renamed from: j */
    public final StateListDrawable f5368j;

    /* JADX INFO: renamed from: k */
    public final Drawable f5369k;

    /* JADX INFO: renamed from: l */
    public final int f5370l;

    /* JADX INFO: renamed from: m */
    public final int f5371m;

    /* JADX INFO: renamed from: n */
    public int f5372n;

    /* JADX INFO: renamed from: o */
    public int f5373o;

    /* JADX INFO: renamed from: p */
    public float f5374p;

    /* JADX INFO: renamed from: q */
    public int f5375q;

    /* JADX INFO: renamed from: r */
    public int f5376r;

    /* JADX INFO: renamed from: s */
    public float f5377s;

    /* JADX INFO: renamed from: v */
    public RecyclerView f5380v;

    /* JADX INFO: renamed from: t */
    public int f5378t = 0;

    /* JADX INFO: renamed from: u */
    public int f5379u = 0;

    /* JADX INFO: renamed from: w */
    public boolean f5381w = false;

    /* JADX INFO: renamed from: x */
    public boolean f5382x = false;

    /* JADX INFO: renamed from: y */
    public int f5383y = 0;

    /* JADX INFO: renamed from: z */
    public int f5384z = 0;

    /* JADX INFO: renamed from: A */
    public final int[] f5356A = new int[2];

    /* JADX INFO: renamed from: B */
    public final int[] f5357B = new int[2];

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1165j.this.m6289j(500);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$b */
    public class b extends RecyclerView.AbstractC1139u {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1139u
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            C1165j.this.m6300u(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$c */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        public boolean f5387a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f5387a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f5387a) {
                this.f5387a = false;
                return;
            }
            float fFloatValue = ((Float) C1165j.this.f5358C.getAnimatedValue()).floatValue();
            C1165j c1165j = C1165j.this;
            if (fFloatValue == LlmConfig.TEMPERATURE_MIN) {
                c1165j.f5359D = 0;
                c1165j.m6297r(0);
            } else {
                c1165j.f5359D = 2;
                c1165j.m6294o();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$d */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            C1165j.this.f5364f.setAlpha(iFloatValue);
            C1165j.this.f5365g.setAlpha(iFloatValue);
            C1165j.this.m6294o();
        }
    }

    public C1165j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
        this.f5358C = valueAnimatorOfFloat;
        this.f5359D = 0;
        this.f5360E = new a();
        this.f5361F = new b();
        this.f5364f = stateListDrawable;
        this.f5365g = drawable;
        this.f5368j = stateListDrawable2;
        this.f5369k = drawable2;
        this.f5366h = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f5367i = Math.max(i10, drawable.getIntrinsicWidth());
        this.f5370l = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f5371m = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f5362d = i11;
        this.f5363e = i12;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        m6282c(recyclerView);
    }

    /* JADX INFO: renamed from: c */
    public void m6282c(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5380v;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m6284e();
        }
        this.f5380v = recyclerView;
        if (recyclerView != null) {
            m6298s();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m6283d() {
        this.f5380v.removeCallbacks(this.f5360E);
    }

    /* JADX INFO: renamed from: e */
    public final void m6284e() {
        this.f5380v.removeItemDecoration(this);
        this.f5380v.removeOnItemTouchListener(this);
        this.f5380v.removeOnScrollListener(this.f5361F);
        m6283d();
    }

    /* JADX INFO: renamed from: f */
    public final void m6285f(Canvas canvas) {
        int i10 = this.f5379u;
        int i11 = this.f5370l;
        int i12 = i10 - i11;
        int i13 = this.f5376r;
        int i14 = this.f5375q;
        int i15 = i13 - (i14 / 2);
        this.f5368j.setBounds(0, 0, i14, i11);
        this.f5369k.setBounds(0, 0, this.f5378t, this.f5371m);
        canvas.translate(LlmConfig.TEMPERATURE_MIN, i12);
        this.f5369k.draw(canvas);
        canvas.translate(i15, LlmConfig.TEMPERATURE_MIN);
        this.f5368j.draw(canvas);
        canvas.translate(-i15, -i12);
    }

    /* JADX INFO: renamed from: g */
    public final void m6286g(Canvas canvas) {
        int i10 = this.f5378t;
        int i11 = this.f5366h;
        int i12 = i10 - i11;
        int i13 = this.f5373o;
        int i14 = this.f5372n;
        int i15 = i13 - (i14 / 2);
        this.f5364f.setBounds(0, 0, i11, i14);
        this.f5365g.setBounds(0, 0, this.f5367i, this.f5379u);
        if (!m6291l()) {
            canvas.translate(i12, LlmConfig.TEMPERATURE_MIN);
            this.f5365g.draw(canvas);
            canvas.translate(LlmConfig.TEMPERATURE_MIN, i15);
            this.f5364f.draw(canvas);
            canvas.translate(-i12, -i15);
            return;
        }
        this.f5365g.draw(canvas);
        canvas.translate(this.f5366h, i15);
        canvas.scale(-1.0f, 1.0f);
        this.f5364f.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f5366h, -i15);
    }

    /* JADX INFO: renamed from: h */
    public final int[] m6287h() {
        int[] iArr = this.f5357B;
        int i10 = this.f5363e;
        iArr[0] = i10;
        iArr[1] = this.f5378t - i10;
        return iArr;
    }

    /* JADX INFO: renamed from: i */
    public final int[] m6288i() {
        int[] iArr = this.f5356A;
        int i10 = this.f5363e;
        iArr[0] = i10;
        iArr[1] = this.f5379u - i10;
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    public void m6289j(int i10) {
        int i11 = this.f5359D;
        if (i11 == 1) {
            this.f5358C.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.f5359D = 3;
        ValueAnimator valueAnimator = this.f5358C;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), LlmConfig.TEMPERATURE_MIN);
        this.f5358C.setDuration(i10);
        this.f5358C.start();
    }

    /* JADX INFO: renamed from: k */
    public final void m6290k(float f10) {
        int[] iArrM6287h = m6287h();
        float fMax = Math.max(iArrM6287h[0], Math.min(iArrM6287h[1], f10));
        if (Math.abs(this.f5376r - fMax) < 2.0f) {
            return;
        }
        int iM6296q = m6296q(this.f5377s, fMax, iArrM6287h, this.f5380v.computeHorizontalScrollRange(), this.f5380v.computeHorizontalScrollOffset(), this.f5378t);
        if (iM6296q != 0) {
            this.f5380v.scrollBy(iM6296q, 0);
        }
        this.f5377s = fMax;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m6291l() {
        return C0762c1.m3952A(this.f5380v) == 1;
    }

    /* JADX INFO: renamed from: m */
    public boolean m6292m(float f10, float f11) {
        if (f11 < this.f5379u - this.f5370l) {
            return false;
        }
        int i10 = this.f5376r;
        int i11 = this.f5375q;
        return f10 >= ((float) (i10 - (i11 / 2))) && f10 <= ((float) (i10 + (i11 / 2)));
    }

    /* JADX INFO: renamed from: n */
    public boolean m6293n(float f10, float f11) {
        if (m6291l()) {
            if (f10 > this.f5366h) {
                return false;
            }
        } else if (f10 < this.f5378t - this.f5366h) {
            return false;
        }
        int i10 = this.f5373o;
        int i11 = this.f5372n;
        return f11 >= ((float) (i10 - (i11 / 2))) && f11 <= ((float) (i10 + (i11 / 2)));
    }

    /* JADX INFO: renamed from: o */
    public void m6294o() {
        this.f5380v.invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1133o
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0) {
        if (this.f5378t != this.f5380v.getWidth() || this.f5379u != this.f5380v.getHeight()) {
            this.f5378t = this.f5380v.getWidth();
            this.f5379u = this.f5380v.getHeight();
            m6297r(0);
        } else if (this.f5359D != 0) {
            if (this.f5381w) {
                m6286g(canvas);
            }
            if (this.f5382x) {
                m6285f(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f5383y;
        if (i10 != 1) {
            return i10 == 2;
        }
        boolean zM6293n = m6293n(motionEvent.getX(), motionEvent.getY());
        boolean zM6292m = m6292m(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0 || (!zM6293n && !zM6292m)) {
            return false;
        }
        if (zM6292m) {
            this.f5384z = 1;
            this.f5377s = (int) motionEvent.getX();
        } else if (zM6293n) {
            this.f5384z = 2;
            this.f5374p = (int) motionEvent.getY();
        }
        m6297r(2);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
    public void onRequestDisallowInterceptTouchEvent(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC1138t
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f5383y == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM6293n = m6293n(motionEvent.getX(), motionEvent.getY());
            boolean zM6292m = m6292m(motionEvent.getX(), motionEvent.getY());
            if (zM6293n || zM6292m) {
                if (zM6292m) {
                    this.f5384z = 1;
                    this.f5377s = (int) motionEvent.getX();
                } else if (zM6293n) {
                    this.f5384z = 2;
                    this.f5374p = (int) motionEvent.getY();
                }
                m6297r(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f5383y == 2) {
            this.f5374p = LlmConfig.TEMPERATURE_MIN;
            this.f5377s = LlmConfig.TEMPERATURE_MIN;
            m6297r(1);
            this.f5384z = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f5383y == 2) {
            m6299t();
            if (this.f5384z == 1) {
                m6290k(motionEvent.getX());
            }
            if (this.f5384z == 2) {
                m6301v(motionEvent.getY());
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m6295p(int i10) {
        m6283d();
        this.f5380v.postDelayed(this.f5360E, i10);
    }

    /* JADX INFO: renamed from: q */
    public final int m6296q(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    /* JADX INFO: renamed from: r */
    public void m6297r(int i10) {
        if (i10 == 2 && this.f5383y != 2) {
            this.f5364f.setState(f5354G);
            m6283d();
        }
        if (i10 == 0) {
            m6294o();
        } else {
            m6299t();
        }
        if (this.f5383y == 2 && i10 != 2) {
            this.f5364f.setState(f5355H);
            m6295p(FeatureCodes.FACE);
        } else if (i10 == 1) {
            m6295p(1500);
        }
        this.f5383y = i10;
    }

    /* JADX INFO: renamed from: s */
    public final void m6298s() {
        this.f5380v.addItemDecoration(this);
        this.f5380v.addOnItemTouchListener(this);
        this.f5380v.addOnScrollListener(this.f5361F);
    }

    /* JADX INFO: renamed from: t */
    public void m6299t() {
        int i10 = this.f5359D;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f5358C.cancel();
            }
        }
        this.f5359D = 1;
        ValueAnimator valueAnimator = this.f5358C;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f5358C.setDuration(500L);
        this.f5358C.setStartDelay(0L);
        this.f5358C.start();
    }

    /* JADX INFO: renamed from: u */
    public void m6300u(int i10, int i11) {
        int iComputeVerticalScrollRange = this.f5380v.computeVerticalScrollRange();
        int i12 = this.f5379u;
        this.f5381w = iComputeVerticalScrollRange - i12 > 0 && i12 >= this.f5362d;
        int iComputeHorizontalScrollRange = this.f5380v.computeHorizontalScrollRange();
        int i13 = this.f5378t;
        boolean z10 = iComputeHorizontalScrollRange - i13 > 0 && i13 >= this.f5362d;
        this.f5382x = z10;
        boolean z11 = this.f5381w;
        if (!z11 && !z10) {
            if (this.f5383y != 0) {
                m6297r(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f5373o = (int) ((f10 * (i11 + (f10 / 2.0f))) / iComputeVerticalScrollRange);
            this.f5372n = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
        }
        if (this.f5382x) {
            float f11 = i13;
            this.f5376r = (int) ((f11 * (i10 + (f11 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f5375q = Math.min(i13, (i13 * i13) / iComputeHorizontalScrollRange);
        }
        int i14 = this.f5383y;
        if (i14 == 0 || i14 == 1) {
            m6297r(1);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m6301v(float f10) {
        int[] iArrM6288i = m6288i();
        float fMax = Math.max(iArrM6288i[0], Math.min(iArrM6288i[1], f10));
        if (Math.abs(this.f5373o - fMax) < 2.0f) {
            return;
        }
        int iM6296q = m6296q(this.f5374p, fMax, iArrM6288i, this.f5380v.computeVerticalScrollRange(), this.f5380v.computeVerticalScrollOffset(), this.f5379u);
        if (iM6296q != 0) {
            this.f5380v.scrollBy(0, iM6296q);
        }
        this.f5374p = fMax;
    }
}
