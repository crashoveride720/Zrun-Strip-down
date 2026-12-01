package p308ei;

import android.graphics.Rect;
import com.zijun.voicelib.llm.LlmConfig;
import p287di.C13112t;

/* JADX INFO: renamed from: ei.o */
/* JADX INFO: loaded from: classes4.dex */
public class C13384o extends AbstractC13386q {
    /* JADX INFO: renamed from: e */
    public static float m71902e(float f10) {
        return f10 < 1.0f ? 1.0f / f10 : f10;
    }

    @Override // p308ei.AbstractC13386q
    /* JADX INFO: renamed from: c */
    public float mo71895c(C13112t c13112t, C13112t c13112t2) {
        int i10 = c13112t.f73804a;
        if (i10 <= 0 || c13112t.f73805b <= 0) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float fM71902e = (1.0f / m71902e((i10 * 1.0f) / c13112t2.f73804a)) / m71902e((c13112t.f73805b * 1.0f) / c13112t2.f73805b);
        float fM71902e2 = m71902e(((c13112t.f73804a * 1.0f) / c13112t.f73805b) / ((c13112t2.f73804a * 1.0f) / c13112t2.f73805b));
        return fM71902e * (((1.0f / fM71902e2) / fM71902e2) / fM71902e2);
    }

    @Override // p308ei.AbstractC13386q
    /* JADX INFO: renamed from: d */
    public Rect mo71896d(C13112t c13112t, C13112t c13112t2) {
        return new Rect(0, 0, c13112t2.f73804a, c13112t2.f73805b);
    }
}
