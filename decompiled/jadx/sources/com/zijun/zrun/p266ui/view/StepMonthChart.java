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
import com.zijun.zrun.p266ui.view.StepMonthChart;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p613rn.C18192b;
import p739xn.C20221e0;
import p765yn.AbstractC20787i0;
import p765yn.C20771a0;
import p765yn.C20803r;
import p789zl.C21307o;
import p789zl.C21318t0;
import to.C18910f;

/* JADX INFO: loaded from: classes5.dex */
public final class StepMonthChart extends View {

    /* JADX INFO: renamed from: A */
    public final Point f72973A;

    /* JADX INFO: renamed from: B */
    public float f72974B;

    /* JADX INFO: renamed from: C */
    public float f72975C;

    /* JADX INFO: renamed from: D */
    public boolean f72976D;

    /* JADX INFO: renamed from: E */
    public final float f72977E;

    /* JADX INFO: renamed from: F */
    public float f72978F;

    /* JADX INFO: renamed from: G */
    public float f72979G;

    /* JADX INFO: renamed from: H */
    public float f72980H;

    /* JADX INFO: renamed from: I */
    public float f72981I;

    /* JADX INFO: renamed from: J */
    public float f72982J;

    /* JADX INFO: renamed from: K */
    public int f72983K;

    /* JADX INFO: renamed from: L */
    public int f72984L;

    /* JADX INFO: renamed from: M */
    public InterfaceC16571p<? super Integer, ? super Integer, C20221e0> f72985M;

    /* JADX INFO: renamed from: N */
    public InterfaceC16567l<? super Boolean, C20221e0> f72986N;

    /* JADX INFO: renamed from: a */
    public float f72987a;

    /* JADX INFO: renamed from: b */
    public float f72988b;

    /* JADX INFO: renamed from: c */
    public List<String> f72989c;

    /* JADX INFO: renamed from: d */
    public List<Integer> f72990d;

    /* JADX INFO: renamed from: e */
    public Paint f72991e;

    /* JADX INFO: renamed from: f */
    public Paint f72992f;

    /* JADX INFO: renamed from: g */
    public Paint f72993g;

    /* JADX INFO: renamed from: h */
    public Paint f72994h;

    /* JADX INFO: renamed from: i */
    public Paint f72995i;

    /* JADX INFO: renamed from: j */
    public Paint f72996j;

    /* JADX INFO: renamed from: k */
    public Paint f72997k;

    /* JADX INFO: renamed from: l */
    public Paint f72998l;

    /* JADX INFO: renamed from: m */
    public int f72999m;

    /* JADX INFO: renamed from: n */
    public long f73000n;

    /* JADX INFO: renamed from: o */
    public ValueAnimator f73001o;

    /* JADX INFO: renamed from: p */
    public float f73002p;

    /* JADX INFO: renamed from: q */
    public float f73003q;

    /* JADX INFO: renamed from: r */
    public Path f73004r;

    /* JADX INFO: renamed from: s */
    public final float f73005s;

    /* JADX INFO: renamed from: t */
    public final Point f73006t;

    /* JADX INFO: renamed from: u */
    public final Point f73007u;

    /* JADX INFO: renamed from: v */
    public final Point f73008v;

    /* JADX INFO: renamed from: w */
    public final Point f73009w;

    /* JADX INFO: renamed from: x */
    public Point f73010x;

    /* JADX INFO: renamed from: y */
    public final Point f73011y;

