package p432k7;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import p453l7.AbstractC15637a;
import p453l7.C15653q;
import p572q7.C17619d;
import p572q7.C17621f;
import p572q7.EnumC17622g;
import p598r7.AbstractC18014b;
import p676v7.C19217b;
import p697w7.C19679c;
import p743y0.C20371i;

/* JADX INFO: renamed from: k7.i */
/* JADX INFO: loaded from: classes.dex */
public class C15253i extends AbstractC15245a {

    /* JADX INFO: renamed from: A */
    public C15653q f82457A;

    /* JADX INFO: renamed from: q */
    public final String f82458q;

    /* JADX INFO: renamed from: r */
    public final boolean f82459r;

    /* JADX INFO: renamed from: s */
    public final C20371i<LinearGradient> f82460s;

    /* JADX INFO: renamed from: t */
    public final C20371i<RadialGradient> f82461t;

    /* JADX INFO: renamed from: u */
    public final RectF f82462u;

    /* JADX INFO: renamed from: v */
    public final EnumC17622g f82463v;

    /* JADX INFO: renamed from: w */
    public final int f82464w;

    /* JADX INFO: renamed from: x */
    public final AbstractC15637a<C17619d, C17619d> f82465x;

    /* JADX INFO: renamed from: y */
    public final AbstractC15637a<PointF, PointF> f82466y;

    /* JADX INFO: renamed from: z */
    public final AbstractC15637a<PointF, PointF> f82467z;

    public C15253i(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17621f c17621f) {
        super(c2546i0, abstractC18014b, c17621f.m86047b().m86126b(), c17621f.m86052g().m86128b(), c17621f.m86054i(), c17621f.m86056k(), c17621f.m86058m(), c17621f.m86053h(), c17621f.m86048c());
        this.f82460s = new C20371i<>();
        this.f82461t = new C20371i<>();
        this.f82462u = new RectF();
        this.f82458q = c17621f.m86055j();
        this.f82463v = c17621f.m86051f();
        this.f82459r = c17621f.m86059n();
        this.f82464w = (int) (c2546i0.m10765J().m10836d() / 32.0f);
        AbstractC15637a<C17619d, C17619d> abstractC15637aMo85148a = c17621f.m86050e().mo85148a();
        this.f82465x = abstractC15637aMo85148a;
        abstractC15637aMo85148a.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a2 = c17621f.m86057l().mo85148a();
        this.f82466y = abstractC15637aMo85148a2;
        abstractC15637aMo85148a2.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a2);
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a3 = c17621f.m86049d().mo85148a();
        this.f82467z = abstractC15637aMo85148a3;
        abstractC15637aMo85148a3.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a3);
    }

    @Override // p432k7.AbstractC15245a, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: d */
    public void mo78896d(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        if (this.f82459r) {
            return;
        }
        mo78897g(this.f82462u, matrix, false);
        this.f82394i.setShader(this.f82463v == EnumC17622g.LINEAR ? m78918m() : m78919n());
        super.mo78896d(canvas, matrix, i10, c19217b);
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82458q;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p432k7.AbstractC15245a, p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        super.mo78899i(t10, c19679c);
        if (t10 == InterfaceC2560p0.f12058L) {
            C15653q c15653q = this.f82457A;
            if (c15653q != null) {
                this.f82391f.m87804H(c15653q);
            }
            if (c19679c == null) {
                this.f82457A = null;
                return;
            }
            C15653q c15653q2 = new C15653q(c19679c);
            this.f82457A = c15653q2;
            c15653q2.m80250a(this);
            this.f82391f.m87812j(this.f82457A);
        }
    }

    /* JADX INFO: renamed from: k */
    public final int[] m78916k(int[] iArr) {
        C15653q c15653q = this.f82457A;
        if (c15653q != null) {
            Integer[] numArr = (Integer[]) c15653q.mo80257h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public final int m78917l() {
        int iRound = Math.round(this.f82466y.m80255f() * this.f82464w);
        int iRound2 = Math.round(this.f82467z.m80255f() * this.f82464w);
        int iRound3 = Math.round(this.f82465x.m80255f() * this.f82464w);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: m */
    public final LinearGradient m78918m() {
        long jM78917l = m78917l();
        LinearGradient linearGradientM96024d = this.f82460s.m96024d(jM78917l);
        if (linearGradientM96024d != null) {
            return linearGradientM96024d;
        }
        PointF pointFMo80257h = this.f82466y.mo80257h();
        PointF pointFMo80257h2 = this.f82467z.mo80257h();
        C17619d c17619dMo80257h = this.f82465x.mo80257h();
        LinearGradient linearGradient = new LinearGradient(pointFMo80257h.x, pointFMo80257h.y, pointFMo80257h2.x, pointFMo80257h2.y, m78916k(c17619dMo80257h.m86035d()), c17619dMo80257h.m86036e(), Shader.TileMode.CLAMP);
        this.f82460s.m96028i(jM78917l, linearGradient);
        return linearGradient;
    }

    /* JADX INFO: renamed from: n */
    public final RadialGradient m78919n() {
        long jM78917l = m78917l();
        RadialGradient radialGradientM96024d = this.f82461t.m96024d(jM78917l);
        if (radialGradientM96024d != null) {
            return radialGradientM96024d;
        }
        PointF pointFMo80257h = this.f82466y.mo80257h();
        PointF pointFMo80257h2 = this.f82467z.mo80257h();
        C17619d c17619dMo80257h = this.f82465x.mo80257h();
        int[] iArrM78916k = m78916k(c17619dMo80257h.m86035d());
        float[] fArrM86036e = c17619dMo80257h.m86036e();
        float f10 = pointFMo80257h.x;
        float f11 = pointFMo80257h.y;
        RadialGradient radialGradient = new RadialGradient(f10, f11, (float) Math.hypot(pointFMo80257h2.x - f10, pointFMo80257h2.y - f11), iArrM78916k, fArrM86036e, Shader.TileMode.CLAMP);
        this.f82461t.m96028i(jM78917l, radialGradient);
        return radialGradient;
    }
}
