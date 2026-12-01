package p425k0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import p002a1.C0064c;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1440y0;
import p022b0.InterfaceC1368g0;
import p038c0.C2082p;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13225a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.C20308i2;
import p742y.InterfaceC20356x1;

/* JADX INFO: renamed from: k0.n0 */
/* JADX INFO: loaded from: classes.dex */
public class C15150n0 {

    /* JADX INFO: renamed from: a */
    public final int f81844a;

    /* JADX INFO: renamed from: b */
    public final Matrix f81845b;

    /* JADX INFO: renamed from: c */
    public final boolean f81846c;

    /* JADX INFO: renamed from: d */
    public final Rect f81847d;

    /* JADX INFO: renamed from: e */
    public final boolean f81848e;

    /* JADX INFO: renamed from: f */
    public final int f81849f;

    /* JADX INFO: renamed from: g */
    public final AbstractC1418s2 f81850g;

    /* JADX INFO: renamed from: h */
    public int f81851h;

    /* JADX INFO: renamed from: i */
    public int f81852i;

    /* JADX INFO: renamed from: k */
    public C20308i2 f81854k;

    /* JADX INFO: renamed from: l */
    public a f81855l;

    /* JADX INFO: renamed from: j */
    public boolean f81853j = false;

    /* JADX INFO: renamed from: m */
    public final Set<Runnable> f81856m = new HashSet();

    /* JADX INFO: renamed from: n */
    public boolean f81857n = false;

    /* JADX INFO: renamed from: o */
    public final List<InterfaceC18587a<C20308i2.h>> f81858o = new ArrayList();

    /* JADX INFO: renamed from: k0.n0$a */
    public static class a extends AbstractC1440y0 {

        /* JADX INFO: renamed from: o */
        public final InterfaceFutureC16850n<Surface> f81859o;

        /* JADX INFO: renamed from: p */
        public C0064c.a<Surface> f81860p;

        /* JADX INFO: renamed from: q */
        public AbstractC1440y0 f81861q;

        /* JADX INFO: renamed from: r */
        public C15156q0 f81862r;

        public a(Size size, int i10) {
            super(size, i10);
            this.f81859o = C0064c.m261a(new C0064c.c() { // from class: k0.l0
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C15150n0.a.m78244r(this.f81840a, aVar);
                }
            });
        }

        /* JADX INFO: renamed from: q */
        public static /* synthetic */ void m78243q(a aVar) {
            C15156q0 c15156q0 = aVar.f81862r;
            if (c15156q0 != null) {
                c15156q0.m78256k();
            }
            if (aVar.f81861q == null) {
                aVar.f81860p.m265d();
            }
        }

        /* JADX INFO: renamed from: r */
        public static /* synthetic */ Object m78244r(a aVar, C0064c.a aVar2) {
            aVar.f81860p = aVar2;
            return "SettableFuture hashCode: " + aVar.hashCode();
        }

        @Override // p022b0.AbstractC1440y0
        /* JADX INFO: renamed from: d */
        public void mo7631d() {
            super.mo7631d();
            C2082p.m8936d(new Runnable() { // from class: k0.k0
                @Override // java.lang.Runnable
                public final void run() {
                    C15150n0.a.m78243q(this.f81837a);
                }
            });
        }

        @Override // p022b0.AbstractC1440y0
        /* JADX INFO: renamed from: o */
        public InterfaceFutureC16850n<Surface> mo7406o() {
            return this.f81859o;
        }

        /* JADX INFO: renamed from: s */
        public boolean m78245s() {
            C2082p.m8933a();
            return this.f81861q == null && !m7640m();
        }

        /* JADX INFO: renamed from: t */
        public void m78246t(C15156q0 c15156q0) {
            C18595i.m90010j(this.f81862r == null, "Consumer can only be linked once.");
            this.f81862r = c15156q0;
        }

