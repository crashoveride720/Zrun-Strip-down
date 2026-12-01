package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes3.dex */
public class BNRoundCornerConstraintLayout extends ConstraintLayout {
    private final Paint mPaint;
    private final Path mPath;
    private float mRadius;
    private final RectF mRectF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNRoundCornerConstraintLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.mPath = new Path();
        this.mRectF = new RectF();
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.mPaint = paint;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNRoundCornerConstraintLayout);
        typedArrayObtainStyledAttributes.getClass();
        this.mRadius = typedArrayObtainStyledAttributes.getDimension(C4662R.styleable.BNRoundCornerConstraintLayout_corner_radiuss, LlmConfig.TEMPERATURE_MIN);
        typedArrayObtainStyledAttributes.recycle();
    }

    private final void dispatchDraw27(Canvas canvas) {
        if (canvas != null) {
            canvas.saveLayer(this.mRectF, null, 31);
            super.dispatchDraw(canvas);
            canvas.drawPath(genPath(), this.mPaint);
            canvas.restore();
        }
    }

    private final void dispatchDraw28(Canvas canvas) {
        if (canvas != null) {
            canvas.save();
            canvas.clipPath(genPath());
            super.dispatchDraw(canvas);
            canvas.restore();
        }
    }

    private final void draw27(Canvas canvas) {
        if (canvas != null) {
            canvas.saveLayer(this.mRectF, null, 31);
            super.draw(canvas);
            canvas.drawPath(genPath(), this.mPaint);
        }
    }

    private final void draw28(Canvas canvas) {
        if (canvas != null) {
            canvas.save();
            canvas.clipPath(genPath());
            super.draw(canvas);
            canvas.restore();
        }
    }

    private final Path genPath() {
        Path path = this.mPath;
        path.reset();
        RectF rectF = this.mRectF;
        float f10 = this.mRadius;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        return path;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (Build.VERSION.SDK_INT >= 28) {
            dispatchDraw28(canvas);
        } else {
            dispatchDraw27(canvas);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (Build.VERSION.SDK_INT >= 28) {
            draw28(canvas);
        } else {
            draw27(canvas);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.mRectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i10, i11);
    }

    public final void setRadius(float f10) {
        this.mRadius = f10;
        postInvalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNRoundCornerConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ BNRoundCornerConstraintLayout(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNRoundCornerConstraintLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
