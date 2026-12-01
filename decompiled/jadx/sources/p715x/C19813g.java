package p715x;

import java.util.concurrent.Executor;
import p002a1.C0064c;
import p022b0.InterfaceC1420t0;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;
import p564q.C17527a;
import p590r.C17932v;
import p742y.InterfaceC20321m;

/* JADX INFO: renamed from: x.g */
/* JADX INFO: loaded from: classes.dex */
public final class C19813g {

    /* JADX INFO: renamed from: c */
    public final C17932v f98603c;

    /* JADX INFO: renamed from: d */
    public final Executor f98604d;

    /* JADX INFO: renamed from: g */
    public C0064c.a<Void> f98607g;

    /* JADX INFO: renamed from: a */
    public boolean f98601a = false;

    /* JADX INFO: renamed from: b */
    public boolean f98602b = false;

    /* JADX INFO: renamed from: e */
    public final Object f98605e = new Object();

    /* JADX INFO: renamed from: f */
    public C17527a.a f98606f = new C17527a.a();

    public C19813g(C17932v c17932v, Executor executor) {
        this.f98603c = c17932v;
        this.f98604d = executor;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m94439a(final C19813g c19813g, final C0064c.a aVar) {
        c19813g.f98604d.execute(new Runnable() { // from class: x.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f98595a.m94455q(aVar);
            }
        });
        return "addCaptureRequestOptions";
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m94440b(final C19813g c19813g, final C0064c.a aVar) {
        c19813g.f98604d.execute(new Runnable() { // from class: x.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f98592a.m94455q(aVar);
            }
        });
        return "clearCaptureRequestOptions";
    }

    /* JADX INFO: renamed from: g */
    public InterfaceFutureC16850n<Void> m94445g(C19816j c19816j) {
        m94446h(c19816j);
        return C13238n.m71012s(C0064c.m261a(new C0064c.c() { // from class: x.d
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C19813g.m94439a(this.f98597a, aVar);
            }
        }));
    }

    /* JADX INFO: renamed from: h */
    public final void m94446h(C19816j c19816j) {
        synchronized (this.f98605e) {
            this.f98606f.m85555d(c19816j);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m94447i(C17527a.a aVar) {
        synchronized (this.f98605e) {
            aVar.m85556e(this.f98606f.mo3049a(), InterfaceC1420t0.c.ALWAYS_OVERRIDE);
        }
    }

    /* JADX INFO: renamed from: j */
    public InterfaceFutureC16850n<Void> m94448j() {
        m94449k();
        return C13238n.m71012s(C0064c.m261a(new C0064c.c() { // from class: x.f
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C19813g.m94440b(this.f98600a, aVar);
            }
        }));
    }

    /* JADX INFO: renamed from: k */
    public final void m94449k() {
        synchronized (this.f98605e) {
            this.f98606f = new C17527a.a();
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m94450l() {
        C0064c.a<Void> aVar = this.f98607g;
        if (aVar != null) {
            aVar.m264c(null);
            this.f98607g = null;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m94451m(Exception exc) {
        C0064c.a<Void> aVar = this.f98607g;
        if (aVar != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            aVar.m267f(exc);
            this.f98607g = null;
        }
    }

    /* JADX INFO: renamed from: n */
    public C17527a m94452n() {
        C17527a c17527aM85554c;
        synchronized (this.f98605e) {
            c17527aM85554c = this.f98606f.m85554c();
        }
        return c17527aM85554c;
    }

    /* JADX INFO: renamed from: o */
    public void m94453o(final boolean z10) {
        this.f98604d.execute(new Runnable() { // from class: x.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f98598a.m94454p(z10);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public final void m94454p(boolean z10) {
        if (this.f98601a == z10) {
            return;
        }
        this.f98601a = z10;
        if (!z10) {
            m94451m(new InterfaceC20321m.a("The camera control has became inactive."));
        } else if (this.f98602b) {
            m94456r();
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m94455q(C0064c.a<Void> aVar) {
        this.f98602b = true;
        m94451m(new InterfaceC20321m.a("Camera2CameraControl was updated with new options."));
        this.f98607g = aVar;
        if (this.f98601a) {
            m94456r();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m94456r() {
        this.f98603c.m87525Z().mo245e(new Runnable() { // from class: x.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f98594a.m94450l();
            }
        }, this.f98604d);
        this.f98602b = false;
    }
}
