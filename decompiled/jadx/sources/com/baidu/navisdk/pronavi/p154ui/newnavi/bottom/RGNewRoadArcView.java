package com.baidu.navisdk.pronavi.p154ui.newnavi.bottom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: loaded from: classes2.dex */
public final class RGNewRoadArcView extends View {

    /* JADX INFO: renamed from: a */
    private float f29078a;

    /* JADX INFO: renamed from: b */
    private float f29079b;

    /* JADX INFO: renamed from: c */
    private float f29080c;

    /* JADX INFO: renamed from: d */
    private float f29081d;

    /* JADX INFO: renamed from: e */
    private float f29082e;

    /* JADX INFO: renamed from: f */
    private double f29083f;

    /* JADX INFO: renamed from: g */
    private float f29084g;

    /* JADX INFO: renamed from: h */
    private float f29085h;

    /* JADX INFO: renamed from: i */
    private float f29086i;

    /* JADX INFO: renamed from: j */
    private int f29087j;

    /* JADX INFO: renamed from: k */
    private final List<C4912r> f29088k;

    /* JADX INFO: renamed from: l */
    private int f29089l;

    /* JADX INFO: renamed from: m */
    private Paint f29090m;

    /* JADX INFO: renamed from: n */
    private Paint f29091n;

    /* JADX INFO: renamed from: o */
    private final Paint[] f29092o;

    /* JADX INFO: renamed from: p */
    private Paint f29093p;

    /* JADX INFO: renamed from: q */
    private Bitmap f29094q;

    /* JADX INFO: renamed from: r */
    private final RectF f29095r;

    /* JADX INFO: renamed from: s */
    private int f29096s;

    /* JADX INFO: renamed from: t */
    private int f29097t;

    /* JADX INFO: renamed from: u */
    private int f29098u;

