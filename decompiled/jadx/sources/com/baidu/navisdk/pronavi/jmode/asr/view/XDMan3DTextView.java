package com.baidu.navisdk.pronavi.jmode.asr.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.widget.TextView;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class XDMan3DTextView extends TextView {

    /* JADX INFO: renamed from: a */
    public boolean f27446a;

    /* JADX INFO: renamed from: b */
    private int[] f27447b;

    public XDMan3DTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f27446a = true;
        m27727a();
    }

    /* JADX INFO: renamed from: a */
    private void m27727a() {
        this.f27447b = new int[]{Color.parseColor("#FFB7B7"), Color.parseColor("#FFD6EF"), Color.parseColor("#C3BDFF"), Color.parseColor("#C9D3FF"), Color.parseColor("#D3F1FF")};
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        getPaint().setShader(new LinearGradient(getPaddingStart(), LlmConfig.TEMPERATURE_MIN, getMeasuredWidth() - getPaddingEnd(), LlmConfig.TEMPERATURE_MIN, this.f27447b, new float[]{LlmConfig.TEMPERATURE_MIN, 0.05f, 0.4f, 0.8f, 1.0f}, Shader.TileMode.CLAMP));
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void requestLayout() {
        if (this.f27446a) {
            super.requestLayout();
        }
    }

    public XDMan3DTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
