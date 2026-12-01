package com.baidu.navisdk.p159ui.roadcondition.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.navisdk.C4823k;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.model.datastruct.C4875c;
import com.baidu.navisdk.model.datastruct.C4912r;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BNRoadConditionView extends View {

    /* JADX INFO: renamed from: a */
    private float f31755a;

    /* JADX INFO: renamed from: b */
    private float f31756b;

    /* JADX INFO: renamed from: c */
    private float f31757c;

    /* JADX INFO: renamed from: d */
    private float f31758d;

    /* JADX INFO: renamed from: e */
    private float f31759e;

    /* JADX INFO: renamed from: f */
    private double f31760f;

    /* JADX INFO: renamed from: g */
    private int f31761g;

    /* JADX INFO: renamed from: h */
    private List<C4912r> f31762h;

    /* JADX INFO: renamed from: i */
    private int f31763i;

    /* JADX INFO: renamed from: j */
    private Paint f31764j;

    /* JADX INFO: renamed from: k */
    private Paint[] f31765k;

    /* JADX INFO: renamed from: l */
    private Paint f31766l;

    /* JADX INFO: renamed from: m */
    private Bitmap f31767m;

    /* JADX INFO: renamed from: n */
    private Canvas f31768n;

    /* JADX INFO: renamed from: o */
    private int f31769o;

    /* JADX INFO: renamed from: p */
    private int f31770p;

    /* JADX INFO: renamed from: q */
    private int f31771q;

    /* JADX INFO: renamed from: r */
    private int f31772r;

    /* JADX INFO: renamed from: s */
    private NinePatchDrawable f31773s;

    /* JADX INFO: renamed from: t */
    private Bitmap f31774t;

    /* JADX INFO: renamed from: u */
    private final Rect f31775u;

    /* JADX INFO: renamed from: v */
    private final RectF f31776v;

    /* JADX INFO: renamed from: w */
    private final RectF f31777w;

    /* JADX INFO: renamed from: x */
    private final Xfermode f31778x;

    /* JADX INFO: renamed from: y */
    private int f31779y;

    /* JADX INFO: renamed from: z */
    private float f31780z;

    public BNRoadConditionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f31755a = 16.0f;
        this.f31756b = 13.34f;
        this.f31757c = 54.6f;
        this.f31758d = LlmConfig.TEMPERATURE_MIN;
        this.f31759e = 6.0f;
        this.f31760f = 0.0d;
        this.f31761g = 0;
        this.f31762h = new ArrayList();
        this.f31763i = 0;
        this.f31764j = null;
        this.f31765k = new Paint[5];
        this.f31766l = null;
        this.f31767m = null;
        this.f31768n = null;
        this.f31769o = 0;
        this.f31770p = 0;
        this.f31771q = 0;
        this.f31772r = 0;
        this.f31773s = null;
        this.f31774t = null;
        this.f31775u = new Rect();
        this.f31776v = new RectF();
        this.f31777w = new RectF();
        this.f31778x = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.f31779y = 0;
        this.f31780z = LlmConfig.TEMPERATURE_MIN;
        m33786f();
        m33784a(context);
        this.f31773s = (NinePatchDrawable) getBackground();
        this.f31774t = C7080b.m37780a(C4662R.drawable.nsdk_drawable_roadcondition_carpoint);
        setBackgroundDrawable(null);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionView", "graphics.Bitmap 初始化 -> viewHash= " + hashCode() + ",BitmapHash = " + this.f31774t.hashCode());
        }
    }

    /* JADX INFO: renamed from: e */
    private float m33785e() {
        int i10 = this.f31779y;
        int i11 = this.f31771q;
        if (i10 == 1) {
            return i11 - this.f31757c;
        }
        float f10 = i11 - this.f31757c;
        float f11 = this.f31756b;
        return (float) ((((double) (f10 - f11)) * (1.0d - this.f31760f)) + ((double) f11));
    }

    /* JADX INFO: renamed from: f */
    private void m33786f() {
        Paint paint = new Paint();
        this.f31764j = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f31766l = paint2;
        paint2.setColor(-3158065);
        this.f31765k[0] = new Paint();
        this.f31765k[0].setColor(C4912r.m22418b(0));
        this.f31765k[1] = new Paint();
        this.f31765k[1].setColor(C4912r.m22418b(1));
        this.f31765k[2] = new Paint();
        this.f31765k[2].setColor(C4912r.m22418b(2));
        this.f31765k[3] = new Paint();
        this.f31765k[3].setColor(C4912r.m22418b(3));
        this.f31765k[4] = new Paint();
        this.f31765k[4].setColor(C4912r.m22418b(4));
    }

    /* JADX INFO: renamed from: g */
    private boolean m33787g() {
        List<C4912r> list = this.f31762h;
        return list != null && list.size() > 0;
    }

    /* JADX INFO: renamed from: a */
    public void m33791a(List<C4912r> list) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("updateRoadConditionData-> data= ");
            if (list != null) {
                for (C4912r c4912r : list) {
                    sb2.append("\n\t----");
                    sb2.append(c4912r.toString());
                }
                LogUtil.m37974e("BNRoadConditionView", sb2.toString());
            }
        }
        if (list == null || list.size() == 0) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRoadConditionView", "updateRoadConditionData-> null == data || data.size() == 0");
                return;
            }
            return;
        }
        List<C4912r> list2 = this.f31762h;
        if (list2 != null) {
            list2.clear();
            this.f31762h.addAll(list);
            m33789a();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m33792b() {
        m33794c();
        this.f31762h.clear();
        if (getParent() != null) {
            ((ViewGroup) getParent()).removeView(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m33794c() {
        Bitmap bitmap = this.f31767m;
        if (bitmap != null) {
            if (C4823k.f22765a && Build.VERSION.SDK_INT < 28) {
                bitmap.recycle();
            }
            this.f31767m = null;
        }
        if (this.f31773s != null) {
            this.f31773s = null;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("graphics.Bitmap recycle -> viewHash= ");
            sb2.append(hashCode());
            sb2.append(",BitmapHash = ");
            Bitmap bitmap2 = this.f31774t;
            sb2.append(bitmap2 == null ? "null" : Integer.valueOf(bitmap2.hashCode()));
            enumC7268i.m38122e("BNRoadConditionView", sb2.toString());
        }
        Bitmap bitmap3 = this.f31774t;
        if (bitmap3 != null) {
            if (C4823k.f22765a && Build.VERSION.SDK_INT < 28) {
                bitmap3.recycle();
            }
            this.f31774t = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m33796d() {
        if (this.f31762h != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNRoadConditionView", "resetRoadConditionData-> ");
            }
            this.f31762h.clear();
        }
    }

    public int getCarCurrentAddDist() {
        return this.f31761g;
    }

    public int getShowJamIconHeight() {
        int i10 = this.f31779y;
        int i11 = this.f31771q;
        if (i10 == 1) {
            return (int) (i11 - this.f31757c);
        }
        float f10 = i11 - this.f31757c;
        float f11 = this.f31756b;
        return (int) ((((double) (f10 - f11)) * (1.0d - this.f31760f)) + ((double) f11));
    }

    public int getType() {
        return this.f31779y;
    }

    public int getViewHeight() {
        return this.f31771q;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        float f10;
        float f11;
        float f12;
        super.onDraw(canvas);
        int i11 = this.f31772r;
        if (i11 <= 0 || (i10 = this.f31771q) <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNRoadConditionView", "onDraw-> width= " + this.f31772r + ", height= " + this.f31771q);
                return;
            }
            return;
        }
        Bitmap bitmap = this.f31767m;
        if (bitmap == null || this.f31768n == null || i11 != this.f31769o || i10 != this.f31770p) {
            if (C4823k.f22765a && bitmap != null && !bitmap.isRecycled()) {
                this.f31767m.recycle();
            }
            this.f31767m = null;
            int i12 = this.f31772r;
            this.f31769o = i12;
            int i13 = this.f31771q;
            this.f31770p = i13;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_4444);
            this.f31767m = bitmapCreateBitmap;
            bitmapCreateBitmap.eraseColor(0);
            this.f31768n = new Canvas(this.f31767m);
        }
        if (this.f31767m == null || this.f31768n == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNRoadConditionView", "onDraw-> mCacheBitmap= " + this.f31767m + ", mCacheCanvas= " + this.f31768n);
                return;
            }
            return;
        }
        float f13 = this.f31771q - this.f31757c;
        int i14 = this.f31772r;
        float f14 = i14 - this.f31755a;
        Rect rect = this.f31775u;
        rect.right = i14;
        rect.bottom = (int) (this.f31756b + f13);
        this.f31773s.setBounds(rect);
        this.f31773s.draw(canvas);
        canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f31772r, this.f31771q, this.f31764j, 31);
        if (this.f31779y == 1) {
            f10 = f13;
        } else {
            float f15 = this.f31756b;
            f10 = (float) ((((double) (f13 - f15)) * (1.0d - this.f31760f)) + ((double) f15));
        }
        if (m33787g()) {
            float f16 = f13;
            int i15 = 0;
            for (int i16 = 0; i16 < this.f31762h.size(); i16++) {
                C4912r c4912r = this.f31762h.get(i16);
                int i17 = c4912r.f23441c;
                int i18 = this.f31761g;
                if (i17 <= i18) {
                    i15 = i17;
                } else {
                    float fM33783a = m33783a(c4912r.f23441c - Math.max(i18, i15), f13);
                    float fMin = Math.min(f10, f16);
                    f16 = fMin - fM33783a;
                    int size = this.f31762h.size();
                    Canvas canvas2 = this.f31768n;
                    if (size != 1) {
                        canvas2.drawRect(this.f31755a, f16, f14, fMin, this.f31765k[c4912r.f23440b]);
                    } else {
                        canvas2.drawRect(this.f31755a, this.f31756b, f14, fMin, this.f31765k[c4912r.f23440b]);
                    }
                    i15 = c4912r.f23441c;
                }
            }
            f11 = f13;
        } else {
            f11 = f13;
            this.f31768n.drawRect(this.f31755a, this.f31756b, f14, f11, this.f31765k[0]);
        }
        EnumC7268i enumC7268i3 = EnumC7268i.COMMON_UI;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("BNRoadConditionView", "onDraw-> mCurCarProgress=" + this.f31760f + ", curCarPointH=" + f10 + ", mType:" + this.f31779y + ",height: " + this.f31771q);
        }
        if (this.f31779y == 0) {
            f12 = f10;
            this.f31768n.drawRect(this.f31755a, f12, f14, f11, this.f31766l);
        } else {
            f12 = f10;
        }
        float f17 = f11;
        try {
            RectF rectF = this.f31776v;
            float f18 = this.f31755a;
            rectF.left = f18;
            rectF.top = this.f31756b;
            rectF.right = f14;
            rectF.bottom = f17;
            int i19 = this.f31772r;
            canvas.drawRoundRect(rectF, (i19 - (f18 * 2.0f)) / 2.0f, (i19 - (f18 * 2.0f)) / 2.0f, this.f31764j);
            this.f31764j.setXfermode(this.f31778x);
            canvas.drawBitmap(this.f31767m, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f31764j);
            this.f31764j.setXfermode(null);
            canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f31772r, this.f31771q, this.f31764j, 31);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("BNRoadConditionView_onDraw", e10);
            }
        }
        try {
            RectF rectF2 = this.f31777w;
            float f19 = this.f31758d;
            rectF2.left = f19;
            float f20 = this.f31759e;
            rectF2.top = f12 - f20;
            rectF2.right = this.f31772r - f19;
            rectF2.bottom = (this.f31757c + f12) - f20;
            canvas.drawBitmap(this.f31774t, (Rect) null, rectF2, this.f31764j);
            canvas.restore();
        } catch (Exception e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("BNRoadConditionView_onDraw", e11);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        long measuredHeight = getMeasuredHeight();
        long measuredWidth = getMeasuredWidth();
        long j10 = measuredHeight * measuredWidth * 16;
        if (measuredHeight <= 10000 && measuredWidth <= 10000 && j10 <= 2147483647L) {
            int i12 = (int) measuredWidth;
            this.f31772r = i12;
            this.f31771q = (int) measuredHeight;
            this.f31758d = (int) ((i12 - this.f31757c) / 2.0f);
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionView", "---> BNRoadConditionView: cacheBitmapSize is " + j10 + ", cacheBitmapSize exceeds 32 bits ");
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m33793b(int i10) {
        return (this.f31780z - this.f31759e) + ((float) i10) <= ((float) this.f31771q);
    }

    /* JADX INFO: renamed from: a */
    private float m33783a(int i10, float f10) {
        int i11 = this.f31763i;
        return i11 <= 0 ? LlmConfig.TEMPERATURE_MIN : ((f10 - this.f31756b) * i10) / i11;
    }

    /* JADX INFO: renamed from: a */
    public void m33790a(double d10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNRoadConditionView", "updateCarProgress-> carProgress=" + d10 + ",mType: " + this.f31779y);
        }
        this.f31760f = d10;
        m33789a();
        C4678c.m21147p().m21161k().mo19974a(new C4875c(this.f31760f, this.f31763i, this.f31761g, this.f31762h));
    }

    /* JADX INFO: renamed from: a */
    private void m33784a(Context context) {
        this.f31755a = context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_8dp);
        this.f31757c = context.getResources().getDimensionPixelOffset(C4662R.dimen.bn_rg_road_condition_car_size);
        this.f31756b = context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_7dp);
        this.f31759e = context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp);
        Rect rect = this.f31775u;
        rect.left = 0;
        rect.top = 0;
    }

    /* JADX INFO: renamed from: c */
    public void m33795c(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionView", "updateType: " + this.f31779y + ", newType:" + i10);
        }
        this.f31779y = i10;
        m33789a();
    }

    /* JADX INFO: renamed from: a */
    public void m33789a() {
        List<C4912r> list = this.f31762h;
        if (list != null && !list.isEmpty()) {
            List<C4912r> list2 = this.f31762h;
            int i10 = list2.get(list2.size() - 1).f23441c;
            this.f31763i = i10;
            int iRound = (int) Math.round(((double) i10) * this.f31760f);
            this.f31761g = iRound;
            if (this.f31779y == 1) {
                this.f31763i -= iRound;
            }
        }
        this.f31780z = m33785e();
    }

    /* JADX INFO: renamed from: a */
    public int m33788a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNRoadConditionView", "calcJamIconBottom showAddDist: " + i10 + ",mCurCarAddDist: " + this.f31761g);
        }
        if (this.f31779y == 1) {
            i10 -= this.f31761g;
        }
        return (int) (m33783a(i10, this.f31771q - this.f31757c) + this.f31757c);
    }

    public BNRoadConditionView(Context context) {
        super(context);
        this.f31755a = 16.0f;
        this.f31756b = 13.34f;
        this.f31757c = 54.6f;
        this.f31758d = LlmConfig.TEMPERATURE_MIN;
        this.f31759e = 6.0f;
        this.f31760f = 0.0d;
        this.f31761g = 0;
        this.f31762h = new ArrayList();
        this.f31763i = 0;
        this.f31764j = null;
        this.f31765k = new Paint[5];
        this.f31766l = null;
        this.f31767m = null;
        this.f31768n = null;
        this.f31769o = 0;
        this.f31770p = 0;
        this.f31771q = 0;
        this.f31772r = 0;
        this.f31773s = null;
        this.f31774t = null;
        this.f31775u = new Rect();
        this.f31776v = new RectF();
        this.f31777w = new RectF();
        this.f31778x = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        this.f31779y = 0;
        this.f31780z = LlmConfig.TEMPERATURE_MIN;
        m33786f();
        m33784a(context);
        this.f31773s = (NinePatchDrawable) getBackground();
        this.f31774t = C7080b.m37780a(C4662R.drawable.nsdk_drawable_roadcondition_carpoint);
        setBackgroundDrawable(null);
    }
}
