package p602rb;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.data.BarEntry;
import com.zijun.voicelib.llm.LlmConfig;
import gb.C13929a;
import java.util.List;
import lb.AbstractC15676e;
import p367hb.C14202b;
import p367hb.C14203c;
import p436kb.C15273a;
import p479mb.C15943c;
import p494nb.InterfaceC16445a;
import p494nb.InterfaceC16447c;
import p513ob.InterfaceC16733a;
import sb.AbstractC18453i;
import sb.C18449e;
import sb.C18451g;
import sb.C18454j;

/* JADX INFO: renamed from: rb.e */
/* JADX INFO: loaded from: classes3.dex */
public class C18034e extends C18031b {

    /* JADX INFO: renamed from: n */
    public RectF f92640n;

    public C18034e(InterfaceC16445a interfaceC16445a, C13929a c13929a, C18454j c18454j) {
        super(interfaceC16445a, c13929a, c18454j);
        this.f92640n = new RectF();
        this.f92639f.setTextAlign(Paint.Align.LEFT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.C18031b, p602rb.AbstractC18033d
    /* JADX INFO: renamed from: e */
    public void mo87912e(Canvas canvas) {
        List list;
        float f10;
        C18449e c18449e;
        int i10;
        float[] fArr;
        int i11;
        float f11;
        boolean z10;
        int i12;
        float f12;
        C18449e c18449e2;
        C18031b c18031b = this;
        if (c18031b.mo87922g(c18031b.f92624h)) {
            List listM79072h = c18031b.f92624h.getBarData().m79072h();
            float fM89520e = AbstractC18453i.m89520e(5.0f);
            boolean zMo45003a = c18031b.f92624h.mo45003a();
            int i13 = 0;
            while (i13 < c18031b.f92624h.getBarData().m79070f()) {
                InterfaceC16733a interfaceC16733a = (InterfaceC16733a) listM79072h.get(i13);
                if (c18031b.m87919i(interfaceC16733a)) {
                    boolean zMo45023c = c18031b.f92624h.mo45023c(interfaceC16733a.mo79046H());
                    c18031b.m87921a(interfaceC16733a);
                    float f13 = 2.0f;
                    float fM89516a = AbstractC18453i.m89516a(c18031b.f92639f, "10") / 2.0f;
                    AbstractC15676e abstractC15676eMo79058q = interfaceC16733a.mo79058q();
                    C14202b c14202b = c18031b.f92626j[i13];
                    float fM73709d = c18031b.f92635b.m73709d();
                    C18449e c18449eM89491d = C18449e.m89491d(interfaceC16733a.mo79061w0());
                    c18449eM89491d.f94078c = AbstractC18453i.m89520e(c18449eM89491d.f94078c);
                    c18449eM89491d.f94079d = AbstractC18453i.m89520e(c18449eM89491d.f94079d);
                    if (interfaceC16733a.m83801r0()) {
                        list = listM79072h;
                        f10 = fM89520e;
                        c18449e = c18449eM89491d;
                        C18451g transformer = c18031b.f92624h.getTransformer(interfaceC16733a.mo79046H());
                        int i14 = 0;
                        int length = 0;
                        while (i14 < interfaceC16733a.mo79101v0() * c18031b.f92635b.m73708c()) {
                            BarEntry barEntry = (BarEntry) interfaceC16733a.mo79100s(i14);
                            int iMo79062x = interfaceC16733a.mo79062x(i14);
                            float[] yVals = barEntry.getYVals();
                            if (yVals == null) {
                                int i15 = length + 1;
                                if (!c18031b.f92689a.m89542A(c14202b.f78332b[i15])) {
                                    break;
                                }
                                if (c18031b.f92689a.m89543B(c14202b.f78332b[length]) && c18031b.f92689a.m89583x(c14202b.f78332b[i15])) {
                                    fArr = yVals;
                                    String strM80383b = abstractC15676eMo79058q.m80383b(barEntry);
                                    float fM89519d = AbstractC18453i.m89519d(c18031b.f92639f, strM80383b);
                                    float f14 = zMo45003a ? f10 : -(fM89519d + f10);
                                    float f15 = zMo45003a ? -(fM89519d + f10) : f10;
                                    if (zMo45023c) {
                                        f14 = (-f14) - fM89519d;
                                        f15 = (-f15) - fM89519d;
                                    }
                                    float f16 = f14;
                                    float f17 = f15;
                                    if (interfaceC16733a.mo79043F()) {
                                        mo87915k(canvas, strM80383b, c14202b.f78332b[length + 2] + (barEntry.getY() >= LlmConfig.TEMPERATURE_MIN ? f16 : f17), c14202b.f78332b[i15] + fM89516a, iMo79062x);
                                    }
                                    if (r23.getIcon() == null || !interfaceC16733a.mo79050W()) {
                                        i10 = i13;
                                    } else {
                                        Drawable icon = r23.getIcon();
                                        float f18 = c14202b.f78332b[length + 2];
                                        if (barEntry.getY() < LlmConfig.TEMPERATURE_MIN) {
                                            f16 = f17;
                                        }
                                        float f19 = c14202b.f78332b[i15];
                                        i10 = i13;
                                        AbstractC18453i.m89521f(canvas, icon, (int) (f18 + f16 + c18449e.f94078c), (int) (f19 + c18449e.f94079d), icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                                    }
                                }
                            } else {
                                BarEntry barEntry2 = barEntry;
                                zMo45003a = zMo45003a;
                                i10 = i13;
                                C18031b c18031b2 = c18031b;
                                fArr = yVals;
                                int length2 = fArr.length * 2;
                                float[] fArr2 = new float[length2];
                                float f20 = -barEntry2.getNegativeSum();
                                float f21 = 0.0f;
                                int i16 = 0;
                                int i17 = 0;
                                while (i16 < length2) {
                                    float f22 = fArr[i17];
                                    if (f22 == LlmConfig.TEMPERATURE_MIN && (f21 == LlmConfig.TEMPERATURE_MIN || f20 == LlmConfig.TEMPERATURE_MIN)) {
                                        float f23 = f20;
                                        f20 = f22;
                                        f11 = f23;
                                    } else if (f22 >= LlmConfig.TEMPERATURE_MIN) {
                                        f21 += f22;
                                        f11 = f20;
                                        f20 = f21;
                                    } else {
                                        f11 = f20 - f22;
                                    }
                                    fArr2[i16] = f20 * fM73709d;
                                    i16 += 2;
                                    i17++;
                                    f20 = f11;
                                }
                                transformer.m89510h(fArr2);
                                int i18 = 0;
                                while (i18 < length2) {
                                    float f24 = fArr[i18 / 2];
                                    BarEntry barEntry3 = barEntry2;
                                    int i19 = i18;
                                    String strM80384c = abstractC15676eMo79058q.m80384c(f24, barEntry3);
                                    int i20 = length2;
                                    float fM89519d2 = AbstractC18453i.m89519d(c18031b2.f92639f, strM80384c);
                                    float f25 = zMo45003a ? f10 : -(fM89519d2 + f10);
                                    float[] fArr3 = fArr2;
                                    float f26 = zMo45003a ? -(fM89519d2 + f10) : f10;
                                    if (zMo45023c) {
                                        f25 = (-f25) - fM89519d2;
                                        f26 = (-f26) - fM89519d2;
                                    }
                                    boolean z11 = (f24 == LlmConfig.TEMPERATURE_MIN && f20 == LlmConfig.TEMPERATURE_MIN && f21 > LlmConfig.TEMPERATURE_MIN) || f24 < LlmConfig.TEMPERATURE_MIN;
                                    float f27 = fArr3[i19];
                                    if (z11) {
                                        f25 = f26;
                                    }
                                    float f28 = f27 + f25;
                                    float[] fArr4 = c14202b.f78332b;
                                    float f29 = (fArr4[length + 1] + fArr4[length + 3]) / 2.0f;
                                    if (!c18031b2.f92689a.m89542A(f29)) {
                                        break;
                                    }
                                    if (c18031b2.f92689a.m89543B(f28) && c18031b2.f92689a.m89583x(f29)) {
                                        if (interfaceC16733a.mo79043F()) {
                                            barEntry2 = barEntry3;
                                            c18031b2.mo87915k(canvas, strM80384c, f28, f29 + fM89516a, iMo79062x);
                                        } else {
                                            barEntry2 = barEntry3;
                                        }
                                        i11 = iMo79062x;
                                        if (barEntry2.getIcon() != null && interfaceC16733a.mo79050W()) {
                                            Drawable icon2 = barEntry2.getIcon();
                                            AbstractC18453i.m89521f(canvas, icon2, (int) (f28 + c18449e.f94078c), (int) (f29 + c18449e.f94079d), icon2.getIntrinsicWidth(), icon2.getIntrinsicHeight());
                                        }
                                    } else {
                                        i11 = iMo79062x;
                                        i19 = i19;
                                        barEntry2 = barEntry3;
                                    }
                                    i18 = i19 + 2;
                                    c18031b2 = this;
                                    length2 = i20;
                                    fArr2 = fArr3;
                                    iMo79062x = i11;
                                }
                            }
                            length = fArr == null ? length + 4 : length + (fArr.length * 4);
                            i14++;
                            c18031b = this;
                            i13 = i10;
                            zMo45003a = zMo45003a;
                        }
                    } else {
                        int i21 = 0;
                        while (i21 < c14202b.f78332b.length * c18031b.f92635b.m73708c()) {
                            float[] fArr5 = c14202b.f78332b;
                            int i22 = i21 + 1;
                            float f30 = fArr5[i22];
                            float f31 = (fArr5[i21 + 3] + f30) / f13;
                            if (!c18031b.f92689a.m89542A(f30)) {
                                break;
                            }
                            if (c18031b.f92689a.m89543B(c14202b.f78332b[i21]) && c18031b.f92689a.m89583x(c14202b.f78332b[i22])) {
                                BarEntry barEntry4 = (BarEntry) interfaceC16733a.mo79100s(i21 / 4);
                                float y10 = barEntry4.getY();
                                C18449e c18449e3 = c18449eM89491d;
                                String strM80383b2 = abstractC15676eMo79058q.m80383b(barEntry4);
                                float fM89519d3 = AbstractC18453i.m89519d(c18031b.f92639f, strM80383b2);
                                f12 = f13;
                                float f32 = zMo45003a ? fM89520e : -(fM89519d3 + fM89520e);
                                float f33 = zMo45003a ? -(fM89519d3 + fM89520e) : fM89520e;
                                if (zMo45023c) {
                                    f32 = (-f32) - fM89519d3;
                                    f33 = (-f33) - fM89519d3;
                                }
                                float f34 = f32;
                                float f35 = f33;
                                if (interfaceC16733a.mo79043F()) {
                                    c18449e2 = c18449e3;
                                    c18031b = this;
                                    c18031b.mo87915k(canvas, strM80383b2, c14202b.f78332b[i21 + 2] + (y10 >= LlmConfig.TEMPERATURE_MIN ? f34 : f35), f31 + fM89516a, interfaceC16733a.mo79062x(i21 / 2));
                                } else {
                                    c18031b = this;
                                    c18449e2 = c18449e3;
                                }
                                if (barEntry4.getIcon() != null && interfaceC16733a.mo79050W()) {
                                    Drawable icon3 = barEntry4.getIcon();
                                    float f36 = c14202b.f78332b[i21 + 2];
                                    if (y10 >= LlmConfig.TEMPERATURE_MIN) {
                                        f35 = f34;
                                    }
                                    AbstractC18453i.m89521f(canvas, icon3, (int) (f36 + f35 + c18449e2.f94078c), (int) (f31 + c18449e2.f94079d), icon3.getIntrinsicWidth(), icon3.getIntrinsicHeight());
                                }
                            } else {
                                i21 = i21;
                                listM79072h = listM79072h;
                                fM89520e = fM89520e;
                                f12 = f13;
                                c14202b = c14202b;
                                c18449e2 = c18449eM89491d;
                            }
                            i21 += 4;
                            c14202b = c14202b;
                            c18449eM89491d = c18449e2;
                            f13 = f12;
                            fM89520e = fM89520e;
                            listM79072h = listM79072h;
                        }
                        list = listM79072h;
                        f10 = fM89520e;
                        c18449e = c18449eM89491d;
                    }
                    z10 = zMo45003a;
                    i12 = i13;
                    C18449e.m89492f(c18449e);
                } else {
                    list = listM79072h;
                    f10 = fM89520e;
                    z10 = zMo45003a;
                    i12 = i13;
                }
                i13 = i12 + 1;
                c18031b = this;
                fM89520e = f10;
                listM79072h = list;
                zMo45003a = z10;
            }
        }
    }

    @Override // p602rb.C18031b, p602rb.AbstractC18033d
    /* JADX INFO: renamed from: f */
    public void mo87913f() {
        C15273a barData = this.f92624h.getBarData();
        this.f92626j = new C14203c[barData.m79070f()];
        for (int i10 = 0; i10 < this.f92626j.length; i10++) {
            InterfaceC16733a interfaceC16733a = (InterfaceC16733a) barData.mo79069e(i10);
            this.f92626j[i10] = new C14203c(interfaceC16733a.mo79101v0() * 4 * (interfaceC16733a.m83801r0() ? interfaceC16733a.m83803z() : 1), barData.m79070f(), interfaceC16733a.m83801r0());
        }
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: g */
    public boolean mo87922g(InterfaceC16447c interfaceC16447c) {
        return ((float) interfaceC16447c.getData().m79073i()) < ((float) interfaceC16447c.getMaxVisibleCount()) * this.f92689a.m89577r();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.C18031b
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
                RectF rectF = this.f92640n;
                rectF.top = x10 - fM79040u;
                rectF.bottom = x10 + fM79040u;
                transformer.m89515m(rectF);
                if (this.f92689a.m89542A(this.f92640n.bottom)) {
                    if (!this.f92689a.m89583x(this.f92640n.top)) {
                        break;
                    }
                    this.f92640n.left = this.f92689a.m89567h();
                    this.f92640n.right = this.f92689a.m89568i();
                    canvas.drawRect(this.f92640n, this.f92627k);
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
            int i13 = i12 + 3;
            if (!this.f92689a.m89542A(c14202b.f78332b[i13])) {
                return;
            }
            int i14 = i12 + 1;
            if (this.f92689a.m89583x(c14202b.f78332b[i14])) {
                if (!z11) {
                    this.f92636c.setColor(interfaceC16733a.mo79054g0(i12 / 4));
                }
                float[] fArr = c14202b.f78332b;
                int i15 = i12 + 2;
                canvas.drawRect(fArr[i12], fArr[i14], fArr[i15], fArr[i13], this.f92636c);
                if (z10) {
                    float[] fArr2 = c14202b.f78332b;
                    canvas.drawRect(fArr2[i12], fArr2[i14], fArr2[i15], fArr2[i13], this.f92628l);
                }
            }
        }
    }

    @Override // p602rb.C18031b
    /* JADX INFO: renamed from: k */
    public void mo87915k(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f92639f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f92639f);
    }

    @Override // p602rb.C18031b
    /* JADX INFO: renamed from: l */
    public void mo87916l(float f10, float f11, float f12, float f13, C18451g c18451g) {
        this.f92625i.set(f11, f10 - f13, f12, f10 + f13);
        c18451g.m89514l(this.f92625i, this.f92635b.m73709d());
    }

    @Override // p602rb.C18031b
    /* JADX INFO: renamed from: m */
    public void mo87917m(C15943c c15943c, RectF rectF) {
        c15943c.m81456i(rectF.centerY(), rectF.right);
    }
}
