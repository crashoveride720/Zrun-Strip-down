package com.kongzue.dialogx.util.views;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.ProgressViewInterface;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class ProgressView extends View implements ProgressViewInterface {
    public static long PROGRESSING_ANIMATOR_DURATION = 1000;
    public static final int STATUS_ERROR = 3;
    public static final int STATUS_LOADING = 0;
    public static final int STATUS_PROGRESSING = 4;
    public static final int STATUS_SUCCESS = 1;
    public static final int STATUS_WARNING = 2;
    public static long TIP_ANIMATOR_DURATION = 300;
    private float changeStatusAngle;
    private int color;
    private float currentRotateDegrees;
    private ValueAnimator followAnimator;
    private float followRotateDegrees;
    private float halfSweepA;
    private float halfSweepAMaxValue;
    private float halfSweepAMinValue;
    private Interpolator interpolator;
    private boolean isInited;
    private int line1X;
    private int line1Y;
    private int line2X;
    private int line2Y;
    private float mCenterX;
    private float mCenterY;
    Paint mPaint;
    private float mRadius;
    private boolean noShowLoading;
    private float nowLoadingProgressEndAngle;
    private float nowLoadingProgressValue;
    private RectF oval;
    private ValueAnimator rotateAnimator;
    private int status;
    private int successStep;
    private ValueAnimator tickAnimator;
    private float tickAnimatorValue;
    private Runnable tickShowRunnable;
    Runnable waitArticulationAnimationRunnable;
    private int width;

    public ProgressView(Context context) {
        super(context);
        this.status = 0;
        this.width = dip2px(2.0f);
        this.color = -1;
        this.halfSweepAMaxValue = 180.0f;
        this.halfSweepAMinValue = 80.0f;
        this.mPaint = new Paint();
        this.isInited = false;
        this.mRadius = 100.0f;
        this.successStep = 0;
        this.line1X = 0;
        this.line1Y = 0;
        this.line2X = 0;
        this.line2Y = 0;
        init(null);
    }

    private int dip2px(float f10) {
        return (int) ((f10 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    private void drawDoneMark(int i10, Canvas canvas) {
        TimeInterpolator interpolator = this.rotateAnimator.getInterpolator();
        Interpolator interpolator2 = this.interpolator;
        if (interpolator != interpolator2) {
            this.rotateAnimator.setInterpolator(interpolator2);
        }
        Runnable runnable = this.tickShowRunnable;
        if (runnable != null) {
            runnable.run();
            this.tickShowRunnable = null;
            if (DialogX.useHaptic) {
                if (i10 == 1) {
                    performHapticFeedback(3);
                } else if (i10 == 2) {
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.kongzue.dialogx.util.views.ProgressView.3
                        @Override // java.lang.Runnable
                        public void run() {
                            ProgressView.this.performHapticFeedback(0);
                        }
                    }, (long) (TIP_ANIMATOR_DURATION * 0.8f));
                } else if (i10 == 3) {
                    performHapticFeedback(3);
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.kongzue.dialogx.util.views.ProgressView.4
                        @Override // java.lang.Runnable
                        public void run() {
                            ProgressView.this.performHapticFeedback(3);
                        }
                    }, (long) (TIP_ANIMATOR_DURATION * 0.5f));
                }
            }
        }
        if (i10 == 1) {
            showSuccessTick(canvas);
        } else if (i10 == 2) {
            showWarningTick(canvas);
        } else {
            if (i10 != 3) {
                return;
            }
            showErrorTick(canvas);
        }
    }

    private void init(AttributeSet attributeSet) {
        synchronized (ProgressView.class) {
            try {
                if (this.isInited) {
                    return;
                }
                this.isInited = true;
                if (attributeSet != null) {
                    TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C11401R.styleable.ProgressView);
                    this.width = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.ProgressView_progressStrokeWidth, dip2px(2.0f));
                    this.color = typedArrayObtainStyledAttributes.getDimensionPixelSize(C11401R.styleable.ProgressView_progressStrokeColor, this.color);
                    typedArrayObtainStyledAttributes.recycle();
                }
                this.mPaint.setAntiAlias(true);
                this.mPaint.setStyle(Paint.Style.STROKE);
                this.mPaint.setStrokeWidth(this.width);
                this.mPaint.setStrokeCap(Paint.Cap.ROUND);
                this.mPaint.setColor(this.color);
                if (!isInEditMode()) {
                    this.halfSweepA = (this.halfSweepAMaxValue - this.halfSweepAMinValue) / 2.0f;
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 365.0f);
                    this.rotateAnimator = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.setDuration(1000L);
                    this.rotateAnimator.setInterpolator(new LinearInterpolator());
                    this.rotateAnimator.setRepeatCount(-1);
                    this.rotateAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.util.views.ProgressView.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ProgressView.this.currentRotateDegrees = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            ProgressView.this.invalidate();
                        }
                    });
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 365.0f);
                    this.followAnimator = valueAnimatorOfFloat2;
                    valueAnimatorOfFloat2.setDuration(1500L);
                    this.followAnimator.setInterpolator(new LinearInterpolator());
                    this.followAnimator.setRepeatCount(-1);
                    this.followAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.util.views.ProgressView.2
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            ProgressView.this.followRotateDegrees = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        }
                    });
                    this.followAnimator.start();
                    this.rotateAnimator.start();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initTipAnimator(int i10, Interpolator interpolator) {
        this.interpolator = interpolator;
        this.status = i10;
        if (this.successStep == 0) {
            this.waitArticulationAnimationRunnable = new Runnable() { // from class: com.kongzue.dialogx.util.views.ProgressView.8
                @Override // java.lang.Runnable
                public void run() {
                    ProgressView progressView = ProgressView.this;
                    progressView.initTipAnimator(progressView.status, ProgressView.this.interpolator);
                }
            };
            return;
        }
        ValueAnimator valueAnimator = this.tickAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.tickAnimator = null;
        }
        this.tickAnimatorValue = LlmConfig.TEMPERATURE_MIN;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
        this.tickAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(TIP_ANIMATOR_DURATION);
        this.tickAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.util.views.ProgressView.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ProgressView.this.tickAnimatorValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                ProgressView.this.invalidate();
            }
        });
        this.tickAnimator.start();
    }

    private void showErrorTick(Canvas canvas) {
        float f10 = this.mCenterY;
        float f11 = this.mRadius;
        int i10 = (int) (f10 - ((f11 * 4.0f) / 10.0f));
        int i11 = (int) (this.mCenterX + ((f11 * 4.0f) / 10.0f));
        float f12 = this.tickAnimatorValue;
        if (f12 < 0.5f) {
            float f13 = i10;
            float f14 = i11 - i10;
            int i12 = (int) ((f12 * 2.0f * f14) + f13);
            this.line1X = i12;
            int i13 = (int) ((f12 * 2.0f * f14) + f13);
            this.line1Y = i13;
            canvas.drawLine(f13, f13, i12, i13, this.mPaint);
            return;
        }
        float f15 = i10;
        float f16 = i11 - i10;
        this.line1X = (int) ((f12 * 2.0f * f16) + f15);
        this.line1Y = (int) ((f12 * 2.0f * f16) + f15);
        float f17 = i11;
        canvas.drawLine(f15, f15, f17, f17, this.mPaint);
        float f18 = this.tickAnimatorValue;
        int i14 = (int) (f17 - (((f18 - 0.5f) * 2.0f) * f16));
        this.line2X = i14;
        int i15 = (int) (f15 + ((f18 - 0.5f) * 2.0f * f16));
        this.line2Y = i15;
        canvas.drawLine(f17, f15, i14, i15, this.mPaint);
    }

    private void showSuccessTick(Canvas canvas) {
        float f10 = this.mRadius;
        float f11 = this.mCenterX;
        float f12 = (int) (f10 / 20.0f);
        int i10 = (int) ((f11 - (f10 / 10.0f)) - f12);
        int i11 = (int) (f11 - (f10 / 2.0f));
        int i12 = (int) (this.mCenterY + f12);
        int i13 = (int) (f11 + (f10 / 2.0f));
        float f13 = i11;
        int i14 = (int) (((i13 - i11) * this.tickAnimatorValue) + f13);
        Path path = new Path();
        path.moveTo(f13, i12);
        if (i14 < i10) {
            this.line1X = i14;
            int i15 = i12 + (i14 - i11);
            this.line1Y = i15;
            path.lineTo(i14, i15);
        } else {
            this.line1X = i10;
            int i16 = i12 + (i10 - i11);
            this.line1Y = i16;
            path.lineTo(i10, i16);
            this.line2X = i14;
            int i17 = this.line1Y - (i14 - this.line1X);
            this.line2Y = i17;
            path.lineTo(i14, i17);
        }
        canvas.drawPath(path, this.mPaint);
    }

    private void showWarningTick(Canvas canvas) {
        int i10 = (int) this.mCenterX;
        float f10 = this.mCenterY;
        float f11 = this.mRadius;
        int i11 = (int) (f10 - ((f11 * 1.0f) / 2.0f));
        int i12 = (int) (((1.0f * f11) / 8.0f) + f10);
        int i13 = (int) (f10 + ((f11 * 3.0f) / 7.0f));
        float f12 = this.tickAnimatorValue;
        Paint paint = this.mPaint;
        if (f12 < 0.9f) {
            float f13 = i10;
            float f14 = i11;
            canvas.drawLine(f13, f14, f13, f14 + ((i12 - i11) * f12), paint);
        } else {
            float f15 = i10;
            canvas.drawLine(f15, i11, f15, i12, paint);
            canvas.drawLine(f15, i13, f15, i13 + 1, this.mPaint);
        }
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public void error() {
        if (this.status != 4) {
            initTipAnimator(3, new DecelerateInterpolator(2.0f));
        } else {
            progress(1.0f);
            this.waitArticulationAnimationRunnable = new Runnable() { // from class: com.kongzue.dialogx.util.views.ProgressView.7
                @Override // java.lang.Runnable
                public void run() {
                    ProgressView.this.initTipAnimator(3, new DecelerateInterpolator(2.0f));
                }
            };
        }
    }

    public int getColor() {
        return this.color;
    }

    public int getStatus() {
        return this.status;
    }

    public int getStrokeWidth() {
        return this.width;
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public void loading() {
        this.noShowLoading = false;
        this.successStep = 0;
        this.line1X = 0;
        this.line1Y = 0;
        this.line2X = 0;
        this.line2Y = 0;
        this.status = 0;
        ValueAnimator valueAnimator = this.rotateAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.followAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.isInited = false;
        init(null);
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public void noLoading() {
        this.noShowLoading = true;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.rotateAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.followAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawArc(this.oval, LlmConfig.TEMPERATURE_MIN, 365.0f, false, this.mPaint);
            return;
        }
        if (this.noShowLoading) {
            canvas.drawArc(this.oval, LlmConfig.TEMPERATURE_MIN, 365.0f, false, this.mPaint);
            this.successStep = 2;
            drawDoneMark(this.status, canvas);
            return;
        }
        int i10 = this.status;
        if (i10 == 0) {
            float fSin = ((float) (((double) this.halfSweepA) * Math.sin(Math.toRadians(this.followRotateDegrees)))) + this.halfSweepA + (this.halfSweepAMinValue / 2.0f);
            float f10 = this.currentRotateDegrees;
            float f11 = f10 - fSin;
            this.nowLoadingProgressValue = f11;
            if (f11 < LlmConfig.TEMPERATURE_MIN) {
                this.nowLoadingProgressValue = f11 + 360.0f;
            }
            this.nowLoadingProgressEndAngle = fSin;
            this.changeStatusAngle = fSin < LlmConfig.TEMPERATURE_MIN ? 360.0f - fSin : fSin;
            canvas.drawArc(this.oval, f10, -fSin, false, this.mPaint);
            return;
        }
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            int i11 = this.successStep;
            if (i11 != 0) {
                if (i11 != 1) {
                    return;
                }
                canvas.drawArc(this.oval, LlmConfig.TEMPERATURE_MIN, 360.0f, false, this.mPaint);
                drawDoneMark(this.status, canvas);
                return;
            }
            float f12 = this.nowLoadingProgressEndAngle + 5.0f;
            this.nowLoadingProgressEndAngle = f12;
            canvas.drawArc(this.oval, this.nowLoadingProgressValue, f12, false, this.mPaint);
            if (this.nowLoadingProgressEndAngle - (360.0f - this.changeStatusAngle) >= this.nowLoadingProgressValue) {
                this.successStep = 1;
                Runnable runnable = this.waitArticulationAnimationRunnable;
                if (runnable != null) {
                    runnable.run();
                    this.waitArticulationAnimationRunnable = null;
                    return;
                }
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        int i12 = this.successStep;
        if (i12 != 0) {
            if (i12 != 1) {
                return;
            }
            canvas.drawArc(this.oval, LlmConfig.TEMPERATURE_MIN, 360.0f, false, this.mPaint);
            drawDoneMark(this.status, canvas);
            return;
        }
        canvas.drawArc(this.oval, -90.0f, this.currentRotateDegrees, false, this.mPaint);
        if (this.currentRotateDegrees == 365.0f) {
            this.successStep = 1;
            Runnable runnable2 = this.waitArticulationAnimationRunnable;
            if (runnable2 != null) {
                runnable2.run();
                this.waitArticulationAnimationRunnable = null;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.mCenterX = (i10 * 1.0f) / 2.0f;
        this.mCenterY = (i11 * 1.0f) / 2.0f;
        this.mRadius = (Math.min(getWidth(), getHeight()) / 2) - (this.width / 2);
        float f10 = this.mCenterX;
        float f11 = this.mRadius;
        float f12 = this.mCenterY;
        this.oval = new RectF(f10 - f11, f12 - f11, f10 + f11, f12 + f11);
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public void progress(float f10) {
        ValueAnimator valueAnimator = this.rotateAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.followAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        if (this.status != 4) {
            this.currentRotateDegrees = LlmConfig.TEMPERATURE_MIN;
        }
        this.noShowLoading = false;
        this.status = 4;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.currentRotateDegrees, f10 * 365.0f);
        this.rotateAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(PROGRESSING_ANIMATOR_DURATION);
        this.rotateAnimator.setInterpolator(new DecelerateInterpolator(2.0f));
        this.rotateAnimator.setRepeatCount(0);
        this.rotateAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.util.views.ProgressView.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                ProgressView.this.currentRotateDegrees = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                ProgressView.this.invalidate();
            }
        });
        this.rotateAnimator.start();
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public ProgressView setColor(int i10) {
        this.color = i10;
        Paint paint = this.mPaint;
        if (paint != null) {
            paint.setColor(i10);
        }
        return this;
    }

    public ProgressView setStrokeWidth(int i10) {
        this.width = i10;
        Paint paint = this.mPaint;
        if (paint != null) {
            paint.setStrokeWidth(i10);
        }
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public void success() {
        if (this.status != 4) {
            initTipAnimator(1, new AccelerateDecelerateInterpolator());
        } else {
            progress(1.0f);
            this.waitArticulationAnimationRunnable = new Runnable() { // from class: com.kongzue.dialogx.util.views.ProgressView.5
                @Override // java.lang.Runnable
                public void run() {
                    ProgressView.this.initTipAnimator(1, new AccelerateDecelerateInterpolator());
                }
            };
        }
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public void warning() {
        if (this.status != 4) {
            initTipAnimator(2, new AccelerateInterpolator(2.0f));
        } else {
            progress(1.0f);
            this.waitArticulationAnimationRunnable = new Runnable() { // from class: com.kongzue.dialogx.util.views.ProgressView.6
                @Override // java.lang.Runnable
                public void run() {
                    ProgressView.this.initTipAnimator(2, new AccelerateInterpolator(2.0f));
                }
            };
        }
    }

    @Override // com.kongzue.dialogx.interfaces.ProgressViewInterface
    public ProgressView whenShowTick(Runnable runnable) {
        this.tickShowRunnable = runnable;
        return this;
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.status = 0;
        this.width = dip2px(2.0f);
        this.color = -1;
        this.halfSweepAMaxValue = 180.0f;
        this.halfSweepAMinValue = 80.0f;
        this.mPaint = new Paint();
        this.isInited = false;
        this.mRadius = 100.0f;
        this.successStep = 0;
        this.line1X = 0;
        this.line1Y = 0;
        this.line2X = 0;
        this.line2Y = 0;
        init(attributeSet);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.status = 0;
        this.width = dip2px(2.0f);
        this.color = -1;
        this.halfSweepAMaxValue = 180.0f;
        this.halfSweepAMinValue = 80.0f;
        this.mPaint = new Paint();
        this.isInited = false;
        this.mRadius = 100.0f;
        this.successStep = 0;
        this.line1X = 0;
        this.line1Y = 0;
        this.line2X = 0;
        this.line2Y = 0;
        init(attributeSet);
    }
}
