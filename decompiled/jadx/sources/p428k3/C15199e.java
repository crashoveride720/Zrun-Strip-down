package p428k3;

import android.media.MediaFormat;
import android.view.Surface;
import androidx.media3.common.C1072a;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import p567q2.C17587t0;
import p567q2.InterfaceC17574n;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.InterfaceC18614i;
import p745y2.C20471p0;

/* JADX INFO: renamed from: k3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C15199e implements InterfaceC15216m0 {

    /* JADX INFO: renamed from: a */
    public final C15226w f82034a;

    /* JADX INFO: renamed from: b */
    public final C15192a0 f82035b;

    /* JADX INFO: renamed from: c */
    public final Queue<InterfaceC15216m0.b> f82036c;

    /* JADX INFO: renamed from: d */
    public Surface f82037d;

    /* JADX INFO: renamed from: e */
    public C1072a f82038e;

    /* JADX INFO: renamed from: f */
    public long f82039f;

    /* JADX INFO: renamed from: g */
    public InterfaceC15216m0.a f82040g;

    /* JADX INFO: renamed from: h */
    public Executor f82041h;

    /* JADX INFO: renamed from: i */
    public InterfaceC15225v f82042i;

    /* JADX INFO: renamed from: k3.e$b */
    public final class b implements C15192a0.a {

        /* JADX INFO: renamed from: a */
        public C1072a f82043a;

        public b() {
        }

        @Override // p428k3.C15192a0.a
        /* JADX INFO: renamed from: a */
        public void mo78460a() {
            C15199e.this.f82041h.execute(new Runnable() { // from class: k3.g
                @Override // java.lang.Runnable
                public final void run() {
                    C15199e.this.f82040g.mo78583i();
                }
            });
            ((InterfaceC15216m0.b) C15199e.this.f82036c.remove()).mo78585a();
        }

        @Override // p428k3.C15192a0.a
        /* JADX INFO: renamed from: b */
        public void mo78461b(long j10, long j11, boolean z10) {
            if (z10 && C15199e.this.f82037d != null) {
                C15199e.this.f82041h.execute(new Runnable() { // from class: k3.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C15199e.this.f82040g.mo78582f();
                    }
                });
            }
            C1072a c1072aM5454P = this.f82043a;
            if (c1072aM5454P == null) {
                c1072aM5454P = new C1072a.b().m5454P();
            }
            C15199e.this.f82042i.mo78463g(j11, j10, c1072aM5454P, null);
            ((InterfaceC15216m0.b) C15199e.this.f82036c.remove()).render(j10);
        }

        @Override // p428k3.C15192a0.a
        /* JADX INFO: renamed from: c */
        public void mo78462c(final C17587t0 c17587t0) {
            this.f82043a = new C1072a.b().m5453D0(c17587t0.f89717a).m5472h0(c17587t0.f89718b).m5489y0("video/raw").m5454P();
            C15199e.this.f82041h.execute(new Runnable() { // from class: k3.h
                @Override // java.lang.Runnable
                public final void run() {
                    C15199e.this.f82040g.mo78581c(c17587t0);
                }
            });
        }
    }

    public C15199e(C15226w c15226w, InterfaceC18614i interfaceC18614i) {
        this.f82034a = c15226w;
        c15226w.m78726m(interfaceC18614i);
        this.f82035b = new C15192a0(new b(), c15226w);
        this.f82036c = new ArrayDeque();
        this.f82038e = new C1072a.b().m5454P();
        this.f82039f = -9223372036854775807L;
        this.f82040g = InterfaceC15216m0.a.f82157a;
        this.f82041h = new Executor() { // from class: k3.b
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C15199e.m78467b(runnable);
            }
        };
        this.f82042i = new InterfaceC15225v() { // from class: k3.c
            @Override // p428k3.InterfaceC15225v
            /* JADX INFO: renamed from: g */
            public final void mo78463g(long j10, long j11, C1072a c1072a, MediaFormat mediaFormat) {
                C15199e.m78469f(j10, j11, c1072a, mediaFormat);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m78467b(Runnable runnable) {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m78469f(long j10, long j11, C1072a c1072a, MediaFormat mediaFormat) {
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: A */
    public void mo78472A(boolean z10) {
        this.f82034a.m78718e(z10);
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: a */
    public boolean mo78473a() {
        return this.f82035b.m78451d();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: d */
    public Surface mo78474d() {
        return (Surface) C18598a.m90020i(this.f82037d);
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: e */
    public void mo78475e() {
        throw new UnsupportedOperationException();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: g */
    public void mo78476g() {
        this.f82035b.m78459l();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: h */
    public void mo78477h(long j10, long j11) throws InterfaceC15216m0.c {
        try {
            this.f82035b.m78457j(j10, j11);
        } catch (C20471p0 e10) {
            throw new InterfaceC15216m0.c(e10, this.f82038e);
        }
    }

    @Override // p428k3.InterfaceC15216m0
    public boolean isInitialized() {
        return true;
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: k */
    public void mo78478k(int i10, C1072a c1072a, long j10, int i11, List<InterfaceC17574n> list) {
        C18598a.m90018g(list.isEmpty());
        int i12 = c1072a.f4711v;
        C1072a c1072a2 = this.f82038e;
        if (i12 != c1072a2.f4711v || c1072a.f4712w != c1072a2.f4712w) {
            this.f82035b.m78456i(i12, c1072a.f4712w);
        }
        float f10 = c1072a.f4715z;
        if (f10 != this.f82038e.f4715z) {
            this.f82034a.m78727n(f10);
        }
        this.f82038e = c1072a;
        if (j10 != this.f82039f) {
            this.f82035b.m78455h(i11, j10);
            this.f82039f = j10;
        }
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: l */
    public void mo78479l(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: m */
    public boolean mo78480m(long j10, InterfaceC15216m0.b bVar) {
        this.f82036c.add(bVar);
        this.f82035b.m78454g(j10);
        this.f82041h.execute(new Runnable() { // from class: k3.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f82030a.f82040g.mo78584j();
            }
        });
        return true;
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: n */
    public void mo78481n(Surface surface, C18617j0 c18617j0) {
        this.f82037d = surface;
        this.f82034a.m78728o(surface);
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: o */
    public void mo78482o(List<InterfaceC17574n> list) {
        throw new UnsupportedOperationException();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: p */
    public void mo78483p(InterfaceC15216m0.a aVar, Executor executor) {
        this.f82040g = aVar;
        this.f82041h = executor;
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: q */
    public boolean mo78484q(boolean z10) {
        return this.f82034a.m78717d(z10);
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: r */
    public void mo78485r(InterfaceC15225v interfaceC15225v) {
        this.f82042i = interfaceC15225v;
    }

    @Override // p428k3.InterfaceC15216m0
    public void release() {
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: s */
    public boolean mo78486s(C1072a c1072a) {
        return true;
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: t */
    public void mo78487t() {
        this.f82034a.m78714a();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: u */
    public void mo78488u() {
        this.f82034a.m78722i();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: v */
    public void mo78489v() {
        this.f82034a.m78721h();
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: w */
    public void mo78490w(int i10) {
        this.f82034a.m78725l(i10);
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: x */
    public void mo78491x(float f10) {
        this.f82034a.m78729p(f10);
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: y */
    public void mo78492y() {
        this.f82037d = null;
        this.f82034a.m78728o(null);
    }

    @Override // p428k3.InterfaceC15216m0
    /* JADX INFO: renamed from: z */
    public void mo78493z(boolean z10) {
        if (z10) {
            this.f82034a.m78724k();
        }
        this.f82035b.m78450b();
        this.f82036c.clear();
    }
}
