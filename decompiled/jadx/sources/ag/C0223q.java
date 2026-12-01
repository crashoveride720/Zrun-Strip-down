package ag;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: ag.q */
/* JADX INFO: loaded from: classes4.dex */
public class C0223q extends AbstractC0222p {

    /* JADX INFO: renamed from: f */
    public boolean f934f = false;

    /* JADX INFO: renamed from: g */
    public float f935g = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: ag.q$a */
    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            C0223q c0223q = C0223q.this;
            if (c0223q.f931c == null || c0223q.f932d.isEmpty()) {
                return;
            }
            C0223q c0223q2 = C0223q.this;
            RectF rectF = c0223q2.f932d;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, c0223q2.f935g);
        }
    }

    public C0223q(View view) {
        m1141n(view);
    }

    /* JADX INFO: renamed from: n */
    private void m1141n(View view) {
        view.setOutlineProvider(new a());
    }

    /* JADX INFO: renamed from: q */
    public static boolean m1142q(C0218l c0218l) {
        return (c0218l.m1025q() instanceof C0217k) && (c0218l.m1027s() instanceof C0217k) && (c0218l.m1018i() instanceof C0217k) && (c0218l.m1020k() instanceof C0217k);
    }

    @Override // ag.AbstractC0222p
    /* JADX INFO: renamed from: b */
    public void mo1130b(View view) {
        this.f935g = m1143m();
        this.f934f = m1144o() || m1145p();
        view.setClipToOutline(!mo1138j());
        if (mo1138j()) {
            view.invalidate();
        } else {
            view.invalidateOutline();
        }
    }

    @Override // ag.AbstractC0222p
    /* JADX INFO: renamed from: j */
    public boolean mo1138j() {
        return !this.f934f || this.f929a;
    }

    /* JADX INFO: renamed from: m */
    public final float m1143m() {
        RectF rectF;
        C0218l c0218l = this.f931c;
        return (c0218l == null || (rectF = this.f932d) == null) ? LlmConfig.TEMPERATURE_MIN : c0218l.f864f.mo926a(rectF);
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1144o() {
        C0218l c0218l;
        if (this.f932d.isEmpty() || (c0218l = this.f931c) == null) {
            return false;
        }
        return c0218l.m1029u(this.f932d);
    }

    /* JADX INFO: renamed from: p */
    public final boolean m1145p() {
        C0218l c0218l;
        if (!this.f932d.isEmpty() && (c0218l = this.f931c) != null && this.f930b && !c0218l.m1029u(this.f932d) && m1142q(this.f931c)) {
            float fMo926a = this.f931c.m1026r().mo926a(this.f932d);
            float fMo926a2 = this.f931c.m1028t().mo926a(this.f932d);
            float fMo926a3 = this.f931c.m1019j().mo926a(this.f932d);
            float fMo926a4 = this.f931c.m1021l().mo926a(this.f932d);
            if (fMo926a == LlmConfig.TEMPERATURE_MIN && fMo926a3 == LlmConfig.TEMPERATURE_MIN && fMo926a2 == fMo926a4) {
                RectF rectF = this.f932d;
                rectF.set(rectF.left - fMo926a2, rectF.top, rectF.right, rectF.bottom);
                this.f935g = fMo926a2;
                return true;
            }
            if (fMo926a == LlmConfig.TEMPERATURE_MIN && fMo926a2 == LlmConfig.TEMPERATURE_MIN && fMo926a3 == fMo926a4) {
                RectF rectF2 = this.f932d;
                rectF2.set(rectF2.left, rectF2.top - fMo926a3, rectF2.right, rectF2.bottom);
                this.f935g = fMo926a3;
                return true;
            }
            if (fMo926a2 == LlmConfig.TEMPERATURE_MIN && fMo926a4 == LlmConfig.TEMPERATURE_MIN && fMo926a == fMo926a3) {
                RectF rectF3 = this.f932d;
                rectF3.set(rectF3.left, rectF3.top, rectF3.right + fMo926a, rectF3.bottom);
                this.f935g = fMo926a;
                return true;
            }
            if (fMo926a3 == LlmConfig.TEMPERATURE_MIN && fMo926a4 == LlmConfig.TEMPERATURE_MIN && fMo926a == fMo926a2) {
                RectF rectF4 = this.f932d;
                rectF4.set(rectF4.left, rectF4.top, rectF4.right, rectF4.bottom + fMo926a);
                this.f935g = fMo926a;
                return true;
            }
        }
        return false;
    }
}
