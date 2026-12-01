package p676v7;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: v7.c */
/* JADX INFO: loaded from: classes.dex */
public class C19218c {
    /* JADX INFO: renamed from: a */
    public static float m92792a(float f10) {
        return f10 <= 0.04045f ? f10 / 12.92f : (float) Math.pow((f10 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    /* JADX INFO: renamed from: b */
    public static float m92793b(float f10) {
        return f10 <= 0.0031308f ? f10 * 12.92f : (float) ((Math.pow(f10, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    /* JADX INFO: renamed from: c */
    public static int m92794c(float f10, int i10, int i11) {
        if (i10 == i11 || f10 <= LlmConfig.TEMPERATURE_MIN) {
            return i10;
        }
        if (f10 >= 1.0f) {
            return i11;
        }
        float f11 = ((i10 >> 24) & 255) / 255.0f;
        float fM92792a = m92792a(((i10 >> 16) & 255) / 255.0f);
        float fM92792a2 = m92792a(((i10 >> 8) & 255) / 255.0f);
        float fM92792a3 = m92792a((i10 & 255) / 255.0f);
        float fM92792a4 = m92792a(((i11 >> 16) & 255) / 255.0f);
        float f12 = f11 + (((((i11 >> 24) & 255) / 255.0f) - f11) * f10);
        float fM92792a5 = fM92792a2 + ((m92792a(((i11 >> 8) & 255) / 255.0f) - fM92792a2) * f10);
        float fM92792a6 = fM92792a3 + (f10 * (m92792a((i11 & 255) / 255.0f) - fM92792a3));
        return (Math.round(m92793b(fM92792a + ((fM92792a4 - fM92792a) * f10)) * 255.0f) << 16) | (Math.round(f12 * 255.0f) << 24) | (Math.round(m92793b(fM92792a5) * 255.0f) << 8) | Math.round(m92793b(fM92792a6) * 255.0f);
    }
}
