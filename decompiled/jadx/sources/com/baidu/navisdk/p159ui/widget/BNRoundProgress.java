package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class BNRoundProgress extends View {
    private static final String TAG = "BNRoundProgress";
    private int mCenter;
    private RectF mOval;
    private Paint mPaint;
    private int mProgress;
    private int mProgressColor;
    private int mRadius;
    private int mRoundColor;
    private int mRoundWidth;
    private int mStartAngle;
    private String mText;
    private int mTextColor;
    private int mTextSize;
    private int max;
    private int style;

    public interface Stype {
        public static final int FILL = 1;
        public static final int STROKE = 0;
    }

    public BNRoundProgress(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mCenter = 0;
        this.mRadius = 0;
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        if (attributeSet == null) {
            this.mRoundColor = 9934743;
            this.mProgressColor = 16777215;
            this.mTextColor = 16777215;
            this.mTextSize = 15;
            this.mRoundWidth = 5;
            this.max = 100;
            this.style = 0;
            this.mStartAngle = -90;
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNRoundProgress);
        this.mRoundColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNRoundProgress_nsdk_bn_round_color, 9934743);
        this.mProgressColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNRoundProgress_nsdk_bn_progress_color, 16777215);
        this.mTextColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNRoundProgress_nsdk_round_text_color, 16777215);
        this.mTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNRoundProgress_nsdk_round_text_size, 15);
        this.mRoundWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNRoundProgress_nsdk_bn_round_width, 5);
        this.max = typedArrayObtainStyledAttributes.getInteger(C4662R.styleable.BNRoundProgress_nsdk_round_max_value, 100);
        this.style = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNRoundProgress_nsdk_bn_round_style, 0);
        this.mStartAngle = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNRoundProgress_nsdk_round_start_angle, -90);
        typedArrayObtainStyledAttributes.recycle();
    }

    public void onDestroy() {
        this.mPaint = null;
        this.mOval = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.mCenter <= 0) {
            this.mCenter = getWidth() / 2;
        }
        if (this.mRadius <= 0) {
            this.mRadius = (int) (this.mCenter - (this.mRoundWidth / 2.0f));
        }
        Paint paint = this.mPaint;
        if (paint == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "mPaint == null");
                return;
            }
            return;
        }
        paint.setColor(this.mRoundColor);
        Paint paint2 = this.mPaint;
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        this.mPaint.setStrokeWidth(this.mRoundWidth);
        float f10 = this.mCenter;
        canvas.drawCircle(f10, f10, this.mRadius, this.mPaint);
        this.mPaint.setStrokeWidth(this.mRoundWidth);
        this.mPaint.setColor(this.mProgressColor);
        if (this.mOval == null) {
            int i10 = this.mCenter;
            int i11 = this.mRadius;
            float f11 = i10 - i11;
            float f12 = i10 + i11;
            this.mOval = new RectF(f11, f11, f12, f12);
        }
        int i12 = this.style;
        if (i12 == 0) {
            canvas2 = canvas;
            this.mPaint.setStyle(style);
            canvas2.drawArc(this.mOval, this.mStartAngle, (this.mProgress * 360) / this.max, false, this.mPaint);
        } else if (i12 != 1) {
            canvas2 = canvas;
        } else {
            this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            int i13 = this.mProgress;
            if (i13 != 0) {
                canvas.drawArc(this.mOval, this.mStartAngle, (i13 * 360) / this.max, true, this.mPaint);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
        }
        if (TextUtils.isEmpty(this.mText)) {
            return;
        }
        this.mPaint.setStrokeWidth(LlmConfig.TEMPERATURE_MIN);
        this.mPaint.setColor(this.mTextColor);
        this.mPaint.setTextSize(this.mTextSize);
        this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaint.setTypeface(Typeface.DEFAULT_BOLD);
        float fMeasureText = this.mPaint.measureText(this.mText);
        String str = this.mText;
        int i14 = this.mCenter;
        canvas2.drawText(str, i14 - (fMeasureText / 2.0f), i14 + (this.mTextSize / 2), this.mPaint);
    }

    public synchronized void setProgress(int i10) {
        try {
            if (i10 < 0) {
                throw new IllegalArgumentException("progress not < 0");
            }
            int i11 = this.max;
            if (i10 > i11) {
                i10 = i11;
            }
            this.mProgress = i10;
            postInvalidate();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setProgressAndText(int i10, String str) {
        try {
            if (i10 < 0) {
                throw new IllegalArgumentException("progress not < 0");
            }
            int i11 = this.max;
            if (i10 > i11) {
                i10 = i11;
            }
            this.mProgress = i10;
            this.mText = str;
            postInvalidate();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public BNRoundProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNRoundProgress(Context context) {
        this(context, null);
    }

    public BNRoundProgress(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.mCenter = 0;
        this.mRadius = 0;
        init(context, attributeSet);
    }
}
