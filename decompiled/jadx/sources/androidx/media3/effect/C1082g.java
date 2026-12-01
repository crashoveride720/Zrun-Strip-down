package androidx.media3.effect;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import androidx.media3.effect.C1082g;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import kg.AbstractC15407z;
import p567q2.C17564i;
import p567q2.C17567j0;
import p567q2.C17581q0;
import p567q2.C17586t;
import p567q2.InterfaceC17583r0;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.C18632r;
import p631t2.C18642w;
import p631t2.C18646y;
import p631t2.InterfaceC18614i;
import p718x2.C19873k2;
import p718x2.C19874l;
import p718x2.C19906t;
import p718x2.C19929y2;
import p718x2.C19932z1;
import p718x2.C19933z2;
import p718x2.InterfaceC19885n2;
import p718x2.InterfaceC19924x1;

/* JADX INFO: renamed from: androidx.media3.effect.g */
/* JADX INFO: loaded from: classes.dex */
public final class C1082g implements InterfaceC1084i, InterfaceC1085j {

    /* JADX INFO: renamed from: A */
    public C17567j0 f4914A;

    /* JADX INFO: renamed from: C */
    public EGLSurface f4916C;

    /* JADX INFO: renamed from: a */
    public final Context f4917a;

    /* JADX INFO: renamed from: d */
    public final EGLDisplay f4920d;

    /* JADX INFO: renamed from: e */
    public final EGLContext f4921e;

    /* JADX INFO: renamed from: f */
    public final EGLSurface f4922f;

    /* JADX INFO: renamed from: g */
    public final C17564i f4923g;

    /* JADX INFO: renamed from: h */
    public final C1093r f4924h;

    /* JADX INFO: renamed from: i */
    public final Executor f4925i;

    /* JADX INFO: renamed from: j */
    public final InterfaceC17583r0.c f4926j;

    /* JADX INFO: renamed from: l */
    public final C19929y2 f4928l;

    /* JADX INFO: renamed from: m */
    public final C18646y f4929m;

    /* JADX INFO: renamed from: n */
    public final C18646y f4930n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC1085j.a f4931o;

    /* JADX INFO: renamed from: p */
    public final int f4932p;

    /* JADX INFO: renamed from: q */
    public final boolean f4933q;

    /* JADX INFO: renamed from: r */
    public int f4934r;

    /* JADX INFO: renamed from: s */
    public int f4935s;

    /* JADX INFO: renamed from: t */
    public C19906t f4936t;

    /* JADX INFO: renamed from: u */
    public boolean f4937u;

    /* JADX INFO: renamed from: w */
    public C18617j0 f4939w;

    /* JADX INFO: renamed from: x */
    public b f4940x;

    /* JADX INFO: renamed from: y */
    public boolean f4941y;

    /* JADX INFO: renamed from: z */
    public boolean f4942z;

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC19924x1> f4918b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final List<InterfaceC19885n2> f4919c = new ArrayList();

    /* JADX INFO: renamed from: v */
    public InterfaceC1084i.b f4938v = new a();

    /* JADX INFO: renamed from: k */
    public final Queue<C19933z2> f4927k = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: B */
    public long f4915B = -9223372036854775807L;

    /* JADX INFO: renamed from: androidx.media3.effect.g$a */
    public class a implements InterfaceC1084i.b {
        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.g$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo5544a();

        /* JADX INFO: renamed from: b */
        void mo5545b(long j10);
    }

    public C1082g(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, C17564i c17564i, C1093r c1093r, Executor executor, InterfaceC17583r0.c cVar, InterfaceC1085j.a aVar, int i10, int i11, boolean z10) {
        this.f4917a = context;
        this.f4920d = eGLDisplay;
        this.f4921e = eGLContext;
        this.f4922f = eGLSurface;
        this.f4923g = c17564i;
        this.f4924h = c1093r;
        this.f4925i = executor;
        this.f4926j = cVar;
        this.f4931o = aVar;
        this.f4932p = i11;
        this.f4933q = z10;
        this.f4928l = new C19929y2(C17564i.m85714i(c17564i), i10);
        this.f4929m = new C18646y(i10);
        this.f4930n = new C18646y(i10);
    }

