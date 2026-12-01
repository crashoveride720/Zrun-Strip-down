package p602rb;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.charts.RadarChart;
import com.github.mikephil.charting.data.RadarEntry;
import com.zijun.voicelib.llm.LlmConfig;
import gb.C13929a;
import lb.AbstractC15676e;
import p436kb.C15286n;
import p479mb.C15943c;
import p513ob.InterfaceC16741i;
import sb.AbstractC18453i;
import sb.C18445a;
import sb.C18449e;
import sb.C18454j;

/* JADX INFO: renamed from: rb.k */
/* JADX INFO: loaded from: classes3.dex */
public class C18040k extends AbstractC18037h {

    /* JADX INFO: renamed from: i */
    public RadarChart f92684i;

    /* JADX INFO: renamed from: j */
    public Paint f92685j;

    /* JADX INFO: renamed from: k */
    public Paint f92686k;

    /* JADX INFO: renamed from: l */
    public Path f92687l;

    /* JADX INFO: renamed from: m */
    public Path f92688m;

    public C18040k(RadarChart radarChart, C13929a c13929a, C18454j c18454j) {
        super(c13929a, c18454j);
        this.f92687l = new Path();
        this.f92688m = new Path();
        this.f92684i = radarChart;
        Paint paint = new Paint(1);
        this.f92637d = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.f92637d.setStrokeWidth(2.0f);
        this.f92637d.setColor(Color.rgb(255, 187, 115));
        Paint paint2 = new Paint(1);
        this.f92685j = paint2;
        paint2.setStyle(style);
        this.f92686k = new Paint(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: b */
    public void mo87909b(Canvas canvas) {
        C15286n c15286n = (C15286n) this.f92684i.getData();
        int iMo79101v0 = c15286n.m79077m().mo79101v0();
        for (InterfaceC16741i interfaceC16741i : c15286n.m79072h()) {
            if (interfaceC16741i.isVisible()) {
                m87957n(canvas, interfaceC16741i, iMo79101v0);
            }
        }
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: c */
    public void mo87910c(Canvas canvas) {
        m87960q(canvas);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: d */
    public void mo87911d(Canvas canvas, C15943c[] c15943cArr) {
        C18040k c18040k = this;
        float sliceAngle = c18040k.f92684i.getSliceAngle();
        float factor = c18040k.f92684i.getFactor();
        C18449e centerOffsets = c18040k.f92684i.getCenterOffsets();
        C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        C15286n c15286n = (C15286n) c18040k.f92684i.getData();
        int length = c15943cArr.length;
        int i10 = 0;
        while (i10 < length) {
            C15943c c15943c = c15943cArr[i10];
            InterfaceC16741i interfaceC16741iMo79069e = c15286n.mo79069e(c15943c.m81450c());
            if (interfaceC16741iMo79069e != null && interfaceC16741iMo79069e.mo79064y0()) {
                RadarEntry radarEntry = (RadarEntry) interfaceC16741iMo79069e.mo79100s((int) c15943c.m81452e());
                if (c18040k.m87918h(radarEntry, interfaceC16741iMo79069e)) {
                    AbstractC18453i.m89533r(centerOffsets, (radarEntry.getY() - c18040k.f92684i.getYChartMin()) * factor * c18040k.f92635b.m73709d(), (c15943c.m81452e() * sliceAngle * c18040k.f92635b.m73708c()) + c18040k.f92684i.getRotationAngle(), c18449eM89490c);
                    c15943c.m81456i(c18449eM89490c.f94078c, c18449eM89490c.f94079d);
                    c18040k.m87944j(canvas, c18449eM89490c.f94078c, c18449eM89490c.f94079d, interfaceC16741iMo79069e);
                    if (interfaceC16741iMo79069e.m83824V() && !Float.isNaN(c18449eM89490c.f94078c) && !Float.isNaN(c18449eM89490c.f94079d)) {
                        int iM83826f = interfaceC16741iMo79069e.m83826f();
                        if (iM83826f == 1122867) {
                            iM83826f = interfaceC16741iMo79069e.mo79054g0(0);
                        }
                        if (interfaceC16741iMo79069e.m83823P() < 255) {
                            iM83826f = C18445a.m89481a(iM83826f, interfaceC16741iMo79069e.m83823P());
                        }
                        c18040k.m87958o(canvas, c18449eM89490c, interfaceC16741iMo79069e.m83822O(), interfaceC16741iMo79069e.m83827n(), interfaceC16741iMo79069e.m83825b(), iM83826f, interfaceC16741iMo79069e.m83821K());
                    }
                }
            }
            i10++;
            c18040k = this;
        }
        C18449e.m89492f(centerOffsets);
        C18449e.m89492f(c18449eM89490c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: e */
    public void mo87912e(Canvas canvas) {
        float f10;
        RadarEntry radarEntry;
        AbstractC15676e abstractC15676e;
        C18040k c18040k = this;
        float fM73708c = c18040k.f92635b.m73708c();
        float fM73709d = c18040k.f92635b.m73709d();
        float sliceAngle = c18040k.f92684i.getSliceAngle();
        float factor = c18040k.f92684i.getFactor();
        C18449e centerOffsets = c18040k.f92684i.getCenterOffsets();
        C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        C18449e c18449eM89490c2 = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        float fM89520e = AbstractC18453i.m89520e(5.0f);
        int i10 = 0;
        while (i10 < ((C15286n) c18040k.f92684i.getData()).m79070f()) {
            InterfaceC16741i interfaceC16741iMo79069e = ((C15286n) c18040k.f92684i.getData()).mo79069e(i10);
            if (c18040k.m87919i(interfaceC16741iMo79069e)) {
                c18040k.m87921a(interfaceC16741iMo79069e);
                AbstractC15676e abstractC15676eMo79058q = interfaceC16741iMo79069e.mo79058q();
                C18449e c18449eM89491d = C18449e.m89491d(interfaceC16741iMo79069e.mo79061w0());
                c18449eM89491d.f94078c = AbstractC18453i.m89520e(c18449eM89491d.f94078c);
                c18449eM89491d.f94079d = AbstractC18453i.m89520e(c18449eM89491d.f94079d);
                int i11 = 0;
                while (i11 < interfaceC16741iMo79069e.mo79101v0()) {
                    RadarEntry radarEntry2 = (RadarEntry) interfaceC16741iMo79069e.mo79100s(i11);
                    C18449e c18449e = c18449eM89491d;
                    float f11 = i11 * sliceAngle * fM73708c;
                    AbstractC18453i.m89533r(centerOffsets, (radarEntry2.getY() - c18040k.f92684i.getYChartMin()) * factor * fM73709d, f11 + c18040k.f92684i.getRotationAngle(), c18449eM89490c);
                    if (interfaceC16741iMo79069e.mo79043F()) {
                        AbstractC15676e abstractC15676e2 = abstractC15676eMo79058q;
                        radarEntry = radarEntry2;
                        c18040k = this;
                        abstractC15676e = abstractC15676e2;
                        c18040k.m87959p(canvas, abstractC15676e2.m80387g(radarEntry2), c18449eM89490c.f94078c, c18449eM89490c.f94079d - fM89520e, interfaceC16741iMo79069e.mo79062x(i11));
                    } else {
                        radarEntry = radarEntry2;
                        abstractC15676e = abstractC15676eMo79058q;
                    }
                    if (radarEntry.getIcon() != null && interfaceC16741iMo79069e.mo79050W()) {
                        Drawable icon = radarEntry.getIcon();
                        AbstractC18453i.m89533r(centerOffsets, (radarEntry.getY() * factor * fM73709d) + c18449e.f94079d, f11 + c18040k.f92684i.getRotationAngle(), c18449eM89490c2);
                        float f12 = c18449eM89490c2.f94079d + c18449e.f94078c;
                        c18449eM89490c2.f94079d = f12;
                        AbstractC18453i.m89521f(canvas, icon, (int) c18449eM89490c2.f94078c, (int) f12, icon.getIntrinsicWidth(), icon.getIntrinsicHeight());
                    }
                    i11++;
                    c18449eM89491d = c18449e;
                    interfaceC16741iMo79069e = interfaceC16741iMo79069e;
                    abstractC15676eMo79058q = abstractC15676e;
                    fM73708c = fM73708c;
                }
                f10 = fM73708c;
                C18449e.m89492f(c18449eM89491d);
            } else {
                f10 = fM73708c;
            }
            i10++;
            fM73708c = f10;
        }
        C18449e.m89492f(centerOffsets);
        C18449e.m89492f(c18449eM89490c);
        C18449e.m89492f(c18449eM89490c2);
    }

    @Override // p602rb.AbstractC18033d
    /* JADX INFO: renamed from: f */
    public void mo87913f() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public void m87957n(Canvas canvas, InterfaceC16741i interfaceC16741i, int i10) {
        float fM73708c = this.f92635b.m73708c();
        float fM73709d = this.f92635b.m73709d();
        float sliceAngle = this.f92684i.getSliceAngle();
        float factor = this.f92684i.getFactor();
        C18449e centerOffsets = this.f92684i.getCenterOffsets();
        C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        Path path = this.f92687l;
        path.reset();
        boolean z10 = false;
        for (int i11 = 0; i11 < interfaceC16741i.mo79101v0(); i11++) {
            this.f92636c.setColor(interfaceC16741i.mo79054g0(i11));
            AbstractC18453i.m89533r(centerOffsets, (((RadarEntry) interfaceC16741i.mo79100s(i11)).getY() - this.f92684i.getYChartMin()) * factor * fM73709d, (i11 * sliceAngle * fM73708c) + this.f92684i.getRotationAngle(), c18449eM89490c);
            if (!Float.isNaN(c18449eM89490c.f94078c)) {
                float f10 = c18449eM89490c.f94078c;
                if (z10) {
                    path.lineTo(f10, c18449eM89490c.f94079d);
                } else {
                    path.moveTo(f10, c18449eM89490c.f94079d);
                    z10 = true;
                }
            }
        }
        if (interfaceC16741i.mo79101v0() > i10) {
            path.lineTo(centerOffsets.f94078c, centerOffsets.f94079d);
        }
        path.close();
        if (interfaceC16741i.mo79121e0()) {
            Drawable drawableMo79123p = interfaceC16741i.mo79123p();
            if (drawableMo79123p != null) {
                m87943m(canvas, path, drawableMo79123p);
            } else {
                m87942l(canvas, path, interfaceC16741i.mo79115M(), interfaceC16741i.mo79120c());
            }
        }
        this.f92636c.setStrokeWidth(interfaceC16741i.mo79122g());
        this.f92636c.setStyle(Paint.Style.STROKE);
        if (!interfaceC16741i.mo79121e0() || interfaceC16741i.mo79120c() < 255) {
            canvas.drawPath(path, this.f92636c);
        }
        C18449e.m89492f(centerOffsets);
        C18449e.m89492f(c18449eM89490c);
    }

    /* JADX INFO: renamed from: o */
    public void m87958o(Canvas canvas, C18449e c18449e, float f10, float f11, int i10, int i11, float f12) {
        canvas.save();
        float fM89520e = AbstractC18453i.m89520e(f11);
        float fM89520e2 = AbstractC18453i.m89520e(f10);
        if (i10 != 1122867) {
            Path path = this.f92688m;
            path.reset();
            path.addCircle(c18449e.f94078c, c18449e.f94079d, fM89520e, Path.Direction.CW);
            if (fM89520e2 > LlmConfig.TEMPERATURE_MIN) {
                path.addCircle(c18449e.f94078c, c18449e.f94079d, fM89520e2, Path.Direction.CCW);
            }
            this.f92686k.setColor(i10);
            this.f92686k.setStyle(Paint.Style.FILL);
            canvas.drawPath(path, this.f92686k);
        }
        if (i11 != 1122867) {
            this.f92686k.setColor(i11);
            this.f92686k.setStyle(Paint.Style.STROKE);
            this.f92686k.setStrokeWidth(AbstractC18453i.m89520e(f12));
            canvas.drawCircle(c18449e.f94078c, c18449e.f94079d, fM89520e, this.f92686k);
        }
        canvas.restore();
    }

    /* JADX INFO: renamed from: p */
    public void m87959p(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f92639f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f92639f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public void m87960q(Canvas canvas) {
        float sliceAngle = this.f92684i.getSliceAngle();
        float factor = this.f92684i.getFactor();
        float rotationAngle = this.f92684i.getRotationAngle();
        C18449e centerOffsets = this.f92684i.getCenterOffsets();
        this.f92685j.setStrokeWidth(this.f92684i.getWebLineWidth());
        this.f92685j.setColor(this.f92684i.getWebColor());
        this.f92685j.setAlpha(this.f92684i.getWebAlpha());
        int skipWebLineCount = this.f92684i.getSkipWebLineCount() + 1;
        int iMo79101v0 = ((C15286n) this.f92684i.getData()).m79077m().mo79101v0();
        C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        for (int i10 = 0; i10 < iMo79101v0; i10 += skipWebLineCount) {
            AbstractC18453i.m89533r(centerOffsets, this.f92684i.getYRange() * factor, (i10 * sliceAngle) + rotationAngle, c18449eM89490c);
            canvas.drawLine(centerOffsets.f94078c, centerOffsets.f94079d, c18449eM89490c.f94078c, c18449eM89490c.f94079d, this.f92685j);
        }
        C18449e.m89492f(c18449eM89490c);
        this.f92685j.setStrokeWidth(this.f92684i.getWebLineWidthInner());
        this.f92685j.setColor(this.f92684i.getWebColorInner());
        this.f92685j.setAlpha(this.f92684i.getWebAlpha());
        int i11 = this.f92684i.getYAxis().f80601n;
        C18449e c18449eM89490c2 = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        C18449e c18449eM89490c3 = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = 0;
            while (i13 < ((C15286n) this.f92684i.getData()).m79073i()) {
                float yChartMin = (this.f92684i.getYAxis().f80599l[i12] - this.f92684i.getYChartMin()) * factor;
                AbstractC18453i.m89533r(centerOffsets, yChartMin, (i13 * sliceAngle) + rotationAngle, c18449eM89490c2);
                i13++;
                AbstractC18453i.m89533r(centerOffsets, yChartMin, (i13 * sliceAngle) + rotationAngle, c18449eM89490c3);
                canvas.drawLine(c18449eM89490c2.f94078c, c18449eM89490c2.f94079d, c18449eM89490c3.f94078c, c18449eM89490c3.f94079d, this.f92685j);
            }
        }
        C18449e.m89492f(c18449eM89490c2);
        C18449e.m89492f(c18449eM89490c3);
    }
}
