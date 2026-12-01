package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.embed.C4662R;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RoundImageView extends ImageView {
    private Path mClipPath;
    private float mRadio;
    private float mRadius;

    public static final class Size {
        public final float height;
        public final float width;

        public Size(float f10, float f11) {
            this.width = f10;
            this.height = f11;
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mRadio = 1.0f;
        this.mRadius = LlmConfig.TEMPERATURE_MIN;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.RoundedImageView);
            this.mRadio = typedArrayObtainStyledAttributes.getFloat(C4662R.styleable.RoundedImageView_roundedImageViewSizeRadio, this.mRadio);
            this.mRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.RoundedImageView_roundedImageViewCornerRadius, (int) this.mRadius);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        if (this.mClipPath == null) {
            Path path = new Path();
            this.mClipPath = path;
            RectF rectF = new RectF(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth(), getHeight());
            float f10 = this.mRadius;
            path.addRoundRect(rectF, new float[]{f10, f10, f10, f10, f10, f10, f10, f10}, Path.Direction.CW);
        }
        canvas.clipPath(this.mClipPath);
        super.onDraw(canvas);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        if (this.mRadio <= LlmConfig.TEMPERATURE_MIN) {
            super.onMeasure(i10, i11);
            return;
        }
        int size = View.MeasureSpec.getSize(i10);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec((int) (size / this.mRadio), MemoryConstants.f12967GB));
    }

    public void setRadio(float f10) {
        this.mRadio = f10;
    }

    public void setRadius(float f10) {
        this.mRadius = f10;
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundImageView(Context context) {
        this(context, null);
    }
}
