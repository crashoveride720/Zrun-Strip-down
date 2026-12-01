package com.github.mikephil.charting.charts;

import android.content.Context;
import android.util.AttributeSet;
import p436kb.C15280h;
import p494nb.InterfaceC16448d;
import p602rb.AbstractC18033d;
import p602rb.C18036g;

/* JADX INFO: loaded from: classes3.dex */
public class LineChart extends BarLineChartBase<C15280h> implements InterfaceC16448d {
    public LineChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // p494nb.InterfaceC16448d
    public C15280h getLineData() {
        return (C15280h) this.f41696b;
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        super.mo45007m();
        this.f41710p = new C18036g(this, this.f41713s, this.f41712r);
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AbstractC18033d abstractC18033d = this.f41710p;
        if (abstractC18033d != null && (abstractC18033d instanceof C18036g)) {
            ((C18036g) abstractC18033d).m87937w();
        }
        super.onDetachedFromWindow();
    }
}
