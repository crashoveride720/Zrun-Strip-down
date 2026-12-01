package com.github.mikephil.charting.charts;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import com.github.mikephil.charting.data.BarEntry;
import com.zijun.voicelib.llm.LlmConfig;
import p412jb.C14813h;
import p412jb.C14814i;
import p436kb.C15273a;
import p479mb.C15941a;
import p479mb.C15943c;
import p494nb.InterfaceC16445a;
import p513ob.InterfaceC16733a;
import p602rb.C18031b;

/* JADX INFO: loaded from: classes3.dex */
public class BarChart extends BarLineChartBase<C15273a> implements InterfaceC16445a {

    /* JADX INFO: renamed from: n0 */
    public boolean f41652n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f41653o0;

    /* JADX INFO: renamed from: p0 */
    public boolean f41654p0;

    /* JADX INFO: renamed from: q0 */
    public boolean f41655q0;

    public BarChart(Context context) {
        super(context);
        this.f41652n0 = false;
        this.f41653o0 = true;
        this.f41654p0 = false;
        this.f41655q0 = false;
    }

    /* JADX INFO: renamed from: O */
    public void mo45002O(BarEntry barEntry, RectF rectF) {
        InterfaceC16733a interfaceC16733a = (InterfaceC16733a) ((C15273a) this.f41696b).m79071g(barEntry);
        if (interfaceC16733a == null) {
            rectF.set(Float.MIN_VALUE, Float.MIN_VALUE, Float.MIN_VALUE, Float.MIN_VALUE);
            return;
        }
        float y10 = barEntry.getY();
        float x10 = barEntry.getX();
        float fM79040u = ((C15273a) this.f41696b).m79040u() / 2.0f;
        float f10 = x10 - fM79040u;
        float f11 = x10 + fM79040u;
        float f12 = y10 >= LlmConfig.TEMPERATURE_MIN ? y10 : 0.0f;
        if (y10 > LlmConfig.TEMPERATURE_MIN) {
            y10 = 0.0f;
        }
        rectF.set(f10, f12, f11, y10);
        getTransformer(interfaceC16733a.mo79046H()).m89515m(rectF);
    }

    @Override // p494nb.InterfaceC16445a
    /* JADX INFO: renamed from: a */
    public boolean mo45003a() {
        return this.f41653o0;
    }

    @Override // p494nb.InterfaceC16445a
    /* JADX INFO: renamed from: b */
    public boolean mo45004b() {
        return this.f41652n0;
    }

    @Override // p494nb.InterfaceC16445a
    /* JADX INFO: renamed from: d */
    public boolean mo45005d() {
        return this.f41654p0;
    }

    public RectF getBarBounds(BarEntry barEntry) {
        RectF rectF = new RectF();
        mo45002O(barEntry, rectF);
        return rectF;
    }

    @Override // p494nb.InterfaceC16445a
    public C15273a getBarData() {
        return (C15273a) this.f41696b;
    }

    @Override // com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: k */
    public C15943c mo45006k(float f10, float f11) {
        if (this.f41696b == 0) {
            Log.e("MPAndroidChart", "Can't select by touch. No data set.");
            return null;
        }
        C15943c c15943cMo81436a = getHighlighter().mo81436a(f10, f11);
        return (c15943cMo81436a == null || !mo45004b()) ? c15943cMo81436a : new C15943c(c15943cMo81436a.m81452e(), c15943cMo81436a.m81454g(), c15943cMo81436a.m81453f(), c15943cMo81436a.m81455h(), c15943cMo81436a.m81450c(), -1, c15943cMo81436a.m81449b());
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        super.mo45007m();
        this.f41710p = new C18031b(this, this.f41713s, this.f41712r);
        setHighlighter(new C15941a(this));
        getXAxis().m76764L(0.5f);
        getXAxis().m76763K(0.5f);
    }

    public void setDrawBarShadow(boolean z10) {
        this.f41654p0 = z10;
    }

    public void setDrawValueAboveBar(boolean z10) {
        this.f41653o0 = z10;
    }

    public void setFitBars(boolean z10) {
        this.f41655q0 = z10;
    }

    public void setHighlightFullBarEnabled(boolean z10) {
        this.f41652n0 = z10;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    /* JADX INFO: renamed from: v */
    public void mo45008v() {
        boolean z10 = this.f41655q0;
        C14813h c14813h = this.f41703i;
        if (z10) {
            c14813h.mo76766i(((C15273a) this.f41696b).m79079o() - (((C15273a) this.f41696b).m79040u() / 2.0f), ((C15273a) this.f41696b).m79078n() + (((C15273a) this.f41696b).m79040u() / 2.0f));
        } else {
            c14813h.mo76766i(((C15273a) this.f41696b).m79079o(), ((C15273a) this.f41696b).m79078n());
        }
        C14814i c14814i = this.f41672T;
        C15273a c15273a = (C15273a) this.f41696b;
        C14814i.a aVar = C14814i.a.LEFT;
        c14814i.mo76766i(c15273a.m79083s(aVar), ((C15273a) this.f41696b).m79081q(aVar));
        C14814i c14814i2 = this.f41673U;
        C15273a c15273a2 = (C15273a) this.f41696b;
        C14814i.a aVar2 = C14814i.a.RIGHT;
        c14814i2.mo76766i(c15273a2.m79083s(aVar2), ((C15273a) this.f41696b).m79081q(aVar2));
    }

    public BarChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f41652n0 = false;
        this.f41653o0 = true;
        this.f41654p0 = false;
        this.f41655q0 = false;
    }

    public BarChart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f41652n0 = false;
        this.f41653o0 = true;
        this.f41654p0 = false;
        this.f41655q0 = false;
    }
}
