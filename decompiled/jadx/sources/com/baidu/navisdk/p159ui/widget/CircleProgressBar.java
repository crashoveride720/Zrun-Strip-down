package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.baidu.navisdk.embed.C4662R;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class CircleProgressBar extends ProgressBar {
    private static final String COLOR_FFD3D3D5 = "#ffe3e3e5";
    private static final String COLOR_FFF2A670 = "#fff2a670";
    private static final int DEFAULT_LINE_COUNT = 45;
    private static final float DEFAULT_LINE_WIDTH = 4.0f;
    private static final String DEFAULT_PATTERN = "%d%%";
    private static final float DEFAULT_PROGRESS_STROKE_WIDTH = 1.0f;
    private static final float DEFAULT_PROGRESS_TEXT_SIZE = 11.0f;
    private static final float DEFAULT_START_DEGREE = -90.0f;
    private static final int LINE = 0;
    private static final int LINEAR = 0;
    private static final int RADIAL = 1;
    private static final int SOLID = 1;
    private static final int SOLID_LINE = 2;
    private static final int SWEEP = 2;
    private final Paint mBackgroundPaint;
    private Paint.Cap mCap;
    private float mCenterX;
    private float mCenterY;
    private boolean mDrawProgressText;
    private int mLineCount;
    private float mLineWidth;
    private int mProgressBackgroundColor;
    private int mProgressEndColor;
    private final Paint mProgressPaint;
    private final RectF mProgressRectF;
    private int mProgressStartColor;
    private float mProgressStrokeWidth;
    private int mProgressTextColor;
    private String mProgressTextFormatPattern;
    private final Paint mProgressTextPaint;
    private final Rect mProgressTextRect;
    private float mProgressTextSize;
    private float mRadius;
    private int mShader;
    private int mStyle;

    public CircleProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mProgressRectF = new RectF();
        this.mProgressTextRect = new Rect();
        this.mProgressPaint = new Paint(1);
        this.mBackgroundPaint = new Paint(1);
        this.mProgressTextPaint = new Paint(1);
        adjustIndeterminate();
        initFromAttributes(context, attributeSet);
        initPaint();
    }

    private void adjustIndeterminate() {
        try {
            Field declaredField = ProgressBar.class.getDeclaredField("mOnlyIndeterminate");
            declaredField.setAccessible(true);
            Boolean bool = Boolean.FALSE;
            declaredField.set(this, bool);
            Field declaredField2 = ProgressBar.class.getDeclaredField("mIndeterminate");
            declaredField2.setAccessible(true);
            declaredField2.set(this, bool);
            Field declaredField3 = ProgressBar.class.getDeclaredField("mCurrentDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(this, null);
        } catch (IllegalAccessException e10) {
            e10.printStackTrace();
        } catch (NoSuchFieldException e11) {
            e11.printStackTrace();
        }
    }

    private int dip2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void drawLineProgress(Canvas canvas) {
        float f10 = (float) (6.283185307179586d / ((double) this.mLineCount));
        float f11 = this.mRadius;
        float f12 = f11 - this.mLineWidth;
        int progress = (int) ((getProgress() / getMax()) * this.mLineCount);
        for (int i10 = 0; i10 < this.mLineCount; i10++) {
            double d10 = i10 * f10;
            float fSin = this.mCenterX + (((float) Math.sin(d10)) * f12);
            float fCos = this.mCenterX - (((float) Math.cos(d10)) * f12);
            float fSin2 = this.mCenterX + (((float) Math.sin(d10)) * f11);
            float fCos2 = this.mCenterX - (((float) Math.cos(d10)) * f11);
            if (i10 < progress) {
                canvas.drawLine(fSin, fCos, fSin2, fCos2, this.mProgressPaint);
            } else {
                canvas.drawLine(fSin, fCos, fSin2, fCos2, this.mBackgroundPaint);
            }
        }
    }

    private void drawProgress(Canvas canvas) {
        int i10 = this.mStyle;
        if (i10 == 1) {
            drawSolidProgress(canvas);
        } else if (i10 != 2) {
            drawLineProgress(canvas);
        } else {
            drawSolidLineProgress(canvas);
        }
    }

    private void drawProgressText(Canvas canvas) {
        if (this.mDrawProgressText) {
            String str = String.format(this.mProgressTextFormatPattern, Integer.valueOf(getProgress()));
            this.mProgressTextPaint.setTextSize(this.mProgressTextSize);
            this.mProgressTextPaint.setColor(this.mProgressTextColor);
            this.mProgressTextPaint.getTextBounds(str, 0, str.length(), this.mProgressTextRect);
            canvas.drawText(str, this.mCenterX, this.mCenterY + (this.mProgressTextRect.height() / 2), this.mProgressTextPaint);
        }
    }

    private void drawSolidLineProgress(Canvas canvas) {
        canvas.drawArc(this.mProgressRectF, DEFAULT_START_DEGREE, 360.0f, false, this.mBackgroundPaint);
        canvas.drawArc(this.mProgressRectF, DEFAULT_START_DEGREE, (getProgress() * 360.0f) / getMax(), false, this.mProgressPaint);
    }

    private void drawSolidProgress(Canvas canvas) {
        canvas.drawArc(this.mProgressRectF, DEFAULT_START_DEGREE, 360.0f, false, this.mBackgroundPaint);
        canvas.drawArc(this.mProgressRectF, DEFAULT_START_DEGREE, (getProgress() * 360.0f) / getMax(), true, this.mProgressPaint);
    }

    private void initFromAttributes(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNCircleProgressBar);
        this.mDrawProgressText = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNCircleProgressBar_nsdk_bn_draw_progress_text, true);
        this.mLineCount = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNCircleProgressBar_nsdk_bn_line_count, 45);
        this.mProgressTextFormatPattern = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_text_format_pattern) ? typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_text_format_pattern) : DEFAULT_PATTERN;
        this.mStyle = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNCircleProgressBar_nsdk_bn_style, 0);
        this.mShader = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_shader, 0);
        this.mCap = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_stroke_cap) ? Paint.Cap.values()[typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_stroke_cap, 0)] : Paint.Cap.BUTT;
        this.mLineWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNCircleProgressBar_nsdk_bn_line_width, dip2px(getContext(), 4.0f));
        this.mProgressTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_text_size, dip2px(getContext(), DEFAULT_PROGRESS_TEXT_SIZE));
        this.mProgressStrokeWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_stroke_width, dip2px(getContext(), 1.0f));
        this.mProgressStartColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_start_color, Color.parseColor(COLOR_FFF2A670));
        this.mProgressEndColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_end_color, Color.parseColor(COLOR_FFF2A670));
        this.mProgressTextColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_text_color, Color.parseColor(COLOR_FFF2A670));
        this.mProgressBackgroundColor = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNCircleProgressBar_nsdk_bn_progress_background_color, Color.parseColor(COLOR_FFD3D3D5));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initPaint() {
        this.mProgressTextPaint.setTextAlign(Paint.Align.CENTER);
        this.mProgressTextPaint.setTextSize(this.mProgressTextSize);
        this.mProgressPaint.setStyle(this.mStyle == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.mProgressPaint.setStrokeWidth(this.mProgressStrokeWidth);
        this.mProgressPaint.setColor(this.mProgressStartColor);
        this.mProgressPaint.setStrokeCap(this.mCap);
        this.mBackgroundPaint.setStyle(this.mStyle == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.mBackgroundPaint.setStrokeWidth(this.mProgressStrokeWidth);
        this.mBackgroundPaint.setColor(this.mProgressBackgroundColor);
        this.mBackgroundPaint.setStrokeCap(this.mCap);
    }

    private void updateProgressShader() {
        Shader linearGradient = null;
        if (this.mProgressStartColor == this.mProgressEndColor) {
            this.mProgressPaint.setShader(null);
            this.mProgressPaint.setColor(this.mProgressStartColor);
            return;
        }
        int i10 = this.mShader;
        if (i10 == 0) {
            RectF rectF = this.mProgressRectF;
            float f10 = rectF.left;
            linearGradient = new LinearGradient(f10, rectF.top, f10, rectF.bottom, this.mProgressStartColor, this.mProgressEndColor, Shader.TileMode.CLAMP);
        } else if (i10 == 1) {
            linearGradient = new RadialGradient(this.mCenterX, this.mCenterY, this.mRadius, this.mProgressStartColor, this.mProgressEndColor, Shader.TileMode.CLAMP);
        } else if (i10 == 2) {
            float degrees = (float) ((-90.0d) - ((this.mCap == Paint.Cap.BUTT && this.mStyle == 2) ? 0.0d : Math.toDegrees((float) (((((double) this.mProgressStrokeWidth) / 3.141592653589793d) * 2.0d) / ((double) this.mRadius)))));
            linearGradient = new SweepGradient(this.mCenterX, this.mCenterY, new int[]{this.mProgressStartColor, this.mProgressEndColor}, new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f});
            Matrix matrix = new Matrix();
            matrix.postRotate(degrees, this.mCenterX, this.mCenterY);
            linearGradient.setLocalMatrix(matrix);
        }
        this.mProgressPaint.setShader(linearGradient);
    }

    public Paint.Cap getCap() {
        return this.mCap;
    }

    public int getLineCount() {
        return this.mLineCount;
    }

    public float getLineWidth() {
        return this.mLineWidth;
    }

    public int getProgressBackgroundColor() {
        return this.mProgressBackgroundColor;
    }

    public int getProgressEndColor() {
        return this.mProgressEndColor;
    }

    public int getProgressStartColor() {
        return this.mProgressStartColor;
    }

    public float getProgressStrokeWidth() {
        return this.mProgressStrokeWidth;
    }

    public int getProgressTextColor() {
        return this.mProgressTextColor;
    }

    public String getProgressTextFormatPattern() {
        return this.mProgressTextFormatPattern;
    }

    public float getProgressTextSize() {
        return this.mProgressTextSize;
    }

    public int getShader() {
        return this.mShader;
    }

    public int getStyle() {
        return this.mStyle;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        drawProgress(canvas);
        drawProgressText(canvas);
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float f10 = i10 / 2;
        this.mCenterX = f10;
        float f11 = i11 / 2;
        this.mCenterY = f11;
        float fMin = Math.min(f10, f11);
        this.mRadius = fMin;
        RectF rectF = this.mProgressRectF;
        float f12 = this.mCenterY;
        rectF.top = f12 - fMin;
        rectF.bottom = f12 + fMin;
        float f13 = this.mCenterX;
        rectF.left = f13 - fMin;
        rectF.right = f13 + fMin;
        updateProgressShader();
        RectF rectF2 = this.mProgressRectF;
        float f14 = this.mProgressStrokeWidth / 2.0f;
        rectF2.inset(f14, f14);
    }

    public void setCap(Paint.Cap cap) {
        this.mCap = cap;
        this.mProgressPaint.setStrokeCap(cap);
        this.mBackgroundPaint.setStrokeCap(cap);
        invalidate();
    }

    public void setLineCount(int i10) {
        this.mLineCount = i10;
        invalidate();
    }

    public void setLineWidth(float f10) {
        this.mLineWidth = f10;
        invalidate();
    }

    public void setProgressBackgroundColor(int i10) {
        this.mProgressBackgroundColor = i10;
        this.mBackgroundPaint.setColor(i10);
        invalidate();
    }

    public void setProgressEndColor(int i10) {
        this.mProgressEndColor = i10;
        updateProgressShader();
        invalidate();
    }

    public void setProgressStartColor(int i10) {
        this.mProgressStartColor = i10;
        updateProgressShader();
        invalidate();
    }

    public void setProgressStrokeWidth(float f10) {
        this.mProgressStrokeWidth = f10;
        float f11 = f10 / 2.0f;
        this.mProgressRectF.inset(f11, f11);
        invalidate();
    }

    public void setProgressTextColor(int i10) {
        this.mProgressTextColor = i10;
        invalidate();
    }

    public void setProgressTextFormatPattern(String str) {
        this.mProgressTextFormatPattern = str;
        invalidate();
    }

    public void setProgressTextSize(float f10) {
        this.mProgressTextSize = f10;
        invalidate();
    }

    public void setShader(int i10) {
        this.mShader = i10;
        updateProgressShader();
        invalidate();
    }

    public void setStyle(int i10) {
        this.mStyle = i10;
        this.mProgressPaint.setStyle(i10 == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        this.mBackgroundPaint.setStyle(this.mStyle == 1 ? Paint.Style.FILL : Paint.Style.STROKE);
        invalidate();
    }

    public CircleProgressBar(Context context) {
        this(context, null);
    }
}
