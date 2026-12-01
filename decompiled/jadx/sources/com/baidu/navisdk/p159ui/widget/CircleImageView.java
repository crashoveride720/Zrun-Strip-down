package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.baidu.navisdk.embed.C4662R;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class CircleImageView extends AppCompatImageView {
    private int leftBottomRadius;
    private int leftTopRadius;
    private int radius;
    private int rightBottomRadius;
    private int rightTopRadius;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.CircleImageView);
        typedArrayObtainStyledAttributes.getClass();
        this.radius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.CircleImageView_allRadius, 0);
        this.leftTopRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.CircleImageView_leftTopRadius, 0);
        this.rightTopRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.CircleImageView_rightTopRadius, 0);
        this.leftBottomRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.CircleImageView_leftBottomRadius, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.CircleImageView_rightBottomRadius, 0);
        this.rightBottomRadius = dimensionPixelOffset;
        int i11 = this.radius;
        if (i11 != 0) {
            if (this.leftTopRadius == 0) {
                this.leftTopRadius = i11;
            }
            if (this.rightTopRadius == 0) {
                this.rightTopRadius = i11;
            }
            if (this.leftBottomRadius == 0) {
                this.leftBottomRadius = i11;
            }
            if (dimensionPixelOffset == 0) {
                this.rightBottomRadius = i11;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        int iMax = Math.max(this.leftTopRadius, this.leftBottomRadius) + Math.max(this.rightTopRadius, this.rightBottomRadius);
        int iMax2 = Math.max(this.leftTopRadius, this.rightTopRadius) + Math.max(this.leftBottomRadius, this.rightBottomRadius);
        if (getWidth() > iMax && getHeight() > iMax2) {
            Path path = new Path();
            path.moveTo(this.leftTopRadius, LlmConfig.TEMPERATURE_MIN);
            path.lineTo(getWidth() - this.rightTopRadius, LlmConfig.TEMPERATURE_MIN);
            path.quadTo(getWidth(), LlmConfig.TEMPERATURE_MIN, getWidth(), this.rightTopRadius);
            path.lineTo(getWidth(), getHeight() - this.rightBottomRadius);
            path.quadTo(getWidth(), getHeight(), getWidth() - this.rightBottomRadius, getHeight());
            path.lineTo(this.leftBottomRadius, getHeight());
            path.quadTo(LlmConfig.TEMPERATURE_MIN, getHeight(), LlmConfig.TEMPERATURE_MIN, getHeight() - this.leftBottomRadius);
            path.lineTo(LlmConfig.TEMPERATURE_MIN, this.leftTopRadius);
            path.quadTo(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.leftTopRadius, LlmConfig.TEMPERATURE_MIN);
            canvas.getClass();
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleImageView(Context context) {
        this(context, null);
        context.getClass();
    }
}
