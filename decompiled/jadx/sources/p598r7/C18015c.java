package p598r7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.C2537e;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.airbnb.lottie.InterfaceC2560p0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p453l7.AbstractC15637a;
import p453l7.C15639c;
import p453l7.C15640d;
import p453l7.C15653q;
import p509o7.C16697e;
import p554p7.C17401b;
import p676v7.C19217b;
import p676v7.C19238w;
import p697w7.C19679c;
import p743y0.C20371i;

/* JADX INFO: renamed from: r7.c */
/* JADX INFO: loaded from: classes.dex */
public class C18015c extends AbstractC18014b {

    /* JADX INFO: renamed from: E */
    public AbstractC15637a<Float, Float> f92477E;

    /* JADX INFO: renamed from: F */
    public final List<AbstractC18014b> f92478F;

    /* JADX INFO: renamed from: G */
    public final RectF f92479G;

    /* JADX INFO: renamed from: H */
    public final RectF f92480H;

    /* JADX INFO: renamed from: I */
    public final RectF f92481I;

    /* JADX INFO: renamed from: J */
    public final C19238w f92482J;

    /* JADX INFO: renamed from: K */
    public final C19238w.a f92483K;

    /* JADX INFO: renamed from: L */
    public float f92484L;

    /* JADX INFO: renamed from: M */
    public boolean f92485M;

    /* JADX INFO: renamed from: N */
    public C15639c f92486N;

