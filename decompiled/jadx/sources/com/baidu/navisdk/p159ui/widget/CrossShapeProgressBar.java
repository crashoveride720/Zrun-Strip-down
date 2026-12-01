package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class CrossShapeProgressBar extends View {
    private int adjustmentColor;
    private float cornerRadius;
    private int crossColor;
    private Paint crossPaint;
    private boolean dayStyle;
    private Path horizontalPath;
    private int mType;
    private Paint noCrossPaint;
    private Paint noCrossPaintSubtract;
    private float progress;
    private boolean progressClickAble;
    private Paint progressPaint;
    private Path verticalPath;

    public CrossShapeProgressBar(Context context) {
        super(context);
        this.progress = 0.5f;
        this.crossColor = Color.parseColor("#11141A");
        this.adjustmentColor = Color.parseColor("#FFFFFF");
        this.cornerRadius = 20.0f;
        this.mType = 1;
        this.progressClickAble = true;
        init(context, null);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.CrossShapeProgressBar);
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.CrossShapeProgressBar_nsdk_bn_volume_progress_type)) {
                this.mType = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.CrossShapeProgressBar_nsdk_bn_volume_progress_type, 0);
            }
            if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNVolumeSetView_nsdk_bn_volume_progress)) {
                this.progress = typedArrayObtainStyledAttributes.getInt(C4662R.styleable.BNVolumeSetView_nsdk_bn_volume_progress, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initPaint() {
        if (this.dayStyle != C7080b.m37800b()) {
            this.dayStyle = C7080b.m37800b();
            this.crossColor = C7080b.m37796b(C4662R.color.nsdk_cross_shape_progress_cross_color);
            this.crossPaint = null;
            this.noCrossPaintSubtract = null;
        }
        if (this.crossPaint == null) {
            Paint paint = new Paint();
            this.crossPaint = paint;
            paint.setColor(this.crossColor);
        }
        if (this.noCrossPaint == null) {
            Paint paint2 = new Paint();
            this.noCrossPaint = paint2;
            paint2.setColor(this.adjustmentColor);
            this.noCrossPaint.setAlpha(45);
        }
        if (this.noCrossPaintSubtract == null) {
            Paint paint3 = new Paint();
            this.noCrossPaintSubtract = paint3;
            paint3.setColor(this.crossColor);
            this.noCrossPaintSubtract.setAlpha(45);
        }
        if (this.progressPaint == null) {
            Paint paint4 = new Paint();
            this.progressPaint = paint4;
            paint4.setColor(this.adjustmentColor);
        }
    }

    private void initPath() {
        int iMin = Math.min(getWidth(), getHeight());
        if (this.verticalPath == null) {
            this.verticalPath = new Path();
            float f10 = iMin;
            float f11 = f10 / 6.2f;
            float f12 = f10 * 0.5f;
            float f13 = f12 - (f11 * 0.5f);
            float height = (getHeight() * 0.5f) - f12;
            float f14 = f13 + f11;
            float f15 = f10 + height;
            if (this.cornerRadius == 20.0f) {
                this.cornerRadius = f11 / 2.0f;
            }
            float f16 = this.cornerRadius * 2.0f;
            this.verticalPath.arcTo(new RectF(f13, height, f13 + f16, f16 + height), 180.0f, 90.0f);
            float f17 = this.cornerRadius * 2.0f;
            this.verticalPath.arcTo(new RectF(f14 - f17, height, f14, f17 + height), 270.0f, 90.0f);
            float f18 = this.cornerRadius * 2.0f;
            this.verticalPath.arcTo(new RectF(f14 - f18, f15 - f18, f14, f15), LlmConfig.TEMPERATURE_MIN, 90.0f);
            float f19 = this.cornerRadius * 2.0f;
            this.verticalPath.arcTo(new RectF(f13, f15 - f19, f19 + f13, f15), 90.0f, 90.0f);
            this.verticalPath.close();
        }
        if (this.horizontalPath == null) {
            this.horizontalPath = new Path();
            float f20 = iMin;
            float f21 = f20 / 6.2f;
            float height2 = (getHeight() * 0.5f) - (0.5f * f21);
            float f22 = height2 + f21;
            float f23 = f20 + LlmConfig.TEMPERATURE_MIN;
            if (this.cornerRadius == 1101004800) {
                this.cornerRadius = f21 / 2.0f;
            }
            float f24 = this.cornerRadius * 2.0f;
            this.horizontalPath.arcTo(new RectF(LlmConfig.TEMPERATURE_MIN, height2, LlmConfig.TEMPERATURE_MIN + f24, f24 + height2), 180.0f, 90.0f);
            float f25 = this.cornerRadius * 2.0f;
            this.horizontalPath.arcTo(new RectF(f23 - f25, height2, f23, f25 + height2), 270.0f, 90.0f);
            float f26 = this.cornerRadius * 2.0f;
            this.horizontalPath.arcTo(new RectF(f23 - f26, f22 - f26, f23, f22), LlmConfig.TEMPERATURE_MIN, 90.0f);
            float f27 = this.cornerRadius * 2.0f;
            this.horizontalPath.arcTo(new RectF(LlmConfig.TEMPERATURE_MIN, f22 - f27, f27 + LlmConfig.TEMPERATURE_MIN, f22), 90.0f, 90.0f);
            this.horizontalPath.close();
        }
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        initPaint();
        initPath();
        float fMin = Math.min(getWidth(), getHeight());
        float f10 = this.progress * fMin;
        boolean z10 = this.progressClickAble;
        if (!z10 && this.mType == 0) {
            canvas.drawPath(this.horizontalPath, this.noCrossPaintSubtract);
            return;
        }
        if (z10) {
            canvas.drawPath(this.horizontalPath, this.crossPaint);
            if (this.mType == 1) {
                canvas.drawPath(this.verticalPath, this.crossPaint);
            }
            float f11 = fMin * 0.5f;
            canvas.clipRect(LlmConfig.TEMPERATURE_MIN, (getHeight() * 0.5f) - f11, f10, (getHeight() * 0.5f) + f11);
            canvas.drawPath(this.horizontalPath, this.progressPaint);
            if (this.mType == 1) {
                canvas.drawPath(this.verticalPath, this.progressPaint);
                return;
            }
            return;
        }
        canvas.save();
        canvas.drawPath(this.horizontalPath, this.noCrossPaint);
        float f12 = (fMin * 0.5f) / 6.2f;
        canvas.clipRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth(), (getHeight() * 0.5f) - f12);
        canvas.drawPath(this.verticalPath, this.noCrossPaint);
        canvas.restore();
        canvas.save();
        canvas.clipRect(LlmConfig.TEMPERATURE_MIN, (getHeight() * 0.5f) + f12, getWidth(), getHeight());
        canvas.drawPath(this.verticalPath, this.noCrossPaint);
        canvas.restore();
    }

    public void setAdjustmentColor(int i10) {
        this.adjustmentColor = i10;
        initPaint();
        invalidate();
    }

    public void setCornerRadius(float f10) {
        this.cornerRadius = f10;
        invalidate();
    }

    public void setCrossColor(int i10) {
        this.crossColor = i10;
        initPaint();
        invalidate();
    }

    public void setProgress(float f10) {
        this.progress = f10;
        invalidate();
    }

    public void setProgressClickAble(boolean z10) {
        this.progressClickAble = z10;
        invalidate();
    }

    public CrossShapeProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.progress = 0.5f;
        this.crossColor = Color.parseColor("#11141A");
        this.adjustmentColor = Color.parseColor("#FFFFFF");
        this.cornerRadius = 20.0f;
        this.mType = 1;
        this.progressClickAble = true;
        init(context, attributeSet);
    }

    public CrossShapeProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.progress = 0.5f;
        this.crossColor = Color.parseColor("#11141A");
        this.adjustmentColor = Color.parseColor("#FFFFFF");
        this.cornerRadius = 20.0f;
        this.mType = 1;
        this.progressClickAble = true;
        init(context, attributeSet);
    }
}
