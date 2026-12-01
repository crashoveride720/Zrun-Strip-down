package p308ei;

import android.graphics.Rect;
import android.util.Log;
import com.zijun.voicelib.llm.LlmConfig;
import p287di.C13112t;

/* JADX INFO: renamed from: ei.n */
/* JADX INFO: loaded from: classes4.dex */
public class C13383n extends AbstractC13386q {

    /* JADX INFO: renamed from: b */
    public static final String f75278b = "n";

    @Override // p308ei.AbstractC13386q
    /* JADX INFO: renamed from: c */
    public float mo71895c(C13112t c13112t, C13112t c13112t2) {
        if (c13112t.f73804a <= 0 || c13112t.f73805b <= 0) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        C13112t c13112tM70477d = c13112t.m70477d(c13112t2);
        float fPow = (c13112tM70477d.f73804a * 1.0f) / c13112t.f73804a;
        if (fPow > 1.0f) {
            fPow = (float) Math.pow(1.0f / fPow, 1.1d);
        }
        float f10 = ((c13112t2.f73804a * 1.0f) / c13112tM70477d.f73804a) * ((c13112t2.f73805b * 1.0f) / c13112tM70477d.f73805b);
        return fPow * (((1.0f / f10) / f10) / f10);
    }

    @Override // p308ei.AbstractC13386q
    /* JADX INFO: renamed from: d */
    public Rect mo71896d(C13112t c13112t, C13112t c13112t2) {
        C13112t c13112tM70477d = c13112t.m70477d(c13112t2);
        Log.i(f75278b, "Preview: " + c13112t + "; Scaled: " + c13112tM70477d + "; Want: " + c13112t2);
        int i10 = (c13112tM70477d.f73804a - c13112t2.f73804a) / 2;
        int i11 = (c13112tM70477d.f73805b - c13112t2.f73805b) / 2;
        return new Rect(-i10, -i11, c13112tM70477d.f73804a - i10, c13112tM70477d.f73805b - i11);
    }
}
