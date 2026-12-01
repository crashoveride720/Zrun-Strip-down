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
import cm.C2259g1;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import com.zijun.zrun.p266ui.view.SleepMonthChart;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p613rn.C18192b;
import p739xn.C20221e0;
import p765yn.AbstractC20787i0;
import p765yn.C20803r;
import p789zl.C21307o;
import p789zl.C21318t0;
import to.C18910f;

/* JADX INFO: loaded from: classes5.dex */
public final class SleepMonthChart extends View {

    /* JADX INFO: renamed from: A */
    public final Point f72845A;

    /* JADX INFO: renamed from: B */
    public final Point f72846B;

    /* JADX INFO: renamed from: C */
    public float f72847C;

    /* JADX INFO: renamed from: D */
    public float f72848D;

    /* JADX INFO: renamed from: E */
    public boolean f72849E;

    /* JADX INFO: renamed from: F */
    public final float f72850F;

    /* JADX INFO: renamed from: G */
    public float f72851G;

    /* JADX INFO: renamed from: H */
    public float f72852H;

    /* JADX INFO: renamed from: I */
    public float f72853I;

    /* JADX INFO: renamed from: J */
    public float f72854J;

    /* JADX INFO: renamed from: K */
    public float f72855K;

    /* JADX INFO: renamed from: L */
    public int f72856L;

    /* JADX INFO: renamed from: M */
    public int f72857M;

    /* JADX INFO: renamed from: N */
    public InterfaceC16571p<? super Integer, ? super Integer, C20221e0> f72858N;

    /* JADX INFO: renamed from: O */
    public InterfaceC16567l<? super Boolean, C20221e0> f72859O;

    /* JADX INFO: renamed from: a */
    public float f72860a;

    /* JADX INFO: renamed from: b */
    public float f72861b;

    /* JADX INFO: renamed from: c */
    public final float f72862c;

    /* JADX INFO: renamed from: d */
    public List<String> f72863d;

    /* JADX INFO: renamed from: e */
    public List<C2259g1> f72864e;

    /* JADX INFO: renamed from: f */
    public Paint f72865f;

    /* JADX INFO: renamed from: g */
    public Paint f72866g;

    /* JADX INFO: renamed from: h */
    public Paint f72867h;

    /* JADX INFO: renamed from: i */
    public Paint f72868i;

    /* JADX INFO: renamed from: j */
    public Paint f72869j;

    /* JADX INFO: renamed from: k */
    public Paint f72870k;

    /* JADX INFO: renamed from: l */
    public Paint f72871l;

    /* JADX INFO: renamed from: m */
    public Paint f72872m;

    /* JADX INFO: renamed from: n */
    public int f72873n;

    /* JADX INFO: renamed from: o */
    public long f72874o;

    /* JADX INFO: renamed from: p */
    public ValueAnimator f72875p;

    /* JADX INFO: renamed from: q */
    public float f72876q;

    /* JADX INFO: renamed from: r */
    public float f72877r;

    /* JADX INFO: renamed from: s */
    public Path f72878s;

    /* JADX INFO: renamed from: t */
    public final float f72879t;

    /* JADX INFO: renamed from: u */
    public final Point f72880u;

    /* JADX INFO: renamed from: v */
    public final Point f72881v;

    /* JADX INFO: renamed from: w */
    public final Point f72882w;

    /* JADX INFO: renamed from: x */
    public final Point f72883x;

    /* JADX INFO: renamed from: y */
    public Point f72884y;