    /* JADX INFO: renamed from: r7.c$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f92487a;

        static {
            int[] iArr = new int[C18017e.b.values().length];
            f92487a = iArr;
            try {
                iArr[C18017e.b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f92487a[C18017e.b.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C18015c(C2546i0 c2546i0, C18017e c18017e, List<C18017e> list, C2547j c2547j) {
        int i10;
        AbstractC18014b abstractC18014b;
        super(c2546i0, c18017e);
        this.f92478F = new ArrayList();
        this.f92479G = new RectF();
        this.f92480H = new RectF();
        this.f92481I = new RectF();
        this.f92482J = new C19238w();
        this.f92483K = new C19238w.a();
        this.f92485M = true;
        C17401b c17401bM87852v = c18017e.m87852v();
        if (c17401bM87852v != null) {
            C15640d c15640dMo85148a = c17401bM87852v.mo85148a();
            this.f92477E = c15640dMo85148a;
            m87812j(c15640dMo85148a);
            this.f92477E.m80250a(this);
        } else {
            this.f92477E = null;
        }
        C20371i c20371i = new C20371i(c2547j.m10843k().size());
        int size = list.size() - 1;
        AbstractC18014b abstractC18014b2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            C18017e c18017e2 = list.get(size);
            AbstractC18014b abstractC18014bM87796v = AbstractC18014b.m87796v(this, c18017e2, c2546i0, c2547j);
            if (abstractC18014bM87796v != null) {
                c20371i.m96028i(abstractC18014bM87796v.m87797A().m87835e(), abstractC18014bM87796v);
                if (abstractC18014b2 != null) {
                    abstractC18014b2.m87806J(abstractC18014bM87796v);
                    abstractC18014b2 = null;
                } else {
                    this.f92478F.add(0, abstractC18014bM87796v);
                    int i11 = a.f92487a[c18017e2.m87839i().ordinal()];
                    if (i11 == 1 || i11 == 2) {
                        abstractC18014b2 = abstractC18014bM87796v;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < c20371i.m96031l(); i10++) {
            AbstractC18014b abstractC18014b3 = (AbstractC18014b) c20371i.m96024d(c20371i.m96027h(i10));
            if (abstractC18014b3 != null && (abstractC18014b = (AbstractC18014b) c20371i.m96024d(abstractC18014b3.m87797A().m87841k())) != null) {
                abstractC18014b3.m87808L(abstractC18014b);
            }
        }
        if (m87827z() != null) {
            this.f92486N = new C15639c(this, this, m87827z());
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: I */
    public void mo87805I(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        for (int i11 = 0; i11 < this.f92478F.size(); i11++) {
            this.f92478F.get(i11).mo78895c(c16697e, i10, list, c16697e2);
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: K */
    public void mo87807K(boolean z10) {
        super.mo87807K(z10);
        Iterator<AbstractC18014b> it = this.f92478F.iterator();
        while (it.hasNext()) {
            it.next().mo87807K(z10);
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: M */
    public void mo87809M(float f10) {
        if (C2537e.m10728h()) {
            C2537e.m10722b("CompositionLayer#setProgress");
        }
        this.f92484L = f10;
        super.mo87809M(f10);
        if (this.f92477E != null) {
            f10 = ((this.f92477E.mo80257h().floatValue() * this.f92465q.m87833c().m10841i()) - this.f92465q.m87833c().m10848p()) / (this.f92464p.m10765J().m10837e() + 0.01f);
        }
        if (this.f92477E == null) {
            f10 -= this.f92465q.m87849s();
        }
        if (this.f92465q.m87853w() != LlmConfig.TEMPERATURE_MIN && !"__container".equals(this.f92465q.m87840j())) {
            f10 /= this.f92465q.m87853w();
        }
        for (int size = this.f92478F.size() - 1; size >= 0; size--) {
            this.f92478F.get(size).mo87809M(f10);
        }
        if (C2537e.m10728h()) {
            C2537e.m10723c("CompositionLayer#setProgress");
        }
    }

    /* JADX INFO: renamed from: P */
    public float m87828P() {
        return this.f92484L;
    }

    /* JADX INFO: renamed from: Q */
    public void m87829Q(boolean z10) {
        this.f92485M = z10;
    }

    @Override // p598r7.AbstractC18014b, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo78897g(rectF, matrix, z10);
        for (int size = this.f92478F.size() - 1; size >= 0; size--) {
            this.f92479G.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
            this.f92478F.get(size).mo78897g(this.f92479G, this.f92463o, true);
            rectF.union(this.f92479G);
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
        if (t10 == InterfaceC2560p0.f12051E) {
            if (c19679c == null) {
                AbstractC15637a<Float, Float> abstractC15637a = this.f92477E;
                if (abstractC15637a != null) {
                    abstractC15637a.m80264o(null);
                    return;
                }
                return;
            }
            C15653q c15653q = new C15653q(c19679c);
            this.f92477E = c15653q;
            c15653q.m80250a(this);
            m87812j(this.f92477E);
            return;
        }
        if (t10 == InterfaceC2560p0.f12067e && (c15639c5 = this.f92486N) != null) {
            c15639c5.m80276c(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12053G && (c15639c4 = this.f92486N) != null) {
            c15639c4.m80279f(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12054H && (c15639c3 = this.f92486N) != null) {
            c15639c3.m80277d(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12055I && (c15639c2 = this.f92486N) != null) {
            c15639c2.m80278e(c19679c);
        } else {
            if (t10 != InterfaceC2560p0.f12056J || (c15639c = this.f92486N) == null) {
                return;
            }
            c15639c.m80280g(c19679c);
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: u */
    public void mo87823u(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        Canvas canvasM92859i;
        if (C2537e.m10728h()) {
            C2537e.m10722b("CompositionLayer#draw");
        }
        boolean z10 = false;
        boolean z11 = (c19217b == null && this.f92486N == null) ? false : true;
        if ((this.f92464p.m10801f0() && this.f92478F.size() > 1 && i10 != 255) || (z11 && this.f92464p.m10802g0())) {
            z10 = true;
        }
        int i11 = z10 ? 255 : i10;
        C15639c c15639c = this.f92486N;
        if (c15639c != null) {
            c19217b = c15639c.m80275b(matrix, i11);
        }
        if (this.f92485M || !"__container".equals(this.f92465q.m87840j())) {
            this.f92480H.set(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, this.f92465q.m87843m(), this.f92465q.m87842l());
            matrix.mapRect(this.f92480H);
        } else {
            this.f92480H.setEmpty();
            Iterator<AbstractC18014b> it = this.f92478F.iterator();
            while (it.hasNext()) {
                it.next().mo78897g(this.f92481I, matrix, true);
                this.f92480H.union(this.f92481I);
            }
        }
        if (z10) {
            this.f92483K.m92865f();
            C19238w.a aVar = this.f92483K;
            aVar.f97200a = i10;
            if (c19217b != null) {
                c19217b.m92782b(aVar);
                c19217b = null;
            }
            canvasM92859i = this.f92482J.m92859i(canvas, this.f92480H, this.f92483K);
        } else {
            canvasM92859i = canvas;
        }
        canvas.save();
        if (canvas.clipRect(this.f92480H)) {
            for (int size = this.f92478F.size() - 1; size >= 0; size--) {
                this.f92478F.get(size).mo78896d(canvasM92859i, matrix, i11, c19217b);
            }
        }
        if (z10) {
            this.f92482J.m92855e();
        }
        canvas.restore();
        if (C2537e.m10728h()) {
            C2537e.m10723c("CompositionLayer#draw");
        }
    }
}
