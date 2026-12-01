package com.zijun.videocropliblib.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.zijun.videocropliblib.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import fo.C13782b;
import fo.InterfaceC13781a;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16573r;
import p508o6.C16666h;
import p739xn.C20221e0;
import to.C18912h;

/* JADX INFO: loaded from: classes5.dex */
public final class CropFrameView extends View {

    /* JADX INFO: renamed from: m */
    public static final C12272a f69476m = new C12272a(null);

    /* JADX INFO: renamed from: a */
    public final Paint f69477a;

    /* JADX INFO: renamed from: b */
    public final Paint f69478b;

    /* JADX INFO: renamed from: c */
    public final Paint f69479c;

    /* JADX INFO: renamed from: d */
    public final Paint f69480d;

    /* JADX INFO: renamed from: e */
    public final RectF f69481e;

    /* JADX INFO: renamed from: f */
    public int f69482f;

    /* JADX INFO: renamed from: g */
    public int f69483g;

    /* JADX INFO: renamed from: h */
    public boolean f69484h;

    /* JADX INFO: renamed from: i */
    public InterfaceC16573r<? super Integer, ? super Integer, ? super Integer, ? super Integer, C20221e0> f69485i;

    /* JADX INFO: renamed from: j */
    public EnumC12273b f69486j;

    /* JADX INFO: renamed from: k */
    public float f69487k;

    /* JADX INFO: renamed from: l */
    public float f69488l;

    /* JADX INFO: renamed from: com.zijun.videocropliblib.widget.CropFrameView$b */
    public enum EnumC12273b {
        NONE,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT,
        TOP,
        BOTTOM,
        LEFT,
        RIGHT,
        CENTER;


        /* JADX INFO: renamed from: l */
        public static final /* synthetic */ InterfaceC13781a f69500l = C13782b.m73170a(m66849a());
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.widget.CropFrameView$c */
    public static final /* synthetic */ class C12274c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f69501a;

