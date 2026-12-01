package p742y;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import p002a1.C0064c;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1440y0;
import p022b0.InterfaceC1368g0;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;

/* JADX INFO: renamed from: y.i2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20308i2 {

    /* JADX INFO: renamed from: p */
    public static final Range<Integer> f100151p = AbstractC1418s2.f6537a;

    /* JADX INFO: renamed from: a */
    public final Object f100152a = new Object();

    /* JADX INFO: renamed from: b */
    public final Size f100153b;

    /* JADX INFO: renamed from: c */
    public final C20286d0 f100154c;

    /* JADX INFO: renamed from: d */
    public final Range<Integer> f100155d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1368g0 f100156e;

    /* JADX INFO: renamed from: f */
    public final boolean f100157f;

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC16850n<Surface> f100158g;

    /* JADX INFO: renamed from: h */
    public final C0064c.a<Surface> f100159h;

    /* JADX INFO: renamed from: i */
    public final InterfaceFutureC16850n<Void> f100160i;

    /* JADX INFO: renamed from: j */
    public final C0064c.a<Void> f100161j;

    /* JADX INFO: renamed from: k */
    public final C0064c.a<Void> f100162k;

    /* JADX INFO: renamed from: l */
    public final AbstractC1440y0 f100163l;

    /* JADX INFO: renamed from: m */
    public h f100164m;

    /* JADX INFO: renamed from: n */
    public i f100165n;

    /* JADX INFO: renamed from: o */
    public Executor f100166o;

    /* JADX INFO: renamed from: y.i2$a */
    public class a implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0064c.a f100167a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceFutureC16850n f100168b;

        public a(C0064c.a aVar, InterfaceFutureC16850n interfaceFutureC16850n) {
            this.f100167a = aVar;
            this.f100168b = interfaceFutureC16850n;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            if (th2 instanceof f) {
                C18595i.m90009i(this.f100168b.cancel(false));
            } else {
                C18595i.m90009i(this.f100167a.m264c(null));
            }
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C18595i.m90009i(this.f100167a.m264c(null));
        }
    }

    /* JADX INFO: renamed from: y.i2$b */
    public class b extends AbstractC1440y0 {
        public b(Size size, int i10) {
            super(size, i10);
        }

        @Override // p022b0.AbstractC1440y0
        /* JADX INFO: renamed from: o */
        public InterfaceFutureC16850n<Surface> mo7406o() {
            return C20308i2.this.f100158g;
        }
    }

    /* JADX INFO: renamed from: y.i2$c */
    public class c implements InterfaceC13227c<Surface> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceFutureC16850n f100171a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C0064c.a f100172b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f100173c;

        public c(InterfaceFutureC16850n interfaceFutureC16850n, C0064c.a aVar, String str) {
            this.f100171a = interfaceFutureC16850n;
            this.f100172b = aVar;
            this.f100173c = str;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            boolean z10 = th2 instanceof CancellationException;
            C0064c.a aVar = this.f100172b;
            if (!z10) {
                aVar.m264c(null);
                return;
            }
            C18595i.m90009i(aVar.m267f(new f(this.f100173c + " cancelled.", th2)));
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Surface surface) {
            C13238n.m71013t(this.f100171a, this.f100172b);
        }
    }

    /* JADX INFO: renamed from: y.i2$d */
    public class d implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC18587a f100175a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Surface f100176b;

        public d(InterfaceC18587a interfaceC18587a, Surface surface) {
            this.f100175a = interfaceC18587a;
            this.f100176b = surface;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            C18595i.m90010j(th2 instanceof f, "Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th2);
            this.f100175a.accept(g.m95825c(1, this.f100176b));
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f100175a.accept(g.m95825c(0, this.f100176b));
        }
    }

    /* JADX INFO: renamed from: y.i2$e */
    public class e implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Runnable f100178a;

        public e(Runnable runnable) {
            this.f100178a = runnable;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            this.f100178a.run();
        }
    }

    /* JADX INFO: renamed from: y.i2$f */
    public static final class f extends RuntimeException {
        public f(String str, Throwable th2) {
            super(str, th2);
        }
    }

    /* JADX INFO: renamed from: y.i2$g */
    public static abstract class g {
        /* JADX INFO: renamed from: c */
        public static g m95825c(int i10, Surface surface) {
            return new C20309j(i10, surface);
        }

        /* JADX INFO: renamed from: a */
        public abstract int mo95826a();

        /* JADX INFO: renamed from: b */
        public abstract Surface mo95827b();
    }

    /* JADX INFO: renamed from: y.i2$h */
    public static abstract class h {
        /* JADX INFO: renamed from: g */
        public static h m95828g(Rect rect, int i10, int i11, boolean z10, Matrix matrix, boolean z11) {
            return new C20313k(rect, i10, i11, z10, matrix, z11);
        }

        /* JADX INFO: renamed from: a */
        public abstract Rect mo95829a();

        /* JADX INFO: renamed from: b */
        public abstract int mo95830b();

        /* JADX INFO: renamed from: c */
        public abstract Matrix mo95831c();

        /* JADX INFO: renamed from: d */
        public abstract int mo95832d();

        /* JADX INFO: renamed from: e */
        public abstract boolean mo95833e();

        /* JADX INFO: renamed from: f */
        public abstract boolean mo95834f();
    }

    /* JADX INFO: renamed from: y.i2$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo78248a(h hVar);
    }

    public C20308i2(Size size, InterfaceC1368g0 interfaceC1368g0, boolean z10, C20286d0 c20286d0, Range<Integer> range, Runnable runnable) {
        this.f100153b = size;
        this.f100156e = interfaceC1368g0;
        this.f100157f = z10;
        this.f100154c = c20286d0;
        this.f100155d = range;
        final String str = "SurfaceRequest[size: " + size + ", id: " + hashCode() + "]";
        final AtomicReference atomicReference = new AtomicReference(null);
        InterfaceFutureC16850n interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: y.a2
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C20308i2.m95800b(atomicReference, str, aVar);
            }
        });
        C0064c.a<Void> aVar = (C0064c.a) C18595i.m90007g((C0064c.a) atomicReference.get());
        this.f100162k = aVar;
        final AtomicReference atomicReference2 = new AtomicReference(null);
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM261a2 = C0064c.m261a(new C0064c.c() { // from class: y.b2
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar2) {
                return C20308i2.m95806h(atomicReference2, str, aVar2);
            }
        });
        this.f100160i = interfaceFutureC16850nM261a2;
        C13238n.m71003j(interfaceFutureC16850nM261a2, new a(aVar, interfaceFutureC16850nM261a), C12936a.m69824a());
        C0064c.a aVar2 = (C0064c.a) C18595i.m90007g((C0064c.a) atomicReference2.get());
        final AtomicReference atomicReference3 = new AtomicReference(null);
        InterfaceFutureC16850n<Surface> interfaceFutureC16850nM261a3 = C0064c.m261a(new C0064c.c() { // from class: y.c2
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar3) {
                return C20308i2.m95801c(atomicReference3, str, aVar3);
            }
        });
        this.f100158g = interfaceFutureC16850nM261a3;
        this.f100159h = (C0064c.a) C18595i.m90007g((C0064c.a) atomicReference3.get());
        b bVar = new b(size, 34);
        this.f100163l = bVar;
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM7638k = bVar.m7638k();
        C13238n.m71003j(interfaceFutureC16850nM261a3, new c(interfaceFutureC16850nM7638k, aVar2, str), C12936a.m69824a());
        interfaceFutureC16850nM7638k.mo245e(new Runnable() { // from class: y.d2
            @Override // java.lang.Runnable
            public final void run() {
                this.f100112a.f100158g.cancel(true);
            }
        }, C12936a.m69824a());
        this.f100161j = m95814p(C12936a.m69824a(), runnable);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m95800b(AtomicReference atomicReference, String str, C0064c.a aVar) {
        atomicReference.set(aVar);
        return str + "-cancellation";
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ Object m95801c(AtomicReference atomicReference, String str, C0064c.a aVar) {
        atomicReference.set(aVar);
        return str + "-Surface";
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Object m95805g(C20308i2 c20308i2, AtomicReference atomicReference, C0064c.a aVar) {
        c20308i2.getClass();
        atomicReference.set(aVar);
        return "SurfaceRequest-surface-recreation(" + c20308i2.hashCode() + ")";
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m95806h(AtomicReference atomicReference, String str, C0064c.a aVar) {
        atomicReference.set(aVar);
        return str + "-status";
    }

    @SuppressLint({"PairedRegistration"})
    /* JADX INFO: renamed from: j */
    public void m95808j(Executor executor, Runnable runnable) {
        this.f100162k.m262a(runnable, executor);
    }

    /* JADX INFO: renamed from: k */
    public void m95809k() {
        synchronized (this.f100152a) {
            this.f100165n = null;
            this.f100166o = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC1368g0 m95810l() {
        return this.f100156e;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC1440y0 m95811m() {
        return this.f100163l;
    }

    /* JADX INFO: renamed from: n */
    public C20286d0 m95812n() {
        return this.f100154c;
    }

    /* JADX INFO: renamed from: o */
    public Size m95813o() {
        return this.f100153b;
    }

    /* JADX INFO: renamed from: p */
    public final C0064c.a<Void> m95814p(Executor executor, Runnable runnable) {
        final AtomicReference atomicReference = new AtomicReference(null);
        C13238n.m71003j(C0064c.m261a(new C0064c.c() { // from class: y.e2
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C20308i2.m95805g(this.f100115a, atomicReference, aVar);
            }
        }), new e(runnable), executor);
        return (C0064c.a) C18595i.m90007g((C0064c.a) atomicReference.get());
    }

    /* JADX INFO: renamed from: q */
    public boolean m95815q() {
        m95820v();
        return this.f100161j.m264c(null);
    }

    /* JADX INFO: renamed from: r */
    public boolean m95816r() {
        return this.f100157f;
    }

    /* JADX INFO: renamed from: s */
    public void m95817s(final Surface surface, Executor executor, final InterfaceC18587a<g> interfaceC18587a) {
        if (this.f100159h.m264c(surface) || this.f100158g.isCancelled()) {
            C13238n.m71003j(this.f100160i, new d(interfaceC18587a, surface), executor);
            return;
        }
        C18595i.m90009i(this.f100158g.isDone());
        try {
            this.f100158g.get();
            executor.execute(new Runnable() { // from class: y.g2
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC18587a.accept(C20308i2.g.m95825c(3, surface));
                }
            });
        } catch (InterruptedException | ExecutionException unused) {
            executor.execute(new Runnable() { // from class: y.h2
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC18587a.accept(C20308i2.g.m95825c(4, surface));
                }
            });
        }
    }

    /* JADX INFO: renamed from: t */
    public void m95818t(Executor executor, final i iVar) {
        final h hVar;
        synchronized (this.f100152a) {
            this.f100165n = iVar;
            this.f100166o = executor;
            hVar = this.f100164m;
        }
        if (hVar != null) {
            executor.execute(new Runnable() { // from class: y.f2
                @Override // java.lang.Runnable
                public final void run() {
                    iVar.mo78248a(hVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: u */
    public void m95819u(final h hVar) {
        final i iVar;
        Executor executor;
        synchronized (this.f100152a) {
            this.f100164m = hVar;
            iVar = this.f100165n;
            executor = this.f100166o;
        }
        if (iVar == null || executor == null) {
            return;
        }
        executor.execute(new Runnable() { // from class: y.z1
            @Override // java.lang.Runnable
            public final void run() {
                iVar.mo78248a(hVar);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public boolean m95820v() {
        return this.f100159h.m267f(new AbstractC1440y0.b("Surface request will not complete."));
    }
}
