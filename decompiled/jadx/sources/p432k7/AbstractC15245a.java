package p432k7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p408j7.C14778a;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p453l7.C15653q;
import p509o7.C16697e;
import p554p7.C17401b;
import p554p7.C17403d;
import p572q7.C17635t;
import p598r7.AbstractC18014b;
import p676v7.C19217b;
import p676v7.C19226k;
import p676v7.C19239x;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC15245a implements AbstractC15637a.b, InterfaceC15255k, InterfaceC15249e {

    /* JADX INFO: renamed from: e */
    public final C2546i0 f82390e;

    /* JADX INFO: renamed from: f */
    public final AbstractC18014b f82391f;

    /* JADX INFO: renamed from: h */
    public final float[] f82393h;

    /* JADX INFO: renamed from: i */
    public final Paint f82394i;

    /* JADX INFO: renamed from: j */
    public final AbstractC15637a<?, Float> f82395j;

    /* JADX INFO: renamed from: k */
    public final AbstractC15637a<?, Integer> f82396k;

    /* JADX INFO: renamed from: l */
    public final List<AbstractC15637a<?, Float>> f82397l;

    /* JADX INFO: renamed from: m */
    public final AbstractC15637a<?, Float> f82398m;

    /* JADX INFO: renamed from: n */
    public AbstractC15637a<ColorFilter, ColorFilter> f82399n;

    /* JADX INFO: renamed from: o */
    public AbstractC15637a<Float, Float> f82400o;

    /* JADX INFO: renamed from: p */
    public float f82401p;

    /* JADX INFO: renamed from: a */
    public final PathMeasure f82386a = new PathMeasure();

    /* JADX INFO: renamed from: b */
    public final Path f82387b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f82388c = new Path();

    /* JADX INFO: renamed from: d */
    public final RectF f82389d = new RectF();

    /* JADX INFO: renamed from: g */
    public final List<b> f82392g = new ArrayList();

    /* JADX INFO: renamed from: k7.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<InterfaceC15257m> f82402a;

        /* JADX INFO: renamed from: b */
        public final C15265u f82403b;

        public b(C15265u c15265u) {
            this.f82402a = new ArrayList();
            this.f82403b = c15265u;
        }
    }

    public AbstractC15245a(C2546i0 c2546i0, AbstractC18014b abstractC18014b, Paint.Cap cap, Paint.Join join, float f10, C17403d c17403d, C17401b c17401b, List<C17401b> list, C17401b c17401b2) {
        C14778a c14778a = new C14778a(1);
        this.f82394i = c14778a;
        this.f82401p = LlmConfig.TEMPERATURE_MIN;
        this.f82390e = c2546i0;
        this.f82391f = abstractC18014b;
        c14778a.setStyle(Paint.Style.STROKE);
        c14778a.setStrokeCap(cap);
        c14778a.setStrokeJoin(join);
        c14778a.setStrokeMiter(f10);
        this.f82396k = c17403d.mo85148a();
        this.f82395j = c17401b.mo85148a();
        if (c17401b2 == null) {
            this.f82398m = null;
        } else {
            this.f82398m = c17401b2.mo85148a();
        }
        this.f82397l = new ArrayList(list.size());
        this.f82393h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f82397l.add(list.get(i10).mo85148a());
        }
        abstractC18014b.m87812j(this.f82396k);
        abstractC18014b.m87812j(this.f82395j);
        for (int i11 = 0; i11 < this.f82397l.size(); i11++) {
            abstractC18014b.m87812j(this.f82397l.get(i11));
        }
        AbstractC15637a<?, Float> abstractC15637a = this.f82398m;
        if (abstractC15637a != null) {
            abstractC18014b.m87812j(abstractC15637a);
        }
        this.f82396k.m80250a(this);
        this.f82395j.m80250a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f82397l.get(i12).m80250a(this);
        }
        AbstractC15637a<?, Float> abstractC15637a2 = this.f82398m;
        if (abstractC15637a2 != null) {
            abstractC15637a2.m80250a(this);
        }
        if (abstractC18014b.mo87825x() != null) {
            C15640d c15640dMo85148a = abstractC18014b.mo87825x().m86026a().mo85148a();
            this.f82400o = c15640dMo85148a;
            c15640dMo85148a.m80250a(this);
            abstractC18014b.m87812j(this.f82400o);
        }
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        this.f82390e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        C15265u c15265u = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            InterfaceC15247c interfaceC15247c = list.get(size);
            if (interfaceC15247c instanceof C15265u) {
                C15265u c15265u2 = (C15265u) interfaceC15247c;
                if (c15265u2.m78938k() == C17635t.a.INDIVIDUALLY) {
                    c15265u = c15265u2;
                }
            }
        }
        if (c15265u != null) {
            c15265u.m78934c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            InterfaceC15247c interfaceC15247c2 = list2.get(size2);
            if (interfaceC15247c2 instanceof C15265u) {
                C15265u c15265u3 = (C15265u) interfaceC15247c2;
                if (c15265u3.m78938k() == C17635t.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f82392g.add(bVar);
                    }
                    bVar = new b(c15265u3);
                    c15265u3.m78934c(this);
                } else if (!(interfaceC15247c2 instanceof InterfaceC15257m)) {
                    if (bVar == null) {
                        bVar = new b(c15265u);
                    }
                    bVar.f82402a.add((InterfaceC15257m) interfaceC15247c2);
                }
            } else if (!(interfaceC15247c2 instanceof InterfaceC15257m)) {
                if (bVar == null) {
                    bVar = new b(c15265u);
                }
                bVar.f82402a.add((InterfaceC15257m) interfaceC15247c2);
            }
        }
        if (bVar != null) {
            this.f82392g.add(bVar);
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
        if (C2537e.m10728h()) {
            C2537e.m10722b("StrokeContent#draw");
        }
        if (C19239x.m92874h(matrix)) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("StrokeContent#draw");
                return;
            }
            return;
        }
        float fIntValue = this.f82396k.mo80257h().intValue() / 100.0f;
        this.f82394i.setAlpha(C19226k.m92831c((int) (i10 * fIntValue), 0, 255));
        this.f82394i.setStrokeWidth(((C15640d) this.f82395j).m80283r());
        if (this.f82394i.getStrokeWidth() <= LlmConfig.TEMPERATURE_MIN) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("StrokeContent#draw");
                return;
            }
            return;
        }
        m78898h();
        AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82399n;
        if (abstractC15637a != null) {
            this.f82394i.setColorFilter(abstractC15637a.mo80257h());
        }
        AbstractC15637a<Float, Float> abstractC15637a2 = this.f82400o;
        if (abstractC15637a2 != null) {
            float fFloatValue = abstractC15637a2.mo80257h().floatValue();
            if (fFloatValue == LlmConfig.TEMPERATURE_MIN) {
                this.f82394i.setMaskFilter(null);
            } else if (fFloatValue != this.f82401p) {
                this.f82394i.setMaskFilter(this.f82391f.m87826y(fFloatValue));
            }
            this.f82401p = fFloatValue;
        }
        if (c19217b != null) {
            c19217b.m92783c((int) (fIntValue * 255.0f), this.f82394i);
        }
        canvas.save();
        canvas.concat(matrix);
        for (int i11 = 0; i11 < this.f82392g.size(); i11++) {
            b bVar = this.f82392g.get(i11);
            if (bVar.f82403b != null) {
                m78900j(canvas, bVar);
            } else {
                if (C2537e.m10728h()) {
                    C2537e.m10722b("StrokeContent#buildPath");
                }
                this.f82387b.reset();
                for (int size = bVar.f82402a.size() - 1; size >= 0; size--) {
                    this.f82387b.addPath(((InterfaceC15257m) bVar.f82402a.get(size)).getPath());
                }
                if (C2537e.m10728h()) {
                    C2537e.m10723c("StrokeContent#buildPath");
                    C2537e.m10722b("StrokeContent#drawPath");
                }
                canvas.drawPath(this.f82387b, this.f82394i);
                if (C2537e.m10728h()) {
                    C2537e.m10723c("StrokeContent#drawPath");
                }
            }
        }
        canvas.restore();
        if (C2537e.m10728h()) {
            C2537e.m10723c("StrokeContent#draw");
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("StrokeContent#getBounds");
        }
        this.f82387b.reset();
        for (int i10 = 0; i10 < this.f82392g.size(); i10++) {
            b bVar = this.f82392g.get(i10);
            for (int i11 = 0; i11 < bVar.f82402a.size(); i11++) {
                this.f82387b.addPath(((InterfaceC15257m) bVar.f82402a.get(i11)).getPath(), matrix);
            }
        }
        this.f82387b.computeBounds(this.f82389d, false);
        float fM80283r = ((C15640d) this.f82395j).m80283r();
        RectF rectF2 = this.f82389d;
        float f10 = fM80283r / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f82389d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        if (C2537e.m10728h()) {
            C2537e.m10723c("StrokeContent#getBounds");
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m78898h() {
        if (C2537e.m10728h()) {
            C2537e.m10722b("StrokeContent#applyDashPattern");
        }
        if (this.f82397l.isEmpty()) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("StrokeContent#applyDashPattern");
                return;
            }
            return;
        }
        for (int i10 = 0; i10 < this.f82397l.size(); i10++) {
            this.f82393h[i10] = this.f82397l.get(i10).mo80257h().floatValue();
            int i11 = i10 % 2;
            float[] fArr = this.f82393h;
            if (i11 == 0) {
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else if (fArr[i10] < 0.1f) {
                fArr[i10] = 0.1f;
            }
        }
        AbstractC15637a<?, Float> abstractC15637a = this.f82398m;
        this.f82394i.setPathEffect(new DashPathEffect(this.f82393h, abstractC15637a == null ? LlmConfig.TEMPERATURE_MIN : abstractC15637a.mo80257h().floatValue()));
        if (C2537e.m10728h()) {
            C2537e.m10723c("StrokeContent#applyDashPattern");
        }
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        if (t10 == InterfaceC2560p0.f12066d) {
            this.f82396k.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12081s) {
            this.f82395j.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12057K) {
            AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82399n;
            if (abstractC15637a != null) {
                this.f82391f.m87804H(abstractC15637a);
            }
            if (c19679c == null) {
                this.f82399n = null;
                return;
            }
            C15653q c15653q = new C15653q(c19679c);
            this.f82399n = c15653q;
            c15653q.m80250a(this);
            this.f82391f.m87812j(this.f82399n);
            return;
        }
        if (t10 == InterfaceC2560p0.f12072j) {
            AbstractC15637a<Float, Float> abstractC15637a2 = this.f82400o;
            if (abstractC15637a2 != null) {
                abstractC15637a2.m80264o(c19679c);
                return;
            }
            C15653q c15653q2 = new C15653q(c19679c);
            this.f82400o = c15653q2;
            c15653q2.m80250a(this);
            this.f82391f.m87812j(this.f82400o);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0123  */
    /* JADX INFO: renamed from: j */
    public final void m78900j(Canvas canvas, b bVar) {
        float f10;
        if (C2537e.m10728h()) {
            C2537e.m10722b("StrokeContent#applyTrimPath");
        }
        if (bVar.f82403b == null) {
            if (C2537e.m10728h()) {
                C2537e.m10723c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f82387b.reset();
        for (int size = bVar.f82402a.size() - 1; size >= 0; size--) {
            this.f82387b.addPath(((InterfaceC15257m) bVar.f82402a.get(size)).getPath());
        }
        float fFloatValue = bVar.f82403b.m78937j().mo80257h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.f82403b.m78935h().mo80257h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.f82403b.m78936i().mo80257h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f82387b, this.f82394i);
            if (C2537e.m10728h()) {
                C2537e.m10723c("StrokeContent#applyTrimPath");
                return;
            }
            return;
        }
        this.f82386a.setPath(this.f82387b, false);
        float length = this.f82386a.getLength();
        while (this.f82386a.nextContour()) {
            length += this.f82386a.getLength();
        }
        float f11 = fFloatValue3 * length;
        float f12 = (fFloatValue * length) + f11;
        float fMin = Math.min((fFloatValue2 * length) + f11, (f12 + length) - 1.0f);
        float f13 = 0.0f;
        for (int size2 = bVar.f82402a.size() - 1; size2 >= 0; size2--) {
            this.f82388c.set(((InterfaceC15257m) bVar.f82402a.get(size2)).getPath());
            this.f82386a.setPath(this.f82388c, false);
            float length2 = this.f82386a.getLength();
            if (fMin > length) {
                float f14 = fMin - length;
                if (f14 >= f13 + length2 || f13 >= f14) {
                    f10 = f13 + length2;
                    if (f10 < f12 && f13 <= fMin) {
                        if (f10 > fMin || f12 >= f13) {
                            C19239x.m92867a(this.f82388c, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f10 ? 1.0f : (fMin - f13) / length2, LlmConfig.TEMPERATURE_MIN);
                            canvas.drawPath(this.f82388c, this.f82394i);
                        } else {
                            canvas.drawPath(this.f82388c, this.f82394i);
                        }
                    }
                } else {
                    C19239x.m92867a(this.f82388c, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), LlmConfig.TEMPERATURE_MIN);
                    canvas.drawPath(this.f82388c, this.f82394i);
                }
            } else {
                f10 = f13 + length2;
                if (f10 < f12) {
                }
            }
            f13 += length2;
        }
        if (C2537e.m10728h()) {
            C2537e.m10723c("StrokeContent#applyTrimPath");
        }
    }
}
