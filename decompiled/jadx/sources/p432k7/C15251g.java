package p432k7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p408j7.C14778a;
import p453l7.AbstractC15637a;
import p453l7.C15638b;
import p453l7.C15640d;
import p453l7.C15653q;
import p509o7.C16697e;
import p572q7.C17631p;
import p598r7.AbstractC18014b;
import p676v7.C19217b;
import p676v7.C19226k;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.g */
/* JADX INFO: loaded from: classes.dex */
public class C15251g implements InterfaceC15249e, AbstractC15637a.b, InterfaceC15255k {

    /* JADX INFO: renamed from: a */
    public final Path f82425a;

    /* JADX INFO: renamed from: b */
    public final Paint f82426b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18014b f82427c;

    /* JADX INFO: renamed from: d */
    public final String f82428d;

    /* JADX INFO: renamed from: e */
    public final boolean f82429e;

    /* JADX INFO: renamed from: f */
    public final List<InterfaceC15257m> f82430f;

    /* JADX INFO: renamed from: g */
    public final AbstractC15637a<Integer, Integer> f82431g;

    /* JADX INFO: renamed from: h */
    public final AbstractC15637a<Integer, Integer> f82432h;

    /* JADX INFO: renamed from: i */
    public AbstractC15637a<ColorFilter, ColorFilter> f82433i;

    /* JADX INFO: renamed from: j */
    public final C2546i0 f82434j;

    /* JADX INFO: renamed from: k */
    public AbstractC15637a<Float, Float> f82435k;

    /* JADX INFO: renamed from: l */
    public float f82436l;

    public C15251g(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17631p c17631p) {
        Path path = new Path();
        this.f82425a = path;
        this.f82426b = new C14778a(1);
        this.f82430f = new ArrayList();
        this.f82427c = abstractC18014b;
        this.f82428d = c17631p.m86106d();
        this.f82429e = c17631p.m86108f();
        this.f82434j = c2546i0;
        if (abstractC18014b.mo87825x() != null) {
            C15640d c15640dMo85148a = abstractC18014b.mo87825x().m86026a().mo85148a();
            this.f82435k = c15640dMo85148a;
            c15640dMo85148a.m80250a(this);
            abstractC18014b.m87812j(this.f82435k);
        }
        if (c17631p.m86104b() == null || c17631p.m86107e() == null) {
            this.f82431g = null;
            this.f82432h = null;
            return;
        }
        path.setFillType(c17631p.m86105c());
        AbstractC15637a<Integer, Integer> abstractC15637aMo85148a = c17631p.m86104b().mo85148a();
        this.f82431g = abstractC15637aMo85148a;
        abstractC15637aMo85148a.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        AbstractC15637a<Integer, Integer> abstractC15637aMo85148a2 = c17631p.m86107e().mo85148a();
        this.f82432h = abstractC15637aMo85148a2;
        abstractC15637aMo85148a2.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a2);
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        this.f82434j.invalidateSelf();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC15247c interfaceC15247c = list2.get(i10);
            if (interfaceC15247c instanceof InterfaceC15257m) {
                this.f82430f.add((InterfaceC15257m) interfaceC15247c);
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
        if (this.f82429e) {
            return;
        }
        if (C2537e.m10728h()) {
            C2537e.m10722b("FillContent#draw");
        }
        int iM80272r = ((C15638b) this.f82431g).m80272r();
        float fIntValue = this.f82432h.mo80257h().intValue() / 100.0f;
        int i11 = 0;
        this.f82426b.setColor((C19226k.m92831c((int) (i10 * fIntValue), 0, 255) << 24) | (iM80272r & 16777215));
        AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82433i;
        if (abstractC15637a != null) {
            this.f82426b.setColorFilter(abstractC15637a.mo80257h());
        }
        AbstractC15637a<Float, Float> abstractC15637a2 = this.f82435k;
        if (abstractC15637a2 != null) {
            float fFloatValue = abstractC15637a2.mo80257h().floatValue();
            if (fFloatValue == LlmConfig.TEMPERATURE_MIN) {
                this.f82426b.setMaskFilter(null);
            } else if (fFloatValue != this.f82436l) {
                this.f82426b.setMaskFilter(this.f82427c.m87826y(fFloatValue));
            }
            this.f82436l = fFloatValue;
        }
        Paint paint = this.f82426b;
        if (c19217b != null) {
            c19217b.m92783c((int) (fIntValue * 255.0f), paint);
        } else {
            paint.clearShadowLayer();
        }
        this.f82425a.reset();
        while (true) {
            int size = this.f82430f.size();
            path = this.f82425a;
            if (i11 >= size) {
                break;
            }
            path.addPath(this.f82430f.get(i11).getPath(), matrix);
            i11++;
        }
        canvas.drawPath(path, this.f82426b);
        if (C2537e.m10728h()) {
            C2537e.m10723c("FillContent#draw");
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        this.f82425a.reset();
        int i10 = 0;
        while (true) {
            int size = this.f82430f.size();
            Path path = this.f82425a;
            if (i10 >= size) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(this.f82430f.get(i10).getPath(), matrix);
                i10++;
            }
        }
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82428d;
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        if (t10 == InterfaceC2560p0.f12063a) {
            this.f82431g.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12066d) {
            this.f82432h.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12057K) {
            AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82433i;
            if (abstractC15637a != null) {
                this.f82427c.m87804H(abstractC15637a);
            }
            if (c19679c == null) {
                this.f82433i = null;
                return;
            }
            C15653q c15653q = new C15653q(c19679c);
            this.f82433i = c15653q;
            c15653q.m80250a(this);
            this.f82427c.m87812j(this.f82433i);
            return;
        }
        if (t10 == InterfaceC2560p0.f12072j) {
            AbstractC15637a<Float, Float> abstractC15637a2 = this.f82435k;
            if (abstractC15637a2 != null) {
                abstractC15637a2.m80264o(c19679c);
                return;
            }
            C15653q c15653q2 = new C15653q(c19679c);
            this.f82435k = c15653q2;
            c15653q2.m80250a(this);
            this.f82427c.m87812j(this.f82435k);
        }
    }
}
