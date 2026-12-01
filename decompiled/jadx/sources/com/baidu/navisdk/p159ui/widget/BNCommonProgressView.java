package com.baidu.navisdk.p159ui.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public final class BNCommonProgressView extends View {
    private final AttributeSet attrs;
    private int[] bgArrayColor;
    private float bgPaintWidth;
    private int[] contentArrayColor;
    private final int defStyleAttr;
    private Paint mBackgroundPaint;
    private RectF mBackgroundRectF;
    private Paint mContentPaint;
    private float mCurProgress;
    private float mRadius;
    private boolean useGradientBgColor;
    private boolean useGradientContentColor;
    private float viewHeight;
    private float viewWidth;

    public BNCommonProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.attrs = attributeSet;
        this.defStyleAttr = i10;
        this.mRadius = 10.0f;
        this.mCurProgress = 0.3f;
        this.bgArrayColor = new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#00FFFFFF")};
        this.contentArrayColor = new int[]{-16776961, -256};
        this.bgPaintWidth = 1.0f;
        init();
    }

    private final void drawContent(Canvas canvas) {
        if (this.useGradientBgColor) {
            LinearGradient linearGradient = new LinearGradient(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.viewWidth, LlmConfig.TEMPERATURE_MIN, this.bgArrayColor, (float[]) null, Shader.TileMode.CLAMP);
            Paint paint = this.mBackgroundPaint;
            if (paint != null) {
                paint.setShader(linearGradient);
            }
        }
        RectF rectF = this.mBackgroundRectF;
        rectF.getClass();
        float f10 = this.mRadius;
        Paint paint2 = this.mBackgroundPaint;
        paint2.getClass();
        canvas.drawRoundRect(rectF, f10, f10, paint2);
        if (this.useGradientContentColor) {
            LinearGradient linearGradient2 = new LinearGradient(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.mCurProgress * this.viewWidth, LlmConfig.TEMPERATURE_MIN, this.contentArrayColor, (float[]) null, Shader.TileMode.CLAMP);
            Paint paint3 = this.mContentPaint;
            if (paint3 != null) {
                paint3.setShader(linearGradient2);
            }
        }
        RectF rectF2 = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.mCurProgress * this.viewWidth, this.viewHeight);
        float f11 = this.mRadius;
        Paint paint4 = this.mContentPaint;
        paint4.getClass();
        canvas.drawRoundRect(rectF2, f11, f11, paint4);
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void init() {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.attrs, C4662R.styleable.B4NavCommonProgress);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.B4NavCommonProgress_bgPaintWidth)) {
            this.bgPaintWidth = typedArrayObtainStyledAttributes.getFloat(C4662R.styleable.B4NavCommonProgress_bgPaintWidth, 1.0f);
        }
        typedArrayObtainStyledAttributes.recycle();
        setLayerType(1, null);
        Paint paint = new Paint(1);
        this.mBackgroundPaint = paint;
        paint.setColor(C7080b.m37796b(C4662R.color.bnav_park_tip_left_bg_color));
        Paint paint2 = new Paint(1);
        this.mContentPaint = paint2;
        paint2.setColor(C7080b.m37796b(C4662R.color.bnav_park_tip_left_bg_progress_color));
    }

    public final AttributeSet getAttrs() {
        return this.attrs;
    }

    public final float getCurProgress() {
        return this.mCurProgress;
    }

    public final int getDefStyleAttr() {
        return this.defStyleAttr;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (canvas != null) {
            try {
                drawContent(canvas);
            } catch (Exception e10) {
                EnumC7268i.COMMON_UI.m38118d("BNCommonProgressView, draw exception: " + e10.getLocalizedMessage());
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.viewWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        this.viewHeight = measuredHeight;
        this.mRadius = measuredHeight / 2.0f;
        float f10 = this.bgPaintWidth;
        float f11 = ((1 - f10) * measuredHeight) / 2;
        this.mBackgroundRectF = new RectF(LlmConfig.TEMPERATURE_MIN, f11, this.viewWidth, (measuredHeight * f10) + f11);
    }

    public final void setBackGroundPaintColor(int i10) {
        Paint paint = this.mBackgroundPaint;
        if (paint != null) {
            paint.setColor(i10);
        }
        this.useGradientBgColor = false;
    }

    public final void setContentPaintColor(int i10) {
        Paint paint = this.mContentPaint;
        if (paint != null) {
            paint.setColor(i10);
        }
        this.useGradientContentColor = false;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0006 A[PHI: r0
      0x0006: PHI (r0v2 float) = (r0v0 float), (r0v1 float) binds: [B:3:0x0004, B:6:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void setCurProgress(float f10) {
        float f11 = 1.0f;
        if (f10 > 1.0f) {
            f10 = f11;
        } else {
            f11 = LlmConfig.TEMPERATURE_MIN;
            if (f10 < LlmConfig.TEMPERATURE_MIN) {
                f10 = f11;
            }
        }
        this.mCurProgress = f10;
        invalidate();
    }

    public final void setBackGroundPaintColor(int[] iArr) {
        iArr.getClass();
        this.bgArrayColor = iArr;
        this.useGradientBgColor = true;
    }

    public final void setContentPaintColor(int[] iArr) {
        iArr.getClass();
        this.contentArrayColor = iArr;
        this.useGradientContentColor = true;
    }

    public BNCommonProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ BNCommonProgressView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public BNCommonProgressView(Context context) {
        this(context, null, 0, 6, null);
    }
}
