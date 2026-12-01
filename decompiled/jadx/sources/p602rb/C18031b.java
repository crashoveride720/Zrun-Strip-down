package p602rb;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.artillery.wechat.model.ResultKt;
import com.github.mikephil.charting.data.BarEntry;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import gb.C13929a;
import java.util.List;
import lb.AbstractC15676e;
import p367hb.C14202b;
import p436kb.C15273a;
import p479mb.C15943c;
import p479mb.C15949i;
import p494nb.InterfaceC16445a;
import p513ob.InterfaceC16733a;
import sb.AbstractC18453i;
import sb.C18449e;
import sb.C18451g;
import sb.C18454j;

/* JADX INFO: renamed from: rb.b */
/* JADX INFO: loaded from: classes3.dex */
public class C18031b extends AbstractC18032c {

    /* JADX INFO: renamed from: h */
    public InterfaceC16445a f92624h;

    /* JADX INFO: renamed from: i */
    public RectF f92625i;

    /* JADX INFO: renamed from: j */
    public C14202b[] f92626j;

    /* JADX INFO: renamed from: k */
    public Paint f92627k;

    /* JADX INFO: renamed from: l */
    public Paint f92628l;

    /* JADX INFO: renamed from: m */
    public RectF f92629m;

    public C18031b(InterfaceC16445a interfaceC16445a, C13929a c13929a, C18454j c18454j) {
        super(c13929a, c18454j);
        this.f92625i = new RectF();
        this.f92629m = new RectF();
        this.f92624h = interfaceC16445a;
        Paint paint = new Paint(1);
        this.f92637d = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f92637d.setColor(Color.rgb(0, 0, 0));
        this.f92637d.setAlpha(UMErrorCode.E_UM_BE_NOT_MAINPROCESS);
        Paint paint2 = new Paint(1);
        this.f92627k = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint(1);
        this.f92628l = paint3;
        paint3.setStyle(Paint.Style.STROKE);
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: b */
    public void mo87909b(Canvas canvas) {
        C15273a barData = this.f92624h.getBarData();
        for (int i10 = 0; i10 < barData.m79070f(); i10++) {
            InterfaceC16733a interfaceC16733a = (InterfaceC16733a) barData.mo79069e(i10);
            if (interfaceC16733a.isVisible()) {
                mo87914j(canvas, interfaceC16733a, i10);
            }
        }
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: c */
    public void mo87910c(Canvas canvas) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: d */
    public void mo87911d(Canvas canvas, C15943c[] c15943cArr) {
        float y10;
        float f10;
        C15273a barData = this.f92624h.getBarData();
        for (C15943c c15943c : c15943cArr) {
            InterfaceC16733a interfaceC16733a = (InterfaceC16733a) barData.mo79069e(c15943c.m81450c());
            if (interfaceC16733a != null && interfaceC16733a.mo79064y0()) {
                BarEntry barEntry = (BarEntry) interfaceC16733a.mo79095U(c15943c.m81452e(), c15943c.m81454g());
                if (m87918h(barEntry, interfaceC16733a)) {
                    C18451g transformer = this.f92624h.getTransformer(interfaceC16733a.mo79046H());
                    this.f92637d.setColor(interfaceC16733a.mo79041t0());
                    this.f92637d.setAlpha(interfaceC16733a.m83800o0());
                    if (c15943c.m81451d() < 0 || !barEntry.isStacked()) {
                        y10 = barEntry.getY();
                        f10 = LlmConfig.TEMPERATURE_MIN;
                    } else if (this.f92624h.mo45004b()) {
                        y10 = barEntry.getPositiveSum();
                        f10 = -barEntry.getNegativeSum();
                    } else {
                        C15949i c15949i = barEntry.getRanges()[c15943c.m81451d()];
                        float f11 = c15949i.f84483a;
                        f10 = c15949i.f84484b;
                        y10 = f11;
                    }
                    mo87916l(barEntry.getX(), y10, f10, barData.m79040u() / 2.0f, transformer);
                    mo87917m(c15943c, this.f92625i);
                    canvas.drawRect(this.f92625i, this.f92637d);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: e */
    public void mo87912e(Canvas canvas) {
        List list;
        C18449e c18449e;
        int i10;
        int i11;
        C18451g c18451g;
        float f10;
        int i12;
        float f11;
        float f12;
        float f13;
        float f14;
        boolean z10;
        int i13;
        C18449e c18449e2;
        C18031b c18031b = this;
        if (c18031b.mo87922g(c18031b.f92624h)) {
            List listM79072h = c18031b.f92624h.getBarData().m79072h();
            float fM89520e = AbstractC18453i.m89520e(4.5f);
            boolean zMo45003a = c18031b.f92624h.mo45003a();
            int i14 = 0;
            while (i14 < c18031b.f92624h.getBarData().m79070f()) {
                InterfaceC16733a interfaceC16733a = (InterfaceC16733a) listM79072h.get(i14);
                if (c18031b.m87919i(interfaceC16733a)) {
                    c18031b.m87921a(interfaceC16733a);
                    boolean zMo45023c = c18031b.f92624h.mo45023c(interfaceC16733a.mo79046H());
                    float fM89516a = AbstractC18453i.m89516a(c18031b.f92639f, ResultKt.QUERY_DEVICE_TYPE);
                    float f15 = zMo45003a ? -fM89520e : fM89516a + fM89520e;
                    float f16 = zMo45003a ? fM89516a + fM89520e : -fM89520e;
                    if (zMo45023c) {
                        f15 = (-f15) - fM89516a;
                        f16 = (-f16) - fM89516a;
                    }
                    float f17 = f15;
                    float f18 = f16;
                    C14202b c14202b = c18031b.f92626j[i14];
                    float fM73709d = c18031b.f92635b.m73709d();
                    AbstractC15676e abstractC15676eMo79058q = interfaceC16733a.mo79058q();
                    C18449e c18449eM89491d = C18449e.m89491d(interfaceC16733a.mo79061w0());
                    c18449eM89491d.f94078c = AbstractC18453i.m89520e(c18449eM89491d.f94078c);
                    c18449eM89491d.f94079d = AbstractC18453i.m89520e(c18449eM89491d.f94079d);
                    if (interfaceC16733a.m83801r0()) {
                        list = listM79072h;
                        c18449e = c18449eM89491d;
                        C18451g transformer = c18031b.f92624h.getTransformer(interfaceC16733a.mo79046H());
                        int i15 = 0;
                        int length = 0;
                        while (i15 < interfaceC16733a.mo79101v0() * c18031b.f92635b.m73708c()) {
                            BarEntry barEntry = (BarEntry) interfaceC16733a.mo79100s(i15);
                            float[] yVals = barEntry.getYVals();
                            float[] fArr = c14202b.f78332b;
                            float f19 = (fArr[length] + fArr[length + 2]) / 2.0f;
                            int iMo79062x = interfaceC16733a.mo79062x(i15);
                            if (yVals == null) {
                                C18451g c18451g2 = transformer;
                                if (!c18031b.f92689a.m89585z(f19)) {
                                    break;
                                }
                                i10 = i15;
                                int i16 = length + 1;
                                if (c18031b.f92689a.m89544C(c14202b.f78332b[i16]) && c18031b.f92689a.m89584y(f19)) {
                                    if (interfaceC16733a.mo79043F()) {
                                        String strM80383b = abstractC15676eMo79058q.m80383b(barEntry);
                                        float f20 = c14202b.f78332b[i16];
                                        float f21 = barEntry.getY() >= LlmConfig.TEMPERATURE_MIN ? f17 : f18;
                                        f13 = f19;
                                        c18451g = c18451g2;
                                        c18031b.mo87915k(canvas, strM80383b, f13, f20 + f21, iMo79062x);
                                    } else {
                                        c18451g = c18451g2;
                                        f13 = f19;
                                    }
                                    if (barEntry.getIcon() == null || !interfaceC16733a.mo79050W()) {
                                        i11 = i14;
                                    } else {
                                        Drawable icon = barEntry.getIcon();
                                        float f22 = c14202b.f78332b[i16] + (barEntry.getY() >= LlmConfig.TEMPERATURE_MIN ? f17 : f18);
                                        i11 = i14;
                                        AbstractC18453i.m89521f(canvas, icon, (int) (f13 + c18449e.f94078c), (int) (f22 + c18449e.f94079d), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                                    }
                                } else {
                                    zMo45003a = zMo45003a;
                                    i11 = i14;
                                    transformer = c18451g2;
                                    c18031b = c18031b;
                                    fM89520e = fM89520e;
                                    i15 = i10;
                                }
                                i14 = i11;
                                zMo45003a = zMo45003a;
                            } else {
                                i10 = i15;
                                BarEntry barEntry2 = barEntry;
                                float f23 = f19;
                                zMo45003a = zMo45003a;
                                i11 = i14;
                                int i17 = iMo79062x;
                                C18031b c18031b2 = c18031b;
                                yVals = yVals;
                                fM89520e = fM89520e;
                                c18451g = transformer;
                                int length2 = yVals.length * 2;
                                float[] fArr2 = new float[length2];
                                float f24 = -barEntry2.getNegativeSum();
                                float f25 = 0.0f;
                                int i18 = 0;
                                int i19 = 0;
                                while (i18 < length2) {
                                    float f26 = yVals[i19];
                                    if (f26 == LlmConfig.TEMPERATURE_MIN && (f25 == LlmConfig.TEMPERATURE_MIN || f24 == LlmConfig.TEMPERATURE_MIN)) {
                                        f12 = f24;
                                        f24 = f26;
                                    } else if (f26 >= LlmConfig.TEMPERATURE_MIN) {
                                        f25 += f26;
                                        f12 = f24;
                                        f24 = f25;
                                    } else {
                                        f12 = f24 - f26;
                                    }
                                    fArr2[i18 + 1] = f24 * fM73709d;
                                    i18 += 2;
                                    i19++;
                                    f24 = f12;
                                }
                                c18451g.m89510h(fArr2);
                                int i20 = 0;
                                while (i20 < length2) {
                                    float f27 = yVals[i20 / 2];
                                    int i21 = length2;
                                    float f28 = fArr2[i20 + 1] + (((f27 > LlmConfig.TEMPERATURE_MIN ? 1 : (f27 == LlmConfig.TEMPERATURE_MIN ? 0 : -1)) == 0 && (f24 > LlmConfig.TEMPERATURE_MIN ? 1 : (f24 == LlmConfig.TEMPERATURE_MIN ? 0 : -1)) == 0 && (f25 > LlmConfig.TEMPERATURE_MIN ? 1 : (f25 == LlmConfig.TEMPERATURE_MIN ? 0 : -1)) > 0) || (f27 > LlmConfig.TEMPERATURE_MIN ? 1 : (f27 == LlmConfig.TEMPERATURE_MIN ? 0 : -1)) < 0 ? f18 : f17);
                                    float[] fArr3 = fArr2;
                                    if (!c18031b2.f92689a.m89585z(f23)) {
                                        break;
                                    }
                                    if (c18031b2.f92689a.m89544C(f28) && c18031b2.f92689a.m89584y(f23)) {
                                        if (interfaceC16733a.mo79043F()) {
                                            BarEntry barEntry3 = barEntry2;
                                            String strM80384c = abstractC15676eMo79058q.m80384c(f27, barEntry3);
                                            f11 = f28;
                                            barEntry2 = barEntry3;
                                            c18031b2.mo87915k(canvas, strM80384c, f23, f11, i17);
                                        } else {
                                            f11 = f28;
                                        }
                                        f10 = f23;
                                        i12 = i17;
                                        if (barEntry2.getIcon() != null && interfaceC16733a.mo79050W()) {
                                            Drawable icon2 = barEntry2.getIcon();
                                            AbstractC18453i.m89521f(canvas, icon2, (int) (f10 + c18449e.f94078c), (int) (c18449e.f94079d + f11), icon2.getIntrinsicWidth(), icon2.getIntrinsicHeight());
                                        }
                                    } else {
                                        i20 = i20;
                                        f10 = f23;
                                        i12 = i17;
                                    }
                                    i20 += 2;
                                    c18031b2 = this;
                                    fArr2 = fArr3;
                                    f23 = f10;
                                    length2 = i21;
                                    i17 = i12;
                                }
                            }
                            length = yVals == null ? length + 4 : length + (yVals.length * 4);
                            i15 = i10 + 1;
                            c18031b = this;
                            transformer = c18451g;
                            fM89520e = fM89520e;
                            i14 = i11;
                            zMo45003a = zMo45003a;
                        }
                    } else {
                        int i22 = 0;
                        while (i22 < c14202b.f78332b.length * c18031b.f92635b.m73708c()) {
                            float[] fArr4 = c14202b.f78332b;
                            float f29 = (fArr4[i22] + fArr4[i22 + 2]) / 2.0f;
                            if (!c18031b.f92689a.m89585z(f29)) {
                                break;
                            }
                            int i23 = i22 + 1;
                            if (c18031b.f92689a.m89544C(c14202b.f78332b[i23]) && c18031b.f92689a.m89584y(f29)) {
                                int i24 = i22 / 4;
                                BarEntry barEntry4 = (BarEntry) interfaceC16733a.mo79100s(i24);
                                float y10 = barEntry4.getY();
                                if (interfaceC16733a.mo79043F()) {
                                    C18449e c18449e3 = c18449eM89491d;
                                    String strM80383b2 = abstractC15676eMo79058q.m80383b(barEntry4);
                                    float[] fArr5 = c14202b.f78332b;
                                    c18449e2 = c18449e3;
                                    c18031b.mo87915k(canvas, strM80383b2, f29, y10 >= LlmConfig.TEMPERATURE_MIN ? fArr5[i23] + f17 : fArr5[i22 + 3] + f18, interfaceC16733a.mo79062x(i24));
                                } else {
                                    c18449e2 = c18449eM89491d;
                                }
                                if (barEntry4.getIcon() != null && interfaceC16733a.mo79050W()) {
                                    Drawable icon3 = barEntry4.getIcon();
                                    float[] fArr6 = c14202b.f78332b;
                                    AbstractC18453i.m89521f(canvas, icon3, (int) (f29 + c18449e2.f94078c), (int) ((y10 >= LlmConfig.TEMPERATURE_MIN ? fArr6[i23] + f17 : fArr6[i22 + 3] + f18) + c18449e2.f94079d), icon3.getIntrinsicWidth(), icon3.getIntrinsicHeight());
                                }
                            } else {
                                abstractC15676eMo79058q = abstractC15676eMo79058q;
                                listM79072h = listM79072h;
                                c18449e2 = c18449eM89491d;
                            }
                            i22 += 4;
                            c18449eM89491d = c18449e2;
                            abstractC15676eMo79058q = abstractC15676eMo79058q;
                            listM79072h = listM79072h;
                        }
                        list = listM79072h;
                        c18449e = c18449eM89491d;
                    }
                    f14 = fM89520e;
                    z10 = zMo45003a;
                    i13 = i14;
                    C18449e.m89492f(c18449e);
                } else {
                    list = listM79072h;
                    f14 = fM89520e;
                    z10 = zMo45003a;
                    i13 = i14;
                }
                i14 = i13 + 1;
                c18031b = this;
                fM89520e = f14;
                listM79072h = list;
                zMo45003a = z10;
            }
        }
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: f */
    public void mo87913f() {
        C15273a barData = this.f92624h.getBarData();
        this.f92626j = new C14202b[barData.m79070f()];
        for (int i10 = 0; i10 < this.f92626j.length; i10++) {
            InterfaceC16733a interfaceC16733a = (InterfaceC16733a) barData.mo79069e(i10);
            this.f92626j[i10] = new C14202b(interfaceC16733a.mo79101v0() * 4 * (interfaceC16733a.m83801r0() ? interfaceC16733a.m83803z() : 1), barData.m79070f(), interfaceC16733a.m83801r0());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public void mo87914j(Canvas canvas, InterfaceC16733a interfaceC16733a, int i10) {
        C18451g transformer = this.f92624h.getTransformer(interfaceC16733a.mo79046H());
        this.f92628l.setColor(interfaceC16733a.m83798h());
        this.f92628l.setStrokeWidth(AbstractC18453i.m89520e(interfaceC16733a.m83797X()));
        boolean z10 = interfaceC16733a.m83797X() > LlmConfig.TEMPERATURE_MIN;
        float fM73708c = this.f92635b.m73708c();
        float fM73709d = this.f92635b.m73709d();
        if (this.f92624h.mo45005d()) {
            this.f92627k.setColor(interfaceC16733a.m83799i0());
            float fM79040u = this.f92624h.getBarData().m79040u() / 2.0f;
            int iMin = Math.min((int) Math.ceil(interfaceC16733a.mo79101v0() * fM73708c), interfaceC16733a.mo79101v0());
            for (int i11 = 0; i11 < iMin; i11++) {
                float x10 = ((BarEntry) interfaceC16733a.mo79100s(i11)).getX();
                RectF rectF = this.f92629m;
                rectF.left = x10 - fM79040u;
                rectF.right = x10 + fM79040u;
                transformer.m89515m(rectF);
                if (this.f92689a.m89584y(this.f92629m.right)) {
                    if (!this.f92689a.m89585z(this.f92629m.left)) {
                        break;
                    }
                    this.f92629m.top = this.f92689a.m89569j();
                    this.f92629m.bottom = this.f92689a.m89565f();
                    canvas.drawRect(this.f92629m, this.f92627k);
                }
            }
        }
        C14202b c14202b = this.f92626j[i10];
        c14202b.m74691b(fM73708c, fM73709d);
        c14202b.m74696g(i10);
        c14202b.m74697h(this.f92624h.mo45023c(interfaceC16733a.mo79046H()));
        c14202b.m74695f(this.f92624h.getBarData().m79040u());
        c14202b.mo74694e(interfaceC16733a);
        transformer.m89510h(c14202b.f78332b);
        boolean z11 = interfaceC16733a.mo79063y().size() == 1;
        if (z11) {
            this.f92636c.setColor(interfaceC16733a.mo79048I());
        }
        for (int i12 = 0; i12 < c14202b.m74692c(); i12 += 4) {
            int i13 = i12 + 2;
            if (this.f92689a.m89584y(c14202b.f78332b[i13])) {
                if (!this.f92689a.m89585z(c14202b.f78332b[i12])) {
                    return;
                }
                if (!z11) {
                    this.f92636c.setColor(interfaceC16733a.mo79054g0(i12 / 4));
                }
                interfaceC16733a.m83808Z();
                if (interfaceC16733a.m83807D() != null) {
                    float[] fArr = c14202b.f78332b;
                    float f10 = fArr[i12];
                    float f11 = fArr[i12 + 3];
                    float f12 = fArr[i12 + 1];
                    interfaceC16733a.m83806A0(i12 / 4);
                    throw null;
                }
                float[] fArr2 = c14202b.f78332b;
                int i14 = i12 + 1;
                int i15 = i12 + 3;
                canvas.drawRect(fArr2[i12], fArr2[i14], fArr2[i13], fArr2[i15], this.f92636c);
                if (z10) {
                    float[] fArr3 = c14202b.f78332b;
                    canvas.drawRect(fArr3[i12], fArr3[i14], fArr3[i13], fArr3[i15], this.f92628l);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void mo87915k(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f92639f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f92639f);
    }

    /* JADX INFO: renamed from: l */
    public void mo87916l(float f10, float f11, float f12, float f13, C18451g c18451g) {
        this.f92625i.set(f10 - f13, f11, f10 + f13, f12);
        c18451g.m89513k(this.f92625i, this.f92635b.m73709d());
    }

    /* JADX INFO: renamed from: m */
    public void mo87917m(C15943c c15943c, RectF rectF) {
        c15943c.m81456i(rectF.centerX(), rectF.top);
    }
}
