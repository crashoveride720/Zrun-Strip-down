package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import kotlin.jvm.internal.C15509j;
import p789zl.C21307o;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class BloodPressureView extends View {

    /* JADX INFO: renamed from: a */
    public final int f72720a;

    /* JADX INFO: renamed from: b */
    public final int f72721b;

    /* JADX INFO: renamed from: c */
    public int f72722c;

    /* JADX INFO: renamed from: d */
    public int f72723d;

    /* JADX INFO: renamed from: e */
    public final Paint f72724e;

    /* JADX INFO: renamed from: f */
    public final Paint f72725f;

    /* JADX INFO: renamed from: g */
    public final Paint f72726g;

    /* JADX INFO: renamed from: h */
    public final Paint f72727h;

    /* JADX INFO: renamed from: i */
    public final Paint f72728i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BloodPressureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        this.f72721b = 200;
        this.f72722c = BNExpandConstraintLayout.MIN_DISTANCE;
        this.f72723d = 80;
        Paint paint = new Paint(1);
        paint.setColor(Color.parseColor("#FFA07A"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(4.0f);
        this.f72724e = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(Color.parseColor("#FFA07A"));
        paint2.setStyle(Paint.Style.FILL);
        this.f72725f = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(Color.parseColor("#FFA07A"));
        paint3.setTextSize(42.0f);
        Paint.Align align = Paint.Align.RIGHT;
        paint3.setTextAlign(align);
        this.f72726g = paint3;
        Paint paint4 = new Paint(1);
        paint4.setColor(Color.parseColor("#FFA07A"));
        paint4.setTextSize(C21307o.m99312c(18.0f));
        paint4.setTextAlign(Paint.Align.CENTER);
        this.f72727h = paint4;
        Paint paint5 = new Paint(1);
        paint5.setColor(Color.parseColor("#FFA07A"));
        paint5.setTextSize(C21307o.m99312c(16.0f));
        paint5.setTextAlign(align);
        this.f72728i = paint5;
    }

    /* JADX INFO: renamed from: a */
    public final void m69596a(int i10, int i11) {
        this.f72722c = C18912h.m91900l(i10, this.f72720a, this.f72721b);
        this.f72723d = C18912h.m91900l(i11, this.f72720a, this.f72721b);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        float f10 = 2;
        float f11 = ((0.25f * width) * f10) / 3;
        float f12 = 0.7f * height;
        float f13 = (width / f10) - (f11 / f10);
        float f14 = height * 0.1f;
        float f15 = f13 + f11;
        float f16 = f14 + f12;
        float f17 = f11 / 4;
        canvas.drawRoundRect(new RectF(f13, f14, f15, f16), f17, f17, this.f72724e);
        int i10 = this.f72721b;
        int i11 = this.f72720a;
        int i12 = i10 - i11;
        float f18 = f12 / i12;
        canvas.drawRect(new RectF(f13, f16 - ((this.f72722c - i11) * f18), f15, f16 - ((this.f72723d - i11) * f18)), this.f72725f);
        int i13 = i12 / 10;
        float f19 = f12 / 10;
        int i14 = 0;
        while (true) {
            float f20 = f16 - (i14 * f19);
            int i15 = this.f72720a + (i14 * i13);
            float f21 = 20;
            float f22 = f13;
            canvas.drawLine(f22 - f21, f20, f22, f20, this.f72724e);
            Paint paint = this.f72728i;
            Paint.Align align = Paint.Align.RIGHT;
            paint.setTextAlign(align);
            float f23 = 25;
            float f24 = f22 - f23;
            float f25 = 14 + f20;
            canvas.drawText(String.valueOf(i15), f24, f25, this.f72728i);
            float f26 = f16;
            float f27 = f15;
            canvas.drawLine(f27, f20, f21 + f15, f20, this.f72724e);
            Paint paint2 = this.f72728i;
            Paint.Align align2 = Paint.Align.LEFT;
            paint2.setTextAlign(align2);
            float f28 = f27 + f23;
            canvas.drawText(String.valueOf((int) (((double) i15) / 7.5d)), f28, f25, this.f72728i);
            if (i14 == 10) {
                this.f72727h.setTextAlign(align);
                canvas.drawText("mmHg", f24, f26 + C21307o.m99312c(18.0f) + C21307o.m99311b(10.0f), this.f72727h);
                this.f72727h.setTextAlign(align2);
                canvas.drawText("kPa", f28, f26 + C21307o.m99312c(18.0f) + C21307o.m99311b(10.0f), this.f72727h);
                return;
            }
            i14++;
            f15 = f27;
            f13 = f22;
            f16 = f26;
        }
    }

    public final void setDiastolicValue(int i10) {
        this.f72723d = C18912h.m91900l(i10, this.f72720a, this.f72721b);
        invalidate();
    }

    public final void setSystolicValue(int i10) {
        this.f72722c = C18912h.m91900l(i10, this.f72720a, this.f72721b);
        invalidate();
    }

    public /* synthetic */ BloodPressureView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BloodPressureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
