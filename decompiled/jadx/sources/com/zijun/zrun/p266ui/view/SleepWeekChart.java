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
import com.zijun.zrun.p266ui.view.SleepWeekChart;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p613rn.C18192b;
import p739xn.C20221e0;
import p765yn.C20803r;
import p789zl.C21307o;

/* JADX INFO: loaded from: classes5.dex */
public final class SleepWeekChart extends View {

    /* JADX INFO: renamed from: A */
    public final Point f72891A;

    /* JADX INFO: renamed from: B */
    public float f72892B;

    /* JADX INFO: renamed from: C */
    public float f72893C;

    /* JADX INFO: renamed from: D */
    public boolean f72894D;

    /* JADX INFO: renamed from: E */
    public final float f72895E;

    /* JADX INFO: renamed from: F */
    public float f72896F;

    /* JADX INFO: renamed from: G */
    public float f72897G;

    /* JADX INFO: renamed from: H */
    public float f72898H;

    /* JADX INFO: renamed from: I */
    public float f72899I;

    /* JADX INFO: renamed from: J */
    public int f72900J;

    /* JADX INFO: renamed from: K */
    public String f72901K;

    /* JADX INFO: renamed from: L */
    public int f72902L;

    /* JADX INFO: renamed from: M */
    public int f72903M;

    /* JADX INFO: renamed from: N */
    public InterfaceC16571p<? super Integer, ? super Integer, C20221e0> f72904N;

    /* JADX INFO: renamed from: O */
    public InterfaceC16567l<? super Boolean, C20221e0> f72905O;

    /* JADX INFO: renamed from: a */
    public float f72906a;

    /* JADX INFO: renamed from: b */
    public float f72907b;

    /* JADX INFO: renamed from: c */
    public final float f72908c;

    /* JADX INFO: renamed from: d */
    public String[] f72909d;

    /* JADX INFO: renamed from: e */
    public List<C2259g1> f72910e;

    /* JADX INFO: renamed from: f */
    public Paint f72911f;

    /* JADX INFO: renamed from: g */
    public Paint f72912g;

    /* JADX INFO: renamed from: h */
    public Paint f72913h;

    /* JADX INFO: renamed from: i */
    public Paint f72914i;

    /* JADX INFO: renamed from: j */
    public Paint f72915j;

    /* JADX INFO: renamed from: k */
    public Paint f72916k;

    /* JADX INFO: renamed from: l */
    public Paint f72917l;

    /* JADX INFO: renamed from: m */
    public Paint f72918m;

    /* JADX INFO: renamed from: n */
    public long f72919n;

    /* JADX INFO: renamed from: o */
    public ValueAnimator f72920o;

    /* JADX INFO: renamed from: p */
    public float f72921p;

    /* JADX INFO: renamed from: q */
    public float f72922q;

    /* JADX INFO: renamed from: r */
    public Path f72923r;

    /* JADX INFO: renamed from: s */
    public final float f72924s;

    /* JADX INFO: renamed from: t */
    public final Point f72925t;

    /* JADX INFO: renamed from: u */
    public final Point f72926u;

    /* JADX INFO: renamed from: v */
    public final Point f72927v;

    /* JADX INFO: renamed from: w */
    public final Point f72928w;

    /* JADX INFO: renamed from: x */
    public Point f72929x;

    /* JADX INFO: renamed from: y */
    public final Point f72930y;

