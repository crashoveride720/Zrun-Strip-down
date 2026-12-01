package p367hb;

import com.github.mikephil.charting.data.BarEntry;
import com.zijun.voicelib.llm.LlmConfig;
import p513ob.InterfaceC16733a;

/* JADX INFO: renamed from: hb.c */
/* JADX INFO: loaded from: classes3.dex */
public class C14203c extends C14202b {
    public C14203c(int i10, int i11, boolean z10) {
        super(i10, i11, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p367hb.C14202b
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
                    m74693d(f10, f14, y10, f13);
                } else {
                    float f18 = -barEntry.getNegativeSum();
                    float f19 = 0.0f;
                    int i11 = 0;
                    while (i11 < yVals.length) {
                        float f20 = yVals[i11];
                        if (f20 >= LlmConfig.TEMPERATURE_MIN) {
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
                        m74693d(f11 * f25, f22, f18 * f25, f21);
                        i11++;
                        f18 = fAbs2;
                    }
                }
            }
        }
        m74690a();
    }
}
