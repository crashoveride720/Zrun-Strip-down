package p425k0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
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
import p469m0.AbstractC15844f;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.C20303h1;
import p742y.C20308i2;
import p742y.C20335q1;
import p742y.InterfaceC20356x1;

/* JADX INFO: renamed from: k0.v0 */
/* JADX INFO: loaded from: classes.dex */
public class C15166v0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15158r0 f81916a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1368g0 f81917b;

    /* JADX INFO: renamed from: c */
    public c f81918c;

    /* JADX INFO: renamed from: d */
    public b f81919d;

    /* JADX INFO: renamed from: k0.v0$a */
    public class a implements InterfaceC13227c<InterfaceC20356x1> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15150n0 f81920a;

        public a(C15150n0 c15150n0) {
            this.f81920a = c15150n0;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            if (this.f81920a.m78236t() == 2 && (th2 instanceof CancellationException)) {
                C20303h1.m95784a("SurfaceProcessorNode", "Downstream VideoCapture failed to provide Surface.");
                return;
            }
            C20303h1.m95796m("SurfaceProcessorNode", "Downstream node failed to provide Surface. Target: " + C15174z0.m78321a(this.f81920a.m78236t()), th2);
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(InterfaceC20356x1 interfaceC20356x1) throws C20335q1 {
            C18595i.m90007g(interfaceC20356x1);
            C15166v0.this.f81916a.mo78273c(interfaceC20356x1);
        }
    }

    /* JADX INFO: renamed from: k0.v0$b */
    public static abstract class b {
        /* JADX INFO: renamed from: c */
        public static b m78296c(C15150n0 c15150n0, List<AbstractC15844f> list) {
            return new C15127c(c15150n0, list);
        }

        /* JADX INFO: renamed from: a */
        public abstract List<AbstractC15844f> mo78214a();

        /* JADX INFO: renamed from: b */
        public abstract C15150n0 mo78215b();
    }

    /* JADX INFO: renamed from: k0.v0$c */
    public static class c extends HashMap<AbstractC15844f, C15150n0> {
    }

    public C15166v0(InterfaceC1368g0 interfaceC1368g0, InterfaceC15158r0 interfaceC15158r0) {
        this.f81917b = interfaceC1368g0;
        this.f81916a = interfaceC15158r0;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m78285b(Map map, C20308i2.h hVar) {
        for (Map.Entry entry : map.entrySet()) {
            int iMo95830b = hVar.mo95830b() - ((AbstractC15844f) entry.getKey()).mo80995c();
            if (((AbstractC15844f) entry.getKey()).mo80999g()) {
                iMo95830b = -iMo95830b;
            }
            ((C15150n0) entry.getValue()).m78242z(C2083q.m8957u(iMo95830b), -1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m78286c(C15166v0 c15166v0) {
        c cVar = c15166v0.f81918c;
        if (cVar != null) {
            Iterator<C15150n0> it = cVar.values().iterator();
            while (it.hasNext()) {
                it.next().m78225i();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m78287d(C15150n0 c15150n0, Map.Entry<AbstractC15844f, C15150n0> entry) {
        C15150n0 value = entry.getValue();
        C13238n.m71003j(value.m78226j(entry.getKey().mo80994b(), InterfaceC20356x1.a.m95991f(c15150n0.m78235s().mo7358e(), entry.getKey().mo80993a(), c15150n0.m78237u() ? this.f81917b : null, entry.getKey().mo80995c(), entry.getKey().mo80999g()), null), new a(value), C12936a.m69827d());
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC15158r0 m78288e() {
        return this.f81916a;
    }

    /* JADX INFO: renamed from: f */
    public void m78289f() {
        this.f81916a.release();
        C2082p.m8936d(new Runnable() { // from class: k0.u0
            @Override // java.lang.Runnable
            public final void run() {
                C15166v0.m78286c(this.f81913a);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m78290g(final C15150n0 c15150n0, Map<AbstractC15844f, C15150n0> map) {
        for (final Map.Entry<AbstractC15844f, C15150n0> entry : map.entrySet()) {
            m78287d(c15150n0, entry);
            entry.getValue().m78221e(new Runnable() { // from class: k0.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f81896a.m78287d(c15150n0, entry);
                }
            });
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m78291h(C15150n0 c15150n0) throws C20335q1 {
        this.f81916a.mo78272b(c15150n0.m78227k(this.f81917b));
    }

    /* JADX INFO: renamed from: i */
    public void m78292i(C15150n0 c15150n0, final Map<AbstractC15844f, C15150n0> map) {
        c15150n0.m78222f(new InterfaceC18587a() { // from class: k0.t0
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C15166v0.m78285b(map, (C20308i2.h) obj);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public c m78293j(b bVar) {
        C2082p.m8933a();
        this.f81919d = bVar;
        this.f81918c = new c();
        C15150n0 c15150n0Mo78215b = bVar.mo78215b();
        for (AbstractC15844f abstractC15844f : bVar.mo78214a()) {
            this.f81918c.put(abstractC15844f, m78294k(c15150n0Mo78215b, abstractC15844f));
        }
        m78291h(c15150n0Mo78215b);
        m78290g(c15150n0Mo78215b, this.f81918c);
        m78292i(c15150n0Mo78215b, this.f81918c);
        return this.f81918c;
    }

    /* JADX INFO: renamed from: k */
    public final C15150n0 m78294k(C15150n0 c15150n0, AbstractC15844f abstractC15844f) {
        Rect rectM8952p;
        Rect rectMo80993a = abstractC15844f.mo80993a();
        int iMo80995c = abstractC15844f.mo80995c();
        boolean zMo80999g = abstractC15844f.mo80999g();
        Matrix matrix = new Matrix(c15150n0.m78234r());
        Matrix matrixM8941e = C2083q.m8941e(new RectF(rectMo80993a), C2083q.m8954r(abstractC15844f.mo80996d()), iMo80995c, zMo80999g);
        matrix.postConcat(matrixM8941e);
        C18595i.m90001a(C2083q.m8946j(C2083q.m8942f(rectMo80993a, iMo80995c), abstractC15844f.mo80996d()));
        if (abstractC15844f.mo81000k()) {
            C18595i.m90002b(abstractC15844f.mo80993a().contains(c15150n0.m78230n()), String.format("Output crop rect %s must contain input crop rect %s", abstractC15844f.mo80993a(), c15150n0.m78230n()));
            rectM8952p = new Rect();
            RectF rectF = new RectF(c15150n0.m78230n());
            matrixM8941e.mapRect(rectF);
            rectF.round(rectM8952p);
        } else {
            rectM8952p = C2083q.m8952p(abstractC15844f.mo80996d());
        }
        Rect rect = rectM8952p;
        return new C15150n0(abstractC15844f.mo80997e(), abstractC15844f.mo80994b(), c15150n0.m78235s().mo7360g().mo7365e(abstractC15844f.mo80996d()).mo7361a(), matrix, false, rect, c15150n0.m78233q() - iMo80995c, -1, c15150n0.m78239w() != zMo80999g);
    }
}
