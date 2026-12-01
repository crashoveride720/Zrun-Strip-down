package sb;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: sb.j */
/* JADX INFO: loaded from: classes3.dex */
public class C18454j {

    /* JADX INFO: renamed from: a */
    public final Matrix f94113a = new Matrix();

    /* JADX INFO: renamed from: b */
    public RectF f94114b = new RectF();

    /* JADX INFO: renamed from: c */
    public float f94115c = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: d */
    public float f94116d = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: e */
    public float f94117e = 1.0f;

    /* JADX INFO: renamed from: f */
    public float f94118f = Float.MAX_VALUE;

    /* JADX INFO: renamed from: g */
    public float f94119g = 1.0f;

    /* JADX INFO: renamed from: h */
    public float f94120h = Float.MAX_VALUE;

    /* JADX INFO: renamed from: i */
    public float f94121i = 1.0f;

    /* JADX INFO: renamed from: j */
    public float f94122j = 1.0f;

    /* JADX INFO: renamed from: k */
    public float f94123k = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: l */
    public float f94124l = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: m */
    public float f94125m = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: n */
    public float f94126n = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: o */
    public float[] f94127o = new float[9];

    /* JADX INFO: renamed from: p */
    public Matrix f94128p = new Matrix();

    /* JADX INFO: renamed from: q */
    public final float[] f94129q = new float[9];

    /* JADX INFO: renamed from: A */
    public boolean m89542A(float f10) {
        return this.f94114b.top <= f10;
    }

    /* JADX INFO: renamed from: B */
    public boolean m89543B(float f10) {
        return m89584y(f10) && m89585z(f10);
    }

    /* JADX INFO: renamed from: C */
    public boolean m89544C(float f10) {
        return m89542A(f10) && m89583x(f10);
    }

    /* JADX INFO: renamed from: D */
    public void m89545D(Matrix matrix, RectF rectF) {
        float fWidth;
        float fHeight;
        matrix.getValues(this.f94129q);
        float[] fArr = this.f94129q;
        float f10 = fArr[2];
        float f11 = fArr[0];
        float f12 = fArr[5];
        float f13 = fArr[4];
        this.f94121i = Math.min(Math.max(this.f94119g, f11), this.f94120h);
        this.f94122j = Math.min(Math.max(this.f94117e, f13), this.f94118f);
        if (rectF != null) {
            fWidth = rectF.width();
            fHeight = rectF.height();
        } else {
            fWidth = LlmConfig.TEMPERATURE_MIN;
            fHeight = 0.0f;
        }
        this.f94123k = Math.min(Math.max(f10, ((-fWidth) * (this.f94121i - 1.0f)) - this.f94125m), this.f94125m);
        float fMax = Math.max(Math.min(f12, (fHeight * (this.f94122j - 1.0f)) + this.f94126n), -this.f94126n);
        this.f94124l = fMax;
        float[] fArr2 = this.f94129q;
        fArr2[2] = this.f94123k;
        fArr2[0] = this.f94121i;
        fArr2[5] = fMax;
        fArr2[4] = this.f94122j;
        matrix.setValues(fArr2);
    }

    /* JADX INFO: renamed from: E */
    public float m89546E() {
        return this.f94116d - this.f94114b.bottom;
    }

    /* JADX INFO: renamed from: F */
    public float m89547F() {
        return this.f94114b.left;
    }

    /* JADX INFO: renamed from: G */
    public float m89548G() {
        return this.f94115c - this.f94114b.right;
    }

    /* JADX INFO: renamed from: H */
    public float m89549H() {
        return this.f94114b.top;
    }

    /* JADX INFO: renamed from: I */
    public Matrix m89550I(Matrix matrix, View view, boolean z10) {
        this.f94113a.set(matrix);
        m89545D(this.f94113a, this.f94114b);
        if (z10) {
            view.invalidate();
        }
        matrix.set(this.f94113a);
        return matrix;
    }

    /* JADX INFO: renamed from: J */
    public void m89551J(float f10, float f11, float f12, float f13) {
        this.f94114b.set(f10, f11, this.f94115c - f12, this.f94116d - f13);
    }

    /* JADX INFO: renamed from: K */
    public void m89552K(float f10, float f11) {
        float fM89547F = m89547F();
        float fM89549H = m89549H();
        float fM89548G = m89548G();
        float fM89546E = m89546E();
        this.f94116d = f11;
        this.f94115c = f10;
        m89551J(fM89547F, fM89549H, fM89548G, fM89546E);
    }

    /* JADX INFO: renamed from: L */
    public void m89553L(float f10) {
        this.f94125m = AbstractC18453i.m89520e(f10);
    }

    /* JADX INFO: renamed from: M */
    public void m89554M(float f10) {
        this.f94126n = AbstractC18453i.m89520e(f10);
    }