        /* JADX INFO: renamed from: u */
        public boolean m78247u(final AbstractC1440y0 abstractC1440y0, Runnable runnable) throws AbstractC1440y0.a {
            C2082p.m8933a();
            C18595i.m90007g(abstractC1440y0);
            AbstractC1440y0 abstractC1440y1 = this.f81861q;
            if (abstractC1440y1 == abstractC1440y0) {
                return false;
            }
            C18595i.m90010j(abstractC1440y1 == null, "A different provider has been set. To change the provider, call SurfaceEdge#invalidate before calling SurfaceEdge#setProvider");
            C18595i.m90002b(m7635h().equals(abstractC1440y0.m7635h()), String.format("The provider's size(%s) must match the parent(%s)", m7635h(), abstractC1440y0.m7635h()));
            C18595i.m90002b(m7636i() == abstractC1440y0.m7636i(), String.format("The provider's format(%s) must match the parent(%s)", Integer.valueOf(m7636i()), Integer.valueOf(abstractC1440y0.m7636i())));
            C18595i.m90010j(!m7640m(), "The parent is closed. Call SurfaceEdge#invalidate() before setting a new provider.");
            this.f81861q = abstractC1440y0;
            C13238n.m71013t(abstractC1440y0.m7637j(), this.f81860p);
            abstractC1440y0.m7639l();
            m7638k().mo245e(new Runnable() { // from class: k0.m0
                @Override // java.lang.Runnable
                public final void run() {
                    abstractC1440y0.m7632e();
                }
            }, C12936a.m69824a());
            abstractC1440y0.m7633f().mo245e(runnable, C12936a.m69827d());
            return true;
        }
    }

    public C15150n0(int i10, int i11, AbstractC1418s2 abstractC1418s2, Matrix matrix, boolean z10, Rect rect, int i12, int i13, boolean z11) {
        this.f81849f = i10;
        this.f81844a = i11;
        this.f81850g = abstractC1418s2;
        this.f81845b = matrix;
        this.f81846c = z10;
        this.f81847d = rect;
        this.f81852i = i12;
        this.f81851h = i13;
        this.f81848e = z11;
        this.f81855l = new a(abstractC1418s2.mo7358e(), i11);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m78217a(final C15150n0 c15150n0) {
        c15150n0.getClass();
        C12936a.m69827d().execute(new Runnable() { // from class: k0.i0
            @Override // java.lang.Runnable
            public final void run() {
                C15150n0.m78218b(this.f81832a);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m78218b(C15150n0 c15150n0) {
        if (c15150n0.f81857n) {
            return;
        }
        c15150n0.m78238v();
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m78219c(C15150n0 c15150n0, int i10, int i11) {
        boolean z10;
        boolean z11 = true;
        if (c15150n0.f81852i != i10) {
            c15150n0.f81852i = i10;
            z10 = true;
        } else {
            z10 = false;
        }
        if (c15150n0.f81851h != i11) {
            c15150n0.f81851h = i11;
        } else {
            z11 = z10;
        }
        if (z11) {
            c15150n0.m78240x();
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ InterfaceFutureC16850n m78220d(C15150n0 c15150n0, final a aVar, int i10, InterfaceC20356x1.a aVar2, InterfaceC20356x1.a aVar3, Surface surface) {
        c15150n0.getClass();
        C18595i.m90007g(surface);
        try {
            aVar.m7639l();
            C15156q0 c15156q0 = new C15156q0(surface, c15150n0.m78236t(), i10, c15150n0.f81850g.mo7358e(), aVar2, aVar3, c15150n0.f81845b);
            c15156q0.m78255j().mo245e(new Runnable() { // from class: k0.j0
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.m7632e();
                }
            }, C12936a.m69824a());
            aVar.m78246t(c15156q0);
            return C13238n.m71009p(c15156q0);
        } catch (AbstractC1440y0.a e10) {
            return C13238n.m71007n(e10);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m78221e(Runnable runnable) {
        C2082p.m8933a();
        m78224h();
        this.f81856m.add(runnable);
    }

    /* JADX INFO: renamed from: f */
    public void m78222f(InterfaceC18587a<C20308i2.h> interfaceC18587a) {
        C18595i.m90007g(interfaceC18587a);
        this.f81858o.add(interfaceC18587a);
    }

    /* JADX INFO: renamed from: g */
    public final void m78223g() {
        C18595i.m90010j(!this.f81853j, "Consumer can only be linked once.");
        this.f81853j = true;
    }

    /* JADX INFO: renamed from: h */
    public final void m78224h() {
        C18595i.m90010j(!this.f81857n, "Edge is already closed.");
    }

    /* JADX INFO: renamed from: i */
    public final void m78225i() {
        C2082p.m8933a();
        this.f81855l.mo7631d();
        this.f81857n = true;
    }

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC16850n<InterfaceC20356x1> m78226j(final int i10, final InterfaceC20356x1.a aVar, final InterfaceC20356x1.a aVar2) {
        C2082p.m8933a();
        m78224h();
        m78223g();
        final a aVar3 = this.f81855l;
        return C13238n.m71018y(aVar3.m7637j(), new InterfaceC13225a() { // from class: k0.h0
            @Override // p293e0.InterfaceC13225a
            public final InterfaceFutureC16850n apply(Object obj) {
                return C15150n0.m78220d(this.f81826a, aVar3, i10, aVar, aVar2, (Surface) obj);
            }
        }, C12936a.m69827d());
    }

    /* JADX INFO: renamed from: k */
    public C20308i2 m78227k(InterfaceC1368g0 interfaceC1368g0) {
        return m78228l(interfaceC1368g0, true);
    }

    /* JADX INFO: renamed from: l */
    public C20308i2 m78228l(InterfaceC1368g0 interfaceC1368g0, boolean z10) {
        C2082p.m8933a();
        m78224h();
        C20308i2 c20308i2 = new C20308i2(this.f81850g.mo7358e(), interfaceC1368g0, z10, this.f81850g.mo7355b(), this.f81850g.mo7356c(), new Runnable() { // from class: k0.d0
            @Override // java.lang.Runnable
            public final void run() {
                C15150n0.m78217a(this.f81812a);
            }
        });
        try {
            final AbstractC1440y0 abstractC1440y0M95811m = c20308i2.m95811m();
            a aVar = this.f81855l;
            Objects.requireNonNull(aVar);
            if (aVar.m78247u(abstractC1440y0M95811m, new RunnableC15132e0(aVar))) {
                InterfaceFutureC16850n<Void> interfaceFutureC16850nM7638k = aVar.m7638k();
                Objects.requireNonNull(abstractC1440y0M95811m);
                interfaceFutureC16850nM7638k.mo245e(new Runnable() { // from class: k0.f0
                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC1440y0M95811m.mo7631d();
                    }
                }, C12936a.m69824a());
            }
            this.f81854k = c20308i2;
            m78240x();
            return c20308i2;
        } catch (AbstractC1440y0.a e10) {
            throw new AssertionError("Surface is somehow already closed", e10);
        } catch (RuntimeException e11) {
            c20308i2.m95820v();
            throw e11;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m78229m() {
        C2082p.m8933a();
        m78224h();
        this.f81855l.mo7631d();
    }

    /* JADX INFO: renamed from: n */
    public Rect m78230n() {
        return this.f81847d;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC1440y0 m78231o() {
        C2082p.m8933a();
        m78224h();
        m78223g();
        return this.f81855l;
    }

    /* JADX INFO: renamed from: p */
    public int m78232p() {
        return this.f81844a;
    }

    /* JADX INFO: renamed from: q */
    public int m78233q() {
        return this.f81852i;
    }

    /* JADX INFO: renamed from: r */
    public Matrix m78234r() {
        return this.f81845b;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC1418s2 m78235s() {
        return this.f81850g;
    }

    /* JADX INFO: renamed from: t */
    public int m78236t() {
        return this.f81849f;
    }

    /* JADX INFO: renamed from: u */
    public boolean m78237u() {
        return this.f81846c;
    }

    /* JADX INFO: renamed from: v */
    public void m78238v() {
        C2082p.m8933a();
        m78224h();
        if (this.f81855l.m78245s()) {
            return;
        }
        this.f81853j = false;
        this.f81855l.mo7631d();
        this.f81855l = new a(this.f81850g.mo7358e(), this.f81844a);
        Iterator<Runnable> it = this.f81856m.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m78239w() {
        return this.f81848e;
    }

    /* JADX INFO: renamed from: x */
    public final void m78240x() {
        C2082p.m8933a();
        C20308i2.h hVarM95828g = C20308i2.h.m95828g(this.f81847d, this.f81852i, this.f81851h, m78237u(), this.f81845b, this.f81848e);
        C20308i2 c20308i2 = this.f81854k;
        if (c20308i2 != null) {
            c20308i2.m95819u(hVarM95828g);
        }
        Iterator<InterfaceC18587a<C20308i2.h>> it = this.f81858o.iterator();
        while (it.hasNext()) {
            it.next().accept(hVarM95828g);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m78241y(AbstractC1440y0 abstractC1440y0) throws AbstractC1440y0.a {
        C2082p.m8933a();
        m78224h();
        a aVar = this.f81855l;
        Objects.requireNonNull(aVar);
        aVar.m78247u(abstractC1440y0, new RunnableC15132e0(aVar));
    }

    /* JADX INFO: renamed from: z */
    public void m78242z(final int i10, final int i11) {
        C2082p.m8936d(new Runnable() { // from class: k0.g0
            @Override // java.lang.Runnable
            public final void run() {
                C15150n0.m78219c(this.f81821a, i10, i11);
            }
        });
    }
}
