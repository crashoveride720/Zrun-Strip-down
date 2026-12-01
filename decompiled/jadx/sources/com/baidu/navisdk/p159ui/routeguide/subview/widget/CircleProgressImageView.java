package com.baidu.navisdk.p159ui.routeguide.subview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class CircleProgressImageView extends ImageView {

    /* JADX INFO: renamed from: a */
    private C7036a f34252a;

    /* JADX INFO: renamed from: b */
    private int f34253b;

    /* JADX INFO: renamed from: c */
    private int f34254c;

    /* JADX INFO: renamed from: d */
    private int f34255d;

    /* JADX INFO: renamed from: e */
    private int f34256e;

    /* JADX INFO: renamed from: f */
    private int f34257f;

    /* JADX INFO: renamed from: g */
    private boolean f34258g;

    /* JADX INFO: renamed from: h */
    private boolean f34259h;

    /* JADX INFO: renamed from: i */
    private Drawable f34260i;

    /* JADX INFO: renamed from: j */
    private String f34261j;

    public CircleProgressImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f34259h = false;
        m37511a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.CircleProgressImageView);
        this.f34253b = typedArrayObtainStyledAttributes.getInteger(C4662R.styleable.CircleProgressImageView_nsdk_bn_max, 100);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.CircleProgressImageView_nsdk_bn_fill, true);
        int dimension = (int) typedArrayObtainStyledAttributes.getDimension(C4662R.styleable.CircleProgressImageView_nsdk_bn_paint_width, 10.0f);
        this.f34252a.m37515a(z10);
        int integer = typedArrayObtainStyledAttributes.getInteger(C4662R.styleable.CircleProgressImageView_nsdk_bn_sub_progress_paint_color, 0);
        this.f34256e = integer;
        this.f34252a.f34272k.setColor(integer);
        int integer2 = typedArrayObtainStyledAttributes.getInteger(C4662R.styleable.CircleProgressImageView_nsdk_bn_circle_background_color, 0);
        this.f34257f = integer2;
        if (integer2 != 0) {
            this.f34252a.m37513a(integer2);
        }
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.CircleProgressImageView_nsdk_bn_circle_fill, z10);
        this.f34258g = z11;
        C7036a c7036a = this.f34252a;
        if (z11) {
            c7036a.f34273l.setStyle(Paint.Style.FILL);
        } else {
            c7036a.f34273l.setStyle(Paint.Style.STROKE);
        }
        if (!z10) {
            this.f34252a.m37517c(dimension);
        }
        this.f34252a.m37518d((int) typedArrayObtainStyledAttributes.getDimension(C4662R.styleable.CircleProgressImageView_nsdk_bn_progress_paint_width, 10.0f));
        this.f34252a.m37516b(typedArrayObtainStyledAttributes.getColor(C4662R.styleable.CircleProgressImageView_nsdk_bn_paint_color, 0));
        this.f34252a.f34264c = (int) typedArrayObtainStyledAttributes.getDimension(C4662R.styleable.CircleProgressImageView_nsdk_bn_inside_interval, LlmConfig.TEMPERATURE_MIN);
        this.f34252a.m37519e(typedArrayObtainStyledAttributes.getColor(C4662R.styleable.CircleProgressImageView_nsdk_bn_text_color, -16777216));
        boolean z12 = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.CircleProgressImageView_nsdk_bn_main_progress_cap_round, false);
        this.f34259h = z12;
        if (z12) {
            this.f34252a.f34271j.setStrokeCap(Paint.Cap.ROUND);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    private void m37512a(Canvas canvas) {
        if (TextUtils.isEmpty(this.f34261j)) {
            return;
        }
        C7036a c7036a = this.f34252a;
        if (c7036a.f34270i != 0) {
            c7036a.f34270i = getHeight() / 3;
        }
        Rect rect = new Rect();
        Paint paint = this.f34252a.f34274m;
        String str = this.f34261j;
        paint.getTextBounds(str, 0, str.length() - 1, rect);
        int iAbs = Math.abs(rect.bottom - rect.top);
        String str2 = this.f34261j;
        float width = (int) (((double) getWidth()) * 0.5d);
        int height = getHeight() + iAbs;
        C7036a c7036a2 = this.f34252a;
        canvas.drawText(str2, width, (int) (((double) (height + c7036a2.f34270i)) * 0.5d), c7036a2.f34274m);
    }

    public synchronized int getMainProgress() {
        return this.f34254c;
    }

    public synchronized int getSubProgress() {
        return this.f34255d;
    }

    public String getText() {
        return this.f34261j;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f10 = (this.f34255d / this.f34253b) * 360.0f;
        C7036a c7036a = this.f34252a;
        canvas.drawArc(c7036a.f34262a, c7036a.f34268g, f10, c7036a.f34263b, c7036a.f34272k);
        float f11 = (this.f34254c / this.f34253b) * 360.0f;
        C7036a c7036a2 = this.f34252a;
        canvas.drawArc(c7036a2.f34262a, c7036a2.f34268g, f11, c7036a2.f34263b, c7036a2.f34271j);
        m37512a(canvas);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("wangyang", "CircleProgressImageView onDraw ");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        Drawable background = getBackground();
        this.f34260i = background;
        if (background != null) {
            size = background.getMinimumWidth();
            size2 = this.f34260i.getMinimumHeight();
        }
        setMeasuredDimension(View.resolveSize(size, i10), View.resolveSize(size2, i11));
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("wangyang", "CircleProgressImageView onMeasure  mode =" + View.MeasureSpec.getMode(i11) + " widthMeasureSpec=" + i10 + " heightMeasureSpec=" + i11 + " width=" + size + " height=" + size2 + "resolvewidthSize= " + View.resolveSize(size, i10) + "resolveHeightSize= " + View.resolveSize(size2, i11));
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f34252a.m37514a(i10, i11);
    }

    public void setBeamHeight(int i10) {
        this.f34252a.f34270i = i10;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        super.setImageDrawable(JarUtils.getResources().getDrawable(i10));
    }

    public synchronized void setMainProgress(int i10) {
        try {
            if (this.f34254c != i10) {
                this.f34254c = i10;
                if (i10 < 0) {
                    this.f34254c = 0;
                }
                int i11 = this.f34254c;
                int i12 = this.f34253b;
                if (i11 > i12) {
                    this.f34254c = i12;
                }
                invalidate();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void setSubProgress(int i10) {
        try {
            if (this.f34255d != i10) {
                this.f34255d = i10;
                if (i10 < 0) {
                    this.f34255d = 0;
                }
                int i11 = this.f34255d;
                int i12 = this.f34253b;
                if (i11 > i12) {
                    this.f34255d = i12;
                }
                invalidate();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setText(String str) {
        if (str == null) {
            return;
        }
        String str2 = this.f34261j;
        if (str2 == null || !str2.equals(str)) {
            this.f34261j = str;
            invalidate();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m37511a() {
        this.f34252a = new C7036a();
        this.f34253b = 100;
        this.f34254c = 0;
        this.f34255d = 0;
        this.f34261j = "";
    }

    public CircleProgressImageView(Context context) {
        super(context);
        this.f34259h = false;
        m37511a();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.widget.CircleProgressImageView$a */
    public class C7036a {

        /* JADX INFO: renamed from: a */
        public RectF f34262a = new RectF();

        /* JADX INFO: renamed from: b */
        public boolean f34263b = true;

        /* JADX INFO: renamed from: c */
        public int f34264c = 0;

        /* JADX INFO: renamed from: d */
        public int f34265d = 0;

        /* JADX INFO: renamed from: e */
        public int f34266e = 0;

        /* JADX INFO: renamed from: f */
        public int f34267f = 0;

        /* JADX INFO: renamed from: g */
        public int f34268g = -90;

        /* JADX INFO: renamed from: h */
        public int f34269h;

        /* JADX INFO: renamed from: i */
        public int f34270i;

        /* JADX INFO: renamed from: j */
        public Paint f34271j;

        /* JADX INFO: renamed from: k */
        public Paint f34272k;

        /* JADX INFO: renamed from: l */
        public Paint f34273l;

        /* JADX INFO: renamed from: m */
        public Paint f34274m;

        public C7036a() {
            Paint paint = new Paint();
            this.f34271j = paint;
            paint.setAntiAlias(true);
            Paint paint2 = this.f34271j;
            Paint.Style style = Paint.Style.FILL;
            paint2.setStyle(style);
            this.f34271j.setStrokeWidth(this.f34265d);
            this.f34271j.setColor(this.f34267f);
            Paint paint3 = new Paint();
            this.f34272k = paint3;
            paint3.setAntiAlias(true);
            this.f34272k.setStyle(style);
            this.f34272k.setStrokeWidth(this.f34265d);
            this.f34272k.setColor(this.f34267f);
            Paint paint4 = new Paint();
            this.f34273l = paint4;
            paint4.setAntiAlias(true);
            this.f34273l.setStyle(style);
            this.f34273l.setStrokeWidth(this.f34265d);
            this.f34273l.setColor(-7829368);
            Paint paint5 = new Paint();
            this.f34274m = paint5;
            paint5.setAntiAlias(true);
            this.f34274m.setTextAlign(Paint.Align.CENTER);
            this.f34274m.setStyle(style);
            this.f34274m.setStrokeWidth(this.f34265d);
            this.f34274m.setColor(-16777216);
            this.f34274m.setTextSize(ScreenUtil.getInstance().dip2px(25));
        }

        /* JADX INFO: renamed from: a */
        public void m37514a(int i10, int i11) {
            int iMax = Math.max(this.f34265d, this.f34266e);
            int i12 = this.f34264c;
            if (i12 != 0) {
                RectF rectF = this.f34262a;
                int i13 = iMax / 2;
                float fDip2px = i12 + i13 + ScreenUtil.getInstance().dip2px(1);
                int i14 = this.f34264c;
                int i15 = i10 - i13;
                int i16 = i11 - i13;
                rectF.set(fDip2px, i13 + i14, (i15 - i14) - ScreenUtil.getInstance().dip2px(1), (i16 - this.f34264c) - ScreenUtil.getInstance().dip2px(2));
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("wangyang", "autoFix " + (this.f34264c + i13 + ScreenUtil.getInstance().dip2px(1)) + " ; " + (i13 + this.f34264c) + SystemInfoUtil.COMMA + ((i15 - this.f34264c) - ScreenUtil.getInstance().dip2px(1)) + " ; " + ((i16 - this.f34264c) - ScreenUtil.getInstance().dip2px(2)));
                    return;
                }
                return;
            }
            int paddingLeft = CircleProgressImageView.this.getPaddingLeft();
            int paddingRight = CircleProgressImageView.this.getPaddingRight();
            int i17 = iMax / 2;
            int i18 = paddingLeft + i17;
            int paddingTop = CircleProgressImageView.this.getPaddingTop() + i17;
            int i19 = (i10 - paddingRight) - i17;
            int paddingBottom = (i11 - CircleProgressImageView.this.getPaddingBottom()) - i17;
            this.f34262a.set(i18, paddingTop, i19, paddingBottom);
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("wangyang", "autoFix " + i18 + " ; " + paddingTop + SystemInfoUtil.COMMA + i19 + " ; " + paddingBottom);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m37516b(int i10) {
            this.f34271j.setColor(i10);
            this.f34272k.setColor((i10 & 16777215) | 1711276032);
        }

        /* JADX INFO: renamed from: c */
        public void m37517c(int i10) {
            float f10 = i10;
            this.f34271j.setStrokeWidth(f10);
            this.f34272k.setStrokeWidth(f10);
            this.f34273l.setStrokeWidth(f10);
        }

        /* JADX INFO: renamed from: d */
        public void m37518d(int i10) {
            this.f34271j.setStrokeWidth(i10);
            this.f34266e = i10;
        }

        /* JADX INFO: renamed from: e */
        public void m37519e(int i10) {
            this.f34269h = i10;
            this.f34274m.setColor(i10);
        }

        /* JADX INFO: renamed from: a */
        public void m37515a(boolean z10) {
            this.f34263b = z10;
            Paint paint = this.f34271j;
            if (z10) {
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                this.f34272k.setStyle(style);
                this.f34273l.setStyle(style);
                return;
            }
            Paint.Style style2 = Paint.Style.STROKE;
            paint.setStyle(style2);
            this.f34272k.setStyle(style2);
            this.f34273l.setStyle(style2);
        }

        /* JADX INFO: renamed from: a */
        public void m37513a(int i10) {
            this.f34273l.setColor(i10);
        }
    }
}