        static {
            int[] iArr = new int[EnumC12273b.values().length];
            try {
                iArr[EnumC12273b.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC12273b.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC12273b.BOTTOM_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC12273b.BOTTOM_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC12273b.TOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC12273b.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC12273b.LEFT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC12273b.RIGHT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC12273b.CENTER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC12273b.NONE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f69501a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CropFrameView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        context.getClass();
        Paint paint = new Paint();
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(4.0f);
        paint.setAntiAlias(true);
        this.f69477a = paint;
        Paint paint2 = new Paint();
        paint2.setColor(Color.argb(128, 255, 255, 255));
        paint2.setStyle(style);
        paint2.setStrokeWidth(1.0f);
        paint2.setAntiAlias(true);
        this.f69478b = paint2;
        Paint paint3 = new Paint();
        paint3.setColor(Color.argb(128, 0, 0, 0));
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        this.f69479c = paint3;
        Paint paint4 = new Paint();
        paint4.setColor(-1);
        paint4.setStyle(style2);
        paint4.setAntiAlias(true);
        this.f69480d = paint4;
        this.f69481e = new RectF();
        this.f69484h = true;
        this.f69486j = EnumC12273b.NONE;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CropFrameView);
            typedArrayObtainStyledAttributes.getClass();
            paint.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.CropFrameView_cropFrameColor, -1));
            paint.setStrokeWidth(typedArrayObtainStyledAttributes.getDimension(R$styleable.CropFrameView_cropFrameWidth, 4.0f));
            this.f69484h = typedArrayObtainStyledAttributes.getBoolean(R$styleable.CropFrameView_showGrid, true);
            paint2.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.CropFrameView_gridColor, Color.argb(128, 255, 255, 255)));
            paint3.setColor(typedArrayObtainStyledAttributes.getColor(R$styleable.CropFrameView_maskColor, Color.argb(128, 0, 0, 0)));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66841a(Canvas canvas, RectF rectF) {
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float f10 = rectF.left;
        float f11 = 3;
        float f12 = fWidth / f11;
        canvas.drawLine(f10 + f12, rectF.top, f10 + f12, rectF.bottom, this.f69478b);
        float f13 = rectF.left;
        float f14 = 2;
        float f15 = (fWidth * f14) / f11;
        canvas.drawLine(f13 + f15, rectF.top, f13 + f15, rectF.bottom, this.f69478b);
        float f16 = rectF.left;
        float f17 = rectF.top;
        float f18 = fHeight / f11;
        canvas.drawLine(f16, f17 + f18, rectF.right, f17 + f18, this.f69478b);
        float f19 = rectF.left;
        float f20 = rectF.top;
        float f21 = (fHeight * f14) / f11;
        canvas.drawLine(f19, f20 + f21, rectF.right, f20 + f21, this.f69478b);
    }

    /* JADX INFO: renamed from: b */
    public final void m66842b(Canvas canvas, RectF rectF) {
        canvas.drawCircle(rectF.left, rectF.top, 25.0f, this.f69480d);
        canvas.drawCircle(rectF.right, rectF.top, 25.0f, this.f69480d);
        canvas.drawCircle(rectF.left, rectF.bottom, 25.0f, this.f69480d);
        canvas.drawCircle(rectF.right, rectF.bottom, 25.0f, this.f69480d);
        float f10 = 2;
        canvas.drawCircle((rectF.left + rectF.right) / f10, rectF.top, 25.0f, this.f69480d);
        canvas.drawCircle((rectF.left + rectF.right) / f10, rectF.bottom, 25.0f, this.f69480d);
        canvas.drawCircle(rectF.left, (rectF.top + rectF.bottom) / f10, 25.0f, this.f69480d);
        canvas.drawCircle(rectF.right, (rectF.top + rectF.bottom) / f10, 25.0f, this.f69480d);
    }

    /* JADX INFO: renamed from: c */
    public final EnumC12273b m66843c(float f10, float f11) {
        float fMin = Math.min(getWidth() / this.f69482f, getHeight() / this.f69483g);
        RectF rectF = this.f69481e;
        RectF rectF2 = new RectF(rectF.left * fMin, rectF.top * fMin, rectF.right * fMin, rectF.bottom * fMin);
        if (m66844d(f10, f11, rectF2.left, rectF2.top)) {
            return EnumC12273b.TOP_LEFT;
        }
        if (m66844d(f10, f11, rectF2.right, rectF2.top)) {
            return EnumC12273b.TOP_RIGHT;
        }
        if (m66844d(f10, f11, rectF2.left, rectF2.bottom)) {
            return EnumC12273b.BOTTOM_LEFT;
        }
        if (m66844d(f10, f11, rectF2.right, rectF2.bottom)) {
            return EnumC12273b.BOTTOM_RIGHT;
        }
        float f12 = 2;
        if (m66844d(f10, f11, (rectF2.left + rectF2.right) / f12, rectF2.top)) {
            return EnumC12273b.TOP;
        }
        if (m66844d(f10, f11, (rectF2.left + rectF2.right) / f12, rectF2.bottom)) {
            return EnumC12273b.BOTTOM;
        }
        if (m66844d(f10, f11, rectF2.left, (rectF2.top + rectF2.bottom) / f12)) {
            return EnumC12273b.LEFT;
        }
        if (m66844d(f10, f11, rectF2.right, (rectF2.top + rectF2.bottom) / f12)) {
            return EnumC12273b.RIGHT;
        }
        return rectF2.contains(f10, f11) ? EnumC12273b.CENTER : EnumC12273b.NONE;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m66844d(float f10, float f11, float f12, float f13) {
        return Math.abs(f10 - f12) <= 50.0f && Math.abs(f11 - f13) <= 50.0f;
    }

    /* JADX INFO: renamed from: e */
    public final void m66845e() {
        InterfaceC16573r<? super Integer, ? super Integer, ? super Integer, ? super Integer, C20221e0> interfaceC16573r = this.f69485i;
        if (interfaceC16573r != null) {
            interfaceC16573r.mo10289a(Integer.valueOf((int) this.f69481e.left), Integer.valueOf((int) this.f69481e.top), Integer.valueOf((int) this.f69481e.width()), Integer.valueOf((int) this.f69481e.height()));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m66846f() {
        this.f69481e.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f69482f, this.f69483g);
        invalidate();
        m66845e();
    }

    /* JADX INFO: renamed from: g */
    public final void m66847g(int i10, int i11) {
        this.f69482f = i10;
        this.f69483g = i11;
        this.f69481e.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, i10, i11);
        invalidate();
    }

    public final int[] getCropArea() {
        RectF rectF = this.f69481e;
        return new int[]{(int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) this.f69481e.height()};
    }

    /* JADX INFO: renamed from: h */
    public final void m66848h(float f10, float f11) {
        switch (C12274c.f69501a[this.f69486j.ordinal()]) {
            case 1:
                RectF rectF = this.f69481e;
                rectF.left = C18912h.m91899k(rectF.left + f10, LlmConfig.TEMPERATURE_MIN, rectF.right - 100.0f);
                RectF rectF2 = this.f69481e;
                rectF2.top = C18912h.m91899k(rectF2.top + f11, LlmConfig.TEMPERATURE_MIN, rectF2.bottom - 100.0f);
                break;
            case 2:
                RectF rectF3 = this.f69481e;
                rectF3.right = C18912h.m91899k(rectF3.right + f10, rectF3.left + 100.0f, this.f69482f);
                RectF rectF4 = this.f69481e;
                rectF4.top = C18912h.m91899k(rectF4.top + f11, LlmConfig.TEMPERATURE_MIN, rectF4.bottom - 100.0f);
                break;
            case 3:
                RectF rectF5 = this.f69481e;
                rectF5.left = C18912h.m91899k(rectF5.left + f10, LlmConfig.TEMPERATURE_MIN, rectF5.right - 100.0f);
                RectF rectF6 = this.f69481e;
                rectF6.bottom = C18912h.m91899k(rectF6.bottom + f11, rectF6.top + 100.0f, this.f69483g);
                break;
            case 4:
                RectF rectF7 = this.f69481e;
                rectF7.right = C18912h.m91899k(rectF7.right + f10, rectF7.left + 100.0f, this.f69482f);
                RectF rectF8 = this.f69481e;
                rectF8.bottom = C18912h.m91899k(rectF8.bottom + f11, rectF8.top + 100.0f, this.f69483g);
                break;
            case 5:
                RectF rectF9 = this.f69481e;
                rectF9.top = C18912h.m91899k(rectF9.top + f11, LlmConfig.TEMPERATURE_MIN, rectF9.bottom - 100.0f);
                break;
            case 6:
                RectF rectF10 = this.f69481e;
                rectF10.bottom = C18912h.m91899k(rectF10.bottom + f11, rectF10.top + 100.0f, this.f69483g);
                break;
            case 7:
                RectF rectF11 = this.f69481e;
                rectF11.left = C18912h.m91899k(rectF11.left + f10, LlmConfig.TEMPERATURE_MIN, rectF11.right - 100.0f);
                break;
            case 8:
                RectF rectF12 = this.f69481e;
                rectF12.right = C18912h.m91899k(rectF12.right + f10, rectF12.left + 100.0f, this.f69482f);
                break;
            case 9:
                RectF rectF13 = this.f69481e;
                float f12 = rectF13.left + f10;
                float f13 = rectF13.top + f11;
                float fWidth = rectF13.width();
                float fHeight = this.f69481e.height();
                if (f12 >= LlmConfig.TEMPERATURE_MIN) {
                    float f14 = fWidth + f12;
                    if (f14 <= this.f69482f) {
                        RectF rectF14 = this.f69481e;
                        rectF14.left = f12;
                        rectF14.right = f14;
                    }
                }
                if (f13 >= LlmConfig.TEMPERATURE_MIN) {
                    float f15 = fHeight + f13;
                    if (f15 <= this.f69483g) {
                        RectF rectF15 = this.f69481e;
                        rectF15.top = f13;
                        rectF15.bottom = f15;
                    }
                }
                break;
            case 10:
                break;
            default:
                C16666h.m83504a();
                break;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (this.f69482f == 0 || this.f69483g == 0) {
            return;
        }
        float fMin = Math.min(getWidth() / this.f69482f, getHeight() / this.f69483g);
        RectF rectF = this.f69481e;
        RectF rectF2 = new RectF(rectF.left * fMin, rectF.top * fMin, rectF.right * fMin, rectF.bottom * fMin);
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, getWidth(), rectF2.top, this.f69479c);
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, rectF2.bottom, getWidth(), getHeight(), this.f69479c);
        canvas.drawRect(LlmConfig.TEMPERATURE_MIN, rectF2.top, rectF2.left, rectF2.bottom, this.f69479c);
        canvas.drawRect(rectF2.right, rectF2.top, getWidth(), rectF2.bottom, this.f69479c);
        canvas.drawRect(rectF2, this.f69477a);
        if (this.f69484h) {
            m66841a(canvas, rectF2);
        }
        m66842b(canvas, rectF2);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x004c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        EnumC12273b enumC12273b;
        EnumC12273b enumC12273b2;
        motionEvent.getClass();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            EnumC12273b enumC12273bM66843c = m66843c(x10, y10);
            this.f69486j = enumC12273bM66843c;
            this.f69487k = x10;
            this.f69488l = y10;
            return enumC12273bM66843c != EnumC12273b.NONE;
        }
        if (action == 1) {
            enumC12273b = this.f69486j;
            enumC12273b2 = EnumC12273b.NONE;
            if (enumC12273b != enumC12273b2) {
                m66845e();
                this.f69486j = enumC12273b2;
                return true;
            }
        } else if (action != 2) {
            if (action == 3) {
                enumC12273b = this.f69486j;
                enumC12273b2 = EnumC12273b.NONE;
                if (enumC12273b != enumC12273b2) {
                    m66845e();
                    this.f69486j = enumC12273b2;
                    return true;
                }
            }
        } else if (this.f69486j != EnumC12273b.NONE) {
            float f10 = x10 - this.f69487k;
            float f11 = y10 - this.f69488l;
            float fMin = Math.min(getWidth() / this.f69482f, getHeight() / this.f69483g);
            m66848h(f10 / fMin, f11 / fMin);
            this.f69487k = x10;
            this.f69488l = y10;
            invalidate();
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setOnCropAreaChangedListener(InterfaceC16573r<? super Integer, ? super Integer, ? super Integer, ? super Integer, C20221e0> interfaceC16573r) {
        interfaceC16573r.getClass();
        this.f69485i = interfaceC16573r;
    }

    /* JADX INFO: renamed from: com.zijun.videocropliblib.widget.CropFrameView$a */
    public static final class C12272a {
        public /* synthetic */ C12272a(C15509j c15509j) {
            this();
        }

        public C12272a() {
        }
    }

    public /* synthetic */ CropFrameView(Context context, AttributeSet attributeSet, int i10, int i11, C15509j c15509j) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CropFrameView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }
}
