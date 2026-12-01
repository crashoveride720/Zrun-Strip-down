package com.zijun.zrun.p266ui.video.edit.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes5.dex */
public final class CircleReferenceOverlay extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f72638a;

    /* JADX INFO: renamed from: b */
    public final Paint f72639b;

    /* JADX INFO: renamed from: c */
    public final Paint f72640c;

    /* JADX INFO: renamed from: d */
    public float f72641d;

    /* JADX INFO: renamed from: e */
    public float f72642e;

    /* JADX INFO: renamed from: f */
    public float f72643f;

    /* JADX INFO: renamed from: g */
    public final Path f72644g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleReferenceOverlay(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(Color.parseColor("#333333"));
        paint.setStrokeWidth(3.0f);
        this.f72638a = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#80000000"));
        paint2.setStyle(Paint.Style.FILL);
        this.f72639b = paint2;
        Paint paint3 = new Paint(1);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f72640c = paint3;
        this.f72644g = new Path();
    }

    /* JADX INFO: renamed from: a */
    public final void m69562a(float f10, float f11, float f12) {
        this.f72641d = f10;
        this.f72642e = f11;
        this.f72643f = f12;
        invalidate();
    }

    public final float getCircleCenterX() {
        return this.f72641d;
    }

    public final float getCircleCenterY() {
        return this.f72642e;
    }

    public final float getCircleRadius() {
        return this.f72643f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f72643f <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        int iSaveLayer = canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth(), getHeight(), null);
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth(), getHeight(), this.f72639b);
        canvas.drawCircle(this.f72641d, this.f72642e, this.f72643f, this.f72640c);
        canvas.restoreToCount(iSaveLayer);
        canvas.drawCircle(this.f72641d, this.f72642e, this.f72643f, this.f72638a);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f72641d == LlmConfig.TEMPERATURE_MIN && this.f72642e == LlmConfig.TEMPERATURE_MIN) {
            this.f72641d = i10 / 2.0f;
            this.f72642e = i11 / 2.0f;
        }
    }

    public /* synthetic */ CircleReferenceOverlay(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircleReferenceOverlay(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
