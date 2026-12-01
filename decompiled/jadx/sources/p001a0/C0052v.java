package p001a0;

import android.util.Size;
import android.view.Surface;
import androidx.camera.core.AbstractC0665b;
import androidx.camera.core.C0668e;
import androidx.camera.core.C0669f;
import androidx.camera.core.InterfaceC0667d;
import java.util.Objects;
import p022b0.AbstractC1391m;
import p022b0.AbstractC1440y0;
import p022b0.C1393m1;
import p022b0.C1395n;
import p022b0.InterfaceC1389l1;
import p038c0.C2082p;
import p270d0.C12936a;
import p293e0.C13238n;
import p293e0.InterfaceC13227c;
import p425k0.C15163u;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p742y.C20287d1;
import p742y.C20303h1;
import p742y.C20355x0;
import p742y.InterfaceC20283c1;

/* JADX INFO: renamed from: a0.v */
/* JADX INFO: loaded from: classes.dex */
public class C0052v {

    /* JADX INFO: renamed from: b */
    public C0669f f124b;

    /* JADX INFO: renamed from: c */
    public C0669f f125c;

    /* JADX INFO: renamed from: d */
    public C0041p0.a f126d;

    /* JADX INFO: renamed from: e */
    public c f127e;

    /* JADX INFO: renamed from: a */
    public C0043q0 f123a = null;

    /* JADX INFO: renamed from: f */
    public C0020f0 f128f = null;

