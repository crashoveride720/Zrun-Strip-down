package p367hb;

import com.github.mikephil.charting.data.BarEntry;
import com.zijun.voicelib.llm.LlmConfig;
import p513ob.InterfaceC16733a;

/* JADX INFO: renamed from: hb.b */
/* JADX INFO: loaded from: classes3.dex */
public class C14202b extends AbstractC14201a<InterfaceC16733a> {

    /* JADX INFO: renamed from: g */
    public int f78337g;

    /* JADX INFO: renamed from: h */
    public int f78338h;

    /* JADX INFO: renamed from: i */
    public boolean f78339i;

    /* JADX INFO: renamed from: j */
    public boolean f78340j;

    /* JADX INFO: renamed from: k */
    public float f78341k;

    public C14202b(int i10, int i11, boolean z10) {
        super(i10);
        this.f78337g = 0;
        this.f78340j = false;
        this.f78341k = 1.0f;
        this.f78338h = i11;
        this.f78339i = z10;
    }

    /* JADX INFO: renamed from: d */
    public void m74693d(float f10, float f11, float f12, float f13) {
        float[] fArr = this.f78332b;
        int i10 = this.f78331a;
        int i11 = i10 + 1;
        this.f78331a = i11;
        fArr[i10] = f10;
        int i12 = i10 + 2;
        this.f78331a = i12;
        fArr[i11] = f11;
        int i13 = i10 + 3;
        this.f78331a = i13;
        fArr[i12] = f12;
        this.f78331a = i10 + 4;
        fArr[i13] = f13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public void mo74694e(InterfaceC16733a interfaceC16733a) {
        float f10;
        float fAbs;
        float fAbs2;
        float f11;
        float fMo79101v0 = interfaceC16733a.mo79101v0() * this.f78333c;
        float f12 = this.f78341k / 2.0f;
        for (int i10 = 0; i10 < fMo79101v0; i10++) {
            BarEntry barEntry = (BarEntry) interfaceC16733a.mo79100s(i10);
            if (barEntry != null) {
                float x10 = barEntry.getX();
                float y10 = barEntry.getY();
                float[] yVals = barEntry.getYVals();
                if (!this.f78339i || yVals == null) {
                    float f13 = x10 - f12;
                    float f14 = x10 + f12;
                    if (this.f78340j) {
                        f10 = y10 >= LlmConfig.TEMPERATURE_MIN ? y10 : 0.0f;
                        if (y10 > LlmConfig.TEMPERATURE_MIN) {
                            y10 = 0.0f;
                        }
                    } else {
                        float f15 = y10 >= LlmConfig.TEMPERATURE_MIN ? y10 : 0.0f;
                        if (y10 > LlmConfig.TEMPERATURE_MIN) {
                            y10 = 0.0f;
                        }
                        float f16 = y10;
                        y10 = f15;
                        f10 = f16;
                    }
                    float f17 = this.f78334d;
                    if (y10 > LlmConfig.TEMPERATURE_MIN) {
                        y10 *= f17;
                    } else {
                        f10 *= f17;
                    }
                    m74693d(f13, y10, f14, f10);
                } else {
                    float f18 = -barEntry.getNegativeSum();
                    float f19 = 0.0f;
                    int i11 = 0;
                    while (i11 < yVals.length) {
                        float f20 = yVals[i11];
                        if (f20 == LlmConfig.TEMPERATURE_MIN && (f19 == LlmConfig.TEMPERATURE_MIN || f18 == LlmConfig.TEMPERATURE_MIN)) {
                            fAbs = f20;
                            fAbs2 = f18;
                            f18 = fAbs;
                        } else if (f20 >= LlmConfig.TEMPERATURE_MIN) {
                            fAbs = f20 + f19;
                            fAbs2 = f18;
                            f18 = f19;
                            f19 = fAbs;
                        } else {
                            fAbs = Math.abs(f20) + f18;
                            fAbs2 = Math.abs(f20) + f18;
                        }
                        float f21 = x10 - f12;
                        float f22 = x10 + f12;
                        if (this.f78340j) {
                            f11 = f18 >= fAbs ? f18 : fAbs;
                            if (f18 > fAbs) {
                                f18 = fAbs;
                            }
                        } else {
                            float f23 = f18 >= fAbs ? f18 : fAbs;
                            if (f18 > fAbs) {
                                f18 = fAbs;
                            }
                            float f24 = f18;
                            f18 = f23;
                            f11 = f24;
                        }
                        float f25 = this.f78334d;
                        m74693d(f21, f18 * f25, f22, f11 * f25);
                        i11++;
                        f18 = fAbs2;
                    }
                }
            }
        }
        m74690a();
    }

    /* JADX INFO: renamed from: f */
    public void m74695f(float f10) {
        this.f78341k = f10;
    }

    /* JADX INFO: renamed from: g */
    public void m74696g(int i10) {
        this.f78337g = i10;
    }

    /* JADX INFO: renamed from: h */
    public void m74697h(boolean z10) {
        this.f78340j = z10;
    }
}
