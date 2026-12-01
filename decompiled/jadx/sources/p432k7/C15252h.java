package p432k7;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p408j7.C14778a;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p453l7.C15653q;
import p509o7.C16697e;
import p572q7.C17619d;
import p572q7.C17620e;
import p572q7.EnumC17622g;
import p598r7.AbstractC18014b;
import p676v7.C19217b;
import p676v7.C19226k;
import p697w7.C19679c;
import p743y0.C20371i;

/* JADX INFO: renamed from: k7.h */
/* JADX INFO: loaded from: classes.dex */
public class C15252h implements InterfaceC15249e, AbstractC15637a.b, InterfaceC15255k {

    /* JADX INFO: renamed from: a */
    public final String f82437a;

    /* JADX INFO: renamed from: b */
    public final boolean f82438b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18014b f82439c;

    /* JADX INFO: renamed from: d */
    public final C20371i<LinearGradient> f82440d = new C20371i<>();

    /* JADX INFO: renamed from: e */
    public final C20371i<RadialGradient> f82441e = new C20371i<>();

    /* JADX INFO: renamed from: f */
    public final Path f82442f;

    /* JADX INFO: renamed from: g */
    public final Paint f82443g;

    /* JADX INFO: renamed from: h */
    public final RectF f82444h;

    /* JADX INFO: renamed from: i */
    public final List<InterfaceC15257m> f82445i;

    /* JADX INFO: renamed from: j */
    public final EnumC17622g f82446j;

    /* JADX INFO: renamed from: k */
    public final AbstractC15637a<C17619d, C17619d> f82447k;

    /* JADX INFO: renamed from: l */
    public final AbstractC15637a<Integer, Integer> f82448l;

    /* JADX INFO: renamed from: m */
    public final AbstractC15637a<PointF, PointF> f82449m;

    /* JADX INFO: renamed from: n */
    public final AbstractC15637a<PointF, PointF> f82450n;

    /* JADX INFO: renamed from: o */
    public AbstractC15637a<ColorFilter, ColorFilter> f82451o;

    /* JADX INFO: renamed from: p */
    public C15653q f82452p;

    /* JADX INFO: renamed from: q */
    public final C2546i0 f82453q;

    /* JADX INFO: renamed from: r */
    public final int f82454r;

    /* JADX INFO: renamed from: s */
    public AbstractC15637a<Float, Float> f82455s;

    /* JADX INFO: renamed from: t */
    public float f82456t;

