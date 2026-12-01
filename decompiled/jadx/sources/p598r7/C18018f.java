package p598r7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.C2546i0;
import com.zijun.voicelib.llm.LlmConfig;
import p676v7.C19217b;

/* JADX INFO: renamed from: r7.f */
/* JADX INFO: loaded from: classes.dex */
public class C18018f extends AbstractC18014b {
    public C18018f(C2546i0 c2546i0, C18017e c18017e) {
        super(c2546i0, c18017e);
    }

    @Override // p598r7.AbstractC18014b, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo78897g(rectF, matrix, z10);
        rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: u */
    public void mo87823u(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
    }
}
