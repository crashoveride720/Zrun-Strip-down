package p453l7;

import android.graphics.Color;
import android.graphics.Matrix;
import p598r7.AbstractC18014b;
import p636t7.C18717j;
import p676v7.C19217b;
import p697w7.C19678b;
import p697w7.C19679c;

/* JADX INFO: renamed from: l7.c */
/* JADX INFO: loaded from: classes.dex */
public class C15639c implements AbstractC15637a.b {

    /* JADX INFO: renamed from: a */
    public final AbstractC18014b f83659a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15637a.b f83660b;

    /* JADX INFO: renamed from: c */
    public final AbstractC15637a<Integer, Integer> f83661c;

    /* JADX INFO: renamed from: d */
    public final C15640d f83662d;

    /* JADX INFO: renamed from: e */
    public final C15640d f83663e;

    /* JADX INFO: renamed from: f */
    public final C15640d f83664f;

    /* JADX INFO: renamed from: g */
    public final C15640d f83665g;

    /* JADX INFO: renamed from: h */
    public Matrix f83666h;

    /* JADX INFO: renamed from: l7.c$a */
    public class a extends C19679c<Float> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C19679c f83667d;

        public a(C19679c c19679c) {
            this.f83667d = c19679c;
        }

        @Override // p697w7.C19679c
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo80281a(C19678b<Float> c19678b) {
            Float f10 = (Float) this.f83667d.mo80281a(c19678b);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public C15639c(AbstractC15637a.b bVar, AbstractC18014b abstractC18014b, C18717j c18717j) {
        this.f83660b = bVar;
        this.f83659a = abstractC18014b;
        AbstractC15637a<Integer, Integer> abstractC15637aMo85148a = c18717j.m90821a().mo85148a();
        this.f83661c = abstractC15637aMo85148a;
        abstractC15637aMo85148a.m80250a(this);
        abstractC18014b.m87812j(abstractC15637aMo85148a);
        C15640d c15640dMo85148a = c18717j.m90824d().mo85148a();
        this.f83662d = c15640dMo85148a;
        c15640dMo85148a.m80250a(this);
        abstractC18014b.m87812j(c15640dMo85148a);
        C15640d c15640dMo85148a2 = c18717j.m90822b().mo85148a();
        this.f83663e = c15640dMo85148a2;
        c15640dMo85148a2.m80250a(this);
        abstractC18014b.m87812j(c15640dMo85148a2);
        C15640d c15640dMo85148a3 = c18717j.m90823c().mo85148a();
        this.f83664f = c15640dMo85148a3;
        c15640dMo85148a3.m80250a(this);
        abstractC18014b.m87812j(c15640dMo85148a3);
        C15640d c15640dMo85148a4 = c18717j.m90825e().mo85148a();
        this.f83665g = c15640dMo85148a4;
        c15640dMo85148a4.m80250a(this);
        abstractC18014b.m87812j(c15640dMo85148a4);
    }

    @Override // p453l7.AbstractC15637a.b
    /* JADX INFO: renamed from: a */
    public void mo78893a() {
        this.f83660b.mo78893a();
    }

    /* JADX INFO: renamed from: b */
    public C19217b m80275b(Matrix matrix, int i10) {
        float fM80283r = this.f83663e.m80283r() * 0.017453292f;
        float fFloatValue = this.f83664f.mo80257h().floatValue();
        double d10 = fM80283r;
        float fSin = ((float) Math.sin(d10)) * fFloatValue;
        float fCos = ((float) Math.cos(d10 + 3.141592653589793d)) * fFloatValue;
        float fFloatValue2 = this.f83665g.mo80257h().floatValue();
        int iIntValue = this.f83661c.mo80257h().intValue();
        C19217b c19217b = new C19217b(fFloatValue2 * 0.33f, fSin, fCos, Color.argb(Math.round((this.f83662d.mo80257h().floatValue() * i10) / 255.0f), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        c19217b.m92791k(matrix);
        if (this.f83666h == null) {
            this.f83666h = new Matrix();
        }
        this.f83659a.f92472x.m80312f().invert(this.f83666h);
        c19217b.m92791k(this.f83666h);
        return c19217b;
    }

    /* JADX INFO: renamed from: c */
    public void m80276c(C19679c<Integer> c19679c) {
        this.f83661c.m80264o(c19679c);
    }

    /* JADX INFO: renamed from: d */
    public void m80277d(C19679c<Float> c19679c) {
        this.f83663e.m80264o(c19679c);
    }

    /* JADX INFO: renamed from: e */
    public void m80278e(C19679c<Float> c19679c) {
        this.f83664f.m80264o(c19679c);
    }

    /* JADX INFO: renamed from: f */
    public void m80279f(C19679c<Float> c19679c) {
        C15640d c15640d = this.f83662d;
        if (c19679c == null) {
            c15640d.m80264o(null);
        } else {
            c15640d.m80264o(new a(c19679c));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m80280g(C19679c<Float> c19679c) {
        this.f83665g.m80264o(c19679c);
    }
}