    /* JADX INFO: renamed from: z */
    public final Point f72931z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepWeekChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f72908c = C21307o.m99311b(20.0f);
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
        this.f72909d = new String[]{string, string2, string3, string4, string5, string6, string7};
        this.f72910e = C20803r.m97730q(new C2259g1(0, 0, 0, 0, 15, null), new C2259g1(0, 0, 0, 0, 15, null), new C2259g1(0, 0, 0, 0, 15, null), new C2259g1(0, 0, 0, 0, 15, null), new C2259g1(0, 0, 0, 0, 15, null), new C2259g1(0, 0, 0, 0, 15, null), new C2259g1(0, 0, 0, 0, 15, null));
        this.f72919n = 500L;
        this.f72924s = C21307o.m99311b(12.0f);
        this.f72925t = new Point();
        this.f72926u = new Point();
        this.f72927v = new Point();
        this.f72928w = new Point();
        this.f72929x = new Point();
        this.f72930y = new Point();
        this.f72931z = new Point();
        this.f72891A = new Point();
        setLayerType(1, null);
        this.f72923r = new Path();
        m69665h();
        this.f72895E = C21307o.m99311b(20.0f);
        this.f72900J = 1;
        this.f72901K = "";
    }

    /* JADX INFO: renamed from: a */
    public static void m69658a(SleepWeekChart sleepWeekChart, ValueAnimator valueAnimator) {
        valueAnimator.getClass();
        Object animatedValue = valueAnimator.getAnimatedValue();
        animatedValue.getClass();
        sleepWeekChart.f72921p = ((Float) animatedValue).floatValue();
        sleepWeekChart.postInvalidate();
    }

    /* JADX INFO: renamed from: b */
    public final void m69659b(Canvas canvas) {
        float f10 = 3;
        float f11 = 8;
        this.f72925t.set((int) (this.f72922q - (this.f72924s * f10)), (int) (this.f72898H * f11));
        Point point = this.f72926u;
        int i10 = (int) this.f72922q;
        float f12 = this.f72898H * f11;
        float f13 = this.f72924s;
        float f14 = 4;
        point.set(i10, (int) ((f12 - f13) - (f13 / f14)));
        this.f72929x = this.f72926u;
        this.f72930y.set((int) (this.f72922q + (this.f72924s * f10)), (int) (this.f72898H * f11));
        Point point2 = this.f72927v;
        Point point3 = this.f72925t;
        float f15 = point3.x;
        float f16 = this.f72924s;
        point2.set((int) (f15 + f16 + (f16 / f14)), point3.y);
        Point point4 = this.f72928w;
        Point point5 = this.f72926u;
        float f17 = point5.x;
        float f18 = this.f72924s;
        float f19 = 2;
        point4.set((int) ((f17 - (f18 * f19)) + f18), point5.y);
        Point point6 = this.f72931z;
        Point point7 = this.f72929x;
        float f20 = point7.x;
        float f21 = this.f72924s;
        point6.set((int) ((f20 + (f19 * f21)) - f21), point7.y);
        Point point8 = this.f72891A;
        Point point9 = this.f72930y;
        float f22 = point9.x;
        float f23 = this.f72924s;
        point8.set((int) ((f22 - f23) - (f23 / f14)), point9.y);
        this.f72923r.reset();
        this.f72923r.moveTo(LlmConfig.TEMPERATURE_MIN, this.f72898H * f11);
        Path path = this.f72923r;
        Point point10 = this.f72925t;
        path.lineTo(point10.x, point10.y);
        Path path2 = this.f72923r;
        Point point11 = this.f72927v;
        float f24 = point11.x;
        float f25 = point11.y;
        Point point12 = this.f72928w;
        float f26 = point12.x;
        float f27 = point12.y;
        Point point13 = this.f72926u;
        path2.cubicTo(f24, f25, f26, f27, point13.x, point13.y);
        Path path3 = this.f72923r;
        Point point14 = this.f72931z;
        float f28 = point14.x;
        float f29 = point14.y;
        Point point15 = this.f72891A;
        float f30 = point15.x;
        float f31 = point15.y;
        Point point16 = this.f72930y;
        path3.cubicTo(f28, f29, f30, f31, point16.x, point16.y);
        this.f72923r.lineTo(this.f72906a, this.f72898H * f11);
        this.f72923r.lineTo(this.f72906a, this.f72907b);
        this.f72923r.lineTo(LlmConfig.TEMPERATURE_MIN, this.f72907b);
        this.f72923r.close();
        Path path4 = this.f72923r;
        Paint paint = this.f72918m;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintBessel");
            paint = null;
        }
        canvas.drawPath(path4, paint);
        float f32 = this.f72922q;
        float f33 = (this.f72898H * f11) + 5.0f;
        float f34 = this.f72924s;
        Paint paint3 = this.f72917l;
        if (paint3 == null) {
            C15526s.m79949m("paintRound");
        } else {
            paint2 = paint3;
        }
        canvas.drawCircle(f32, f33, f34, paint2);
    }

    /* JADX INFO: renamed from: c */
    public final void m69660c(Canvas canvas, C2259g1 c2259g1) {
        String strValueOf = String.valueOf(c2259g1.m9443d() / 60);
        String strValueOf2 = String.valueOf(c2259g1.m9443d() % 60);
        String str = strValueOf + getContext().getString(R.string.common_hour) + strValueOf2 + getContext().getString(R.string.common_minute);
        Paint paint = this.f72915j;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintDataText");
            paint = null;
        }
        float f10 = 2;
        float fMeasureText = (this.f72906a / f10) + (paint.measureText(str) / f10);
        float f11 = this.f72898H - 10.0f;
        Paint paint3 = this.f72915j;
        if (paint3 == null) {
            C15526s.m79949m("paintDataText");
        } else {
            paint2 = paint3;
        }
        canvas.drawText(str, fMeasureText, f11, paint2);
    }

    /* JADX INFO: renamed from: d */
    public final void m69661d(Canvas canvas) {
        Paint paint;
        float f10 = this.f72922q;
        float f11 = this.f72898H;
        float f12 = 6;
        LinearGradient linearGradient = new LinearGradient(f10, f11, f10, f11 * f12, new int[]{getContext().getColor(R.color.white), Color.parseColor("#FF8145"), getContext().getColor(R.color.white)}, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = this.f72912g;
        if (paint2 == null) {
            C15526s.m79949m("paintGradientLine");
            paint2 = null;
        }
        paint2.setShader(linearGradient);
        float f13 = this.f72898H;
        if (f13 > LlmConfig.TEMPERATURE_MIN) {
            float f14 = this.f72922q;
            float f15 = f13 * f12;
            Paint paint3 = this.f72912g;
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
    public final void m69662e(Canvas canvas) {
        Paint paint;
        int i10 = 0;
        for (Iterator it = this.f72910e.iterator(); it.hasNext(); it = it) {
            Object next = it.next();
            int i11 = i10 + 1;
            if (i10 < 0) {
                C20803r.m97734u();
            }
            C2259g1 c2259g1 = (C2259g1) next;
            float f10 = this.f72922q;
            float f11 = this.f72896F;
            float f12 = this.f72899I;
            float f13 = i10;
            float f14 = 2;
            if (f10 >= (f12 * f13) + f11 + (f12 / f14) || f10 <= (f11 + (f12 * f13)) - (f12 / f14)) {
                Paint paint2 = this.f72916k;
                if (paint2 == null) {
                    C15526s.m79949m("paintPillar");
                    paint2 = null;
                }
                paint2.setColor(getContext().getColor(R.color.blue_7fbeff));
            } else {
                Paint paint3 = this.f72916k;
                if (paint3 == null) {
                    C15526s.m79949m("paintPillar");
                    paint3 = null;
                }
                paint3.setColor(getContext().getColor(R.color.blue_007dff));
                InterfaceC16571p<? super Integer, ? super Integer, C20221e0> interfaceC16571p = this.f72904N;
                if (interfaceC16571p != null) {
                    interfaceC16571p.invoke(Integer.valueOf(i10), Integer.valueOf(c2259g1.m9443d()));
                }
                m69660c(canvas, c2259g1);
            }
            if (c2259g1.m9443d() > 0) {
                float f15 = (this.f72896F + (this.f72899I * f13)) - 15.0f;
                float f16 = this.f72898H;
                float f17 = 1;
                RectF rectF = new RectF(f15, (f16 * f14) + (f16 * 4.0f * (f17 - (c2259g1.m9441b() / this.f72900J))), this.f72896F + (this.f72899I * f13) + 15.0f, this.f72898H * 6);
                Path path = new Path();
                float f18 = this.f72908c;
                float[] fArr = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f18, f18, f18, f18};
                Path.Direction direction = Path.Direction.CW;
                path.addRoundRect(rectF, fArr, direction);
                Paint paint4 = this.f72916k;
                if (paint4 == null) {
                    C15526s.m79949m("paintPillar");
                    paint4 = null;
                }
                paint4.setColor(getContext().getColor(R.color.sleep_purple));
                Paint paint5 = this.f72916k;
                if (paint5 == null) {
                    C15526s.m79949m("paintPillar");
                    paint5 = null;
                }
                canvas.drawPath(path, paint5);
                float f19 = (this.f72896F + (this.f72899I * f13)) - 15.0f;
                float f20 = this.f72898H;
                float fM9441b = (f20 * f14) + (f20 * 4.0f * (f17 - ((c2259g1.m9441b() + c2259g1.m9442c()) / this.f72900J)));
                float f21 = this.f72896F + (this.f72899I * f13) + 15.0f;
                float f22 = this.f72898H;
                RectF rectF2 = new RectF(f19, fM9441b, f21, (f22 * f14) + (f22 * 4.0f * (f17 - (c2259g1.m9441b() / this.f72900J))));
                Path path2 = new Path();
                float f23 = c2259g1.m9440a() > 0 ? 0.0f : this.f72908c;
                path2.addRoundRect(rectF2, new float[]{f23, f23, f23, f23, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN}, direction);
                Paint paint6 = this.f72916k;
                if (paint6 == null) {
                    C15526s.m79949m("paintPillar");
                    paint6 = null;
                }
                paint6.setColor(getContext().getColor(R.color.sleep_blue));
                Paint paint7 = this.f72916k;
                if (paint7 == null) {
                    C15526s.m79949m("paintPillar");
                    paint7 = null;
                }
                canvas.drawPath(path2, paint7);
                float f24 = (this.f72896F + (this.f72899I * f13)) - 15.0f;
                float f25 = this.f72898H;
                float fM9441b2 = (f25 * f14) + (f25 * 4.0f * (f17 - (((c2259g1.m9441b() + c2259g1.m9442c()) + c2259g1.m9440a()) / this.f72900J)));
                float f26 = this.f72896F + (this.f72899I * f13) + 15.0f;
                float f27 = this.f72898H;
                RectF rectF3 = new RectF(f24, fM9441b2, f26, (f14 * f27) + (f27 * 4.0f * (f17 - ((c2259g1.m9441b() + c2259g1.m9442c()) / this.f72900J))));
                Path path3 = new Path();
                c2259g1.m9440a();
                float f28 = this.f72908c;
                path3.addRoundRect(rectF3, new float[]{f28, f28, f28, f28, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN}, direction);
                Paint paint8 = this.f72916k;
                if (paint8 == null) {
                    C15526s.m79949m("paintPillar");
                    paint8 = null;
                }
                paint8.setColor(getContext().getColor(R.color.sleep_orange));
                Paint paint9 = this.f72916k;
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
    public final void m69663f(Canvas canvas) {
        String[] strArr = this.f72909d;
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            int i12 = i11 + 1;
            float f10 = this.f72896F + (this.f72899I * i11);
            float fAbs = Math.abs(f10 - this.f72922q);
            float fM99311b = (this.f72898H * 8) - C21307o.m99311b(10.0f);
            float f11 = this.f72899I / 2;
            Paint paint = this.f72913h;
            Paint paint2 = null;
            if (fAbs < f11) {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                fM99311b -= C21307o.m99311b(10.0f) * (1 - (fAbs / this.f72899I));
            } else {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT);
            }
            Paint paint3 = this.f72913h;
            if (paint3 == null) {
                C15526s.m79949m("paintXText");
                paint3 = null;
            }
            canvas.drawText(str, f10, fM99311b, paint3);
            if (i11 == 0) {
                String str2 = this.f72901K;
                float fM99311b2 = fM99311b - C21307o.m99311b(12.0f);
                Paint paint4 = this.f72913h;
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
    public final void m69664g(Canvas canvas) {
        Paint paint;
        Paint paint2;
        Paint paint3;
        float f10 = this.f72898H;
        float f11 = (2 * f10) + (f10 * 4.0f * (1 - (this.f72902L / this.f72900J)));
        int i10 = 0;
        while (true) {
            paint = null;
            if (i10 >= 5) {
                break;
            }
            float f12 = this.f72895E;
            float f13 = this.f72898H;
            float f14 = i10 + 2;
            float f15 = f13 * f14;
            float f16 = this.f72906a - f12;
            float f17 = f13 * f14;
            Paint paint4 = this.f72911f;
            if (paint4 == null) {
                C15526s.m79949m("paintLine");
                paint3 = null;
            } else {
                paint3 = paint4;
            }
            canvas.drawLine(f12, f15, f16, f17, paint3);
            Paint paint5 = this.f72914i;
            if (paint5 == null) {
                C15526s.m79949m("paintYText");
                paint5 = null;
            }
            paint5.setColor(getContext().getColor(R.color.secondary_666666_808080));
            if (Math.abs(f11 - (this.f72898H * f14)) > 25.0f) {
                int i11 = this.f72900J;
                String strValueOf = String.valueOf(i11 - ((i11 / 4) * i10));
                float f18 = this.f72906a - this.f72895E;
                float f19 = (this.f72898H * f14) - 10.0f;
                Paint paint6 = this.f72914i;
                if (paint6 == null) {
                    C15526s.m79949m("paintYText");
                } else {
                    paint = paint6;
                }
                canvas.drawText(strValueOf, f18, f19, paint);
            }
            i10++;
        }
        if (this.f72902L > 0) {
            Paint paint7 = this.f72916k;
            if (paint7 == null) {
                C15526s.m79949m("paintPillar");
                paint7 = null;
            }
            paint7.setColor(getContext().getColor(R.color.blue_7fbeff));
            float f20 = this.f72895E;
            float f21 = this.f72906a - f20;
            Paint paint8 = this.f72916k;
            if (paint8 == null) {
                C15526s.m79949m("paintPillar");
                paint2 = null;
            } else {
                paint2 = paint8;
            }
            canvas.drawLine(f20, f11, f21, f11, paint2);
            Paint paint9 = this.f72914i;
            if (paint9 == null) {
                C15526s.m79949m("paintYText");
                paint9 = null;
            }
            paint9.setColor(getContext().getColor(R.color.blue_7fbeff));
            String strValueOf2 = String.valueOf(this.f72902L);
            float f22 = this.f72906a - this.f72895E;
            float f23 = f11 - 10.0f;
            Paint paint10 = this.f72914i;
            if (paint10 == null) {
                C15526s.m79949m("paintYText");
            } else {
                paint = paint10;
            }
            canvas.drawText(strValueOf2, f22, f23, paint);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m69665h() {
        Paint paint = new Paint();
        this.f72911f = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f72911f;
        Paint paint3 = null;
        if (paint2 == null) {
            C15526s.m79949m("paintLine");
            paint2 = null;
        }
        paint2.setStrokeWidth(1.0f);
        Paint paint4 = this.f72911f;
        if (paint4 == null) {
            C15526s.m79949m("paintLine");
            paint4 = null;
        }
        paint4.setColor(getContext().getColor(R.color.e6e6e6_2e2e2e));
        Paint paint5 = new Paint();
        this.f72912g = paint5;
        paint5.setStyle(style);
        Paint paint6 = this.f72912g;
        if (paint6 == null) {
            C15526s.m79949m("paintGradientLine");
            paint6 = null;
        }
        paint6.setStrokeWidth(2.0f);
        Paint paint7 = new Paint();
        this.f72913h = paint7;
        paint7.setAntiAlias(true);
        Paint paint8 = this.f72913h;
        if (paint8 == null) {
            C15526s.m79949m("paintXText");
            paint8 = null;
        }
        paint8.setStrokeWidth(1.0f);
        Paint paint9 = this.f72913h;
        if (paint9 == null) {
            C15526s.m79949m("paintXText");
            paint9 = null;
        }
        paint9.setTextSize(C21307o.m99312c(12.0f));
        Paint paint10 = this.f72913h;
        if (paint10 == null) {
            C15526s.m79949m("paintXText");
            paint10 = null;
        }
        paint10.setTextAlign(Paint.Align.CENTER);
        Paint paint11 = this.f72913h;
        if (paint11 == null) {
            C15526s.m79949m("paintXText");
            paint11 = null;
        }
        paint11.setColor(getContext().getColor(R.color.font_color_2));
        Paint paint12 = new Paint();
        this.f72914i = paint12;
        paint12.setAntiAlias(true);
        Paint paint13 = this.f72914i;
        if (paint13 == null) {
            C15526s.m79949m("paintYText");
            paint13 = null;
        }
        paint13.setTextSize(C21307o.m99312c(12.0f));
        Paint paint14 = this.f72914i;
        if (paint14 == null) {
            C15526s.m79949m("paintYText");
            paint14 = null;
        }
        paint14.setStrokeWidth(1.0f);
        Paint paint15 = this.f72914i;
        if (paint15 == null) {
            C15526s.m79949m("paintYText");
            paint15 = null;
        }
        Paint.Align align = Paint.Align.RIGHT;
        paint15.setTextAlign(align);
        Paint paint16 = this.f72914i;
        if (paint16 == null) {
            C15526s.m79949m("paintYText");
            paint16 = null;
        }
        paint16.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint17 = new Paint();
        this.f72915j = paint17;
        paint17.setAntiAlias(true);
        Paint paint18 = this.f72915j;
        if (paint18 == null) {
            C15526s.m79949m("paintDataText");
            paint18 = null;
        }
        paint18.setTextSize(C21307o.m99312c(20.0f));
        Paint paint19 = this.f72915j;
        if (paint19 == null) {
            C15526s.m79949m("paintDataText");
            paint19 = null;
        }
        paint19.setStrokeWidth(1.0f);
        Paint paint20 = this.f72915j;
        if (paint20 == null) {
            C15526s.m79949m("paintDataText");
            paint20 = null;
        }
        paint20.setTextAlign(align);
        Paint paint21 = this.f72915j;
        if (paint21 == null) {
            C15526s.m79949m("paintDataText");
            paint21 = null;
        }
        paint21.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint22 = new Paint();
        this.f72916k = paint22;
        Paint.Style style2 = Paint.Style.FILL;
        paint22.setStyle(style2);
        Paint paint23 = this.f72916k;
        if (paint23 == null) {
            C15526s.m79949m("paintPillar");
            paint23 = null;
        }
        paint23.setAntiAlias(true);
        Paint paint24 = this.f72916k;
        if (paint24 == null) {
            C15526s.m79949m("paintPillar");
            paint24 = null;
        }
        paint24.setColor(getContext().getColor(R.color.blue_7fbeff));
        Paint paint25 = new Paint();
        this.f72917l = paint25;
        paint25.setStyle(style2);
        Paint paint26 = this.f72917l;
        if (paint26 == null) {
            C15526s.m79949m("paintRound");
            paint26 = null;
        }
        paint26.setAntiAlias(true);
        Paint paint27 = this.f72917l;
        if (paint27 == null) {
            C15526s.m79949m("paintRound");
            paint27 = null;
        }
        paint27.setColor(getContext().getColor(R.color.ffffff_6e6e6e));
        Paint paint28 = new Paint();
        this.f72918m = paint28;
        paint28.setStyle(style2);
        Paint paint29 = this.f72918m;
        if (paint29 == null) {
            C15526s.m79949m("paintBessel");
            paint29 = null;
        }
        paint29.setAntiAlias(true);
        Paint paint30 = this.f72918m;
        if (paint30 == null) {
            C15526s.m79949m("paintBessel");
        } else {
            paint3 = paint30;
        }
        paint3.setColor(getContext().getColor(R.color.f2f2f2_1d1d1d));
    }

    /* JADX INFO: renamed from: i */
    public final SleepWeekChart m69666i(List<C2259g1> list, String str, int i10, int i11) {
        Object obj;
        list.getClass();
        str.getClass();
        this.f72901K = str;
        this.f72902L = i10;
        this.f72903M = i11;
        this.f72910e.clear();
        this.f72910e.addAll(list);
        this.f72922q = (this.f72899I * (i11 - 1)) + this.f72896F;
        Iterator<T> it = this.f72910e.iterator();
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
        this.f72900J = iM9443d3 * 4;
        m69667j();
        return this;
    }

    /* JADX INFO: renamed from: j */
    public final void m69667j() {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new C18192b(), Float.valueOf(LlmConfig.TEMPERATURE_MIN), Float.valueOf(1.0f));
        this.f72920o = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        ValueAnimator valueAnimator = this.f72920o;
        if (valueAnimator != null) {
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rn.f
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    SleepWeekChart.m69658a(this.f93310a, valueAnimator2);
                }
            });
        }
        ValueAnimator valueAnimator2 = this.f72920o;
        if (valueAnimator2 != null) {
            valueAnimator2.setDuration(this.f72919n);
        }
        ValueAnimator valueAnimator3 = this.f72920o;
        if (valueAnimator3 != null) {
            valueAnimator3.start();
        }
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        m69664g(canvas);
        m69661d(canvas);
        m69662e(canvas);
        m69659b(canvas);
        m69663f(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f72906a = getWidth();
        float height = getHeight();
        this.f72907b = height;
        this.f72898H = height / 9.0f;
        float f10 = this.f72895E;
        Paint paint = this.f72913h;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintXText");
            paint = null;
        }
        this.f72896F = f10 + paint.measureText(this.f72909d[0]);
        float f11 = this.f72906a - this.f72895E;
        Paint paint3 = this.f72914i;
        if (paint3 == null) {
            C15526s.m79949m("paintYText");
        } else {
            paint2 = paint3;
        }
        float fMeasureText = f11 - (paint2.measureText(this.f72909d[0]) * 2.5f);
        this.f72897G = fMeasureText;
        float size = (fMeasureText - this.f72896F) / (this.f72910e.size() - 1);
        this.f72899I = size;
        this.f72922q = (size * (this.f72903M - 1)) + this.f72896F;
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
            this.f72892B = motionEvent.getX();
            this.f72893C = motionEvent.getY();
            if (Math.abs(motionEvent.getX() - this.f72922q) < 60.0f && Math.abs(motionEvent.getY() - (this.f72898H * 8)) < 60.0f) {
                z10 = true;
            }
            this.f72894D = z10;
        } else if (action != 1) {
            if (action == 2 && Math.abs(motionEvent.getY() - this.f72893C) < Math.abs(motionEvent.getX() - this.f72892B) && this.f72894D) {
                this.f72922q = motionEvent.getX();
                invalidate();
            }
        } else if (this.f72894D) {
            float f10 = this.f72922q;
            float f11 = this.f72896F;
            if (f10 < f11) {
                this.f72922q = f11;
                invalidate();
            }
            float f12 = this.f72922q;
            float f13 = this.f72897G;
            if (f12 > f13) {
                this.f72922q = f13;
                invalidate();
            }
            for (Object obj : this.f72910e) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                float f14 = this.f72896F + (this.f72899I * i10);
                if (Math.abs(f14 - this.f72922q) < this.f72899I / 2) {
                    this.f72922q = f14;
                    invalidate();
                }
                i10 = i12;
            }
        } else if (Math.abs(motionEvent.getX() - this.f72892B) > this.f72899I) {
            InterfaceC16567l<? super Boolean, C20221e0> interfaceC16567l = this.f72905O;
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(Boolean.valueOf(motionEvent.getX() > this.f72892B));
            }
        } else {
            for (Object obj2 : this.f72910e) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    C20803r.m97734u();
                }
                float f15 = this.f72896F + (this.f72899I * i11);
                if (Math.abs(f15 - motionEvent.getX()) < this.f72899I / 2) {
                    this.f72922q = f15;
                    invalidate();
                }
                i11 = i13;
            }
        }
        return true;
    }
}
