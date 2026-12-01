package im;

import com.zijun.voicelib.llm.LlmConfig;
import p467lq.C15836a;
import p789zl.C21275b0;
import ro.AbstractC18202c;

/* JADX INFO: renamed from: im.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14663a {

    /* JADX INFO: renamed from: a */
    public static final C14663a f80205a = new C14663a();

    /* JADX INFO: renamed from: a */
    public final double m76311a(double d10, double d11, double d12, double d13) {
        double radians = Math.toRadians(d12 - d10);
        double radians2 = Math.toRadians(d13 - d11);
        double d14 = 2;
        double dPow = Math.pow(Math.sin(radians / d14), d14) + (Math.cos(Math.toRadians(d10)) * Math.cos(Math.toRadians(d12)) * Math.pow(Math.sin(radians2 / d14), d14));
        return d14 * Math.atan2(Math.sqrt(dPow), Math.sqrt(((double) 1) - dPow)) * 6371000.0d;
    }

    /* JADX INFO: renamed from: b */
    public final float m76312b(float f10, double d10, double d11) {
        if (f10 != LlmConfig.TEMPERATURE_MIN) {
            C15836a.f84054a.m80962q("FakeAltitudeHelper").mo80953a("使用真实海拔: " + f10 + "m", new Object[0]);
            return f10;
        }
        C21275b0 c21275b0 = C21275b0.f103086a;
        double dM99163h = C21275b0.m99163h(c21275b0, "fake_altitude_last_lat", LlmConfig.TEMPERATURE_MIN, 2, null);
        double dM99163h2 = C21275b0.m99163h(c21275b0, "fake_altitude_last_lng", LlmConfig.TEMPERATURE_MIN, 2, null);
        float fM99163h = C21275b0.m99163h(c21275b0, "fake_altitude_last_alt", LlmConfig.TEMPERATURE_MIN, 2, null);
        if (fM99163h > LlmConfig.TEMPERATURE_MIN && dM99163h != 0.0d && dM99163h2 != 0.0d) {
            double dM76311a = m76311a(d10, d11, dM99163h, dM99163h2);
            if (dM76311a < 100.0d) {
                C15836a.f84054a.m80962q("FakeAltitudeHelper").mo80953a("距离上次位置" + ((int) dM76311a) + "m < 100m，复用缓存海拔: " + fM99163h + "m", new Object[0]);
                return fM99163h;
            }
        }
        float fMo88504f = AbstractC18202c.f93315a.mo88504f(10, 501) / 10.0f;
        m76313c(d10, d11, fMo88504f);
        C15836a.f84054a.m80962q("FakeAltitudeHelper").mo80953a("海拔为0，生成随机海拔: " + fMo88504f + "m, 位置已缓存", new Object[0]);
        return fMo88504f;
    }

    /* JADX INFO: renamed from: c */
    public final void m76313c(double d10, double d11, float f10) {
        C21275b0 c21275b0 = C21275b0.f103086a;
        c21275b0.m99175p("fake_altitude_last_lat", Float.valueOf((float) d10));
        c21275b0.m99175p("fake_altitude_last_lng", Float.valueOf((float) d11));
        c21275b0.m99175p("fake_altitude_last_alt", Float.valueOf(f10));
    }
}
