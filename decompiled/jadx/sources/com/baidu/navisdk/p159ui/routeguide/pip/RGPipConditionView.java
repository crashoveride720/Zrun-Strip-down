package com.baidu.navisdk.p159ui.routeguide.pip;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class RGPipConditionView extends View {

    /* JADX INFO: renamed from: a */
    private int f34141a;

    /* JADX INFO: renamed from: b */
    private int f34142b;

    /* JADX INFO: renamed from: c */
    private float f34143c;

    /* JADX INFO: renamed from: d */
    private float f34144d;

    /* JADX INFO: renamed from: e */
    private final RectF f34145e;

    /* JADX INFO: renamed from: f */
    private double f34146f;

    /* JADX INFO: renamed from: g */
    private int f34147g;

    /* JADX INFO: renamed from: h */
    private int f34148h;

    /* JADX INFO: renamed from: i */
    private List<C4912r> f34149i;

    /* JADX INFO: renamed from: j */
    private Paint f34150j;

    /* JADX INFO: renamed from: k */
    private Paint[] f34151k;

    /* JADX INFO: renamed from: l */
    private Paint f34152l;

    /* JADX INFO: renamed from: m */
    private Bitmap f34153m;

    public RGPipConditionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34141a = 0;
        this.f34142b = 0;
        this.f34143c = ScreenUtil.getInstance().dip2px(14);
        this.f34144d = ScreenUtil.getInstance().dip2px(3);
        this.f34145e = new RectF();
        this.f34146f = 0.0d;
        this.f34147g = 0;
        this.f34148h = 0;
        this.f34149i = new ArrayList();
        this.f34150j = null;
        this.f34151k = new Paint[5];
        this.f34152l = null;
        this.f34153m = null;
        m37363b();
        this.f34153m = C7080b.m37780a(C4662R.drawable.bnav_pip_car_icon_condition);
        setBackgroundDrawable(null);
    }

    /* JADX INFO: renamed from: b */
    private void m37363b() {
        Paint paint = new Paint();
        this.f34150j = paint;
        paint.setAntiAlias(true);
        this.f34150j.setStrokeWidth(this.f34144d);
        Paint paint2 = new Paint();
        this.f34152l = paint2;
        paint2.setColor(-3158065);
        this.f34152l.setStrokeWidth(this.f34144d);
        this.f34151k[0] = new Paint();
        this.f34151k[0].setColor(C4912r.m22418b(0));
        this.f34151k[0].setStrokeWidth(this.f34144d);
        this.f34151k[1] = new Paint();
        this.f34151k[1].setColor(C4912r.m22418b(1));
        this.f34151k[1].setStrokeWidth(this.f34144d);
        this.f34151k[2] = new Paint();
        this.f34151k[2].setColor(C4912r.m22418b(2));
        this.f34151k[2].setStrokeWidth(this.f34144d);
        this.f34151k[3] = new Paint();
        this.f34151k[3].setColor(C4912r.m22418b(3));
        this.f34151k[3].setStrokeWidth(this.f34144d);
        this.f34151k[4] = new Paint();
        this.f34151k[4].setColor(C4912r.m22418b(4));
        this.f34151k[4].setStrokeWidth(this.f34144d);
    }

    /* JADX INFO: renamed from: c */
    private boolean m37364c() {
        List<C4912r> list = this.f34149i;
        return list != null && list.size() > 0;
    }

    /* JADX INFO: renamed from: a */
    public void m37366a(List<C4912r> list) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("updateRoadConditionData-> data= ");
            if (list != null) {
                for (C4912r c4912r : list) {
                    sb2.append("\n\t----");
                    sb2.append(c4912r.toString());
                }
                LogUtil.m37974e("RGPipConditionView", sb2.toString());
            }
        }
        if (list == null || list.size() == 0) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGPipConditionView", "updateRoadConditionData-> null == data || data.size() == 0");
                return;
            }
            return;
        }
        List<C4912r> list2 = this.f34149i;
        if (list2 != null) {
            list2.clear();
            this.f34149i.addAll(list);
            m37362a();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f10 = this.f34142b;
        float f11 = this.f34143c;
        float f12 = f10 - f11;
        float f13 = (float) (((double) f12) * this.f34146f);
        float f14 = f13 + f11;
        if (f14 > LlmConfig.TEMPERATURE_MIN) {
            f11 = f14;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGPipConditionView", "drawLineStar: " + f11);
        }
        if (!m37364c() || BNRoutePlaner.getInstance().m20332B()) {
            float f15 = this.f34143c;
            float f16 = this.f34141a / 2.0f;
            canvas.drawLine(f15, f16, this.f34142b, f16, this.f34151k[0]);
        } else {
            int i10 = 0;
            for (int i11 = 0; i11 < this.f34149i.size(); i11++) {
                C4912r c4912r = this.f34149i.get(i11);
                int i12 = c4912r.f23441c;
                int i13 = this.f34148h;
                if (i12 <= i13) {
                    i10 = i12;
                } else {
                    float fM37361a = m37361a(c4912r.f23441c - Math.max(i13, i10), f12);
                    float fMax = Math.max(f13, f11);
                    float f17 = fMax + fM37361a;
                    float f18 = this.f34141a / 2.0f;
                    canvas.drawLine(fMax, f18, f17, f18, this.f34151k[c4912r.f23440b]);
                    i10 = c4912r.f23441c;
                    f11 = f17;
                }
            }
        }
        float f19 = this.f34141a / 2.0f;
        canvas.drawLine(LlmConfig.TEMPERATURE_MIN, f19, f13, f19, this.f34152l);
        try {
            RectF rectF = this.f34145e;
            rectF.left = f13;
            rectF.top = LlmConfig.TEMPERATURE_MIN;
            float f20 = this.f34143c;
            rectF.right = f13 + f20;
            rectF.bottom = f20;
            canvas.drawBitmap(this.f34153m, (Rect) null, rectF, this.f34150j);
            canvas.save();
            canvas.restore();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("RGPipConditionView_onDraw", e10);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f34141a = getMeasuredHeight();
        this.f34142b = getMeasuredWidth();
    }

    public void setCarPointSize(float f10) {
        this.f34143c = f10;
    }

    public void setLineWidth(float f10) {
        this.f34144d = f10;
    }

    public RGPipConditionView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void m37365a(double d10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RGPipConditionView", "updateCarProgress-> carProgress=" + d10);
        }
        this.f34146f = d10;
        m37362a();
    }

    /* JADX INFO: renamed from: a */
    private void m37362a() {
        List<C4912r> list = this.f34149i;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<C4912r> list2 = this.f34149i;
        int i10 = list2.get(list2.size() - 1).f23441c;
        this.f34147g = i10;
        this.f34148h = (int) Math.round(((double) i10) * this.f34146f);
    }

    /* JADX INFO: renamed from: a */
    private float m37361a(int i10, float f10) {
        int i11 = this.f34147g;
        return i11 <= 0 ? LlmConfig.TEMPERATURE_MIN : (f10 * i10) / i11;
    }
}
