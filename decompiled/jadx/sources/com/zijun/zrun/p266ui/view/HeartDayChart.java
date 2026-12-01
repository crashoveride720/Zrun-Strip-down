package com.zijun.zrun.p266ui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;
import com.zijun.zrun.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import nl.C16515n;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p765yn.C20803r;
import p765yn.C20804s;
import p789zl.C21307o;
import p789zl.C21328y0;

/* JADX INFO: loaded from: classes5.dex */
public final class HeartDayChart extends View {

    /* JADX INFO: renamed from: A */
    public int f72762A;

    /* JADX INFO: renamed from: B */
    public float f72763B;

    /* JADX INFO: renamed from: C */
    public float f72764C;

    /* JADX INFO: renamed from: D */
    public boolean f72765D;

    /* JADX INFO: renamed from: E */
    public final float f72766E;

    /* JADX INFO: renamed from: F */
    public float f72767F;

    /* JADX INFO: renamed from: G */
    public float f72768G;

    /* JADX INFO: renamed from: H */
    public float f72769H;

    /* JADX INFO: renamed from: I */
    public float f72770I;

    /* JADX INFO: renamed from: J */
    public float f72771J;

    /* JADX INFO: renamed from: K */
    public int f72772K;

    /* JADX INFO: renamed from: L */
    public InterfaceC16571p<? super Integer, ? super Integer, C20221e0> f72773L;

    /* JADX INFO: renamed from: M */
    public InterfaceC16567l<? super Boolean, C20221e0> f72774M;

    /* JADX INFO: renamed from: a */
    public float f72775a;

    /* JADX INFO: renamed from: b */
    public float f72776b;

    /* JADX INFO: renamed from: c */
    public String[] f72777c;

    /* JADX INFO: renamed from: d */
    public Integer[] f72778d;

    /* JADX INFO: renamed from: e */
    public List<C16515n> f72779e;

    /* JADX INFO: renamed from: f */
    public Paint f72780f;

    /* JADX INFO: renamed from: g */
    public Paint f72781g;

    /* JADX INFO: renamed from: h */
    public Paint f72782h;

    /* JADX INFO: renamed from: i */
    public Paint f72783i;

    /* JADX INFO: renamed from: j */
    public Paint f72784j;

    /* JADX INFO: renamed from: k */
    public Paint f72785k;

    /* JADX INFO: renamed from: l */
    public Paint f72786l;

    /* JADX INFO: renamed from: m */
    public Paint f72787m;

    /* JADX INFO: renamed from: n */
    public float f72788n;

    /* JADX INFO: renamed from: o */
    public Path f72789o;

    /* JADX INFO: renamed from: p */
    public final float f72790p;

    /* JADX INFO: renamed from: q */
    public Path f72791q;

    /* JADX INFO: renamed from: r */
    public final Point f72792r;

    /* JADX INFO: renamed from: s */
    public final Point f72793s;

    /* JADX INFO: renamed from: t */
    public final Point f72794t;

    /* JADX INFO: renamed from: u */
    public final Point f72795u;

    /* JADX INFO: renamed from: v */
    public Point f72796v;

    /* JADX INFO: renamed from: w */
    public final Point f72797w;

    /* JADX INFO: renamed from: x */
    public final Point f72798x;

    /* JADX INFO: renamed from: y */
    public final Point f72799y;

