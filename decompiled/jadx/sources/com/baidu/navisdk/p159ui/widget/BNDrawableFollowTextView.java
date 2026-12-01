package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class BNDrawableFollowTextView extends AppCompatTextView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BNDrawableFollowTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        float fMeasureText = getPaint().measureText(getText().toString()) + getCompoundDrawablePadding() + getCompoundDrawables()[0].getIntrinsicWidth();
        if (canvas != null) {
            canvas.translate((getWidth() - fMeasureText) / 2, LlmConfig.TEMPERATURE_MIN);
        }
        super.onDraw(canvas);
    }

    public BNDrawableFollowTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNDrawableFollowTextView(Context context) {
        this(context, null, 0);
    }
}
