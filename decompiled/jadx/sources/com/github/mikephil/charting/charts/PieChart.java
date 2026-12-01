package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p412jb.C14813h;
import p436kb.C15284l;
import p479mb.C15943c;
import p479mb.C15946f;
import p513ob.InterfaceC16740h;
import p602rb.AbstractC18033d;
import p602rb.C18039j;
import sb.AbstractC18453i;
import sb.C18449e;

/* JADX INFO: loaded from: classes3.dex */
public class PieChart extends PieRadarChartBase<C15284l> {

    /* JADX INFO: renamed from: H */
    public RectF f41722H;

    /* JADX INFO: renamed from: I */
    public boolean f41723I;

    /* JADX INFO: renamed from: J */
    public float[] f41724J;

    /* JADX INFO: renamed from: K */
    public float[] f41725K;

    /* JADX INFO: renamed from: L */
    public boolean f41726L;

    /* JADX INFO: renamed from: M */
    public boolean f41727M;

    /* JADX INFO: renamed from: N */
    public boolean f41728N;

    /* JADX INFO: renamed from: O */
    public boolean f41729O;

    /* JADX INFO: renamed from: P */
    public CharSequence f41730P;

    /* JADX INFO: renamed from: Q */
    public C18449e f41731Q;

    /* JADX INFO: renamed from: R */
    public float f41732R;

    /* JADX INFO: renamed from: S */
    public float f41733S;

    /* JADX INFO: renamed from: T */
    public boolean f41734T;

    /* JADX INFO: renamed from: U */
    public float f41735U;

    /* JADX INFO: renamed from: V */
    public float f41736V;

    /* JADX INFO: renamed from: W */
    public float f41737W;

