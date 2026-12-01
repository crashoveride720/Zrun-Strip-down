package com.baidu.p055ar;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;

/* JADX INFO: renamed from: com.baidu.ar.kd */
/* JADX INFO: loaded from: classes.dex */
public class C3262kd extends ReplacementSpan {

    /* JADX INFO: renamed from: CR */
    private int f15553CR;

    public C3262kd(int i10) {
        this.f15553CR = i10;
    }

    /* JADX INFO: renamed from: a */
    private TextPaint m14452a(Paint paint) {
        TextPaint textPaint = new TextPaint(paint);
        int i10 = this.f15553CR;
        if (i10 != -1) {
            textPaint.setTextSize(i10 * textPaint.density);
        }
        return textPaint;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i10, int i11, float f10, int i12, int i13, int i14, Paint paint) {
        TextPaint textPaintM14452a = m14452a(paint);
        Paint.FontMetricsInt fontMetricsInt = textPaintM14452a.getFontMetricsInt();
        canvas.drawText(charSequence, i10, i11, f10, i13 - (((((fontMetricsInt.ascent + i13) + i13) + fontMetricsInt.descent) / 2) - ((i12 + i14) / 2)), textPaintM14452a);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        return (int) m14452a(paint).measureText(charSequence, i10, i11);
    }
}
