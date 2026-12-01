package com.zijun.zrun.p266ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import kotlin.jvm.internal.C15509j;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class RoundCornerProgressBar extends View {

    /* JADX INFO: renamed from: a */
    public float f72820a;

    /* JADX INFO: renamed from: b */
    public int f72821b;

    /* JADX INFO: renamed from: c */
    public int f72822c;

    /* JADX INFO: renamed from: d */
    public int f72823d;

    /* JADX INFO: renamed from: e */
    public float f72824e;

    /* JADX INFO: renamed from: f */
    public final Paint f72825f;

    /* JADX INFO: renamed from: g */
    public final Paint f72826g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundCornerProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f72821b = -16776961;
        this.f72822c = -16711681;
        this.f72823d = -3355444;
        this.f72824e = 20.0f;
        this.f72825f = new Paint(1);
        this.f72826g = new Paint(1);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.CustomProgressBar, 0, 0);
        try {
            this.f72820a = typedArrayObtainStyledAttributes.getFloat(R.styleable.CustomProgressBar_progress, LlmConfig.TEMPERATURE_MIN);
            this.f72821b = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomProgressBar_progressColorStart, -16776961);
            this.f72822c = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomProgressBar_progressColorEnd, -16711681);
            this.f72823d = typedArrayObtainStyledAttributes.getColor(R.styleable.CustomProgressBar_backgroundColor, -3355444);
            this.f72824e = typedArrayObtainStyledAttributes.getDimension(R.styleable.CustomProgressBar_cornerRadius, 20.0f);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        this.f72825f.setColor(this.f72823d);
        float f10 = this.f72824e;
        canvas.drawRoundRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, width, height, f10, f10, this.f72825f);
        float f11 = width * (this.f72820a / 100);
        this.f72826g.setShader(new LinearGradient(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f11, LlmConfig.TEMPERATURE_MIN, this.f72821b, this.f72822c, Shader.TileMode.CLAMP));
        float f12 = this.f72824e;
        canvas.drawRoundRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f11, height, f12, f12, this.f72826g);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.f72823d = i10;
        invalidate();
    }

    public final void setCornerRadius(float f10) {
        this.f72824e = f10;
        invalidate();
    }

    public final void setProgress(float f10) {
        this.f72820a = C18912h.m91899k(f10, LlmConfig.TEMPERATURE_MIN, 100.0f);
        invalidate();
    }

    public /* synthetic */ RoundCornerProgressBar(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundCornerProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
