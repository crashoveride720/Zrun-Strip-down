package p022b0;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
import p002a1.C0064c;
import p270d0.C12936a;
import p293e0.C13238n;
import p518og.InterfaceFutureC16850n;
import p742y.C20303h1;

/* JADX INFO: renamed from: b0.y0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1440y0 {

    /* JADX INFO: renamed from: k */
    public static final Size f6602k = new Size(0, 0);

    /* JADX INFO: renamed from: l */
    public static final boolean f6603l = C20303h1.m95789f("DeferrableSurface");

    /* JADX INFO: renamed from: m */
    public static final AtomicInteger f6604m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n */
    public static final AtomicInteger f6605n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public final Object f6606a;

    /* JADX INFO: renamed from: b */
    public int f6607b;

    /* JADX INFO: renamed from: c */
    public boolean f6608c;

    /* JADX INFO: renamed from: d */
    public C0064c.a<Void> f6609d;

    /* JADX INFO: renamed from: e */
    public final InterfaceFutureC16850n<Void> f6610e;

    /* JADX INFO: renamed from: f */
    public C0064c.a<Void> f6611f;

    /* JADX INFO: renamed from: g */
    public final InterfaceFutureC16850n<Void> f6612g;

    /* JADX INFO: renamed from: h */
    public final Size f6613h;

    /* JADX INFO: renamed from: i */
    public final int f6614i;

    /* JADX INFO: renamed from: j */
    public Class<?> f6615j;

    /* JADX INFO: renamed from: b0.y0$a */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a */
        public AbstractC1440y0 f6616a;

        public a(String str, AbstractC1440y0 abstractC1440y0) {
            super(str);
            this.f6616a = abstractC1440y0;
        }

        /* JADX INFO: renamed from: a */
        public AbstractC1440y0 m7643a() {
            return this.f6616a;
        }
    }

    /* JADX INFO: renamed from: b0.y0$b */
    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public AbstractC1440y0(Size size, int i10) {
        this.f6606a = new Object();
        this.f6607b = 0;
        this.f6608c = false;
        this.f6613h = size;
        this.f6614i = i10;
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM261a = C0064c.m261a(new C0064c.c() { // from class: b0.v0
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return AbstractC1440y0.m7628a(this.f6587a, aVar);
            }
        });
        this.f6610e = interfaceFutureC16850nM261a;
        this.f6612g = C0064c.m261a(new C0064c.c() { // from class: b0.w0
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return AbstractC1440y0.m7629b(this.f6588a, aVar);
            }
        });
        if (C20303h1.m95789f("DeferrableSurface")) {
            m7641n("Surface created", f6605n.incrementAndGet(), f6604m.get());
            final String stackTraceString = Log.getStackTraceString(new Exception());
            interfaceFutureC16850nM261a.mo245e(new Runnable() { // from class: b0.x0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC1440y0.m7630c(this.f6591a, stackTraceString);
                }
            }, C12936a.m69824a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m7628a(AbstractC1440y0 abstractC1440y0, C0064c.a aVar) {
        synchronized (abstractC1440y0.f6606a) {
            abstractC1440y0.f6609d = aVar;
        }
        return "DeferrableSurface-termination(" + abstractC1440y0 + ")";
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m7629b(AbstractC1440y0 abstractC1440y0, C0064c.a aVar) {
        synchronized (abstractC1440y0.f6606a) {
            abstractC1440y0.f6611f = aVar;
        }
        return "DeferrableSurface-close(" + abstractC1440y0 + ")";
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m7630c(AbstractC1440y0 abstractC1440y0, String str) {
        abstractC1440y0.getClass();
        try {
            abstractC1440y0.f6610e.get();
            abstractC1440y0.m7641n("Surface terminated", f6605n.decrementAndGet(), f6604m.get());
        } catch (Exception e10) {
            C20303h1.m95786c("DeferrableSurface", "Unexpected surface termination for " + abstractC1440y0 + "\nStack Trace:\n" + str);
            synchronized (abstractC1440y0.f6606a) {
                throw new IllegalArgumentException(String.format("DeferrableSurface %s [closed: %b, use_count: %s] terminated with unexpected exception.", abstractC1440y0, Boolean.valueOf(abstractC1440y0.f6608c), Integer.valueOf(abstractC1440y0.f6607b)), e10);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void mo7631d() {
        C0064c.a<Void> aVar;
        synchronized (this.f6606a) {
            try {
                if (this.f6608c) {
                    aVar = null;
                } else {
                    this.f6608c = true;
                    this.f6611f.m264c(null);
                    if (this.f6607b == 0) {
                        aVar = this.f6609d;
                        this.f6609d = null;
                    } else {
                        aVar = null;
                    }
                    if (C20303h1.m95789f("DeferrableSurface")) {
                        C20303h1.m95784a("DeferrableSurface", "surface closed,  useCount=" + this.f6607b + " closed=true " + this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.m264c(null);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m7632e() {
        C0064c.a<Void> aVar;
        synchronized (this.f6606a) {
            try {
                int i10 = this.f6607b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.f6607b = i11;
                if (i11 == 0 && this.f6608c) {
                    aVar = this.f6609d;
                    this.f6609d = null;
                } else {
                    aVar = null;
                }
                if (C20303h1.m95789f("DeferrableSurface")) {
                    C20303h1.m95784a("DeferrableSurface", "use count-1,  useCount=" + this.f6607b + " closed=" + this.f6608c + " " + this);
                    if (this.f6607b == 0) {
                        m7641n("Surface no longer in use", f6605n.get(), f6604m.decrementAndGet());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (aVar != null) {
            aVar.m264c(null);
        }
    }

    /* JADX INFO: renamed from: f */
    public InterfaceFutureC16850n<Void> m7633f() {
        return C13238n.m71012s(this.f6612g);
    }

    /* JADX INFO: renamed from: g */
    public Class<?> m7634g() {
        return this.f6615j;
    }

    /* JADX INFO: renamed from: h */
    public Size m7635h() {
        return this.f6613h;
    }

    /* JADX INFO: renamed from: i */
    public int m7636i() {
        return this.f6614i;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceFutureC16850n<Surface> m7637j() {
        synchronized (this.f6606a) {
            try {
                if (this.f6608c) {
                    return C13238n.m71007n(new a("DeferrableSurface already closed.", this));
                }
                return mo7406o();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public InterfaceFutureC16850n<Void> m7638k() {
        return C13238n.m71012s(this.f6610e);
    }

    /* JADX INFO: renamed from: l */
    public void m7639l() throws a {
        synchronized (this.f6606a) {
            try {
                int i10 = this.f6607b;
                if (i10 == 0 && this.f6608c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
                this.f6607b = i10 + 1;
                if (C20303h1.m95789f("DeferrableSurface")) {
                    if (this.f6607b == 1) {
                        m7641n("New surface in use", f6605n.get(), f6604m.incrementAndGet());
                    }
                    C20303h1.m95784a("DeferrableSurface", "use count+1, useCount=" + this.f6607b + " " + this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public boolean m7640m() {
        boolean z10;
        synchronized (this.f6606a) {
            z10 = this.f6608c;
        }
        return z10;
    }

    /* JADX INFO: renamed from: n */
    public final void m7641n(String str, int i10, int i11) {
        if (!f6603l && C20303h1.m95789f("DeferrableSurface")) {
            C20303h1.m95784a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        C20303h1.m95784a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    /* JADX INFO: renamed from: o */
    public abstract InterfaceFutureC16850n<Surface> mo7406o();

    /* JADX INFO: renamed from: p */
    public void m7642p(Class<?> cls) {
        this.f6615j = cls;
    }

    public AbstractC1440y0() {
        this(f6602k, 0);
    }
}
