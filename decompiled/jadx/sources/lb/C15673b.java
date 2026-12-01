package lb;

import com.zijun.voicelib.llm.LlmConfig;
import p436kb.C15280h;
import p494nb.InterfaceC16448d;
import p513ob.InterfaceC16737e;

/* JADX INFO: renamed from: lb.b */
/* JADX INFO: loaded from: classes3.dex */
public class C15673b implements InterfaceC15675d {
    @Override // lb.InterfaceC15675d
    /* JADX INFO: renamed from: a */
    public float mo80380a(InterfaceC16737e interfaceC16737e, InterfaceC16448d interfaceC16448d) {
        float yChartMax = interfaceC16448d.getYChartMax();
        float yChartMin = interfaceC16448d.getYChartMin();
        C15280h lineData = interfaceC16448d.getLineData();
        if (interfaceC16737e.mo79096d() > LlmConfig.TEMPERATURE_MIN && interfaceC16737e.mo79098m() < LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (lineData.m79080p() > LlmConfig.TEMPERATURE_MIN) {
            yChartMax = 0.0f;
        }
        if (lineData.m79082r() < LlmConfig.TEMPERATURE_MIN) {
            yChartMin = 0.0f;
        }
        return interfaceC16737e.mo79098m() >= LlmConfig.TEMPERATURE_MIN ? yChartMin : yChartMax;
    }
}
