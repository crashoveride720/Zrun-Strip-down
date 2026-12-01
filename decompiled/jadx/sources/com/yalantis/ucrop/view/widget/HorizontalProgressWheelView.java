package com.yalantis.ucrop.view.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.zijun.voicelib.llm.LlmConfig;
import p402j1.C14715a;

/* JADX INFO: loaded from: classes5.dex */
public class HorizontalProgressWheelView extends View {

    /* JADX INFO: renamed from: a */
    public final Rect f69382a;

    /* JADX INFO: renamed from: b */
    public InterfaceC12171a f69383b;

    /* JADX INFO: renamed from: c */
    public float f69384c;

    /* JADX INFO: renamed from: d */
    public Paint f69385d;

    /* JADX INFO: renamed from: e */
    public Paint f69386e;

    /* JADX INFO: renamed from: f */
    public int f69387f;

    /* JADX INFO: renamed from: g */
    public int f69388g;

    /* JADX INFO: renamed from: h */
    public int f69389h;

    /* JADX INFO: renamed from: i */
    public boolean f69390i;

    /* JADX INFO: renamed from: j */
    public float f69391j;

    /* JADX INFO: renamed from: k */
    public int f69392k;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.widget.HorizontalProgressWheelView$a */
    public interface InterfaceC12171a {
        /* JADX INFO: renamed from: a */
        void mo66669a();

        /* JADX INFO: renamed from: b */
        void mo66670b();

        /* JADX INFO: renamed from: c */
        void mo66671c(float f10, float f11);
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f69382a = new Rect();
        m66754a();
    }

    /* JADX INFO: renamed from: a */
    public final void m66754a() {
        this.f69392k = C14715a.m76421b(getContext(), R$color.ucrop_color_widget_rotate_mid_line);
        this.f69387f = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_width_horizontal_wheel_progress_line);
        this.f69388g = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_height_horizontal_wheel_progress_line);
        this.f69389h = getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_margin_horizontal_wheel_progress_line);
        Paint paint = new Paint(1);
        this.f69385d = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f69385d.setStrokeWidth(this.f69387f);
        this.f69385d.setColor(getResources().getColor(R$color.ucrop_color_progress_wheel_line));
        Paint paint2 = new Paint(this.f69385d);
        this.f69386e = paint2;
        paint2.setColor(this.f69392k);
        this.f69386e.setStrokeCap(Paint.Cap.ROUND);
        this.f69386e.setStrokeWidth(getContext().getResources().getDimensionPixelSize(R$dimen.ucrop_width_middle_wheel_progress_line));
    }

    /* JADX INFO: renamed from: b */
    public final void m66755b(MotionEvent motionEvent, float f10) {
        this.f69391j -= f10;
        postInvalidate();
        this.f69384c = motionEvent.getX();
        InterfaceC12171a interfaceC12171a = this.f69383b;
        if (interfaceC12171a != null) {
            interfaceC12171a.mo66671c(-f10, this.f69391j);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.getClipBounds(this.f69382a);
        int iWidth = this.f69382a.width();
        int i10 = this.f69387f;
        int i11 = this.f69389h;
        int i12 = iWidth / (i10 + i11);
        float f10 = this.f69391j % (i11 + i10);
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = i12 / 4;
            if (i13 < i14) {
                this.f69385d.setAlpha((int) ((i13 / i14) * 255.0f));
            } else {
                int i15 = (i12 * 3) / 4;
                Paint paint = this.f69385d;
                if (i13 > i15) {
                    paint.setAlpha((int) (((i12 - i13) / i14) * 255.0f));
                } else {
                    paint.setAlpha(255);
                }
            }
            float f11 = -f10;
            Rect rect = this.f69382a;
            float f12 = rect.left + f11 + ((this.f69387f + this.f69389h) * i13);
            float fCenterY = rect.centerY() - (this.f69388g / 4.0f);
            Rect rect2 = this.f69382a;
            canvas.drawLine(f12, fCenterY, f11 + rect2.left + ((this.f69387f + this.f69389h) * i13), rect2.centerY() + (this.f69388g / 4.0f), this.f69385d);
        }
        canvas.drawLine(this.f69382a.centerX(), this.f69382a.centerY() - (this.f69388g / 2.0f), this.f69382a.centerX(), (this.f69388g / 2.0f) + this.f69382a.centerY(), this.f69386e);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f69384c = motionEvent.getX();
        } else if (action == 1) {
            InterfaceC12171a interfaceC12171a = this.f69383b;
            if (interfaceC12171a != null) {
                this.f69390i = false;
                interfaceC12171a.mo66669a();
            }
        } else if (action == 2) {
            float x10 = motionEvent.getX() - this.f69384c;
            if (x10 != LlmConfig.TEMPERATURE_MIN) {
                if (!this.f69390i) {
                    this.f69390i = true;
                    InterfaceC12171a interfaceC12171a2 = this.f69383b;
                    if (interfaceC12171a2 != null) {
                        interfaceC12171a2.mo66670b();
                    }
                }
                m66755b(motionEvent, x10);
            }
        }
        return true;
    }

    public void setMiddleLineColor(int i10) {
        this.f69392k = i10;
        invalidate();
    }

    public void setScrollingListener(InterfaceC12171a interfaceC12171a) {
        this.f69383b = interfaceC12171a;
    }

    public HorizontalProgressWheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
