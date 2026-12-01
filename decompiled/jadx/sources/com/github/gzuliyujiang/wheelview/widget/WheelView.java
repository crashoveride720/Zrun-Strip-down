package com.github.gzuliyujiang.wheelview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Camera;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.Scroller;
import com.baidu.p057b.C3582i;
import com.github.gzuliyujiang.wheelview.R$attr;
import com.github.gzuliyujiang.wheelview.R$style;
import com.github.gzuliyujiang.wheelview.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p329fb.InterfaceC13635a;
import p329fb.InterfaceC13636b;
import p329fb.InterfaceC13637c;
import p643tp.C18913a;

/* JADX INFO: loaded from: classes3.dex */
public class WheelView extends View implements Runnable {

    /* JADX INFO: renamed from: A */
    public int f41591A;

    /* JADX INFO: renamed from: B */
    public final Handler f41592B;

    /* JADX INFO: renamed from: C */
    public final Paint f41593C;

    /* JADX INFO: renamed from: D */
    public final Scroller f41594D;

    /* JADX INFO: renamed from: E */
    public VelocityTracker f41595E;

    /* JADX INFO: renamed from: F */
    public InterfaceC13635a f41596F;

    /* JADX INFO: renamed from: G */
    public final Rect f41597G;

    /* JADX INFO: renamed from: H */
    public final Rect f41598H;

    /* JADX INFO: renamed from: I */
    public final Rect f41599I;

    /* JADX INFO: renamed from: J */
    public final Rect f41600J;

    /* JADX INFO: renamed from: K */
    public final Camera f41601K;

    /* JADX INFO: renamed from: L */
    public final Matrix f41602L;

    /* JADX INFO: renamed from: M */
    public final Matrix f41603M;

    /* JADX INFO: renamed from: N */
    public int f41604N;

    /* JADX INFO: renamed from: O */
    public int f41605O;

    /* JADX INFO: renamed from: P */
    public int f41606P;

    /* JADX INFO: renamed from: Q */
    public int f41607Q;

    /* JADX INFO: renamed from: R */
    public int f41608R;

    /* JADX INFO: renamed from: S */
    public int f41609S;

    /* JADX INFO: renamed from: T */
    public int f41610T;

    /* JADX INFO: renamed from: U */
    public int f41611U;

    /* JADX INFO: renamed from: V */
    public int f41612V;

    /* JADX INFO: renamed from: W */
    public int f41613W;

    /* JADX INFO: renamed from: a */
    public List<?> f41614a;

    /* JADX INFO: renamed from: a0 */
    public int f41615a0;

    /* JADX INFO: renamed from: b */
    public InterfaceC13637c f41616b;

    /* JADX INFO: renamed from: b0 */
    public int f41617b0;

    /* JADX INFO: renamed from: c */
    public Object f41618c;

    /* JADX INFO: renamed from: c0 */
    public int f41619c0;

    /* JADX INFO: renamed from: d */
    public int f41620d;

    /* JADX INFO: renamed from: d0 */
    public int f41621d0;

    /* JADX INFO: renamed from: e */
    public int f41622e;

    /* JADX INFO: renamed from: e0 */
    public int f41623e0;

    /* JADX INFO: renamed from: f */
    public int f41624f;

    /* JADX INFO: renamed from: f0 */
    public int f41625f0;

    /* JADX INFO: renamed from: g */
    public String f41626g;

    /* JADX INFO: renamed from: g0 */
    public int f41627g0;

    /* JADX INFO: renamed from: h */
    public int f41628h;

    /* JADX INFO: renamed from: h0 */
    public final int f41629h0;

    /* JADX INFO: renamed from: i */
    public int f41630i;

    /* JADX INFO: renamed from: i0 */
    public final int f41631i0;

    /* JADX INFO: renamed from: j */
    public float f41632j;

    /* JADX INFO: renamed from: j0 */
    public final int f41633j0;

    /* JADX INFO: renamed from: k */
    public float f41634k;

    /* JADX INFO: renamed from: k0 */
    public boolean f41635k0;

    /* JADX INFO: renamed from: l */
    public boolean f41636l;

    /* JADX INFO: renamed from: l0 */
    public boolean f41637l0;

    /* JADX INFO: renamed from: m */
    public float f41638m;

    /* JADX INFO: renamed from: n */
    public int f41639n;

    /* JADX INFO: renamed from: o */
    public int f41640o;

    /* JADX INFO: renamed from: p */
    public int f41641p;

