package ag;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ag.f */
/* JADX INFO: loaded from: classes4.dex */
public class C0212f extends C0211e {

    /* JADX INFO: renamed from: a */
    public float f805a = -1.0f;

    @Override // ag.C0211e
    /* JADX INFO: renamed from: a */
    public void mo930a(C0220n c0220n, float f10, float f11, float f12) {
        c0220n.m1094o(LlmConfig.TEMPERATURE_MIN, f12 * f11, 180.0f, 180.0f - f10);
        double d10 = f12;
        double d11 = f11;
        c0220n.m1092m((float) (Math.sin(Math.toRadians(f10)) * d10 * d11), (float) (Math.sin(Math.toRadians(90.0f - f10)) * d10 * d11));
    }
}