    /* JADX INFO: renamed from: z */
    public boolean f72800z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartDayChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f72777c = new String[]{"00:00", "06:00", "12:00", "18:00", "00:00"};
        this.f72778d = new Integer[]{220, 175, 130, 85, 40};
        this.f72779e = new ArrayList();
        this.f72790p = C21307o.m99311b(12.0f);
        this.f72792r = new Point();
        this.f72793s = new Point();
        this.f72794t = new Point();
        this.f72795u = new Point();
        this.f72796v = new Point();
        this.f72797w = new Point();
        this.f72798x = new Point();
        this.f72799y = new Point();
        setLayerType(1, null);
        this.f72789o = new Path();
        this.f72791q = new Path();
        m69621g();
        this.f72766E = C21307o.m99311b(20.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m69615a(Canvas canvas) {
        float f10 = 3;
        float f11 = 7;
        this.f72792r.set((int) (this.f72788n - (this.f72790p * f10)), (int) (this.f72769H * f11));
        Point point = this.f72793s;
        int i10 = (int) this.f72788n;
        float f12 = this.f72769H * f11;
        float f13 = this.f72790p;
        float f14 = 4;
        point.set(i10, (int) ((f12 - f13) - (f13 / f14)));
        this.f72796v = this.f72793s;
        this.f72797w.set((int) (this.f72788n + (this.f72790p * f10)), (int) (this.f72769H * f11));
        Point point2 = this.f72794t;
        Point point3 = this.f72792r;
        float f15 = point3.x;
        float f16 = this.f72790p;
        point2.set((int) (f15 + f16 + (f16 / f14)), point3.y);
        Point point4 = this.f72795u;
        Point point5 = this.f72793s;
        float f17 = point5.x;
        float f18 = this.f72790p;
        float f19 = 2;
        point4.set((int) ((f17 - (f18 * f19)) + f18), point5.y);
        Point point6 = this.f72798x;
        Point point7 = this.f72796v;
        float f20 = point7.x;
        float f21 = this.f72790p;
        point6.set((int) ((f20 + (f19 * f21)) - f21), point7.y);
        Point point8 = this.f72799y;
        Point point9 = this.f72797w;
        float f22 = point9.x;
        float f23 = this.f72790p;
        point8.set((int) ((f22 - f23) - (f23 / f14)), point9.y);
        this.f72791q.reset();
        this.f72791q.moveTo(LlmConfig.TEMPERATURE_MIN, this.f72769H * f11);
        Path path = this.f72791q;
        Point point10 = this.f72792r;
        path.lineTo(point10.x, point10.y);
        Path path2 = this.f72791q;
        Point point11 = this.f72794t;
        float f24 = point11.x;
        float f25 = point11.y;
        Point point12 = this.f72795u;
        float f26 = point12.x;
        float f27 = point12.y;
        Point point13 = this.f72793s;
        path2.cubicTo(f24, f25, f26, f27, point13.x, point13.y);
        Path path3 = this.f72791q;
        Point point14 = this.f72798x;
        float f28 = point14.x;
        float f29 = point14.y;
        Point point15 = this.f72799y;
        float f30 = point15.x;
        float f31 = point15.y;
        Point point16 = this.f72797w;
        path3.cubicTo(f28, f29, f30, f31, point16.x, point16.y);
        this.f72791q.lineTo(this.f72775a, this.f72769H * f11);
        this.f72791q.lineTo(this.f72775a, this.f72776b);
        this.f72791q.lineTo(LlmConfig.TEMPERATURE_MIN, this.f72776b);
        this.f72791q.close();
        Path path4 = this.f72791q;
        Paint paint = this.f72787m;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintBessel");
            paint = null;
        }
        canvas.drawPath(path4, paint);
        float f32 = this.f72788n;
        float f33 = (this.f72769H * f11) + 5.0f;
        float f34 = this.f72790p;
        Paint paint3 = this.f72786l;
        if (paint3 == null) {
            C15526s.m79949m("paintRound");
        } else {
            paint2 = paint3;
        }
        canvas.drawCircle(f32, f33, f34, paint2);
    }