    /* JADX INFO: renamed from: q */
    public float f41642q;

    /* JADX INFO: renamed from: r */
    public int f41643r;

    /* JADX INFO: renamed from: s */
    public int f41644s;

    /* JADX INFO: renamed from: t */
    public boolean f41645t;

    /* JADX INFO: renamed from: u */
    public boolean f41646u;

    /* JADX INFO: renamed from: v */
    public boolean f41647v;

    /* JADX INFO: renamed from: w */
    public boolean f41648w;

    /* JADX INFO: renamed from: x */
    public boolean f41649x;

    /* JADX INFO: renamed from: y */
    public boolean f41650y;

    /* JADX INFO: renamed from: z */
    public int f41651z;

    public WheelView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41614a = new ArrayList();
        this.f41651z = 90;
        this.f41592B = new Handler();
        this.f41593C = new Paint(69);
        this.f41597G = new Rect();
        this.f41598H = new Rect();
        this.f41599I = new Rect();
        this.f41600J = new Rect();
        this.f41601K = new Camera();
        this.f41602L = new Matrix();
        this.f41603M = new Matrix();
        m44966A(context, attributeSet, i10, R$style.WheelDefault);
        m44967B();
        m44976K();
        this.f41594D = new Scroller(context);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f41629h0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f41631i0 = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f41633j0 = viewConfiguration.getScaledTouchSlop();
        if (isInEditMode()) {
            setData(mo44965v());
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m44966A(Context context, AttributeSet attributeSet, int i10, int i11) {
        float f10 = context.getResources().getDisplayMetrics().density;
        float f11 = context.getResources().getDisplayMetrics().scaledDensity;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.WheelView, i10, i11);
        this.f41620d = typedArrayObtainStyledAttributes.getInt(R$styleable.WheelView_wheel_visibleItemCount, 5);
        this.f41645t = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_wheel_sameWidthEnabled, false);
        this.f41626g = typedArrayObtainStyledAttributes.getString(R$styleable.WheelView_wheel_maxWidthText);
        this.f41628h = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_wheel_itemTextColor, -7829368);
        this.f41630i = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_wheel_itemTextColorSelected, -16777216);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_wheel_itemTextSize, f11 * 15.0f);
        this.f41632j = dimension;
        this.f41634k = typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_wheel_itemTextSizeSelected, dimension);
        this.f41636l = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_wheel_itemTextBoldSelected, false);
        this.f41644s = typedArrayObtainStyledAttributes.getInt(R$styleable.WheelView_wheel_itemTextAlign, 0);
        this.f41643r = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.WheelView_wheel_itemSpace, (int) (20.0f * f10));
        this.f41649x = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_wheel_cyclicEnabled, false);
        this.f41646u = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_wheel_indicatorEnabled, true);
        this.f41639n = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_wheel_indicatorColor, -3552823);
        float f12 = f10 * 1.0f;
        this.f41638m = typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_wheel_indicatorSize, f12);
        this.f41591A = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.WheelView_wheel_curvedIndicatorSpace, (int) f12);
        this.f41647v = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_wheel_curtainEnabled, false);
        this.f41640o = typedArrayObtainStyledAttributes.getColor(R$styleable.WheelView_wheel_curtainColor, -1);
        this.f41641p = typedArrayObtainStyledAttributes.getInt(R$styleable.WheelView_wheel_curtainCorner, 0);
        this.f41642q = typedArrayObtainStyledAttributes.getDimension(R$styleable.WheelView_wheel_curtainRadius, LlmConfig.TEMPERATURE_MIN);
        this.f41648w = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_wheel_atmosphericEnabled, false);
        this.f41650y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.WheelView_wheel_curvedEnabled, false);
        this.f41651z = typedArrayObtainStyledAttributes.getInteger(R$styleable.WheelView_wheel_curvedMaxAngle, 90);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: B */
    public final void m44967B() {
        this.f41593C.setColor(this.f41628h);
        this.f41593C.setTextSize(this.f41632j);
        this.f41593C.setFakeBoldText(false);
        this.f41593C.setStyle(Paint.Style.FILL);
    }

    /* JADX INFO: renamed from: C */
    public final boolean m44968C(int i10, int i11) {
        return i10 >= 0 && i10 < i11;
    }

    /* JADX INFO: renamed from: D */
    public final int m44969D(int i10, int i11, int i12) {
        if (i10 == 1073741824) {
            return i11;
        }
        return i10 == Integer.MIN_VALUE ? Math.min(i12, i11) : i12;
    }

    /* JADX INFO: renamed from: E */
    public final void m44970E(int i10) {
        int iMax = Math.max(Math.min(i10, getItemCount() - 1), 0);
        this.f41623e0 = 0;
        this.f41618c = getItem(iMax);
        this.f41622e = iMax;
        this.f41624f = iMax;
        m44975J();
        m44985i();
        m44986j();
        m44980d();
        requestLayout();
        invalidate();
    }

    /* JADX INFO: renamed from: F */
    public final String m44971F(int i10) {
        int itemCount = getItemCount();
        if (!this.f41649x) {
            return m44968C(i10, itemCount) ? m44996t(i10) : "";
        }
        if (itemCount == 0) {
            return "";
        }
        int i11 = i10 % itemCount;
        if (i11 < 0) {
            i11 += itemCount;
        }
        return m44996t(i11);
    }

    /* JADX INFO: renamed from: G */
    public final void m44972G() {
        VelocityTracker velocityTracker = this.f41595E;
        if (velocityTracker == null) {
            this.f41595E = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
    }

    /* JADX INFO: renamed from: H */
    public void m44973H(List<?> list, int i10) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f41614a = list;
        m44970E(i10);
    }

    /* JADX INFO: renamed from: I */
    public final float m44974I(float f10) {
        return (float) Math.sin(Math.toRadians(f10));
    }

    /* JADX INFO: renamed from: J */
    public final void m44975J() {
        int i10 = this.f41644s;
        if (i10 == 1) {
            this.f41593C.setTextAlign(Paint.Align.LEFT);
            return;
        }
        Paint paint = this.f41593C;
        if (i10 != 2) {
            paint.setTextAlign(Paint.Align.CENTER);
        } else {
            paint.setTextAlign(Paint.Align.RIGHT);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m44976K() {
        int i10 = this.f41620d;
        if (i10 < 2) {
            C18913a.m91905a("Visible item count can not be less than 2");
            return;
        }
        if (i10 % 2 == 0) {
            this.f41620d = i10 + 1;
        }
        int i11 = this.f41620d + 2;
        this.f41605O = i11;
        this.f41606P = i11 / 2;
    }

    /* JADX INFO: renamed from: a */
    public final void m44977a() {
        VelocityTracker velocityTracker = this.f41595E;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f41595E = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final float m44978b(float f10, float f11, float f12) {
        return f10 < f11 ? f11 : Math.min(f10, f12);
    }

    /* JADX INFO: renamed from: c */
    public final void m44979c(int i10) {
        if (this.f41648w) {
            int i11 = this.f41621d0;
            this.f41593C.setAlpha(Math.max((int) ((((i11 - i10) * 1.0f) / i11) * 255.0f), 0));
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m44980d() {
        if (this.f41647v || this.f41630i != 0) {
            Rect rect = this.f41600J;
            Rect rect2 = this.f41597G;
            int i10 = rect2.left;
            int i11 = this.f41617b0;
            int i12 = this.f41610T;
            rect.set(i10, i11 - i12, rect2.right, i11 + i12);
        }
    }

    /* JADX INFO: renamed from: e */
    public final float m44981e(int i10, float f10) {
        int i11;
        int i12 = this.f41621d0;
        if (i10 > i12) {
            i11 = 1;
        } else {
            i11 = i10 < i12 ? -1 : 0;
        }
        float f11 = -(1.0f - f10);
        int i13 = this.f41651z;
        return m44978b(f11 * i13 * i11, -i13, i13);
    }

    /* JADX INFO: renamed from: f */
    public final int m44982f(float f10) {
        return (int) (((double) this.f41611U) - (Math.cos(Math.toRadians(f10)) * ((double) this.f41611U)));
    }

    /* JADX INFO: renamed from: g */
    public final int m44983g(int i10) {
        if (Math.abs(i10) <= this.f41610T) {
            return i10 * (-1);
        }
        int i11 = this.f41623e0;
        int i12 = this.f41609S;
        return i11 < 0 ? (-i12) - i10 : i12 - i10;
    }

    public <T> T getCurrentItem() {
        return (T) getItem(this.f41624f);
    }

    public int getCurrentPosition() {
        return this.f41624f;
    }

    public int getCurtainColor() {
        return this.f41640o;
    }

    public int getCurtainCorner() {
        return this.f41641p;
    }

    public float getCurtainRadius() {
        return this.f41642q;
    }

    public int getCurvedIndicatorSpace() {
        return this.f41591A;
    }

    public int getCurvedMaxAngle() {
        return this.f41651z;
    }

    public List<?> getData() {
        return this.f41614a;
    }

    public int getIndicatorColor() {
        return this.f41639n;
    }

    public float getIndicatorSize() {
        return this.f41638m;
    }

    public <T> T getItem(int i10) {
        int i11;
        int size = this.f41614a.size();
        if (size != 0 && (i11 = (i10 + size) % size) >= 0 && i11 <= size - 1) {
            return (T) this.f41614a.get(i11);
        }
        return null;
    }

    public int getItemCount() {
        return this.f41614a.size();
    }

    public int getItemSpace() {
        return this.f41643r;
    }

    public String getMaxWidthText() {
        return this.f41626g;
    }

    public int getPosition(Object obj) {
        if (obj == null) {
            return 0;
        }
        return this.f41614a.indexOf(obj);
    }

    public boolean getSelectedTextBold() {
        return this.f41636l;
    }

    public int getSelectedTextColor() {
        return this.f41630i;
    }

    public float getSelectedTextSize() {
        return this.f41634k;
    }

    public int getTextAlign() {
        return this.f41644s;
    }

    public int getTextColor() {
        return this.f41628h;
    }

    public float getTextSize() {
        return this.f41632j;
    }

    public Typeface getTypeface() {
        return this.f41593C.getTypeface();
    }

    public int getVisibleItemCount() {
        return this.f41620d;
    }

    /* JADX INFO: renamed from: h */
    public final void m44984h() {
        int i10 = this.f41644s;
        if (i10 == 1) {
            this.f41619c0 = this.f41597G.left;
        } else if (i10 != 2) {
            this.f41619c0 = this.f41615a0;
        } else {
            this.f41619c0 = this.f41597G.right;
        }
        this.f41621d0 = (int) (this.f41617b0 - ((this.f41593C.ascent() + this.f41593C.descent()) / 2.0f));
    }

    /* JADX INFO: renamed from: i */
    public final void m44985i() {
        int i10 = this.f41622e;
        int i11 = this.f41609S;
        int i12 = i10 * i11;
        this.f41612V = this.f41649x ? Integer.MIN_VALUE : ((-i11) * (getItemCount() - 1)) + i12;
        if (this.f41649x) {
            i12 = Integer.MAX_VALUE;
        }
        this.f41613W = i12;
    }

    /* JADX INFO: renamed from: j */
    public final void m44986j() {
        if (this.f41646u) {
            int i10 = this.f41650y ? this.f41591A : 0;
            int i11 = (int) (this.f41638m / 2.0f);
            int i12 = this.f41617b0;
            int i13 = this.f41610T;
            int i14 = i12 + i13 + i10;
            int i15 = (i12 - i13) - i10;
            Rect rect = this.f41598H;
            Rect rect2 = this.f41597G;
            rect.set(rect2.left, i14 - i11, rect2.right, i14 + i11);
            Rect rect3 = this.f41599I;
            Rect rect4 = this.f41597G;
            rect3.set(rect4.left, i15 - i11, rect4.right, i15 + i11);
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m44987k(int i10) {
        return (((this.f41623e0 * (-1)) / this.f41609S) + this.f41622e) % i10;
    }

    /* JADX INFO: renamed from: l */
    public final void m44988l() {
        this.f41608R = 0;
        this.f41607Q = 0;
        if (this.f41645t) {
            this.f41607Q = (int) this.f41593C.measureText(m44996t(0));
        } else if (TextUtils.isEmpty(this.f41626g)) {
            int itemCount = getItemCount();
            for (int i10 = 0; i10 < itemCount; i10++) {
                this.f41607Q = Math.max(this.f41607Q, (int) this.f41593C.measureText(m44996t(i10)));
            }
        } else {
            this.f41607Q = (int) this.f41593C.measureText(this.f41626g);
        }
        Paint.FontMetrics fontMetrics = this.f41593C.getFontMetrics();
        this.f41608R = (int) (fontMetrics.bottom - fontMetrics.top);
    }

    /* JADX INFO: renamed from: m */
    public final float m44989m(float f10) {
        return (m44974I(f10) / m44974I(this.f41651z)) * this.f41611U;
    }

    /* JADX INFO: renamed from: n */
    public final void m44990n(Canvas canvas) {
        int i10 = (this.f41623e0 * (-1)) / this.f41609S;
        int i11 = this.f41606P;
        int i12 = i10 - i11;
        int i13 = this.f41622e + i12;
        int i14 = i11 * (-1);
        while (i13 < this.f41622e + i12 + this.f41605O) {
            m44967B();
            boolean z10 = i13 == (this.f41622e + i12) + (this.f41605O / 2);
            int i15 = this.f41621d0;
            int i16 = this.f41609S;
            int i17 = (i14 * i16) + i15 + (this.f41623e0 % i16);
            int iAbs = Math.abs(i15 - i17);
            int i18 = this.f41621d0;
            int i19 = this.f41597G.top;
            float fM44981e = m44981e(i17, (((i18 - iAbs) - i19) * 1.0f) / (i18 - i19));
            float fM44989m = m44989m(fM44981e);
            if (this.f41650y) {
                int i20 = this.f41615a0;
                int i21 = this.f41644s;
                if (i21 == 1) {
                    i20 = this.f41597G.left;
                } else if (i21 == 2) {
                    i20 = this.f41597G.right;
                }
                float f10 = this.f41617b0 - fM44989m;
                this.f41601K.save();
                this.f41601K.rotateX(fM44981e);
                this.f41601K.getMatrix(this.f41602L);
                this.f41601K.restore();
                float f11 = -i20;
                float f12 = -f10;
                this.f41602L.preTranslate(f11, f12);
                float f13 = i20;
                this.f41602L.postTranslate(f13, f10);
                this.f41601K.save();
                this.f41601K.translate(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, m44982f(fM44981e));
                this.f41601K.getMatrix(this.f41603M);
                this.f41601K.restore();
                this.f41603M.preTranslate(f11, f12);
                this.f41603M.postTranslate(f13, f10);
                this.f41602L.postConcat(this.f41603M);
            }
            m44979c(iAbs);
            m44993q(canvas, i13, z10, this.f41650y ? this.f41621d0 - fM44989m : i17);
            i13++;
            i14++;
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m44991o(Canvas canvas) {
        float[] fArr;
        if (this.f41647v) {
            this.f41593C.setColor(this.f41640o);
            this.f41593C.setStyle(Paint.Style.FILL);
            if (this.f41642q <= LlmConfig.TEMPERATURE_MIN) {
                canvas.drawRect(this.f41600J, this.f41593C);
                return;
            }
            Path path = new Path();
            int i10 = this.f41641p;
            if (i10 == 1) {
                float f10 = this.f41642q;
                fArr = new float[]{f10, f10, f10, f10, f10, f10, f10, f10};
            } else if (i10 == 2) {
                float f11 = this.f41642q;
                fArr = new float[]{f11, f11, f11, f11, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
            } else if (i10 == 3) {
                float f12 = this.f41642q;
                fArr = new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f12, f12, f12, f12};
            } else if (i10 == 4) {
                float f13 = this.f41642q;
                fArr = new float[]{f13, f13, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f13, f13};
            } else if (i10 != 5) {
                fArr = new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
            } else {
                float f14 = this.f41642q;
                fArr = new float[]{LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f14, f14, f14, f14, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN};
            }
            path.addRoundRect(new RectF(this.f41600J), fArr, Path.Direction.CCW);
            canvas.drawPath(path, this.f41593C);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        InterfaceC13635a interfaceC13635a = this.f41596F;
        if (interfaceC13635a != null) {
            interfaceC13635a.mo71718c(this, this.f41623e0);
        }
        if (this.f41609S - this.f41606P <= 0) {
            return;
        }
        m44991o(canvas);
        m44992p(canvas);
        m44990n(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int i12 = this.f41607Q;
        int i13 = this.f41608R;
        int i14 = this.f41620d;
        int i15 = (i13 * i14) + (this.f41643r * (i14 - 1));
        if (this.f41650y) {
            i15 = (int) (((double) (i15 * 2)) / 3.141592653589793d);
        }
        setMeasuredDimension(m44969D(mode, size, i12 + getPaddingLeft() + getPaddingRight()), m44969D(mode2, size2, i15 + getPaddingTop() + getPaddingBottom()));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.f41597G.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.f41615a0 = this.f41597G.centerX();
        this.f41617b0 = this.f41597G.centerY();
        m44984h();
        this.f41611U = this.f41597G.height() / 2;
        int iHeight = this.f41597G.height() / this.f41620d;
        this.f41609S = iHeight;
        this.f41610T = iHeight / 2;
        m44985i();
        m44986j();
        m44980d();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                m44999x(motionEvent);
            } else if (action == 1) {
                m45001z(motionEvent);
            } else if (action == 2) {
                m45000y(motionEvent);
            } else if (action == 3) {
                m44998w(motionEvent);
            }
        }
        if (this.f41635k0) {
            performClick();
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final void m44992p(Canvas canvas) {
        if (this.f41646u) {
            this.f41593C.setColor(this.f41639n);
            this.f41593C.setStyle(Paint.Style.FILL);
            canvas.drawRect(this.f41598H, this.f41593C);
            canvas.drawRect(this.f41599I, this.f41593C);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        return super.performClick();
    }

    /* JADX INFO: renamed from: q */
    public final void m44993q(Canvas canvas, int i10, boolean z10, float f10) {
        int i11 = this.f41630i;
        if (i11 == 0) {
            canvas.save();
            canvas.clipRect(this.f41597G);
            if (this.f41650y) {
                canvas.concat(this.f41602L);
            }
            m44994r(canvas, i10, f10);
            canvas.restore();
            return;
        }
        if (this.f41632j == this.f41634k && !this.f41636l) {
            canvas.save();
            if (this.f41650y) {
                canvas.concat(this.f41602L);
            }
            canvas.clipOutRect(this.f41600J);
            m44994r(canvas, i10, f10);
            canvas.restore();
            this.f41593C.setColor(this.f41630i);
            canvas.save();
            if (this.f41650y) {
                canvas.concat(this.f41602L);
            }
            canvas.clipRect(this.f41600J);
            m44994r(canvas, i10, f10);
            canvas.restore();
            return;
        }
        if (!z10) {
            canvas.save();
            if (this.f41650y) {
                canvas.concat(this.f41602L);
            }
            m44994r(canvas, i10, f10);
            canvas.restore();
            return;
        }
        this.f41593C.setColor(i11);
        this.f41593C.setTextSize(this.f41634k);
        this.f41593C.setFakeBoldText(this.f41636l);
        canvas.save();
        if (this.f41650y) {
            canvas.concat(this.f41602L);
        }
        m44994r(canvas, i10, f10);
        canvas.restore();
    }

    /* JADX INFO: renamed from: r */
    public final void m44994r(Canvas canvas, int i10, float f10) {
        int length;
        int measuredWidth = getMeasuredWidth();
        float fMeasureText = this.f41593C.measureText("...");
        String strM44971F = m44971F(i10);
        boolean z10 = false;
        while ((this.f41593C.measureText(strM44971F) + fMeasureText) - measuredWidth > LlmConfig.TEMPERATURE_MIN && (length = strM44971F.length()) > 1) {
            strM44971F = strM44971F.substring(0, length - 1);
            z10 = true;
        }
        if (z10) {
            strM44971F = strM44971F + "...";
        }
        canvas.drawText(strM44971F, this.f41619c0, f10, this.f41593C);
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC13635a interfaceC13635a;
        if (this.f41609S == 0) {
            return;
        }
        int itemCount = getItemCount();
        if (itemCount == 0) {
            InterfaceC13635a interfaceC13635a2 = this.f41596F;
            if (interfaceC13635a2 != null) {
                interfaceC13635a2.mo44940b(this, 0);
                return;
            }
            return;
        }
        if (this.f41594D.isFinished() && !this.f41637l0) {
            int iM44987k = m44987k(itemCount);
            if (iM44987k < 0) {
                iM44987k += itemCount;
            }
            this.f41624f = iM44987k;
            InterfaceC13635a interfaceC13635a3 = this.f41596F;
            if (interfaceC13635a3 != null) {
                interfaceC13635a3.mo44941d(this, iM44987k);
                this.f41596F.mo44940b(this, 0);
            }
            postInvalidate();
            return;
        }
        if (this.f41594D.computeScrollOffset()) {
            InterfaceC13635a interfaceC13635a4 = this.f41596F;
            if (interfaceC13635a4 != null) {
                interfaceC13635a4.mo44940b(this, 2);
            }
            this.f41623e0 = this.f41594D.getCurrY();
            int iM44987k2 = m44987k(itemCount);
            int i10 = this.f41604N;
            if (i10 != iM44987k2) {
                if (iM44987k2 == 0 && i10 == itemCount - 1 && (interfaceC13635a = this.f41596F) != null) {
                    interfaceC13635a.mo71717a(this);
                }
                this.f41604N = iM44987k2;
            }
            postInvalidate();
            this.f41592B.postDelayed(this, 20L);
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m44995s(Object obj) {
        if (obj == null) {
            return 0;
        }
        int i10 = 0;
        for (Object obj2 : this.f41614a) {
            if (obj2 != null) {
                if (obj2.equals(obj)) {
                    return i10;
                }
                InterfaceC13637c interfaceC13637c = this.f41616b;
                if (interfaceC13637c != null && interfaceC13637c.mo44954a(obj2).equals(this.f41616b.mo44954a(obj))) {
                    return i10;
                }
                if (((obj2 instanceof InterfaceC13636b) && ((InterfaceC13636b) obj2).m72714a().equals(obj.toString())) || obj2.toString().equals(obj.toString())) {
                    return i10;
                }
                i10++;
            }
        }
        return 0;
    }

    public void setAtmosphericEnabled(boolean z10) {
        this.f41648w = z10;
        invalidate();
    }

    public void setCurtainColor(int i10) {
        this.f41640o = i10;
        invalidate();
    }

    public void setCurtainCorner(int i10) {
        this.f41641p = i10;
        invalidate();
    }

    public void setCurtainEnabled(boolean z10) {
        this.f41647v = z10;
        if (z10) {
            this.f41646u = false;
        }
        m44980d();
        invalidate();
    }

    public void setCurtainRadius(float f10) {
        this.f41642q = f10;
        invalidate();
    }

    public void setCurvedEnabled(boolean z10) {
        this.f41650y = z10;
        requestLayout();
        invalidate();
    }

    public void setCurvedIndicatorSpace(int i10) {
        this.f41591A = i10;
        m44986j();
        invalidate();
    }

    public void setCurvedMaxAngle(int i10) {
        this.f41651z = i10;
        requestLayout();
        invalidate();
    }

    public void setCyclicEnabled(boolean z10) {
        this.f41649x = z10;
        m44985i();
        invalidate();
    }

    public void setData(List<?> list) {
        m44973H(list, 0);
    }

    public void setDefaultPosition(int i10) {
        m44970E(i10);
    }

    public void setDefaultValue(Object obj) {
        setDefaultPosition(m44995s(obj));
    }

    public void setFormatter(InterfaceC13637c interfaceC13637c) {
        this.f41616b = interfaceC13637c;
    }

    public void setIndicatorColor(int i10) {
        this.f41639n = i10;
        invalidate();
    }

    public void setIndicatorEnabled(boolean z10) {
        this.f41646u = z10;
        m44986j();
        invalidate();
    }

    public void setIndicatorSize(float f10) {
        this.f41638m = f10;
        m44986j();
        invalidate();
    }

    public void setItemSpace(int i10) {
        this.f41643r = i10;
        requestLayout();
        invalidate();
    }

    public void setMaxWidthText(String str) {
        if (str == null) {
            C3582i.m15514a("Maximum width text can not be null!");
            return;
        }
        this.f41626g = str;
        m44988l();
        requestLayout();
        invalidate();
    }

    public void setOnWheelChangedListener(InterfaceC13635a interfaceC13635a) {
        this.f41596F = interfaceC13635a;
    }

    public void setSameWidthEnabled(boolean z10) {
        this.f41645t = z10;
        m44988l();
        requestLayout();
        invalidate();
    }

    public void setSelectedTextBold(boolean z10) {
        this.f41636l = z10;
        m44988l();
        requestLayout();
        invalidate();
    }

    public void setSelectedTextColor(int i10) {
        this.f41630i = i10;
        m44980d();
        invalidate();
    }

    public void setSelectedTextSize(float f10) {
        this.f41634k = f10;
        m44988l();
        requestLayout();
        invalidate();
    }

    public void setStyle(int i10) {
        m44966A(getContext(), null, R$attr.WheelStyle, i10);
        m44967B();
        m44975J();
        m44988l();
        m44985i();
        m44986j();
        m44980d();
        requestLayout();
        invalidate();
    }

    public void setTextAlign(int i10) {
        this.f41644s = i10;
        m44975J();
        m44984h();
        invalidate();
    }

    public void setTextColor(int i10) {
        this.f41628h = i10;
        invalidate();
    }

    public void setTextSize(float f10) {
        this.f41632j = f10;
        m44988l();
        requestLayout();
        invalidate();
    }

    public void setTypeface(Typeface typeface) {
        if (typeface == null) {
            return;
        }
        this.f41593C.setTypeface(typeface);
        m44988l();
        requestLayout();
        invalidate();
    }

    public void setVisibleItemCount(int i10) {
        this.f41620d = i10;
        m44976K();
        requestLayout();
    }

    /* JADX INFO: renamed from: t */
    public String m44996t(int i10) {
        return m44997u(getItem(i10));
    }

    /* JADX INFO: renamed from: u */
    public String m44997u(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof InterfaceC13636b) {
            return ((InterfaceC13636b) obj).m72714a();
        }
        InterfaceC13637c interfaceC13637c = this.f41616b;
        return interfaceC13637c != null ? interfaceC13637c.mo44954a(obj) : obj.toString();
    }

    /* JADX INFO: renamed from: v */
    public List<?> mo44965v() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("贵州穿青人");
        arrayList.add("大定府羡民");
        arrayList.add("不在五十六个民族之内");
        arrayList.add("已识别待定民族");
        arrayList.add("穿青山魈人马");
        arrayList.add("李裕江");
        return arrayList;
    }

    /* JADX INFO: renamed from: w */
    public final void m44998w(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        m44977a();
    }

    /* JADX INFO: renamed from: x */
    public final void m44999x(MotionEvent motionEvent) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        m44972G();
        this.f41595E.addMovement(motionEvent);
        if (!this.f41594D.isFinished()) {
            this.f41594D.abortAnimation();
            this.f41637l0 = true;
        }
        int y10 = (int) motionEvent.getY();
        this.f41625f0 = y10;
        this.f41627g0 = y10;
    }

    /* JADX INFO: renamed from: y */
    public final void m45000y(MotionEvent motionEvent) {
        int iM44983g = m44983g(this.f41594D.getFinalY() % this.f41609S);
        if (Math.abs(this.f41627g0 - motionEvent.getY()) < this.f41633j0 && iM44983g > 0) {
            this.f41635k0 = true;
            return;
        }
        this.f41635k0 = false;
        VelocityTracker velocityTracker = this.f41595E;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        InterfaceC13635a interfaceC13635a = this.f41596F;
        if (interfaceC13635a != null) {
            interfaceC13635a.mo44940b(this, 1);
        }
        float y10 = motionEvent.getY() - this.f41625f0;
        if (Math.abs(y10) < 1.0f) {
            return;
        }
        float f10 = this.f41622e * this.f41609S;
        float f11 = (-((getItemCount() - 1) - this.f41622e)) * this.f41609S;
        int i10 = this.f41623e0;
        boolean z10 = ((float) i10) >= f10 && y10 > LlmConfig.TEMPERATURE_MIN;
        boolean z11 = ((float) i10) <= f11 && y10 < LlmConfig.TEMPERATURE_MIN;
        if (this.f41649x) {
            this.f41623e0 = (int) (i10 + y10);
        } else if (!z11 && !z10) {
            this.f41623e0 = (int) (i10 + y10);
        }
        this.f41625f0 = (int) motionEvent.getY();
        invalidate();
    }

    /* JADX INFO: renamed from: z */
    public final void m45001z(MotionEvent motionEvent) {
        int yVelocity;
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        if (this.f41635k0) {
            return;
        }
        VelocityTracker velocityTracker = this.f41595E;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
            this.f41595E.computeCurrentVelocity(1000, this.f41631i0);
            yVelocity = (int) this.f41595E.getYVelocity();
        } else {
            yVelocity = 0;
        }
        this.f41637l0 = false;
        if (Math.abs(yVelocity) > this.f41629h0) {
            this.f41594D.fling(0, this.f41623e0, 0, yVelocity, 0, 0, this.f41612V, this.f41613W);
            int iM44983g = m44983g(this.f41594D.getFinalY() % this.f41609S);
            Scroller scroller = this.f41594D;
            scroller.setFinalY(scroller.getFinalY() + iM44983g);
        } else {
            this.f41594D.startScroll(0, this.f41623e0, 0, m44983g(this.f41623e0 % this.f41609S));
        }
        if (!this.f41649x) {
            int finalY = this.f41594D.getFinalY();
            int i10 = this.f41613W;
            Scroller scroller2 = this.f41594D;
            if (finalY > i10) {
                scroller2.setFinalY(i10);
            } else {
                int finalY2 = scroller2.getFinalY();
                int i11 = this.f41612V;
                if (finalY2 < i11) {
                    this.f41594D.setFinalY(i11);
                }
            }
        }
        this.f41592B.post(this);
        m44977a();
    }

    public WheelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.WheelStyle);
    }

    public WheelView(Context context) {
        this(context, null);
    }
}
