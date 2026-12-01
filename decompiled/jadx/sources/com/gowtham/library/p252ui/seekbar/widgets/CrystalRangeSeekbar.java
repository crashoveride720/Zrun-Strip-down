package com.gowtham.library.p252ui.seekbar.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.gowtham.library.C10686R;
import com.gowtham.library.p252ui.seekbar.interfaces.OnRangeSeekbarChangeListener;
import com.gowtham.library.p252ui.seekbar.interfaces.OnRangeSeekbarFinalValueListener;
import com.zijun.voicelib.llm.LlmConfig;
import p382i1.C14435a;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes4.dex */
public class CrystalRangeSeekbar extends View {
    private static final int INVALID_POINTER_ID = 255;
    private final float NO_FIXED_GAP;
    private final float NO_STEP;
    private float _barHeight;
    private Paint _paint;
    private RectF _rect;
    private float absoluteMaxStartValue;
    private float absoluteMaxValue;
    private float absoluteMinStartValue;
    private float absoluteMinValue;
    private int barColor;
    private int barColorMode;
    private int barGradientEnd;
    private int barGradientStart;
    private float barHeight;
    private int barHighlightColor;
    private int barHighlightColorMode;
    private int barHighlightGradientEnd;
    private int barHighlightGradientStart;
    private float barPadding;
    private float cornerRadius;
    private int dataType;
    private float fixGap;
    private float gap;
    private Drawable leftDrawable;
    private Drawable leftDrawablePressed;
    private Bitmap leftThumb;
    private int leftThumbColor;
    private int leftThumbColorNormal;
    private int leftThumbColorPressed;
    private Bitmap leftThumbPressed;
    private int mActivePointerId;
    private boolean mIsDragging;
    private float maxStartValue;
    private float maxValue;
    private float minStartValue;
    private float minValue;
    private double normalizedMaxValue;
    private double normalizedMinValue;
    private OnRangeSeekbarChangeListener onRangeSeekbarChangeListener;
    private OnRangeSeekbarFinalValueListener onRangeSeekbarFinalValueListener;
    private int pointerIndex;
    private Thumb pressedThumb;
    private RectF rectLeftThumb;
    private RectF rectRightThumb;
    private Drawable rightDrawable;
    private Drawable rightDrawablePressed;
    private Bitmap rightThumb;
    private int rightThumbColor;
    private int rightThumbColorNormal;
    private int rightThumbColorPressed;
    private Bitmap rightThumbPressed;
    private boolean seekBarTouchEnabled;
    private float steps;
    private float thumbDiameter;
    private float thumbHeight;
    private float thumbWidth;

    public static final class ColorMode {
        public static final int GRADIENT = 1;
        public static final int SOLID = 0;
    }

    public static final class DataType {
        public static final int BYTE = 5;
        public static final int DOUBLE = 1;
        public static final int FLOAT = 3;
        public static final int INTEGER = 2;
        public static final int LONG = 0;
        public static final int SHORT = 4;
    }

    public enum Thumb {
        MIN,
        MAX
    }