    /* JADX INFO: renamed from: A */
    public final boolean m5666A() {
        return this.f4915B != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: B */
    public void m5667B(long j10) {
        this.f4915B = j10;
        for (int i10 = 0; i10 < this.f4927k.size(); i10++) {
            this.f4938v.mo5604a(this.f4927k.remove().f98832a);
        }
    }

    /* JADX INFO: renamed from: C */
    public final void m5668C(long j10) throws C18632r.a {
        C18598a.m90018g(this.f4931o != null);
        while (this.f4928l.m94552h() < this.f4928l.m94545a() && this.f4929m.m90474d() <= j10) {
            this.f4928l.m94550f();
            this.f4929m.m90476f();
            C18632r.m90314x(this.f4930n.m90476f());
            this.f4938v.mo5592e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if (r10 != r7.f4915B) goto L11;
     */
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5669D(InterfaceC17584s interfaceC17584s, C17586t c17586t, final long j10, long j11) {
        final Exception exc;
        try {
            if (j11 != -2) {
                try {
                    if (m5679y(interfaceC17584s, c17586t.f89711d, c17586t.f89712e)) {
                        if (m5666A()) {
                            try {
                            } catch (C17581q0 | C18632r.a e10) {
                                exc = e10;
                                this.f4925i.execute(new Runnable() { // from class: x2.h1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f98690a.f4926j.mo5571b(C17581q0.m85839b(exc, j10));
                                    }
                                });
                            }
                        }
                        if (this.f4914A != null) {
                            this = this;
                            c17586t = c17586t;
                            this.m5670E(c17586t, j10, j11);
                        } else {
                            this = this;
                            c17586t = c17586t;
                            if (this.f4931o != null) {
                                m5671F(c17586t, j10);
                            }
                        }
                        this.f4938v.mo5604a(c17586t);
                        return;
                    }
                } catch (C17581q0 e11) {
                    e = e11;
                    exc = e;
                    this.f4925i.execute(new Runnable() { // from class: x2.h1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f98690a.f4926j.mo5571b(C17581q0.m85839b(exc, j10));
                        }
                    });
                    this.f4938v.mo5604a(c17586t);
                    return;
                } catch (C18632r.a e12) {
                    e = e12;
                    exc = e;
                    this.f4925i.execute(new Runnable() { // from class: x2.h1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f98690a.f4926j.mo5571b(C17581q0.m85839b(exc, j10));
                        }
                    });
                    this.f4938v.mo5604a(c17586t);
                    return;
                }
            }
            this.f4938v.mo5604a(c17586t);
            if (j11 == -2) {
                ((b) C18598a.m90016e(this.f4940x)).mo5545b(j10);
            }
        } catch (C17581q0 e13) {
            e = e13;
        } catch (C18632r.a e14) {
            e = e14;
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m5670E(C17586t c17586t, long j10, long j11) throws C17581q0, C18632r.a {
        EGLSurface eGLSurface = (EGLSurface) C18598a.m90016e(this.f4916C);
        C17567j0 c17567j0 = (C17567j0) C18598a.m90016e(this.f4914A);
        C19906t c19906t = (C19906t) C18598a.m90016e(this.f4936t);
        C18632r.m90273C(this.f4920d, this.f4921e, eGLSurface, c17567j0.f89501b, c17567j0.f89502c);
        C18632r.m90296f();
        c19906t.mo5582k(c17586t.f89708a, j10);
        if (j11 == -3) {
            C18598a.m90018g(j10 != -9223372036854775807L);
            j11 = 1000 * j10;
        }
        EGLExt.eglPresentationTimeANDROID(this.f4920d, eGLSurface, j11);
        EGL14.eglSwapBuffers(this.f4920d, eGLSurface);
        ((b) C18598a.m90016e(this.f4940x)).mo5545b(j10);
        C19874l.m94509e("VideoFrameProcessor", "RenderedToOutputSurface", j10);
    }

    /* JADX INFO: renamed from: F */
    public final void m5671F(C17586t c17586t, long j10) throws C17581q0, C18632r.a {
        C17586t c17586tM94557m = this.f4928l.m94557m();
        this.f4929m.m90471a(j10);
        C18632r.m90274D(c17586tM94557m.f89709b, c17586tM94557m.f89711d, c17586tM94557m.f89712e);
        C18632r.m90296f();
        ((C19906t) C18598a.m90016e(this.f4936t)).mo5582k(c17586t.f89708a, j10);
        long jM90306p = C18632r.m90306p();
        this.f4930n.m90471a(jM90306p);
        ((InterfaceC1085j.a) C18598a.m90016e(this.f4931o)).mo5687a(this, c17586tM94557m, j10, jM90306p);
    }

    /* JADX INFO: renamed from: G */
    public void m5672G(InterfaceC17584s interfaceC17584s, long j10) {
        this.f4924h.m5767m();
        if (this.f4931o == null) {
            C18598a.m90018g(!this.f4933q);
            if (!this.f4927k.isEmpty()) {
                C19933z2 c19933z2Remove = this.f4927k.remove();
                m5669D(interfaceC17584s, c19933z2Remove.f98832a, c19933z2Remove.f98833b, j10);
                if (this.f4927k.isEmpty() && this.f4937u) {
                    ((b) C18598a.m90016e(this.f4940x)).mo5544a();
                    this.f4937u = false;
                }
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public void m5673H(b bVar) {
        this.f4924h.m5767m();
        this.f4940x = bVar;
    }

    /* JADX INFO: renamed from: I */
    public void m5674I(List<InterfaceC19924x1> list, List<InterfaceC19885n2> list2) {
        this.f4924h.m5767m();
        this.f4918b.clear();
        this.f4918b.addAll(list);
        this.f4919c.clear();
        this.f4919c.addAll(list2);
        this.f4941y = true;
    }

    /* JADX INFO: renamed from: J */
    public void m5675J(final C17567j0 c17567j0) {
        try {
            this.f4924h.m5761g(new C1093r.b() { // from class: x2.f1
                @Override // androidx.media3.effect.C1093r.b
                public final void run() {
                    this.f98676a.m5676K(c17567j0);
                }
            });
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            this.f4925i.execute(new Runnable() { // from class: x2.g1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98685a.f4926j.mo5571b(C17581q0.m85838a(e10));
                }
            });
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m5676K(C17567j0 c17567j0) {
        if (this.f4931o == null && !Objects.equals(this.f4914A, c17567j0)) {
            C17567j0 c17567j1 = this.f4914A;
            if (c17567j1 != null && (c17567j0 == null || !c17567j1.f89500a.equals(c17567j0.f89500a))) {
                m5678x();
            }
            C17567j0 c17567j2 = this.f4914A;
            this.f4942z = (c17567j2 != null && c17567j0 != null && c17567j2.f89501b == c17567j0.f89501b && c17567j2.f89502c == c17567j0.f89502c && c17567j2.f89503d == c17567j0.f89503d) ? false : true;
            this.f4914A = c17567j0;
        }
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    public void flush() {
        this.f4924h.m5767m();
        if (this.f4931o != null) {
            this.f4928l.m94549e();
            this.f4929m.m90472b();
            this.f4930n.m90472b();
        }
        this.f4927k.clear();
        this.f4937u = false;
        C19906t c19906t = this.f4936t;
        if (c19906t != null) {
            c19906t.flush();
        }
        this.f4938v.mo5605b();
        for (int i10 = 0; i10 < m5680z(); i10++) {
            this.f4938v.mo5592e();
        }
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: g */
    public void mo5578g() {
        this.f4924h.m5767m();
        if (this.f4927k.isEmpty()) {
            ((b) C18598a.m90016e(this.f4940x)).mo5544a();
            this.f4937u = false;
        } else {
            C18598a.m90018g(!this.f4933q);
            this.f4937u = true;
        }
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: h */
    public void mo5579h(C17586t c17586t) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: i */
    public void mo5580i(Executor executor, InterfaceC1084i.a aVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: j */
    public void mo5581j(InterfaceC17584s interfaceC17584s, C17586t c17586t, final long j10) {
        C1082g c1082g;
        this.f4924h.m5767m();
        if (!m5666A()) {
            this.f4925i.execute(new Runnable() { // from class: x2.c1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98655a.f4926j.mo5570a(j10, false);
                }
            });
        }
        if (this.f4931o != null) {
            C18598a.m90018g(this.f4928l.m94552h() > 0);
            m5669D(interfaceC17584s, c17586t, j10, j10 * 1000);
            return;
        }
        if (this.f4933q) {
            m5669D(interfaceC17584s, c17586t, j10, j10 * 1000);
            c1082g = this;
        } else {
            c1082g = this;
            c1082g.f4927k.add(new C19933z2(c17586t, j10));
            if (m5666A()) {
                if (j10 == c1082g.f4915B) {
                    c1082g.f4915B = -9223372036854775807L;
                    c1082g.f4925i.execute(new Runnable() { // from class: x2.d1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f98661a.f4926j.mo5570a(j10, true);
                        }
                    });
                    c1082g.m5669D(interfaceC17584s, c17586t, j10, InterfaceC18614i.f94451a.nanoTime());
                    c1082g.f4927k.clear();
                } else {
                    c1082g.f4938v.mo5604a(c17586t);
                }
            }
        }
        c1082g.f4938v.mo5592e();
    }

    @Override // androidx.media3.effect.InterfaceC1085j
    /* JADX INFO: renamed from: k */
    public void mo5624k(final long j10) {
        this.f4924h.m5764j(new C1093r.b() { // from class: x2.e1
            @Override // androidx.media3.effect.C1093r.b
            public final void run() throws C18632r.a {
                this.f98668a.m5668C(j10);
            }
        });
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: l */
    public void mo5583l(InterfaceC1084i.c cVar) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: n */
    public void mo5585n(InterfaceC1084i.b bVar) {
        this.f4924h.m5767m();
        this.f4938v = bVar;
        for (int i10 = 0; i10 < m5680z(); i10++) {
            bVar.mo5592e();
        }
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    public void release() throws C17581q0 {
        this.f4924h.m5767m();
        C19906t c19906t = this.f4936t;
        if (c19906t != null) {
            c19906t.release();
        }
        try {
            this.f4928l.m94547c();
            C18632r.m90272B(this.f4920d, this.f4916C);
            C18632r.m90294d();
        } catch (C18632r.a e10) {
            throw new C17581q0(e10);
        }
    }

    /* JADX INFO: renamed from: w */
    public final C19906t m5677w(int i10, int i11, int i12) throws C17581q0 {
        AbstractC15407z.a aVarM79745k = new AbstractC15407z.a().m79745k(this.f4918b);
        if (i10 != 0) {
            aVarM79745k.mo79454a(new C1089n.b().m5748b(i10).m5747a());
        }
        aVarM79745k.mo79454a(C19873k2.m94502k(i11, i12, 0));
        C19906t c19906tM94528r = C19906t.m94528r(this.f4917a, aVarM79745k.m79747m(), this.f4919c, this.f4923g, this.f4932p);
        C18617j0 c18617j0Mo5577d = c19906tM94528r.mo5577d(this.f4934r, this.f4935s);
        C17567j0 c17567j0 = this.f4914A;
        if (c17567j0 != null) {
            C17567j0 c17567j1 = (C17567j0) C18598a.m90016e(c17567j0);
            C18598a.m90018g(c18617j0Mo5577d.m90172b() == c17567j1.f89501b);
            C18598a.m90018g(c18617j0Mo5577d.m90171a() == c17567j1.f89502c);
        }
        return c19906tM94528r;
    }

    /* JADX INFO: renamed from: x */
    public final void m5678x() {
        if (this.f4916C == null) {
            return;
        }
        try {
            C18632r.m90273C(this.f4920d, this.f4921e, this.f4922f, 1, 1);
            C18632r.m90272B(this.f4920d, this.f4916C);
        } catch (C18632r.a e10) {
            this.f4925i.execute(new Runnable() { // from class: x2.i1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98699a.f4926j.mo5571b(C17581q0.m85838a(e10));
                }
            });
        } finally {
            this.f4916C = null;
        }
    }

    /* JADX INFO: renamed from: y */
    public final boolean m5679y(InterfaceC17584s interfaceC17584s, int i10, int i11) throws C17581q0, C18632r.a {
        boolean z10 = (this.f4934r == i10 && this.f4935s == i11 && this.f4939w != null) ? false : true;
        if (z10) {
            this.f4934r = i10;
            this.f4935s = i11;
            final C18617j0 c18617j0M94560c = C19932z1.m94560c(i10, i11, this.f4918b);
            if (!Objects.equals(this.f4939w, c18617j0M94560c)) {
                this.f4939w = c18617j0M94560c;
                this.f4925i.execute(new Runnable() { // from class: x2.b1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1082g c1082g = this.f98647a;
                        C18617j0 c18617j0 = c18617j0M94560c;
                        c1082g.f4926j.mo5573d(c18617j0.m90172b(), c18617j0.m90171a());
                    }
                });
            }
        }
        C18598a.m90016e(this.f4939w);
        C17567j0 c17567j0 = this.f4914A;
        if (c17567j0 == null && this.f4931o == null) {
            C18598a.m90018g(this.f4916C == null);
            C19906t c19906t = this.f4936t;
            if (c19906t != null) {
                c19906t.release();
                this.f4936t = null;
            }
            C18642w.m90344i("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
            return false;
        }
        int iM90172b = c17567j0 == null ? this.f4939w.m90172b() : c17567j0.f89501b;
        C17567j0 c17567j1 = this.f4914A;
        int iM90171a = c17567j1 == null ? this.f4939w.m90171a() : c17567j1.f89502c;
        C17567j0 c17567j2 = this.f4914A;
        if (c17567j2 != null && this.f4916C == null) {
            this.f4916C = interfaceC17584s.mo5735a(this.f4920d, c17567j2.f89500a, this.f4923g.f89489c, c17567j2.f89504e);
        }
        if (this.f4931o != null) {
            this.f4928l.m94548d(interfaceC17584s, iM90172b, iM90171a);
        }
        C19906t c19906t2 = this.f4936t;
        if (c19906t2 != null && (this.f4942z || z10 || this.f4941y)) {
            c19906t2.release();
            this.f4936t = null;
            this.f4942z = false;
            this.f4941y = false;
        }
        if (this.f4936t == null) {
            C17567j0 c17567j3 = this.f4914A;
            this.f4936t = m5677w(c17567j3 == null ? 0 : c17567j3.f89503d, iM90172b, iM90171a);
            this.f4942z = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: z */
    public final int m5680z() {
        if (this.f4931o == null) {
            return 1;
        }
        return this.f4928l.m94552h();
    }
}
