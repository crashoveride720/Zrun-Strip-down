package p593r2;

import com.umeng.analytics.pro.C11843d0;
import com.zijun.voicelib.llm.LlmConfig;
import p631t2.C18598a;

/* JADX INFO: renamed from: r2.k */
/* JADX INFO: loaded from: classes.dex */
public final class C17983k {

    /* JADX INFO: renamed from: a */
    public final int f92280a;

    /* JADX INFO: renamed from: b */
    public final int f92281b;

    /* JADX INFO: renamed from: c */
    public final float[] f92282c;

    /* JADX INFO: renamed from: d */
    public final boolean f92283d;

    /* JADX INFO: renamed from: e */
    public final boolean f92284e;

    /* JADX INFO: renamed from: f */
    public final boolean f92285f;

    public C17983k(int i10, int i11, float[] fArr) {
        boolean z10 = false;
        C18598a.m90013b(i10 > 0, "Input channel count must be positive.");
        C18598a.m90013b(i11 > 0, "Output channel count must be positive.");
        C18598a.m90013b(fArr.length == i10 * i11, "Coefficient array length is invalid.");
        this.f92280a = i10;
        this.f92281b = i11;
        this.f92282c = m87670a(fArr);
        int i12 = 0;
        boolean z11 = true;
        boolean z12 = true;
        boolean z13 = true;
        while (i12 < i10) {
            int i13 = 0;
            while (i13 < i11) {
                float fM87679i = m87679i(i12, i13);
                boolean z14 = i12 == i13;
                if (fM87679i != 1.0f && z14) {
                    z13 = false;
                }
                if (fM87679i != LlmConfig.TEMPERATURE_MIN) {
                    z11 = false;
                    if (!z14) {
                        z12 = false;
                    }
                }
                i13++;
            }
            i12++;
        }
        this.f92283d = z11;
        boolean z15 = m87682m() && z12;
        this.f92284e = z15;
        if (z15 && z13) {
            z10 = true;
        }
        this.f92285f = z10;
    }

    /* JADX INFO: renamed from: a */
    public static float[] m87670a(float[] fArr) {
        for (int i10 = 0; i10 < fArr.length; i10++) {
            if (fArr[i10] < LlmConfig.TEMPERATURE_MIN) {
                C11843d0.m64994a("Coefficient at index ", i10, " is negative.");
                return null;
            }
        }
        return fArr;
    }

    /* JADX INFO: renamed from: b */
    public static float[] m87671b(int i10, int i11) {
        if (i10 == i11) {
            return m87677k(i11);
        }
        if (i10 == 1 && i11 == 2) {
            return new float[]{1.0f, 1.0f};
        }
        if (i10 == 2 && i11 == 1) {
            return new float[]{0.5f, 0.5f};
        }
        throw new UnsupportedOperationException("Default channel mixing coefficients for " + i10 + "->" + i11 + " are not yet implemented.");
    }

    /* JADX INFO: renamed from: c */
    public static float[] m87672c(int i10, int i11) {
        if (i11 == 1) {
            return m87675f(i10);
        }
        if (i11 == 2) {
            return m87676g(i10);
        }
        if (i10 == i11) {
            return m87677k(i11);
        }
        throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + i10 + "->" + i11 + " are not implemented.");
    }

    /* JADX INFO: renamed from: d */
    public static C17983k m87673d(int i10, int i11) {
        return new C17983k(i10, i11, m87671b(i10, i11));
    }

    /* JADX INFO: renamed from: e */
    public static C17983k m87674e(int i10, int i11) {
        return new C17983k(i10, i11, m87672c(i10, i11));
    }

    /* JADX INFO: renamed from: f */
    public static float[] m87675f(int i10) {
        switch (i10) {
            case 1:
                return new float[]{1.0f};
            case 2:
                return new float[]{0.7071f, 0.7071f};
            case 3:
                return new float[]{0.7071f, 0.7071f, 1.0f};
            case 4:
                return new float[]{0.7071f, 0.7071f, 0.5f, 0.5f};
            case 5:
                return new float[]{0.7071f, 0.7071f, 1.0f, 0.5f, 0.5f};
            case 6:
                return new float[]{0.7071f, 0.7071f, 1.0f, 0.7071f, 0.5f, 0.5f};
            default:
                throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + i10 + "->1 are not implemented.");
        }
    }

    /* JADX INFO: renamed from: g */
    public static float[] m87676g(int i10) {
        switch (i10) {
            case 1:
                return new float[]{0.7071f, 0.7071f};
            case 2:
                return new float[]{1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f};
            case 3:
                return new float[]{1.0f, LlmConfig.TEMPERATURE_MIN, 0.7071f, LlmConfig.TEMPERATURE_MIN, 1.0f, 0.7071f};
            case 4:
                return new float[]{1.0f, LlmConfig.TEMPERATURE_MIN, 0.7071f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, 0.7071f};
            case 5:
                return new float[]{1.0f, LlmConfig.TEMPERATURE_MIN, 0.7071f, 0.7071f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 0.7071f, LlmConfig.TEMPERATURE_MIN, 0.7071f};
            case 6:
                return new float[]{1.0f, LlmConfig.TEMPERATURE_MIN, 0.7071f, 0.5f, 0.7071f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 0.7071f, 0.5f, LlmConfig.TEMPERATURE_MIN, 0.7071f};
            default:
                throw new UnsupportedOperationException("Default constant power channel mixing coefficients for " + i10 + "->2 are not implemented.");
        }
    }

    /* JADX INFO: renamed from: k */
    public static float[] m87677k(int i10) {
        float[] fArr = new float[i10 * i10];
        for (int i11 = 0; i11 < i10; i11++) {
            fArr[(i10 * i11) + i11] = 1.0f;
        }
        return fArr;
    }

    /* JADX INFO: renamed from: h */
    public int m87678h() {
        return this.f92280a;
    }

    /* JADX INFO: renamed from: i */
    public float m87679i(int i10, int i11) {
        return this.f92282c[(i10 * this.f92281b) + i11];
    }

    /* JADX INFO: renamed from: j */
    public int m87680j() {
        return this.f92281b;
    }

    /* JADX INFO: renamed from: l */
    public boolean m87681l() {
        return this.f92285f;
    }

    /* JADX INFO: renamed from: m */
    public boolean m87682m() {
        return this.f92280a == this.f92281b;
    }

    /* JADX INFO: renamed from: n */
    public boolean m87683n() {
        return this.f92283d;
    }
}
