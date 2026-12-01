package com.baidu.navisdk.module.carlogo.views;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class ThreeDColorView extends View {

    /* JADX INFO: renamed from: a */
    private boolean f24025a;

    /* JADX INFO: renamed from: b */
    private int f24026b;

    /* JADX INFO: renamed from: c */
    private int f24027c;

    /* JADX INFO: renamed from: d */
    private int f24028d;

    /* JADX INFO: renamed from: e */
    private Paint f24029e;

    /* JADX INFO: renamed from: f */
    private float f24030f;

    /* JADX INFO: renamed from: g */
    private float f24031g;

    /* JADX INFO: renamed from: h */
    private float f24032h;

    /* JADX INFO: renamed from: i */
    private float f24033i;

    /* JADX INFO: renamed from: j */
    private float f24034j;

    /* JADX INFO: renamed from: k */
    private float f24035k;

    /* JADX INFO: renamed from: l */
    private float f24036l;

    /* JADX INFO: renamed from: m */
    private int f24037m;

    /* JADX INFO: renamed from: n */
    private Bitmap f24038n;

    /* JADX INFO: renamed from: o */
    private RectF f24039o;

    /* JADX INFO: renamed from: p */
    private PaintFlagsDrawFilter f24040p;

    public ThreeDColorView(Context context) {
        super(context);
        m23088a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m23088a(Context context) {
        setBackgroundResource(R.color.transparent);
        Paint paint = new Paint();
        this.f24029e = paint;
        paint.setAntiAlias(true);
        this.f24029e.setStyle(Paint.Style.FILL);
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_29dp);
        this.f24037m = dimensionPixelSize / 2;
        this.f24036l = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_1dp);
        this.f24035k = resources.getDimension(C4662R.dimen.navi_dimens_29dp) / 2.0f;
        float dimension = resources.getDimension(C4662R.dimen.navi_dimens_17dp) / 2.0f;
        float f10 = this.f24036l / 2.0f;
        float f11 = dimension - f10;
        this.f24034j = f11;
        this.f24033i = f11 - f10;
        this.f24032h = resources.getDimension(C4662R.dimen.navi_dimens_21dp) / 2.0f;
        float dimension2 = resources.getDimension(C4662R.dimen.navi_dimens_13dp) / 2.0f;
        float f12 = this.f24036l;
        float f13 = f12 / 2.0f;
        float f14 = dimension2 - f13;
        this.f24031g = f14;
        this.f24030f = f14 - f13;
        this.f24036l = f12 + 0.03f;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, C4662R.drawable.nsdk_icon_3d_color_selected);
        this.f24038n = bitmapDecodeResource;
        int width = bitmapDecodeResource.getWidth();
        int height = this.f24038n.getHeight();
        float f15 = (dimensionPixelSize - width) / 2.0f;
        float f16 = (dimensionPixelSize - height) / 2.0f;
        this.f24039o = new RectF(f15, f16, width + f15, height + f16);
        this.f24040p = new PaintFlagsDrawFilter(0, 3);
    }

    /* JADX INFO: renamed from: b */
    private void m23090b(Canvas canvas) {
        Paint paint = this.f24029e;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f24029e.setStrokeWidth(LlmConfig.TEMPERATURE_MIN);
        this.f24029e.setColor(this.f24026b);
        float f10 = this.f24037m;
        canvas.drawCircle(f10, f10, this.f24032h, this.f24029e);
        this.f24029e.setStyle(Paint.Style.STROKE);
        this.f24029e.setStrokeWidth(this.f24036l);
        this.f24029e.setColor(this.f24027c);
        float f11 = this.f24037m;
        canvas.drawCircle(f11, f11, this.f24031g, this.f24029e);
        this.f24029e.setStyle(style);
        this.f24029e.setStrokeWidth(LlmConfig.TEMPERATURE_MIN);
        this.f24029e.setColor(this.f24028d);
        float f12 = this.f24037m;
        canvas.drawCircle(f12, f12, this.f24030f, this.f24029e);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f24025a) {
            m23089a(canvas);
        } else {
            m23090b(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int i12 = this.f24037m * 2;
        setMeasuredDimension(i12, i12);
    }

    @Override // android.view.View
    public void setSelected(boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ThreeDColorView", "setSelected: " + z10 + ", last:" + this.f24025a);
        }
        this.f24025a = z10;
        invalidate();
    }

    public ThreeDColorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m23088a(context);
    }

    public ThreeDColorView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m23088a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m23092a(int i10, int i11, int i12, boolean z10) {
        this.f24026b = i10;
        this.f24027c = i11;
        this.f24028d = i12;
        this.f24025a = z10;
        invalidate();
    }

    /* JADX INFO: renamed from: a */
    private void m23089a(Canvas canvas) {
        Paint paint = this.f24029e;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f24029e.setStrokeWidth(LlmConfig.TEMPERATURE_MIN);
        this.f24029e.setColor(this.f24026b);
        float f10 = this.f24037m;
        canvas.drawCircle(f10, f10, this.f24035k, this.f24029e);
        this.f24029e.setStyle(Paint.Style.STROKE);
        this.f24029e.setStrokeWidth(this.f24036l);
        this.f24029e.setColor(this.f24027c);
        float f11 = this.f24037m;
        canvas.drawCircle(f11, f11, this.f24034j, this.f24029e);
        this.f24029e.setStyle(style);
        this.f24029e.setStrokeWidth(LlmConfig.TEMPERATURE_MIN);
        this.f24029e.setColor(this.f24028d);
        float f12 = this.f24037m;
        canvas.drawCircle(f12, f12, this.f24033i, this.f24029e);
        canvas.setDrawFilter(this.f24040p);
        canvas.drawBitmap(this.f24038n, (Rect) null, this.f24039o, (Paint) null);
    }

    /* JADX INFO: renamed from: a */
    public void m23091a() {
        Bitmap bitmap = this.f24038n;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f24038n.recycle();
            this.f24038n = null;
        }
        this.f24039o = null;
    }
}
