package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.C0762c1;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.C10412w;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p333ff.C13670a;
import p659uf.C19075a;
import p681vf.C19501i;

/* JADX INFO: loaded from: classes4.dex */
class ClockHandView extends View {

    /* JADX INFO: renamed from: a */
    public final int f63875a;

    /* JADX INFO: renamed from: b */
    public final TimeInterpolator f63876b;

    /* JADX INFO: renamed from: c */
    public final ValueAnimator f63877c;

    /* JADX INFO: renamed from: d */
    public boolean f63878d;

    /* JADX INFO: renamed from: e */
    public float f63879e;

    /* JADX INFO: renamed from: f */
    public float f63880f;

    /* JADX INFO: renamed from: g */
    public boolean f63881g;

    /* JADX INFO: renamed from: h */
    public final int f63882h;

    /* JADX INFO: renamed from: i */
    public boolean f63883i;

    /* JADX INFO: renamed from: j */
    public final List<InterfaceC10527b> f63884j;

    /* JADX INFO: renamed from: k */
    public final int f63885k;

    /* JADX INFO: renamed from: l */
    public final float f63886l;

    /* JADX INFO: renamed from: m */
    public final Paint f63887m;

    /* JADX INFO: renamed from: n */
    public final RectF f63888n;

    /* JADX INFO: renamed from: o */
    public final int f63889o;

    /* JADX INFO: renamed from: p */
    public float f63890p;

    /* JADX INFO: renamed from: q */
    public boolean f63891q;

    /* JADX INFO: renamed from: r */
    public double f63892r;

    /* JADX INFO: renamed from: s */
    public int f63893s;

    /* JADX INFO: renamed from: t */
    public int f63894t;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$a */
    public class C10526a extends AnimatorListenerAdapter {
        public C10526a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ClockHandView$b */
    public interface InterfaceC10527b {
        /* JADX INFO: renamed from: a */
        void mo61510a(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f63877c = new ValueAnimator();
        this.f63884j = new ArrayList();
        Paint paint = new Paint();
        this.f63887m = paint;
        this.f63888n = new RectF();
        this.f63894t = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ClockHandView, i10, R$style.Widget_MaterialComponents_TimePicker_Clock);
        this.f63875a = C19501i.m93683f(context, R$attr.motionDurationLong2, 200);
        this.f63876b = C19501i.m93684g(context, R$attr.motionEasingEmphasizedInterpolator, C13670a.f76474b);
        this.f63893s = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_materialCircleRadius, 0);
        this.f63885k = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.f63889o = resources.getDimensionPixelSize(R$dimen.material_clock_hand_stroke_width);
        this.f63886l = resources.getDimensionPixelSize(R$dimen.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m61530m(LlmConfig.TEMPERATURE_MIN);
        this.f63882h = ViewConfiguration.get(context).getScaledTouchSlop();
        C0762c1.m4037x0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m61518a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.m61532o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    /* JADX INFO: renamed from: b */
    public void m61519b(InterfaceC10527b interfaceC10527b) {
        this.f63884j.add(interfaceC10527b);
    }

    /* JADX INFO: renamed from: c */
    public final void m61520c(float f10, float f11) {
        this.f63894t = C19075a.m92465a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) m61525h(2)) + C10412w.m60784c(getContext(), 12) ? 1 : 2;
    }

    /* JADX INFO: renamed from: d */
    public final void m61521d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iM61525h = m61525h(this.f63894t);
        float f10 = width;
        float f11 = iM61525h;
        float fCos = (((float) Math.cos(this.f63892r)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.f63892r))) + f12;
        this.f63887m.setStrokeWidth(LlmConfig.TEMPERATURE_MIN);
        canvas.drawCircle(fCos, fSin, this.f63885k, this.f63887m);
        double dSin = Math.sin(this.f63892r);
        double dCos = Math.cos(this.f63892r);
        double d10 = iM61525h - this.f63885k;
        this.f63887m.setStrokeWidth(this.f63889o);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.f63887m);
        canvas.drawCircle(f10, f12, this.f63886l, this.f63887m);
    }

    /* JADX INFO: renamed from: e */
    public RectF m61522e() {
        return this.f63888n;
    }

    /* JADX INFO: renamed from: f */
    public final int m61523f(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    /* JADX INFO: renamed from: g */
    public float m61524g() {
        return this.f63890p;
    }

    /* JADX INFO: renamed from: h */
    public final int m61525h(int i10) {
        int i11 = this.f63893s;
        return i10 == 2 ? Math.round(i11 * 0.66f) : i11;
    }

    /* JADX INFO: renamed from: i */
    public int m61526i() {
        return this.f63885k;
    }

    /* JADX INFO: renamed from: j */
    public final Pair<Float, Float> m61527j(float f10) {
        float fM61524g = m61524g();
        if (Math.abs(fM61524g - f10) > 180.0f) {
            if (fM61524g > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fM61524g < 180.0f && f10 > 180.0f) {
                fM61524g += 360.0f;
            }
        }
        return new Pair<>(Float.valueOf(fM61524g), Float.valueOf(f10));
    }

    /* JADX INFO: renamed from: k */
    public final boolean m61528k(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fM61523f = m61523f(f10, f11);
        boolean z13 = false;
        boolean z14 = m61524g() != fM61523f;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f63878d) {
            z13 = true;
        }
        m61531n(fM61523f, z13);
        return true;
    }

    /* JADX INFO: renamed from: l */
    public void m61529l(int i10) {
        this.f63893s = i10;
        invalidate();
    }

    /* JADX INFO: renamed from: m */
    public void m61530m(float f10) {
        m61531n(f10, false);
    }

    /* JADX INFO: renamed from: n */
    public void m61531n(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f63877c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            m61532o(f10, false);
            return;
        }
        Pair<Float, Float> pairM61527j = m61527j(f10);
        this.f63877c.setFloatValues(((Float) pairM61527j.first).floatValue(), ((Float) pairM61527j.second).floatValue());
        this.f63877c.setDuration(this.f63875a);
        this.f63877c.setInterpolator(this.f63876b);
        this.f63877c.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.a
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.m61518a(this.f63913a, valueAnimator2);
            }
        });
        this.f63877c.addListener(new C10526a());
        this.f63877c.start();
    }

    /* JADX INFO: renamed from: o */
    public final void m61532o(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.f63890p = f11;
        this.f63892r = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fM61525h = m61525h(this.f63894t);
        float fCos = width + (((float) Math.cos(this.f63892r)) * fM61525h);
        float fSin = height + (fM61525h * ((float) Math.sin(this.f63892r)));
        RectF rectF = this.f63888n;
        int i10 = this.f63885k;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator<InterfaceC10527b> it = this.f63884j.iterator();
        while (it.hasNext()) {
            it.next().mo61510a(f11, z10);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m61521d(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f63877c.isRunning()) {
            return;
        }
        m61530m(m61524g());
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.f63879e = x10;
            this.f63880f = y10;
            this.f63881g = true;
            this.f63891q = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.f63879e);
            int i11 = (int) (y10 - this.f63880f);
            this.f63881g = (i10 * i10) + (i11 * i11) > this.f63882h;
            z11 = this.f63891q;
            boolean z13 = actionMasked == 1;
            if (this.f63883i) {
                m61520c(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.f63891q |= m61528k(x10, y10, z11, z10, z12);
        return true;
    }

    /* JADX INFO: renamed from: p */
    public void m61533p(boolean z10) {
        if (this.f63883i && !z10) {
            this.f63894t = 1;
        }
        this.f63883i = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.materialClockStyle);
    }
}
