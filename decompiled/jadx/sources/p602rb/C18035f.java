package p602rb;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p412jb.C14810e;
import p412jb.C14811f;
import p436kb.AbstractC15278f;
import p513ob.InterfaceC16733a;
import p513ob.InterfaceC16735c;
import p513ob.InterfaceC16736d;
import p513ob.InterfaceC16740h;
import sb.AbstractC18453i;
import sb.C18446b;
import sb.C18454j;

/* JADX INFO: renamed from: rb.f */
/* JADX INFO: loaded from: classes3.dex */
public class C18035f extends AbstractC18041l {

    /* JADX INFO: renamed from: b */
    public Paint f92641b;

    /* JADX INFO: renamed from: c */
    public Paint f92642c;

    /* JADX INFO: renamed from: d */
    public C14810e f92643d;

    /* JADX INFO: renamed from: e */
    public List<C14811f> f92644e;

    /* JADX INFO: renamed from: f */
    public Paint.FontMetrics f92645f;

    /* JADX INFO: renamed from: g */
    public Path f92646g;

    /* JADX INFO: renamed from: rb.f$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f92647a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f92648b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f92649c;

        /* JADX INFO: renamed from: d */
        public static final /* synthetic */ int[] f92650d;

        static {
            int[] iArr = new int[C14810e.c.values().length];
            f92650d = iArr;
            try {
                iArr[C14810e.c.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92650d[C14810e.c.EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f92650d[C14810e.c.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f92650d[C14810e.c.CIRCLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f92650d[C14810e.c.SQUARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f92650d[C14810e.c.LINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[C14810e.e.values().length];
            f92649c = iArr2;
            try {
                iArr2[C14810e.e.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f92649c[C14810e.e.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[C14810e.f.values().length];
            f92648b = iArr3;
            try {
                iArr3[C14810e.f.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f92648b[C14810e.f.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f92648b[C14810e.f.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr4 = new int[C14810e.d.values().length];
            f92647a = iArr4;
            try {
                iArr4[C14810e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f92647a[C14810e.d.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f92647a[C14810e.d.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    public C18035f(C18454j c18454j, C14810e c14810e) {
        super(c18454j);
        this.f92644e = new ArrayList(16);
        this.f92645f = new Paint.FontMetrics();
        this.f92646g = new Path();
        this.f92643d = c14810e;
        Paint paint = new Paint(1);
        this.f92641b = paint;
        paint.setTextSize(AbstractC18453i.m89520e(9.0f));
        this.f92641b.setTextAlign(Paint.Align.LEFT);
        Paint paint2 = new Paint(1);
        this.f92642c = paint2;
        paint2.setStyle(Paint.Style.FILL);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x008f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:34:0x0100  */
    /* JADX WARN: Code duplicated, block: B:35:0x0143  */
    /* JADX WARN: Code duplicated, block: B:38:0x014a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:41:0x0154  */
    /* JADX WARN: Code duplicated, block: B:45:0x015b  */
    /* JADX WARN: Code duplicated, block: B:60:0x018b A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public void m87923a(AbstractC15278f<?> abstractC15278f) {
        int i10;
        String strMo79057l;
        InterfaceC16735c interfaceC16735c;
        InterfaceC16740h interfaceC16740h;
        int i11;
        if (!this.f92643d.m76799E()) {
            this.f92644e.clear();
            for (int i12 = 0; i12 < abstractC15278f.m79070f(); i12++) {
                InterfaceC16736d interfaceC16736dMo79069e = abstractC15278f.mo79069e(i12);
                List<Integer> listMo79063y = interfaceC16736dMo79069e.mo79063y();
                int iMo79101v0 = interfaceC16736dMo79069e.mo79101v0();
                if (interfaceC16736dMo79069e instanceof InterfaceC16733a) {
                    InterfaceC16733a interfaceC16733a = (InterfaceC16733a) interfaceC16736dMo79069e;
                    if (interfaceC16733a.m83801r0()) {
                        String[] strArrM83802s0 = interfaceC16733a.m83802s0();
                        for (int i13 = 0; i13 < listMo79063y.size() && i13 < interfaceC16733a.m83803z(); i13++) {
                            this.f92644e.add(new C14811f(strArrM83802s0[i13 % strArrM83802s0.length], interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), listMo79063y.get(i13).intValue()));
                        }
                        if (interfaceC16733a.mo79057l() != null) {
                            this.f92644e.add(new C14811f(interfaceC16736dMo79069e.mo79057l(), C14810e.c.NONE, Float.NaN, Float.NaN, null, 1122867));
                        }
                    } else if (interfaceC16736dMo79069e instanceof InterfaceC16740h) {
                        interfaceC16740h = (InterfaceC16740h) interfaceC16736dMo79069e;
                        for (i11 = 0; i11 < listMo79063y.size() && i11 < iMo79101v0; i11++) {
                            this.f92644e.add(new C14811f(interfaceC16740h.mo79100s(i11).getLabel(), interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), listMo79063y.get(i11).intValue()));
                        }
                        if (interfaceC16740h.mo79057l() != null) {
                            this.f92644e.add(new C14811f(interfaceC16736dMo79069e.mo79057l(), C14810e.c.NONE, Float.NaN, Float.NaN, null, 1122867));
                        }
                    } else if (interfaceC16736dMo79069e instanceof InterfaceC16735c) {
                        interfaceC16735c = (InterfaceC16735c) interfaceC16736dMo79069e;
                        if (interfaceC16735c.m83804C0() != 1122867) {
                            int iM83804C0 = interfaceC16735c.m83804C0();
                            int iM83805G = interfaceC16735c.m83805G();
                            this.f92644e.add(new C14811f(null, interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), iM83804C0));
                            this.f92644e.add(new C14811f(interfaceC16736dMo79069e.mo79057l(), interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), iM83805G));
                        } else {
                            for (i10 = 0; i10 < listMo79063y.size() && i10 < iMo79101v0; i10++) {
                                if (i10 < listMo79063y.size() - 1 || i10 >= iMo79101v0 - 1) {
                                    strMo79057l = abstractC15278f.mo79069e(i12).mo79057l();
                                } else {
                                    strMo79057l = null;
                                }
                                this.f92644e.add(new C14811f(strMo79057l, interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), listMo79063y.get(i10).intValue()));
                            }
                        }
                    } else {
                        while (i10 < listMo79063y.size()) {
                            if (i10 < listMo79063y.size() - 1) {
                                strMo79057l = abstractC15278f.mo79069e(i12).mo79057l();
                            } else {
                                strMo79057l = abstractC15278f.mo79069e(i12).mo79057l();
                            }
                            this.f92644e.add(new C14811f(strMo79057l, interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), listMo79063y.get(i10).intValue()));
                        }
                    }
                } else if (interfaceC16736dMo79069e instanceof InterfaceC16740h) {
                    interfaceC16740h = (InterfaceC16740h) interfaceC16736dMo79069e;
                    while (i11 < listMo79063y.size()) {
                        this.f92644e.add(new C14811f(interfaceC16740h.mo79100s(i11).getLabel(), interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), listMo79063y.get(i11).intValue()));
                    }
                    if (interfaceC16740h.mo79057l() != null) {
                        this.f92644e.add(new C14811f(interfaceC16736dMo79069e.mo79057l(), C14810e.c.NONE, Float.NaN, Float.NaN, null, 1122867));
                    }
                } else if (interfaceC16736dMo79069e instanceof InterfaceC16735c) {
                    interfaceC16735c = (InterfaceC16735c) interfaceC16736dMo79069e;
                    if (interfaceC16735c.m83804C0() != 1122867) {
                        int iM83804C1 = interfaceC16735c.m83804C0();
                        int iM83805G2 = interfaceC16735c.m83805G();
                        this.f92644e.add(new C14811f(null, interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), iM83804C1));
                        this.f92644e.add(new C14811f(interfaceC16736dMo79069e.mo79057l(), interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), iM83805G2));
                    } else {
                        while (i10 < listMo79063y.size()) {
                            if (i10 < listMo79063y.size() - 1) {
                                strMo79057l = abstractC15278f.mo79069e(i12).mo79057l();
                            } else {
                                strMo79057l = abstractC15278f.mo79069e(i12).mo79057l();
                            }
                            this.f92644e.add(new C14811f(strMo79057l, interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), listMo79063y.get(i10).intValue()));
                        }
                    }
                } else {
                    while (i10 < listMo79063y.size()) {
                        if (i10 < listMo79063y.size() - 1) {
                            strMo79057l = abstractC15278f.mo79069e(i12).mo79057l();
                        } else {
                            strMo79057l = abstractC15278f.mo79069e(i12).mo79057l();
                        }
                        this.f92644e.add(new C14811f(strMo79057l, interfaceC16736dMo79069e.mo79055j(), interfaceC16736dMo79069e.mo79059t(), interfaceC16736dMo79069e.mo79053c0(), interfaceC16736dMo79069e.mo79049T(), listMo79063y.get(i10).intValue()));
                    }
                }
            }
            if (this.f92643d.m76808o() != null) {
                Collections.addAll(this.f92644e, this.f92643d.m76808o());
            }
            this.f92643d.m76800F(this.f92644e);
        }
        Typeface typefaceM76786c = this.f92643d.m76786c();
        if (typefaceM76786c != null) {
            this.f92641b.setTypeface(typefaceM76786c);
        }
        this.f92641b.setTextSize(this.f92643d.m76785b());
        this.f92641b.setColor(this.f92643d.m76784a());
        this.f92643d.m76802i(this.f92641b, this.f92689a);
    }

    /* JADX INFO: renamed from: b */
    public void m87924b(Canvas canvas, float f10, float f11, C14811f c14811f, C14810e c14810e) {
        Canvas canvas2;
        int i10 = c14811f.f80675f;
        if (i10 == 1122868 || i10 == 1122867 || i10 == 0) {
            return;
        }
        int iSave = canvas.save();
        C14810e.c cVarM76809p = c14811f.f80671b;
        if (cVarM76809p == C14810e.c.DEFAULT) {
            cVarM76809p = c14810e.m76809p();
        }
        this.f92642c.setColor(c14811f.f80675f);
        float fM89520e = AbstractC18453i.m89520e(Float.isNaN(c14811f.f80672c) ? c14810e.m76812s() : c14811f.f80672c);
        float f12 = fM89520e / 2.0f;
        int i11 = a.f92650d[cVarM76809p.ordinal()];
        if (i11 == 3 || i11 == 4) {
            canvas2 = canvas;
            this.f92642c.setStyle(Paint.Style.FILL);
            canvas2.drawCircle(f10 + f12, f11, f12, this.f92642c);
        } else if (i11 != 5) {
            if (i11 == 6) {
                float fM89520e2 = AbstractC18453i.m89520e(Float.isNaN(c14811f.f80673d) ? c14810e.m76811r() : c14811f.f80673d);
                DashPathEffect dashPathEffectM76810q = c14811f.f80674e;
                if (dashPathEffectM76810q == null) {
                    dashPathEffectM76810q = c14810e.m76810q();
                }
                this.f92642c.setStyle(Paint.Style.STROKE);
                this.f92642c.setStrokeWidth(fM89520e2);
                this.f92642c.setPathEffect(dashPathEffectM76810q);
                this.f92646g.reset();
                this.f92646g.moveTo(f10, f11);
                this.f92646g.lineTo(f10 + fM89520e, f11);
                canvas.drawPath(this.f92646g, this.f92642c);
            }
            canvas2 = canvas;
        } else {
            this.f92642c.setStyle(Paint.Style.FILL);
            canvas2 = canvas;
            canvas2.drawRect(f10, f11 - f12, f10 + fM89520e, f11 + f12, this.f92642c);
        }
        canvas2.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: c */
    public void m87925c(Canvas canvas, float f10, float f11, String str) {
        canvas.drawText(str, f10, f11, this.f92641b);
    }

    /* JADX INFO: renamed from: d */
    public Paint m87926d() {
        return this.f92641b;
    }

    /* JADX INFO: renamed from: e */
    public void m87927e(Canvas canvas) {
        float f10;
        float fM89572m;
        List<C18446b> list;
        boolean z10;
        List<C18446b> list2;
        List<Boolean> list3;
        int i10;
        Canvas canvas2;
        float f11;
        float fM89569j;
        int i11;
        float f12;
        Canvas canvas3;
        float f13;
        float fM89519d;
        if (this.f92643d.m76789f()) {
            Typeface typefaceM76786c = this.f92643d.m76786c();
            if (typefaceM76786c != null) {
                this.f92641b.setTypeface(typefaceM76786c);
            }
            this.f92641b.setTextSize(this.f92643d.m76785b());
            this.f92641b.setColor(this.f92643d.m76784a());
            float fM89527l = AbstractC18453i.m89527l(this.f92641b, this.f92645f);
            float fM89529n = AbstractC18453i.m89529n(this.f92641b, this.f92645f) + AbstractC18453i.m89520e(this.f92643d.m76797C());
            float fM89516a = fM89527l - (AbstractC18453i.m89516a(this.f92641b, "ABC") / 2.0f);
            C14811f[] c14811fArrM76807n = this.f92643d.m76807n();
            float fM89520e = AbstractC18453i.m89520e(this.f92643d.m76813t());
            float fM89520e2 = AbstractC18453i.m89520e(this.f92643d.m76796B());
            C14810e.e eVarM76818y = this.f92643d.m76818y();
            C14810e.d dVarM76814u = this.f92643d.m76814u();
            C14810e.f fVarM76795A = this.f92643d.m76795A();
            C14810e.b bVarM76806m = this.f92643d.m76806m();
            float fM89520e3 = AbstractC18453i.m89520e(this.f92643d.m76812s());
            float fM89520e4 = AbstractC18453i.m89520e(this.f92643d.m76819z());
            float fM76788e = this.f92643d.m76788e();
            float fM76787d = this.f92643d.m76787d();
            int i12 = a.f92647a[dVarM76814u.ordinal()];
            if (i12 == 1) {
                f10 = fM89520e4;
                if (eVarM76818y != C14810e.e.VERTICAL) {
                    fM76787d += this.f92689a.m89567h();
                }
                fM89572m = bVarM76806m == C14810e.b.RIGHT_TO_LEFT ? fM76787d + this.f92643d.f80645x : fM76787d;
            } else if (i12 == 2) {
                f10 = fM89520e4;
                C14810e.e eVar = C14810e.e.VERTICAL;
                C18454j c18454j = this.f92689a;
                fM89572m = (eVarM76818y == eVar ? c18454j.m89572m() : c18454j.m89568i()) - fM76787d;
                if (bVarM76806m == C14810e.b.LEFT_TO_RIGHT) {
                    fM89572m -= this.f92643d.f80645x;
                }
            } else if (i12 != 3) {
                f10 = fM89520e4;
                fM89572m = 0.0f;
            } else {
                C14810e.e eVar2 = C14810e.e.VERTICAL;
                C18454j c18454j2 = this.f92689a;
                float fM89572m2 = eVarM76818y == eVar2 ? c18454j2.m89572m() / 2.0f : c18454j2.m89567h() + (this.f92689a.m89570k() / 2.0f);
                C14810e.b bVar = C14810e.b.LEFT_TO_RIGHT;
                f10 = fM89520e4;
                fM89572m = fM89572m2 + (bVarM76806m == bVar ? fM76787d : -fM76787d);
                if (eVarM76818y == eVar2) {
                    double d10 = fM89572m;
                    C14810e c14810e = this.f92643d;
                    fM89572m = (float) (d10 + (bVarM76806m == bVar ? (((double) (-c14810e.f80645x)) / 2.0d) + ((double) fM76787d) : (((double) c14810e.f80645x) / 2.0d) - ((double) fM76787d)));
                }
            }
            int i13 = a.f92649c[eVarM76818y.ordinal()];
            if (i13 != 1) {
                if (i13 != 2) {
                    return;
                }
                int i14 = a.f92648b[fVarM76795A.ordinal()];
                if (i14 == 1) {
                    fM89569j = (dVarM76814u == C14810e.d.CENTER ? 0.0f : this.f92689a.m89569j()) + fM76788e;
                } else if (i14 == 2) {
                    C14810e.d dVar = C14810e.d.CENTER;
                    C18454j c18454j3 = this.f92689a;
                    fM89569j = (dVarM76814u == dVar ? c18454j3.m89571l() : c18454j3.m89565f()) - (this.f92643d.f80646y + fM76788e);
                } else if (i14 != 3) {
                    fM89569j = 0.0f;
                } else {
                    float fM89571l = this.f92689a.m89571l() / 2.0f;
                    C14810e c14810e2 = this.f92643d;
                    fM89569j = (fM89571l - (c14810e2.f80646y / 2.0f)) + c14810e2.m76788e();
                }
                float f14 = fM89569j;
                float f15 = 0.0f;
                int i15 = 0;
                boolean z11 = false;
                while (i15 < c14811fArrM76807n.length) {
                    C14811f c14811f = c14811fArrM76807n[i15];
                    boolean z12 = c14811f.f80671b != C14810e.c.NONE;
                    float fM89520e5 = Float.isNaN(c14811f.f80672c) ? fM89520e3 : AbstractC18453i.m89520e(c14811f.f80672c);
                    if (z12) {
                        C14810e.b bVar2 = C14810e.b.LEFT_TO_RIGHT;
                        float f16 = bVarM76806m == bVar2 ? fM89572m + f15 : fM89572m - (fM89520e5 - f15);
                        f12 = f10;
                        f13 = fM89529n;
                        i11 = i15;
                        canvas3 = canvas;
                        m87924b(canvas3, f16, f14 + fM89516a, c14811f, this.f92643d);
                        fM89519d = bVarM76806m == bVar2 ? f16 + fM89520e5 : f16;
                    } else {
                        i11 = i15;
                        f12 = f10;
                        canvas3 = canvas;
                        f13 = fM89529n;
                        fM89519d = fM89572m;
                    }
                    String str = c14811f.f80670a;
                    if (str != null) {
                        if (z12 && !z11) {
                            fM89519d += bVarM76806m == C14810e.b.LEFT_TO_RIGHT ? fM89520e : -fM89520e;
                        } else if (z11) {
                            fM89519d = fM89572m;
                        }
                        if (bVarM76806m == C14810e.b.RIGHT_TO_LEFT) {
                            fM89519d -= AbstractC18453i.m89519d(this.f92641b, str);
                        }
                        String str2 = c14811f.f80670a;
                        if (z11) {
                            f14 += fM89527l + f13;
                            m87925c(canvas3, fM89519d, f14 + fM89527l, str2);
                        } else {
                            m87925c(canvas3, fM89519d, f14 + fM89527l, str2);
                        }
                        f14 += fM89527l + f13;
                        f15 = 0.0f;
                    } else {
                        f15 += fM89520e5 + f12;
                        z11 = true;
                    }
                    i15 = i11 + 1;
                    fM89529n = f13;
                    f10 = f12;
                }
                return;
            }
            float f17 = f10;
            List<C18446b> listM76805l = this.f92643d.m76805l();
            List<C18446b> listM76804k = this.f92643d.m76804k();
            List<Boolean> listM76803j = this.f92643d.m76803j();
            int i16 = a.f92648b[fVarM76795A.ordinal()];
            float f18 = fM89572m;
            if (i16 != 1) {
                if (i16 != 2) {
                    fM76788e = i16 != 3 ? 0.0f : fM76788e + ((this.f92689a.m89571l() - this.f92643d.f80646y) / 2.0f);
                } else {
                    fM76788e = (this.f92689a.m89571l() - fM76788e) - this.f92643d.f80646y;
                }
            }
            int length = c14811fArrM76807n.length;
            float f19 = f18;
            int i17 = 0;
            int i18 = 0;
            while (i18 < length) {
                float f20 = fM76788e;
                C14811f c14811f2 = c14811fArrM76807n[i18];
                List<C18446b> list4 = listM76804k;
                int i19 = length;
                boolean z13 = c14811f2.f80671b != C14810e.c.NONE;
                float fM89520e6 = Float.isNaN(c14811f2.f80672c) ? fM89520e3 : AbstractC18453i.m89520e(c14811f2.f80672c);
                if (i18 < listM76803j.size() && listM76803j.get(i18).booleanValue()) {
                    f20 += fM89527l + fM89529n;
                    f19 = f18;
                }
                if (f19 == f18 && dVarM76814u == C14810e.d.CENTER && i17 < listM76805l.size()) {
                    f19 += (bVarM76806m == C14810e.b.RIGHT_TO_LEFT ? listM76805l.get(i17).f94071c : -listM76805l.get(i17).f94071c) / 2.0f;
                    i17++;
                }
                float f21 = f19;
                int i20 = i17;
                float f22 = f21;
                boolean z14 = c14811f2.f80670a == null;
                if (z13) {
                    if (bVarM76806m == C14810e.b.RIGHT_TO_LEFT) {
                        f22 -= fM89520e6;
                    }
                    float f23 = f22;
                    z10 = z13;
                    i10 = i18;
                    list = listM76805l;
                    list2 = list4;
                    list3 = listM76803j;
                    m87924b(canvas, f23, f20 + fM89516a, c14811f2, this.f92643d);
                    canvas2 = canvas;
                    f22 = bVarM76806m == C14810e.b.LEFT_TO_RIGHT ? f23 + fM89520e6 : f23;
                } else {
                    list = listM76805l;
                    z10 = z13;
                    list2 = list4;
                    list3 = listM76803j;
                    i10 = i18;
                    canvas2 = canvas;
                }
                if (z14) {
                    f11 = bVarM76806m == C14810e.b.RIGHT_TO_LEFT ? -f17 : f17;
                } else {
                    if (z10) {
                        f22 += bVarM76806m == C14810e.b.RIGHT_TO_LEFT ? -fM89520e : fM89520e;
                    }
                    C14810e.b bVar3 = C14810e.b.RIGHT_TO_LEFT;
                    if (bVarM76806m == bVar3) {
                        f22 -= list2.get(i10).f94071c;
                    }
                    m87925c(canvas2, f22, f20 + fM89527l, c14811f2.f80670a);
                    if (bVarM76806m == C14810e.b.LEFT_TO_RIGHT) {
                        f22 += list2.get(i10).f94071c;
                    }
                    f11 = bVarM76806m == bVar3 ? -fM89520e2 : fM89520e2;
                }
                i18 = i10 + 1;
                f19 = f22 + f11;
                i17 = i20;
                listM76804k = list2;
                fM76788e = f20;
                listM76803j = list3;
                length = i19;
                listM76805l = list;
            }
        }
    }
}
