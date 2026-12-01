package com.zijun.zrun.p266ui.view;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.StepDayChart;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p613rn.C18192b;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20803r;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class StepDayChart extends View {

    /* JADX INFO: renamed from: A */
    public final Point f72932A;

    /* JADX INFO: renamed from: B */
    public float f72933B;

    /* JADX INFO: renamed from: C */
    public float f72934C;

    /* JADX INFO: renamed from: D */
    public boolean f72935D;

    /* JADX INFO: renamed from: E */
    public final float f72936E;

    /* JADX INFO: renamed from: F */
    public float f72937F;

    /* JADX INFO: renamed from: G */
    public float f72938G;

    /* JADX INFO: renamed from: H */
    public float f72939H;

    /* JADX INFO: renamed from: I */
    public float f72940I;

    /* JADX INFO: renamed from: J */
    public float f72941J;

    /* JADX INFO: renamed from: K */
    public int f72942K;

    /* JADX INFO: renamed from: L */
    public int f72943L;

    /* JADX INFO: renamed from: M */
    public int f72944M;

    /* JADX INFO: renamed from: N */
    public InterfaceC16571p<? super Integer, ? super Integer, C20221e0> f72945N;

    /* JADX INFO: renamed from: O */
    public InterfaceC16567l<? super Boolean, C20221e0> f72946O;

    /* JADX INFO: renamed from: a */
    public float f72947a;

    /* JADX INFO: renamed from: b */
    public float f72948b;

    /* JADX INFO: renamed from: c */
    public String[] f72949c;

    /* JADX INFO: renamed from: d */
    public List<Integer> f72950d;

    /* JADX INFO: renamed from: e */
    public Paint f72951e;

    /* JADX INFO: renamed from: f */
    public Paint f72952f;

    /* JADX INFO: renamed from: g */
    public Paint f72953g;

    /* JADX INFO: renamed from: h */
    public Paint f72954h;

    /* JADX INFO: renamed from: i */
    public Paint f72955i;

    /* JADX INFO: renamed from: j */
    public Paint f72956j;

    /* JADX INFO: renamed from: k */
    public Paint f72957k;

    /* JADX INFO: renamed from: l */
    public Paint f72958l;

    /* JADX INFO: renamed from: m */
    public int f72959m;

    /* JADX INFO: renamed from: n */
    public long f72960n;

    /* JADX INFO: renamed from: o */
    public ValueAnimator f72961o;

    /* JADX INFO: renamed from: p */
    public float f72962p;

    /* JADX INFO: renamed from: q */
    public float f72963q;

    /* JADX INFO: renamed from: r */
    public Path f72964r;

    /* JADX INFO: renamed from: s */
    public final float f72965s;

    /* JADX INFO: renamed from: t */
    public final Point f72966t;

    /* JADX INFO: renamed from: u */
    public final Point f72967u;

    /* JADX INFO: renamed from: v */
    public final Point f72968v;

    /* JADX INFO: renamed from: w */
    public final Point f72969w;

    /* JADX INFO: renamed from: x */
    public Point f72970x;

    /* JADX INFO: renamed from: y */
    public final Point f72971y;

    /* JADX INFO: renamed from: z */
    public final Point f72972z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDayChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f72949c = new String[]{"00:00", "06:00", "12:00", "18:00", "00:00"};
        this.f72950d = new ArrayList();
        this.f72960n = 500L;
        this.f72965s = C21307o.m99311b(12.0f);
        this.f72966t = new Point();
        this.f72967u = new Point();
        this.f72968v = new Point();
        this.f72969w = new Point();
        this.f72970x = new Point();
        this.f72971y = new Point();
        this.f72972z = new Point();
        this.f72932A = new Point();
        setLayerType(1, null);
        this.f72964r = new Path();
        m69675h();
        this.f72936E = C21307o.m99311b(20.0f);
        this.f72942K = -1;
        this.f72943L = 1;
    }

    /* JADX INFO: renamed from: a */
    public static void m69668a(StepDayChart stepDayChart, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        stepDayChart.f72962p = ((Float) animatedValue).floatValue();
        stepDayChart.postInvalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m69669b(Canvas canvas) {
        float f10 = 3;
        float f11 = 8;
        this.f72966t.set((int) (this.f72963q - (this.f72965s * f10)), (int) (this.f72939H * f11));
        Point point = this.f72967u;
        int i10 = (int) this.f72963q;
        float f12 = this.f72939H * f11;
        float f13 = this.f72965s;
        float f14 = 4;
        point.set(i10, (int) ((f12 - f13) - (f13 / f14)));
        this.f72970x = this.f72967u;
        this.f72971y.set((int) (this.f72963q + (this.f72965s * f10)), (int) (this.f72939H * f11));
        Point point2 = this.f72968v;
        Point point3 = this.f72966t;
        float f15 = point3.x;
        float f16 = this.f72965s;
        point2.set((int) (f15 + f16 + (f16 / f14)), point3.y);
        Point point4 = this.f72969w;
        Point point5 = this.f72967u;
        float f17 = point5.x;
        float f18 = this.f72965s;
        float f19 = 2;
        point4.set((int) ((f17 - (f18 * f19)) + f18), point5.y);
        Point point6 = this.f72972z;
        Point point7 = this.f72970x;
        float f20 = point7.x;
        float f21 = this.f72965s;
        point6.set((int) ((f20 + (f19 * f21)) - f21), point7.y);
        Point point8 = this.f72932A;
        Point point9 = this.f72971y;
        float f22 = point9.x;
        float f23 = this.f72965s;
        point8.set((int) ((f22 - f23) - (f23 / f14)), point9.y);
        this.f72964r.reset();
        this.f72964r.moveTo(LlmConfig.TEMPERATURE_MIN, this.f72939H * f11);
        Path path = this.f72964r;
        Point point10 = this.f72966t;
        path.lineTo(point10.x, point10.y);
        Path path2 = this.f72964r;
        Point point11 = this.f72968v;
        float f24 = point11.x;
        float f25 = point11.y;
        Point point12 = this.f72969w;
        float f26 = point12.x;
        float f27 = point12.y;
        Point point13 = this.f72967u;
        path2.cubicTo(f24, f25, f26, f27, point13.x, point13.y);
        Path path3 = this.f72964r;
        Point point14 = this.f72972z;
        float f28 = point14.x;
        float f29 = point14.y;
        Point point15 = this.f72932A;
        float f30 = point15.x;
        float f31 = point15.y;
        Point point16 = this.f72971y;
        path3.cubicTo(f28, f29, f30, f31, point16.x, point16.y);
        this.f72964r.lineTo(this.f72947a, this.f72939H * f11);
        this.f72964r.lineTo(this.f72947a, this.f72948b);
        this.f72964r.lineTo(LlmConfig.TEMPERATURE_MIN, this.f72948b);
        this.f72964r.close();
        Path path4 = this.f72964r;
        Paint paint = this.f72958l;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintBessel");
            paint = null;
        }
        canvas.drawPath(path4, paint);
        float f32 = this.f72963q;
        float f33 = (this.f72939H * f11) + 5.0f;
        float f34 = this.f72965s;
        Paint paint3 = this.f72957k;
        if (paint3 == null) {
            C15526s.m79949m("paintRound");
        } else {
            paint2 = paint3;
        }
        canvas.drawCircle(f32, f33, f34, paint2);
    }

    /* JADX INFO: renamed from: c */
    public final void m69670c(Canvas canvas, int i10) {
        Paint paint = this.f72955i;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintDataText");
            paint = null;
        }
        float fMeasureText = paint.measureText(i10 + getContext().getString(R.string.common_step));
        String str = i10 + getContext().getString(R.string.common_step);
        float f10 = 2;
        float f11 = (this.f72947a / f10) + (fMeasureText / f10);
        float f12 = this.f72939H;
        Paint paint3 = this.f72955i;
        if (paint3 == null) {
            C15526s.m79949m("paintDataText");
        } else {
            paint2 = paint3;
        }
        canvas.drawText(str, f11, f12, paint2);
    }

    /* JADX INFO: renamed from: d */
    public final void m69671d(Canvas canvas) {
        Paint paint;
        float f10 = this.f72963q;
        float f11 = this.f72939H;
        float f12 = 8;
        LinearGradient linearGradient = new LinearGradient(f10, f11, f10, f11 * f12, new int[]{getContext().getColor(R.color.white), Color.parseColor("#FF8145"), getContext().getColor(R.color.white)}, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = this.f72952f;
        if (paint2 == null) {
            C15526s.m79949m("paintGradientLine");
            paint2 = null;
        }
        paint2.setShader(linearGradient);
        float f13 = this.f72939H;
        if (f13 > LlmConfig.TEMPERATURE_MIN) {
            float f14 = this.f72963q;
            float f15 = f13 * f12;
            Paint paint3 = this.f72952f;
            if (paint3 == null) {
                C15526s.m79949m("paintGradientLine");
                paint = null;
            } else {
                paint = paint3;
            }
            canvas.drawLine(f14, f13, f14, f15, paint);
        }
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: e */
    public final void m69672e(Canvas canvas) {
        Paint paint;
        int i10 = 0;
        for (Object obj : this.f72950d) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            int iIntValue = ((Number) obj).intValue();
            float f10 = this.f72963q;
            float f11 = this.f72937F;
            float f12 = this.f72940I;
            float f13 = i10;
            float f14 = 2;
            if (f10 >= (f12 * f13) + f11 + (f12 / f14) || f10 <= (f11 + (f12 * f13)) - (f12 / f14)) {
                Paint paint2 = this.f72956j;
                if (paint2 == null) {
                    C15526s.m79949m("paintPillar");
                    paint2 = null;
                }
                paint2.setColor(getContext().getColor(R.color.blue_7fbeff));
            } else {
                Paint paint3 = this.f72956j;
                if (paint3 == null) {
                    C15526s.m79949m("paintPillar");
                    paint3 = null;
                }
                paint3.setColor(getContext().getColor(R.color.blue_007dff));
                if (this.f72942K != i10) {
                    this.f72942K = i10;
                    InterfaceC16571p<? super Integer, ? super Integer, C20221e0> interfaceC16571p = this.f72945N;
                    if (interfaceC16571p != null) {
                        interfaceC16571p.invoke(Integer.valueOf(i10), Integer.valueOf(iIntValue));
                    }
                }
                m69670c(canvas, iIntValue);
            }
            if (iIntValue > 0) {
                float f15 = this.f72937F;
                float f16 = this.f72940I;
                float f17 = this.f72939H;
                RectF rectF = new RectF(((f16 * f13) + f15) - 15.0f, (f14 * f17) + (4.0f * f17 * (1 - ((iIntValue / this.f72943L) * this.f72962p))), f15 + (f16 * f13) + 15.0f, f17 * 6);
                Paint paint4 = this.f72956j;
                if (paint4 == null) {
                    C15526s.m79949m("paintPillar");
                    paint = null;
                } else {
                    paint = paint4;
                }
                canvas.drawRoundRect(rectF, 20.0f, 20.0f, paint);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m69673f(Canvas canvas) {
        String[] strArr = this.f72949c;
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            int i12 = i11 + 1;
            float f10 = this.f72937F + (this.f72941J * i11);
            float fAbs = Math.abs(f10 - this.f72963q);
            float fM99311b = (this.f72939H * 8) - C21307o.m99311b(10.0f);
            float f11 = this.f72941J / 2;
            Paint paint = this.f72953g;
            Paint paint2 = null;
            if (fAbs < f11) {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                fM99311b -= C21307o.m99311b(10.0f) * (1 - (fAbs / this.f72941J));
            } else {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT);
            }
            Paint paint3 = this.f72953g;
            if (paint3 == null) {
                C15526s.m79949m("paintXText");
            } else {
                paint2 = paint3;
            }
            canvas.drawText(str, f10, fM99311b, paint2);
            i10++;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m69674g(Canvas canvas) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        float f10 = this.f72939H;
        float f11 = (2 * f10) + (f10 * 4.0f * (1 - (this.f72944M / this.f72943L)));
        int i10 = 0;
        while (true) {
            paint = null;
            if (i10 >= 5) {
                break;
            }
            float f12 = this.f72936E;
            float f13 = this.f72939H;
            float f14 = i10 + 2;
            float f15 = f13 * f14;
            float f16 = this.f72947a - f12;
            float f17 = f13 * f14;
            Paint paint4 = this.f72951e;
            if (paint4 == null) {
                C15526s.m79949m("paintLine");
                paint3 = null;
            } else {
                paint3 = paint4;
            }
            canvas.drawLine(f12, f15, f16, f17, paint3);
            Paint paint5 = this.f72954h;
            if (paint5 == null) {
                C15526s.m79949m("paintYText");
                paint5 = null;
            }
            paint5.setColor(getContext().getColor(R.color.secondary_666666_808080));
            if (Math.abs(f11 - (this.f72939H * f14)) > 25.0f) {
                int i11 = this.f72943L;
                String strValueOf = String.valueOf(i11 - ((i11 / 4) * i10));
                float f18 = this.f72947a - this.f72936E;
                float f19 = (this.f72939H * f14) - 10.0f;
                Paint paint6 = this.f72954h;
                if (paint6 == null) {
                    C15526s.m79949m("paintYText");
                } else {
                    paint = paint6;
                }
                canvas.drawText(strValueOf, f18, f19, paint);
            }
            i10++;
        }
        if (this.f72944M > 0) {
            Paint paint7 = this.f72956j;
            if (paint7 == null) {
                C15526s.m79949m("paintPillar");
                paint7 = null;
            }
            paint7.setColor(getContext().getColor(R.color.blue_7fbeff));
            float f20 = this.f72936E;
            float f21 = this.f72947a - f20;
            Paint paint8 = this.f72956j;
            if (paint8 == null) {
                C15526s.m79949m("paintPillar");
                paint2 = null;
            } else {
                paint2 = paint8;
            }
            canvas.drawLine(f20, f11, f21, f11, paint2);
            Paint paint9 = this.f72954h;
            if (paint9 == null) {
                C15526s.m79949m("paintYText");
                paint9 = null;
            }
            paint9.setColor(getContext().getColor(R.color.blue_7fbeff));
            String strValueOf2 = String.valueOf(this.f72944M);
            float f22 = this.f72947a - this.f72936E;
            float f23 = f11 - 10.0f;
            Paint paint10 = this.f72954h;
            if (paint10 == null) {
                C15526s.m79949m("paintYText");
            } else {
                paint = paint10;
            }
            canvas.drawText(strValueOf2, f22, f23, paint);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m69675h() {
        Paint paint = new Paint();
        this.f72951e = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f72951e;
        Paint paint3 = null;
        if (paint2 == null) {
            C15526s.m79949m("paintLine");
            paint2 = null;
        }
        paint2.setStrokeWidth(1.0f);
        Paint paint4 = this.f72951e;
        if (paint4 == null) {
            C15526s.m79949m("paintLine");
            paint4 = null;
        }
        paint4.setColor(getContext().getColor(R.color.e6e6e6_2e2e2e));
        Paint paint5 = new Paint();
        this.f72952f = paint5;
        paint5.setStyle(style);
        Paint paint6 = this.f72952f;
        if (paint6 == null) {
            C15526s.m79949m("paintGradientLine");
            paint6 = null;
        }
        paint6.setStrokeWidth(2.0f);
        Paint paint7 = new Paint();
        this.f72953g = paint7;
        paint7.setAntiAlias(true);
        Paint paint8 = this.f72953g;
        if (paint8 == null) {
            C15526s.m79949m("paintXText");
            paint8 = null;
        }
        paint8.setStrokeWidth(1.0f);
        Paint paint9 = this.f72953g;
        if (paint9 == null) {
            C15526s.m79949m("paintXText");
            paint9 = null;
        }
        paint9.setTextSize(C21307o.m99312c(12.0f));
        Paint paint10 = this.f72953g;
        if (paint10 == null) {
            C15526s.m79949m("paintXText");
            paint10 = null;
        }
        paint10.setTextAlign(Paint.Align.CENTER);
        Paint paint11 = this.f72953g;
        if (paint11 == null) {
            C15526s.m79949m("paintXText");
            paint11 = null;
        }
        paint11.setColor(getContext().getColor(R.color.font_color_2));
        Paint paint12 = new Paint();
        this.f72954h = paint12;
        paint12.setAntiAlias(true);
        Paint paint13 = this.f72954h;
        if (paint13 == null) {
            C15526s.m79949m("paintYText");
            paint13 = null;
        }
        paint13.setTextSize(C21307o.m99312c(12.0f));
        Paint paint14 = this.f72954h;
        if (paint14 == null) {
            C15526s.m79949m("paintYText");
            paint14 = null;
        }
        paint14.setStrokeWidth(1.0f);
        Paint paint15 = this.f72954h;
        if (paint15 == null) {
            C15526s.m79949m("paintYText");
            paint15 = null;
        }
        Paint.Align align = Paint.Align.RIGHT;
        paint15.setTextAlign(align);
        Paint paint16 = this.f72954h;
        if (paint16 == null) {
            C15526s.m79949m("paintYText");
            paint16 = null;
        }
        paint16.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint17 = new Paint();
        this.f72955i = paint17;
        paint17.setAntiAlias(true);
        Paint paint18 = this.f72955i;
        if (paint18 == null) {
            C15526s.m79949m("paintDataText");
            paint18 = null;
        }
        paint18.setTextSize(C21307o.m99312c(20.0f));
        Paint paint19 = this.f72955i;
        if (paint19 == null) {
            C15526s.m79949m("paintDataText");
            paint19 = null;
        }
        paint19.setStrokeWidth(1.0f);
        Paint paint20 = this.f72955i;
        if (paint20 == null) {
            C15526s.m79949m("paintDataText");
            paint20 = null;
        }
        paint20.setTextAlign(align);
        Paint paint21 = this.f72955i;
        if (paint21 == null) {
            C15526s.m79949m("paintDataText");
            paint21 = null;
        }
        paint21.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint22 = new Paint();
        this.f72956j = paint22;
        Paint.Style style2 = Paint.Style.FILL;
        paint22.setStyle(style2);
        Paint paint23 = this.f72956j;
        if (paint23 == null) {
            C15526s.m79949m("paintPillar");
            paint23 = null;
        }
        paint23.setAntiAlias(true);
        Paint paint24 = this.f72956j;
        if (paint24 == null) {
            C15526s.m79949m("paintPillar");
            paint24 = null;
        }
        paint24.setColor(getContext().getColor(R.color.blue_7fbeff));
        Paint paint25 = new Paint();
        this.f72957k = paint25;
        paint25.setStyle(style2);
        Paint paint26 = this.f72957k;
        if (paint26 == null) {
            C15526s.m79949m("paintRound");
            paint26 = null;
        }
        paint26.setAntiAlias(true);
        Paint paint27 = this.f72957k;
        if (paint27 == null) {
            C15526s.m79949m("paintRound");
            paint27 = null;
        }
        paint27.setColor(getContext().getColor(R.color.ffffff_6e6e6e));
        Paint paint28 = new Paint();
        this.f72958l = paint28;
        paint28.setStyle(style2);
        Paint paint29 = this.f72958l;
        if (paint29 == null) {
            C15526s.m79949m("paintBessel");
            paint29 = null;
        }
        paint29.setAntiAlias(true);
        Paint paint30 = this.f72958l;
        if (paint30 == null) {
            C15526s.m79949m("paintBessel");
        } else {
            paint3 = paint30;
        }
        paint3.setColor(getContext().getColor(R.color.f2f2f2_1d1d1d));
    }

    /* JADX INFO: renamed from: i */
    public final StepDayChart m69676i(InterfaceC16567l<? super Boolean, C20221e0> interfaceC16567l) {
        interfaceC16567l.getClass();
        this.f72946O = interfaceC16567l;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final StepDayChart m69677j(InterfaceC16571p<? super Integer, ? super Integer, C20221e0> interfaceC16571p) {
        interfaceC16571p.getClass();
        this.f72945N = interfaceC16571p;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public final StepDayChart m69678k(List<Integer> list, int i10, int i11) {
        list.getClass();
        this.f72944M = i10;
        this.f72959m = i11;
        this.f72950d.clear();
        this.f72950d.addAll(list);
        this.f72963q = (this.f72940I * (i11 - 1)) + this.f72937F;
        Integer num = (Integer) C20771a0.m97546l0(this.f72950d);
        int iIntValue = ((num != null ? num.intValue() : 4) / 4) + 1;
        int i12 = Integer.parseInt(String.valueOf(iIntValue).substring(0, 1)) + 1;
        switch (String.valueOf(iIntValue).length()) {
            case 1:
                switch (iIntValue) {
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        iIntValue = (iIntValue != 3 && iIntValue != 4) ? 10 : 5;
                        break;
                }
                break;
            case 2:
                iIntValue = i12 * 10;
                break;
            case 3:
                iIntValue = i12 * 100;
                break;
            case 4:
                iIntValue = i12 * 1000;
                break;
            case 5:
                iIntValue = i12 * 10000;
                break;
            case 6:
                iIntValue = ComplexPt.TEN_THOUSAND * i12;
                break;
        }
        this.f72943L = iIntValue * 4;
        m69679l();
        return this;
    }

    /* JADX INFO: renamed from: l */
    public final void m69679l() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C18192b(), Float.valueOf(LlmConfig.TEMPERATURE_MIN), Float.valueOf(1.0f));
        this.f72961o = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator = this.f72961o;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rn.g
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    StepDayChart.m69668a(this.f93311a, valueAnimator2);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.f72961o;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(this.f72960n);
        }
        ValueAnimator valueAnimator3 = this.f72961o;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        m69674g(canvas);
        m69671d(canvas);
        m69672e(canvas);
        m69669b(canvas);
        m69673f(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f72947a = getWidth();
        float height = getHeight();
        this.f72948b = height;
        this.f72939H = height / 9.0f;
        float f10 = this.f72936E;
        Paint paint = this.f72953g;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintXText");
            paint = null;
        }
        this.f72937F = f10 + paint.measureText(this.f72949c[0]);
        float f11 = this.f72947a - this.f72936E;
        Paint paint3 = this.f72954h;
        if (paint3 == null) {
            C15526s.m79949m("paintYText");
        } else {
            paint2 = paint3;
        }
        float fMeasureText = f11 - (paint2.measureText(this.f72949c[0]) * 2.5f);
        this.f72938G = fMeasureText;
        float size = (fMeasureText - this.f72937F) / (this.f72950d.size() - 1);
        this.f72940I = size;
        this.f72941J = 6 * size;
        this.f72963q = (size * (this.f72959m - 1)) + this.f72937F;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        boolean z10 = false;
        int i10 = 0;
        int i11 = 0;
        z10 = false;
        if (action == 0) {
            this.f72933B = motionEvent.getX();
            this.f72934C = motionEvent.getY();
            if (Math.abs(motionEvent.getX() - this.f72963q) < 60.0f && Math.abs(motionEvent.getY() - (this.f72939H * 8)) < 60.0f) {
                z10 = true;
            }
            this.f72935D = z10;
        } else if (action != 1) {
            if (action == 2 && Math.abs(motionEvent.getY() - this.f72934C) < Math.abs(motionEvent.getX() - this.f72933B) && this.f72935D) {
                this.f72963q = motionEvent.getX();
                invalidate();
            }
        } else if (this.f72935D) {
            float f10 = this.f72963q;
            float f11 = this.f72937F;
            if (f10 < f11) {
                this.f72963q = f11;
                invalidate();
            }
            float f12 = this.f72963q;
            float f13 = this.f72938G;
            if (f12 > f13) {
                this.f72963q = f13;
                invalidate();
            }
            for (Object obj : this.f72950d) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                ((Number) obj).intValue();
                float f14 = this.f72937F + (this.f72940I * i10);
                if (Math.abs(f14 - this.f72963q) < this.f72940I / 2) {
                    this.f72963q = f14;
                    invalidate();
                }
                i10 = i12;
            }
        } else if (Math.abs(motionEvent.getX() - this.f72933B) > this.f72940I) {
            InterfaceC16567l<? super Boolean, C20221e0> interfaceC16567l = this.f72946O;
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(Boolean.valueOf(motionEvent.getX() > this.f72933B));
            }
        } else {
            for (Object obj2 : this.f72950d) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    C20803r.m97734u();
                }
                ((Number) obj2).intValue();
                float f15 = this.f72937F + (this.f72940I * i11);
                if (Math.abs(f15 - motionEvent.getX()) < this.f72940I) {
                    this.f72963q = f15;
                    invalidate();
                }
                i11 = i13;
            }
        }
        return true;
    }
}
