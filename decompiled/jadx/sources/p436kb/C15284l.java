package p436kb;

import com.github.mikephil.charting.data.Entry;
import com.zijun.voicelib.llm.LlmConfig;
import p479mb.C15943c;
import p513ob.InterfaceC16740h;

/* JADX INFO: renamed from: kb.l */
/* JADX INFO: loaded from: classes3.dex */
public class C15284l extends AbstractC15278f<InterfaceC16740h> {
    @Override // p436kb.AbstractC15278f
    /* JADX INFO: renamed from: j */
    public Entry mo79074j(C15943c c15943c) {
        return m79130u().mo79100s((int) c15943c.m81452e());
    }

    /* JADX INFO: renamed from: u */
    public InterfaceC16740h m79130u() {
        return (InterfaceC16740h) this.f82649i.get(0);
    }

    @Override // p436kb.AbstractC15278f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public InterfaceC16740h mo79069e(int i10) {
        if (i10 == 0) {
            return m79130u();
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public float m79132w() {
        float y10 = LlmConfig.TEMPERATURE_MIN;
        for (int i10 = 0; i10 < m79130u().mo79101v0(); i10++) {
            y10 += m79130u().mo79100s(i10).getY();
        }
        return y10;
    }
}
