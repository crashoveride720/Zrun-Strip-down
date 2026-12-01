package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes5.dex */
public class CircleProgressView extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f72729a;

    /* JADX INFO: renamed from: b */
    public final Paint f72730b;

    /* JADX INFO: renamed from: c */
    public final RectF f72731c;

    /* JADX INFO: renamed from: d */
    public final Paint f72732d;

    /* JADX INFO: renamed from: e */
    public int f72733e;

    /* JADX INFO: renamed from: f */
    public int f72734f;

    /* JADX INFO: renamed from: g */
    public float f72735g;

    /* JADX INFO: renamed from: h */
    public int f72736h;

    /* JADX INFO: renamed from: i */
    public int f72737i;

    /* JADX INFO: renamed from: j */
    public int f72738j;

    public CircleProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f72729a = new Paint(1);
        this.f72730b = new Paint(1);
        this.f72731c = new RectF();
        this.f72732d = new Paint(1);
        this.f72733e = 100;
        this.f72734f = 0;
        this.f72736h = -986123;
        this.f72737i = -32443;
        this.f72738j = -55808;
        m69597a();
    }

    /* JADX INFO: renamed from: a */
    public final void m69597a() {
        this.f72735g = getResources().getDisplayMetrics().density * 15.0f;
        Paint paint = this.f72729a;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f72729a.setColor(this.f72736h);
        this.f72729a.setStrokeWidth(this.f72735g);
        Paint paint2 = this.f72729a;
        Paint.Cap cap = Paint.Cap.BUTT;
        paint2.setStrokeCap(cap);
        this.f72730b.setStyle(style);
        this.f72730b.setStrokeWidth(this.f72735g);
        this.f72730b.setStrokeCap(cap);
        this.f72732d.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: b */
    public void m69598b(int i10, int i11, int i12) {
        this.f72736h = i10;
        this.f72737i = i11;
        this.f72738j = i12;
        this.f72729a.setColor(i10);
        m69599c();
        invalidate();
    }

    /* JADX INFO: renamed from: c */
    public final void m69599c() {
        if (this.f72731c.width() <= LlmConfig.TEMPERATURE_MIN) {
            return;
        }
        SweepGradient sweepGradient = new SweepGradient(this.f72731c.centerX(), this.f72731c.centerY(), new int[]{this.f72737i, this.f72738j}, new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f});
        Matrix matrix = new Matrix();
        matrix.postRotate(-90.0f, this.f72731c.centerX(), this.f72731c.centerY());
        sweepGradient.setLocalMatrix(matrix);
        this.f72730b.setShader(sweepGradient);
    }

    public int getMax() {
        return this.f72733e;
    }

    public int getProgress() {
        return this.f72734f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.f72731c.centerX(), this.f72731c.centerY(), this.f72731c.width() / 2.0f, this.f72729a);
        int i10 = this.f72733e;
        if (i10 > 0) {
            float f10 = (this.f72734f * 360.0f) / i10;
            canvas.drawArc(this.f72731c, -90.0f, f10, false, this.f72730b);
            if (f10 > LlmConfig.TEMPERATURE_MIN) {
                float fCenterX = this.f72731c.centerX();
                float fCenterY = this.f72731c.centerY();
                float fWidth = this.f72731c.width() / 2.0f;
                float f11 = this.f72735g / 2.0f;
                double d10 = fCenterX;
                double d11 = fWidth;
                double d12 = -90.0f;
                float fCos = (float) ((Math.cos(Math.toRadians(d12)) * d11) + d10);
                double d13 = fCenterY;
                float fSin = (float) ((Math.sin(Math.toRadians(d12)) * d11) + d13);
                double d14 = f10 - 90.0f;
                float fCos2 = (float) (d10 + (Math.cos(Math.toRadians(d14)) * d11));
                float fSin2 = (float) (d13 + (d11 * Math.sin(Math.toRadians(d14))));
                this.f72732d.setColor(this.f72737i);
                canvas.drawCircle(fCos, fSin, f11, this.f72732d);
                this.f72732d.setColor(this.f72738j);
                canvas.drawCircle(fCos2, fSin2, f11, this.f72732d);
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        float f10 = this.f72735g / 2.0f;
        this.f72731c.set(f10, f10, i10 - f10, i11 - f10);
        m69599c();
    }

    public void setMax(int i10) {
        this.f72733e = i10;
    }

    public void setProgress(int i10) {
        this.f72734f = Math.max(0, Math.min(i10, this.f72733e));
        invalidate();
    }

    public void setStrokeWidth(float f10) {
        float f11 = f10 * getResources().getDisplayMetrics().density;
        this.f72735g = f11;
        this.f72729a.setStrokeWidth(f11);
        this.f72730b.setStrokeWidth(this.f72735g);
        float f12 = this.f72735g / 2.0f;
        this.f72731c.set(f12, f12, getWidth() - f12, getHeight() - f12);
        m69599c();
        invalidate();
    }

    public CircleProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
