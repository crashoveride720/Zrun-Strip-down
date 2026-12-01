package ag;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ag.k */
/* JADX INFO: loaded from: classes4.dex */
public class C0217k extends C0211e {

    /* JADX INFO: renamed from: a */
    public float f857a = -1.0f;

    @Override // ag.C0211e
    /* JADX INFO: renamed from: a */
    public void mo930a(C0220n c0220n, float f10, float f11, float f12) {
        c0220n.m1094o(LlmConfig.TEMPERATURE_MIN, f12 * f11, 180.0f, 180.0f - f10);
        float f13 = f12 * 2.0f * f11;
        c0220n.m1080a(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, f13, f13, 180.0f, f10);
    }
}