    /* JADX INFO: renamed from: z */
    public final Point f72885z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepMonthChart(Context context, AttributeSet attributeSet) {
        Object objValueOf;
        super(context, attributeSet);
        context.getClass();
        this.f72862c = C21307o.m99311b(20.0f);
        this.f72863d = new ArrayList();
        this.f72864e = new ArrayList();
        this.f72874o = 500L;
        this.f72879t = C21307o.m99311b(12.0f);
        this.f72880u = new Point();
        this.f72881v = new Point();
        this.f72882w = new Point();
        this.f72883x = new Point();
        this.f72884y = new Point();
        this.f72885z = new Point();
        this.f72845A = new Point();
        this.f72846B = new Point();
        setLayerType(1, null);
        this.f72878s = new Path();
        m69653h();
        Iterator<Integer> it = new C18910f(0, C21318t0.f103244a.m99340f()).iterator();
        while (it.hasNext()) {
            int iNextInt = ((AbstractC20787i0) it).nextInt();
            this.f72864e.add(new C2259g1(0, 0, 0, 0, 15, null));
            if (iNextInt % 7 == 0) {
                List<String> list = this.f72863d;
                int i10 = iNextInt + 1;
                if (i10 < 10) {
                    objValueOf = "0" + i10;
                } else {
                    objValueOf = Integer.valueOf(i10);
                }
                list.add(String.valueOf(objValueOf));
            }
        }
        this.f72850F = C21307o.m99311b(20.0f);
        this.f72856L = 1;
    }

    /* JADX INFO: renamed from: a */
    public static void m69646a(SleepMonthChart sleepMonthChart, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        sleepMonthChart.f72876q = ((Float) animatedValue).floatValue();
        sleepMonthChart.postInvalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m69647b(Canvas canvas) {
        float f10 = 3;
        float f11 = 8;
        this.f72880u.set((int) (this.f72877r - (this.f72879t * f10)), (int) (this.f72853I * f11));
        Point point = this.f72881v;
        int i10 = (int) this.f72877r;
        float f12 = this.f72853I * f11;
        float f13 = this.f72879t;
        float f14 = 4;
        point.set(i10, (int) ((f12 - f13) - (f13 / f14)));
        this.f72884y = this.f72881v;
        this.f72885z.set((int) (this.f72877r + (this.f72879t * f10)), (int) (this.f72853I * f11));
        Point point2 = this.f72882w;
        Point point3 = this.f72880u;
        float f15 = point3.x;
        float f16 = this.f72879t;
        point2.set((int) (f15 + f16 + (f16 / f14)), point3.y);
        Point point4 = this.f72883x;
        Point point5 = this.f72881v;
        float f17 = point5.x;
        float f18 = this.f72879t;
        float f19 = 2;
        point4.set((int) ((f17 - (f18 * f19)) + f18), point5.y);
        Point point6 = this.f72845A;
        Point point7 = this.f72884y;
        float f20 = point7.x;
        float f21 = this.f72879t;
        point6.set((int) ((f20 + (f19 * f21)) - f21), point7.y);
        Point point8 = this.f72846B;
        Point point9 = this.f72885z;
        float f22 = point9.x;
        float f23 = this.f72879t;
        point8.set((int) ((f22 - f23) - (f23 / f14)), point9.y);
        this.f72878s.reset();
        this.f72878s.moveTo(LlmConfig.TEMPERATURE_MIN, this.f72853I * f11);
        Path path = this.f72878s;
        Point point10 = this.f72880u;
        path.lineTo(point10.x, point10.y);
        Path path2 = this.f72878s;
        Point point11 = this.f72882w;
        float f24 = point11.x;
        float f25 = point11.y;
        Point point12 = this.f72883x;
        float f26 = point12.x;
        float f27 = point12.y;
        Point point13 = this.f72881v;
        path2.cubicTo(f24, f25, f26, f27, point13.x, point13.y);
        Path path3 = this.f72878s;
        Point point14 = this.f72845A;
        float f28 = point14.x;
        float f29 = point14.y;
        Point point15 = this.f72846B;
        float f30 = point15.x;
        float f31 = point15.y;
        Point point16 = this.f72885z;
        path3.cubicTo(f28, f29, f30, f31, point16.x, point16.y);
        this.f72878s.lineTo(this.f72860a, this.f72853I * f11);
        this.f72878s.lineTo(this.f72860a, this.f72861b);
        this.f72878s.lineTo(LlmConfig.TEMPERATURE_MIN, this.f72861b);
        this.f72878s.close();
        Path path4 = this.f72878s;
        Paint paint = this.f72872m;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintBessel");
            paint = null;
        }
        canvas.drawPath(path4, paint);
        float f32 = this.f72877r;
        float f33 = (this.f72853I * f11) + 5.0f;
        float f34 = this.f72879t;
        Paint paint3 = this.f72871l;
        if (paint3 == null) {
            C15526s.m79949m("paintRound");
        } else {
            paint2 = paint3;
        }
        canvas.drawCircle(f32, f33, f34, paint2);
    }

