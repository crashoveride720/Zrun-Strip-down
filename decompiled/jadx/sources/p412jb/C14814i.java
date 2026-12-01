package p412jb;

import android.graphics.Paint;
import com.zijun.voicelib.llm.LlmConfig;
import sb.AbstractC18453i;

/* JADX INFO: renamed from: jb.i */
/* JADX INFO: loaded from: classes3.dex */
public class C14814i extends AbstractC14806a {

    /* JADX INFO: renamed from: U */
    public a f80712U;

    /* JADX INFO: renamed from: J */
    public boolean f80701J = true;

    /* JADX INFO: renamed from: K */
    public boolean f80702K = true;

    /* JADX INFO: renamed from: L */
    public boolean f80703L = false;

    /* JADX INFO: renamed from: M */
    public boolean f80704M = false;

    /* JADX INFO: renamed from: N */
    public boolean f80705N = false;

    /* JADX INFO: renamed from: O */
    public boolean f80706O = false;

    /* JADX INFO: renamed from: P */
    public int f80707P = -7829368;

    /* JADX INFO: renamed from: Q */
    public float f80708Q = 1.0f;

    /* JADX INFO: renamed from: R */
    public float f80709R = 10.0f;

    /* JADX INFO: renamed from: S */
    public float f80710S = 10.0f;

    /* JADX INFO: renamed from: T */
    public b f80711T = b.OUTSIDE_CHART;

    /* JADX INFO: renamed from: V */
    public float f80713V = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: W */
    public float f80714W = Float.POSITIVE_INFINITY;

    /* JADX INFO: renamed from: jb.i$a */
    public enum a {
        LEFT,
        RIGHT
    }

    /* JADX INFO: renamed from: jb.i$b */
    public enum b {
        OUTSIDE_CHART,
        INSIDE_CHART
    }

    public C14814i(a aVar) {
        this.f80712U = aVar;
        this.f80616c = LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: N */
    public a m76831N() {
        return this.f80712U;
    }

    /* JADX INFO: renamed from: O */
    public b m76832O() {
        return this.f80711T;
    }

    /* JADX INFO: renamed from: P */
    public float m76833P() {
        return this.f80714W;
    }

    /* JADX INFO: renamed from: Q */
    public float m76834Q() {
        return this.f80713V;
    }

    /* JADX INFO: renamed from: R */
    public float m76835R(Paint paint) {
        paint.setTextSize(this.f80618e);
        return AbstractC18453i.m89516a(paint, m76777t()) + (m76788e() * 2.0f);
    }

    /* JADX INFO: renamed from: S */
    public float m76836S(Paint paint) {
        paint.setTextSize(this.f80618e);
        float fM89519d = AbstractC18453i.m89519d(paint, m76777t()) + (m76787d() * 2.0f);
        float fM76834Q = m76834Q();
        float fM76833P = m76833P();
        if (fM76834Q > LlmConfig.TEMPERATURE_MIN) {
            fM76834Q = AbstractC18453i.m89520e(fM76834Q);
        }
        if (fM76833P > LlmConfig.TEMPERATURE_MIN && fM76833P != Float.POSITIVE_INFINITY) {
            fM76833P = AbstractC18453i.m89520e(fM76833P);
        }
        if (fM76833P <= 0.0d) {
            fM76833P = fM89519d;
        }
        return Math.max(fM76834Q, Math.min(fM89519d, fM76833P));
    }

    /* JADX INFO: renamed from: T */
    public float m76837T() {
        return this.f80710S;
    }

    /* JADX INFO: renamed from: U */
    public float m76838U() {
        return this.f80709R;
    }

    /* JADX INFO: renamed from: V */
    public int m76839V() {
        return this.f80707P;
    }

    /* JADX INFO: renamed from: W */
    public float m76840W() {
        return this.f80708Q;
    }

    /* JADX INFO: renamed from: X */
    public boolean m76841X() {
        return this.f80701J;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m76842Y() {
        return this.f80702K;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m76843Z() {
        return this.f80704M;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m76844a0() {
        return this.f80703L;
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m76845b0() {
        return m76789f() && m76783z() && m76832O() == b.OUTSIDE_CHART;
    }

    @Override // p412jb.AbstractC14806a
    /* JADX INFO: renamed from: i */
    public void mo76766i(float f10, float f11) {
        if (Math.abs(f11 - f10) == LlmConfig.TEMPERATURE_MIN) {
            f11 += 1.0f;
            f10 -= 1.0f;
        }
        float fAbs = Math.abs(f11 - f10);
        this.f80592H = this.f80589E ? this.f80592H : f10 - ((fAbs / 100.0f) * m76837T());
        float fM76838U = this.f80590F ? this.f80591G : f11 + ((fAbs / 100.0f) * m76838U());
        this.f80591G = fM76838U;
        this.f80593I = Math.abs(this.f80592H - fM76838U);
    }
}
