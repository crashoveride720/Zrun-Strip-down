package com.yalantis.ucrop.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import com.yalantis.ucrop.R$color;
import com.yalantis.ucrop.R$dimen;
import com.yalantis.ucrop.R$styleable;
import com.zijun.voicelib.llm.LlmConfig;
import p310ek.InterfaceC13395d;
import p398ik.C14641h;

/* JADX INFO: loaded from: classes5.dex */
public class OverlayView extends View {

    /* JADX INFO: renamed from: A */
    public int f69287A;

    /* JADX INFO: renamed from: B */
    public int f69288B;

    /* JADX INFO: renamed from: C */
    public boolean f69289C;

    /* JADX INFO: renamed from: D */
    public ValueAnimator f69290D;

    /* JADX INFO: renamed from: E */
    public InterfaceC13395d f69291E;

    /* JADX INFO: renamed from: F */
    public boolean f69292F;

    /* JADX INFO: renamed from: a */
    public final RectF f69293a;

    /* JADX INFO: renamed from: b */
    public final RectF f69294b;

    /* JADX INFO: renamed from: c */
    public int f69295c;

    /* JADX INFO: renamed from: d */
    public int f69296d;

    /* JADX INFO: renamed from: e */
    public float[] f69297e;

    /* JADX INFO: renamed from: f */
    public float[] f69298f;

    /* JADX INFO: renamed from: g */
    public int f69299g;

    /* JADX INFO: renamed from: h */
    public int f69300h;

    /* JADX INFO: renamed from: i */
    public float f69301i;

    /* JADX INFO: renamed from: j */
    public float[] f69302j;

    /* JADX INFO: renamed from: k */
    public boolean f69303k;

    /* JADX INFO: renamed from: l */
    public boolean f69304l;

    /* JADX INFO: renamed from: m */
    public boolean f69305m;

    /* JADX INFO: renamed from: n */
    public int f69306n;

    /* JADX INFO: renamed from: o */
    public int f69307o;

    /* JADX INFO: renamed from: p */
    public Path f69308p;

    /* JADX INFO: renamed from: q */
    public Paint f69309q;

    /* JADX INFO: renamed from: r */
    public Paint f69310r;

    /* JADX INFO: renamed from: s */
    public Paint f69311s;

    /* JADX INFO: renamed from: t */
    public Paint f69312t;

    /* JADX INFO: renamed from: u */
    public int f69313u;

    /* JADX INFO: renamed from: v */
    public float f69314v;

    /* JADX INFO: renamed from: w */
    public float f69315w;

    /* JADX INFO: renamed from: x */
    public int f69316x;

    /* JADX INFO: renamed from: y */
    public int f69317y;

    /* JADX INFO: renamed from: z */
    public int f69318z;

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.OverlayView$a */
    public class C12164a implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        public float f69319a = LlmConfig.TEMPERATURE_MIN;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f69320b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f69321c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ RectF f69322d;

