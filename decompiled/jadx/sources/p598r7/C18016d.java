package p598r7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2552l0;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import p408j7.C14778a;
import p453l7.AbstractC15637a;
import p453l7.C15639c;
import p453l7.C15653q;
import p676v7.C19217b;
import p676v7.C19238w;
import p676v7.C19239x;
import p697w7.C19679c;

/* JADX INFO: renamed from: r7.d */
/* JADX INFO: loaded from: classes.dex */
public class C18016d extends AbstractC18014b {

    /* JADX INFO: renamed from: E */
    public final Paint f92488E;

    /* JADX INFO: renamed from: F */
    public final Rect f92489F;

    /* JADX INFO: renamed from: G */
    public final Rect f92490G;

    /* JADX INFO: renamed from: H */
    public final RectF f92491H;

    /* JADX INFO: renamed from: I */
    public final C2552l0 f92492I;

    /* JADX INFO: renamed from: J */
    public AbstractC15637a<ColorFilter, ColorFilter> f92493J;

    /* JADX INFO: renamed from: K */
    public AbstractC15637a<Bitmap, Bitmap> f92494K;

    /* JADX INFO: renamed from: L */
    public C15639c f92495L;

    /* JADX INFO: renamed from: M */
    public C19238w f92496M;

    /* JADX INFO: renamed from: N */
    public C19238w.a f92497N;

    public C18016d(C2546i0 c2546i0, C18017e c18017e) {
        super(c2546i0, c18017e);
        this.f92488E = new C14778a(3);
        this.f92489F = new Rect();
        this.f92490G = new Rect();
        this.f92491H = new RectF();
        this.f92492I = c2546i0.m10777P(c18017e.m87844n());
        if (m87827z() != null) {
            this.f92495L = new C15639c(this, this, m87827z());
        }
    }

    /* JADX INFO: renamed from: P */
    public final Bitmap m87830P() {
        Bitmap bitmapMo80257h;
        AbstractC15637a<Bitmap, Bitmap> abstractC15637a = this.f92494K;
        if (abstractC15637a != null && (bitmapMo80257h = abstractC15637a.mo80257h()) != null) {
            return bitmapMo80257h;
        }
        Bitmap bitmapM10759G = this.f92464p.m10759G(this.f92465q.m87844n());
        if (bitmapM10759G != null) {
            return bitmapM10759G;
        }
        C2552l0 c2552l0 = this.f92492I;
        if (c2552l0 != null) {
            return c2552l0.m10859b();
        }
        return null;
    }

    @Override // p598r7.AbstractC18014b, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        Bitmap bitmapM87830P;
        super.mo78897g(rectF, matrix, z10);
        if (this.f92492I != null) {
            float fM92871e = C19239x.m92871e();
            if (this.f92464p.m10779Q() || (bitmapM87830P = m87830P()) == null) {
                rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f92492I.m10863f() * fM92871e, this.f92492I.m10861d() * fM92871e);
            } else {
                rectF.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, bitmapM87830P.getWidth() * fM92871e, bitmapM87830P.getHeight() * fM92871e);
            }
            this.f92463o.mapRect(rectF);
        }
    }

    @Override // p598r7.AbstractC18014b, p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        C15639c c15639c;
        C15639c c15639c2;
        C15639c c15639c3;
        C15639c c15639c4;
        C15639c c15639c5;
        super.mo78899i(t10, c19679c);
        if (t10 == InterfaceC2560p0.f12057K) {
            if (c19679c == null) {
                this.f92493J = null;
                return;
            } else {
                this.f92493J = new C15653q(c19679c);
                return;
            }
        }
        if (t10 == InterfaceC2560p0.f12060N) {
            if (c19679c == null) {
                this.f92494K = null;
                return;
            } else {
                this.f92494K = new C15653q(c19679c);
                return;
            }
        }
        if (t10 == InterfaceC2560p0.f12067e && (c15639c5 = this.f92495L) != null) {
            c15639c5.m80276c(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12053G && (c15639c4 = this.f92495L) != null) {
            c15639c4.m80279f(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12054H && (c15639c3 = this.f92495L) != null) {
            c15639c3.m80277d(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12055I && (c15639c2 = this.f92495L) != null) {
            c15639c2.m80278e(c19679c);
        } else {
            if (t10 != InterfaceC2560p0.f12056J || (c15639c = this.f92495L) == null) {
                return;
            }
            c15639c.m80280g(c19679c);
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: u */
    public void mo87823u(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        Bitmap bitmapM87830P = m87830P();
        if (bitmapM87830P == null || bitmapM87830P.isRecycled() || this.f92492I == null) {
            return;
        }
        float fM92871e = C19239x.m92871e();
        this.f92488E.setAlpha(i10);
        AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f92493J;
        if (abstractC15637a != null) {
            this.f92488E.setColorFilter(abstractC15637a.mo80257h());
        }
        C15639c c15639c = this.f92495L;
        if (c15639c != null) {
            c19217b = c15639c.m80275b(matrix, i10);
        }
        this.f92489F.set(0, 0, bitmapM87830P.getWidth(), bitmapM87830P.getHeight());
        boolean zM10779Q = this.f92464p.m10779Q();
        Rect rect = this.f92490G;
        if (zM10779Q) {
            rect.set(0, 0, (int) (this.f92492I.m10863f() * fM92871e), (int) (this.f92492I.m10861d() * fM92871e));
        } else {
            rect.set(0, 0, (int) (bitmapM87830P.getWidth() * fM92871e), (int) (bitmapM87830P.getHeight() * fM92871e));
        }
        boolean z10 = c19217b != null;
        if (z10) {
            if (this.f92496M == null) {
                this.f92496M = new C19238w();
            }
            if (this.f92497N == null) {
                this.f92497N = new C19238w.a();
            }
            this.f92497N.m92865f();
            c19217b.m92784d(i10, this.f92497N);
            RectF rectF = this.f92491H;
            Rect rect2 = this.f92490G;
            rectF.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            matrix.mapRect(this.f92491H);
            canvas = this.f92496M.m92859i(canvas, this.f92491H, this.f92497N);
        }
        canvas.save();
        canvas.concat(matrix);
        canvas.drawBitmap(bitmapM87830P, this.f92489F, this.f92490G, this.f92488E);
        if (z10) {
            this.f92496M.m92855e();
        }
        canvas.restore();
    }
}
