package com.baidu.navisdk.p159ui.widget.likebutton;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class DotsView extends View {
    private static final int DOTS_COUNT = 8;
    public static final Property<DotsView, Float> DOTS_PROGRESS = new Property<DotsView, Float>(Float.class, "dotsProgress") { // from class: com.baidu.navisdk.ui.widget.likebutton.DotsView.1
        @Override // android.util.Property
        public Float get(DotsView dotsView) {
            return Float.valueOf(dotsView.getCurrentProgress());
        }

        @Override // android.util.Property
        public void set(DotsView dotsView, Float f10) {
            dotsView.setCurrentProgress(f10.floatValue());
        }
    };
    private static final int OUTER_DOTS_POSITION_ANGLE = 45;
    private int COLOR_1;
    private int COLOR_2;
    private int COLOR_3;
    private int COLOR_4;
    private ArgbEvaluator argbEvaluator;
    private int centerX;
    private int centerY;
    private final Paint[] circlePaints;
    private float currentDotSize1;
    private float currentProgress;
    private float currentRadius1;
    private float maxDotSize;
    private float maxOuterDotsRadius;

    public DotsView(Context context) {
        super(context);
        this.COLOR_1 = -16121;
        this.COLOR_2 = -26624;
        this.COLOR_3 = -43230;
        this.COLOR_4 = -769226;
        this.circlePaints = new Paint[4];
        this.currentProgress = LlmConfig.TEMPERATURE_MIN;
        this.currentRadius1 = LlmConfig.TEMPERATURE_MIN;
        this.currentDotSize1 = LlmConfig.TEMPERATURE_MIN;
        this.argbEvaluator = new ArgbEvaluator();
        init();
    }

    private float dip2px(Context context, float f10) {
        return (context.getResources().getDisplayMetrics().density * f10) + 0.5f;
    }

    private void drawOuterDotsFrame(Canvas canvas) {
        for (int i10 = 0; i10 < 8; i10++) {
            double d10 = (((double) (i10 * 45)) * 3.141592653589793d) / 180.0d;
            int iCos = (int) (((double) this.centerX) + (((double) this.currentRadius1) * Math.cos(d10)));
            float fSin = (int) (((double) this.centerY) + (((double) this.currentRadius1) * Math.sin(d10)));
            float f10 = this.currentDotSize1;
            Paint[] paintArr = this.circlePaints;
            canvas.drawCircle(iCos, fSin, f10, paintArr[i10 % paintArr.length]);
        }
    }

    private void init() {
        int i10 = 0;
        while (true) {
            Paint[] paintArr = this.circlePaints;
            if (i10 >= paintArr.length) {
                return;
            }
            paintArr[i10] = new Paint();
            this.circlePaints[i10].setStyle(Paint.Style.FILL);
            i10++;
        }
    }

    private void updateDotsAlpha() {
        int iMapValueFromRangeToRange = (int) Utils.mapValueFromRangeToRange((float) Utils.clamp(this.currentProgress, 0.6000000238418579d, 1.0d), 0.6000000238418579d, 1.0d, 255.0d, 0.0d);
        this.circlePaints[0].setAlpha(iMapValueFromRangeToRange);
        this.circlePaints[1].setAlpha(iMapValueFromRangeToRange);
        this.circlePaints[2].setAlpha(iMapValueFromRangeToRange);
        this.circlePaints[3].setAlpha(iMapValueFromRangeToRange);
    }

    private void updateDotsPaints() {
        float f10 = this.currentProgress;
        if (f10 < 0.5f) {
            float fMapValueFromRangeToRange = (float) Utils.mapValueFromRangeToRange(f10, 0.0d, 0.5d, 0.0d, 1.0d);
            this.circlePaints[0].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange, Integer.valueOf(this.COLOR_1), Integer.valueOf(this.COLOR_2))).intValue());
            this.circlePaints[1].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange, Integer.valueOf(this.COLOR_2), Integer.valueOf(this.COLOR_3))).intValue());
            this.circlePaints[2].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange, Integer.valueOf(this.COLOR_3), Integer.valueOf(this.COLOR_4))).intValue());
            this.circlePaints[3].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange, Integer.valueOf(this.COLOR_4), Integer.valueOf(this.COLOR_1))).intValue());
            return;
        }
        float fMapValueFromRangeToRange2 = (float) Utils.mapValueFromRangeToRange(f10, 0.5d, 1.0d, 0.0d, 1.0d);
        this.circlePaints[0].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange2, Integer.valueOf(this.COLOR_2), Integer.valueOf(this.COLOR_3))).intValue());
        this.circlePaints[1].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange2, Integer.valueOf(this.COLOR_3), Integer.valueOf(this.COLOR_4))).intValue());
        this.circlePaints[2].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange2, Integer.valueOf(this.COLOR_4), Integer.valueOf(this.COLOR_1))).intValue());
        this.circlePaints[3].setColor(((Integer) this.argbEvaluator.evaluate(fMapValueFromRangeToRange2, Integer.valueOf(this.COLOR_1), Integer.valueOf(this.COLOR_2))).intValue());
    }

    private void updateOuterDotsPosition() {
        float f10 = this.currentProgress;
        float f11 = this.maxOuterDotsRadius;
        if (f10 < 0.3f) {
            this.currentRadius1 = (float) Utils.mapValueFromRangeToRange(f10, 0.0d, 0.30000001192092896d, 0.0d, f11 * 0.8f);
        } else {
            this.currentRadius1 = (float) Utils.mapValueFromRangeToRange(f10, 0.30000001192092896d, 1.0d, 0.8f * f11, f11);
        }
        float f12 = this.currentProgress;
        if (f12 == LlmConfig.TEMPERATURE_MIN) {
            this.currentDotSize1 = LlmConfig.TEMPERATURE_MIN;
            return;
        }
        double d10 = f12;
        float f13 = this.maxDotSize;
        if (d10 < 0.7d) {
            this.currentDotSize1 = f13;
        } else {
            this.currentDotSize1 = (float) Utils.mapValueFromRangeToRange(d10, 0.699999988079071d, 1.0d, f13, 0.0d);
        }
    }

    public float getCurrentProgress() {
        return this.currentProgress;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        drawOuterDotsFrame(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int i14 = i10 / 2;
        this.centerX = i14;
        this.centerY = i11 / 2;
        float fDip2px = dip2px(getContext(), 0.75f);
        this.maxDotSize = fDip2px;
        this.maxOuterDotsRadius = (i14 - (fDip2px * 2.0f)) + dip2px(getContext(), 12.0f);
    }

    public void setColors(int i10, int i11) {
        this.COLOR_1 = i10;
        this.COLOR_2 = i11;
        this.COLOR_3 = i10;
        this.COLOR_4 = i11;
        invalidate();
    }

    public void setCurrentProgress(float f10) {
        this.currentProgress = f10;
        updateOuterDotsPosition();
        updateDotsPaints();
        updateDotsAlpha();
        postInvalidate();
    }

    public DotsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.COLOR_1 = -16121;
        this.COLOR_2 = -26624;
        this.COLOR_3 = -43230;
        this.COLOR_4 = -769226;
        this.circlePaints = new Paint[4];
        this.currentProgress = LlmConfig.TEMPERATURE_MIN;
        this.currentRadius1 = LlmConfig.TEMPERATURE_MIN;
        this.currentDotSize1 = LlmConfig.TEMPERATURE_MIN;
        this.argbEvaluator = new ArgbEvaluator();
        init();
    }

    public DotsView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.COLOR_1 = -16121;
        this.COLOR_2 = -26624;
        this.COLOR_3 = -43230;
        this.COLOR_4 = -769226;
        this.circlePaints = new Paint[4];
        this.currentProgress = LlmConfig.TEMPERATURE_MIN;
        this.currentRadius1 = LlmConfig.TEMPERATURE_MIN;
        this.currentDotSize1 = LlmConfig.TEMPERATURE_MIN;
        this.argbEvaluator = new ArgbEvaluator();
        init();
    }
}
