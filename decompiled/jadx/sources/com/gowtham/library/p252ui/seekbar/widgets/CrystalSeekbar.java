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
import com.gowtham.library.p252ui.seekbar.interfaces.OnSeekbarChangeListener;
import com.gowtham.library.p252ui.seekbar.interfaces.OnSeekbarFinalValueListener;
import com.zijun.voicelib.llm.LlmConfig;
import p382i1.C14435a;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes4.dex */
public class CrystalSeekbar extends View {
    private static final int INVALID_POINTER_ID = 255;
    private final float NO_STEP;
    private float _barHeight;
    private Paint _paint;
    private RectF _rect;
    private float absoluteMaxValue;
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
    private int mActivePointerId;
    private boolean mIsDragging;
    private float maxValue;
    private float minStartValue;
    private float minValue;
    private int nextPosition;
    private double normalizedMaxValue;
    private double normalizedMinValue;
    private OnSeekbarChangeListener onSeekbarChangeListener;
    private OnSeekbarFinalValueListener onSeekbarFinalValueListener;
    private int pointerIndex;
    private int position;
    private Thumb pressedThumb;
    private RectF rectThumb;
    private boolean seekBarTouchEnabled;
    private float steps;
    private Bitmap thumb;
    private int thumbColor;
    private int thumbColorNormal;
    private int thumbColorPressed;
    private float thumbDiameter;
    private Drawable thumbDrawable;
    private Drawable thumbDrawablePressed;
    private float thumbHeight;
    private Bitmap thumbPressed;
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

    public static final class Position {
        public static final int LEFT = 0;
        public static final int RIGHT = 1;
    }

    public enum Thumb {
        MIN
    }

