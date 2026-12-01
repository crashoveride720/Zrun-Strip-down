package p602rb;

import android.graphics.Canvas;
import android.graphics.Path;
import com.github.mikephil.charting.charts.RadarChart;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p412jb.AbstractC14806a;
import p412jb.C14812g;
import p412jb.C14814i;
import p436kb.C15286n;
import sb.AbstractC18453i;
import sb.C18449e;
import sb.C18454j;

/* JADX INFO: renamed from: rb.r */
/* JADX INFO: loaded from: classes3.dex */
public class C18047r extends C18045p {

    /* JADX INFO: renamed from: r */
    public RadarChart f92714r;

    /* JADX INFO: renamed from: s */
    public Path f92715s;

    public C18047r(C18454j c18454j, C14814i c14814i, RadarChart radarChart) {
        super(c18454j, c14814i, null);
        this.f92715s = new Path();
        this.f92714r = radarChart;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @Override // p602rb.AbstractC18030a
    /* JADX INFO: renamed from: b */
    public void mo87907b(float f10, float f11) {
        ?? r10;
        float f12 = f10;
        int iM76775r = this.f92618b.m76775r();
        double dAbs = Math.abs(f11 - f12);
        if (iM76775r == 0 || dAbs <= 0.0d || Double.isInfinite(dAbs)) {
            AbstractC14806a abstractC14806a = this.f92618b;
            abstractC14806a.f80599l = new float[0];
            abstractC14806a.f80600m = new float[0];
            abstractC14806a.f80601n = 0;
            return;
        }
        double dM89540y = AbstractC18453i.m89540y(dAbs / ((double) iM76775r));
        if (this.f92618b.m76755C() && dM89540y < this.f92618b.m76771n()) {
            dM89540y = this.f92618b.m76771n();
        }
        double dM89540y2 = AbstractC18453i.m89540y(Math.pow(10.0d, (int) Math.log10(dM89540y)));
        if (((int) (dM89540y / dM89540y2)) > 5) {
            dM89540y = Math.floor(dM89540y2 * 10.0d);
        }
        boolean zM76779v = this.f92618b.m76779v();
        if (this.f92618b.m76754B()) {
            float f13 = ((float) dAbs) / (iM76775r - 1);
            AbstractC14806a abstractC14806a2 = this.f92618b;
            abstractC14806a2.f80601n = iM76775r;
            if (abstractC14806a2.f80599l.length < iM76775r) {
                abstractC14806a2.f80599l = new float[iM76775r];
            }
            for (int i10 = 0; i10 < iM76775r; i10++) {
                this.f92618b.f80599l[i10] = f12;
                f12 += f13;
            }
        } else {
            double dCeil = dM89540y == 0.0d ? 0.0d : Math.ceil(((double) f12) / dM89540y) * dM89540y;
            if (zM76779v) {
                dCeil -= dM89540y;
            }
            double dM89538w = dM89540y == 0.0d ? 0.0d : AbstractC18453i.m89538w(Math.floor(((double) f11) / dM89540y) * dM89540y);
            if (dM89540y != 0.0d) {
                double d10 = dCeil;
                r10 = zM76779v;
                while (d10 <= dM89538w) {
                    d10 += dM89540y;
                    r10 = (r10 == true ? 1 : 0) + 1;
                }
            } else {
                r10 = zM76779v;
            }
            iM76775r = r10 + 1;
            AbstractC14806a abstractC14806a3 = this.f92618b;
            abstractC14806a3.f80601n = iM76775r;
            if (abstractC14806a3.f80599l.length < iM76775r) {
                abstractC14806a3.f80599l = new float[iM76775r];
            }
            for (int i11 = 0; i11 < iM76775r; i11++) {
                if (dCeil == 0.0d) {
                    dCeil = 0.0d;
                }
                this.f92618b.f80599l[i11] = (float) dCeil;
                dCeil += dM89540y;
            }
        }
        AbstractC14806a abstractC14806a4 = this.f92618b;
        if (dM89540y < 1.0d) {
            abstractC14806a4.f80602o = (int) Math.ceil(-Math.log10(dM89540y));
        } else {
            abstractC14806a4.f80602o = 0;
        }
        if (zM76779v) {
            AbstractC14806a abstractC14806a5 = this.f92618b;
            if (abstractC14806a5.f80600m.length < iM76775r) {
                abstractC14806a5.f80600m = new float[iM76775r];
            }
            float[] fArr = abstractC14806a5.f80599l;
            float f14 = (fArr[1] - fArr[0]) / 2.0f;
            for (int i12 = 0; i12 < iM76775r; i12++) {
                AbstractC14806a abstractC14806a6 = this.f92618b;
                abstractC14806a6.f80600m[i12] = abstractC14806a6.f80599l[i12] + f14;
            }
        }
        AbstractC14806a abstractC14806a7 = this.f92618b;
        float[] fArr2 = abstractC14806a7.f80599l;
        float f15 = fArr2[0];
        abstractC14806a7.f80592H = f15;
        float f16 = fArr2[iM76775r - 1];
        abstractC14806a7.f80591G = f16;
        abstractC14806a7.f80593I = Math.abs(f16 - f15);
    }

    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: i */
    public void mo87978i(Canvas canvas) {
        if (this.f92701h.m76789f() && this.f92701h.m76783z()) {
            this.f92621e.setTypeface(this.f92701h.m76786c());
            this.f92621e.setTextSize(this.f92701h.m76785b());
            this.f92621e.setColor(this.f92701h.m76784a());
            C18449e centerOffsets = this.f92714r.getCenterOffsets();
            C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            float factor = this.f92714r.getFactor();
            boolean zM76842Y = this.f92701h.m76842Y();
            C14814i c14814i = this.f92701h;
            int i10 = zM76842Y ? c14814i.f80601n : c14814i.f80601n - 1;
            for (int i11 = !this.f92701h.m76841X() ? 1 : 0; i11 < i10; i11++) {
                C14814i c14814i2 = this.f92701h;
                AbstractC18453i.m89533r(centerOffsets, (c14814i2.f80599l[i11] - c14814i2.f80592H) * factor, this.f92714r.getRotationAngle(), c18449eM89490c);
                canvas.drawText(this.f92701h.m76770m(i11), c18449eM89490c.f94078c + 10.0f, c18449eM89490c.f94079d, this.f92621e);
            }
            C18449e.m89492f(centerOffsets);
            C18449e.m89492f(c18449eM89490c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.C18045p
    /* JADX INFO: renamed from: l */
    public void mo87981l(Canvas canvas) {
        List<C14812g> listM76776s = this.f92701h.m76776s();
        if (listM76776s == null) {
            return;
        }
        float sliceAngle = this.f92714r.getSliceAngle();
        float factor = this.f92714r.getFactor();
        C18449e centerOffsets = this.f92714r.getCenterOffsets();
        C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        for (int i10 = 0; i10 < listM76776s.size(); i10++) {
            C14812g c14812g = listM76776s.get(i10);
            if (c14812g.m76789f()) {
                this.f92623g.setColor(c14812g.m76824m());
                this.f92623g.setPathEffect(c14812g.m76820i());
                this.f92623g.setStrokeWidth(c14812g.m76825n());
                float fM76823l = (c14812g.m76823l() - this.f92714r.getYChartMin()) * factor;
                Path path = this.f92715s;
                path.reset();
                for (int i11 = 0; i11 < ((C15286n) this.f92714r.getData()).m79077m().mo79101v0(); i11++) {
                    AbstractC18453i.m89533r(centerOffsets, fM76823l, (i11 * sliceAngle) + this.f92714r.getRotationAngle(), c18449eM89490c);
                    if (i11 == 0) {
                        path.moveTo(c18449eM89490c.f94078c, c18449eM89490c.f94079d);
                    } else {
                        path.lineTo(c18449eM89490c.f94078c, c18449eM89490c.f94079d);
                    }
                }
                path.close();
                canvas.drawPath(path, this.f92623g);
            }
        }
        C18449e.m89492f(centerOffsets);
        C18449e.m89492f(c18449eM89490c);
    }
}
