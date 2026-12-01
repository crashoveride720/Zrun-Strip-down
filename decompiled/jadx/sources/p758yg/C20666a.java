package p758yg;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: yg.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C20666a {
    /* JADX INFO: renamed from: a */
    public static float m97271a(float f10, float f11, float f12, float f13) {
        double d10 = f10 - f12;
        double d11 = f11 - f13;
        return (float) Math.sqrt((d10 * d10) + (d11 * d11));
    }

    /* JADX INFO: renamed from: b */
    public static float m97272b(int i10, int i11, int i12, int i13) {
        double d10 = i10 - i12;
        double d11 = i11 - i13;
        return (float) Math.sqrt((d10 * d10) + (d11 * d11));
    }

    /* JADX INFO: renamed from: c */
    public static int m97273c(float f10) {
        return (int) (f10 + (f10 < LlmConfig.TEMPERATURE_MIN ? -0.5f : 0.5f));
    }

    /* JADX INFO: renamed from: d */
    public static int m97274d(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        return i10;
    }
}