    public PieChart(Context context) {
        super(context);
        this.f41722H = new RectF();
        this.f41723I = true;
        this.f41724J = new float[1];
        this.f41725K = new float[1];
        this.f41726L = true;
        this.f41727M = false;
        this.f41728N = false;
        this.f41729O = false;
        this.f41730P = "";
        this.f41731Q = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f41732R = 50.0f;
        this.f41733S = 55.0f;
        this.f41734T = true;
        this.f41735U = 100.0f;
        this.f41736V = 360.0f;
        this.f41737W = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: A */
    public final float m45043A(float f10, float f11) {
        return (f10 / f11) * this.f41736V;
    }

    /* JADX INFO: renamed from: B */
    public final void m45044B() {
        float f10;
        int iM79073i = ((C15284l) this.f41696b).m79073i();
        int length = this.f41724J.length;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        if (length != iM79073i) {
            this.f41724J = new float[iM79073i];
        } else {
            for (int i10 = 0; i10 < iM79073i; i10++) {
                this.f41724J[i10] = 0.0f;
            }
        }
        if (this.f41725K.length != iM79073i) {
            this.f41725K = new float[iM79073i];
        } else {
            for (int i11 = 0; i11 < iM79073i; i11++) {
                this.f41725K[i11] = 0.0f;
            }
        }
        float fM79132w = ((C15284l) this.f41696b).m79132w();
        List<InterfaceC16740h> listM79072h = ((C15284l) this.f41696b).m79072h();
        float f12 = this.f41737W;
        boolean z10 = f12 != LlmConfig.TEMPERATURE_MIN && ((float) iM79073i) * f12 <= this.f41736V;
        float[] fArr = new float[iM79073i];
        float f13 = 0.0f;
        float f14 = 0.0f;
        int i12 = 0;
        for (int i13 = 0; i13 < ((C15284l) this.f41696b).m79070f(); i13++) {
            InterfaceC16740h interfaceC16740h = listM79072h.get(i13);
            int i14 = 0;
            while (i14 < interfaceC16740h.mo79101v0()) {
                float fM45043A = m45043A(Math.abs(interfaceC16740h.mo79100s(i14).getY()), fM79132w);
                if (z10) {
                    float f15 = this.f41737W;
                    f10 = f11;
                    float f16 = fM45043A - f15;
                    if (f16 <= f10) {
                        fArr[i12] = f15;
                        f13 += -f16;
                    } else {
                        fArr[i12] = fM45043A;
                        f14 += f16;
                    }
                } else {
                    f10 = f11;
                }
                this.f41724J[i12] = fM45043A;
                float[] fArr2 = this.f41725K;
                if (i12 == 0) {
                    fArr2[i12] = fM45043A;
                } else {
                    fArr2[i12] = fArr2[i12 - 1] + fM45043A;
                }
                i12++;
                i14++;
                f11 = f10;
            }
        }
        if (z10) {
            for (int i15 = 0; i15 < iM79073i; i15++) {
                float f17 = fArr[i15];
                float f18 = f17 - (((f17 - this.f41737W) / f14) * f13);
                fArr[i15] = f18;
                float[] fArr3 = this.f41725K;
                if (i15 == 0) {
                    fArr3[0] = fArr[0];
                } else {
                    fArr3[i15] = fArr3[i15 - 1] + f18;
                }
            }
            this.f41724J = fArr;
        }
    }

    /* JADX INFO: renamed from: C */
    public boolean m45045C() {
        return this.f41734T;
    }

    /* JADX INFO: renamed from: D */
    public boolean m45046D() {
        return this.f41723I;
    }

    /* JADX INFO: renamed from: E */
    public boolean m45047E() {
        return this.f41726L;
    }

    /* JADX INFO: renamed from: F */
    public boolean m45048F() {
        return this.f41729O;
    }

    /* JADX INFO: renamed from: G */
    public boolean m45049G() {
        return this.f41727M;
    }

    /* JADX INFO: renamed from: H */
    public boolean m45050H() {
        return this.f41728N;
    }

    /* JADX INFO: renamed from: I */
    public boolean m45051I(int i10) {
        if (!m45042t()) {
            return false;
        }
        int i11 = 0;
        while (true) {
            C15943c[] c15943cArr = this.f41719y;
            if (i11 >= c15943cArr.length) {
                return false;
            }
            if (((int) c15943cArr[i11].m81452e()) == i10) {
                return true;
            }
            i11++;
        }
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: f */
    public void mo45024f() {
        super.mo45024f();
        if (this.f41696b == 0) {
            return;
        }
        float diameter = getDiameter() / 2.0f;
        C18449e centerOffsets = getCenterOffsets();
        float fM83810E = ((C15284l) this.f41696b).m79130u().m83810E();
        RectF rectF = this.f41722H;
        float f10 = centerOffsets.f94078c;
        float f11 = centerOffsets.f94079d;
        rectF.set((f10 - diameter) + fM83810E, (f11 - diameter) + fM83810E, (f10 + diameter) - fM83810E, (f11 + diameter) - fM83810E);
        C18449e.m89492f(centerOffsets);
    }

    public float[] getAbsoluteAngles() {
        return this.f41725K;
    }

    public C18449e getCenterCircleBox() {
        return C18449e.m89490c(this.f41722H.centerX(), this.f41722H.centerY());
    }

    public CharSequence getCenterText() {
        return this.f41730P;
    }

    public C18449e getCenterTextOffset() {
        C18449e c18449e = this.f41731Q;
        return C18449e.m89490c(c18449e.f94078c, c18449e.f94079d);
    }

    public float getCenterTextRadiusPercent() {
        return this.f41735U;
    }

    public RectF getCircleBox() {
        return this.f41722H;
    }

    public int getDataSetIndexForIndex(int i10) {
        List<InterfaceC16740h> listM79072h = ((C15284l) this.f41696b).m79072h();
        for (int i11 = 0; i11 < listM79072h.size(); i11++) {
            if (listM79072h.get(i11).mo79095U(i10, Float.NaN) != null) {
                return i11;
            }
        }
        return -1;
    }

    public float[] getDrawAngles() {
        return this.f41724J;
    }

    public float getHoleRadius() {
        return this.f41732R;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public int getIndexForAngle(float f10) {
        float fM89532q = AbstractC18453i.m89532q(f10 - getRotationAngle());
        int i10 = 0;
        while (true) {
            float[] fArr = this.f41725K;
            if (i10 >= fArr.length) {
                return -1;
            }
            if (fArr[i10] > fM89532q) {
                return i10;
            }
            i10++;
        }
    }

    public float getMaxAngle() {
        return this.f41736V;
    }

    public float getMinAngleForSlices() {
        return this.f41737W;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public float getRadius() {
        RectF rectF = this.f41722H;
        return rectF == null ? LlmConfig.TEMPERATURE_MIN : Math.min(rectF.width() / 2.0f, this.f41722H.height() / 2.0f);
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public float getRequiredBaseOffset() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public float getRequiredLegendOffset() {
        return this.f41709o.m87926d().getTextSize() * 2.0f;
    }

    public float getTransparentCircleRadius() {
        return this.f41733S;
    }

    @Override // com.github.mikephil.charting.charts.Chart
    @Deprecated
    public C14813h getXAxis() {
        throw new RuntimeException("PieChart has no XAxis");
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        super.mo45007m();
        this.f41710p = new C18039j(this, this.f41713s, this.f41712r);
        this.f41703i = null;
        this.f41711q = new C15946f(this);
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AbstractC18033d abstractC18033d = this.f41710p;
        if (abstractC18033d != null && (abstractC18033d instanceof C18039j)) {
            ((C18039j) abstractC18033d).m87956s();
        }
        super.onDetachedFromWindow();
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f41696b == 0) {
            return;
        }
        this.f41710p.mo87909b(canvas);
        if (m45042t()) {
            this.f41710p.mo87911d(canvas, this.f41719y);
        }
        this.f41710p.mo87910c(canvas);
        this.f41710p.mo87912e(canvas);
        this.f41709o.m87927e(canvas);
        m45033h(canvas);
        m45034i(canvas);
    }

    public void setCenterText(CharSequence charSequence) {
        if (charSequence == null) {
            this.f41730P = "";
        } else {
            this.f41730P = charSequence;
        }
    }

    public void setCenterTextColor(int i10) {
        ((C18039j) this.f41710p).m87951n().setColor(i10);
    }

    public void setCenterTextRadiusPercent(float f10) {
        this.f41735U = f10;
    }

    public void setCenterTextSize(float f10) {
        ((C18039j) this.f41710p).m87951n().setTextSize(AbstractC18453i.m89520e(f10));
    }

    public void setCenterTextSizePixels(float f10) {
        ((C18039j) this.f41710p).m87951n().setTextSize(f10);
    }

    public void setCenterTextTypeface(Typeface typeface) {
        ((C18039j) this.f41710p).m87951n().setTypeface(typeface);
    }

    public void setDrawCenterText(boolean z10) {
        this.f41734T = z10;
    }

    public void setDrawEntryLabels(boolean z10) {
        this.f41723I = z10;
    }

    public void setDrawHoleEnabled(boolean z10) {
        this.f41726L = z10;
    }

    public void setDrawRoundedSlices(boolean z10) {
        this.f41729O = z10;
    }

    @Deprecated
    public void setDrawSliceText(boolean z10) {
        this.f41723I = z10;
    }

    public void setDrawSlicesUnderHole(boolean z10) {
        this.f41727M = z10;
    }

    public void setEntryLabelColor(int i10) {
        ((C18039j) this.f41710p).m87952o().setColor(i10);
    }

    public void setEntryLabelTextSize(float f10) {
        ((C18039j) this.f41710p).m87952o().setTextSize(AbstractC18453i.m89520e(f10));
    }

    public void setEntryLabelTypeface(Typeface typeface) {
        ((C18039j) this.f41710p).m87952o().setTypeface(typeface);
    }

    public void setHoleColor(int i10) {
        ((C18039j) this.f41710p).m87953p().setColor(i10);
    }

    public void setHoleRadius(float f10) {
        this.f41732R = f10;
    }

    public void setMaxAngle(float f10) {
        if (f10 > 360.0f) {
            f10 = 360.0f;
        }
        if (f10 < 90.0f) {
            f10 = 90.0f;
        }
        this.f41736V = f10;
    }

    public void setMinAngleForSlices(float f10) {
        float f11 = this.f41736V;
        if (f10 > f11 / 2.0f) {
            f10 = f11 / 2.0f;
        } else if (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 = 0.0f;
        }
        this.f41737W = f10;
    }

    public void setTransparentCircleAlpha(int i10) {
        ((C18039j) this.f41710p).m87954q().setAlpha(i10);
    }

    public void setTransparentCircleColor(int i10) {
        Paint paintM87954q = ((C18039j) this.f41710p).m87954q();
        int alpha = paintM87954q.getAlpha();
        paintM87954q.setColor(i10);
        paintM87954q.setAlpha(alpha);
    }

    public void setTransparentCircleRadius(float f10) {
        this.f41733S = f10;
    }

    public void setUsePercentValues(boolean z10) {
        this.f41728N = z10;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    /* JADX INFO: renamed from: u */
    public void mo45052u() {
        m45044B();
    }

    public PieChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41722H = new RectF();
        this.f41723I = true;
        this.f41724J = new float[1];
        this.f41725K = new float[1];
        this.f41726L = true;
        this.f41727M = false;
        this.f41728N = false;
        this.f41729O = false;
        this.f41730P = "";
        this.f41731Q = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f41732R = 50.0f;
        this.f41733S = 55.0f;
        this.f41734T = true;
        this.f41735U = 100.0f;
        this.f41736V = 360.0f;
        this.f41737W = LlmConfig.TEMPERATURE_MIN;
    }

    public PieChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41722H = new RectF();
        this.f41723I = true;
        this.f41724J = new float[1];
        this.f41725K = new float[1];
        this.f41726L = true;
        this.f41727M = false;
        this.f41728N = false;
        this.f41729O = false;
        this.f41730P = "";
        this.f41731Q = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        this.f41732R = 50.0f;
        this.f41733S = 55.0f;
        this.f41734T = true;
        this.f41735U = 100.0f;
        this.f41736V = 360.0f;
        this.f41737W = LlmConfig.TEMPERATURE_MIN;
    }
}