    /* JADX INFO: renamed from: c */
    public final void m69648c(Canvas canvas, C2259g1 c2259g1) {
        String strValueOf = String.valueOf(c2259g1.m9443d() / 60);
        String strValueOf2 = String.valueOf(c2259g1.m9443d() % 60);
        String str = strValueOf + getContext().getString(R.string.common_hour) + strValueOf2 + getContext().getString(R.string.common_minute);
        Paint paint = this.f72869j;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintDataText");
            paint = null;
        }
        float f10 = 2;
        float fMeasureText = (this.f72860a / f10) + (paint.measureText(str) / f10);
        float f11 = this.f72853I - 10.0f;
        Paint paint3 = this.f72869j;
        if (paint3 == null) {
            C15526s.m79949m("paintDataText");
        } else {
            paint2 = paint3;
        }
        canvas.drawText(str, fMeasureText, f11, paint2);
    }

    /* JADX INFO: renamed from: d */
    public final void m69649d(Canvas canvas) {
        Paint paint;
        float f10 = this.f72877r;
        float f11 = this.f72853I;
        float f12 = 8;
        LinearGradient linearGradient = new LinearGradient(f10, f11, f10, f11 * f12, new int[]{getContext().getColor(R.color.white), Color.parseColor("#FF8145"), getContext().getColor(R.color.white)}, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = this.f72866g;
        if (paint2 == null) {
            C15526s.m79949m("paintGradientLine");
            paint2 = null;
        }
        paint2.setShader(linearGradient);
        float f13 = this.f72853I;
        if (f13 > LlmConfig.TEMPERATURE_MIN) {
            float f14 = this.f72877r;
            float f15 = f13 * f12;
            Paint paint3 = this.f72866g;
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
    public final void m69650e(Canvas canvas) {
        Paint paint;
        int i10 = 0;
        for (Iterator it = this.f72864e.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            C2259g1 c2259g1 = (C2259g1) next;
            float f10 = this.f72877r;
            float f11 = this.f72851G;
            float f12 = this.f72854J;
            float f13 = i10;
            float f14 = 2;
            if (f10 >= (f12 * f13) + f11 + (f12 / f14) || f10 <= (f11 + (f12 * f13)) - (f12 / f14)) {
                Paint paint2 = this.f72870k;
                if (paint2 == null) {
                    C15526s.m79949m("paintPillar");
                    paint2 = null;
                }
                paint2.setColor(getContext().getColor(R.color.blue_7fbeff));
            } else {
                Paint paint3 = this.f72870k;
                if (paint3 == null) {
                    C15526s.m79949m("paintPillar");
                    paint3 = null;
                }
                paint3.setColor(getContext().getColor(R.color.blue_007dff));
                InterfaceC16571p<? super Integer, ? super Integer, C20221e0> interfaceC16571p = this.f72858N;
                if (interfaceC16571p != null) {
                    interfaceC16571p.invoke(Integer.valueOf(i10), Integer.valueOf(c2259g1.m9443d()));
                }
                m69648c(canvas, c2259g1);
            }
            if (c2259g1.m9443d() > 0) {
                float f15 = (this.f72851G + (this.f72854J * f13)) - 12.0f;
                float f16 = this.f72853I;
                float f17 = 1;
                RectF rectF = new RectF(f15, (f16 * f14) + (f16 * 4.0f * (f17 - (c2259g1.m9441b() / this.f72856L))), this.f72851G + (this.f72854J * f13) + 12.0f, this.f72853I * 6);
                Path path = new Path();
                float f18 = this.f72862c;
                float[] fArr = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f18, f18, f18, f18};
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, fArr, direction);
                Paint paint4 = this.f72870k;
                if (paint4 == null) {
                    C15526s.m79949m("paintPillar");
                    paint4 = null;
                }
                paint4.setColor(getContext().getColor(R.color.sleep_purple));
                Paint paint5 = this.f72870k;
                if (paint5 == null) {
                    C15526s.m79949m("paintPillar");
                    paint5 = null;
                }
                canvas.drawPath(path, paint5);
                float f19 = (this.f72851G + (this.f72854J * f13)) - 12.0f;
                float f20 = this.f72853I;
                float fM9441b = (f20 * f14) + (f20 * 4.0f * (f17 - ((c2259g1.m9441b() + c2259g1.m9442c()) / this.f72856L)));
                float f21 = this.f72851G + (this.f72854J * f13) + 12.0f;
                float f22 = this.f72853I;
                RectF rectF2 = new RectF(f19, fM9441b, f21, (f22 * f14) + (f22 * 4.0f * (f17 - (c2259g1.m9441b() / this.f72856L))));
                Path path2 = new Path();
                float f23 = c2259g1.m9440a() > 0 ? 0.0f : this.f72862c;
                path2.addRoundRect(rectF2, new float[]{f23, f23, f23, f23, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN}, direction);
                Paint paint6 = this.f72870k;
                if (paint6 == null) {
                    C15526s.m79949m("paintPillar");
                    paint6 = null;
                }
                paint6.setColor(getContext().getColor(R.color.sleep_blue));
                Paint paint7 = this.f72870k;
                if (paint7 == null) {
                    C15526s.m79949m("paintPillar");
                    paint7 = null;
                }
                canvas.drawPath(path2, paint7);
                float f24 = (this.f72851G + (this.f72854J * f13)) - 12.0f;
                float f25 = this.f72853I;
                float fM9441b2 = (f25 * f14) + (f25 * 4.0f * (f17 - (((c2259g1.m9441b() + c2259g1.m9442c()) + c2259g1.m9440a()) / this.f72856L)));
                float f26 = this.f72851G + (this.f72854J * f13) + 12.0f;
                float f27 = this.f72853I;
                RectF rectF3 = new RectF(f24, fM9441b2, f26, (f14 * f27) + (f27 * 4.0f * (f17 - ((c2259g1.m9441b() + c2259g1.m9442c()) / this.f72856L))));
                Path path3 = new Path();
                c2259g1.m9440a();
                float f28 = this.f72862c;
                path3.addRoundRect(rectF3, new float[]{f28, f28, f28, f28, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN}, direction);
                Paint paint8 = this.f72870k;
                if (paint8 == null) {
                    C15526s.m79949m("paintPillar");
                    paint8 = null;
                }
                paint8.setColor(getContext().getColor(R.color.sleep_orange));
                Paint paint9 = this.f72870k;
                if (paint9 == null) {
                    C15526s.m79949m("paintPillar");
                    paint = null;
                } else {
                    paint = paint9;
                }
                canvas.drawPath(path3, paint);
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m69651f(Canvas canvas) {
        int i10 = 0;
        for (Object obj : this.f72863d) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            String str = (String) obj;
            float f10 = this.f72851G + (this.f72855K * i10);
            float fAbs = Math.abs(f10 - this.f72877r);
            float fM99311b = (this.f72853I * 8) - C21307o.m99311b(10.0f);
            float f11 = this.f72855K / 2;
            Paint paint = this.f72867h;
            Paint paint2 = null;
            if (fAbs < f11) {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                fM99311b -= C21307o.m99311b(10.0f) * (1 - (fAbs / this.f72855K));
            } else {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT);
            }
            Paint paint3 = this.f72867h;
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
    public final void m69652g(Canvas canvas) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        float f10 = this.f72853I;
        float f11 = (2 * f10) + (f10 * 4.0f * (1 - (this.f72857M / this.f72856L)));
        int i10 = 0;
        while (true) {
            paint = null;
            if (i10 >= 5) {
                break;
            }
            float f12 = this.f72850F;
            float f13 = this.f72853I;
            float f14 = i10 + 2;
            float f15 = f13 * f14;
            float f16 = this.f72860a - f12;
            float f17 = f13 * f14;
            Paint paint4 = this.f72865f;
            if (paint4 == null) {
                C15526s.m79949m("paintLine");
                paint3 = null;
            } else {
                paint3 = paint4;
            }
            canvas.drawLine(f12, f15, f16, f17, paint3);
            Paint paint5 = this.f72868i;
            if (paint5 == null) {
                C15526s.m79949m("paintYText");
                paint5 = null;
            }
            paint5.setColor(getContext().getColor(R.color.secondary_666666_808080));
            if (Math.abs(f11 - (this.f72853I * f14)) > 25.0f) {
                int i11 = this.f72856L;
                String strValueOf = String.valueOf(i11 - ((i11 / 4) * i10));
                float f18 = this.f72860a - this.f72850F;
                float f19 = (this.f72853I * f14) - 10.0f;
                Paint paint6 = this.f72868i;
                if (paint6 == null) {
                    C15526s.m79949m("paintYText");
                } else {
                    paint = paint6;
                }
                canvas.drawText(strValueOf, f18, f19, paint);
            }
            i10++;
        }
        if (this.f72857M > 0) {
            Paint paint7 = this.f72870k;
            if (paint7 == null) {
                C15526s.m79949m("paintPillar");
                paint7 = null;
            }
            paint7.setColor(getContext().getColor(R.color.blue_7fbeff));
            float f20 = this.f72850F;
            float f21 = this.f72860a - f20;
            Paint paint8 = this.f72870k;
            if (paint8 == null) {
                C15526s.m79949m("paintPillar");
                paint2 = null;
            } else {
                paint2 = paint8;
            }
            canvas.drawLine(f20, f11, f21, f11, paint2);
            Paint paint9 = this.f72868i;
            if (paint9 == null) {
                C15526s.m79949m("paintYText");
                paint9 = null;
            }
            paint9.setColor(getContext().getColor(R.color.blue_7fbeff));
            String strValueOf2 = String.valueOf(this.f72857M);
            float f22 = this.f72860a - this.f72850F;
            float f23 = f11 - 10.0f;
            Paint paint10 = this.f72868i;
            if (paint10 == null) {
                C15526s.m79949m("paintYText");
            } else {
                paint = paint10;
            }
            canvas.drawText(strValueOf2, f22, f23, paint);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m69653h() {
        Paint paint = new Paint();
        this.f72865f = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f72865f;
        Paint paint3 = null;
        if (paint2 == null) {
            C15526s.m79949m("paintLine");
            paint2 = null;
        }
        paint2.setStrokeWidth(1.0f);
        Paint paint4 = this.f72865f;
        if (paint4 == null) {
            C15526s.m79949m("paintLine");
            paint4 = null;
        }
        paint4.setColor(getContext().getColor(R.color.e6e6e6_2e2e2e));
        Paint paint5 = new Paint();
        this.f72866g = paint5;
        paint5.setStyle(style);
        Paint paint6 = this.f72866g;
        if (paint6 == null) {
            C15526s.m79949m("paintGradientLine");
            paint6 = null;
        }
        paint6.setStrokeWidth(2.0f);
        Paint paint7 = new Paint();
        this.f72867h = paint7;
        paint7.setAntiAlias(true);
        Paint paint8 = this.f72867h;
        if (paint8 == null) {
            C15526s.m79949m("paintXText");
            paint8 = null;
        }
        paint8.setStrokeWidth(1.0f);
        Paint paint9 = this.f72867h;
        if (paint9 == null) {
            C15526s.m79949m("paintXText");
            paint9 = null;
        }
        paint9.setTextSize(C21307o.m99312c(12.0f));
        Paint paint10 = this.f72867h;
        if (paint10 == null) {
            C15526s.m79949m("paintXText");
            paint10 = null;
        }
        paint10.setTextAlign(Paint.Align.CENTER);
        Paint paint11 = this.f72867h;
        if (paint11 == null) {
            C15526s.m79949m("paintXText");
            paint11 = null;
        }
        paint11.setColor(getContext().getColor(R.color.font_color_2));
        Paint paint12 = new Paint();
        this.f72868i = paint12;
        paint12.setAntiAlias(true);
        Paint paint13 = this.f72868i;
        if (paint13 == null) {
            C15526s.m79949m("paintYText");
            paint13 = null;
        }
        paint13.setTextSize(C21307o.m99312c(12.0f));
        Paint paint14 = this.f72868i;
        if (paint14 == null) {
            C15526s.m79949m("paintYText");
            paint14 = null;
        }
        paint14.setStrokeWidth(1.0f);
        Paint paint15 = this.f72868i;
        if (paint15 == null) {
            C15526s.m79949m("paintYText");
            paint15 = null;
        }
        Paint.Align align = Paint.Align.RIGHT;
        paint15.setTextAlign(align);
        Paint paint16 = this.f72868i;
        if (paint16 == null) {
            C15526s.m79949m("paintYText");
            paint16 = null;
        }
        paint16.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint17 = new Paint();
        this.f72869j = paint17;
        paint17.setAntiAlias(true);
        Paint paint18 = this.f72869j;
        if (paint18 == null) {
            C15526s.m79949m("paintDataText");
            paint18 = null;
        }
        paint18.setTextSize(C21307o.m99312c(20.0f));
        Paint paint19 = this.f72869j;
        if (paint19 == null) {
            C15526s.m79949m("paintDataText");
            paint19 = null;
        }
        paint19.setStrokeWidth(1.0f);
        Paint paint20 = this.f72869j;
        if (paint20 == null) {
            C15526s.m79949m("paintDataText");
            paint20 = null;
        }
        paint20.setTextAlign(align);
        Paint paint21 = this.f72869j;
        if (paint21 == null) {
            C15526s.m79949m("paintDataText");
            paint21 = null;
        }
        paint21.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint22 = new Paint();
        this.f72870k = paint22;
        Paint.Style style2 = Paint.Style.FILL;
        paint22.setStyle(style2);
        Paint paint23 = this.f72870k;
        if (paint23 == null) {
            C15526s.m79949m("paintPillar");
            paint23 = null;
        }
        paint23.setAntiAlias(true);
        Paint paint24 = this.f72870k;
        if (paint24 == null) {
            C15526s.m79949m("paintPillar");
            paint24 = null;
        }
        paint24.setColor(getContext().getColor(R.color.blue_7fbeff));
        Paint paint25 = new Paint();
        this.f72871l = paint25;
        paint25.setStyle(style2);
        Paint paint26 = this.f72871l;
        if (paint26 == null) {
            C15526s.m79949m("paintRound");
            paint26 = null;
        }
        paint26.setAntiAlias(true);
        Paint paint27 = this.f72871l;
        if (paint27 == null) {
            C15526s.m79949m("paintRound");
            paint27 = null;
        }
        paint27.setColor(getContext().getColor(R.color.ffffff_6e6e6e));
        Paint paint28 = new Paint();
        this.f72872m = paint28;
        paint28.setStyle(style2);
        Paint paint29 = this.f72872m;
        if (paint29 == null) {
            C15526s.m79949m("paintBessel");
            paint29 = null;
        }
        paint29.setAntiAlias(true);
        Paint paint30 = this.f72872m;
        if (paint30 == null) {
            C15526s.m79949m("paintBessel");
        } else {
            paint3 = paint30;
        }
        paint3.setColor(getContext().getColor(R.color.f2f2f2_1d1d1d));
    }

    /* JADX INFO: renamed from: i */
    public final SleepMonthChart m69654i(List<C2259g1> list, int i10, int i11) {
        Object obj;
        list.getClass();
        this.f72857M = i10;
        this.f72873n = i11;
        this.f72864e.clear();
        this.f72864e.addAll(list);
        this.f72877r = (this.f72854J * (i11 - 1)) + this.f72851G;
        Iterator<T> it = this.f72864e.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                int iM9443d = ((C2259g1) next).m9443d();
                do {
                    Object next2 = it.next();
                    int iM9443d2 = ((C2259g1) next2).m9443d();
                    if (iM9443d < iM9443d2) {
                        next = next2;
                        iM9443d = iM9443d2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        C2259g1 c2259g1 = (C2259g1) obj;
        int iM9443d3 = ((c2259g1 != null ? c2259g1.m9443d() : 4) / 4) + 1;
        int i12 = Integer.parseInt(String.valueOf(iM9443d3).substring(0, 1)) + 1;
        switch (String.valueOf(iM9443d3).length()) {
            case 1:
                switch (iM9443d3) {
                    case 3:
                    case 4:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        iM9443d3 = (iM9443d3 != 3 && iM9443d3 != 4) ? 10 : 5;
                        break;
                }
                break;
            case 2:
                iM9443d3 = i12 * 10;
                break;
            case 3:
                iM9443d3 = i12 * 100;
                break;
            case 4:
                iM9443d3 = i12 * 1000;
                break;
            case 5:
                iM9443d3 = i12 * 10000;
                break;
            case 6:
                iM9443d3 = ComplexPt.TEN_THOUSAND * i12;
                break;
        }
        this.f72856L = iM9443d3 * 4;
        this.f72863d.clear();
        Iterator<Integer> it2 = new C18910f(0, C21318t0.f103244a.m99340f()).iterator();
        while (it2.hasNext()) {
            int iNextInt = ((AbstractC20787i0) it2).nextInt();
            if (iNextInt % 7 == 0) {
                int i13 = iNextInt + 1;
                this.f72863d.add(String.valueOf(i13 < 10 ? "0" + i13 : Integer.valueOf(i13)));
            }
        }
        m69655j();
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final void m69655j() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C18192b(), Float.valueOf(LlmConfig.TEMPERATURE_MIN), Float.valueOf(1.0f));
        this.f72875p = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator = this.f72875p;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rn.e
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    SleepMonthChart.m69646a(this.f93309a, valueAnimator2);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.f72875p;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(this.f72874o);
        }
        ValueAnimator valueAnimator3 = this.f72875p;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        m69652g(canvas);
        m69649d(canvas);
        m69650e(canvas);
        m69647b(canvas);
        m69651f(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f72860a = getWidth();
        float height = getHeight();
        this.f72861b = height;
        this.f72853I = height / 9.0f;
        float f10 = this.f72850F;
        Paint paint = this.f72867h;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintXText");
            paint = null;
        }
        this.f72851G = f10 + paint.measureText(this.f72863d.get(0));
        float f11 = this.f72860a - this.f72850F;
        Paint paint3 = this.f72868i;
        if (paint3 == null) {
            C15526s.m79949m("paintYText");
        } else {
            paint2 = paint3;
        }
        float fMeasureText = f11 - (paint2.measureText(this.f72863d.get(0)) * 2.5f);
        this.f72852H = fMeasureText;
        float size = ((fMeasureText - this.f72851G) - 30) / (this.f72864e.size() - 1);
        this.f72854J = size;
        this.f72877r = ((this.f72873n - 1) * size) + this.f72851G;
        this.f72855K = size * 7;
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
            this.f72847C = motionEvent.getX();
            this.f72848D = motionEvent.getY();
            if (Math.abs(motionEvent.getX() - this.f72877r) < 60.0f && Math.abs(motionEvent.getY() - (this.f72853I * 8)) < 60.0f) {
                z10 = true;
            }
            this.f72849E = z10;
        } else if (action != 1) {
            if (action == 2 && Math.abs(motionEvent.getY() - this.f72848D) < Math.abs(motionEvent.getX() - this.f72847C) && this.f72849E) {
                this.f72877r = motionEvent.getX();
                invalidate();
            }
        } else if (this.f72849E) {
            float f10 = this.f72877r;
            float f11 = this.f72851G;
            if (f10 < f11) {
                this.f72877r = f11;
                invalidate();
            }
            float f12 = this.f72877r;
            float f13 = this.f72852H;
            if (f12 > f13) {
                this.f72877r = f13;
                invalidate();
            }
            for (Object obj : this.f72864e) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                float f14 = this.f72851G + (this.f72854J * i10);
                if (Math.abs(f14 - this.f72877r) < this.f72854J / 2) {
                    this.f72877r = f14;
                    invalidate();
                }
                i10 = i12;
            }
        } else if (Math.abs(motionEvent.getX() - this.f72847C) > this.f72854J) {
            InterfaceC16567l<? super Boolean, C20221e0> interfaceC16567l = this.f72859O;
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(Boolean.valueOf(motionEvent.getX() > this.f72847C));
            }
        } else {
            for (Object obj2 : this.f72864e) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    C20803r.m97734u();
                }
                float f15 = this.f72851G + (this.f72854J * i11);
                if (Math.abs(f15 - motionEvent.getX()) < this.f72854J) {
                    this.f72877r = f15;
                    invalidate();
                }
                i11 = i13;
            }
        }
        return true;
    }
}
