package p602rb;

import android.graphics.Canvas;
import com.github.mikephil.charting.charts.RadarChart;
import com.zijun.voicelib.llm.LlmConfig;
import p412jb.C14813h;
import p436kb.C15286n;
import sb.AbstractC18453i;
import sb.C18449e;
import sb.C18454j;

/* JADX INFO: renamed from: rb.o */
/* JADX INFO: loaded from: classes3.dex */
public class C18044o extends C18042m {

    /* JADX INFO: renamed from: p */
    public RadarChart f92700p;

    public C18044o(C18454j c18454j, C14813h c14813h, RadarChart radarChart) {
        super(c18454j, c14813h, null);
        this.f92700p = radarChart;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: i */
    public void mo87966i(Canvas canvas) {
        if (this.f92690h.m76789f() && this.f92690h.m76783z()) {
            float fM76827N = this.f92690h.m76827N();
            C18449e c18449eM89490c = C18449e.m89490c(0.5f, 0.25f);
            this.f92621e.setTypeface(this.f92690h.m76786c());
            this.f92621e.setTextSize(this.f92690h.m76785b());
            this.f92621e.setColor(this.f92690h.m76784a());
            float sliceAngle = this.f92700p.getSliceAngle();
            float factor = this.f92700p.getFactor();
            C18449e centerOffsets = this.f92700p.getCenterOffsets();
            C18449e c18449eM89490c2 = C18449e.m89490c(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            for (int i10 = 0; i10 < ((C15286n) this.f92700p.getData()).m79077m().mo79101v0(); i10++) {
                float f10 = i10;
                String strM80382a = this.f92690h.m76778u().m80382a(f10, this.f92690h);
                AbstractC18453i.m89533r(centerOffsets, (this.f92700p.getYRange() * factor) + (this.f92690h.f80690L / 2.0f), ((f10 * sliceAngle) + this.f92700p.getRotationAngle()) % 360.0f, c18449eM89490c2);
                m87963f(canvas, strM80382a, c18449eM89490c2.f94078c, c18449eM89490c2.f94079d - (this.f92690h.f80691M / 2.0f), c18449eM89490c, fM76827N);
            }
            C18449e.m89492f(centerOffsets);
            C18449e.m89492f(c18449eM89490c2);
            C18449e.m89492f(c18449eM89490c);
        }
    }

    @Override // p602rb.C18042m
    /* JADX INFO: renamed from: n */
    public void mo87971n(Canvas canvas) {
    }
}