        public C12164a(int i10, int i11, RectF rectF) {
            this.f69320b = i10;
            this.f69321c = i11;
            this.f69322d = rectF;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = this.f69320b * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            float fFloatValue2 = this.f69321c * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            RectF rectF = OverlayView.this.f69293a;
            RectF rectF2 = this.f69322d;
            rectF.set(new RectF(rectF2.left + fFloatValue, rectF2.top + fFloatValue2, rectF2.right + fFloatValue, rectF2.bottom + fFloatValue2));
            OverlayView.this.m66715o();
            OverlayView.this.postInvalidate();
            if (OverlayView.this.f69291E != null) {
                OverlayView.this.f69291E.mo66730a(this.f69320b * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.f69319a), this.f69321c * (((Float) valueAnimator.getAnimatedValue()).floatValue() - this.f69319a));
            }
            this.f69319a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.OverlayView$b */
    public class C12165b implements Animator.AnimatorListener {
        public C12165b() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (OverlayView.this.f69291E != null) {
                OverlayView.this.f69291E.mo66731b(OverlayView.this.f69293a);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public OverlayView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f69293a = new RectF();
        this.f69294b = new RectF();
        this.f69302j = null;
        this.f69308p = new Path();
        this.f69309q = new Paint(1);
        this.f69310r = new Paint(1);
        this.f69311s = new Paint(1);
        this.f69312t = new Paint(1);
        this.f69313u = 0;
        this.f69314v = -1.0f;
        this.f69315w = -1.0f;
        this.f69316x = -1;
        this.f69288B = 1;
        this.f69289C = true;
        this.f69317y = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_threshold);
        this.f69318z = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_min_size);
        this.f69287A = getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_rect_corner_touch_area_line_length);
        m66707g();
    }

    /* JADX INFO: renamed from: d */
    public void m66704d(Canvas canvas) {
        if (this.f69304l) {
            if (this.f69302j == null && !this.f69293a.isEmpty()) {
                this.f69302j = new float[(this.f69299g * 4) + (this.f69300h * 4)];
                int i10 = 0;
                for (int i11 = 0; i11 < this.f69299g; i11++) {
                    float[] fArr = this.f69302j;
                    RectF rectF = this.f69293a;
                    fArr[i10] = rectF.left;
                    float f10 = i11 + 1.0f;
                    float fHeight = rectF.height() * (f10 / (this.f69299g + 1));
                    RectF rectF2 = this.f69293a;
                    fArr[i10 + 1] = fHeight + rectF2.top;
                    float[] fArr2 = this.f69302j;
                    int i12 = i10 + 3;
                    fArr2[i10 + 2] = rectF2.right;
                    i10 += 4;
                    fArr2[i12] = (rectF2.height() * (f10 / (this.f69299g + 1))) + this.f69293a.top;
                }
                for (int i13 = 0; i13 < this.f69300h; i13++) {
                    float[] fArr3 = this.f69302j;
                    float f11 = i13 + 1.0f;
                    float fWidth = this.f69293a.width() * (f11 / (this.f69300h + 1));
                    RectF rectF3 = this.f69293a;
                    fArr3[i10] = fWidth + rectF3.left;
                    float[] fArr4 = this.f69302j;
                    fArr4[i10 + 1] = rectF3.top;
                    int i14 = i10 + 3;
                    float fWidth2 = rectF3.width() * (f11 / (this.f69300h + 1));
                    RectF rectF4 = this.f69293a;
                    fArr4[i10 + 2] = fWidth2 + rectF4.left;
                    i10 += 4;
                    this.f69302j[i14] = rectF4.bottom;
                }
            }
            float[] fArr5 = this.f69302j;
            if (fArr5 != null) {
                canvas.drawLines(fArr5, this.f69310r);
            }
        }
        if (this.f69303k) {
            canvas.drawRect(this.f69293a, this.f69311s);
        }
        if (this.f69313u != 0) {
            canvas.save();
            this.f69294b.set(this.f69293a);
            RectF rectF5 = this.f69294b;
            int i15 = this.f69287A;
            rectF5.inset(i15, -i15);
            RectF rectF6 = this.f69294b;
            Region.Op op2 = Region.Op.DIFFERENCE;
            canvas.clipRect(rectF6, op2);
            this.f69294b.set(this.f69293a);
            RectF rectF7 = this.f69294b;
            int i16 = this.f69287A;
            rectF7.inset(-i16, i16);
            canvas.clipRect(this.f69294b, op2);
            canvas.drawRect(this.f69293a, this.f69312t);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m66705e(Canvas canvas) {
        canvas.save();
        if (this.f69305m) {
            canvas.clipPath(this.f69308p, Region.Op.DIFFERENCE);
        } else {
            canvas.clipRect(this.f69293a, Region.Op.DIFFERENCE);
        }
        canvas.drawColor(this.f69306n);
        canvas.restore();
        if (this.f69305m) {
            canvas.drawCircle(this.f69293a.centerX(), this.f69293a.centerY(), Math.min(this.f69293a.width(), this.f69293a.height()) / 2.0f, this.f69309q);
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m66706f(float f10, float f11) {
        double d10 = this.f69317y;
        int i10 = -1;
        for (int i11 = 0; i11 < 8; i11 += 2) {
            double dSqrt = Math.sqrt(Math.pow(f10 - this.f69297e[i11], 2.0d) + Math.pow(f11 - this.f69297e[i11 + 1], 2.0d));
            if (dSqrt < d10) {
                i10 = i11 / 2;
                d10 = dSqrt;
            }
        }
        if (this.f69313u == 1 && i10 < 0 && this.f69293a.contains(f10, f11)) {
            return 4;
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public void m66707g() {
    }

    public RectF getCropViewRect() {
        return this.f69293a;
    }

    public int getFreestyleCropMode() {
        return this.f69313u;
    }

    public InterfaceC13395d getOverlayViewChangeListener() {
        return this.f69291E;
    }

    /* JADX INFO: renamed from: h */
    public final void m66708h(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_frame_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_frame_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_frame_color, getResources().getColor(R$color.ucrop_color_default_crop_frame));
        this.f69311s.setStrokeWidth(dimensionPixelSize);
        this.f69311s.setColor(color);
        Paint paint = this.f69311s;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f69312t.setStrokeWidth(dimensionPixelSize * 3);
        this.f69312t.setColor(color);
        this.f69312t.setStyle(style);
    }

    /* JADX INFO: renamed from: i */
    public final void m66709i(TypedArray typedArray) {
        int dimensionPixelSize = typedArray.getDimensionPixelSize(R$styleable.ucrop_UCropView_ucrop_grid_stroke_size, getResources().getDimensionPixelSize(R$dimen.ucrop_default_crop_grid_stoke_width));
        int color = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_grid_color, getResources().getColor(R$color.ucrop_color_default_crop_grid));
        this.f69310r.setStrokeWidth(dimensionPixelSize);
        this.f69310r.setColor(color);
        this.f69299g = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_row_count, 2);
        this.f69300h = typedArray.getInt(R$styleable.ucrop_UCropView_ucrop_grid_column_count, 2);
    }

    /* JADX INFO: renamed from: j */
    public boolean m66710j() {
        return this.f69289C;
    }

    /* JADX INFO: renamed from: k */
    public void m66711k(TypedArray typedArray) {
        this.f69305m = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_circle_dimmed_layer, false);
        this.f69306n = typedArray.getColor(R$styleable.ucrop_UCropView_ucrop_dimmed_color, getResources().getColor(R$color.ucrop_color_default_dimmed));
        this.f69309q.setColor(this.f69307o);
        this.f69309q.setStyle(Paint.Style.STROKE);
        this.f69309q.setStrokeWidth(this.f69288B);
        m66708h(typedArray);
        this.f69303k = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_frame, true);
        m66709i(typedArray);
        this.f69304l = typedArray.getBoolean(R$styleable.ucrop_UCropView_ucrop_show_grid, true);
    }

    /* JADX INFO: renamed from: l */
    public void m66712l() {
        int i10 = this.f69295c;
        float f10 = this.f69301i;
        int i11 = (int) (i10 / f10);
        int i12 = this.f69296d;
        RectF rectF = this.f69293a;
        if (i11 > i12) {
            int i13 = (int) (i12 * f10);
            int i14 = (i10 - i13) / 2;
            rectF.set(getPaddingLeft() + i14, getPaddingTop(), getPaddingLeft() + i13 + i14, getPaddingTop() + this.f69296d);
        } else {
            int i15 = (i12 - i11) / 2;
            rectF.set(getPaddingLeft(), getPaddingTop() + i15, getPaddingLeft() + this.f69295c, getPaddingTop() + i11 + i15);
        }
        InterfaceC13395d interfaceC13395d = this.f69291E;
        if (interfaceC13395d != null) {
            interfaceC13395d.mo66731b(this.f69293a);
        }
        m66715o();
    }

    /* JADX INFO: renamed from: m */
    public final void m66713m() {
        Point point = new Point((getRight() + getLeft()) / 2, (getTop() + getBottom()) / 2);
        int iCenterY = (int) (point.y - this.f69293a.centerY());
        int iCenterX = (int) (point.x - this.f69293a.centerX());
        RectF rectF = new RectF(this.f69293a);
        Log.d("pisa", "pre" + this.f69293a);
        RectF rectF2 = new RectF(this.f69293a);
        rectF2.offset((float) iCenterX, (float) iCenterY);
        Log.d("pisa", "after" + rectF2);
        ValueAnimator valueAnimator = this.f69290D;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
        this.f69290D = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f69290D.setInterpolator(new OvershootInterpolator());
        this.f69290D.addUpdateListener(new C12164a(iCenterX, iCenterY, rectF));
        this.f69290D.addListener(new C12165b());
        this.f69290D.start();
    }

    /* JADX INFO: renamed from: n */
    public final void m66714n(float f10, float f11) {
        this.f69294b.set(this.f69293a);
        int i10 = this.f69316x;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            this.f69294b.offset(f10 - this.f69314v, f11 - this.f69315w);
                            if (this.f69294b.left <= getLeft() || this.f69294b.top <= getTop() || this.f69294b.right >= getRight() || this.f69294b.bottom >= getBottom()) {
                                return;
                            }
                            this.f69293a.set(this.f69294b);
                            m66715o();
                            postInvalidate();
                            return;
                        }
                    } else if (m66710j()) {
                        RectF rectF = this.f69294b;
                        RectF rectF2 = this.f69293a;
                        rectF.set(f10, rectF2.top, rectF2.right, f11);
                    }
                } else if (m66710j()) {
                    RectF rectF3 = this.f69294b;
                    RectF rectF4 = this.f69293a;
                    rectF3.set(rectF4.left, rectF4.top, f10, f11);
                }
            } else if (m66710j()) {
                RectF rectF5 = this.f69294b;
                RectF rectF6 = this.f69293a;
                rectF5.set(rectF6.left, f11, f10, rectF6.bottom);
            }
        } else if (m66710j()) {
            RectF rectF7 = this.f69294b;
            RectF rectF8 = this.f69293a;
            rectF7.set(f10, f11, rectF8.right, rectF8.bottom);
        }
        boolean z10 = this.f69294b.height() >= ((float) this.f69318z);
        boolean z11 = this.f69294b.width() >= ((float) this.f69318z);
        RectF rectF9 = this.f69293a;
        rectF9.set(z11 ? this.f69294b.left : rectF9.left, z10 ? this.f69294b.top : rectF9.top, z11 ? this.f69294b.right : rectF9.right, z10 ? this.f69294b.bottom : rectF9.bottom);
        if (z10 || z11) {
            m66715o();
            postInvalidate();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m66715o() {
        this.f69297e = C14641h.m76231b(this.f69293a);
        this.f69298f = C14641h.m76230a(this.f69293a);
        this.f69302j = null;
        this.f69308p.reset();
        this.f69308p.addCircle(this.f69293a.centerX(), this.f69293a.centerY(), Math.min(this.f69293a.width(), this.f69293a.height()) / 2.0f, Path.Direction.CW);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m66705e(canvas);
        m66704d(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            this.f69295c = width - paddingLeft;
            this.f69296d = height - paddingTop;
            if (this.f69292F) {
                this.f69292F = false;
                setTargetAspectRatio(this.f69301i);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10 = false;
        if (!this.f69293a.isEmpty() && this.f69313u != 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            if ((motionEvent.getAction() & 255) == 0) {
                ValueAnimator valueAnimator = this.f69290D;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                int iM66706f = m66706f(x10, y10);
                this.f69316x = iM66706f;
                if (iM66706f != -1 && iM66706f != 4) {
                    z10 = true;
                }
                if (!z10) {
                    this.f69314v = -1.0f;
                    this.f69315w = -1.0f;
                    return z10;
                }
                if (this.f69314v < LlmConfig.TEMPERATURE_MIN) {
                    this.f69314v = x10;
                    this.f69315w = y10;
                }
                return z10;
            }
            if ((motionEvent.getAction() & 255) == 2 && motionEvent.getPointerCount() == 1 && this.f69316x != -1) {
                float fMin = Math.min(Math.max(x10, getPaddingLeft()), getWidth() - getPaddingRight());
                float fMin2 = Math.min(Math.max(y10, getPaddingTop()), getHeight() - getPaddingBottom());
                m66714n(fMin, fMin2);
                this.f69314v = fMin;
                this.f69315w = fMin2;
                return true;
            }
            if ((motionEvent.getAction() & 255) == 1) {
                this.f69314v = -1.0f;
                this.f69315w = -1.0f;
                this.f69316x = -1;
                InterfaceC13395d interfaceC13395d = this.f69291E;
                if (interfaceC13395d != null) {
                    interfaceC13395d.mo66731b(this.f69293a);
                }
                m66713m();
            }
        }
        return false;
    }

    public void setCircleDimmedLayer(boolean z10) {
        this.f69305m = z10;
    }

    public void setCropFrameColor(int i10) {
        this.f69311s.setColor(i10);
    }

    public void setCropFrameStrokeWidth(int i10) {
        this.f69311s.setStrokeWidth(i10);
    }

    public void setCropGridColor(int i10) {
        this.f69310r.setColor(i10);
    }

    public void setCropGridColumnCount(int i10) {
        this.f69300h = i10;
        this.f69302j = null;
    }

    public void setCropGridRowCount(int i10) {
        this.f69299g = i10;
        this.f69302j = null;
    }

    public void setCropGridStrokeWidth(int i10) {
        this.f69310r.setStrokeWidth(i10);
    }

    public void setDimmedBorderColor(int i10) {
        this.f69307o = i10;
        Paint paint = this.f69309q;
        if (paint != null) {
            paint.setColor(i10);
        }
    }

    public void setDimmedColor(int i10) {
        this.f69306n = i10;
    }

    public void setDimmedStrokeWidth(int i10) {
        this.f69288B = i10;
        Paint paint = this.f69309q;
        if (paint != null) {
            paint.setStrokeWidth(i10);
        }
    }

    public void setDragFrame(boolean z10) {
        this.f69289C = z10;
    }

    @Deprecated
    public void setFreestyleCropEnabled(boolean z10) {
        this.f69313u = z10 ? 1 : 0;
    }

    public void setFreestyleCropMode(int i10) {
        this.f69313u = i10;
        postInvalidate();
    }

    public void setOverlayViewChangeListener(InterfaceC13395d interfaceC13395d) {
        this.f69291E = interfaceC13395d;
    }

    public void setShowCropFrame(boolean z10) {
        this.f69303k = z10;
    }

    public void setShowCropGrid(boolean z10) {
        this.f69304l = z10;
    }

    public void setTargetAspectRatio(float f10) {
        this.f69301i = f10;
        if (this.f69295c <= 0) {
            this.f69292F = true;
        } else {
            m66712l();
            postInvalidate();
        }
    }

    public OverlayView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
