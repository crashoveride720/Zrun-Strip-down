package p439kf;

import com.zijun.voicelib.llm.LlmConfig;
import p503o1.C16638a;

/* JADX INFO: renamed from: kf.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C15333a {

    /* JADX INFO: renamed from: a */
    public final int f82896a;

    /* JADX INFO: renamed from: b */
    public float f82897b;

    /* JADX INFO: renamed from: c */
    public int f82898c;

    /* JADX INFO: renamed from: d */
    public int f82899d;

    /* JADX INFO: renamed from: e */
    public float f82900e;

    /* JADX INFO: renamed from: f */
    public float f82901f;

    /* JADX INFO: renamed from: g */
    public final int f82902g;

    /* JADX INFO: renamed from: h */
    public final float f82903h;

    public C15333a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
        this.f82896a = i10;
        this.f82897b = C16638a.m83413a(f10, f11, f12);
        this.f82898c = i11;
        this.f82900e = f13;
        this.f82899d = i12;
        this.f82901f = f14;
        this.f82902g = i13;
        m79283d(f15, f11, f12, f14);
        this.f82903h = m79282b(f14);
    }

    /* JADX INFO: renamed from: c */
    public static C15333a m79280c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        C15333a c15333a = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    C15333a c15333a2 = new C15333a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (c15333a == null || c15333a2.f82903h < c15333a.f82903h) {
                        if (c15333a2.f82903h == LlmConfig.TEMPERATURE_MIN) {
                            return c15333a2;
                        }
                        c15333a = c15333a2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return c15333a;
    }

    /* JADX INFO: renamed from: a */
    public final float m79281a(float f10, int i10, float f11, int i11, int i12) {
        if (i10 <= 0) {
            f11 = LlmConfig.TEMPERATURE_MIN;
        }
        float f12 = i11 / 2.0f;
        return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
    }

    /* JADX INFO: renamed from: b */
    public final float m79282b(float f10) {
        if (m79286g()) {
            return Math.abs(f10 - this.f82901f) * this.f82896a;
        }
        return Float.MAX_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public final void m79283d(float f10, float f11, float f12, float f13) {
        float fM79285f = f10 - m79285f();
        int i10 = this.f82898c;
        if (i10 > 0 && fM79285f > LlmConfig.TEMPERATURE_MIN) {
            float f14 = this.f82897b;
            this.f82897b = f14 + Math.min(fM79285f / i10, f12 - f14);
        } else if (i10 > 0 && fM79285f < LlmConfig.TEMPERATURE_MIN) {
            float f15 = this.f82897b;
            this.f82897b = f15 + Math.max(fM79285f / i10, f11 - f15);
        }
        int i11 = this.f82898c;
        float f16 = i11 > 0 ? this.f82897b : 0.0f;
        this.f82897b = f16;
        float fM79281a = m79281a(f10, i11, f16, this.f82899d, this.f82902g);
        this.f82901f = fM79281a;
        float f17 = (this.f82897b + fM79281a) / 2.0f;
        this.f82900e = f17;
        int i12 = this.f82899d;
        if (i12 <= 0 || fM79281a == f13) {
            return;
        }
        float f18 = (f13 - fM79281a) * this.f82902g;
        float fMin = Math.min(Math.abs(f18), f17 * 0.1f * i12);
        float f19 = this.f82900e;
        if (f18 > LlmConfig.TEMPERATURE_MIN) {
            this.f82900e = f19 - (fMin / this.f82899d);
            this.f82901f += fMin / this.f82902g;
        } else {
            this.f82900e = f19 + (fMin / this.f82899d);
            this.f82901f -= fMin / this.f82902g;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m79284e() {
        return this.f82898c + this.f82899d + this.f82902g;
    }

    /* JADX INFO: renamed from: f */
    public final float m79285f() {
        return (this.f82901f * this.f82902g) + (this.f82900e * this.f82899d) + (this.f82897b * this.f82898c);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m79286g() {
        int i10 = this.f82902g;
        if (i10 <= 0 || this.f82898c <= 0 || this.f82899d <= 0) {
            return i10 <= 0 || this.f82898c <= 0 || this.f82901f > this.f82897b;
        }
        float f10 = this.f82901f;
        float f11 = this.f82900e;
        return f10 > f11 && f11 > this.f82897b;
    }

    public String toString() {
        return "Arrangement [priority=" + this.f82896a + ", smallCount=" + this.f82898c + ", smallSize=" + this.f82897b + ", mediumCount=" + this.f82899d + ", mediumSize=" + this.f82900e + ", largeCount=" + this.f82902g + ", largeSize=" + this.f82901f + ", cost=" + this.f82903h + "]";
    }
}
