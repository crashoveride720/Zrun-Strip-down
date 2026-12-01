package p479mb;

import com.github.mikephil.charting.charts.RadarChart;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p436kb.C15286n;
import p513ob.InterfaceC16741i;
import sb.AbstractC18453i;
import sb.C18449e;

/* JADX INFO: renamed from: mb.h */
/* JADX INFO: loaded from: classes3.dex */
public class C15948h extends AbstractC15947g<RadarChart> {
    public C15948h(RadarChart radarChart) {
        super(radarChart);
    }

    @Override // p479mb.AbstractC15947g
    /* JADX INFO: renamed from: b */
    public C15943c mo81457b(int i10, float f10, float f11) {
        List<C15943c> listM81458c = m81458c(i10);
        float fM45053v = ((RadarChart) this.f84481a).m45053v(f10, f11) / ((RadarChart) this.f84481a).getFactor();
        C15943c c15943c = null;
        float f12 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < listM81458c.size(); i11++) {
            C15943c c15943c2 = listM81458c.get(i11);
            float fAbs = Math.abs(c15943c2.m81454g() - fM45053v);
            if (fAbs < f12) {
                c15943c = c15943c2;
                f12 = fAbs;
            }
        }
        return c15943c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.github.mikephil.charting.data.Entry, kb.e] */
    /* JADX INFO: renamed from: c */
    public List<C15943c> m81458c(int i10) {
        this.f84482b.clear();
        float fM73708c = ((RadarChart) this.f84481a).getAnimator().m73708c();
        float fM73709d = ((RadarChart) this.f84481a).getAnimator().m73709d();
        float sliceAngle = ((RadarChart) this.f84481a).getSliceAngle();
        float factor = ((RadarChart) this.f84481a).getFactor();
        C18449e c18449eM89490c = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        for (int i11 = 0; i11 < ((C15286n) ((RadarChart) this.f84481a).getData()).m79070f(); i11++) {
            InterfaceC16741i interfaceC16741iMo79069e = ((C15286n) ((RadarChart) this.f84481a).getData()).mo79069e(i11);
            ?? Mo79100s = interfaceC16741iMo79069e.mo79100s(i10);
            float f10 = i10;
            AbstractC18453i.m89533r(((RadarChart) this.f84481a).getCenterOffsets(), (Mo79100s.getY() - ((RadarChart) this.f84481a).getYChartMin()) * factor * fM73709d, (sliceAngle * f10 * fM73708c) + ((RadarChart) this.f84481a).getRotationAngle(), c18449eM89490c);
            this.f84482b.add(new C15943c(f10, Mo79100s.getY(), c18449eM89490c.f94078c, c18449eM89490c.f94079d, i11, interfaceC16741iMo79069e.mo79046H()));
        }
        return this.f84482b;
    }
}
