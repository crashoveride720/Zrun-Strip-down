package p446l0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import p022b0.InterfaceC1368g0;
import p038c0.C2082p;
import p038c0.C2083q;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p425k0.C15150n0;
import p425k0.C15174z0;
import p425k0.InterfaceC15158r0;
import p469m0.AbstractC15844f;
import p630t1.C18595i;
import p742y.C20303h1;
import p742y.C20335q1;
import p742y.InterfaceC20356x1;

/* JADX INFO: renamed from: l0.r */
/* JADX INFO: loaded from: classes.dex */
public class C15605r {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15158r0 f83504a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1368g0 f83505b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1368g0 f83506c;

    /* JADX INFO: renamed from: d */
    public c f83507d;

    /* JADX INFO: renamed from: e */
    public b f83508e;

    /* JADX INFO: renamed from: l0.r$a */
    public class a implements InterfaceC13227c<InterfaceC20356x1> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15150n0 f83509a;

        public a(C15150n0 c15150n0) {
            this.f83509a = c15150n0;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            if (this.f83509a.m78236t() == 2 && (th2 instanceof CancellationException)) {
                C20303h1.m95784a("DualSurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            C20303h1.m95796m("DualSurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + C15174z0.m78321a(this.f83509a.m78236t()), th2);
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC20356x1 interfaceC20356x1) throws C20335q1 {
            C18595i.m90007g(interfaceC20356x1);
            C15605r.this.f83504a.mo78273c(interfaceC20356x1);
        }
    }

    /* JADX INFO: renamed from: l0.r$b */
    public static abstract class b {
        /* JADX INFO: renamed from: d */
        public static b m80116d(C15150n0 c15150n0, C15150n0 c15150n1, List<AbstractC15591d> list) {
            return new C15589b(c15150n0, c15150n1, list);
        }

        /* JADX INFO: renamed from: a */
        public abstract List<AbstractC15591d> mo80085a();

        /* JADX INFO: renamed from: b */
        public abstract C15150n0 mo80086b();

        /* JADX INFO: renamed from: c */
        public abstract C15150n0 mo80087c();
    }

    /* JADX INFO: renamed from: l0.r$c */
    public static class c extends HashMap<AbstractC15591d, C15150n0> {
    }

    public C15605r(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, InterfaceC15158r0 interfaceC15158r0) {
        this.f83505b = interfaceC1368g0;
        this.f83506c = interfaceC1368g1;
        this.f83504a = interfaceC15158r0;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m80107a(C15605r c15605r) {
        c cVar = c15605r.f83507d;
        if (cVar != null) {
            Iterator<C15150n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().m78225i();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m80109c(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, C15150n0 c15150n0, C15150n0 c15150n1, Map.Entry<AbstractC15591d, C15150n0> entry) {
        C15150n0 value = entry.getValue();
        Size sizeMo7358e = c15150n0.m78235s().mo7358e();
        Rect rectMo80993a = entry.getKey().mo80083a().mo80993a();
        if (!c15150n0.m78237u()) {
            interfaceC1368g0 = null;
        }
        InterfaceC20356x1.a aVarM95991f = InterfaceC20356x1.a.m95991f(sizeMo7358e, rectMo80993a, interfaceC1368g0, entry.getKey().mo80083a().mo80995c(), entry.getKey().mo80083a().mo80999g());
        Size sizeMo7358e2 = c15150n1.m78235s().mo7358e();
        Rect rectMo80993a2 = entry.getKey().mo80084b().mo80993a();
        if (!c15150n1.m78237u()) {
            interfaceC1368g1 = null;
        }
        C13238n.m71003j(value.m78226j(entry.getKey().mo80083a().mo80994b(), aVarM95991f, InterfaceC20356x1.a.m95991f(sizeMo7358e2, rectMo80993a2, interfaceC1368g1, entry.getKey().mo80084b().mo80995c(), entry.getKey().mo80084b().mo80999g())), new a(value), C12936a.m69827d());
    }

    /* JADX INFO: renamed from: d */
    public void m80110d() {
        this.f83504a.release();
        C2082p.m8936d(new Runnable() { // from class: l0.p
            @Override // java.lang.Runnable
            public final void run() {
                C15605r.m80107a(this.f83497a);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public final void m80111e(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, C15150n0 c15150n0, C15150n0 c15150n1, Map<AbstractC15591d, C15150n0> map) {
        for (final Map.Entry<AbstractC15591d, C15150n0> entry : map.entrySet()) {
            final InterfaceC1368g0 interfaceC1368g2 = interfaceC1368g0;
            final InterfaceC1368g0 interfaceC1368g3 = interfaceC1368g1;
            final C15150n0 c15150n2 = c15150n0;
            final C15150n0 c15150n3 = c15150n1;
            m80109c(interfaceC1368g2, interfaceC1368g3, c15150n2, c15150n3, entry);
            entry.getValue().m78221e(new Runnable() { // from class: l0.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f83498a.m80109c(interfaceC1368g2, interfaceC1368g3, c15150n2, c15150n3, entry);
                }
            });
            interfaceC1368g0 = interfaceC1368g2;
            interfaceC1368g1 = interfaceC1368g3;
            c15150n0 = c15150n2;
            c15150n1 = c15150n3;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m80112f(InterfaceC1368g0 interfaceC1368g0, C15150n0 c15150n0, Map<AbstractC15591d, C15150n0> map, boolean z10) throws C20335q1 {
        this.f83504a.mo78272b(c15150n0.m78228l(interfaceC1368g0, z10));
    }

    /* JADX INFO: renamed from: g */
    public c m80113g(b bVar) {
        C2082p.m8933a();
        this.f83508e = bVar;
        this.f83507d = new c();
        C15150n0 c15150n0Mo80086b = this.f83508e.mo80086b();
        C15150n0 c15150n0Mo80087c = this.f83508e.mo80087c();
        for (AbstractC15591d abstractC15591d : this.f83508e.mo80085a()) {
            this.f83507d.put(abstractC15591d, m80114h(c15150n0Mo80086b, abstractC15591d.mo80083a()));
        }
        m80112f(this.f83505b, c15150n0Mo80086b, this.f83507d, true);
        m80112f(this.f83506c, c15150n0Mo80087c, this.f83507d, false);
        m80111e(this.f83505b, this.f83506c, c15150n0Mo80086b, c15150n0Mo80087c, this.f83507d);
        return this.f83507d;
    }

    /* JADX INFO: renamed from: h */
    public final C15150n0 m80114h(C15150n0 c15150n0, AbstractC15844f abstractC15844f) {
        Rect rectMo80993a = abstractC15844f.mo80993a();
        int iMo80995c = abstractC15844f.mo80995c();
        boolean zMo80999g = abstractC15844f.mo80999g();
        Matrix matrix = new Matrix();
        C18595i.m90001a(C2083q.m8946j(C2083q.m8942f(rectMo80993a, iMo80995c), abstractC15844f.mo80996d()));
        Rect rectM8952p = C2083q.m8952p(abstractC15844f.mo80996d());
        return new C15150n0(abstractC15844f.mo80997e(), abstractC15844f.mo80994b(), c15150n0.m78235s().mo7360g().mo7365e(abstractC15844f.mo80996d()).mo7361a(), matrix, false, rectM8952p, c15150n0.m78233q() - iMo80995c, -1, c15150n0.m78239w() != zMo80999g);
    }
}
