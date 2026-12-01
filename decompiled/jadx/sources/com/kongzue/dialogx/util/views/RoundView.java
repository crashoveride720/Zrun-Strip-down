package com.kongzue.dialogx.util.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class RoundView extends RelativeLayout {
    private Path mBoundPath;
    private float mRadius;

    public RoundView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mRadius = LlmConfig.TEMPERATURE_MIN;
        this.mBoundPath = null;
        setWillNotDraw(false);
        this.mRadius = 50.0f;
    }

    private Path caculateRoundRectPath(Rect rect) {
        Path path = new Path();
        float radius = getRadius();
        path.addRoundRect(new RectF(rect.left + LlmConfig.TEMPERATURE_MIN, rect.top + LlmConfig.TEMPERATURE_MIN, rect.right - LlmConfig.TEMPERATURE_MIN, rect.bottom - LlmConfig.TEMPERATURE_MIN), radius, radius, Path.Direction.CW);
        return path;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        getLocalVisibleRect(rect);
        Path pathCaculateRoundRectPath = caculateRoundRectPath(rect);
        this.mBoundPath = pathCaculateRoundRectPath;
        canvas.clipPath(pathCaculateRoundRectPath);
        super.draw(canvas);
    }

    public float getRadius() {
        return this.mRadius;
    }

    public void setRadius(float f10) {
        if (this.mRadius == f10) {
            return;
        }
        this.mRadius = f10;
        postInvalidate();
    }

    public RoundView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RoundView(Context context) {
        this(context, null);
    }
}