    /* JADX INFO: renamed from: N */
    public void m89555N(float f10) {
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            f10 = Float.MAX_VALUE;
        }
        this.f94120h = f10;
        m89545D(this.f94113a, this.f94114b);
    }

    /* JADX INFO: renamed from: O */
    public void m89556O(float f10) {
        if (f10 == LlmConfig.TEMPERATURE_MIN) {
            f10 = Float.MAX_VALUE;
        }
        this.f94118f = f10;
        m89545D(this.f94113a, this.f94114b);
    }

    /* JADX INFO: renamed from: P */
    public void m89557P(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        this.f94119g = f10;
        m89545D(this.f94113a, this.f94114b);
    }

    /* JADX INFO: renamed from: Q */
    public void m89558Q(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        this.f94117e = f10;
        m89545D(this.f94113a, this.f94114b);
    }

    /* JADX INFO: renamed from: R */
    public void m89559R(float f10, float f11, float f12, float f13, Matrix matrix) {
        matrix.reset();
        matrix.set(this.f94113a);
        matrix.postScale(f10, f11, f12, f13);
    }

    /* JADX INFO: renamed from: a */
    public boolean m89560a() {
        return this.f94121i < this.f94120h;
    }

    /* JADX INFO: renamed from: b */
    public boolean m89561b() {
        return this.f94122j < this.f94118f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m89562c() {
        return this.f94121i > this.f94119g;
    }

    /* JADX INFO: renamed from: d */
    public boolean m89563d() {
        return this.f94122j > this.f94117e;
    }

    /* JADX INFO: renamed from: e */
    public void m89564e(float[] fArr, View view) {
        Matrix matrix = this.f94128p;
        matrix.reset();
        matrix.set(this.f94113a);
        matrix.postTranslate(-(fArr[0] - m89547F()), -(fArr[1] - m89549H()));
        m89550I(matrix, view, true);
    }

    /* JADX INFO: renamed from: f */
    public float m89565f() {
        return this.f94114b.bottom;
    }

    /* JADX INFO: renamed from: g */
    public float m89566g() {
        return this.f94114b.height();
    }

    /* JADX INFO: renamed from: h */
    public float m89567h() {
        return this.f94114b.left;
    }

    /* JADX INFO: renamed from: i */
    public float m89568i() {
        return this.f94114b.right;
    }

    /* JADX INFO: renamed from: j */
    public float m89569j() {
        return this.f94114b.top;
    }

    /* JADX INFO: renamed from: k */
    public float m89570k() {
        return this.f94114b.width();
    }

    /* JADX INFO: renamed from: l */
    public float m89571l() {
        return this.f94116d;
    }

    /* JADX INFO: renamed from: m */
    public float m89572m() {
        return this.f94115c;
    }

    /* JADX INFO: renamed from: n */
    public C18449e m89573n() {
        return C18449e.m89490c(this.f94114b.centerX(), this.f94114b.centerY());
    }

    /* JADX INFO: renamed from: o */
    public RectF m89574o() {
        return this.f94114b;
    }

    /* JADX INFO: renamed from: p */
    public Matrix m89575p() {
        return this.f94113a;
    }

    /* JADX INFO: renamed from: q */
    public float m89576q() {
        return this.f94121i;
    }

    /* JADX INFO: renamed from: r */
    public float m89577r() {
        return this.f94122j;
    }

    /* JADX INFO: renamed from: s */
    public float m89578s() {
        return Math.min(this.f94114b.width(), this.f94114b.height());
    }

    /* JADX INFO: renamed from: t */
    public boolean m89579t() {
        return this.f94125m <= LlmConfig.TEMPERATURE_MIN && this.f94126n <= LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: u */
    public boolean m89580u() {
        return m89581v() && m89582w();
    }

    /* JADX INFO: renamed from: v */
    public boolean m89581v() {
        float f10 = this.f94121i;
        float f11 = this.f94119g;
        return f10 <= f11 && f11 <= 1.0f;
    }

    /* JADX INFO: renamed from: w */
    public boolean m89582w() {
        float f10 = this.f94122j;
        float f11 = this.f94117e;
        return f10 <= f11 && f11 <= 1.0f;
    }

    /* JADX INFO: renamed from: x */
    public boolean m89583x(float f10) {
        return this.f94114b.bottom >= ((float) ((int) (f10 * 100.0f))) / 100.0f;
    }

    /* JADX INFO: renamed from: y */
    public boolean m89584y(float f10) {
        return this.f94114b.left <= f10 + 1.0f;
    }

    /* JADX INFO: renamed from: z */
    public boolean m89585z(float f10) {
        return this.f94114b.right >= (((float) ((int) (f10 * 100.0f))) / 100.0f) - 1.0f;
    }
}
