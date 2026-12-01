package p502o0;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Log;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p022b0.AbstractC1418s2;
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
import p038c0.C2083q;
import p293e0.C13238n;
import p425k0.C15150n0;
import p425k0.C15161t;
import p425k0.C15166v0;
import p446l0.AbstractC15591d;
import p446l0.C15602o;
import p446l0.C15605r;
import p469m0.AbstractC15844f;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p742y.AbstractC20312j2;
import p742y.AbstractC20324n;
import p742y.C20298g0;
import p742y.C20299g1;

/* JADX INFO: renamed from: o0.f */
/* JADX INFO: loaded from: classes.dex */
public class C16627f extends AbstractC20312j2 {

    /* JADX INFO: renamed from: A */
    public C15150n0 f86445A;

    /* JADX INFO: renamed from: B */
    public C1398n2.b f86446B;

    /* JADX INFO: renamed from: C */
    public C1398n2.b f86447C;

    /* JADX INFO: renamed from: D */
    public C1398n2.c f86448D;

    /* JADX INFO: renamed from: q */
    public final C16629h f86449q;

    /* JADX INFO: renamed from: r */
    public final C16631j f86450r;

    /* JADX INFO: renamed from: s */
    public final C20299g1 f86451s;

    /* JADX INFO: renamed from: t */
    public final C20299g1 f86452t;

    /* JADX INFO: renamed from: u */
    public C15166v0 f86453u;

    /* JADX INFO: renamed from: v */
    public C15166v0 f86454v;

    /* JADX INFO: renamed from: w */
    public C15605r f86455w;

    /* JADX INFO: renamed from: x */
    public C15150n0 f86456x;

    /* JADX INFO: renamed from: y */
    public C15150n0 f86457y;

    /* JADX INFO: renamed from: z */
    public C15150n0 f86458z;

