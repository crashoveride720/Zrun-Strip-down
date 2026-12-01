package com.baidu.navisdk.p159ui.speed.interval;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNCircleProgressBar extends View {

    /* JADX INFO: renamed from: i */
    private static int f34473i = 100;

    /* JADX INFO: renamed from: a */
    private Paint f34474a;

    /* JADX INFO: renamed from: b */
    private int f34475b;

    /* JADX INFO: renamed from: c */
    private int f34476c;

    /* JADX INFO: renamed from: d */
    private int f34477d;

    /* JADX INFO: renamed from: e */
    private int f34478e;

    /* JADX INFO: renamed from: f */
    private int f34479f;

    /* JADX INFO: renamed from: g */
    private int f34480g;

    /* JADX INFO: renamed from: h */
    private int f34481h;

    public BNCircleProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34479f = 100;
        m37761b();
        m37760a();
        new ValueAnimator();
    }

    /* JADX INFO: renamed from: a */
    private void m37758a(Canvas canvas) {
        this.f34474a.setColor(this.f34480g);
        this.f34474a.setStyle(Paint.Style.FILL);
        float f10 = this.f34476c / 2;
        canvas.drawCircle(f10, f10, f10, this.f34474a);
    }

    /* JADX INFO: renamed from: b */
    private void m37759b(Canvas canvas) {
        RectF rectF = new RectF();
        int i10 = this.f34475b / 2;
        float f10 = i10;
        rectF.left = f10;
        rectF.top = f10;
        rectF.right = this.f34476c - i10;
        rectF.bottom = this.f34477d - i10;
        this.f34474a.setStyle(Paint.Style.STROKE);
        this.f34474a.setColor(this.f34481h);
        canvas.drawArc(rectF, -90.0f, 360.0f, false, this.f34474a);
        this.f34474a.setColor(this.f34478e);
        canvas.drawArc(rectF, -90.0f, (float) (((((double) this.f34479f) * 1.0d) / ((double) f34473i)) * (-360.0d)), false, this.f34474a);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        canvas.drawColor(0);
        m37758a(canvas);
        m37759b(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f34476c = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f34477d = measuredHeight;
        int i12 = this.f34476c;
        if (i12 != measuredHeight) {
            int iMin = Math.min(i12, measuredHeight);
            this.f34476c = iMin;
            this.f34477d = iMin;
        }
    }

    public void setBarStrokeBgColor(int i10) {
        this.f34481h = i10;
    }

    public void setBgColor(int i10) {
        this.f34480g = i10;
    }

    public void setCircleStrokeWidth(int i10) {
        this.f34475b = i10;
        Paint paint = this.f34474a;
        if (paint != null) {
            paint.setStrokeWidth(i10);
        }
    }

    public void setProgressColor(int i10) {
        this.f34478e = i10;
    }

    public BNCircleProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m37760a() {
        Paint paint = new Paint();
        this.f34474a = paint;
        paint.setAntiAlias(true);
        this.f34474a.setStrokeWidth(this.f34475b);
    }

    /* JADX INFO: renamed from: b */
    public void m37761b() {
        this.f34480g = -1;
        this.f34481h = JarUtils.getResources().getColor(C4662R.color.nsdk_interval_speed_progress_bar_bg);
    }
}
