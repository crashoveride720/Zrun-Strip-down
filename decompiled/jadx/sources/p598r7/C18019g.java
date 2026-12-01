package p598r7;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.C2546i0;
import com.airbnb.lottie.C2547j;
import com.airbnb.lottie.InterfaceC2560p0;
import java.util.Collections;
import java.util.List;
import p432k7.C15248d;
import p432k7.InterfaceC15247c;
import p453l7.C15639c;
import p509o7.C16697e;
import p572q7.C17616a;
import p572q7.C17632q;
import p676v7.C19217b;
import p697w7.C19679c;

/* JADX INFO: renamed from: r7.g */
/* JADX INFO: loaded from: classes.dex */
public class C18019g extends AbstractC18014b {

    /* JADX INFO: renamed from: E */
    public final C15248d f92538E;

    /* JADX INFO: renamed from: F */
    public final C18015c f92539F;

    /* JADX INFO: renamed from: G */
    public C15639c f92540G;

    public C18019g(C2546i0 c2546i0, C18017e c18017e, C18015c c18015c, C2547j c2547j) {
        super(c2546i0, c18017e);
        this.f92539F = c18015c;
        C15248d c15248d = new C15248d(c2546i0, this, new C17632q("__container", c18017e.m87845o(), false), c2547j);
        this.f92538E = c15248d;
        List<InterfaceC15247c> list = Collections.EMPTY_LIST;
        c15248d.mo78894b(list, list);
        if (m87827z() != null) {
            this.f92540G = new C15639c(this, this, m87827z());
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: I */
    public void mo87805I(C16697e c16697e, int i10, List<C16697e> list, C16697e c16697e2) {
        this.f92538E.mo78895c(c16697e, i10, list, c16697e2);
    }

    @Override // p598r7.AbstractC18014b, p432k7.InterfaceC15249e
    /* JADX INFO: renamed from: g */
    public void mo78897g(RectF rectF, Matrix matrix, boolean z10) {
        super.mo78897g(rectF, matrix, z10);
        this.f92538E.mo78897g(rectF, this.f92463o, z10);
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
        if (t10 == InterfaceC2560p0.f12067e && (c15639c5 = this.f92540G) != null) {
            c15639c5.m80276c(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12053G && (c15639c4 = this.f92540G) != null) {
            c15639c4.m80279f(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12054H && (c15639c3 = this.f92540G) != null) {
            c15639c3.m80277d(c19679c);
            return;
        }
        if (t10 == InterfaceC2560p0.f12055I && (c15639c2 = this.f92540G) != null) {
            c15639c2.m80278e(c19679c);
        } else {
            if (t10 != InterfaceC2560p0.f12056J || (c15639c = this.f92540G) == null) {
                return;
            }
            c15639c.m80280g(c19679c);
        }
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: u */
    public void mo87823u(Canvas canvas, Matrix matrix, int i10, C19217b c19217b) {
        C15639c c15639c = this.f92540G;
        if (c15639c != null) {
            c19217b = c15639c.m80275b(matrix, i10);
        }
        this.f92538E.mo78896d(canvas, matrix, i10, c19217b);
    }

    @Override // p598r7.AbstractC18014b
    /* JADX INFO: renamed from: x */
    public C17616a mo87825x() {
        C17616a c17616aMo87825x = super.mo87825x();
        return c17616aMo87825x != null ? c17616aMo87825x : this.f92539F.mo87825x();
    }
}
