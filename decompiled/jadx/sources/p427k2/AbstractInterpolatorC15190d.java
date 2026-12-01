package p427k2;

import android.view.animation.Interpolator;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: k2.d */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractInterpolatorC15190d implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final float[] f82010a;

    /* JADX INFO: renamed from: b */
    public final float f82011b;

    public AbstractInterpolatorC15190d(float[] fArr) {
        this.f82010a = fArr;
        this.f82011b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        if (f10 >= 1.0f) {
            return 1.0f;
        }
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float[] fArr = this.f82010a;
        int iMin = Math.min((int) ((fArr.length - 1) * f10), fArr.length - 2);
        float f11 = this.f82011b;
        float f12 = (f10 - (iMin * f11)) / f11;
        float[] fArr2 = this.f82010a;
        float f13 = fArr2[iMin];
        return f13 + (f12 * (fArr2[iMin + 1] - f13));
    }
}
