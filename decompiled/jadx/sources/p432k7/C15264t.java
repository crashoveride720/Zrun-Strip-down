package p432k7;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import p453l7.AbstractC15637a;
import p453l7.C15638b;
import p453l7.C15653q;
import p572q7.C17634s;
import p598r7.AbstractC18014b;
import p676v7.C19217b;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.t */
/* JADX INFO: loaded from: classes.dex */
public class C15264t extends AbstractC15245a {

    /* JADX INFO: renamed from: q */
    public final AbstractC18014b f82526q;

    /* JADX INFO: renamed from: r */
    public final String f82527r;

    /* JADX INFO: renamed from: s */
    public final boolean f82528s;

    /* JADX INFO: renamed from: t */
    public final AbstractC15637a<Integer, Integer> f82529t;

    /* JADX INFO: renamed from: u */
    public AbstractC15637a<ColorFilter, ColorFilter> f82530u;

    public C15264t(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17634s c17634s) {
        super(c2546i0, abstractC18014b, c17634s.m86115b().m86126b(), c17634s.m86118e().m86128b(), c17634s.m86120g(), c17634s.m86122i(), c17634s.m86123j(), c17634s.m86119f(), c17634s.m86117d());
        this.f82526q = abstractC18014b;
        this.f82527r = c17634s.m86121h();
        this.f82528s = c17634s.m86124k();
        AbstractC15637a<Integer, Integer> abstractC15637aMo85148a = c17634s.m86116c().mo85148a();
        this.f82529t = abstractC15637aMo85148a;
        abstractC15637aMo85148a.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a);
    }

    @Override // p432k7.AbstractC15245a, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: d */
    public void mo78896d(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        if (this.f82528s) {
            return;
        }
        this.f82394i.setColor(((C15638b) this.f82529t).m80272r());
        AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82530u;
        if (abstractC15637a != null) {
            this.f82394i.setColorFilter(abstractC15637a.mo80257h());
        }
        super.mo78896d(canvas, matrix, i10, c19217b);
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82527r;
    }

    @Override // p432k7.AbstractC15245a, p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        super.mo78899i(t10, c19679c);
        if (t10 == InterfaceC2560p0.f12064b) {
            this.f82529t.m80264o(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12057K) {
            AbstractC15637a<ColorFilter, ColorFilter> abstractC15637a = this.f82530u;
            if (abstractC15637a != null) {
                this.f82526q.m87804H(abstractC15637a);
            }
            if (c19679c == null) {
                this.f82530u = null;
                return;
            }
            C15653q c15653q = new C15653q(c19679c);
            this.f82530u = c15653q;
            c15653q.m80250a(this);
            this.f82526q.m87812j(this.f82529t);
        }
    }
}
