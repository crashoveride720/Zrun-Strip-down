package p439kf;

import android.content.Context;
import android.view.View;
import com.google.android.material.carousel.C10326a;
import com.google.android.material.carousel.C10327b;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: kf.f */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC15338f {

    /* JADX INFO: renamed from: a */
    public float f82909a;

    /* JADX INFO: renamed from: b */
    public float f82910b;

    /* JADX INFO: renamed from: a */
    public static int[] m79304a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = iArr[i10] * 2;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static float m79305b(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    /* JADX INFO: renamed from: c */
    public float m79306c() {
        return this.f82910b;
    }

    /* JADX INFO: renamed from: d */
    public float m79307d() {
        return this.f82909a;
    }

    /* JADX INFO: renamed from: e */
    public void m79308e(Context context) {
        float fM60050h = this.f82909a;
        if (fM60050h <= LlmConfig.TEMPERATURE_MIN) {
            fM60050h = C10326a.m60050h(context);
        }
        this.f82909a = fM60050h;
        float fM60049g = this.f82910b;
        if (fM60049g <= LlmConfig.TEMPERATURE_MIN) {
            fM60049g = C10326a.m60049g(context);
        }
        this.f82910b = fM60049g;
    }

    /* JADX INFO: renamed from: f */
    public boolean m79309f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public abstract C10327b mo79310g(InterfaceC15334b interfaceC15334b, View view);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo79311h(InterfaceC15334b interfaceC15334b, int i10);
}