    static {
        new C6256a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"Recycle", "CustomViewStyleable"})
    public RGNewRoadArcView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f29078a = 260.0f;
        this.f29079b = 20.0f;
        this.f29080c = 15.0f;
        this.f29081d = 4060.0f;
        this.f29082e = 81200.0f;
        this.f29084g = 60.0f;
        this.f29085h = 15.0f;
        this.f29088k = new ArrayList();
        this.f29092o = new Paint[5];
        this.f29095r = new RectF();
        m30573a(context);
        m30572a();
        m30581c();
        setBackground(null);
    }

    /* JADX INFO: renamed from: a */
    private final void m30574a(Canvas canvas) {
        float fM30583d = m30583d(getCutCarPointLeftPosition());
        try {
            float width = getWidth() >> 1;
            float f10 = this.f29081d;
            float fM30569a = m30569a(width, f10, fM30583d, f10);
            float width2 = getWidth() >> 1;
            float f11 = this.f29081d;
            float fM30577b = m30577b(width2, f11, fM30583d, f11);
            RectF rectF = this.f29095r;
            float f12 = fM30569a - this.f29085h;
            rectF.left = f12;
            rectF.top = fM30577b;
            float f13 = this.f29084g;
            rectF.right = f12 + f13;
            rectF.bottom = fM30577b + f13;
            Bitmap bitmap = this.f29094q;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (Rect) null, rectF, this.f29090m);
            }
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("BNJModelRoadConditionView_onDraw", e10);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final float m30577b(float f10, float f11, float f12, float f13) {
        float fM30576b = m30576b((float) (((double) f11) + (((double) f13) * Math.sin((((double) f12) * 3.141592653589793d) / ((double) 180)))));
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJModelRoadConditionView", "getCutPointY: y1 2222 = " + fM30576b);
        }
        return fM30576b;
    }

    /* JADX INFO: renamed from: c */
    private final void m30581c() {
        Paint paint = this.f29091n;
        if (paint != null) {
            paint.setAntiAlias(true);
        }
        Paint paint2 = this.f29090m;
        if (paint2 != null) {
            paint2.setStrokeJoin(Paint.Join.ROUND);
            paint2.setStrokeCap(Paint.Cap.ROUND);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setAntiAlias(true);
            paint2.setStrokeWidth(this.f29080c);
            paint2.setColor(C4912r.m22417a(0));
        }
        Paint paint3 = this.f29093p;
        if (paint3 != null) {
            paint3.setStrokeJoin(Paint.Join.BEVEL);
            paint3.setStrokeCap(Paint.Cap.SQUARE);
            paint3.setStyle(Paint.Style.STROKE);
            paint3.setAntiAlias(true);
            paint3.setStrokeWidth(this.f29080c);
            paint3.setColor(C7080b.m37796b(C4662R.color.bnav_arc_road_condition_pass_bg));
        }
        int length = this.f29092o.length;
        for (int i10 = 0; i10 < length; i10++) {
            Paint paint4 = this.f29092o[i10];
            if (paint4 != null) {
                paint4.setStrokeJoin(Paint.Join.BEVEL);
                paint4.setStrokeCap(Paint.Cap.SQUARE);
                paint4.setStyle(Paint.Style.STROKE);
                paint4.setAntiAlias(true);
                paint4.setStrokeWidth(this.f29080c);
                paint4.setColor(C4912r.m22417a(i10));
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m30584d(Canvas canvas, RectF rectF) {
        float cutCarPointRightPosition = getCutCarPointRightPosition();
        int size = this.f29088k.size();
        float f10 = LlmConfig.TEMPERATURE_MIN;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C4912r c4912r = this.f29088k.get(i11);
            int i12 = c4912r.f23441c;
            int i13 = this.f29087j;
            if (i12 <= i13) {
                i10 = i12;
            } else {
                float fM30570a = m30570a(c4912r.f23441c - Math.max(i13, i10), this.f29082e - cutCarPointRightPosition);
                float fMax = Math.max(cutCarPointRightPosition, f10);
                float f11 = fMax + fM30570a;
                if (this.f29088k.size() != 1) {
                    float fM30583d = m30583d(fMax);
                    float fM30580c = m30580c(fM30570a);
                    Paint paint = this.f29092o[c4912r.f23440b];
                    paint.getClass();
                    canvas.drawArc(rectF, fM30583d, fM30580c, false, paint);
                } else {
                    float fM30583d2 = m30583d(fMax);
                    float f12 = this.f29079b;
                    Paint paint2 = this.f29092o[c4912r.f23440b];
                    paint2.getClass();
                    canvas.drawArc(rectF, fM30583d2, f12, false, paint2);
                }
                i10 = c4912r.f23441c;
                f10 = f11;
            }
        }
    }

    private final float getCutCarPointLeftPosition() {
        float f10 = this.f29082e;
        float f11 = (float) (((double) f10) * this.f29083f);
        if (f11 < LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return f11 > f10 ? f10 : f11;
    }

    private final float getCutCarPointRightPosition() {
        float f10 = this.f29082e;
        float f11 = (float) (((double) f10) * this.f29083f);
        if (f11 < LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return f11 > f10 ? f10 : f11;
    }

    private final float getCutCarPointXPosition() {
        int i10 = this.f29097t;
        float f10 = (float) (((double) i10) * this.f29083f);
        float f11 = i10;
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (f10 > f11) {
            return f11;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJModelRoadConditionView", "getCutCarPointXPosition: x 111 = " + f10);
        }
        return f10;
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public final int getCarCurrentAddDist() {
        return this.f29087j;
    }

    public final int getType() {
        return this.f29098u;
    }

    public final int getViewHeight() {
        return this.f29096s;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        int i10 = this.f29097t;
        if (i10 <= 0 || this.f29096s <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNJModelRoadConditionView", "onDraw-> width= " + this.f29097t + ", height= " + this.f29096s);
                return;
            }
            return;
        }
        RectF rectFM30571a = m30571a(this.f29081d, i10 / 2);
        m30578b(canvas, rectFM30571a);
        if (m30579b()) {
            m30584d(canvas, rectFM30571a);
        } else {
            m30575a(canvas, rectFM30571a);
        }
        EnumC7268i enumC7268i2 = EnumC7268i.COMMON_UI;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("BNJModelRoadConditionView", "onDraw-> mCurCarProgress=" + this.f29083f + ", mType:" + this.f29098u + ",height: " + this.f29096s);
        }
        m30582c(canvas, rectFM30571a);
        m30574a(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        long measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        this.f29097t = measuredWidth;
        this.f29096s = (int) measuredHeight;
        float f10 = 2;
        float fSin = (float) (((double) (measuredWidth / 2)) / Math.sin(Math.toRadians(this.f29079b / f10)));
        this.f29081d = fSin;
        float f11 = this.f29079b;
        this.f29082e = fSin * f11;
        Math.tan(Math.toRadians(f11 / f10));
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJModelRoadConditionView", "onMeasure: startAngle = " + this.f29078a + ", angleLength = " + this.f29079b + ", arcLength = " + this.f29082e + ", arcRadius = " + this.f29081d + ", arcLength = " + this.f29082e);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.pronavi.ui.newnavi.bottom.RGNewRoadArcView$a */
    public static final class C6256a {
        public /* synthetic */ C6256a(C15509j c15509j) {
            this();
        }

        private C6256a() {
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m30578b(Canvas canvas, RectF rectF) {
        Paint paint = new Paint();
        paint.setColor(Color.parseColor("#FF1FCEAA"));
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(this.f29080c);
        canvas.drawArc(rectF, this.f29078a, this.f29079b, false, paint);
    }

    /* JADX INFO: renamed from: b */
    private final float m30576b(float f10) {
        return Math.max(Math.min(f10, this.f29086i - this.f29080c), LlmConfig.TEMPERATURE_MIN);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m30579b() {
        return this.f29088k.size() > 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RGNewRoadArcView(Context context) {
        this(context, null);
        context.getClass();
    }

    /* JADX INFO: renamed from: a */
    private final void m30575a(Canvas canvas, RectF rectF) {
        float f10 = this.f29078a;
        float f11 = this.f29079b;
        Paint paint = this.f29090m;
        paint.getClass();
        canvas.drawArc(rectF, f10, f11, false, paint);
    }

    /* JADX INFO: renamed from: a */
    private final float m30569a(float f10, float f11, float f12, float f13) {
        float fM30568a = m30568a((float) Math.abs(((double) f10) + (((double) f13) * Math.cos((((double) f12) * 3.141592653589793d) / ((double) 180)))));
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJModelRoadConditionView", "getCutPointX: x1 = " + fM30568a);
        }
        return fM30568a;
    }

    /* JADX INFO: renamed from: a */
    private final float m30568a(float f10) {
        float f11 = this.f29084g;
        float f12 = f11 / 2;
        float f13 = (this.f29097t - f11) + this.f29085h;
        if (f10 < f12) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        return f10 > f13 ? f13 : f10 - f12;
    }

    /* JADX INFO: renamed from: a */
    private final RectF m30571a(float f10, int i10) {
        float f11 = this.f29080c;
        float f12 = i10;
        return new RectF(f11 - (f10 - f12), this.f29086i, (f12 + f10) - f11, f10);
    }

    /* JADX INFO: renamed from: a */
    private final void m30573a(Context context) {
        this.f29094q = BitmapFactory.decodeResource(getResources(), C4662R.drawable.nsdk_drawable_bottom_carpoint);
        this.f29080c = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_new_road_condition_arc_width);
        this.f29084g = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_new_car_point_length);
        this.f29085h = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.nsdk_rg_new_car_point_margin);
        this.f29086i = this.f29084g / 2;
    }

    /* JADX INFO: renamed from: a */
    private final void m30572a() {
        this.f29091n = new Paint();
        this.f29090m = new Paint();
        this.f29093p = new Paint();
        int length = this.f29092o.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f29092o[i10] = new Paint();
        }
    }

    /* JADX INFO: renamed from: a */
    private final float m30570a(int i10, float f10) {
        int i11 = this.f29089l;
        return i11 <= 0 ? LlmConfig.TEMPERATURE_MIN : (f10 * i10) / i11;
    }

    /* JADX INFO: renamed from: d */
    private final float m30583d(float f10) {
        return this.f29078a + ((this.f29079b * f10) / this.f29082e);
    }

    /* JADX INFO: renamed from: c */
    private final void m30582c(Canvas canvas, RectF rectF) {
        float cutCarPointLeftPosition = getCutCarPointLeftPosition();
        float f10 = this.f29078a;
        float fM30580c = m30580c(cutCarPointLeftPosition);
        Paint paint = this.f29093p;
        paint.getClass();
        canvas.drawArc(rectF, f10, fM30580c, false, paint);
    }

    /* JADX INFO: renamed from: c */
    private final float m30580c(float f10) {
        return (this.f29079b * f10) / this.f29082e;
    }
}