    public C15252h(C2546i0 c2546i0, C2547j c2547j, AbstractC18014b abstractC18014b, C17620e c17620e) {
        Path path = new Path();
        this.f82442f = path;
        this.f82443g = new C14778a(1);
        this.f82444h = new RectF();
        this.f82445i = new ArrayList();
        this.f82456t = LlmConfig.TEMPERATURE_MIN;
        this.f82439c = abstractC18014b;
        this.f82437a = c17620e.m86043f();
        this.f82438b = c17620e.m86046i();
        this.f82453q = c2546i0;
        this.f82446j = c17620e.m86042e();
        path.setFillType(c17620e.m86040c());
        this.f82454r = (int) (c2547j.m10836d() / 32.0f);
        AbstractC15637a<C17619d, C17619d> abstractC15637aMo85148a = c17620e.m86041d().mo85148a();
        this.f82447k = abstractC15637aMo85148a;
        abstractC15637aMo85148a.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        AbstractC15637a<Integer, Integer> abstractC15637aMo85148a2 = c17620e.m86044g().mo85148a();
        this.f82448l = abstractC15637aMo85148a2;
        abstractC15637aMo85148a2.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a2);
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a3 = c17620e.m86045h().mo85148a();
        this.f82449m = abstractC15637aMo85148a3;
        abstractC15637aMo85148a3.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a3);
        AbstractC15637a<PointF, PointF> abstractC15637aMo85148a4 = c17620e.m86039b().mo85148a();
        this.f82450n = abstractC15637aMo85148a4;
        abstractC15637aMo85148a4.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a4);
        if (abstractC18014b.mo87825x() != null) {
            C15640d c15640dMo85148a = abstractC18014b.mo87825x().m86026a().mo85148a();
            this.f82455s = c15640dMo85148a;
            c15640dMo85148a.m80250a(this);
            abstractC18014b.m87812j(this.f82455s);
        }
    }

    /* JADX INFO: renamed from: h */
    private int[] m78912h(int[] iArr) {
        C15653q c15653q = this.f82452p;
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

    /* JADX INFO: renamed from: j */
    private int m78913j() {
        int iRound = Math.round(this.f82449m.m80255f() * this.f82454r);
        int iRound2 = Math.round(this.f82450n.m80255f() * this.f82454r);
        int iRound3 = Math.round(this.f82447k.m80255f() * this.f82454r);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: k */
    private LinearGradient m78914k() {
        float[] fArr;
        int[] iArr;
        long jM78913j = m78913j();
        LinearGradient linearGradientM96024d = this.f82440d.m96024d(jM78913j);
        if (linearGradientM96024d != null) {
            return linearGradientM96024d;
        }
        PointF pointFMo80257h = this.f82449m.mo80257h();
        PointF pointFMo80257h2 = this.f82450n.mo80257h();
        C17619d c17619dMo80257h = this.f82447k.mo80257h();
        int[] iArrM78912h = m78912h(c17619dMo80257h.m86035d());
        float[] fArrM86036e = c17619dMo80257h.m86036e();
        if (iArrM78912h.length < 2) {
            iArr = new int[]{iArrM78912h[0], iArrM78912h[0]};
            fArr = new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f};
        } else {
            fArr = fArrM86036e;
            iArr = iArrM78912h;
        }
        LinearGradient linearGradient = new LinearGradient(pointFMo80257h.x, pointFMo80257h.y, pointFMo80257h2.x, pointFMo80257h2.y, iArr, fArr, Shader.TileMode.CLAMP);
        this.f82440d.m96028i(jM78913j, linearGradient);
        return linearGradient;
    }

    /* JADX INFO: renamed from: l */
    private RadialGradient m78915l() {
        float[] fArr;
        int[] iArr;
        long jM78913j = m78913j();
        RadialGradient radialGradientM96024d = this.f82441e.m96024d(jM78913j);
        if (radialGradientM96024d != null) {
            return radialGradientM96024d;
        }
        PointF pointFMo80257h = this.f82449m.mo80257h();
        PointF pointFMo80257h2 = this.f82450n.mo80257h();
        C17619d c17619dMo80257h = this.f82447k.mo80257h();
        int[] iArrM78912h = m78912h(c17619dMo80257h.m86035d());
        float[] fArrM86036e = c17619dMo80257h.m86036e();
        if (iArrM78912h.length < 2) {
            iArr = new int[]{iArrM78912h[0], iArrM78912h[0]};
            fArr = new float[]{LlmConfig.TEMPERATURE_MIN, 1.0f};
        } else {
            fArr = fArrM86036e;
            iArr = iArrM78912h;
        }
        float f10 = pointFMo80257h.x;
        float f11 = pointFMo80257h.y;
        float fHypot = (float) Math.hypot(pointFMo80257h2.x - f10, pointFMo80257h2.y - f11);
        if (fHypot <= LlmConfig.TEMPERATURE_MIN) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient = new RadialGradient(f10, f11, fHypot, iArr, fArr, Shader.TileMode.CLAMP);
        this.f82441e.m96028i(jM78913j, radialGradient);
        return radialGradient;
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        this.f82453q.invalidateSelf();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC15247c interfaceC15247c = list2.get(i10);
            if (interfaceC15247c instanceof InterfaceC15257m) {
                this.f82445i.add((InterfaceC15257m) interfaceC15247c);
            }
        }
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: c */
    public void mo78895c(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        C19226k.m92839k(c16697e, i10, list, c16697e2, this);
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: d */
    public void mo78896d(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        Path path;
        if (this.f82438b) {
            return;
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("GradientFillContent#draw");
        }
        this.f82442f.reset();
        int i11 = 0;
        while (true) {
            int size = this.f82445i.size();
            path = this.f82442f;
            if (i11 >= size) {
                break;
            }
            path.addPath(this.f82445i.get(i11).getPath(), matrix);
            i11++;
        }
        path.computeBounds(this.f82444h, false);
        Shader shaderM78914k = this.f82446j == EnumC17622g.LINEAR ? m78914k() : m78915l();
        shaderM78914k.setLocalMatrix(matrix);
        this.f82443g.setShader(shaderM78914k);
        AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82451o;
        if (abstractC15637a != null) {
            this.f82443g.setColorFilter(abstractC15637a.mo80257h());
        }
        AbstractC15637a<Float, Float> abstractC15637a2 = this.f82455s;
        if (abstractC15637a2 != null) {
            float fFloatValue = abstractC15637a2.mo80257h().floatValue();
            if (fFloatValue == LlmConfig.TEMPERATURE_MIN) {
                this.f82443g.setMaskFilter(null);
            } else if (fFloatValue != this.f82456t) {
                this.f82443g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f82456t = fFloatValue;
        }
        float fIntValue = this.f82448l.mo80257h().intValue() / 100.0f;
        this.f82443g.setAlpha(C19226k.m92831c((int) (i10 * fIntValue), 0, 255));
        if (c19217b != null) {
            c19217b.m92783c((int) (fIntValue * 255.0f), this.f82443g);
        }
        canvas.drawPath(this.f82442f, this.f82443g);
        if (C2537e.m10728h()) {
            C2537e.m10723c("GradientFillContent#draw");
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        this.f82442f.reset();
        int i10 = 0;
        while (true) {
            int size = this.f82445i.size();
            Path path = this.f82442f;
            if (i10 >= size) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(this.f82445i.get(i10).getPath(), matrix);
                i10++;
            }
        }
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82437a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        if (t10 == InterfaceC2560p0.f12066d) {
            this.f82448l.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12057K) {
            AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82451o;
            if (abstractC15637a != null) {
                this.f82439c.m87804H(abstractC15637a);
            }
            if (c19679c == null) {
                this.f82451o = null;
                return;
            }
            C15653q c15653q = new C15653q(c19679c);
            this.f82451o = c15653q;
            c15653q.m80250a(this);
            this.f82439c.m87812j(this.f82451o);
            return;
        }
        if (t10 != InterfaceC2560p0.f12058L) {
            if (t10 == InterfaceC2560p0.f12072j) {
                AbstractC15637a<Float, Float> abstractC15637a2 = this.f82455s;
                if (abstractC15637a2 != null) {
                    abstractC15637a2.m80264o(c19679c);
                    return;
                }
                C15653q c15653q2 = new C15653q(c19679c);
                this.f82455s = c15653q2;
                c15653q2.m80250a(this);
                this.f82439c.m87812j(this.f82455s);
                return;
            }
            return;
        }
        C15653q c15653q3 = this.f82452p;
        if (c15653q3 != null) {
            this.f82439c.m87804H(c15653q3);
        }
        if (c19679c == null) {
            this.f82452p = null;
            return;
        }
        this.f82440d.m96021a();
        this.f82441e.m96021a();
        C15653q c15653q4 = new C15653q(c19679c);
        this.f82452p = c15653q4;
        c15653q4.m80250a(this);
        this.f82439c.m87812j(this.f82452p);
    }
}