    public CrystalRangeSeekbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.NO_STEP = -1.0f;
        this.NO_FIXED_GAP = -1.0f;
        this.mActivePointerId = 255;
        this.normalizedMinValue = 0.0d;
        this.normalizedMaxValue = 100.0d;
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10686R.styleable.CrystalRangeSeekbar);
        try {
            this.cornerRadius = getCornerRadius(typedArrayObtainStyledAttributes);
            this.minValue = getMinValue(typedArrayObtainStyledAttributes);
            this.maxValue = getMaxValue(typedArrayObtainStyledAttributes);
            this.minStartValue = getMinStartValue(typedArrayObtainStyledAttributes);
            this.maxStartValue = getMaxStartValue(typedArrayObtainStyledAttributes);
            this.steps = getSteps(typedArrayObtainStyledAttributes);
            this.gap = getGap(typedArrayObtainStyledAttributes);
            this.fixGap = getFixedGap(typedArrayObtainStyledAttributes);
            this._barHeight = getBarHeight(typedArrayObtainStyledAttributes);
            this.barColorMode = getBarColorMode(typedArrayObtainStyledAttributes);
            this.barColor = getBarColor(typedArrayObtainStyledAttributes);
            this.barGradientStart = getBarGradientStart(typedArrayObtainStyledAttributes);
            this.barGradientEnd = getBarGradientEnd(typedArrayObtainStyledAttributes);
            this.barHighlightColorMode = getBarHighlightColorMode(typedArrayObtainStyledAttributes);
            this.barHighlightColor = getBarHighlightColor(typedArrayObtainStyledAttributes);
            this.barHighlightGradientStart = getBarHighlightGradientStart(typedArrayObtainStyledAttributes);
            this.barHighlightGradientEnd = getBarHighlightGradientEnd(typedArrayObtainStyledAttributes);
            this.leftThumbColorNormal = getLeftThumbColor(typedArrayObtainStyledAttributes);
            this.rightThumbColorNormal = getRightThumbColor(typedArrayObtainStyledAttributes);
            this.leftThumbColorPressed = getLeftThumbColorPressed(typedArrayObtainStyledAttributes);
            this.rightThumbColorPressed = getRightThumbColorPressed(typedArrayObtainStyledAttributes);
            this.leftDrawable = getLeftDrawable(typedArrayObtainStyledAttributes);
            this.rightDrawable = getRightDrawable(typedArrayObtainStyledAttributes);
            this.leftDrawablePressed = getLeftDrawablePressed(typedArrayObtainStyledAttributes);
            this.rightDrawablePressed = getRightDrawablePressed(typedArrayObtainStyledAttributes);
            this.thumbDiameter = getDiameter(typedArrayObtainStyledAttributes);
            this.dataType = getDataType(typedArrayObtainStyledAttributes);
            this.seekBarTouchEnabled = isSeekBarTouchEnabled(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
            init();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private void addFixGap(boolean z10) {
        if (z10) {
            double d10 = this.normalizedMinValue;
            float f10 = this.fixGap;
            double d11 = d10 + ((double) f10);
            this.normalizedMaxValue = d11;
            if (d11 >= 100.0d) {
                this.normalizedMaxValue = 100.0d;
                this.normalizedMinValue = 100.0d - ((double) f10);
                return;
            }
            return;
        }
        double d12 = this.normalizedMaxValue;
        float f11 = this.fixGap;
        double d13 = d12 - ((double) f11);
        this.normalizedMinValue = d13;
        if (d13 <= 0.0d) {
            this.normalizedMinValue = 0.0d;
            this.normalizedMaxValue = 0.0d + ((double) f11);
        }
    }

    private void addMaxGap() {
        double d10 = this.normalizedMaxValue;
        float f10 = this.gap;
        if (d10 - ((double) f10) < this.normalizedMinValue) {
            double d11 = d10 - ((double) f10);
            this.normalizedMinValue = d11;
            double dMax = Math.max(0.0d, Math.min(100.0d, Math.min(d11, d10)));
            this.normalizedMinValue = dMax;
            double d12 = this.normalizedMaxValue;
            float f11 = this.gap;
            if (d12 <= ((double) f11) + dMax) {
                this.normalizedMaxValue = dMax + ((double) f11);
            }
        }
    }

    private void addMinGap() {
        double d10 = this.normalizedMinValue;
        float f10 = this.gap;
        if (((double) f10) + d10 > this.normalizedMaxValue) {
            double d11 = ((double) f10) + d10;
            this.normalizedMaxValue = d11;
            double dMax = Math.max(0.0d, Math.min(100.0d, Math.max(d11, d10)));
            this.normalizedMaxValue = dMax;
            double d12 = this.normalizedMinValue;
            float f11 = this.gap;
            if (d12 >= dMax - ((double) f11)) {
                this.normalizedMinValue = dMax - ((double) f11);
            }
        }
    }

    private void attemptClaimDrag() {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    private Thumb evalPressedThumb(float f10) {
        Thumb thumb;
        boolean zIsInThumbRange = isInThumbRange(f10, this.normalizedMinValue);
        boolean zIsInThumbRange2 = isInThumbRange(f10, this.normalizedMaxValue);
        if (zIsInThumbRange && zIsInThumbRange2) {
            thumb = f10 / ((float) getWidth()) > 0.5f ? Thumb.MIN : Thumb.MAX;
        } else if (zIsInThumbRange) {
            thumb = Thumb.MIN;
        } else {
            thumb = zIsInThumbRange2 ? Thumb.MAX : null;
        }
        return (this.seekBarTouchEnabled && thumb == null) ? findClosestThumb(f10) : thumb;
    }

    private Thumb findClosestThumb(float f10) {
        float fNormalizedToScreen = normalizedToScreen(this.normalizedMinValue);
        float fNormalizedToScreen2 = normalizedToScreen(this.normalizedMaxValue);
        if (f10 >= fNormalizedToScreen2) {
            return Thumb.MAX;
        }
        if (f10 > fNormalizedToScreen && Math.abs(fNormalizedToScreen - f10) >= Math.abs(fNormalizedToScreen2 - f10)) {
            return Thumb.MAX;
        }
        return Thumb.MIN;
    }

    private <T extends Number> Number formatValue(T t10) throws IllegalArgumentException {
        Double d10 = (Double) t10;
        int i10 = this.dataType;
        if (i10 == 0) {
            return Long.valueOf(d10.longValue());
        }
        if (i10 == 1) {
            return d10;
        }
        if (i10 == 2) {
            return Long.valueOf(Math.round(d10.doubleValue()));
        }
        if (i10 == 3) {
            return Float.valueOf(d10.floatValue());
        }
        if (i10 == 4) {
            return Short.valueOf(d10.shortValue());
        }
        if (i10 == 5) {
            return Byte.valueOf(d10.byteValue());
        }
        C14435a.m75372a("Number class '", t10.getClass().getName(), "' is not supported");
        return null;
    }

    private boolean isInThumbRange(float f10, double d10) {
        float fNormalizedToScreen = normalizedToScreen(d10);
        float thumbWidth = fNormalizedToScreen - (getThumbWidth() / 2.0f);
        float thumbWidth2 = (getThumbWidth() / 2.0f) + fNormalizedToScreen;
        float thumbWidth3 = f10 - (getThumbWidth() / 2.0f);
        if (fNormalizedToScreen <= getWidth() - this.thumbWidth) {
            f10 = thumbWidth3;
        }
        return f10 >= thumbWidth && f10 <= thumbWidth2;
    }

    private float normalizedToScreen(double d10) {
        return (((float) d10) / 100.0f) * (getWidth() - (this.barPadding * 2.0f));
    }

    private double normalizedToValue(double d10) {
        float f10 = this.maxValue;
        float f11 = this.minValue;
        return ((d10 / 100.0d) * ((double) (f10 - f11))) + ((double) f11);
    }

    private void onStartTrackingTouch() {
        this.mIsDragging = true;
    }

    private void onStopTrackingTouch() {
        this.mIsDragging = false;
    }

    private double screenToNormalized(float f10) {
        double width = getWidth();
        float f11 = this.barPadding;
        if (width <= f11 * 2.0f) {
            return 0.0d;
        }
        double d10 = width - ((double) (2.0f * f11));
        return Math.min(100.0d, Math.max(0.0d, ((((double) f10) / d10) * 100.0d) - ((((double) f11) / d10) * 100.0d)));
    }

    private void setMaxStartValue() {
        float f10 = this.maxStartValue;
        if (f10 <= this.absoluteMaxValue) {
            float f11 = this.absoluteMinValue;
            if (f10 <= f11 || f10 < this.absoluteMinStartValue) {
                return;
            }
            float fMax = Math.max(this.absoluteMaxStartValue, f11);
            float f12 = this.absoluteMinValue;
            float f13 = ((fMax - f12) / (this.absoluteMaxValue - f12)) * 100.0f;
            this.maxStartValue = f13;
            setNormalizedMaxValue(f13);
        }
    }

    private void setMinStartValue() {
        float f10 = this.minStartValue;
        if (f10 <= this.minValue || f10 > this.maxValue) {
            return;
        }
        float fMin = Math.min(f10, this.absoluteMaxValue);
        float f11 = this.absoluteMinValue;
        float f12 = ((fMin - f11) / (this.absoluteMaxValue - f11)) * 100.0f;
        this.minStartValue = f12;
        setNormalizedMinValue(f12);
    }

    private void setNormalizedMaxValue(double d10) {
        this.normalizedMaxValue = Math.max(0.0d, Math.min(100.0d, Math.max(d10, this.normalizedMinValue)));
        float f10 = this.fixGap;
        if (f10 == -1.0f || f10 <= LlmConfig.TEMPERATURE_MIN) {
            addMaxGap();
        } else {
            addFixGap(false);
        }
        invalidate();
    }

    private void setNormalizedMinValue(double d10) {
        this.normalizedMinValue = Math.max(0.0d, Math.min(100.0d, Math.min(d10, this.normalizedMaxValue)));
        float f10 = this.fixGap;
        if (f10 == -1.0f || f10 <= LlmConfig.TEMPERATURE_MIN) {
            addMinGap();
        } else {
            addFixGap(true);
        }
        invalidate();
    }

    public void apply() {
        this.normalizedMinValue = 0.0d;
        this.normalizedMaxValue = 100.0d;
        float fMax = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(this.gap, this.absoluteMaxValue - this.absoluteMinValue));
        float f10 = this.absoluteMaxValue;
        this.gap = (fMax / (f10 - this.absoluteMinValue)) * 100.0f;
        float f11 = this.fixGap;
        if (f11 != -1.0f) {
            this.fixGap = (Math.min(f11, f10) / (this.absoluteMaxValue - this.absoluteMinValue)) * 100.0f;
            addFixGap(true);
        }
        this.thumbWidth = getThumbWidth();
        this.thumbHeight = getThumbHeight();
        this.barHeight = getBarHeight();
        this.barPadding = this.thumbWidth * 0.5f;
        float f12 = this.minStartValue;
        if (f12 <= this.absoluteMinValue) {
            this.minStartValue = LlmConfig.TEMPERATURE_MIN;
            setNormalizedMinValue(LlmConfig.TEMPERATURE_MIN);
        } else {
            float f13 = this.absoluteMaxValue;
            if (f12 >= f13) {
                this.minStartValue = f13;
                setMinStartValue();
            } else {
                setMinStartValue();
            }
        }
        float f14 = this.maxStartValue;
        if (f14 < this.absoluteMinStartValue || f14 <= this.absoluteMinValue) {
            this.maxStartValue = LlmConfig.TEMPERATURE_MIN;
            setNormalizedMaxValue(LlmConfig.TEMPERATURE_MIN);
        } else {
            float f15 = this.absoluteMaxValue;
            if (f14 >= f15) {
                this.maxStartValue = f15;
                setMaxStartValue();
            } else {
                setMaxStartValue();
            }
        }
        invalidate();
        OnRangeSeekbarChangeListener onRangeSeekbarChangeListener = this.onRangeSeekbarChangeListener;
        if (onRangeSeekbarChangeListener != null) {
            onRangeSeekbarChangeListener.valueChanged(getSelectedMinValue(), getSelectedMaxValue());
        }
    }

    public void drawBar(Canvas canvas, Paint paint, RectF rectF) {
        float f10 = this.cornerRadius;
        canvas.drawRoundRect(rectF, f10, f10, paint);
    }

    public void drawHighlightBar(Canvas canvas, Paint paint, RectF rectF) {
        float f10 = this.cornerRadius;
        canvas.drawRoundRect(rectF, f10, f10, paint);
    }

    public void drawLeftThumbWithColor(Canvas canvas, Paint paint, RectF rectF) {
        canvas.drawOval(rectF, paint);
    }

    public void drawLeftThumbWithImage(Canvas canvas, Paint paint, RectF rectF, Bitmap bitmap) {
        canvas.drawBitmap(bitmap, rectF.left, rectF.top, paint);
    }

    public void drawRightThumbWithColor(Canvas canvas, Paint paint, RectF rectF) {
        canvas.drawOval(rectF, paint);
    }

    public void drawRightThumbWithImage(Canvas canvas, Paint paint, RectF rectF, Bitmap bitmap) {
        canvas.drawBitmap(bitmap, rectF.left, rectF.top, paint);
    }

    public int getBarColor(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_bar_color, -7829368);
    }

    public int getBarColorMode(TypedArray typedArray) {
        return typedArray.getInt(C10686R.styleable.CrystalRangeSeekbar_bar_color_mode, 0);
    }

    public int getBarGradientEnd(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_bar_gradient_end, -12303292);
    }

    public int getBarGradientStart(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_bar_gradient_start, -7829368);
    }

    public float getBarHeight() {
        float f10 = this._barHeight;
        return f10 > LlmConfig.TEMPERATURE_MIN ? f10 : this.thumbHeight * 0.5f * 0.3f;
    }

    public int getBarHighlightColor(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_bar_highlight_color, -16777216);
    }

    public int getBarHighlightColorMode(TypedArray typedArray) {
        return typedArray.getInt(C10686R.styleable.CrystalRangeSeekbar_bar_highlight_color_mode, 0);
    }

    public int getBarHighlightGradientEnd(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_bar_highlight_gradient_end, -16777216);
    }

    public int getBarHighlightGradientStart(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_bar_highlight_gradient_start, -12303292);
    }

    public float getBarPadding() {
        return this.thumbWidth * 0.5f;
    }

    public Bitmap getBitmap(Drawable drawable) {
        if (drawable != null) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        return null;
    }

    public float getCornerRadius(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_corner_radius, LlmConfig.TEMPERATURE_MIN);
    }

    public int getDataType(TypedArray typedArray) {
        return typedArray.getInt(C10686R.styleable.CrystalRangeSeekbar_data_type, 2);
    }

    public float getDiameter(TypedArray typedArray) {
        return typedArray.getDimensionPixelSize(C10686R.styleable.CrystalRangeSeekbar_thumb_diameter, getResources().getDimensionPixelSize(C10686R.dimen.thumb_height));
    }

    public float getFixedGap(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_fix_gap, -1.0f);
    }

    public float getGap(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_gap, LlmConfig.TEMPERATURE_MIN);
    }

    public Drawable getLeftDrawable(TypedArray typedArray) {
        return typedArray.getDrawable(C10686R.styleable.CrystalRangeSeekbar_left_thumb_image);
    }

    public Drawable getLeftDrawablePressed(TypedArray typedArray) {
        return typedArray.getDrawable(C10686R.styleable.CrystalRangeSeekbar_left_thumb_image_pressed);
    }

    public int getLeftThumbColor(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_left_thumb_color, -16777216);
    }

    public int getLeftThumbColorPressed(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_left_thumb_color_pressed, -12303292);
    }

    public RectF getLeftThumbRect() {
        return this.rectLeftThumb;
    }

    public float getMaxStartValue(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_max_start_value, this.maxValue);
    }

    public float getMaxValue(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_max_value, 100.0f);
    }

    public int getMeasureSpecHeight(int i10) {
        int iRound = Math.round(this.thumbHeight);
        return View.MeasureSpec.getMode(i10) != 0 ? Math.min(iRound, View.MeasureSpec.getSize(i10)) : iRound;
    }

    public int getMeasureSpecWith(int i10) {
        if (View.MeasureSpec.getMode(i10) != 0) {
            return View.MeasureSpec.getSize(i10);
        }
        return 200;
    }

    public float getMinStartValue(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_min_start_value, this.minValue);
    }

    public float getMinValue(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_min_value, LlmConfig.TEMPERATURE_MIN);
    }

    public Thumb getPressedThumb() {
        return this.pressedThumb;
    }

    public Drawable getRightDrawable(TypedArray typedArray) {
        return typedArray.getDrawable(C10686R.styleable.CrystalRangeSeekbar_right_thumb_image);
    }

    public Drawable getRightDrawablePressed(TypedArray typedArray) {
        return typedArray.getDrawable(C10686R.styleable.CrystalRangeSeekbar_right_thumb_image_pressed);
    }

    public int getRightThumbColor(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_right_thumb_color, -16777216);
    }

    public int getRightThumbColorPressed(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalRangeSeekbar_right_thumb_color_pressed, -12303292);
    }

    public RectF getRightThumbRect() {
        return this.rectRightThumb;
    }

    public Number getSelectedMaxValue() {
        double d10 = this.normalizedMaxValue;
        float f10 = this.steps;
        if (f10 > LlmConfig.TEMPERATURE_MIN && f10 <= Math.abs(this.absoluteMaxValue) / 2.0f) {
            float f11 = (this.steps / (this.absoluteMaxValue - this.absoluteMinValue)) * 100.0f;
            double d11 = f11;
            double d12 = d10 % d11;
            d10 = d12 > ((double) (f11 / 2.0f)) ? (d10 - d12) + d11 : d10 - d12;
        } else if (this.steps != -1.0f) {
            C10718c.m61696a(this.steps);
            return null;
        }
        return formatValue(Double.valueOf(normalizedToValue(d10)));
    }

    public Number getSelectedMinValue() {
        double d10 = this.normalizedMinValue;
        float f10 = this.steps;
        if (f10 > LlmConfig.TEMPERATURE_MIN && f10 <= Math.abs(this.absoluteMaxValue) / 2.0f) {
            float f11 = (this.steps / (this.absoluteMaxValue - this.absoluteMinValue)) * 100.0f;
            double d11 = f11;
            double d12 = d10 % d11;
            d10 = d12 > ((double) (f11 / 2.0f)) ? (d10 - d12) + d11 : d10 - d12;
        } else if (this.steps != -1.0f) {
            C10718c.m61696a(this.steps);
            return null;
        }
        return formatValue(Double.valueOf(normalizedToValue(d10)));
    }

    public float getSteps(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalRangeSeekbar_steps, -1.0f);
    }

    public float getThumbDiameter() {
        float f10 = this.thumbDiameter;
        return f10 > LlmConfig.TEMPERATURE_MIN ? f10 : getResources().getDimension(C10686R.dimen.thumb_width);
    }

    public float getThumbHeight() {
        Bitmap bitmap = this.leftThumb;
        return bitmap != null ? bitmap.getHeight() : getThumbDiameter();
    }

    public float getThumbWidth() {
        Bitmap bitmap = this.leftThumb;
        return bitmap != null ? bitmap.getWidth() : getThumbDiameter();
    }

    public void init() {
        this.absoluteMinValue = this.minValue;
        this.absoluteMaxValue = this.maxValue;
        this.leftThumbColor = this.leftThumbColorNormal;
        this.rightThumbColor = this.rightThumbColorNormal;
        this.leftThumb = getBitmap(this.leftDrawable);
        this.rightThumb = getBitmap(this.rightDrawable);
        this.leftThumbPressed = getBitmap(this.leftDrawablePressed);
        Bitmap bitmap = getBitmap(this.rightDrawablePressed);
        this.rightThumbPressed = bitmap;
        Bitmap bitmap2 = this.leftThumbPressed;
        if (bitmap2 == null) {
            bitmap2 = this.leftThumb;
        }
        this.leftThumbPressed = bitmap2;
        if (bitmap == null) {
            bitmap = this.rightThumb;
        }
        this.rightThumbPressed = bitmap;
        float fMax = Math.max(LlmConfig.TEMPERATURE_MIN, Math.min(this.gap, this.absoluteMaxValue - this.absoluteMinValue));
        float f10 = this.absoluteMaxValue;
        this.gap = (fMax / (f10 - this.absoluteMinValue)) * 100.0f;
        float f11 = this.fixGap;
        if (f11 != -1.0f) {
            this.fixGap = (Math.min(f11, f10) / (this.absoluteMaxValue - this.absoluteMinValue)) * 100.0f;
            addFixGap(true);
        }
        this.thumbWidth = getThumbWidth();
        this.thumbHeight = getThumbHeight();
        this.barHeight = getBarHeight();
        this.barPadding = getBarPadding();
        this._paint = new Paint(1);
        this._rect = new RectF();
        this.rectLeftThumb = new RectF();
        this.rectRightThumb = new RectF();
        this.pressedThumb = null;
        setMinStartValue();
        setMaxStartValue();
        setWillNotDraw(false);
    }

    public boolean isSeekBarTouchEnabled(TypedArray typedArray) {
        return typedArray.getBoolean(C10686R.styleable.CrystalRangeSeekbar_seek_bar_touch_enabled, false);
    }

    public final void log(Object obj) {
        Log.d("CRS=>", String.valueOf(obj));
    }

    @Override // android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isInEditMode()) {
            return;
        }
        setupBar(canvas, this._paint, this._rect);
        setupHighlightBar(canvas, this._paint, this._rect);
        setupLeftThumb(canvas, this._paint, this._rect);
        setupRightThumb(canvas, this._paint, this._rect);
    }

    @Override // android.view.View
    public synchronized void onMeasure(int i10, int i11) {
        setMeasuredDimension(getMeasureSpecWith(i10), getMeasureSpecHeight(i11));
    }

    @Override // android.view.View
    public synchronized boolean onTouchEvent(MotionEvent motionEvent) {
        try {
            if (!isEnabled()) {
                return false;
            }
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                int pointerId = motionEvent.getPointerId(motionEvent.getPointerCount() - 1);
                this.mActivePointerId = pointerId;
                int iFindPointerIndex = motionEvent.findPointerIndex(pointerId);
                this.pointerIndex = iFindPointerIndex;
                Thumb thumbEvalPressedThumb = evalPressedThumb(motionEvent.getX(iFindPointerIndex));
                this.pressedThumb = thumbEvalPressedThumb;
                if (thumbEvalPressedThumb == null) {
                    return super.onTouchEvent(motionEvent);
                }
                touchDown(motionEvent.getX(this.pointerIndex), motionEvent.getY(this.pointerIndex));
                setPressed(true);
                invalidate();
                onStartTrackingTouch();
                trackTouchEvent(motionEvent);
                attemptClaimDrag();
            } else if (action == 1) {
                if (this.mIsDragging) {
                    trackTouchEvent(motionEvent);
                    onStopTrackingTouch();
                    setPressed(false);
                    touchUp(motionEvent.getX(this.pointerIndex), motionEvent.getY(this.pointerIndex));
                    OnRangeSeekbarFinalValueListener onRangeSeekbarFinalValueListener = this.onRangeSeekbarFinalValueListener;
                    if (onRangeSeekbarFinalValueListener != null) {
                        onRangeSeekbarFinalValueListener.finalValue(getSelectedMinValue(), getSelectedMaxValue());
                    }
                } else {
                    onStartTrackingTouch();
                    trackTouchEvent(motionEvent);
                    onStopTrackingTouch();
                }
                this.pressedThumb = null;
                invalidate();
                OnRangeSeekbarChangeListener onRangeSeekbarChangeListener = this.onRangeSeekbarChangeListener;
                if (onRangeSeekbarChangeListener != null) {
                    onRangeSeekbarChangeListener.valueChanged(getSelectedMinValue(), getSelectedMaxValue());
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.mIsDragging) {
                        onStopTrackingTouch();
                        setPressed(false);
                        touchUp(motionEvent.getX(this.pointerIndex), motionEvent.getY(this.pointerIndex));
                    }
                    invalidate();
                } else if (action == 6) {
                    invalidate();
                }
            } else if (this.pressedThumb != null) {
                if (this.mIsDragging) {
                    touchMove(motionEvent.getX(this.pointerIndex), motionEvent.getY(this.pointerIndex));
                    trackTouchEvent(motionEvent);
                }
                OnRangeSeekbarChangeListener onRangeSeekbarChangeListener2 = this.onRangeSeekbarChangeListener;
                if (onRangeSeekbarChangeListener2 != null) {
                    onRangeSeekbarChangeListener2.valueChanged(getSelectedMinValue(), getSelectedMaxValue());
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public CrystalRangeSeekbar setBarColor(int i10) {
        this.barColor = i10;
        return this;
    }

    public CrystalRangeSeekbar setBarColorMode(int i10) {
        this.barColorMode = i10;
        return this;
    }

    public CrystalRangeSeekbar setBarGradientEnd(int i10) {
        this.barGradientEnd = i10;
        return this;
    }

    public CrystalRangeSeekbar setBarGradientStart(int i10) {
        this.barGradientStart = i10;
        return this;
    }

    public CrystalRangeSeekbar setBarHeight(float f10) {
        this._barHeight = f10;
        return this;
    }

    public CrystalRangeSeekbar setBarHighlightColor(int i10) {
        this.barHighlightColor = i10;
        return this;
    }

    public CrystalRangeSeekbar setBarHighlightColorMode(int i10) {
        this.barHighlightColorMode = i10;
        return this;
    }

    public CrystalRangeSeekbar setBarHighlightGradientEnd(int i10) {
        this.barHighlightGradientEnd = i10;
        return this;
    }

    public CrystalRangeSeekbar setBarHighlightGradientStart(int i10) {
        this.barHighlightGradientStart = i10;
        return this;
    }

    public CrystalRangeSeekbar setCornerRadius(float f10) {
        this.cornerRadius = f10;
        return this;
    }

    public CrystalRangeSeekbar setDataType(int i10) {
        this.dataType = i10;
        return this;
    }

    public CrystalRangeSeekbar setFixGap(float f10) {
        this.fixGap = f10;
        return this;
    }

    public CrystalRangeSeekbar setGap(float f10) {
        this.gap = f10;
        return this;
    }

    public CrystalRangeSeekbar setLeftThumbBitmap(Bitmap bitmap) {
        this.leftThumb = bitmap;
        return this;
    }

    public CrystalRangeSeekbar setLeftThumbColor(int i10) {
        this.leftThumbColorNormal = i10;
        return this;
    }

    public CrystalRangeSeekbar setLeftThumbDrawable(int i10) {
        setLeftThumbDrawable(C14715a.m76423d(getContext(), i10));
        return this;
    }

    public CrystalRangeSeekbar setLeftThumbHighlightBitmap(Bitmap bitmap) {
        this.leftThumbPressed = bitmap;
        return this;
    }

    public CrystalRangeSeekbar setLeftThumbHighlightColor(int i10) {
        this.leftThumbColorPressed = i10;
        return this;
    }

    public CrystalRangeSeekbar setLeftThumbHighlightDrawable(int i10) {
        setLeftThumbHighlightDrawable(C14715a.m76423d(getContext(), i10));
        return this;
    }

    public CrystalRangeSeekbar setMaxValue(float f10) {
        this.maxValue = f10;
        this.absoluteMaxValue = f10;
        return this;
    }

    public CrystalRangeSeekbar setMinValue(float f10) {
        this.minValue = f10;
        this.absoluteMinValue = f10;
        return this;
    }

    public void setOnRangeSeekbarChangeListener(OnRangeSeekbarChangeListener onRangeSeekbarChangeListener) {
        this.onRangeSeekbarChangeListener = onRangeSeekbarChangeListener;
        if (onRangeSeekbarChangeListener != null) {
            onRangeSeekbarChangeListener.valueChanged(getSelectedMinValue(), getSelectedMaxValue());
        }
    }

    public void setOnRangeSeekbarFinalValueListener(OnRangeSeekbarFinalValueListener onRangeSeekbarFinalValueListener) {
        this.onRangeSeekbarFinalValueListener = onRangeSeekbarFinalValueListener;
    }

    public CrystalRangeSeekbar setRightThumbBitmap(Bitmap bitmap) {
        this.rightThumb = bitmap;
        return this;
    }

    public CrystalRangeSeekbar setRightThumbColor(int i10) {
        this.rightThumbColorNormal = i10;
        return this;
    }

    public CrystalRangeSeekbar setRightThumbDrawable(int i10) {
        setRightThumbDrawable(C14715a.m76423d(getContext(), i10));
        return this;
    }

    public CrystalRangeSeekbar setRightThumbHighlightBitmap(Bitmap bitmap) {
        this.rightThumbPressed = bitmap;
        return this;
    }

    public CrystalRangeSeekbar setRightThumbHighlightColor(int i10) {
        this.rightThumbColorPressed = i10;
        return this;
    }

    public CrystalRangeSeekbar setRightThumbHighlightDrawable(int i10) {
        setRightThumbHighlightDrawable(C14715a.m76423d(getContext(), i10));
        return this;
    }

    public CrystalRangeSeekbar setSteps(float f10) {
        this.steps = f10;
        return this;
    }

    public void setupBar(Canvas canvas, Paint paint, RectF rectF) {
        rectF.left = this.barPadding;
        rectF.top = (getHeight() - this.barHeight) * 0.5f;
        rectF.right = getWidth() - this.barPadding;
        rectF.bottom = (getHeight() + this.barHeight) * 0.5f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        if (this.barColorMode == 0) {
            paint.setColor(this.barColor);
            drawBar(canvas, paint, rectF);
        } else {
            paint.setShader(new LinearGradient(rectF.left, rectF.bottom, rectF.right, rectF.top, this.barGradientStart, this.barGradientEnd, Shader.TileMode.MIRROR));
            drawBar(canvas, paint, rectF);
            paint.setShader(null);
        }
    }

    public void setupHighlightBar(Canvas canvas, Paint paint, RectF rectF) {
        rectF.left = normalizedToScreen(this.normalizedMinValue) + (getThumbWidth() / 2.0f);
        rectF.right = normalizedToScreen(this.normalizedMaxValue) + (getThumbWidth() / 2.0f);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        if (this.barHighlightColorMode == 0) {
            paint.setColor(this.barHighlightColor);
            drawHighlightBar(canvas, paint, rectF);
        } else {
            paint.setShader(new LinearGradient(rectF.left, rectF.bottom, rectF.right, rectF.top, this.barHighlightGradientStart, this.barHighlightGradientEnd, Shader.TileMode.MIRROR));
            drawHighlightBar(canvas, paint, rectF);
            paint.setShader(null);
        }
    }

    public void setupLeftThumb(Canvas canvas, Paint paint, RectF rectF) {
        Thumb thumb = Thumb.MIN;
        int i10 = thumb.equals(this.pressedThumb) ? this.leftThumbColorPressed : this.leftThumbColorNormal;
        this.leftThumbColor = i10;
        paint.setColor(i10);
        this.rectLeftThumb.left = normalizedToScreen(this.normalizedMinValue);
        RectF rectF2 = this.rectLeftThumb;
        rectF2.right = Math.min(rectF2.left + (getThumbWidth() / 2.0f) + this.barPadding, getWidth());
        RectF rectF3 = this.rectLeftThumb;
        rectF3.top = LlmConfig.TEMPERATURE_MIN;
        rectF3.bottom = this.thumbHeight;
        if (this.leftThumb != null) {
            drawLeftThumbWithImage(canvas, paint, this.rectLeftThumb, thumb.equals(this.pressedThumb) ? this.leftThumbPressed : this.leftThumb);
        } else {
            drawLeftThumbWithColor(canvas, paint, rectF3);
        }
    }

    public void setupRightThumb(Canvas canvas, Paint paint, RectF rectF) {
        Thumb thumb = Thumb.MAX;
        int i10 = thumb.equals(this.pressedThumb) ? this.rightThumbColorPressed : this.rightThumbColorNormal;
        this.rightThumbColor = i10;
        paint.setColor(i10);
        this.rectRightThumb.left = normalizedToScreen(this.normalizedMaxValue);
        RectF rectF2 = this.rectRightThumb;
        rectF2.right = Math.min(rectF2.left + (getThumbWidth() / 2.0f) + this.barPadding, getWidth());
        RectF rectF3 = this.rectRightThumb;
        rectF3.top = LlmConfig.TEMPERATURE_MIN;
        rectF3.bottom = this.thumbHeight;
        if (this.rightThumb != null) {
            drawRightThumbWithImage(canvas, paint, this.rectRightThumb, thumb.equals(this.pressedThumb) ? this.rightThumbPressed : this.rightThumb);
        } else {
            drawRightThumbWithColor(canvas, paint, rectF3);
        }
    }

    public void touchDown(float f10, float f11) {
    }

    public void touchMove(float f10, float f11) {
    }

    public void touchUp(float f10, float f11) {
    }

    public void trackTouchEvent(MotionEvent motionEvent) {
        try {
            float x10 = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
            if (Thumb.MIN.equals(this.pressedThumb)) {
                setNormalizedMinValue(screenToNormalized(x10));
            } else if (Thumb.MAX.equals(this.pressedThumb)) {
                setNormalizedMaxValue(screenToNormalized(x10));
            }
        } catch (Exception unused) {
        }
    }

    public CrystalRangeSeekbar setLeftThumbDrawable(Drawable drawable) {
        setLeftThumbBitmap(getBitmap(drawable));
        return this;
    }

    public CrystalRangeSeekbar setLeftThumbHighlightDrawable(Drawable drawable) {
        setLeftThumbHighlightBitmap(getBitmap(drawable));
        return this;
    }

    public CrystalRangeSeekbar setRightThumbDrawable(Drawable drawable) {
        setRightThumbBitmap(getBitmap(drawable));
        return this;
    }

    public CrystalRangeSeekbar setRightThumbHighlightDrawable(Drawable drawable) {
        setRightThumbHighlightBitmap(getBitmap(drawable));
        return this;
    }

    public float getBarHeight(TypedArray typedArray) {
        return typedArray.getDimensionPixelSize(C10686R.styleable.CrystalRangeSeekbar_bar_height, 0);
    }

    public CrystalRangeSeekbar setMinStartValue(float f10) {
        this.minStartValue = f10;
        this.absoluteMinStartValue = f10;
        return this;
    }

    public CrystalRangeSeekbar setMaxStartValue(float f10) {
        this.maxStartValue = f10;
        this.absoluteMaxStartValue = f10;
        return this;
    }

    public CrystalRangeSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CrystalRangeSeekbar(Context context) {
        this(context, null);
    }
}
