package com.baidu.navisdk.p159ui.roadcondition.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.navisdk.C4823k;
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
import p562po.C17519b;

/* JADX INFO: loaded from: classes3.dex */
public final class BNHoriRoadConditionView extends View {

    /* JADX INFO: renamed from: A */
    private int f31728A;

    /* JADX INFO: renamed from: a */
    private float f31729a;

    /* JADX INFO: renamed from: b */
    private float f31730b;

    /* JADX INFO: renamed from: c */
    private float f31731c;

    /* JADX INFO: renamed from: d */
    private float f31732d;

    /* JADX INFO: renamed from: e */
    private double f31733e;

    /* JADX INFO: renamed from: f */
    private boolean f31734f;

    /* JADX INFO: renamed from: g */
    private int f31735g;

    /* JADX INFO: renamed from: h */
    private final List<C4912r> f31736h;

    /* JADX INFO: renamed from: i */
    private int f31737i;

    /* JADX INFO: renamed from: j */
    private Paint f31738j;

    /* JADX INFO: renamed from: k */
    private final Paint[] f31739k;

    /* JADX INFO: renamed from: l */
    private Paint f31740l;

    /* JADX INFO: renamed from: m */
    private Bitmap f31741m;

    /* JADX INFO: renamed from: n */
    private Canvas f31742n;

    /* JADX INFO: renamed from: o */
    private int f31743o;

    /* JADX INFO: renamed from: p */
    private int f31744p;

    /* JADX INFO: renamed from: q */
    private int f31745q;

    /* JADX INFO: renamed from: r */
    private int f31746r;

    /* JADX INFO: renamed from: s */
    private Drawable f31747s;

    /* JADX INFO: renamed from: t */
    private Bitmap f31748t;

    /* JADX INFO: renamed from: u */
    private final Rect f31749u;

    /* JADX INFO: renamed from: v */
    private final RectF f31750v;

    /* JADX INFO: renamed from: w */
    private final RectF f31751w;

    /* JADX INFO: renamed from: x */
    private final Xfermode f31752x;

    /* JADX INFO: renamed from: y */
    private int f31753y;

    /* JADX INFO: renamed from: z */
    private float f31754z;

