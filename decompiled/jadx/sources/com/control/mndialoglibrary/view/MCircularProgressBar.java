package com.control.mndialoglibrary.view;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.control.mndialoglibrary.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class MCircularProgressBar extends View {

    /* JADX INFO: renamed from: a */
    public float f39901a;

    /* JADX INFO: renamed from: b */
    public float f39902b;

    /* JADX INFO: renamed from: c */
    public float f39903c;

    /* JADX INFO: renamed from: d */
    public float f39904d;

    /* JADX INFO: renamed from: e */
    public int f39905e;

    /* JADX INFO: renamed from: f */
    public int f39906f;

    /* JADX INFO: renamed from: g */
    public long f39907g;

    /* JADX INFO: renamed from: h */
    public int f39908h;

    /* JADX INFO: renamed from: i */
    public RectF f39909i;

    /* JADX INFO: renamed from: j */
    public Paint f39910j;

    /* JADX INFO: renamed from: k */
    public Paint f39911k;

    /* JADX INFO: renamed from: com.control.mndialoglibrary.view.MCircularProgressBar$a */
    public class C8240a implements ValueAnimator.AnimatorUpdateListener {
        public C8240a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MCircularProgressBar.this.f39901a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MCircularProgressBar.this.postInvalidate();
        }
    }

    public MCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f39901a = LlmConfig.TEMPERATURE_MIN;
        this.f39902b = LlmConfig.TEMPERATURE_MIN;
        this.f39903c = 10.0f;
        this.f39904d = 10.0f;
        this.f39905e = -16777216;
        this.f39906f = -7829368;
        this.f39907g = 300L;
        this.f39908h = -90;
        m43749b(context, attributeSet);
    }

    /* JADX INFO: renamed from: b */
    public final void m43749b(Context context, AttributeSet attributeSet) {
        this.f39909i = new RectF();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.MNCircularProgressBar, 0, 0);
        try {
            this.f39901a = typedArrayObtainStyledAttributes.getFloat(R$styleable.MNCircularProgressBar_mn_progress, this.f39901a);
            this.f39903c = typedArrayObtainStyledAttributes.getDimension(R$styleable.MNCircularProgressBar_mn_progressbar_width, this.f39903c);
            this.f39904d = typedArrayObtainStyledAttributes.getDimension(R$styleable.MNCircularProgressBar_mn_background_progressbar_width, this.f39904d);
            this.f39905e = typedArrayObtainStyledAttributes.getInt(R$styleable.MNCircularProgressBar_mn_progressbar_color, this.f39905e);
            this.f39906f = typedArrayObtainStyledAttributes.getInt(R$styleable.MNCircularProgressBar_mn_background_progressbar_color, this.f39906f);
            typedArrayObtainStyledAttributes.recycle();
            Paint paint = new Paint(1);
            this.f39910j = paint;
            paint.setColor(this.f39906f);
            Paint paint2 = this.f39910j;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            this.f39910j.setStrokeWidth(this.f39904d);
            Paint paint3 = new Paint(1);
            this.f39911k = paint3;
            paint3.setColor(this.f39905e);
            this.f39911k.setStyle(style);
            this.f39911k.setStrokeWidth(this.f39903c);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m43750c(float f10, boolean z10) {
        this.f39901a = f10 <= 100.0f ? f10 : 100.0f;
        if (!z10) {
            invalidate();
        } else {
            m43752e();
            this.f39902b = f10;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m43751d(float f10, int i10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "progress", f10);
        objectAnimatorOfFloat.setDuration(i10);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
    }

    /* JADX INFO: renamed from: e */
    public void m43752e() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f39902b, this.f39901a);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(this.f39907g);
        valueAnimatorOfFloat.addUpdateListener(new C8240a());
        valueAnimatorOfFloat.start();
    }

    public int getBackgroundColor() {
        return this.f39906f;
    }

    public float getBackgroundProgressBarWidth() {
        return this.f39904d;
    }

    public int getColor() {
        return this.f39905e;
    }

    public float getProgress() {
        return this.f39901a;
    }

    public float getProgressBarWidth() {
        return this.f39903c;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawOval(this.f39909i, this.f39910j);
        canvas.drawArc(this.f39909i, this.f39908h, (this.f39901a * 360.0f) / 100.0f, false, this.f39911k);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int iMin = Math.min(View.getDefaultSize(getSuggestedMinimumWidth(), i10), View.getDefaultSize(getSuggestedMinimumHeight(), i11));
        setMeasuredDimension(iMin, iMin);
        float f10 = this.f39903c;
        float f11 = this.f39904d;
        if (f10 <= f11) {
            f10 = f11;
        }
        RectF rectF = this.f39909i;
        float f12 = f10 / 2.0f;
        float f13 = LlmConfig.TEMPERATURE_MIN + f12;
        float f14 = iMin - f12;
        rectF.set(f13, f13, f14, f14);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f39906f = i10;
        this.f39910j.setColor(i10);
        invalidate();
        requestLayout();
    }

    public void setBackgroundProgressBarWidth(float f10) {
        this.f39904d = f10;
        this.f39910j.setStrokeWidth(f10);
        requestLayout();
        invalidate();
    }

    public void setColor(int i10) {
        this.f39905e = i10;
        this.f39911k.setColor(i10);
        invalidate();
        requestLayout();
    }

    public void setProgress(float f10) {
        m43750c(f10, true);
    }

    public void setProgressBarWidth(float f10) {
        this.f39903c = f10;
        this.f39911k.setStrokeWidth(f10);
        requestLayout();
        invalidate();
    }

    public void setProgressWithAnimation(float f10) {
        m43751d(f10, 1500);
    }
}