    /* JADX INFO: renamed from: a0.v$a */
    public class a extends AbstractC1391m {
        public a() {
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m186f(a aVar) {
            C0043q0 c0043q0 = C0052v.this.f123a;
            if (c0043q0 != null) {
                c0043q0.m132n();
            }
        }

        /* JADX INFO: renamed from: g */
        public static /* synthetic */ void m187g(a aVar, int i10) {
            C0043q0 c0043q0 = C0052v.this.f123a;
            if (c0043q0 != null) {
                c0043q0.m131m(i10);
            }
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: d */
        public void mo188d(int i10, final int i11) {
            C12936a.m69827d().execute(new Runnable() { // from class: a0.t
                @Override // java.lang.Runnable
                public final void run() {
                    C0052v.a.m187g(this.f99a, i11);
                }
            });
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: e */
        public void mo189e(int i10) {
            C12936a.m69827d().execute(new Runnable() { // from class: a0.u
                @Override // java.lang.Runnable
                public final void run() {
                    C0052v.a.m186f(this.f110a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a0.v$b */
    public class b implements InterfaceC13227c<Void> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C0043q0 f130a;

        public b(C0043q0 c0043q0) {
            this.f130a = c0043q0;
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: a */
        public void mo190a(Throwable th2) {
            C2082p.m8933a();
            if (this.f130a == C0052v.this.f123a) {
                C20303h1.m95795l("CaptureNode", "request aborted, id=" + C0052v.this.f123a.m123e());
                if (C0052v.this.f128f != null) {
                    C0052v.this.f128f.m58i();
                }
                C0052v.this.f123a = null;
            }
        }

        @Override // p293e0.InterfaceC13227c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
        }
    }

    /* JADX INFO: renamed from: a0.v$c */
    public static abstract class c {

        /* JADX INFO: renamed from: b */
        public AbstractC1440y0 f133b;

        /* JADX INFO: renamed from: a */
        public AbstractC1391m f132a = new a();

        /* JADX INFO: renamed from: c */
        public AbstractC1440y0 f134c = null;

        /* JADX INFO: renamed from: a0.v$c$a */
        public class a extends AbstractC1391m {
            public a() {
            }
        }

        /* JADX INFO: renamed from: m */
        public static c m192m(Size size, int i10, int i11, boolean z10, InterfaceC20283c1 interfaceC20283c1, Size size2, int i12) {
            return new C0007b(size, i10, i11, z10, interfaceC20283c1, size2, i12, new C15163u(), new C15163u());
        }

        /* JADX INFO: renamed from: a */
        public AbstractC1391m m193a() {
            return this.f132a;
        }

        /* JADX INFO: renamed from: b */
        public abstract C15163u<C0061z0.b> mo12b();

        /* JADX INFO: renamed from: c */
        public abstract InterfaceC20283c1 mo13c();

        /* JADX INFO: renamed from: d */
        public abstract int mo14d();

        /* JADX INFO: renamed from: e */
        public abstract int mo15e();

        /* JADX INFO: renamed from: f */
        public abstract int mo16f();

        /* JADX INFO: renamed from: g */
        public abstract Size mo17g();

        /* JADX INFO: renamed from: h */
        public AbstractC1440y0 m194h() {
            return this.f134c;
        }

        /* JADX INFO: renamed from: i */
        public abstract C15163u<C0043q0> mo18i();

        /* JADX INFO: renamed from: j */
        public abstract Size mo19j();

        /* JADX INFO: renamed from: k */
        public AbstractC1440y0 m195k() {
            AbstractC1440y0 abstractC1440y0 = this.f133b;
            Objects.requireNonNull(abstractC1440y0);
            return abstractC1440y0;
        }

        /* JADX INFO: renamed from: l */
        public abstract boolean mo20l();

        /* JADX INFO: renamed from: n */
        public void m196n(AbstractC1391m abstractC1391m) {
            this.f132a = abstractC1391m;
        }

        /* JADX INFO: renamed from: o */
        public void m197o(Surface surface, Size size, int i10) {
            this.f134c = new C1393m1(surface, size, i10);
        }

        /* JADX INFO: renamed from: p */
        public void m198p(Surface surface) {
            C18595i.m90010j(this.f133b == null, "The surface is already set.");
            this.f133b = new C1393m1(surface, mo19j(), mo14d());
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m169a(C0052v c0052v, C0043q0 c0043q0) {
        c0052v.m179k(c0043q0);
        c0052v.f128f.m57h(c0043q0);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m170b(C0052v c0052v, InterfaceC1389l1 interfaceC1389l1) {
        c0052v.getClass();
        try {
            InterfaceC0667d interfaceC0667dMo51a = interfaceC1389l1.mo51a();
            if (interfaceC0667dMo51a != null) {
                c0052v.m180l(interfaceC0667dMo51a);
            }
        } catch (IllegalStateException e10) {
            C20303h1.m95787d("CaptureNode", "Failed to acquire latest image of postview", e10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m172d(C0052v c0052v, InterfaceC1389l1 interfaceC1389l1) {
        c0052v.getClass();
        try {
            InterfaceC0667d interfaceC0667dMo51a = interfaceC1389l1.mo51a();
            if (interfaceC0667dMo51a != null) {
                c0052v.m178j(interfaceC0667dMo51a);
                return;
            }
            C0043q0 c0043q0 = c0052v.f123a;
            if (c0043q0 != null) {
                c0052v.m183o(C0061z0.b.m234c(c0043q0.m123e(), new C20355x0(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e10) {
            C0043q0 c0043q1 = c0052v.f123a;
            if (c0043q1 != null) {
                c0052v.m183o(C0061z0.b.m234c(c0043q1.m123e(), new C20355x0(2, "Failed to acquire latest image", e10)));
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m173e(C0669f c0669f) {
        if (c0669f != null) {
            c0669f.m3113j();
        }
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC1389l1 m175g(InterfaceC20283c1 interfaceC20283c1, int i10, int i11, int i12) {
        return interfaceC20283c1 != null ? interfaceC20283c1.m95753a(i10, i11, i12, 4, 0L) : C20287d1.m95759a(i10, i11, i12, 4);
    }

    /* JADX INFO: renamed from: h */
    public int m176h() {
        C2082p.m8933a();
        C18595i.m90010j(this.f124b != null, "The ImageReader is not initialized.");
        return this.f124b.m3112i();
    }

    /* JADX INFO: renamed from: i */
    public final void m177i(InterfaceC0667d interfaceC0667d) {
        C2082p.m8933a();
        C0041p0.a aVar = this.f126d;
        Objects.requireNonNull(aVar);
        aVar.mo43a().accept(C0041p0.b.m118c(this.f123a, interfaceC0667d));
        C0043q0 c0043q0 = this.f123a;
        this.f123a = null;
        c0043q0.m135q();
    }

    /* JADX INFO: renamed from: j */
    public void m178j(InterfaceC0667d interfaceC0667d) {
        C2082p.m8933a();
        if (this.f123a == null) {
            C20303h1.m95795l("CaptureNode", "Discarding ImageProxy which was inadvertently acquired: " + interfaceC0667d);
            interfaceC0667d.close();
            return;
        }
        if (((Integer) interfaceC0667d.mo160e1().mo167b().m7620d(this.f123a.m127i())) != null) {
            m177i(interfaceC0667d);
        } else {
            C20303h1.m95795l("CaptureNode", "Discarding ImageProxy which was acquired for aborted request");
            interfaceC0667d.close();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m179k(C0043q0 c0043q0) {
        C2082p.m8933a();
        C18595i.m90010j(c0043q0.m126h().size() == 1, "only one capture stage is supported.");
        C18595i.m90010j(m176h() > 0, "Too many acquire images. Close image to be able to process next.");
        this.f123a = c0043q0;
        C13238n.m71003j(c0043q0.m119a(), new b(c0043q0), C12936a.m69824a());
    }

    /* JADX INFO: renamed from: l */
    public final void m180l(InterfaceC0667d interfaceC0667d) {
        if (this.f123a == null) {
            C20303h1.m95795l("CaptureNode", "Postview image is closed due to request completed or aborted");
            interfaceC0667d.close();
        } else {
            C0041p0.a aVar = this.f126d;
            Objects.requireNonNull(aVar);
            aVar.mo46d().accept(C0041p0.b.m118c(this.f123a, interfaceC0667d));
        }
    }

    /* JADX INFO: renamed from: m */
    public void m181m() {
        C2082p.m8933a();
        c cVar = this.f127e;
        Objects.requireNonNull(cVar);
        C0669f c0669f = this.f124b;
        Objects.requireNonNull(c0669f);
        m182n(cVar, c0669f, this.f125c);
    }

    /* JADX INFO: renamed from: n */
    public final void m182n(c cVar, final C0669f c0669f, final C0669f c0669f2) {
        cVar.m195k().mo7631d();
        cVar.m195k().m7638k().mo245e(new Runnable() { // from class: a0.r
            @Override // java.lang.Runnable
            public final void run() {
                c0669f.m3113j();
            }
        }, C12936a.m69827d());
        if (cVar.m194h() != null) {
            cVar.m194h().mo7631d();
            cVar.m194h().m7638k().mo245e(new Runnable() { // from class: a0.s
                @Override // java.lang.Runnable
                public final void run() {
                    C0052v.m173e(c0669f2);
                }
            }, C12936a.m69827d());
        }
    }

    /* JADX INFO: renamed from: o */
    public void m183o(C0061z0.b bVar) {
        C2082p.m8933a();
        C0043q0 c0043q0 = this.f123a;
        if (c0043q0 == null || c0043q0.m123e() != bVar.mo84b()) {
            return;
        }
        this.f123a.m130l(bVar.mo83a());
    }

    /* JADX INFO: renamed from: p */
    public void m184p(AbstractC0665b.a aVar) {
        C2082p.m8933a();
        C18595i.m90010j(this.f124b != null, "The ImageReader is not initialized.");
        this.f124b.m3114k(aVar);
    }

    /* JADX INFO: renamed from: q */
    public C0041p0.a m185q(c cVar) {
        InterfaceC18587a<C0043q0> interfaceC18587a;
        InterfaceC1389l1 interfaceC1389l1;
        C18595i.m90010j(this.f127e == null && this.f124b == null, "CaptureNode does not support recreation yet.");
        this.f127e = cVar;
        Size sizeMo19j = cVar.mo19j();
        int iMo14d = cVar.mo14d();
        boolean zMo20l = cVar.mo20l();
        AbstractC1391m aVar = new a();
        if (zMo20l || cVar.mo13c() != null) {
            C0020f0 c0020f0 = new C0020f0(m175g(cVar.mo13c(), sizeMo19j.getWidth(), sizeMo19j.getHeight(), iMo14d));
            this.f128f = c0020f0;
            interfaceC18587a = new InterfaceC18587a() { // from class: a0.n
                @Override // p630t1.InterfaceC18587a
                public final void accept(Object obj) {
                    C0052v.m169a(this.f62a, (C0043q0) obj);
                }
            };
            interfaceC1389l1 = c0020f0;
        } else {
            C0668e c0668e = new C0668e(sizeMo19j.getWidth(), sizeMo19j.getHeight(), iMo14d, 4);
            aVar = C1395n.m7408b(aVar, c0668e.m3104m());
            interfaceC18587a = new InterfaceC18587a() { // from class: a0.m
                @Override // p630t1.InterfaceC18587a
                public final void accept(Object obj) {
                    this.f59a.m179k((C0043q0) obj);
                }
            };
            interfaceC1389l1 = c0668e;
        }
        cVar.m196n(aVar);
        Surface surface = interfaceC1389l1.getSurface();
        Objects.requireNonNull(surface);
        cVar.m198p(surface);
        this.f124b = new C0669f(interfaceC1389l1);
        interfaceC1389l1.mo54e(new InterfaceC1389l1.a() { // from class: a0.o
            @Override // p022b0.InterfaceC1389l1.a
            /* JADX INFO: renamed from: a */
            public final void mo47a(InterfaceC1389l1 interfaceC1389l2) {
                C0052v.m172d(this.f65a, interfaceC1389l2);
            }
        }, C12936a.m69827d());
        if (cVar.mo17g() != null) {
            InterfaceC1389l1 interfaceC1389l1M175g = m175g(cVar.mo13c(), cVar.mo17g().getWidth(), cVar.mo17g().getHeight(), cVar.mo16f());
            interfaceC1389l1M175g.mo54e(new InterfaceC1389l1.a() { // from class: a0.p
                @Override // p022b0.InterfaceC1389l1.a
                /* JADX INFO: renamed from: a */
                public final void mo47a(InterfaceC1389l1 interfaceC1389l2) {
                    C0052v.m170b(this.f68a, interfaceC1389l2);
                }
            }, C12936a.m69827d());
            this.f125c = new C0669f(interfaceC1389l1M175g);
            cVar.m197o(interfaceC1389l1M175g.getSurface(), cVar.mo17g(), cVar.mo16f());
        }
        cVar.mo18i().m78283a(interfaceC18587a);
        cVar.mo12b().m78283a(new InterfaceC18587a() { // from class: a0.q
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                this.f83a.m183o((C0061z0.b) obj);
            }
        });
        C0041p0.a aVarM117e = C0041p0.a.m117e(cVar.mo14d(), cVar.mo15e());
        this.f126d = aVarM117e;
        return aVarM117e;
    }
}
