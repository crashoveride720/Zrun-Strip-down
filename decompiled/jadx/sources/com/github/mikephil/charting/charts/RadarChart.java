package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import p412jb.C14810e;
import p412jb.C14813h;
import p412jb.C14814i;
import p436kb.C15286n;
import p479mb.C15948h;
import p602rb.C18040k;
import p602rb.C18044o;
import p602rb.C18047r;
import sb.AbstractC18453i;

/* JADX INFO: loaded from: classes3.dex */
public class RadarChart extends PieRadarChartBase<C15286n> {

    /* JADX INFO: renamed from: H */
    public float f41745H;

    /* JADX INFO: renamed from: I */
    public float f41746I;

    /* JADX INFO: renamed from: J */
    public int f41747J;

    /* JADX INFO: renamed from: K */
    public int f41748K;

    /* JADX INFO: renamed from: L */
    public int f41749L;

    /* JADX INFO: renamed from: M */
    public boolean f41750M;

    /* JADX INFO: renamed from: N */
    public int f41751N;

    /* JADX INFO: renamed from: O */
    public C14814i f41752O;

    /* JADX INFO: renamed from: P */
    public C18047r f41753P;

    /* JADX INFO: renamed from: Q */
    public C18044o f41754Q;

    public RadarChart(Context context) {
        super(context);
        this.f41745H = 2.5f;
        this.f41746I = 1.5f;
        this.f41747J = Color.rgb(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        this.f41748K = Color.rgb(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        this.f41749L = BNExpandConstraintLayout.MIN_DISTANCE;
        this.f41750M = true;
        this.f41751N = 0;
    }

    public float getFactor() {
        RectF rectFM89574o = this.f41712r.m89574o();
        return Math.min(rectFM89574o.width() / 2.0f, rectFM89574o.height() / 2.0f) / this.f41752O.f80593I;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public int getIndexForAngle(float f10) {
        float fM89532q = AbstractC18453i.m89532q(f10 - getRotationAngle());
        float sliceAngle = getSliceAngle();
        int iMo79101v0 = ((C15286n) this.f41696b).m79077m().mo79101v0();
        int i10 = 0;
        while (i10 < iMo79101v0) {
            int i11 = i10 + 1;
            if ((i11 * sliceAngle) - (sliceAngle / 2.0f) > fM89532q) {
                return i10;
            }
            i10 = i11;
        }
        return 0;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public float getRadius() {
        RectF rectFM89574o = this.f41712r.m89574o();
        return Math.min(rectFM89574o.width() / 2.0f, rectFM89574o.height() / 2.0f);
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public float getRequiredBaseOffset() {
        return (this.f41703i.m76789f() && this.f41703i.m76783z()) ? this.f41703i.f80690L : AbstractC18453i.m89520e(10.0f);
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    public float getRequiredLegendOffset() {
        return this.f41709o.m87926d().getTextSize() * 4.0f;
    }

    public int getSkipWebLineCount() {
        return this.f41751N;
    }

    public float getSliceAngle() {
        return 360.0f / ((C15286n) this.f41696b).m79077m().mo79101v0();
    }

    public int getWebAlpha() {
        return this.f41749L;
    }

    public int getWebColor() {
        return this.f41747J;
    }

    public int getWebColorInner() {
        return this.f41748K;
    }

    public float getWebLineWidth() {
        return this.f41745H;
    }

    public float getWebLineWidthInner() {
        return this.f41746I;
    }

    public C14814i getYAxis() {
        return this.f41752O;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public float getYChartMax() {
        return this.f41752O.f80591G;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart, p494nb.InterfaceC16447c
    public float getYChartMin() {
        return this.f41752O.f80592H;
    }

    public float getYRange() {
        return this.f41752O.f80593I;
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        super.mo45007m();
        this.f41752O = new C14814i(C14814i.a.LEFT);
        this.f41745H = AbstractC18453i.m89520e(1.5f);
        this.f41746I = AbstractC18453i.m89520e(0.75f);
        this.f41710p = new C18040k(this, this.f41713s, this.f41712r);
        this.f41753P = new C18047r(this.f41712r, this.f41752O, this);
        this.f41754Q = new C18044o(this.f41712r, this.f41703i, this);
        this.f41711q = new C15948h(this);
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f41696b == 0) {
            return;
        }
        if (this.f41703i.m76789f()) {
            C18044o c18044o = this.f41754Q;
            C14813h c14813h = this.f41703i;
            c18044o.mo87906a(c14813h.f80592H, c14813h.f80591G, false);
        }
        this.f41754Q.mo87966i(canvas);
        if (this.f41750M) {
            this.f41710p.mo87910c(canvas);
        }
        if (this.f41752O.m76789f() && this.f41752O.m76753A()) {
            this.f41753P.mo87981l(canvas);
        }
        this.f41710p.mo87909b(canvas);
        if (m45042t()) {
            this.f41710p.mo87911d(canvas, this.f41719y);
        }
        if (this.f41752O.m76789f() && !this.f41752O.m76753A()) {
            this.f41753P.mo87981l(canvas);
        }
        this.f41753P.mo87978i(canvas);
        this.f41710p.mo87912e(canvas);
        this.f41709o.m87927e(canvas);
        m45033h(canvas);
        m45034i(canvas);
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: q */
    public void mo45025q() {
        if (this.f41696b == 0) {
            return;
        }
        mo45052u();
        C18047r c18047r = this.f41753P;
        C14814i c14814i = this.f41752O;
        c18047r.mo87906a(c14814i.f80592H, c14814i.f80591G, c14814i.m76844a0());
        C18044o c18044o = this.f41754Q;
        C14813h c14813h = this.f41703i;
        c18044o.mo87906a(c14813h.f80592H, c14813h.f80591G, false);
        C14810e c14810e = this.f41706l;
        if (c14810e != null && !c14810e.m76799E()) {
            this.f41709o.m87923a(this.f41696b);
        }
        mo45024f();
    }

    public void setDrawWeb(boolean z10) {
        this.f41750M = z10;
    }

    public void setSkipWebLineCount(int i10) {
        this.f41751N = Math.max(0, i10);
    }

    public void setWebAlpha(int i10) {
        this.f41749L = i10;
    }

    public void setWebColor(int i10) {
        this.f41747J = i10;
    }

    public void setWebColorInner(int i10) {
        this.f41748K = i10;
    }

    public void setWebLineWidth(float f10) {
        this.f41745H = AbstractC18453i.m89520e(f10);
    }

    public void setWebLineWidthInner(float f10) {
        this.f41746I = AbstractC18453i.m89520e(f10);
    }

    @Override // com.github.mikephil.charting.charts.PieRadarChartBase
    /* JADX INFO: renamed from: u */
    public void mo45052u() {
        super.mo45052u();
        C14814i c14814i = this.f41752O;
        C15286n c15286n = (C15286n) this.f41696b;
        C14814i.a aVar = C14814i.a.LEFT;
        c14814i.mo76766i(c15286n.m79083s(aVar), ((C15286n) this.f41696b).m79081q(aVar));
        this.f41703i.mo76766i(LlmConfig.TEMPERATURE_MIN, ((C15286n) this.f41696b).m79077m().mo79101v0());
    }

    public RadarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41745H = 2.5f;
        this.f41746I = 1.5f;
        this.f41747J = Color.rgb(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        this.f41748K = Color.rgb(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        this.f41749L = BNExpandConstraintLayout.MIN_DISTANCE;
        this.f41750M = true;
        this.f41751N = 0;
    }

    public RadarChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41745H = 2.5f;
        this.f41746I = 1.5f;
        this.f41747J = Color.rgb(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        this.f41748K = Color.rgb(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE, UMErrorCode.E_UM_BE_ERROR_WORK_MODE);
        this.f41749L = BNExpandConstraintLayout.MIN_DISTANCE;
        this.f41750M = true;
        this.f41751N = 0;
    }
}