    public CrystalSeekbar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.NO_STEP = -1.0f;
        this.mActivePointerId = 255;
        this.normalizedMinValue = 0.0d;
        this.normalizedMaxValue = 100.0d;
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C10686R.styleable.CrystalSeekbar);
        try {
            this.cornerRadius = getCornerRadius(typedArrayObtainStyledAttributes);
            this.minValue = getMinValue(typedArrayObtainStyledAttributes);
            this.maxValue = getMaxValue(typedArrayObtainStyledAttributes);
            this.minStartValue = getMinStartValue(typedArrayObtainStyledAttributes);
            this.steps = getSteps(typedArrayObtainStyledAttributes);
            this._barHeight = getBarHeight(typedArrayObtainStyledAttributes);
            this.barColorMode = getBarColorMode(typedArrayObtainStyledAttributes);
            this.barColor = getBarColor(typedArrayObtainStyledAttributes);
            this.barGradientStart = getBarGradientStart(typedArrayObtainStyledAttributes);
            this.barGradientEnd = getBarGradientEnd(typedArrayObtainStyledAttributes);
            this.barHighlightColorMode = getBarHighlightColorMode(typedArrayObtainStyledAttributes);
            this.barHighlightColor = getBarHighlightColor(typedArrayObtainStyledAttributes);
            this.barHighlightGradientStart = getBarHighlightGradientStart(typedArrayObtainStyledAttributes);
            this.barHighlightGradientEnd = getBarHighlightGradientEnd(typedArrayObtainStyledAttributes);
            this.thumbColorNormal = getThumbColor(typedArrayObtainStyledAttributes);
            this.thumbColorPressed = getThumbColorPressed(typedArrayObtainStyledAttributes);
            this.thumbDrawable = getThumbDrawable(typedArrayObtainStyledAttributes);
            this.thumbDrawablePressed = getThumbDrawablePressed(typedArrayObtainStyledAttributes);
            this.dataType = getDataType(typedArrayObtainStyledAttributes);
            int position = getPosition(typedArrayObtainStyledAttributes);
            this.position = position;
            this.nextPosition = position;
            this.thumbDiameter = getDiameter(typedArrayObtainStyledAttributes);
            this.seekBarTouchEnabled = isSeekBarTouchEnabled(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
            init();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    private void attemptClaimDrag() {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
    }

    private Thumb evalPressedThumb(float f10) {
        boolean zIsInThumbRange = isInThumbRange(f10, this.normalizedMinValue);
        if (this.seekBarTouchEnabled || zIsInThumbRange) {
            return Thumb.MIN;
        }
        return null;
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
        double d11 = (d10 / 100.0d) * ((double) (f10 - f11));
        return this.position == 0 ? d11 + ((double) f11) : d11;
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

    private void setMinStartValue() {
        float f10 = this.minStartValue;
        if (f10 <= this.minValue || f10 >= this.maxValue) {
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
        invalidate();
    }

    private void setNormalizedMinValue(double d10) {
        this.normalizedMinValue = Math.max(0.0d, Math.min(100.0d, Math.min(d10, this.normalizedMaxValue)));
        invalidate();
    }

    public void apply() {
        Bitmap bitmap = this.thumb;
        this.thumbWidth = bitmap != null ? bitmap.getWidth() : getResources().getDimension(C10686R.dimen.thumb_width);
        Bitmap bitmap2 = this.thumb;
        float height = bitmap2 != null ? bitmap2.getHeight() : getResources().getDimension(C10686R.dimen.thumb_height);
        this.thumbHeight = height;
        this.barHeight = height * 0.5f * 0.3f;
        this.barPadding = this.thumbWidth * 0.5f;
        float f10 = this.minStartValue;
        if (f10 <= this.minValue) {
            this.minStartValue = LlmConfig.TEMPERATURE_MIN;
            setNormalizedMinValue(LlmConfig.TEMPERATURE_MIN);
        } else {
            float f11 = this.maxValue;
            if (f10 > f11) {
                this.minStartValue = f11;
                setNormalizedMinValue(f11);
            } else {
                if (this.nextPosition != this.position) {
                    this.minStartValue = (float) Math.abs(this.normalizedMaxValue - this.normalizedMinValue);
                }
                float f12 = this.minStartValue;
                if (f12 > this.minValue) {
                    float fMin = Math.min(f12, this.absoluteMaxValue);
                    float f13 = this.absoluteMinValue;
                    this.minStartValue = ((fMin - f13) / (this.absoluteMaxValue - f13)) * 100.0f;
                }
                setNormalizedMinValue(this.minStartValue);
                this.position = this.nextPosition;
            }
        }
        invalidate();
        OnSeekbarChangeListener onSeekbarChangeListener = this.onSeekbarChangeListener;
        if (onSeekbarChangeListener != null) {
            onSeekbarChangeListener.valueChanged(getSelectedMinValue());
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

    public int getBarColor(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_bar_color, -7829368);
    }

    public int getBarColorMode(TypedArray typedArray) {
        return typedArray.getInt(C10686R.styleable.CrystalSeekbar_bar_color_mode, 0);
    }

    public int getBarGradientEnd(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_bar_gradient_end, -12303292);
    }

    public int getBarGradientStart(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_bar_gradient_start, -7829368);
    }

    public float getBarHeight() {
        float f10 = this._barHeight;
        return f10 > LlmConfig.TEMPERATURE_MIN ? f10 : this.thumbHeight * 0.5f * 0.3f;
    }

    public int getBarHighlightColor(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_bar_highlight_color, -16777216);
    }

    public int getBarHighlightColorMode(TypedArray typedArray) {
        return typedArray.getInt(C10686R.styleable.CrystalSeekbar_bar_highlight_color_mode, 0);
    }

    public int getBarHighlightGradientEnd(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_bar_highlight_gradient_end, -16777216);
    }

    public int getBarHighlightGradientStart(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_bar_highlight_gradient_start, -12303292);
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
        return typedArray.getFloat(C10686R.styleable.CrystalSeekbar_corner_radius, LlmConfig.TEMPERATURE_MIN);
    }

    public int getDataType(TypedArray typedArray) {
        return typedArray.getInt(C10686R.styleable.CrystalSeekbar_data_type, 2);
    }

    public float getDiameter(TypedArray typedArray) {
        return typedArray.getDimensionPixelSize(C10686R.styleable.CrystalSeekbar_thumb_diameter, getResources().getDimensionPixelSize(C10686R.dimen.thumb_height));
    }

    public Drawable getLeftDrawable() {
        return this.thumbDrawable;
    }

    public Drawable getLeftDrawablePressed() {
        return this.thumbDrawablePressed;
    }

    public int getLeftThumbColor() {
        return this.thumbColor;
    }

    public int getLeftThumbColorPressed() {
        return this.thumbColorPressed;
    }

    public float getMaxValue(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalSeekbar_max_value, 100.0f);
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
        return typedArray.getFloat(C10686R.styleable.CrystalSeekbar_min_start_value, this.minValue);
    }

    public float getMinValue(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalSeekbar_min_value, LlmConfig.TEMPERATURE_MIN);
    }

    public final int getPosition(TypedArray typedArray) {
        int i10 = typedArray.getInt(C10686R.styleable.CrystalSeekbar_position, 0);
        this.normalizedMinValue = i10 == 0 ? this.normalizedMinValue : this.normalizedMaxValue;
        return i10;
    }

    public Thumb getPressedThumb() {
        return this.pressedThumb;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    public Number getSelectedMaxValue() {
        double d10 = this.normalizedMaxValue;
        float f10 = this.steps;
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            float f11 = this.absoluteMaxValue;
            if (f10 <= f11 / 2.0f) {
                float f12 = (f10 / (f11 - this.absoluteMinValue)) * 100.0f;
                double d11 = f12;
                double d12 = d10 % d11;
                d10 = d12 > ((double) (f12 / 2.0f)) ? (d10 - d12) + d11 : d10 - d12;
            } else if (f10 != -1.0f) {
                C10718c.m61696a(this.steps);
                return null;
            }
        } else if (f10 != -1.0f) {
            C10718c.m61696a(this.steps);
            return null;
        }
        return formatValue(Double.valueOf(normalizedToValue(d10)));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    public Number getSelectedMinValue() {
        double dAbs = this.normalizedMinValue;
        float f10 = this.steps;
        if (f10 > LlmConfig.TEMPERATURE_MIN) {
            float f11 = this.absoluteMaxValue;
            if (f10 <= f11 / 2.0f) {
                float f12 = (f10 / (f11 - this.absoluteMinValue)) * 100.0f;
                double d10 = f12;
                double d11 = dAbs % d10;
                dAbs = d11 > ((double) (f12 / 2.0f)) ? (dAbs - d11) + d10 : dAbs - d11;
            } else if (f10 != -1.0f) {
                C10718c.m61696a(this.steps);
                return null;
            }
        } else if (f10 != -1.0f) {
            C10718c.m61696a(this.steps);
            return null;
        }
        if (this.position != 0) {
            dAbs = Math.abs(dAbs - ((double) this.maxValue));
        }
        return formatValue(Double.valueOf(normalizedToValue(dAbs)));
    }

    public float getSteps(TypedArray typedArray) {
        return typedArray.getFloat(C10686R.styleable.CrystalSeekbar_steps, -1.0f);
    }

    public int getThumbColor(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_thumb_color, -16777216);
    }

    public int getThumbColorPressed(TypedArray typedArray) {
        return typedArray.getColor(C10686R.styleable.CrystalSeekbar_thumb_color_pressed, -12303292);
    }

    public float getThumbDiameter() {
        float f10 = this.thumbDiameter;
        return f10 > LlmConfig.TEMPERATURE_MIN ? f10 : getResources().getDimension(C10686R.dimen.thumb_width);
    }

    public Drawable getThumbDrawable(TypedArray typedArray) {
        return typedArray.getDrawable(C10686R.styleable.CrystalSeekbar_thumb_image);
    }

    public Drawable getThumbDrawablePressed(TypedArray typedArray) {
        return typedArray.getDrawable(C10686R.styleable.CrystalSeekbar_thumb_image_pressed);
    }

    public float getThumbHeight() {
        Bitmap bitmap = this.thumb;
        return bitmap != null ? bitmap.getHeight() : getThumbDiameter();
    }

    public RectF getThumbRect() {
        return this.rectThumb;
    }

    public float getThumbWidth() {
        Bitmap bitmap = this.thumb;
        return bitmap != null ? bitmap.getWidth() : getThumbDiameter();
    }

    public void init() {
        this.absoluteMinValue = this.minValue;
        this.absoluteMaxValue = this.maxValue;
        this.thumbColor = this.thumbColorNormal;
        this.thumb = getBitmap(this.thumbDrawable);
        Bitmap bitmap = getBitmap(this.thumbDrawablePressed);
        this.thumbPressed = bitmap;
        if (bitmap == null) {
            bitmap = this.thumb;
        }
        this.thumbPressed = bitmap;
        this.thumbWidth = getThumbWidth();
        this.thumbHeight = getThumbHeight();
        this.barHeight = getBarHeight();
        this.barPadding = getBarPadding();
        this._paint = new Paint(1);
        this._rect = new RectF();
        this.rectThumb = new RectF();
        this.pressedThumb = null;
        setMinStartValue();
        setWillNotDraw(false);
    }

    public boolean isSeekBarTouchEnabled(TypedArray typedArray) {
        return typedArray.getBoolean(C10686R.styleable.CrystalSeekbar_seek_bar_touch_enabled, false);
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
                    OnSeekbarFinalValueListener onSeekbarFinalValueListener = this.onSeekbarFinalValueListener;
                    if (onSeekbarFinalValueListener != null) {
                        onSeekbarFinalValueListener.finalValue(getSelectedMinValue());
                    }
                } else {
                    onStartTrackingTouch();
                    trackTouchEvent(motionEvent);
                    onStopTrackingTouch();
                }
                this.pressedThumb = null;
                invalidate();
                OnSeekbarChangeListener onSeekbarChangeListener = this.onSeekbarChangeListener;
                if (onSeekbarChangeListener != null) {
                    onSeekbarChangeListener.valueChanged(getSelectedMinValue());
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
                OnSeekbarChangeListener onSeekbarChangeListener2 = this.onSeekbarChangeListener;
                if (onSeekbarChangeListener2 != null) {
                    onSeekbarChangeListener2.valueChanged(getSelectedMinValue());
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public CrystalSeekbar setBarColor(int i10) {
        this.barColor = i10;
        return this;
    }

    public CrystalSeekbar setBarColorMode(int i10) {
        this.barColorMode = i10;
        return this;
    }

    public CrystalSeekbar setBarGradientEnd(int i10) {
        this.barGradientEnd = i10;
        return this;
    }

    public CrystalSeekbar setBarGradientStart(int i10) {
        this.barGradientStart = i10;
        return this;
    }

    public CrystalSeekbar setBarHeight(float f10) {
        this._barHeight = f10;
        return this;
    }

    public CrystalSeekbar setBarHighlightColor(int i10) {
        this.barHighlightColor = i10;
        return this;
    }

    public CrystalSeekbar setBarHighlightColorMode(int i10) {
        this.barHighlightColorMode = i10;
        return this;
    }

    public CrystalSeekbar setBarHighlightGradientEnd(int i10) {
        this.barHighlightGradientEnd = i10;
        return this;
    }

    public CrystalSeekbar setBarHighlightGradientStart(int i10) {
        this.barHighlightGradientStart = i10;
        return this;
    }

    public CrystalSeekbar setCornerRadius(float f10) {
        this.cornerRadius = f10;
        return this;
    }

    public CrystalSeekbar setDataType(int i10) {
        this.dataType = i10;
        return this;
    }

    public CrystalSeekbar setMaxValue(float f10) {
        this.maxValue = f10;
        this.absoluteMaxValue = f10;
        return this;
    }

    public CrystalSeekbar setMinValue(float f10) {
        this.minValue = f10;
        this.absoluteMinValue = f10;
        return this;
    }

    public void setOnSeekbarChangeListener(OnSeekbarChangeListener onSeekbarChangeListener) {
        this.onSeekbarChangeListener = onSeekbarChangeListener;
        if (onSeekbarChangeListener != null) {
            onSeekbarChangeListener.valueChanged(getSelectedMinValue());
        }
    }

    public void setOnSeekbarFinalValueListener(OnSeekbarFinalValueListener onSeekbarFinalValueListener) {
        this.onSeekbarFinalValueListener = onSeekbarFinalValueListener;
    }

    public CrystalSeekbar setPosition(int i10) {
        this.nextPosition = i10;
        return this;
    }

    public CrystalSeekbar setSteps(float f10) {
        this.steps = f10;
        return this;
    }

    public CrystalSeekbar setThumbBitmap(Bitmap bitmap) {
        this.thumb = bitmap;
        return this;
    }

    public CrystalSeekbar setThumbColor(int i10) {
        this.thumbColorNormal = i10;
        return this;
    }

    public CrystalSeekbar setThumbDrawable(int i10) {
        setThumbDrawable(C14715a.m76423d(getContext(), i10));
        return this;
    }

    public CrystalSeekbar setThumbHighlightBitmap(Bitmap bitmap) {
        this.thumbPressed = bitmap;
        return this;
    }

    public CrystalSeekbar setThumbHighlightColor(int i10) {
        this.thumbColorPressed = i10;
        return this;
    }

    public CrystalSeekbar setThumbHighlightDrawable(int i10) {
        setThumbHighlightDrawable(C14715a.m76423d(getContext(), i10));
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
        if (this.position == 1) {
            rectF.left = normalizedToScreen(this.normalizedMinValue) + (getThumbWidth() / 2.0f);
            rectF.right = getWidth() - (getThumbWidth() / 2.0f);
        } else {
            rectF.left = getThumbWidth() / 2.0f;
            rectF.right = normalizedToScreen(this.normalizedMinValue) + (getThumbWidth() / 2.0f);
        }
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
        int i10 = thumb.equals(this.pressedThumb) ? this.thumbColorPressed : this.thumbColorNormal;
        this.thumbColor = i10;
        paint.setColor(i10);
        this.rectThumb.left = normalizedToScreen(this.normalizedMinValue);
        RectF rectF2 = this.rectThumb;
        rectF2.right = Math.min(rectF2.left + (getThumbWidth() / 2.0f) + this.barPadding, getWidth());
        RectF rectF3 = this.rectThumb;
        rectF3.top = LlmConfig.TEMPERATURE_MIN;
        rectF3.bottom = this.thumbHeight;
        if (this.thumb != null) {
            drawLeftThumbWithImage(canvas, paint, this.rectThumb, thumb.equals(this.pressedThumb) ? this.thumbPressed : this.thumb);
        } else {
            drawLeftThumbWithColor(canvas, paint, rectF3);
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
            }
        } catch (Exception unused) {
        }
    }

    public float getCornerRadius() {
        return this.cornerRadius;
    }

    public int getDataType() {
        return this.dataType;
    }

    public float getMinValue() {
        return this.minValue;
    }

    public int getBarHighlightColor() {
        return this.barHighlightColor;
    }

    public float getMaxValue() {
        return this.maxValue;
    }

    public float getMinStartValue() {
        return this.minStartValue;
    }

    public float getSteps() {
        return this.steps;
    }

    public int getBarColor() {
        return this.barColor;
    }

    public CrystalSeekbar setThumbDrawable(Drawable drawable) {
        setThumbBitmap(getBitmap(drawable));
        return this;
    }

    public CrystalSeekbar setThumbHighlightDrawable(Drawable drawable) {
        setThumbHighlightBitmap(getBitmap(drawable));
        return this;
    }

    public int getPosition() {
        return this.position;
    }

    public float getBarHeight(TypedArray typedArray) {
        return typedArray.getDimensionPixelSize(C10686R.styleable.CrystalSeekbar_bar_height, 0);
    }

    public CrystalSeekbar setMinStartValue(float f10) {
        this.minStartValue = f10;
        return this;
    }

    public CrystalSeekbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CrystalSeekbar(Context context) {
        this(context, null);
    }
}