    /* JADX INFO: renamed from: z */
    public final Point f73012z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepMonthChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f72989c = new ArrayList();
        this.f72990d = new ArrayList();
        this.f73000n = 500L;
        this.f73005s = C21307o.m99311b(12.0f);
        this.f73006t = new Point();
        this.f73007u = new Point();
        this.f73008v = new Point();
        this.f73009w = new Point();
        this.f73010x = new Point();
        this.f73011y = new Point();
        this.f73012z = new Point();
        this.f72973A = new Point();
        setLayerType(1, null);
        this.f73004r = new Path();
        m69687h();
        this.f72977E = C21307o.m99311b(20.0f);
        this.f72983K = 1;
    }

    /* JADX INFO: renamed from: a */
    public static void m69680a(StepMonthChart stepMonthChart, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        stepMonthChart.f73002p = ((Float) animatedValue).floatValue();
        stepMonthChart.postInvalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m69681b(Canvas canvas) {
        float f10 = 3;
        float f11 = 8;
        this.f73006t.set((int) (this.f73003q - (this.f73005s * f10)), (int) (this.f72980H * f11));
        Point point = this.f73007u;
        int i10 = (int) this.f73003q;
        float f12 = this.f72980H * f11;
        float f13 = this.f73005s;
        float f14 = 4;
        point.set(i10, (int) ((f12 - f13) - (f13 / f14)));
        this.f73010x = this.f73007u;
        this.f73011y.set((int) (this.f73003q + (this.f73005s * f10)), (int) (this.f72980H * f11));
        Point point2 = this.f73008v;
        Point point3 = this.f73006t;
        float f15 = point3.x;
        float f16 = this.f73005s;
        point2.set((int) (f15 + f16 + (f16 / f14)), point3.y);
        Point point4 = this.f73009w;
        Point point5 = this.f73007u;
        float f17 = point5.x;
        float f18 = this.f73005s;
        float f19 = 2;
        point4.set((int) ((f17 - (f18 * f19)) + f18), point5.y);
        Point point6 = this.f73012z;
        Point point7 = this.f73010x;
        float f20 = point7.x;
        float f21 = this.f73005s;
        point6.set((int) ((f20 + (f19 * f21)) - f21), point7.y);
        Point point8 = this.f72973A;
        Point point9 = this.f73011y;
        float f22 = point9.x;
        float f23 = this.f73005s;
        point8.set((int) ((f22 - f23) - (f23 / f14)), point9.y);
        this.f73004r.reset();
        this.f73004r.moveTo(LlmConfig.TEMPERATURE_MIN, this.f72980H * f11);
        Path path = this.f73004r;
        Point point10 = this.f73006t;
        path.lineTo(point10.x, point10.y);
        Path path2 = this.f73004r;
        Point point11 = this.f73008v;
        float f24 = point11.x;
        float f25 = point11.y;
        Point point12 = this.f73009w;
        float f26 = point12.x;
        float f27 = point12.y;
        Point point13 = this.f73007u;
        path2.cubicTo(f24, f25, f26, f27, point13.x, point13.y);
        Path path3 = this.f73004r;
        Point point14 = this.f73012z;
        float f28 = point14.x;
        float f29 = point14.y;
        Point point15 = this.f72973A;
        float f30 = point15.x;
        float f31 = point15.y;
        Point point16 = this.f73011y;
        path3.cubicTo(f28, f29, f30, f31, point16.x, point16.y);
        this.f73004r.lineTo(this.f72987a, this.f72980H * f11);
        this.f73004r.lineTo(this.f72987a, this.f72988b);
        this.f73004r.lineTo(LlmConfig.TEMPERATURE_MIN, this.f72988b);
        this.f73004r.close();
        Path path4 = this.f73004r;
        Paint paint = this.f72998l;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintBessel");
            paint = null;
        }
        canvas.drawPath(path4, paint);
        float f32 = this.f73003q;
        float f33 = (this.f72980H * f11) + 5.0f;
        float f34 = this.f73005s;
        Paint paint3 = this.f72997k;
        if (paint3 == null) {
            C15526s.m79949m("paintRound");
        } else {
            paint2 = paint3;
        }
        canvas.drawCircle(f32, f33, f34, paint2);
    }

    /* JADX INFO: renamed from: c */
    public final void m69682c(Canvas canvas, int i10) {
        Paint paint = this.f72995i;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintDataText");
            paint = null;
        }
        float fMeasureText = paint.measureText(i10 + getContext().getString(R.string.common_step));
        String str = i10 + getContext().getString(R.string.common_step);
        float f10 = 2;
        float f11 = (this.f72987a / f10) + (fMeasureText / f10);
        float f12 = this.f72980H;
        Paint paint3 = this.f72995i;
        if (paint3 == null) {
            C15526s.m79949m("paintDataText");
        } else {
            paint2 = paint3;
        }
        canvas.drawText(str, f11, f12, paint2);
    }

    /* JADX INFO: renamed from: d */
    public final void m69683d(Canvas canvas) {
        Paint paint;
        float f10 = this.f73003q;
        float f11 = this.f72980H;
        float f12 = 8;
        LinearGradient linearGradient = new LinearGradient(f10, f11, f10, f11 * f12, new int[]{getContext().getColor(R.color.white), Color.parseColor("#FF8145"), getContext().getColor(R.color.white)}, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = this.f72992f;
        if (paint2 == null) {
            C15526s.m79949m("paintGradientLine");
            paint2 = null;
        }
        paint2.setShader(linearGradient);
        float f13 = this.f72980H;
        if (f13 > LlmConfig.TEMPERATURE_MIN) {
            float f14 = this.f73003q;
            float f15 = f13 * f12;
            Paint paint3 = this.f72992f;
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
    public final void m69684e(Canvas canvas) {
        Paint paint;
        int i10 = 0;
        for (Object obj : this.f72990d) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            int iIntValue = ((Number) obj).intValue();
            float f10 = this.f73003q;
            float f11 = this.f72978F;
            float f12 = this.f72981I;
            float f13 = i10;
            float f14 = 2;
            if (f10 >= (f12 * f13) + f11 + (f12 / f14) || f10 <= (f11 + (f12 * f13)) - (f12 / f14)) {
                Paint paint2 = this.f72996j;
                if (paint2 == null) {
                    C15526s.m79949m("paintPillar");
                    paint2 = null;
                }
                paint2.setColor(getContext().getColor(R.color.blue_7fbeff));
            } else {
                Paint paint3 = this.f72996j;
                if (paint3 == null) {
                    C15526s.m79949m("paintPillar");
                    paint3 = null;
                }
                paint3.setColor(getContext().getColor(R.color.blue_007dff));
                InterfaceC16571p<? super Integer, ? super Integer, C20221e0> interfaceC16571p = this.f72985M;
                if (interfaceC16571p != null) {
                    interfaceC16571p.invoke(Integer.valueOf(i10), Integer.valueOf(iIntValue));
                }
                m69682c(canvas, iIntValue);
            }
            if (iIntValue > 0) {
                float f15 = this.f72978F;
                float f16 = this.f72981I;
                float f17 = this.f72980H;
                RectF rectF = new RectF(((f16 * f13) + f15) - 12.0f, (f14 * f17) + (4.0f * f17 * (1 - ((iIntValue / this.f72983K) * this.f73002p))), f15 + (f16 * f13) + 12.0f, f17 * 6);
                Paint paint4 = this.f72996j;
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
    public final void m69685f(Canvas canvas) {
        int i10 = 0;
        for (Object obj : this.f72989c) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            String str = (String) obj;
            float f10 = this.f72978F + (this.f72982J * i10);
            float fAbs = Math.abs(f10 - this.f73003q);
            float fM99311b = (this.f72980H * 8) - C21307o.m99311b(10.0f);
            float f11 = this.f72982J / 2;
            Paint paint = this.f72993g;
            Paint paint2 = null;
            if (fAbs < f11) {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                fM99311b -= C21307o.m99311b(10.0f) * (1 - (fAbs / this.f72982J));
            } else {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT);
            }
            Paint paint3 = this.f72993g;
            if (paint3 == null) {
                C15526s.m79949m("paintXText");
            } else {
                paint2 = paint3;
            }
            canvas.drawText(str, f10, fM99311b, paint2);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m69686g(Canvas canvas) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        float f10 = this.f72980H;
        float f11 = (2 * f10) + (f10 * 4.0f * (1 - (this.f72984L / this.f72983K)));
        int i10 = 0;
        while (true) {
            paint = null;
            if (i10 >= 5) {
                break;
            }
            float f12 = this.f72977E;
            float f13 = this.f72980H;
            float f14 = i10 + 2;
            float f15 = f13 * f14;
            float f16 = this.f72987a - f12;
            float f17 = f13 * f14;
            Paint paint4 = this.f72991e;
            if (paint4 == null) {
                C15526s.m79949m("paintLine");
                paint3 = null;
            } else {
                paint3 = paint4;
            }
            canvas.drawLine(f12, f15, f16, f17, paint3);
            Paint paint5 = this.f72994h;
            if (paint5 == null) {
                C15526s.m79949m("paintYText");
                paint5 = null;
            }
            paint5.setColor(getContext().getColor(R.color.secondary_666666_808080));
            if (Math.abs(f11 - (this.f72980H * f14)) > 25.0f) {
                int i11 = this.f72983K;
                String strValueOf = String.valueOf(i11 - ((i11 / 4) * i10));
                float f18 = this.f72987a - this.f72977E;
                float f19 = (this.f72980H * f14) - 10.0f;
                Paint paint6 = this.f72994h;
                if (paint6 == null) {
                    C15526s.m79949m("paintYText");
                } else {
                    paint = paint6;
                }
                canvas.drawText(strValueOf, f18, f19, paint);
            }
            i10++;
        }
        if (this.f72984L > 0) {
            Paint paint7 = this.f72996j;
            if (paint7 == null) {
                C15526s.m79949m("paintPillar");
                paint7 = null;
            }
            paint7.setColor(getContext().getColor(R.color.blue_7fbeff));
            float f20 = this.f72977E;
            float f21 = this.f72987a - f20;
            Paint paint8 = this.f72996j;
            if (paint8 == null) {
                C15526s.m79949m("paintPillar");
                paint2 = null;
            } else {
                paint2 = paint8;
            }
            canvas.drawLine(f20, f11, f21, f11, paint2);
            Paint paint9 = this.f72994h;
            if (paint9 == null) {
                C15526s.m79949m("paintYText");
                paint9 = null;
            }
            paint9.setColor(getContext().getColor(R.color.blue_7fbeff));
            String strValueOf2 = String.valueOf(this.f72984L);
            float f22 = this.f72987a - this.f72977E;
            float f23 = f11 - 10.0f;
            Paint paint10 = this.f72994h;
            if (paint10 == null) {
                C15526s.m79949m("paintYText");
            } else {
                paint = paint10;
            }
            canvas.drawText(strValueOf2, f22, f23, paint);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m69687h() {
        Paint paint = new Paint();
        this.f72991e = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f72991e;
        Paint paint3 = null;
        if (paint2 == null) {
            C15526s.m79949m("paintLine");
            paint2 = null;
        }
        paint2.setStrokeWidth(1.0f);
        Paint paint4 = this.f72991e;
        if (paint4 == null) {
            C15526s.m79949m("paintLine");
            paint4 = null;
        }
        paint4.setColor(getContext().getColor(R.color.e6e6e6_2e2e2e));
        Paint paint5 = new Paint();
        this.f72992f = paint5;
        paint5.setStyle(style);
        Paint paint6 = this.f72992f;
        if (paint6 == null) {
            C15526s.m79949m("paintGradientLine");
            paint6 = null;
        }
        paint6.setStrokeWidth(2.0f);
        Paint paint7 = new Paint();
        this.f72993g = paint7;
        paint7.setAntiAlias(true);
        Paint paint8 = this.f72993g;
        if (paint8 == null) {
            C15526s.m79949m("paintXText");
            paint8 = null;
        }
        paint8.setStrokeWidth(1.0f);
        Paint paint9 = this.f72993g;
        if (paint9 == null) {
            C15526s.m79949m("paintXText");
            paint9 = null;
        }
        paint9.setTextSize(C21307o.m99312c(12.0f));
        Paint paint10 = this.f72993g;
        if (paint10 == null) {
            C15526s.m79949m("paintXText");
            paint10 = null;
        }
        paint10.setTextAlign(Paint.Align.CENTER);
        Paint paint11 = this.f72993g;
        if (paint11 == null) {
            C15526s.m79949m("paintXText");
            paint11 = null;
        }
        paint11.setColor(getContext().getColor(R.color.font_color_2));
        Paint paint12 = new Paint();
        this.f72994h = paint12;
        paint12.setAntiAlias(true);
        Paint paint13 = this.f72994h;
        if (paint13 == null) {
            C15526s.m79949m("paintYText");
            paint13 = null;
        }
        paint13.setTextSize(C21307o.m99312c(12.0f));
        Paint paint14 = this.f72994h;
        if (paint14 == null) {
            C15526s.m79949m("paintYText");
            paint14 = null;
        }
        paint14.setStrokeWidth(1.0f);
        Paint paint15 = this.f72994h;
        if (paint15 == null) {
            C15526s.m79949m("paintYText");
            paint15 = null;
        }
        Paint.Align align = Paint.Align.RIGHT;
        paint15.setTextAlign(align);
        Paint paint16 = this.f72994h;
        if (paint16 == null) {
            C15526s.m79949m("paintYText");
            paint16 = null;
        }
        paint16.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint17 = new Paint();
        this.f72995i = paint17;
        paint17.setAntiAlias(true);
        Paint paint18 = this.f72995i;
        if (paint18 == null) {
            C15526s.m79949m("paintDataText");
            paint18 = null;
        }
        paint18.setTextSize(C21307o.m99312c(20.0f));
        Paint paint19 = this.f72995i;
        if (paint19 == null) {
            C15526s.m79949m("paintDataText");
            paint19 = null;
        }
        paint19.setStrokeWidth(1.0f);
        Paint paint20 = this.f72995i;
        if (paint20 == null) {
            C15526s.m79949m("paintDataText");
            paint20 = null;
        }
        paint20.setTextAlign(align);
        Paint paint21 = this.f72995i;
        if (paint21 == null) {
            C15526s.m79949m("paintDataText");
            paint21 = null;
        }
        paint21.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint22 = new Paint();
        this.f72996j = paint22;
        Paint.Style style2 = Paint.Style.FILL;
        paint22.setStyle(style2);
        Paint paint23 = this.f72996j;
        if (paint23 == null) {
            C15526s.m79949m("paintPillar");
            paint23 = null;
        }
        paint23.setAntiAlias(true);
        Paint paint24 = this.f72996j;
        if (paint24 == null) {
            C15526s.m79949m("paintPillar");
            paint24 = null;
        }
        paint24.setColor(getContext().getColor(R.color.blue_7fbeff));
        Paint paint25 = new Paint();
        this.f72997k = paint25;
        paint25.setStyle(style2);
        Paint paint26 = this.f72997k;
        if (paint26 == null) {
            C15526s.m79949m("paintRound");
            paint26 = null;
        }
        paint26.setAntiAlias(true);
        Paint paint27 = this.f72997k;
        if (paint27 == null) {
            C15526s.m79949m("paintRound");
            paint27 = null;
        }
        paint27.setColor(getContext().getColor(R.color.ffffff_6e6e6e));
        Paint paint28 = new Paint();
        this.f72998l = paint28;
        paint28.setStyle(style2);
        Paint paint29 = this.f72998l;
        if (paint29 == null) {
            C15526s.m79949m("paintBessel");
            paint29 = null;
        }
        paint29.setAntiAlias(true);
        Paint paint30 = this.f72998l;
        if (paint30 == null) {
            C15526s.m79949m("paintBessel");
        } else {
            paint3 = paint30;
        }
        paint3.setColor(getContext().getColor(R.color.f2f2f2_1d1d1d));
    }

    /* JADX INFO: renamed from: i */
    public final StepMonthChart m69688i(List<Integer> list, int i10, int i11) {
        list.getClass();
        this.f72984L = i10;
        this.f72999m = i11;
        this.f72990d.clear();
        this.f72990d.addAll(list);
        this.f73003q = (this.f72981I * (i11 - 1)) + this.f72978F;
        Integer num = (Integer) C20771a0.m97546l0(this.f72990d);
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
        this.f72983K = iIntValue * 4;
        Iterator<Integer> it = new C18910f(0, C21318t0.f103244a.m99340f()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC20787i0) it).nextInt();
            if (iNextInt % 7 == 0) {
                int i13 = iNextInt + 1;
                this.f72989c.add(String.valueOf(i13 < 10 ? "0" + i13 : Integer.valueOf(i13)));
            }
        }
        m69689j();
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final void m69689j() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C18192b(), Float.valueOf(LlmConfig.TEMPERATURE_MIN), Float.valueOf(1.0f));
        this.f73001o = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator = this.f73001o;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rn.h
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    StepMonthChart.m69680a(this.f93312a, valueAnimator2);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.f73001o;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(this.f73000n);
        }
        ValueAnimator valueAnimator3 = this.f73001o;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        m69686g(canvas);
        m69683d(canvas);
        m69684e(canvas);
        m69681b(canvas);
        m69685f(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f72987a = getWidth();
        float height = getHeight();
        this.f72988b = height;
        this.f72980H = height / 9.0f;
        float f10 = this.f72977E;
        Paint paint = this.f72993g;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintXText");
            paint = null;
        }
        this.f72978F = f10 + paint.measureText(this.f72989c.get(0));
        float f11 = this.f72987a - this.f72977E;
        Paint paint3 = this.f72994h;
        if (paint3 == null) {
            C15526s.m79949m("paintYText");
        } else {
            paint2 = paint3;
        }
        float fMeasureText = f11 - (paint2.measureText(this.f72989c.get(0)) * 2.5f);
        this.f72979G = fMeasureText;
        float size = ((fMeasureText - this.f72978F) - 30) / (this.f72990d.size() - 1);
        this.f72981I = size;
        this.f73003q = ((this.f72999m - 1) * size) + this.f72978F;
        this.f72982J = size * 7;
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
            this.f72974B = motionEvent.getX();
            this.f72975C = motionEvent.getY();
            if (Math.abs(motionEvent.getX() - this.f73003q) < 60.0f && Math.abs(motionEvent.getY() - (this.f72980H * 8)) < 60.0f) {
                z10 = true;
            }
            this.f72976D = z10;
        } else if (action != 1) {
            if (action == 2 && Math.abs(motionEvent.getY() - this.f72975C) < Math.abs(motionEvent.getX() - this.f72974B) && this.f72976D) {
                this.f73003q = motionEvent.getX();
                invalidate();
            }
        } else if (this.f72976D) {
            float f10 = this.f73003q;
            float f11 = this.f72978F;
            if (f10 < f11) {
                this.f73003q = f11;
                invalidate();
            }
            float f12 = this.f73003q;
            float f13 = this.f72979G;
            if (f12 > f13) {
                this.f73003q = f13;
                invalidate();
            }
            for (Object obj : this.f72990d) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                ((Number) obj).intValue();
                float f14 = this.f72978F + (this.f72981I * i10);
                if (Math.abs(f14 - this.f73003q) < this.f72981I / 2) {
                    this.f73003q = f14;
                    invalidate();
                }
                i10 = i12;
            }
        } else if (Math.abs(motionEvent.getX() - this.f72974B) > this.f72981I) {
            InterfaceC16567l<? super Boolean, C20221e0> interfaceC16567l = this.f72986N;
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(Boolean.valueOf(motionEvent.getX() > this.f72974B));
            }
        } else {
            for (Object obj2 : this.f72990d) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    C20803r.m97734u();
                }
                ((Number) obj2).intValue();
                float f15 = this.f72978F + (this.f72981I * i11);
                if (Math.abs(f15 - motionEvent.getX()) < this.f72981I) {
                    this.f73003q = f15;
                    invalidate();
                }
                i11 = i13;
            }
        }
        return true;
    }
}