    static {
        new C6717a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"Recycle", "CustomViewStyleable"})
    public BNHoriRoadConditionView(Context context, AttributeSet attributeSet) {
        int resourceId;
        super(context, attributeSet);
        context.getClass();
        this.f31729a = 10.0f;
        this.f31730b = 10.0f;
        this.f31731c = 20.0f;
        this.f31732d = 68.0f;
        this.f31736h = new ArrayList();
        this.f31739k = new Paint[5];
        this.f31749u = new Rect();
        this.f31750v = new RectF();
        this.f31751w = new RectF();
        this.f31752x = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNHorizontalRoadConditionLayout);
        typedArrayObtainStyledAttributes.getClass();
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_car_src) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_car_src, -1)) > 0) {
            this.f31748t = C7080b.m37780a(resourceId);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_bg_height)) {
            this.f31731c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_bg_height, 20);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_bg_margin_top)) {
            this.f31729a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_bg_margin_top, 10);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_car_height)) {
            typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_car_height, 40);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_car_width)) {
            this.f31732d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C4662R.styleable.BNHorizontalRoadConditionLayout_nsdk_bn_horizontal_car_width, 68);
        }
        typedArrayObtainStyledAttributes.recycle();
        m33772b();
        m33770a(context);
        this.f31747s = getBackground();
        setBackgroundDrawable(null);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("graphics.Bitmap 初始化 -> viewHash= ");
            sb2.append(hashCode());
            sb2.append(",BitmapHash = ");
            Bitmap bitmap = this.f31748t;
            sb2.append(bitmap != null ? bitmap.hashCode() : 0);
            enumC7268i.m38122e("BNJModelRoadConditionView", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m33772b() {
        Paint paint = new Paint();
        this.f31738j = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f31740l = paint2;
        paint2.setColor(C7080b.m37796b(C4662R.color.bnav_hori_road_condition_bg_color));
        this.f31739k[0] = new Paint();
        Paint paint3 = this.f31739k[0];
        paint3.getClass();
        paint3.setColor(C4912r.m22417a(0));
        this.f31739k[1] = new Paint();
        Paint paint4 = this.f31739k[1];
        paint4.getClass();
        paint4.setColor(C4912r.m22417a(1));
        this.f31739k[2] = new Paint();
        Paint paint5 = this.f31739k[2];
        paint5.getClass();
        paint5.setColor(C4912r.m22417a(2));
        this.f31739k[3] = new Paint();
        Paint paint6 = this.f31739k[3];
        paint6.getClass();
        paint6.setColor(C4912r.m22417a(3));
        this.f31739k[4] = new Paint();
        Paint paint7 = this.f31739k[4];
        paint7.getClass();
        paint7.setColor(C4912r.m22417a(4));
    }

    /* JADX INFO: renamed from: c */
    private final void m33774c(Canvas canvas) {
        float cutCarPointLeftPosition = getCutCarPointLeftPosition();
        try {
            RectF rectF = this.f31751w;
            rectF.left = cutCarPointLeftPosition;
            rectF.top = LlmConfig.TEMPERATURE_MIN;
            rectF.right = cutCarPointLeftPosition + this.f31732d;
            rectF.bottom = this.f31745q;
            Bitmap bitmap = this.f31748t;
            if (bitmap != null) {
                canvas.drawBitmap(bitmap, (Rect) null, rectF, this.f31738j);
            }
            canvas.restore();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("BNJModelRoadConditionView_onDraw", e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m33777d(Canvas canvas) {
        Drawable drawable = this.f31747s;
        drawable.getClass();
        drawable.setBounds(this.f31749u);
        Drawable drawable2 = this.f31747s;
        drawable2.getClass();
        drawable2.draw(canvas);
        canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f31746r, this.f31745q, this.f31738j);
    }

    /* JADX INFO: renamed from: e */
    private final void m33778e(Canvas canvas) {
        float cutCarPointLeftPosition = getCutCarPointLeftPosition();
        Canvas canvas2 = this.f31742n;
        canvas2.getClass();
        float f10 = this.f31729a;
        float f11 = cutCarPointLeftPosition + (this.f31732d / 2);
        float f12 = this.f31730b;
        Paint paint = this.f31740l;
        paint.getClass();
        canvas2.drawRoundRect(LlmConfig.TEMPERATURE_MIN, f10, f11, f12, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, paint);
    }

    /* JADX INFO: renamed from: f */
    private final void m33779f(Canvas canvas) {
        getCutCarPointLeftPosition();
        float cutCarPointRightPosition = getCutCarPointRightPosition();
        int size = this.f31736h.size();
        float f10 = LlmConfig.TEMPERATURE_MIN;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C4912r c4912r = this.f31736h.get(i11);
            int i12 = c4912r.f23441c;
            int i13 = this.f31735g;
            if (i12 <= i13) {
                i10 = i12;
            } else {
                float fM33768a = m33768a(c4912r.f23441c - Math.max(i13, i10), this.f31746r - cutCarPointRightPosition);
                float fMax = Math.max(cutCarPointRightPosition, f10);
                f10 = fMax + fM33768a;
                int size2 = this.f31736h.size();
                Canvas canvas2 = this.f31742n;
                if (size2 != 1) {
                    canvas2.getClass();
                    float f11 = this.f31729a;
                    float f12 = this.f31731c + f11;
                    Paint paint = this.f31739k[c4912r.f23440b];
                    paint.getClass();
                    canvas2.drawRect(fMax, f11, f10, f12, paint);
                } else {
                    canvas2.getClass();
                    float f13 = this.f31729a;
                    float f14 = this.f31746r;
                    float f15 = this.f31731c + f13;
                    Paint paint2 = this.f31739k[c4912r.f23440b];
                    paint2.getClass();
                    canvas2.drawRect(fMax, f13, f14, f15, paint2);
                }
                i10 = c4912r.f23441c;
            }
        }
    }

    private final float getCutCarPointLeftPosition() {
        float f10 = this.f31734f ? 7.0f : 15.0f;
        int i10 = this.f31746r;
        double d10 = ((double) i10) * this.f31733e;
        float f11 = this.f31732d;
        float f12 = (float) (d10 - ((double) (f11 / 2)));
        float f13 = (i10 - f11) + f10;
        if (f12 < LlmConfig.TEMPERATURE_MIN) {
            return -f10;
        }
        return f12 > f13 ? f13 : f12;
    }

    private final float getCutCarPointRightPosition() {
        int i10 = this.f31746r;
        float f10 = (float) (((double) i10) * this.f31733e);
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f11 = i10;
        return f10 > f11 ? f11 : f10;
    }

    public static /* synthetic */ void getType$annotations() {
    }

    /* JADX INFO: renamed from: a */
    public final void m33782a(List<? extends C4912r> list) {
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("updateRoadConditionData-> data= ");
            if (list != null) {
                for (C4912r c4912r : list) {
                    sb2.append("\n\t----");
                    sb2.append(c4912r.toString());
                }
                LogUtil.m37974e("BNJModelRoadConditionView", sb2.toString());
            }
        }
        if (list == null || list.isEmpty()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNJModelRoadConditionView", "updateRoadConditionData-> null == data || data.size() == 0");
            }
            m33776d();
        } else {
            this.f31736h.clear();
            this.f31736h.addAll(list);
            m33769a();
        }
    }

    public final int getCarCurrentAddDist() {
        return this.f31735g;
    }

    public final int getType() {
        return this.f31728A;
    }

    public final int getViewHeight() {
        return this.f31745q;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        canvas.getClass();
        super.onDraw(canvas);
        int i11 = this.f31746r;
        if (i11 <= 0 || (i10 = this.f31745q) <= 0) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNJModelRoadConditionView", "onDraw-> width= " + this.f31746r + ", height= " + this.f31745q);
                return;
            }
            return;
        }
        Bitmap bitmap = this.f31741m;
        if (bitmap == null || this.f31742n == null || i11 != this.f31743o || i10 != this.f31744p) {
            if (C4823k.f22765a && bitmap != null && !bitmap.isRecycled()) {
                Bitmap bitmap2 = this.f31741m;
                bitmap2.getClass();
                bitmap2.recycle();
            }
            this.f31741m = null;
            int i12 = this.f31746r;
            this.f31743o = i12;
            int i13 = this.f31745q;
            this.f31744p = i13;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i12, i13, Bitmap.Config.ARGB_8888);
            this.f31741m = bitmapCreateBitmap;
            bitmapCreateBitmap.getClass();
            bitmapCreateBitmap.eraseColor(0);
            Bitmap bitmap3 = this.f31741m;
            bitmap3.getClass();
            this.f31742n = new Canvas(bitmap3);
        }
        if (this.f31741m == null || this.f31742n == null) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("BNJModelRoadConditionView", "onDraw-> mCacheBitmap= " + this.f31741m + ", mCacheCanvas= " + this.f31742n);
                return;
            }
            return;
        }
        Rect rect = this.f31749u;
        rect.left = 0;
        rect.top = (int) this.f31729a;
        rect.right = this.f31746r;
        rect.bottom = (int) this.f31730b;
        m33777d(canvas);
        if (m33775c()) {
            m33779f(canvas);
        } else {
            m33771a(canvas);
        }
        EnumC7268i enumC7268i3 = EnumC7268i.COMMON_UI;
        if (enumC7268i3.m38120d()) {
            enumC7268i3.m38122e("BNJModelRoadConditionView", "onDraw-> mCurCarProgress=" + this.f31733e + ", mType:" + this.f31728A + ", height: " + this.f31745q + ", width: " + this.f31746r + ", orientation:" + this.f31753y);
        }
        m33778e(canvas);
        m33773b(canvas);
        m33774c(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        long measuredHeight = getMeasuredHeight();
        long measuredWidth = getMeasuredWidth();
        long j10 = measuredHeight * measuredWidth * ((long) 16);
        if (measuredHeight <= 10000 && measuredWidth <= 10000 && j10 <= 2147483647L) {
            this.f31746r = (int) measuredWidth;
            this.f31745q = (int) measuredHeight;
            this.f31730b = this.f31731c + this.f31729a;
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJModelRoadConditionView", "---> BNRoadConditionView: cacheBitmapSize is " + j10 + ", cacheBitmapSize exceeds 32 bits ");
        }
    }

    public final void setICar(boolean z10) {
        this.f31734f = z10;
    }

    public final void setOrientation(int i10) {
        this.f31753y = i10;
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.roadcondition.view.BNHoriRoadConditionView$a */
    public static final class C6717a {
        public /* synthetic */ C6717a(C15509j c15509j) {
            this();
        }

        private C6717a() {
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m33776d() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNJModelRoadConditionView", "resetRoadConditionData-> ");
        }
        this.f31736h.clear();
    }

    /* JADX INFO: renamed from: c */
    private final boolean m33775c() {
        return this.f31736h.size() > 0;
    }

    /* JADX INFO: renamed from: a */
    private final void m33769a() {
        if (this.f31736h.isEmpty()) {
            return;
        }
        List<C4912r> list = this.f31736h;
        int i10 = list.get(list.size() - 1).f23441c;
        this.f31737i = i10;
        int iM85532c = (int) C17519b.m85532c(((double) i10) * this.f31733e);
        this.f31735g = iM85532c;
        this.f31737i -= iM85532c;
    }

    /* JADX INFO: renamed from: a */
    private final void m33771a(Canvas canvas) {
        Canvas canvas2 = this.f31742n;
        canvas2.getClass();
        float f10 = this.f31729a;
        float f11 = this.f31746r;
        float f12 = this.f31730b;
        Paint paint = this.f31739k[0];
        paint.getClass();
        canvas2.drawRect(LlmConfig.TEMPERATURE_MIN, f10, f11, f12, paint);
    }

    /* JADX INFO: renamed from: a */
    private final float m33768a(int i10, float f10) {
        int i11 = this.f31737i;
        return i11 <= 0 ? LlmConfig.TEMPERATURE_MIN : (f10 * i10) / i11;
    }

    /* JADX INFO: renamed from: a */
    public final void m33780a(double d10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("BNJModelRoadConditionView", "updateCarProgress-> carProgress=" + d10 + ",mType: " + this.f31728A);
        }
        this.f31733e = d10;
        m33769a();
    }

    /* JADX INFO: renamed from: a */
    public final void m33781a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNJModelRoadConditionView", "updateType: " + this.f31728A + ", newType:" + i10);
        }
        this.f31728A = i10;
        m33769a();
    }

    /* JADX INFO: renamed from: a */
    private final void m33770a(Context context) {
        context.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_3dp);
        Rect rect = this.f31749u;
        rect.left = 0;
        rect.right = this.f31746r;
        float f10 = this.f31729a;
        rect.top = (int) f10;
        rect.bottom = (int) (this.f31731c + f10);
    }

    /* JADX INFO: renamed from: b */
    private final void m33773b(Canvas canvas) {
        try {
            RectF rectF = this.f31750v;
            rectF.left = LlmConfig.TEMPERATURE_MIN;
            rectF.top = this.f31729a;
            rectF.right = this.f31746r;
            rectF.bottom = this.f31745q;
            if (this.f31753y == 2) {
                this.f31754z = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_7dp);
            } else {
                this.f31754z = LlmConfig.TEMPERATURE_MIN;
            }
            RectF rectF2 = this.f31750v;
            float f10 = this.f31754z;
            Paint paint = this.f31738j;
            paint.getClass();
            canvas.drawRoundRect(rectF2, f10, f10, paint);
            Paint paint2 = this.f31738j;
            paint2.getClass();
            paint2.setXfermode(this.f31752x);
            Bitmap bitmap = this.f31741m;
            bitmap.getClass();
            canvas.drawBitmap(bitmap, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f31738j);
            Paint paint3 = this.f31738j;
            paint3.getClass();
            paint3.setXfermode(null);
            canvas.saveLayer(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f31746r, this.f31745q, this.f31738j);
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("BNJModelRoadConditionView_onDraw", e10);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BNHoriRoadConditionView(Context context) {
        this(context, null);
        context.getClass();
    }
}
