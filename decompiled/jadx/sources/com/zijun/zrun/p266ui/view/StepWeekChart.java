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
import com.zijun.zrun.p266ui.view.StepWeekChart;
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
public final class StepWeekChart extends View {

    /* JADX INFO: renamed from: A */
    public float f73013A;

    /* JADX INFO: renamed from: B */
    public float f73014B;

    /* JADX INFO: renamed from: C */
    public boolean f73015C;

    /* JADX INFO: renamed from: D */
    public final float f73016D;

    /* JADX INFO: renamed from: E */
    public float f73017E;

    /* JADX INFO: renamed from: F */
    public float f73018F;

    /* JADX INFO: renamed from: G */
    public float f73019G;

    /* JADX INFO: renamed from: H */
    public float f73020H;

    /* JADX INFO: renamed from: I */
    public int f73021I;

    /* JADX INFO: renamed from: J */
    public String f73022J;

    /* JADX INFO: renamed from: K */
    public int f73023K;

    /* JADX INFO: renamed from: L */
    public int f73024L;

    /* JADX INFO: renamed from: M */
    public InterfaceC16571p<? super Integer, ? super Integer, C20221e0> f73025M;

    /* JADX INFO: renamed from: N */
    public InterfaceC16567l<? super Boolean, C20221e0> f73026N;

    /* JADX INFO: renamed from: a */
    public float f73027a;

    /* JADX INFO: renamed from: b */
    public float f73028b;

    /* JADX INFO: renamed from: c */
    public String[] f73029c;

    /* JADX INFO: renamed from: d */
    public List<Integer> f73030d;

    /* JADX INFO: renamed from: e */
    public Paint f73031e;

    /* JADX INFO: renamed from: f */
    public Paint f73032f;

    /* JADX INFO: renamed from: g */
    public Paint f73033g;

    /* JADX INFO: renamed from: h */
    public Paint f73034h;

    /* JADX INFO: renamed from: i */
    public Paint f73035i;

    /* JADX INFO: renamed from: j */
    public Paint f73036j;

    /* JADX INFO: renamed from: k */
    public Paint f73037k;

    /* JADX INFO: renamed from: l */
    public Paint f73038l;

    /* JADX INFO: renamed from: m */
    public long f73039m;

    /* JADX INFO: renamed from: n */
    public ValueAnimator f73040n;

    /* JADX INFO: renamed from: o */
    public float f73041o;

    /* JADX INFO: renamed from: p */
    public float f73042p;

    /* JADX INFO: renamed from: q */
    public Path f73043q;

    /* JADX INFO: renamed from: r */
    public final float f73044r;

    /* JADX INFO: renamed from: s */
    public final Point f73045s;

    /* JADX INFO: renamed from: t */
    public final Point f73046t;

    /* JADX INFO: renamed from: u */
    public final Point f73047u;

    /* JADX INFO: renamed from: v */
    public final Point f73048v;

    /* JADX INFO: renamed from: w */
    public Point f73049w;

    /* JADX INFO: renamed from: x */
    public final Point f73050x;

    /* JADX INFO: renamed from: y */
    public final Point f73051y;

