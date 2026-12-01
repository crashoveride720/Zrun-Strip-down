package p590r;

import com.zijun.voicelib.llm.LlmConfig;
import p742y.InterfaceC20320l2;

/* JADX INFO: renamed from: r.c5 */
/* JADX INFO: loaded from: classes.dex */
public class C17817c5 implements InterfaceC20320l2 {

    /* JADX INFO: renamed from: a */
    public float f91676a;

    /* JADX INFO: renamed from: b */
    public final float f91677b;

    /* JADX INFO: renamed from: c */
    public final float f91678c;

    /* JADX INFO: renamed from: d */
    public float f91679d;

    public C17817c5(float f10, float f11) {
        this.f91677b = f10;
        this.f91678c = f11;
    }

    @Override // p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: a */
    public float mo72010a() {
        return this.f91677b;
    }

    @Override // p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: b */
    public float mo72011b() {
        return this.f91679d;
    }

    @Override // p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: c */
    public float mo72012c() {
        return this.f91678c;
    }

    @Override // p742y.InterfaceC20320l2
    /* JADX INFO: renamed from: d */
    public float mo72013d() {
        return this.f91676a;
    }

    /* JADX INFO: renamed from: e */
    public final float m87125e(float f10) {
        float f11 = this.f91677b;
        float f12 = this.f91678c;
        if (f11 == f12) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        if (f10 == f11) {
            return 1.0f;
        }
        if (f10 == f12) {
            return LlmConfig.TEMPERATURE_MIN;
        }
        float f13 = 1.0f / f12;
        return ((1.0f / f10) - f13) / ((1.0f / f11) - f13);
    }

    /* JADX INFO: renamed from: f */
    public void m87126f(float f10) throws IllegalArgumentException {
        if (f10 <= this.f91677b && f10 >= this.f91678c) {
            this.f91676a = f10;
            this.f91679d = m87125e(f10);
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f10 + " is not within valid range [" + this.f91678c + " , " + this.f91677b + "]");
    }
}
