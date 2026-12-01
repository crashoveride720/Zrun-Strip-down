package p742y;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1440y0;
import p022b0.C1351c2;
import p022b0.C1398n2;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1381j1;
import p022b0.InterfaceC1385k1;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1421t1;
import p038c0.C2082p;
import p270d0.C12936a;
import p318f0.InterfaceC13467m;
import p425k0.C15150n0;
import p425k0.C15166v0;
import p469m0.AbstractC15844f;
import p484n0.C16371a;
import p484n0.C16373c;
import p484n0.C16374d;
import p630t1.C18595i;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: y.p1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20332p1 extends AbstractC20312j2 {

    /* JADX INFO: renamed from: y */
    public static final b f100287y = new b();

    /* JADX INFO: renamed from: z */
    public static final Executor f100288z = C12936a.m69827d();

    /* JADX INFO: renamed from: q */
    public c f100289q;

    /* JADX INFO: renamed from: r */
    public Executor f100290r;

    /* JADX INFO: renamed from: s */
    public C1398n2.b f100291s;

    /* JADX INFO: renamed from: t */
    public AbstractC1440y0 f100292t;

    /* JADX INFO: renamed from: u */
    public C15150n0 f100293u;

    /* JADX INFO: renamed from: v */
    public C20308i2 f100294v;

    /* JADX INFO: renamed from: w */
    public C15166v0 f100295w;

    /* JADX INFO: renamed from: x */
    public C1398n2.c f100296x;

    /* JADX INFO: renamed from: y.p1$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C16373c f100298a;

        /* JADX INFO: renamed from: b */
        public static final C1351c2 f100299b;

        /* JADX INFO: renamed from: c */
        public static final C20286d0 f100300c;

        static {
            C16373c c16373cM82472a = new C16373c.a().m82474d(C16371a.f85605c).m82476f(C16374d.f85617c).m82472a();
            f100298a = c16373cM82472a;
            C20286d0 c20286d0 = C20286d0.f100102c;
            f100300c = c20286d0;
            f100299b = new a().m95963i(2).m95964j(0).m95962h(c16373cM82472a).m95961g(c20286d0).mo3050b();
        }

        /* JADX INFO: renamed from: a */
        public C1351c2 m95968a() {
            return f100299b;
        }
    }

    /* JADX INFO: renamed from: y.p1$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo3186a(C20308i2 c20308i2);
    }

    public C20332p1(C1351c2 c1351c2) {
        super(c1351c2);
        this.f100290r = f100288z;
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ void m95943Y(C20332p1 c20332p1, C1398n2 c1398n2, C1398n2.g gVar) {
        if (c20332p1.m95857g() == null) {
            return;
        }
        c20332p1.m95956l0((C1351c2) c20332p1.m95860j(), c20332p1.m95855e());
        c20332p1.m95841G();
    }

    /* JADX INFO: renamed from: c0 */
    private void m95946c0() {
        C1398n2.c cVar = this.f100296x;
        if (cVar != null) {
            cVar.m7473b();
            this.f100296x = null;
        }
        AbstractC1440y0 abstractC1440y0 = this.f100292t;
        if (abstractC1440y0 != null) {
            abstractC1440y0.mo7631d();
            this.f100292t = null;
        }
        C15166v0 c15166v0 = this.f100295w;
        if (c15166v0 != null) {
            c15166v0.m78289f();
            this.f100295w = null;
        }
        C15150n0 c15150n0 = this.f100293u;
        if (c15150n0 != null) {
            c15150n0.m78225i();
            this.f100293u = null;
        }
        this.f100294v = null;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: K */
    public InterfaceC1357d3<?> mo3009K(InterfaceC1364f0 interfaceC1364f0, InterfaceC1357d3.a<?, ?, ?> aVar) {
        aVar.mo3049a().mo7586v(InterfaceC1381j1.f6377h, 34);
        return aVar.mo3050b();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: N */
    public AbstractC1418s2 mo3011N(InterfaceC1420t0 interfaceC1420t0) {
        this.f100291s.m7454g(interfaceC1420t0);
        m95848V(C20298g0.m95767a(new Object[]{this.f100291s.m7462o()}));
        return m95855e().mo7360g().mo7364d(interfaceC1420t0).mo7361a();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: O */
    public AbstractC1418s2 mo3012O(AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        m95956l0((C1351c2) m95860j(), abstractC1418s2);
        return abstractC1418s2;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: P */
    public void mo3013P() {
        m95946c0();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: T */
    public void mo95846T(Rect rect) {
        super.mo95846T(rect);
        m95952h0();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m95947b0(C1398n2.b bVar, AbstractC1418s2 abstractC1418s2) {
        if (this.f100289q != null) {
            bVar.m7460m(this.f100292t, abstractC1418s2.mo7355b(), m95865p(), m95863n());
        }
        C1398n2.c cVar = this.f100296x;
        if (cVar != null) {
            cVar.m7473b();
        }
        C1398n2.c cVar2 = new C1398n2.c(new C1398n2.d() { // from class: y.o1
            @Override // p022b0.C1398n2.d
            /* JADX INFO: renamed from: a */
            public final void mo7472a(C1398n2 c1398n2, C1398n2.g gVar) {
                C20332p1.m95943Y(this.f100280a, c1398n2, gVar);
            }
        });
        this.f100296x = cVar2;
        bVar.m7464r(cVar2);
    }

    /* JADX INFO: renamed from: d0 */
    public final C1398n2.b m95948d0(C1351c2 c1351c2, AbstractC1418s2 abstractC1418s2) {
        C2082p.m8933a();
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g);
        final InterfaceC1368g0 interfaceC1368g0 = interfaceC1368g0M95857g;
        m95946c0();
        C18595i.m90009i(this.f100293u == null);
        Matrix matrixM95871v = m95871v();
        boolean zMo7302o = interfaceC1368g0.mo7302o();
        Rect rectM95949e0 = m95949e0(abstractC1418s2.mo7358e());
        Objects.requireNonNull(rectM95949e0);
        this.f100293u = new C15150n0(1, 34, abstractC1418s2, matrixM95871v, zMo7302o, rectM95949e0, m95867r(interfaceC1368g0, m95837C(interfaceC1368g0)), m95854d(), m95955k0(interfaceC1368g0));
        AbstractC20324n abstractC20324nM95861l = m95861l();
        if (abstractC20324nM95861l != null) {
            this.f100295w = new C15166v0(interfaceC1368g0, abstractC20324nM95861l.m95912a());
            this.f100293u.m78221e(new Runnable() { // from class: y.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f100234a.m95841G();
                }
            });
            AbstractC15844f abstractC15844fM81043j = AbstractC15844f.m81043j(this.f100293u);
            C15150n0 c15150n0 = this.f100295w.m78293j(C15166v0.b.m78296c(this.f100293u, Collections.singletonList(abstractC15844fM81043j))).get(abstractC15844fM81043j);
            Objects.requireNonNull(c15150n0);
            c15150n0.m78221e(new Runnable() { // from class: y.m1
                @Override // java.lang.Runnable
                public final void run() {
                    C20332p1 c20332p1 = this.f100242a;
                    c20332p1.m95950f0(c20332p1.f100293u, interfaceC1368g0);
                }
            });
            this.f100294v = c15150n0.m78227k(interfaceC1368g0);
            this.f100292t = this.f100293u.m78231o();
        } else {
            this.f100293u.m78221e(new Runnable() { // from class: y.l1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f100234a.m95841G();
                }
            });
            C20308i2 c20308i2M78227k = this.f100293u.m78227k(interfaceC1368g0);
            this.f100294v = c20308i2M78227k;
            this.f100292t = c20308i2M78227k.m95811m();
        }
        if (this.f100289q != null) {
            m95951g0();
        }
        C1398n2.b bVarM7447p = C1398n2.b.m7447p(c1351c2, abstractC1418s2.mo7358e());
        bVarM7447p.m7465s(abstractC1418s2.mo7356c());
        bVarM7447p.m7469w(c1351c2.m7250C());
        if (abstractC1418s2.mo7357d() != null) {
            bVarM7447p.m7454g(abstractC1418s2.mo7357d());
        }
        m95947b0(bVarM7447p, abstractC1418s2);
        return bVarM7447p;
    }

    /* JADX INFO: renamed from: e0 */
    public final Rect m95949e0(Size size) {
        if (m95835A() != null) {
            return m95835A();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m95950f0(C15150n0 c15150n0, InterfaceC1368g0 interfaceC1368g0) {
        C2082p.m8933a();
        if (interfaceC1368g0 == m95857g()) {
            c15150n0.m78238v();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m95951g0() {
        m95952h0();
        final c cVar = (c) C18595i.m90007g(this.f100289q);
        final C20308i2 c20308i2 = (C20308i2) C18595i.m90007g(this.f100294v);
        this.f100290r.execute(new Runnable() { // from class: y.n1
            @Override // java.lang.Runnable
            public final void run() {
                cVar.mo3186a(c20308i2);
            }
        });
    }

    /* JADX INFO: renamed from: h0 */
    public final void m95952h0() {
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        C15150n0 c15150n0 = this.f100293u;
        if (interfaceC1368g0M95857g == null || c15150n0 == null) {
            return;
        }
        c15150n0.m78242z(m95867r(interfaceC1368g0M95857g, m95837C(interfaceC1368g0M95857g)), m95854d());
    }

    /* JADX INFO: renamed from: i0 */
    public void m95953i0(Executor executor, c cVar) {
        C2082p.m8933a();
        if (cVar == null) {
            this.f100289q = null;
            m95840F();
            return;
        }
        this.f100289q = cVar;
        this.f100290r = executor;
        if (m95856f() != null) {
            m95956l0((C1351c2) m95860j(), m95855e());
            m95841G();
        }
        m95839E();
    }

    /* JADX INFO: renamed from: j0 */
    public void m95954j0(c cVar) {
        m95953i0(f100288z, cVar);
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: k */
    public InterfaceC1357d3<?> mo3020k(boolean z10, InterfaceC1362e3 interfaceC1362e3) {
        b bVar = f100287y;
        InterfaceC1420t0 interfaceC1420t0Mo7273a = interfaceC1362e3.mo7273a(bVar.m95968a().mo7255O(), 1);
        if (z10) {
            interfaceC1420t0Mo7273a = InterfaceC1420t0.m7580z(interfaceC1420t0Mo7273a, bVar.m95968a());
        }
        if (interfaceC1420t0Mo7273a == null) {
            return null;
        }
        return mo3035z(interfaceC1420t0Mo7273a).mo3050b();
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m95955k0(InterfaceC1368g0 interfaceC1368g0) {
        return interfaceC1368g0.mo7302o() && m95837C(interfaceC1368g0);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m95956l0(C1351c2 c1351c2, AbstractC1418s2 abstractC1418s2) {
        C1398n2.b bVarM95948d0 = m95948d0(c1351c2, abstractC1418s2);
        this.f100291s = bVarM95948d0;
        m95848V(C20298g0.m95767a(new Object[]{bVarM95948d0.m7462o()}));
    }

    public String toString() {
        return "Preview:" + m95864o();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: x */
    public Set<Integer> mo3032x() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: z */
    public InterfaceC1357d3.a<?, ?, ?> mo3035z(InterfaceC1420t0 interfaceC1420t0) {
        return a.m95957d(interfaceC1420t0);
    }

    /* JADX INFO: renamed from: y.p1$a */
    public static final class a implements InterfaceC1357d3.a<C20332p1, C1351c2, a> {

        /* JADX INFO: renamed from: a */
        public final C1425u1 f100297a;

        public a(C1425u1 c1425u1) {
            this.f100297a = c1425u1;
            Class cls = (Class) c1425u1.mo7353h(InterfaceC13467m.f75434G, null);
            if (cls != null && !cls.equals(C20332p1.class)) {
                C18113c0.m88308a("Invalid target class configuration for ", this, ": ", cls);
                throw null;
            }
            m95960f(InterfaceC1362e3.b.PREVIEW);
            m95965k(C20332p1.class);
            InterfaceC1420t0.a<Integer> aVar = InterfaceC1385k1.f6388m;
            if (((Integer) c1425u1.mo7353h(aVar, -1)).intValue() == -1) {
                c1425u1.mo7586v(aVar, 2);
            }
        }

        /* JADX INFO: renamed from: d */
        public static a m95957d(InterfaceC1420t0 interfaceC1420t0) {
            return new a(C1425u1.m7594c0(interfaceC1420t0));
        }

        @Override // p742y.InterfaceC20290e0
        /* JADX INFO: renamed from: a */
        public InterfaceC1421t1 mo3049a() {
            return this.f100297a;
        }

        /* JADX INFO: renamed from: c */
        public C20332p1 m95958c() {
            C1351c2 c1351c2Mo3050b = mo3050b();
            InterfaceC1385k1.m7381k(c1351c2Mo3050b);
            return new C20332p1(c1351c2Mo3050b);
        }

        @Override // p022b0.InterfaceC1357d3.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C1351c2 mo3050b() {
            return new C1351c2(C1445z1.m7646a0(this.f100297a));
        }

        /* JADX INFO: renamed from: f */
        public a m95960f(InterfaceC1362e3.b bVar) {
            mo3049a().mo7586v(InterfaceC1357d3.f6276B, bVar);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public a m95961g(C20286d0 c20286d0) {
            mo3049a().mo7586v(InterfaceC1381j1.f6378i, c20286d0);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public a m95962h(C16373c c16373c) {
            mo3049a().mo7586v(InterfaceC1385k1.f6393r, c16373c);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public a m95963i(int i10) {
            mo3049a().mo7586v(InterfaceC1357d3.f6283x, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: j */
        public a m95964j(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            mo3049a().mo7586v(InterfaceC1385k1.f6385j, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: k */
        public a m95965k(Class<C20332p1> cls) {
            mo3049a().mo7586v(InterfaceC13467m.f75434G, cls);
            if (mo3049a().mo7353h(InterfaceC13467m.f75433F, null) == null) {
                m95966l(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: l */
        public a m95966l(String str) {
            mo3049a().mo7586v(InterfaceC13467m.f75433F, str);
            return this;
        }

        /* JADX INFO: renamed from: m */
        public a m95967m(int i10) {
            mo3049a().mo7586v(InterfaceC1385k1.f6386k, Integer.valueOf(i10));
            mo3049a().mo7586v(InterfaceC1385k1.f6387l, Integer.valueOf(i10));
            return this;
        }

        public a() {
            this(C1425u1.m7593b0());
        }
    }
}
