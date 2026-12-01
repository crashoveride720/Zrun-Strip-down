package p392ib;

import android.graphics.RectF;
import android.util.Log;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.data.BarEntry;
import com.zijun.voicelib.llm.LlmConfig;
import p412jb.C14813h;
import p412jb.C14814i;
import p436kb.C15273a;
import p479mb.C15943c;
import p479mb.C15944d;
import p513ob.InterfaceC16733a;
import p602rb.C18034e;
import p602rb.C18043n;
import p602rb.C18046q;
import sb.AbstractC18453i;
import sb.C18447c;
import sb.C18451g;
import sb.C18452h;

/* JADX INFO: renamed from: ib.a */
/* JADX INFO: loaded from: classes3.dex */
public class C14579a extends BarChart {

    /* JADX INFO: renamed from: r0 */
    public RectF f79785r0;

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    /* JADX INFO: renamed from: M */
    public void mo45021M() {
        C18451g c18451g = this.f41677b0;
        C14814i c14814i = this.f41673U;
        float f10 = c14814i.f80592H;
        float f11 = c14814i.f80593I;
        C14813h c14813h = this.f41703i;
        c18451g.m89512j(f10, f11, c14813h.f80593I, c14813h.f80592H);
        C18451g c18451g2 = this.f41676a0;
        C14814i c14814i2 = this.f41672T;
        float f12 = c14814i2.f80592H;
        float f13 = c14814i2.f80593I;
        C14813h c14813h2 = this.f41703i;
        c18451g2.m89512j(f12, f13, c14813h2.f80593I, c14813h2.f80592H);
    }

    @Override // com.github.mikephil.charting.charts.BarChart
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
        rectF.set(f12, f10, y10, f11);
        getTransformer(interfaceC16733a.mo79046H()).m89515m(rectF);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: f */
    public void mo45024f() {
        m45027w(this.f79785r0);
        RectF rectF = this.f79785r0;
        float f10 = rectF.left + LlmConfig.TEMPERATURE_MIN;
        float fM76835R = rectF.top + LlmConfig.TEMPERATURE_MIN;
        float f11 = rectF.right + LlmConfig.TEMPERATURE_MIN;
        float fM76835R2 = rectF.bottom + LlmConfig.TEMPERATURE_MIN;
        if (this.f41672T.m76845b0()) {
            fM76835R += this.f41672T.m76835R(this.f41674V.m87908c());
        }
        if (this.f41673U.m76845b0()) {
            fM76835R2 += this.f41673U.m76835R(this.f41675W.m87908c());
        }
        C14813h c14813h = this.f41703i;
        float f12 = c14813h.f80690L;
        if (c14813h.m76789f()) {
            if (this.f41703i.m76828O() == C14813h.a.BOTTOM) {
                f10 += f12;
            } else if (this.f41703i.m76828O() == C14813h.a.TOP) {
                f11 += f12;
            } else if (this.f41703i.m76828O() == C14813h.a.BOTH_SIDED) {
                f10 += f12;
                f11 += f12;
            }
        }
        float extraTopOffset = fM76835R + getExtraTopOffset();
        float extraRightOffset = f11 + getExtraRightOffset();
        float extraBottomOffset = fM76835R2 + getExtraBottomOffset();
        float extraLeftOffset = f10 + getExtraLeftOffset();
        float fM89520e = AbstractC18453i.m89520e(this.f41670R);
        this.f41712r.m89551J(Math.max(fM89520e, extraLeftOffset), Math.max(fM89520e, extraTopOffset), Math.max(fM89520e, extraRightOffset), Math.max(fM89520e, extraBottomOffset));
        if (this.f41695a) {
            Log.i("MPAndroidChart", "offsetLeft: " + extraLeftOffset + ", offsetTop: " + extraTopOffset + ", offsetRight: " + extraRightOffset + ", offsetBottom: " + extraBottomOffset);
            StringBuilder sb2 = new StringBuilder("Content: ");
            sb2.append(this.f41712r.m89574o().toString());
            Log.i("MPAndroidChart", sb2.toString());
        }
        m45020L();
        mo45021M();
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, p494nb.InterfaceC16446b
    public float getHighestVisibleX() {
        getTransformer(C14814i.a.LEFT).m89507e(this.f41712r.m89567h(), this.f41712r.m89569j(), this.f41687l0);
        return (float) Math.min(this.f41703i.f80591G, this.f41687l0.f94075d);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, p494nb.InterfaceC16446b
    public float getLowestVisibleX() {
        getTransformer(C14814i.a.LEFT).m89507e(this.f41712r.m89567h(), this.f41712r.m89565f(), this.f41686k0);
        return (float) Math.max(this.f41703i.f80592H, this.f41686k0.f94075d);
    }

    @Override // com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: k */
    public C15943c mo45006k(float f10, float f11) {
        if (this.f41696b != 0) {
            return getHighlighter().mo81436a(f11, f10);
        }
        if (!this.f41695a) {
            return null;
        }
        Log.e("MPAndroidChart", "Can't select by touch. No data set.");
        return null;
    }

    @Override // com.github.mikephil.charting.charts.BarChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    /* JADX INFO: renamed from: m */
    public void mo45007m() {
        this.f41712r = new C18447c();
        super.mo45007m();
        this.f41676a0 = new C18452h(this.f41712r);
        this.f41677b0 = new C18452h(this.f41712r);
        this.f41710p = new C18034e(this, this.f41713s, this.f41712r);
        setHighlighter(new C15944d(this));
        this.f41674V = new C18046q(this.f41712r, this.f41672T, this.f41676a0);
        this.f41675W = new C18046q(this.f41712r, this.f41673U, this.f41677b0);
        this.f41678c0 = new C18043n(this.f41712r, this.f41703i, this.f41676a0, this);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRangeMaximum(float f10) {
        this.f41712r.m89558Q(this.f41703i.f80593I / f10);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase
    public void setVisibleXRangeMinimum(float f10) {
        this.f41712r.m89556O(this.f41703i.f80593I / f10);
    }
}
