package com.baidu.navisdk.p159ui.routeguide.subview.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RGTruckAvoidanceBGView extends View {

    /* JADX INFO: renamed from: a */
    private Paint f34279a;

    /* JADX INFO: renamed from: b */
    private Paint f34280b;

    /* JADX INFO: renamed from: c */
    private Paint f34281c;

    /* JADX INFO: renamed from: d */
    private RectF f34282d;

    /* JADX INFO: renamed from: e */
    private int f34283e;

    /* JADX INFO: renamed from: f */
    private int f34284f;

    /* JADX INFO: renamed from: g */
    private int f34285g;

    /* JADX INFO: renamed from: h */
    private float f34286h;

    /* JADX INFO: renamed from: i */
    private String f34287i;

    /* JADX INFO: renamed from: j */
    private int f34288j;

    /* JADX INFO: renamed from: k */
    private int f34289k;

    /* JADX INFO: renamed from: l */
    private int f34290l;

    /* JADX INFO: renamed from: m */
    private int f34291m;

    /* JADX INFO: renamed from: n */
    private int f34292n;

    public RGTruckAvoidanceBGView(Context context) {
        super(context);
        this.f34287i = "";
        this.f34288j = 50;
        this.f34289k = 20;
        this.f34290l = -1;
        this.f34291m = -16777216;
        this.f34292n = JarUtils.getResources().getColor(C4662R.color.nsdk_rg_truck_aboidance_info_bg_color);
        m37522a();
    }

    /* JADX INFO: renamed from: a */
    private void m37522a() {
        Paint paint = new Paint(1);
        this.f34279a = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.f34279a.setColor(this.f34292n);
        this.f34279a.setStrokeWidth(this.f34289k);
        Paint paint2 = new Paint(1);
        this.f34280b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f34280b.setColor(this.f34290l);
        Paint paint3 = new Paint(1);
        this.f34281c = paint3;
        paint3.setTextAlign(Paint.Align.CENTER);
        this.f34281c.setTypeface(Typeface.DEFAULT_BOLD);
        this.f34281c.setColor(this.f34291m);
        this.f34281c.setTextSize(this.f34288j);
    }

    /* JADX INFO: renamed from: b */
    private void m37523b() {
        this.f34283e = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        this.f34284f = measuredHeight;
        int iMin = Math.min(this.f34283e, measuredHeight);
        int i10 = this.f34289k;
        float f10 = i10;
        float f11 = iMin - i10;
        RectF rectF = new RectF(f10, f10, f11, f11);
        this.f34282d = rectF;
        this.f34285g = iMin / 2;
        this.f34286h = (rectF.right - rectF.left) / 2.0f;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f10 = this.f34285g;
        canvas.drawCircle(f10, f10, this.f34286h, this.f34280b);
        canvas.drawArc(this.f34282d, LlmConfig.TEMPERATURE_MIN, 360.0f, false, this.f34279a);
        String str = this.f34287i;
        int length = str.length();
        int i10 = this.f34285g;
        canvas.drawText(str, 0, length, i10, i10 + (this.f34288j / 4), this.f34281c);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        m37523b();
    }

    public void setArcStrockeColor(int i10) {
        this.f34292n = i10;
        this.f34279a.setColor(i10);
    }

    public void setArcStrokeWidth(int i10) {
        this.f34289k = i10;
        this.f34279a.setStrokeWidth(i10);
    }

    public void setCircleColor(int i10) {
        this.f34290l = i10;
        this.f34280b.setColor(i10);
    }

    public void setText(String str) {
        this.f34287i = str;
        requestLayout();
        invalidate();
    }

    public void setTextColor(int i10) {
        this.f34291m = i10;
        this.f34281c.setColor(i10);
    }

    public void setTextSize(int i10) {
        this.f34288j = i10;
        this.f34281c.setTextSize(i10);
    }

    public RGTruckAvoidanceBGView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34287i = "";
        this.f34288j = 50;
        this.f34289k = 20;
        this.f34290l = -1;
        this.f34291m = -16777216;
        this.f34292n = JarUtils.getResources().getColor(C4662R.color.nsdk_rg_truck_aboidance_info_bg_color);
        m37522a();
    }

    public RGTruckAvoidanceBGView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34287i = "";
        this.f34288j = 50;
        this.f34289k = 20;
        this.f34290l = -1;
        this.f34291m = -16777216;
        this.f34292n = JarUtils.getResources().getColor(C4662R.color.nsdk_rg_truck_aboidance_info_bg_color);
        m37522a();
    }
}