    /* JADX INFO: renamed from: o0.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceFutureC16850n<Void> mo83350a(int i10, int i11);
    }

    public C16627f(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, C20299g1 c20299g1, C20299g1 c20299g2, Set<AbstractC20312j2> set, InterfaceC1362e3 interfaceC1362e3) {
        super(m83357l0(set));
        this.f86449q = m83357l0(set);
        this.f86451s = c20299g1;
        this.f86452t = c20299g2;
        this.f86450r = new C16631j(interfaceC1368g0, interfaceC1368g1, set, interfaceC1362e3, new a() { // from class: o0.d
            @Override // p502o0.C16627f.a
            /* JADX INFO: renamed from: a */
            public final InterfaceFutureC16850n mo83350a(int i10, int i11) {
                return C16627f.m83352Z(this.f86438a, i10, i11);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ void m83351Y(C16627f c16627f, String str, String str2, InterfaceC1357d3 interfaceC1357d3, AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3, C1398n2 c1398n2, C1398n2.g gVar) {
        if (c16627f.m95857g() == null) {
            return;
        }
        c16627f.m83353b0();
        c16627f.m95848V(c16627f.m83361c0(str, str2, interfaceC1357d3, abstractC1418s2, abstractC1418s3));
        c16627f.m95841G();
        c16627f.f86450r.m83399J();
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ InterfaceFutureC16850n m83352Z(C16627f c16627f, int i10, int i11) {
        C15166v0 c15166v0 = c16627f.f86454v;
        return c15166v0 != null ? c15166v0.m78288e().mo78258a(i10, i11) : C13238n.m71007n(new Exception("Failed to take picture: pipeline is not ready."));
    }

    /* JADX INFO: renamed from: b0 */
    private void m83353b0() {
        C1398n2.c cVar = this.f86448D;
        if (cVar != null) {
            cVar.m7473b();
            this.f86448D = null;
        }
        C15150n0 c15150n0 = this.f86456x;
        if (c15150n0 != null) {
            c15150n0.m78225i();
            this.f86456x = null;
        }
        C15150n0 c15150n1 = this.f86457y;
        if (c15150n1 != null) {
            c15150n1.m78225i();
            this.f86457y = null;
        }
        C15150n0 c15150n2 = this.f86458z;
        if (c15150n2 != null) {
            c15150n2.m78225i();
            this.f86458z = null;
        }
        C15150n0 c15150n3 = this.f86445A;
        if (c15150n3 != null) {
            c15150n3.m78225i();
            this.f86445A = null;
        }
        C15166v0 c15166v0 = this.f86454v;
        if (c15166v0 != null) {
            c15166v0.m78289f();
            this.f86454v = null;
        }
        C15605r c15605r = this.f86455w;
        if (c15605r != null) {
            c15605r.m80110d();
            this.f86455w = null;
        }
        C15166v0 c15166v1 = this.f86453u;
        if (c15166v1 != null) {
            c15166v1.m78289f();
            this.f86453u = null;
        }
    }

    /* JADX INFO: renamed from: g0 */
    public static List<InterfaceC1362e3.b> m83354g0(AbstractC20312j2 abstractC20312j2) {
        ArrayList arrayList = new ArrayList();
        if (!m83358r0(abstractC20312j2)) {
            arrayList.add(abstractC20312j2.m95860j().mo7255O());
            return arrayList;
        }
        Iterator<AbstractC20312j2> it = ((C16627f) abstractC20312j2).m83365i0().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m95860j().mo7255O());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h0 */
    public static int m83355h0(AbstractC20312j2 abstractC20312j2) {
        return abstractC20312j2.m95860j().m7253K().m7446p();
    }

    /* JADX INFO: renamed from: j0 */
    private Rect m83356j0(Size size) {
        return m95835A() != null ? m95835A() : new Rect(0, 0, size.getWidth(), size.getHeight());
    }

    /* JADX INFO: renamed from: l0 */
    public static C16629h m83357l0(Set<AbstractC20312j2> set) {
        InterfaceC1421t1 interfaceC1421t1Mo3049a = new C16628g().mo3049a();
        interfaceC1421t1Mo3049a.mo7586v(InterfaceC1381j1.f6377h, 34);
        ArrayList arrayList = new ArrayList();
        for (AbstractC20312j2 abstractC20312j2 : set) {
            if (abstractC20312j2.m95860j().mo7350e(InterfaceC1357d3.f6276B)) {
                arrayList.add(abstractC20312j2.m95860j().mo7255O());
            } else {
                Log.e("StreamSharing", "A child does not have capture type.");
            }
        }
        interfaceC1421t1Mo3049a.mo7586v(C16629h.f86460J, arrayList);
        interfaceC1421t1Mo3049a.mo7586v(InterfaceC1385k1.f6388m, 2);
        return new C16629h(C1445z1.m7646a0(interfaceC1421t1Mo3049a));
    }

    /* JADX INFO: renamed from: r0 */
    public static boolean m83358r0(AbstractC20312j2 abstractC20312j2) {
        return abstractC20312j2 instanceof C16627f;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: I */
    public void mo3007I() {
        super.mo3007I();
        this.f86450r.m83402r();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: K */
    public InterfaceC1357d3<?> mo3009K(InterfaceC1364f0 interfaceC1364f0, InterfaceC1357d3.a<?, ?, ?> aVar) {
        this.f86450r.m83396G(aVar.mo3049a());
        return aVar.mo3050b();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: L */
    public void mo83359L() {
        super.mo83359L();
        this.f86450r.m83397H();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: M */
    public void mo3010M() {
        super.mo3010M();
        this.f86450r.m83398I();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: N */
    public AbstractC1418s2 mo3011N(InterfaceC1420t0 interfaceC1420t0) {
        this.f86446B.m7454g(interfaceC1420t0);
        m95848V(C20298g0.m95767a(new Object[]{this.f86446B.m7462o()}));
        return m95855e().mo7360g().mo7364d(interfaceC1420t0).mo7361a();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: O */
    public AbstractC1418s2 mo3012O(AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        m95848V(m83361c0(m95859i(), m95869t(), m95860j(), abstractC1418s2, abstractC1418s3));
        m95839E();
        return abstractC1418s2;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: P */
    public void mo3013P() {
        super.mo3013P();
        m83353b0();
        this.f86450r.m83401N();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m83360a0(C1398n2.b bVar, final String str, final String str2, final InterfaceC1357d3<?> interfaceC1357d3, final AbstractC1418s2 abstractC1418s2, final AbstractC1418s2 abstractC1418s3) {
        C1398n2.c cVar = this.f86448D;
        if (cVar != null) {
            cVar.m7473b();
        }
        C1398n2.c cVar2 = new C1398n2.c(new C1398n2.d() { // from class: o0.e
            @Override // p022b0.C1398n2.d
            /* JADX INFO: renamed from: a */
            public final void mo7472a(C1398n2 c1398n2, C1398n2.g gVar) {
                C16627f.m83351Y(this.f86439a, str, str2, interfaceC1357d3, abstractC1418s2, abstractC1418s3, c1398n2, gVar);
            }
        });
        this.f86448D = cVar2;
        bVar.m7464r(cVar2);
    }

    /* JADX INFO: renamed from: c0 */
    public final List<C1398n2> m83361c0(String str, String str2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        C2082p.m8933a();
        if (abstractC1418s3 != null) {
            m83362d0(str, str2, interfaceC1357d3, abstractC1418s2, abstractC1418s3);
            m83363e0(str, str2, interfaceC1357d3, abstractC1418s2, abstractC1418s3);
            this.f86455w = m83367m0(m95857g(), m95868s(), abstractC1418s2, this.f86451s, this.f86452t);
            Map<AbstractC20312j2, AbstractC15591d> mapM83392B = this.f86450r.m83392B(this.f86458z, this.f86445A, m95873y(), m95835A() != null);
            C15605r.c cVarM80113g = this.f86455w.m80113g(C15605r.b.m80116d(this.f86458z, this.f86445A, new ArrayList(mapM83392B.values())));
            HashMap map = new HashMap();
            for (Map.Entry<AbstractC20312j2, AbstractC15591d> entry : mapM83392B.entrySet()) {
                map.put(entry.getKey(), cVarM80113g.get(entry.getValue()));
            }
            this.f86450r.m83400L(map);
            return C20298g0.m95767a(new Object[]{this.f86446B.m7462o(), this.f86447C.m7462o()});
        }
        m83362d0(str, str2, interfaceC1357d3, abstractC1418s2, null);
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g);
        this.f86454v = m83371q0(interfaceC1368g0M95857g, abstractC1418s2);
        Map<AbstractC20312j2, AbstractC15844f> mapM83391A = this.f86450r.m83391A(this.f86458z, m95873y(), m95835A() != null);
        C15166v0.c cVarM78293j = this.f86454v.m78293j(C15166v0.b.m78296c(this.f86458z, new ArrayList(mapM83391A.values())));
        HashMap map2 = new HashMap();
        for (Map.Entry<AbstractC20312j2, AbstractC15844f> entry2 : mapM83391A.entrySet()) {
            map2.put(entry2.getKey(), cVarM78293j.get(entry2.getValue()));
        }
        this.f86450r.m83400L(map2);
        return C20298g0.m95767a(new Object[]{this.f86446B.m7462o()});
    }

    /* JADX INFO: renamed from: d0 */
    public final void m83362d0(String str, String str2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        Matrix matrixM95871v = m95871v();
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g);
        boolean zMo7302o = interfaceC1368g0M95857g.mo7302o();
        Rect rectM83356j0 = m83356j0(abstractC1418s2.mo7358e());
        Objects.requireNonNull(rectM83356j0);
        InterfaceC1368g0 interfaceC1368g0M95857g2 = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g2);
        int iM95866q = m95866q(interfaceC1368g0M95857g2);
        InterfaceC1368g0 interfaceC1368g0M95857g3 = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g3);
        C15150n0 c15150n0 = new C15150n0(3, 34, abstractC1418s2, matrixM95871v, zMo7302o, rectM83356j0, iM95866q, -1, m95837C(interfaceC1368g0M95857g3));
        this.f86456x = c15150n0;
        InterfaceC1368g0 interfaceC1368g0M95857g4 = m95857g();
        Objects.requireNonNull(interfaceC1368g0M95857g4);
        this.f86458z = m83370p0(c15150n0, interfaceC1368g0M95857g4);
        C1398n2.b bVarM83364f0 = m83364f0(this.f86456x, interfaceC1357d3, abstractC1418s2);
        this.f86446B = bVarM83364f0;
        m83360a0(bVarM83364f0, str, str2, interfaceC1357d3, abstractC1418s2, abstractC1418s3);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m83363e0(String str, String str2, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        Matrix matrixM95871v = m95871v();
        InterfaceC1368g0 interfaceC1368g0M95868s = m95868s();
        Objects.requireNonNull(interfaceC1368g0M95868s);
        boolean zMo7302o = interfaceC1368g0M95868s.mo7302o();
        Rect rectM83356j0 = m83356j0(abstractC1418s3.mo7358e());
        Objects.requireNonNull(rectM83356j0);
        InterfaceC1368g0 interfaceC1368g0M95868s2 = m95868s();
        Objects.requireNonNull(interfaceC1368g0M95868s2);
        int iM95866q = m95866q(interfaceC1368g0M95868s2);
        InterfaceC1368g0 interfaceC1368g0M95868s3 = m95868s();
        Objects.requireNonNull(interfaceC1368g0M95868s3);
        C15150n0 c15150n0 = new C15150n0(3, 34, abstractC1418s3, matrixM95871v, zMo7302o, rectM83356j0, iM95866q, -1, m95837C(interfaceC1368g0M95868s3));
        this.f86457y = c15150n0;
        InterfaceC1368g0 interfaceC1368g0M95868s4 = m95868s();
        Objects.requireNonNull(interfaceC1368g0M95868s4);
        this.f86445A = m83370p0(c15150n0, interfaceC1368g0M95868s4);
        C1398n2.b bVarM83364f0 = m83364f0(this.f86457y, interfaceC1357d3, abstractC1418s3);
        this.f86447C = bVarM83364f0;
        m83360a0(bVarM83364f0, str, str2, interfaceC1357d3, abstractC1418s2, abstractC1418s3);
    }

    /* JADX INFO: renamed from: f0 */
    public final C1398n2.b m83364f0(C15150n0 c15150n0, InterfaceC1357d3<?> interfaceC1357d3, AbstractC1418s2 abstractC1418s2) {
        C1398n2.b bVarM7447p = C1398n2.b.m7447p(interfaceC1357d3, abstractC1418s2.mo7358e());
        m83373t0(bVarM7447p);
        m83372s0(abstractC1418s2.mo7358e(), bVarM7447p);
        bVarM7447p.m7460m(c15150n0.m78231o(), abstractC1418s2.mo7355b(), null, -1);
        bVarM7447p.m7457j(this.f86450r.m83393D());
        if (abstractC1418s2.mo7357d() != null) {
            bVarM7447p.m7454g(abstractC1418s2.mo7357d());
        }
        return bVarM7447p;
    }

    /* JADX INFO: renamed from: i0 */
    public Set<AbstractC20312j2> m83365i0() {
        return this.f86450r.m83406z();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: k */
    public InterfaceC1357d3<?> mo3020k(boolean z10, InterfaceC1362e3 interfaceC1362e3) {
        InterfaceC1420t0 interfaceC1420t0Mo7273a = interfaceC1362e3.mo7273a(this.f86449q.mo7255O(), 1);
        if (z10) {
            interfaceC1420t0Mo7273a = InterfaceC1420t0.m7580z(interfaceC1420t0Mo7273a, this.f86449q.mo7186q());
        }
        if (interfaceC1420t0Mo7273a == null) {
            return null;
        }
        return mo3035z(interfaceC1420t0Mo7273a).mo3050b();
    }

    /* JADX INFO: renamed from: k0 */
    public final Rect m83366k0(C15150n0 c15150n0) {
        return ((AbstractC20324n) C18595i.m90007g(m95861l())).m95919h() == 1 ? C2083q.m8952p(c15150n0.m78235s().mo7358e()) : c15150n0.m78230n();
    }

    /* JADX INFO: renamed from: m0 */
    public final C15605r m83367m0(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, AbstractC1418s2 abstractC1418s2, C20299g1 c20299g1, C20299g1 c20299g2) {
        return new C15605r(interfaceC1368g0, interfaceC1368g1, C15602o.a.m80106a(abstractC1418s2.mo7355b(), c20299g1, c20299g2));
    }

    /* JADX INFO: renamed from: n0 */
    public final boolean m83368n0() {
        if (((AbstractC20324n) C18595i.m90007g(m95861l())).m95919h() == 1) {
            InterfaceC1368g0 interfaceC1368g0 = (InterfaceC1368g0) C18595i.m90007g(m95857g());
            if (interfaceC1368g0.m7300m() && interfaceC1368g0.mo7302o()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    public final int m83369o0() {
        if (((AbstractC20324n) C18595i.m90007g(m95861l())).m95919h() == 1) {
            return m95866q((InterfaceC1368g0) C18595i.m90007g(m95857g()));
        }
        return 0;
    }

    /* JADX INFO: renamed from: p0 */
    public final C15150n0 m83370p0(C15150n0 c15150n0, InterfaceC1368g0 interfaceC1368g0) {
        if (m95861l() == null || m95861l().m95919h() == 2 || m95861l().m95916e() == 1) {
            return c15150n0;
        }
        this.f86453u = new C15166v0(interfaceC1368g0, m95861l().m95912a());
        int iM83369o0 = m83369o0();
        Rect rectM83366k0 = m83366k0(c15150n0);
        AbstractC15844f abstractC15844fM81042i = AbstractC15844f.m81042i(c15150n0.m78236t(), c15150n0.m78232p(), rectM83366k0, C2083q.m8942f(rectM83366k0, iM83369o0), iM83369o0, m83368n0(), true);
        C15150n0 c15150n1 = this.f86453u.m78293j(C15166v0.b.m78296c(c15150n0, Collections.singletonList(abstractC15844fM81042i))).get(abstractC15844fM81042i);
        Objects.requireNonNull(c15150n1);
        return c15150n1;
    }

    /* JADX INFO: renamed from: q0 */
    public final C15166v0 m83371q0(InterfaceC1368g0 interfaceC1368g0, AbstractC1418s2 abstractC1418s2) {
        if (m95861l() == null || m95861l().m95916e() != 1) {
            return new C15166v0(interfaceC1368g0, C15161t.a.m78281a(abstractC1418s2.mo7355b()));
        }
        C15166v0 c15166v0 = new C15166v0(interfaceC1368g0, m95861l().m95912a());
        this.f86453u = c15166v0;
        return c15166v0;
    }

    /* JADX INFO: renamed from: s0 */
    public final void m83372s0(Size size, C1398n2.b bVar) {
        Iterator<AbstractC20312j2> it = m83365i0().iterator();
        while (it.hasNext()) {
            C1398n2 c1398n2M7462o = C1398n2.b.m7447p(it.next().m95860j(), size).m7462o();
            bVar.m7450c(c1398n2M7462o.m7440j());
            bVar.m7448a(c1398n2M7462o.m7444n());
            bVar.m7451d(c1398n2M7462o.m7442l());
            bVar.m7449b(c1398n2M7462o.m7434c());
            bVar.m7454g(c1398n2M7462o.m7436f());
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m83373t0(C1398n2.b bVar) {
        Iterator<AbstractC20312j2> it = m83365i0().iterator();
        int iM7433e = -1;
        while (it.hasNext()) {
            iM7433e = C1398n2.m7433e(iM7433e, m83355h0(it.next()));
        }
        if (iM7433e != -1) {
            bVar.m7470x(iM7433e);
        }
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: x */
    public Set<Integer> mo3032x() {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        return hashSet;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: z */
    public InterfaceC1357d3.a<?, ?, ?> mo3035z(InterfaceC1420t0 interfaceC1420t0) {
        return new C16628g(C1425u1.m7594c0(interfaceC1420t0));
    }
}
