package p432k7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.InterfaceC2560p0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import p453l7.AbstractC15637a;
import p453l7.C15640d;
import p453l7.C15652p;
import p509o7.C16697e;
import p572q7.C17628m;
import p598r7.AbstractC18014b;
import p676v7.C19217b;
import p676v7.C19226k;
import p697w7.C19679c;

/* JADX INFO: renamed from: k7.p */
/* JADX INFO: loaded from: classes.dex */
public class C15260p implements InterfaceC15249e, InterfaceC15257m, InterfaceC15254j, AbstractC15637a.b, InterfaceC15255k {

    /* JADX INFO: renamed from: a */
    public final Matrix f82505a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Path f82506b = new Path();

    /* JADX INFO: renamed from: c */
    public final C2546i0 f82507c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18014b f82508d;

    /* JADX INFO: renamed from: e */
    public final String f82509e;

    /* JADX INFO: renamed from: f */
    public final boolean f82510f;

    /* JADX INFO: renamed from: g */
    public final AbstractC15637a<Float, Float> f82511g;

    /* JADX INFO: renamed from: h */
    public final AbstractC15637a<Float, Float> f82512h;

    /* JADX INFO: renamed from: i */
    public final C15652p f82513i;

    /* JADX INFO: renamed from: j */
    public C15248d f82514j;

    public C15260p(C2546i0 c2546i0, AbstractC18014b abstractC18014b, C17628m c17628m) {
        this.f82507c = c2546i0;
        this.f82508d = abstractC18014b;
        this.f82509e = c17628m.m86092c();
        this.f82510f = c17628m.m86095f();
        C15640d c15640dMo85148a = c17628m.m86091b().mo85148a();
        this.f82511g = c15640dMo85148a;
        abstractC18014b.m87812j(c15640dMo85148a);
        c15640dMo85148a.m80250a(this);
        C15640d c15640dMo85148a2 = c17628m.m86093d().mo85148a();
        this.f82512h = c15640dMo85148a2;
        abstractC18014b.m87812j(c15640dMo85148a2);
        c15640dMo85148a2.m80250a(this);
        C15652p c15652pM85158b = c17628m.m86094e().m85158b();
        this.f82513i = c15652pM85158b;
        c15652pM85158b.m80307a(abstractC18014b);
        c15652pM85158b.m80308b(this);
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        this.f82507c.invalidateSelf();
    }

    @Override // p432k7.InterfaceC15247c
    /* JADX INFO: renamed from: b */
    public void mo78894b(List<InterfaceC15247c> list, List<InterfaceC15247c> list2) {
        this.f82514j.mo78894b(list, list2);
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: c */
    public void mo78895c(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        C19226k.m92839k(c16697e, i10, list, c16697e2, this);
        for (int i11 = 0; i11 < this.f82514j.m78907k().size(); i11++) {
            InterfaceC15247c interfaceC15247c = this.f82514j.m78907k().get(i11);
            if (interfaceC15247c instanceof InterfaceC15255k) {
                C19226k.m92839k(c16697e, i10, list, c16697e2, (InterfaceC15255k) interfaceC15247c);
            }
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: d */
    public void mo78896d(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        float fFloatValue = this.f82511g.mo80257h().floatValue();
        float fFloatValue2 = this.f82512h.mo80257h().floatValue();
        float fFloatValue3 = this.f82513i.m80315i().mo80257h().floatValue() / 100.0f;
        float fFloatValue4 = this.f82513i.m80311e().mo80257h().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            this.f82505a.set(matrix);
            float f10 = i11;
            this.f82505a.preConcat(this.f82513i.m80313g(f10 + fFloatValue2));
            this.f82514j.mo78896d(canvas, this.f82505a, (int) (i10 * C19226k.m92837i(fFloatValue3, fFloatValue4, f10 / fFloatValue)), c19217b);
        }
    }

    @Override // p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        this.f82514j.mo78897g(rectF, matrix, z10);
    }

    @Override // p432k7.InterfaceC15247c
    public String getName() {
        return this.f82509e;
    }

    @Override // p432k7.InterfaceC15257m
    public Path getPath() {
        Path path = this.f82514j.getPath();
        this.f82506b.reset();
        float fFloatValue = this.f82511g.mo80257h().floatValue();
        float fFloatValue2 = this.f82512h.mo80257h().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            this.f82505a.set(this.f82513i.m80313g(i10 + fFloatValue2));
            this.f82506b.addPath(path, this.f82505a);
        }
        return this.f82506b;
    }

    @Override // p432k7.InterfaceC15254j
    /* JADX INFO: renamed from: h */
    public void mo78920h(ListIterator<InterfaceC15247c> listIterator) {
        if (this.f82514j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f82514j = new C15248d(this.f82507c, this.f82508d, "Repeater", this.f82510f, arrayList, null);
    }

    @Override // p509o7.InterfaceC16698f
    /* JADX INFO: renamed from: i */
    public <T> void mo78899i(T t10, C19679c<T> c19679c) {
        if (this.f82513i.m80309c(t10, c19679c)) {
            return;
        }
        if (t10 == InterfaceC2560p0.f12083u) {
            this.f82511g.m80264o(c19679c);
        } else if (t10 == InterfaceC2560p0.f12084v) {
            this.f82512h.m80264o(c19679c);
        }
    }
}