    /* JADX INFO: renamed from: z */
    public final Point f73052z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepWeekChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        String string = context.getString(R.string.mon);
        string.getClass();
        String string2 = context.getString(R.string.tue);
        string2.getClass();
        String string3 = context.getString(R.string.wed);
        string3.getClass();
        String string4 = context.getString(R.string.thu);
        string4.getClass();
        String string5 = context.getString(R.string.fri);
        string5.getClass();
        String string6 = context.getString(R.string.sat);
        string6.getClass();
        String string7 = context.getString(R.string.sun);
        string7.getClass();
        this.f73029c = new String[]{string, string2, string3, string4, string5, string6, string7};
        this.f73030d = C20803r.m97730q(0, 0, 0, 0, 0, 0, 0);
        this.f73039m = 500L;
        this.f73044r = C21307o.m99311b(12.0f);
        this.f73045s = new Point();
        this.f73046t = new Point();
        this.f73047u = new Point();
        this.f73048v = new Point();
        this.f73049w = new Point();
        this.f73050x = new Point();
        this.f73051y = new Point();
        this.f73052z = new Point();
        setLayerType(1, null);
        this.f73043q = new Path();
        m69697h();
        this.f73016D = C21307o.m99311b(20.0f);
        this.f73021I = 1;
        this.f73022J = "";
    }

    /* JADX INFO: renamed from: a */
    public static void m69690a(StepWeekChart stepWeekChart, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        stepWeekChart.f73041o = ((Float) animatedValue).floatValue();
        stepWeekChart.postInvalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m69691b(Canvas canvas) {
        float f10 = 3;
        float f11 = 8;
        this.f73045s.set((int) (this.f73042p - (this.f73044r * f10)), (int) (this.f73019G * f11));
        Point point = this.f73046t;
        int i10 = (int) this.f73042p;
        float f12 = this.f73019G * f11;
        float f13 = this.f73044r;
        float f14 = 4;
        point.set(i10, (int) ((f12 - f13) - (f13 / f14)));
        this.f73049w = this.f73046t;
        this.f73050x.set((int) (this.f73042p + (this.f73044r * f10)), (int) (this.f73019G * f11));
        Point point2 = this.f73047u;
        Point point3 = this.f73045s;
        float f15 = point3.x;
        float f16 = this.f73044r;
        point2.set((int) (f15 + f16 + (f16 / f14)), point3.y);
        Point point4 = this.f73048v;
        Point point5 = this.f73046t;
        float f17 = point5.x;
        float f18 = this.f73044r;
        float f19 = 2;
        point4.set((int) ((f17 - (f18 * f19)) + f18), point5.y);
        Point point6 = this.f73051y;
        Point point7 = this.f73049w;
        float f20 = point7.x;
        float f21 = this.f73044r;
        point6.set((int) ((f20 + (f19 * f21)) - f21), point7.y);
        Point point8 = this.f73052z;
        Point point9 = this.f73050x;
        float f22 = point9.x;
        float f23 = this.f73044r;
        point8.set((int) ((f22 - f23) - (f23 / f14)), point9.y);
        this.f73043q.reset();
        this.f73043q.moveTo(LlmConfig.TEMPERATURE_MIN, this.f73019G * f11);
        Path path = this.f73043q;
        Point point10 = this.f73045s;
        path.lineTo(point10.x, point10.y);
        Path path2 = this.f73043q;
        Point point11 = this.f73047u;
        float f24 = point11.x;
        float f25 = point11.y;
        Point point12 = this.f73048v;
        float f26 = point12.x;
        float f27 = point12.y;
        Point point13 = this.f73046t;
        path2.cubicTo(f24, f25, f26, f27, point13.x, point13.y);
        Path path3 = this.f73043q;
        Point point14 = this.f73051y;
        float f28 = point14.x;
        float f29 = point14.y;
        Point point15 = this.f73052z;
        float f30 = point15.x;
        float f31 = point15.y;
        Point point16 = this.f73050x;
        path3.cubicTo(f28, f29, f30, f31, point16.x, point16.y);
        this.f73043q.lineTo(this.f73027a, this.f73019G * f11);
        this.f73043q.lineTo(this.f73027a, this.f73028b);
        this.f73043q.lineTo(LlmConfig.TEMPERATURE_MIN, this.f73028b);
        this.f73043q.close();
        Path path4 = this.f73043q;
        Paint paint = this.f73038l;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintBessel");
            paint = null;
        }
        canvas.drawPath(path4, paint);
        float f32 = this.f73042p;
        float f33 = (this.f73019G * f11) + 5.0f;
        float f34 = this.f73044r;
        Paint paint3 = this.f73037k;
        if (paint3 == null) {
            C15526s.m79949m("paintRound");
        } else {
            paint2 = paint3;
        }
        canvas.drawCircle(f32, f33, f34, paint2);
    }

    /* JADX INFO: renamed from: c */
    public final void m69692c(Canvas canvas, int i10) {
        Paint paint = this.f73035i;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintDataText");
            paint = null;
        }
        float fMeasureText = paint.measureText(i10 + getContext().getString(R.string.common_step));
        String str = i10 + getContext().getString(R.string.common_step);
        float f10 = 2;
        float f11 = (this.f73027a / f10) + (fMeasureText / f10);
        float f12 = this.f73019G - 10.0f;
        Paint paint3 = this.f73035i;
        if (paint3 == null) {
            C15526s.m79949m("paintDataText");
        } else {
            paint2 = paint3;
        }
        canvas.drawText(str, f11, f12, paint2);
    }

    /* JADX INFO: renamed from: d */
    public final void m69693d(Canvas canvas) {
        Paint paint;
        float f10 = this.f73042p;
        float f11 = this.f73019G;
        float f12 = 6;
        LinearGradient linearGradient = new LinearGradient(f10, f11, f10, f11 * f12, new int[]{getContext().getColor(R.color.white), Color.parseColor("#FF8145"), getContext().getColor(R.color.white)}, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = this.f73032f;
        if (paint2 == null) {
            C15526s.m79949m("paintGradientLine");
            paint2 = null;
        }
        paint2.setShader(linearGradient);
        float f13 = this.f73019G;
        if (f13 > LlmConfig.TEMPERATURE_MIN) {
            float f14 = this.f73042p;
            float f15 = f13 * f12;
            Paint paint3 = this.f73032f;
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
    public final void m69694e(Canvas canvas) {
        Paint paint;
        int i10 = 0;
        for (Object obj : this.f73030d) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            int iIntValue = ((Number) obj).intValue();
            float f10 = this.f73042p;
            float f11 = this.f73017E;
            float f12 = this.f73020H;
            float f13 = i10;
            float f14 = 2;
            if (f10 >= (f12 * f13) + f11 + (f12 / f14) || f10 <= (f11 + (f12 * f13)) - (f12 / f14)) {
                Paint paint2 = this.f73036j;
                if (paint2 == null) {
                    C15526s.m79949m("paintPillar");
                    paint2 = null;
                }
                paint2.setColor(getContext().getColor(R.color.blue_7fbeff));
            } else {
                Paint paint3 = this.f73036j;
                if (paint3 == null) {
                    C15526s.m79949m("paintPillar");
                    paint3 = null;
                }
                paint3.setColor(getContext().getColor(R.color.blue_007dff));
                InterfaceC16571p<? super Integer, ? super Integer, C20221e0> interfaceC16571p = this.f73025M;
                if (interfaceC16571p != null) {
                    interfaceC16571p.invoke(Integer.valueOf(i10), Integer.valueOf(iIntValue));
                }
                m69692c(canvas, iIntValue);
            }
            if (iIntValue > 0) {
                float f15 = this.f73017E;
                float f16 = this.f73020H;
                float f17 = this.f73019G;
                RectF rectF = new RectF(((f16 * f13) + f15) - 15.0f, (f14 * f17) + (4.0f * f17 * (1 - ((iIntValue / this.f73021I) * this.f73041o))), f15 + (f16 * f13) + 15.0f, f17 * 6);
                Paint paint4 = this.f73036j;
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
    public final void m69695f(Canvas canvas) {
        String[] strArr = this.f73029c;
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            int i12 = i11 + 1;
            float f10 = this.f73017E + (this.f73020H * i11);
            float fAbs = Math.abs(f10 - this.f73042p);
            float fM99311b = (this.f73019G * 8) - C21307o.m99311b(10.0f);
            float f11 = this.f73020H / 2;
            Paint paint = this.f73033g;
            Paint paint2 = null;
            if (fAbs < f11) {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                fM99311b -= C21307o.m99311b(10.0f) * (1 - (fAbs / this.f73020H));
            } else {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT);
            }
            Paint paint3 = this.f73033g;
            if (paint3 == null) {
                C15526s.m79949m("paintXText");
                paint3 = null;
            }
            canvas.drawText(str, f10, fM99311b, paint3);
            if (i11 == 0) {
                String str2 = this.f73022J;
                float fM99311b2 = fM99311b - C21307o.m99311b(12.0f);
                Paint paint4 = this.f73033g;
                if (paint4 == null) {
                    C15526s.m79949m("paintXText");
                } else {
                    paint2 = paint4;
                }
                canvas.drawText(str2, f10, fM99311b2, paint2);
            }
            i10++;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m69696g(Canvas canvas) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        float f10 = this.f73019G;
        float f11 = (2 * f10) + (f10 * 4.0f * (1 - (this.f73023K / this.f73021I)));
        int i10 = 0;
        while (true) {
            paint = null;
            if (i10 >= 5) {
                break;
            }
            float f12 = this.f73016D;
            float f13 = this.f73019G;
            float f14 = i10 + 2;
            float f15 = f13 * f14;
            float f16 = this.f73027a - f12;
            float f17 = f13 * f14;
            Paint paint4 = this.f73031e;
            if (paint4 == null) {
                C15526s.m79949m("paintLine");
                paint3 = null;
            } else {
                paint3 = paint4;
            }
            canvas.drawLine(f12, f15, f16, f17, paint3);
            Paint paint5 = this.f73034h;
            if (paint5 == null) {
                C15526s.m79949m("paintYText");
                paint5 = null;
            }
            paint5.setColor(getContext().getColor(R.color.secondary_666666_808080));
            if (Math.abs(f11 - (this.f73019G * f14)) > 25.0f) {
                int i11 = this.f73021I;
                String strValueOf = String.valueOf(i11 - ((i11 / 4) * i10));
                float f18 = this.f73027a - this.f73016D;
                float f19 = (this.f73019G * f14) - 10.0f;
                Paint paint6 = this.f73034h;
                if (paint6 == null) {
                    C15526s.m79949m("paintYText");
                } else {
                    paint = paint6;
                }
                canvas.drawText(strValueOf, f18, f19, paint);
            }
            i10++;
        }
        if (this.f73023K > 0) {
            Paint paint7 = this.f73036j;
            if (paint7 == null) {
                C15526s.m79949m("paintPillar");
                paint7 = null;
            }
            paint7.setColor(getContext().getColor(R.color.blue_7fbeff));
            float f20 = this.f73016D;
            float f21 = this.f73027a - f20;
            Paint paint8 = this.f73036j;
            if (paint8 == null) {
                C15526s.m79949m("paintPillar");
                paint2 = null;
            } else {
                paint2 = paint8;
            }
            canvas.drawLine(f20, f11, f21, f11, paint2);
            Paint paint9 = this.f73034h;
            if (paint9 == null) {
                C15526s.m79949m("paintYText");
                paint9 = null;
            }
            paint9.setColor(getContext().getColor(R.color.blue_7fbeff));
            String strValueOf2 = String.valueOf(this.f73023K);
            float f22 = this.f73027a - this.f73016D;
            float f23 = f11 - 10.0f;
            Paint paint10 = this.f73034h;
            if (paint10 == null) {
                C15526s.m79949m("paintYText");
            } else {
                paint = paint10;
            }
            canvas.drawText(strValueOf2, f22, f23, paint);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m69697h() {
        Paint paint = new Paint();
        this.f73031e = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f73031e;
        Paint paint3 = null;
        if (paint2 == null) {
            C15526s.m79949m("paintLine");
            paint2 = null;
        }
        paint2.setStrokeWidth(1.0f);
        Paint paint4 = this.f73031e;
        if (paint4 == null) {
            C15526s.m79949m("paintLine");
            paint4 = null;
        }
        paint4.setColor(getContext().getColor(R.color.e6e6e6_2e2e2e));
        Paint paint5 = new Paint();
        this.f73032f = paint5;
        paint5.setStyle(style);
        Paint paint6 = this.f73032f;
        if (paint6 == null) {
            C15526s.m79949m("paintGradientLine");
            paint6 = null;
        }
        paint6.setStrokeWidth(2.0f);
        Paint paint7 = new Paint();
        this.f73033g = paint7;
        paint7.setAntiAlias(true);
        Paint paint8 = this.f73033g;
        if (paint8 == null) {
            C15526s.m79949m("paintXText");
            paint8 = null;
        }
        paint8.setStrokeWidth(1.0f);
        Paint paint9 = this.f73033g;
        if (paint9 == null) {
            C15526s.m79949m("paintXText");
            paint9 = null;
        }
        paint9.setTextSize(C21307o.m99312c(12.0f));
        Paint paint10 = this.f73033g;
        if (paint10 == null) {
            C15526s.m79949m("paintXText");
            paint10 = null;
        }
        paint10.setTextAlign(Paint.Align.CENTER);
        Paint paint11 = this.f73033g;
        if (paint11 == null) {
            C15526s.m79949m("paintXText");
            paint11 = null;
        }
        paint11.setColor(getContext().getColor(R.color.font_color_2));
        Paint paint12 = new Paint();
        this.f73034h = paint12;
        paint12.setAntiAlias(true);
        Paint paint13 = this.f73034h;
        if (paint13 == null) {
            C15526s.m79949m("paintYText");
            paint13 = null;
        }
        paint13.setTextSize(C21307o.m99312c(12.0f));
        Paint paint14 = this.f73034h;
        if (paint14 == null) {
            C15526s.m79949m("paintYText");
            paint14 = null;
        }
        paint14.setStrokeWidth(1.0f);
        Paint paint15 = this.f73034h;
        if (paint15 == null) {
            C15526s.m79949m("paintYText");
            paint15 = null;
        }
        Paint.Align align = Paint.Align.RIGHT;
        paint15.setTextAlign(align);
        Paint paint16 = this.f73034h;
        if (paint16 == null) {
            C15526s.m79949m("paintYText");
            paint16 = null;
        }
        paint16.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint17 = new Paint();
        this.f73035i = paint17;
        paint17.setAntiAlias(true);
        Paint paint18 = this.f73035i;
        if (paint18 == null) {
            C15526s.m79949m("paintDataText");
            paint18 = null;
        }
        paint18.setTextSize(C21307o.m99312c(20.0f));
        Paint paint19 = this.f73035i;
        if (paint19 == null) {
            C15526s.m79949m("paintDataText");
            paint19 = null;
        }
        paint19.setStrokeWidth(1.0f);
        Paint paint20 = this.f73035i;
        if (paint20 == null) {
            C15526s.m79949m("paintDataText");
            paint20 = null;
        }
        paint20.setTextAlign(align);
        Paint paint21 = this.f73035i;
        if (paint21 == null) {
            C15526s.m79949m("paintDataText");
            paint21 = null;
        }
        paint21.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint22 = new Paint();
        this.f73036j = paint22;
        Paint.Style style2 = Paint.Style.FILL;
        paint22.setStyle(style2);
        Paint paint23 = this.f73036j;
        if (paint23 == null) {
            C15526s.m79949m("paintPillar");
            paint23 = null;
        }
        paint23.setAntiAlias(true);
        Paint paint24 = this.f73036j;
        if (paint24 == null) {
            C15526s.m79949m("paintPillar");
            paint24 = null;
        }
        paint24.setColor(getContext().getColor(R.color.blue_7fbeff));
        Paint paint25 = new Paint();
        this.f73037k = paint25;
        paint25.setStyle(style2);
        Paint paint26 = this.f73037k;
        if (paint26 == null) {
            C15526s.m79949m("paintRound");
            paint26 = null;
        }
        paint26.setAntiAlias(true);
        Paint paint27 = this.f73037k;
        if (paint27 == null) {
            C15526s.m79949m("paintRound");
            paint27 = null;
        }
        paint27.setColor(getContext().getColor(R.color.ffffff_6e6e6e));
        Paint paint28 = new Paint();
        this.f73038l = paint28;
        paint28.setStyle(style2);
        Paint paint29 = this.f73038l;
        if (paint29 == null) {
            C15526s.m79949m("paintBessel");
            paint29 = null;
        }
        paint29.setAntiAlias(true);
        Paint paint30 = this.f73038l;
        if (paint30 == null) {
            C15526s.m79949m("paintBessel");
        } else {
            paint3 = paint30;
        }
        paint3.setColor(getContext().getColor(R.color.f2f2f2_1d1d1d));
    }

    /* JADX INFO: renamed from: i */
    public final StepWeekChart m69698i(List<Integer> list, String str, int i10, int i11) {
        list.getClass();
        str.getClass();
        this.f73022J = str;
        this.f73023K = i10;
        this.f73024L = i11;
        this.f73030d.clear();
        this.f73030d.addAll(list);
        this.f73042p = (this.f73020H * (i11 - 1)) + this.f73017E;
        Integer num = (Integer) C20771a0.m97546l0(this.f73030d);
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
        this.f73021I = iIntValue * 4;
        m69699j();
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final void m69699j() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C18192b(), Float.valueOf(LlmConfig.TEMPERATURE_MIN), Float.valueOf(1.0f));
        this.f73040n = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator = this.f73040n;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rn.i
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    StepWeekChart.m69690a(this.f93313a, valueAnimator2);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.f73040n;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(this.f73039m);
        }
        ValueAnimator valueAnimator3 = this.f73040n;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        m69696g(canvas);
        m69693d(canvas);
        m69694e(canvas);
        m69691b(canvas);
        m69695f(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f73027a = getWidth();
        float height = getHeight();
        this.f73028b = height;
        this.f73019G = height / 9.0f;
        float f10 = this.f73016D;
        Paint paint = this.f73033g;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintXText");
            paint = null;
        }
        this.f73017E = f10 + paint.measureText(this.f73029c[0]);
        float f11 = this.f73027a - this.f73016D;
        Paint paint3 = this.f73034h;
        if (paint3 == null) {
            C15526s.m79949m("paintYText");
        } else {
            paint2 = paint3;
        }
        float fMeasureText = f11 - (paint2.measureText(this.f73029c[0]) * 2.5f);
        this.f73018F = fMeasureText;
        float size = (fMeasureText - this.f73017E) / (this.f73030d.size() - 1);
        this.f73020H = size;
        this.f73042p = (size * (this.f73024L - 1)) + this.f73017E;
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
            this.f73013A = motionEvent.getX();
            this.f73014B = motionEvent.getY();
            if (Math.abs(motionEvent.getX() - this.f73042p) < 60.0f && Math.abs(motionEvent.getY() - (this.f73019G * 8)) < 60.0f) {
                z10 = true;
            }
            this.f73015C = z10;
        } else if (action != 1) {
            if (action == 2 && Math.abs(motionEvent.getY() - this.f73014B) < Math.abs(motionEvent.getX() - this.f73013A) && this.f73015C) {
                this.f73042p = motionEvent.getX();
                invalidate();
            }
        } else if (this.f73015C) {
            float f10 = this.f73042p;
            float f11 = this.f73017E;
            if (f10 < f11) {
                this.f73042p = f11;
                invalidate();
            }
            float f12 = this.f73042p;
            float f13 = this.f73018F;
            if (f12 > f13) {
                this.f73042p = f13;
                invalidate();
            }
            for (Object obj : this.f73030d) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                ((Number) obj).intValue();
                float f14 = this.f73017E + (this.f73020H * i10);
                if (Math.abs(f14 - this.f73042p) < this.f73020H / 2) {
                    this.f73042p = f14;
                    invalidate();
                }
                i10 = i12;
            }
        } else if (Math.abs(motionEvent.getX() - this.f73013A) > this.f73020H) {
            InterfaceC16567l<? super Boolean, C20221e0> interfaceC16567l = this.f73026N;
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(Boolean.valueOf(motionEvent.getX() > this.f73013A));
            }
        } else {
            for (Object obj2 : this.f73030d) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    C20803r.m97734u();
                }
                ((Number) obj2).intValue();
                float f15 = this.f73017E + (this.f73020H * i11);
                if (Math.abs(f15 - motionEvent.getX()) < this.f73020H / 2) {
                    this.f73042p = f15;
                    invalidate();
                }
                i11 = i13;
            }
        }
        return true;
    }
}