    /* JADX INFO: renamed from: b */
    public final void m69616b(Canvas canvas) {
        Paint paint;
        float f10 = this.f72788n;
        float f11 = this.f72769H;
        float f12 = 6;
        LinearGradient linearGradient = new LinearGradient(f10, f11, f10, f11 * f12, new int[]{getContext().getColor(R.color.white), Color.parseColor("#FF8145"), getContext().getColor(R.color.white)}, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint2 = this.f72781g;
        if (paint2 == null) {
            C15526s.m79949m("paintGradientLine");
            paint2 = null;
        }
        paint2.setShader(linearGradient);
        float f13 = this.f72769H;
        if (f13 > LlmConfig.TEMPERATURE_MIN) {
            float f14 = this.f72788n;
            float f15 = f13 * f12;
            Paint paint3 = this.f72781g;
            if (paint3 == null) {
                C15526s.m79949m("paintGradientLine");
                paint = null;
            } else {
                paint = paint3;
            }
            canvas.drawLine(f14, f13, f14, f15, paint);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m69617c(float f10, float f11, float f12, float f13, Canvas canvas) {
        Context context;
        int i10;
        this.f72789o.reset();
        this.f72789o.moveTo(f10, this.f72769H * 7.0f);
        this.f72789o.lineTo(f10, f11);
        this.f72789o.lineTo(f12, f13);
        this.f72789o.lineTo(f12, this.f72769H * 7.0f);
        this.f72789o.lineTo(f10, this.f72769H * 7.0f);
        this.f72789o.close();
        List<C16515n> list = this.f72779e;
        ArrayList arrayList = new ArrayList(C20804s.m97735v(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C16515n) it.next()).m83030a()));
        }
        float f14 = this.f72769H;
        float f15 = 5.0f * f14;
        Integer num = (Integer) C20771a0.m97546l0(arrayList);
        float fIntValue = f15 - (f14 * (num != null ? (num.intValue() - 40) / 45.0f : LlmConfig.TEMPERATURE_MIN));
        float f16 = this.f72769H * 7.0f;
        if (this.f72800z) {
            context = getContext();
            i10 = R.color.f1f1f1_1e1e1e;
        } else {
            context = getContext();
            i10 = R.color.heart_pink_20;
        }
        LinearGradient linearGradient = new LinearGradient(LlmConfig.TEMPERATURE_MIN, fIntValue, LlmConfig.TEMPERATURE_MIN, f16, new int[]{context.getColor(i10), getContext().getColor(R.color.heart_pink_0)}, (float[]) null, Shader.TileMode.MIRROR);
        Paint paint = this.f72785k;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintPolyShadow");
            paint = null;
        }
        paint.setShader(linearGradient);
        Path path = this.f72789o;
        Paint paint3 = this.f72785k;
        if (paint3 == null) {
            C15526s.m79949m("paintPolyShadow");
        } else {
            paint2 = paint3;
        }
        canvas.drawPath(path, paint2);
    }

    /* JADX INFO: renamed from: d */
    public final void m69618d(Canvas canvas) {
        Context context;
        int i10;
        Paint paint;
        float f10;
        float f11;
        InterfaceC16571p<? super Integer, ? super Integer, C20221e0> interfaceC16571p;
        Canvas canvas2;
        Paint paint2;
        HeartDayChart heartDayChart = this;
        int i11 = 0;
        int i12 = 0;
        for (Object obj : heartDayChart.f72779e) {
            int i13 = i12 + 1;
            if (i12 < 0) {
                C20803r.m97734u();
            }
            C16515n c16515n = (C16515n) obj;
            C21328y0.a aVar = C21328y0.f103277a;
            int iM99416l = aVar.m99416l(c16515n.m83033d());
            if (i12 < heartDayChart.f72779e.size() - 1) {
                int iM99416l2 = aVar.m99416l(heartDayChart.f72779e.get(i13).m83033d());
                int iM83030a = c16515n.m83030a();
                float f12 = heartDayChart.f72767F;
                float f13 = heartDayChart.f72770I;
                float f14 = (iM99416l * f13) + f12;
                float f15 = heartDayChart.f72769H;
                float f16 = (f15 * 5.0f) - (((iM83030a - 40) / 45.0f) * f15);
                float f17 = f12 + (f13 * iM99416l2);
                float fM83030a = (5.0f * f15) - (f15 * ((heartDayChart.f72779e.get(i13).m83030a() - 40) / 45.0f));
                if (iM83030a > 0) {
                    if (heartDayChart.f72779e.get(i13).m83030a() > 0) {
                        heartDayChart.m69617c(f14, f16, f17, fM83030a, canvas);
                    } else if (i12 == 0 || heartDayChart.f72779e.get(i12 - 1).m83030a() < 0) {
                        heartDayChart.m69617c(f14 - 4.0f, f16, f14 + 4.0f, f16, canvas);
                    }
                }
            }
            heartDayChart = heartDayChart;
            i12 = i13;
        }
        HeartDayChart heartDayChart2 = heartDayChart;
        Paint paint3 = heartDayChart2.f72784j;
        if (paint3 == null) {
            C15526s.m79949m("paintPolyline");
            paint3 = null;
        }
        if (heartDayChart2.f72800z) {
            context = heartDayChart2.getContext();
            i10 = R.color.cccccc_656565;
        } else {
            context = heartDayChart2.getContext();
            i10 = R.color.fc355c_fc3159;
        }
        paint3.setColor(context.getColor(i10));
        for (Object obj2 : heartDayChart2.f72779e) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                C20803r.m97734u();
            }
            C16515n c16515n2 = (C16515n) obj2;
            C21328y0.a aVar2 = C21328y0.f103277a;
            int iM99416l3 = aVar2.m99416l(c16515n2.m83033d());
            int iM83030a2 = c16515n2.m83030a();
            if (i11 < heartDayChart2.f72779e.size() - 1) {
                int iM99416l4 = aVar2.m99416l(heartDayChart2.f72779e.get(i14).m83033d());
                float f18 = heartDayChart2.f72767F;
                float f19 = heartDayChart2.f72770I;
                float f20 = (iM99416l3 * f19) + f18;
                float f21 = heartDayChart2.f72769H;
                float f22 = (f21 * 5.0f) - (((iM83030a2 - 40) / 45.0f) * f21);
                float f23 = f18 + (f19 * iM99416l4);
                float fM83030a2 = (f21 * 5.0f) - (f21 * ((heartDayChart2.f72779e.get(i14).m83030a() - 40) / 45.0f));
                if (iM83030a2 > 0) {
                    if (heartDayChart2.f72779e.get(i14).m83030a() > 0) {
                        Paint paint4 = heartDayChart2.f72784j;
                        if (paint4 == null) {
                            C15526s.m79949m("paintPolyline");
                            f11 = f20;
                            paint2 = null;
                        } else {
                            f11 = f20;
                            paint2 = paint4;
                        }
                        canvas2 = canvas;
                        canvas2.drawLine(f11, f22, f23, fM83030a2, paint2);
                    } else {
                        canvas2 = canvas;
                        f11 = f20;
                        f22 = f22;
                        if (i11 == 0 || heartDayChart2.f72779e.get(i11 - 1).m83030a() < 0) {
                            Paint paint5 = heartDayChart2.f72784j;
                            if (paint5 == null) {
                                C15526s.m79949m("paintPolyline");
                                paint5 = null;
                            }
                            canvas2.drawCircle(f11, f22, 4.0f, paint5);
                        }
                    }
                    if (heartDayChart2.f72788n == f11 && !heartDayChart2.f72800z) {
                        Paint paint6 = heartDayChart2.f72784j;
                        if (paint6 == null) {
                            C15526s.m79949m("paintPolyline");
                            paint6 = null;
                        }
                        paint6.setColor(heartDayChart2.getContext().getColor(R.color.f7f7f7_191919));
                        Paint paint7 = heartDayChart2.f72784j;
                        if (paint7 == null) {
                            C15526s.m79949m("paintPolyline");
                            paint7 = null;
                        }
                        canvas2.drawCircle(f11, f22, 10.0f, paint7);
                        Paint paint8 = heartDayChart2.f72784j;
                        if (paint8 == null) {
                            C15526s.m79949m("paintPolyline");
                            paint8 = null;
                        }
                        paint8.setColor(heartDayChart2.getContext().getColor(R.color.fc355c_fc3159));
                        Paint paint9 = heartDayChart2.f72784j;
                        if (paint9 == null) {
                            C15526s.m79949m("paintPolyline");
                            paint9 = null;
                        }
                        canvas2.drawCircle(f11, f22, 7.0f, paint9);
                    }
                } else {
                    f11 = f20;
                }
                if (heartDayChart2.f72788n == f11 && !heartDayChart2.f72800z && (interfaceC16571p = heartDayChart2.f72773L) != null) {
                    interfaceC16571p.invoke(Integer.valueOf(iM99416l3), Integer.valueOf(iM83030a2));
                }
            }
            i11 = i14;
        }
        if (!heartDayChart2.f72800z || heartDayChart2.f72762A <= 0) {
            return;
        }
        Paint paint10 = heartDayChart2.f72784j;
        if (paint10 == null) {
            C15526s.m79949m("paintPolyline");
            paint10 = null;
        }
        paint10.setColor(heartDayChart2.getContext().getColor(R.color.fc355c_fc3159));
        float f24 = heartDayChart2.f72766E;
        float f25 = heartDayChart2.f72769H;
        int i15 = heartDayChart2.f72762A;
        float f26 = (f25 * 5.0f) - (((i15 - 40) / 45.0f) * f25);
        float f27 = heartDayChart2.f72775a - f24;
        float f28 = (5.0f * f25) - (f25 * ((i15 - 40) / 45.0f));
        Paint paint11 = heartDayChart2.f72784j;
        if (paint11 == null) {
            C15526s.m79949m("paintPolyline");
            f10 = f27;
            paint = null;
        } else {
            paint = paint11;
            f10 = f27;
        }
        canvas.drawLine(f24, f26, f10, f28, paint);
    }

    /* JADX INFO: renamed from: e */
    public final void m69619e(Canvas canvas) {
        String[] strArr = this.f72777c;
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            int i12 = i11 + 1;
            float f10 = this.f72767F + (this.f72771J * i11);
            float fAbs = Math.abs(f10 - this.f72788n);
            float f11 = (this.f72769H * 7) - 10.0f;
            float f12 = this.f72771J / 2;
            Paint paint = this.f72782h;
            Paint paint2 = null;
            if (fAbs < f12) {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT_BOLD);
                f11 -= (1 - (fAbs / this.f72771J)) * 40.0f;
            } else {
                if (paint == null) {
                    C15526s.m79949m("paintXText");
                    paint = null;
                }
                paint.setTypeface(Typeface.DEFAULT);
            }
            Paint paint3 = this.f72782h;
            if (paint3 == null) {
                C15526s.m79949m("paintXText");
            } else {
                paint2 = paint3;
            }
            canvas.drawText(str, f10, f11, paint2);
            i10++;
            i11 = i12;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m69620f(Canvas canvas) {
        Paint paint;
        Paint paint2;
        float f10 = this.f72769H;
        float f11 = (5.0f * f10) - (f10 * ((this.f72762A - 40) / 45.0f));
        int i10 = 0;
        while (true) {
            paint = null;
            if (i10 >= 5) {
                break;
            }
            float f12 = this.f72766E;
            float f13 = this.f72769H;
            int i11 = i10 + 1;
            float f14 = i11;
            float f15 = f13 * f14;
            float f16 = this.f72775a - f12;
            float f17 = f13 * f14;
            Paint paint3 = this.f72780f;
            if (paint3 == null) {
                C15526s.m79949m("paintLine");
                paint2 = null;
            } else {
                paint2 = paint3;
            }
            Canvas canvas2 = canvas;
            canvas2.drawLine(f12, f15, f16, f17, paint2);
            Paint paint4 = this.f72783i;
            if (paint4 == null) {
                C15526s.m79949m("paintYText");
                paint4 = null;
            }
            paint4.setColor(getContext().getColor(R.color.secondary_666666_808080));
            if (!this.f72800z || Math.abs(f11 - (this.f72769H * f14)) > 25.0f) {
                String strValueOf = String.valueOf(this.f72778d[i10].intValue());
                float f18 = this.f72775a - this.f72766E;
                float f19 = (this.f72769H * f14) - 10.0f;
                Paint paint5 = this.f72783i;
                if (paint5 == null) {
                    C15526s.m79949m("paintYText");
                } else {
                    paint = paint5;
                }
                canvas2.drawText(strValueOf, f18, f19, paint);
            }
            canvas = canvas2;
            i10 = i11;
        }
        Canvas canvas3 = canvas;
        if (!this.f72800z || this.f72762A <= 0) {
            return;
        }
        Paint paint6 = this.f72783i;
        if (paint6 == null) {
            C15526s.m79949m("paintYText");
            paint6 = null;
        }
        paint6.setColor(getContext().getColor(R.color.fc355c_fc3159));
        String strValueOf2 = String.valueOf(this.f72762A);
        float f20 = this.f72775a - this.f72766E;
        float f21 = f11 - 10.0f;
        Paint paint7 = this.f72783i;
        if (paint7 == null) {
            C15526s.m79949m("paintYText");
        } else {
            paint = paint7;
        }
        canvas3.drawText(strValueOf2, f20, f21, paint);
    }

    /* JADX INFO: renamed from: g */
    public final void m69621g() {
        Paint paint = new Paint();
        this.f72780f = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint paint2 = this.f72780f;
        Paint paint3 = null;
        if (paint2 == null) {
            C15526s.m79949m("paintLine");
            paint2 = null;
        }
        paint2.setStrokeWidth(1.0f);
        Paint paint4 = this.f72780f;
        if (paint4 == null) {
            C15526s.m79949m("paintLine");
            paint4 = null;
        }
        paint4.setColor(getContext().getColor(R.color.e6e6e6_2e2e2e));
        Paint paint5 = new Paint();
        this.f72781g = paint5;
        paint5.setStyle(style);
        Paint paint6 = this.f72781g;
        if (paint6 == null) {
            C15526s.m79949m("paintGradientLine");
            paint6 = null;
        }
        paint6.setStrokeWidth(2.0f);
        Paint paint7 = new Paint();
        this.f72785k = paint7;
        Paint.Style style2 = Paint.Style.FILL;
        paint7.setStyle(style2);
        Paint paint8 = new Paint();
        this.f72782h = paint8;
        paint8.setAntiAlias(true);
        Paint paint9 = this.f72782h;
        if (paint9 == null) {
            C15526s.m79949m("paintXText");
            paint9 = null;
        }
        paint9.setStrokeWidth(1.0f);
        Paint paint10 = this.f72782h;
        if (paint10 == null) {
            C15526s.m79949m("paintXText");
            paint10 = null;
        }
        paint10.setTextSize(C21307o.m99312c(12.0f));
        Paint paint11 = this.f72782h;
        if (paint11 == null) {
            C15526s.m79949m("paintXText");
            paint11 = null;
        }
        paint11.setTextAlign(Paint.Align.CENTER);
        Paint paint12 = this.f72782h;
        if (paint12 == null) {
            C15526s.m79949m("paintXText");
            paint12 = null;
        }
        paint12.setColor(getContext().getColor(R.color.font_color_2));
        Paint paint13 = new Paint();
        this.f72783i = paint13;
        paint13.setAntiAlias(true);
        Paint paint14 = this.f72783i;
        if (paint14 == null) {
            C15526s.m79949m("paintYText");
            paint14 = null;
        }
        paint14.setTextSize(C21307o.m99312c(12.0f));
        Paint paint15 = this.f72783i;
        if (paint15 == null) {
            C15526s.m79949m("paintYText");
            paint15 = null;
        }
        paint15.setStrokeWidth(1.0f);
        Paint paint16 = this.f72783i;
        if (paint16 == null) {
            C15526s.m79949m("paintYText");
            paint16 = null;
        }
        paint16.setTextAlign(Paint.Align.RIGHT);
        Paint paint17 = this.f72783i;
        if (paint17 == null) {
            C15526s.m79949m("paintYText");
            paint17 = null;
        }
        paint17.setColor(getContext().getColor(R.color.secondary_666666_808080));
        Paint paint18 = new Paint();
        this.f72784j = paint18;
        paint18.setStyle(style2);
        Paint paint19 = this.f72784j;
        if (paint19 == null) {
            C15526s.m79949m("paintPolyline");
            paint19 = null;
        }
        paint19.setStrokeWidth(2.0f);
        Paint paint20 = this.f72784j;
        if (paint20 == null) {
            C15526s.m79949m("paintPolyline");
            paint20 = null;
        }
        paint20.setAntiAlias(true);
        Paint paint21 = this.f72784j;
        if (paint21 == null) {
            C15526s.m79949m("paintPolyline");
            paint21 = null;
        }
        paint21.setColor(getContext().getColor(R.color.fc355c_fc3159));
        Paint paint22 = new Paint();
        this.f72786l = paint22;
        paint22.setStyle(style2);
        Paint paint23 = this.f72786l;
        if (paint23 == null) {
            C15526s.m79949m("paintRound");
            paint23 = null;
        }
        paint23.setAntiAlias(true);
        Paint paint24 = this.f72786l;
        if (paint24 == null) {
            C15526s.m79949m("paintRound");
            paint24 = null;
        }
        paint24.setColor(getContext().getColor(R.color.ffffff_6e6e6e));
        Paint paint25 = new Paint();
        this.f72787m = paint25;
        paint25.setStyle(style2);
        Paint paint26 = this.f72787m;
        if (paint26 == null) {
            C15526s.m79949m("paintBessel");
            paint26 = null;
        }
        paint26.setAntiAlias(true);
        Paint paint27 = this.f72787m;
        if (paint27 == null) {
            C15526s.m79949m("paintBessel");
        } else {
            paint3 = paint27;
        }
        paint3.setColor(getContext().getColor(R.color.f2f2f2_1d1d1d));
    }

    /* JADX INFO: renamed from: h */
    public final HeartDayChart m69622h(List<C16515n> list, int i10, int i11) {
        list.getClass();
        this.f72762A = i10;
        this.f72772K = i11;
        this.f72779e.clear();
        this.f72779e.addAll(list);
        postInvalidate();
        return this;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        m69620f(canvas);
        m69618d(canvas);
        m69616b(canvas);
        m69615a(canvas);
        m69619e(canvas);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f72775a = getWidth();
        float height = getHeight();
        this.f72776b = height;
        this.f72769H = height / 8.0f;
        float f10 = this.f72766E;
        Paint paint = this.f72782h;
        Paint paint2 = null;
        if (paint == null) {
            C15526s.m79949m("paintXText");
            paint = null;
        }
        this.f72767F = f10 + (paint.measureText(this.f72777c[0]) / 2);
        float f11 = this.f72775a - this.f72766E;
        Paint paint3 = this.f72783i;
        if (paint3 == null) {
            C15526s.m79949m("paintYText");
        } else {
            paint2 = paint3;
        }
        float fMeasureText = f11 - (paint2.measureText(String.valueOf(this.f72778d[0].intValue())) * 1.5f);
        this.f72768G = fMeasureText;
        float f12 = this.f72767F;
        float length = (fMeasureText - f12) / (this.f72777c.length - 1);
        this.f72771J = length;
        float f13 = length / 360;
        this.f72770I = f13;
        this.f72788n = (f13 * this.f72772K) + f12;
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
            this.f72763B = motionEvent.getX();
            this.f72764C = motionEvent.getY();
            if (Math.abs(motionEvent.getX() - this.f72788n) < 60.0f && Math.abs(motionEvent.getY() - (this.f72769H * 7)) < 60.0f) {
                z10 = true;
            }
            this.f72765D = z10;
        } else if (action != 1) {
            if (action == 2 && Math.abs(motionEvent.getY() - this.f72764C) < Math.abs(motionEvent.getX() - this.f72763B) && this.f72765D) {
                this.f72788n = motionEvent.getX();
                invalidate();
            }
        } else if (this.f72765D) {
            float f10 = this.f72788n;
            float f11 = this.f72767F;
            if (f10 < f11) {
                this.f72788n = f11;
                invalidate();
            }
            float f12 = this.f72788n;
            float f13 = this.f72768G;
            if (f12 > f13) {
                this.f72788n = f13;
                invalidate();
            }
            for (Object obj : this.f72779e) {
                int i12 = i10 + 1;
                if (i10 < 0) {
                    C20803r.m97734u();
                }
                float fM99416l = this.f72767F + (this.f72770I * C21328y0.f103277a.m99416l(((C16515n) obj).m83033d()));
                if (Math.abs(fM99416l - this.f72788n) < this.f72770I / 2) {
                    this.f72788n = fM99416l;
                    invalidate();
                }
                i10 = i12;
            }
        } else if (Math.abs(motionEvent.getX() - this.f72763B) > this.f72770I) {
            InterfaceC16567l<? super Boolean, C20221e0> interfaceC16567l = this.f72774M;
            if (interfaceC16567l != null) {
                interfaceC16567l.invoke(Boolean.valueOf(motionEvent.getX() > this.f72763B));
            }
        } else {
            for (Object obj2 : this.f72779e) {
                int i13 = i11 + 1;
                if (i11 < 0) {
                    C20803r.m97734u();
                }
                float fM99416l2 = this.f72767F + (this.f72770I * C21328y0.f103277a.m99416l(((C16515n) obj2).m83033d()));
                if (Math.abs(fM99416l2 - motionEvent.getX()) < this.f72770I / 2) {
                    this.f72788n = fM99416l2;
                    invalidate();
                }
                i11 = i13;
            }
        }
        return true;
    }

    public final void setRest(boolean z10) {
        this.f72800z = z10;
        postInvalidate();
    }
}
