package p502o0;

import android.graphics.Rect;
import android.util.Pair;
import android.util.Size;
import androidx.camera.core.ImageCapture;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import p022b0.AbstractC1391m;
import p022b0.AbstractC1440y0;
import p022b0.C1398n2;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1381j1;
import p022b0.InterfaceC1385k1;
import p022b0.InterfaceC1421t1;
import p022b0.InterfaceC1431w;
import p038c0.C2082p;
import p038c0.C2083q;
import p425k0.C15150n0;
import p446l0.AbstractC15591d;
import p469m0.AbstractC15844f;
import p490n6.C16412h0;
import p630t1.C18595i;
import p742y.AbstractC20312j2;
import p742y.C20286d0;
import p742y.C20332p1;

/* JADX INFO: renamed from: o0.j */
/* JADX INFO: loaded from: classes.dex */
public class C16631j implements AbstractC20312j2.b {

    /* JADX INFO: renamed from: a */
    public final Set<AbstractC20312j2> f86466a;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1362e3 f86470e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1368g0 f86471f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC1368g0 f86472g;

    /* JADX INFO: renamed from: i */
    public final Set<InterfaceC1357d3<?>> f86474i;

    /* JADX INFO: renamed from: j */
    public final Map<AbstractC20312j2, InterfaceC1357d3<?>> f86475j;

    /* JADX INFO: renamed from: k */
    public final C16623b f86476k;

    /* JADX INFO: renamed from: l */
    public C16623b f86477l;

    /* JADX INFO: renamed from: b */
    public final Map<AbstractC20312j2, C15150n0> f86467b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final Map<AbstractC20312j2, C16630i> f86468c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final Map<AbstractC20312j2, Boolean> f86469d = new HashMap();

    /* JADX INFO: renamed from: h */
    public final AbstractC1391m f86473h = m83404t();

    /* JADX INFO: renamed from: o0.j$a */
    public class a extends AbstractC1391m {
        public a() {
        }

        @Override // p022b0.AbstractC1391m
        /* JADX INFO: renamed from: b */
        public void mo3109b(int i10, InterfaceC1431w interfaceC1431w) {
            super.mo3109b(i10, interfaceC1431w);
            Iterator<AbstractC20312j2> it = C16631j.this.f86466a.iterator();
            while (it.hasNext()) {
                C16631j.m83385K(interfaceC1431w, it.next().m95872w(), i10);
            }
        }
    }

    public C16631j(InterfaceC1368g0 interfaceC1368g0, InterfaceC1368g0 interfaceC1368g1, Set<AbstractC20312j2> set, InterfaceC1362e3 interfaceC1362e3, C16627f.a aVar) {
        this.f86471f = interfaceC1368g0;
        this.f86472g = interfaceC1368g1;
        this.f86470e = interfaceC1362e3;
        this.f86466a = set;
        Map<AbstractC20312j2, InterfaceC1357d3<?>> mapM83386M = m83386M(interfaceC1368g0, set, interfaceC1362e3);
        this.f86475j = mapM83386M;
        HashSet hashSet = new HashSet(mapM83386M.values());
        this.f86474i = hashSet;
        this.f86476k = new C16623b(interfaceC1368g0, hashSet);
        if (interfaceC1368g1 != null) {
            this.f86477l = new C16623b(interfaceC1368g1, hashSet);
        }
        for (AbstractC20312j2 abstractC20312j2 : set) {
            this.f86469d.put(abstractC20312j2, Boolean.FALSE);
            this.f86468c.put(abstractC20312j2, new C16630i(interfaceC1368g0, this, aVar));
        }
    }

    /* JADX INFO: renamed from: C */
    public static int m83384C(Set<InterfaceC1357d3<?>> set) {
        Iterator<InterfaceC1357d3<?>> it = set.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().m7249A(0));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: K */
    public static void m83385K(InterfaceC1431w interfaceC1431w, C1398n2 c1398n2, int i10) {
        Iterator<AbstractC1391m> it = c1398n2.m7440j().iterator();
        while (it.hasNext()) {
            it.next().mo3109b(i10, new C16632k(c1398n2.m7441k().m7523j(), interfaceC1431w));
        }
    }

    /* JADX INFO: renamed from: M */
    public static Map<AbstractC20312j2, InterfaceC1357d3<?>> m83386M(InterfaceC1368g0 interfaceC1368g0, Set<AbstractC20312j2> set, InterfaceC1362e3 interfaceC1362e3) {
        HashMap map = new HashMap();
        for (AbstractC20312j2 abstractC20312j2 : set) {
            map.put(abstractC20312j2, abstractC20312j2.m95838D(interfaceC1368g0.mo7299k(), null, abstractC20312j2.mo3020k(true, interfaceC1362e3)));
        }
        return map;
    }

    /* JADX INFO: renamed from: u */
    public static void m83387u(C15150n0 c15150n0, AbstractC1440y0 abstractC1440y0, C1398n2 c1398n2) {
        c15150n0.m78238v();
        try {
            c15150n0.m78241y(abstractC1440y0);
        } catch (AbstractC1440y0.a unused) {
            if (c1398n2.m7435d() != null) {
                c1398n2.m7435d().mo7472a(c1398n2, C1398n2.g.SESSION_ERROR_SURFACE_NEEDS_RESET);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static int m83388v(AbstractC20312j2 abstractC20312j2) {
        return abstractC20312j2 instanceof ImageCapture ? 256 : 34;
    }

    /* JADX INFO: renamed from: x */
    public static AbstractC1440y0 m83389x(AbstractC20312j2 abstractC20312j2) {
        List<AbstractC1440y0> listM7445o = abstractC20312j2 instanceof ImageCapture ? abstractC20312j2.m95872w().m7445o() : abstractC20312j2.m95872w().m7441k().m7522i();
        C18595i.m90009i(listM7445o.size() <= 1);
        if (listM7445o.size() == 1) {
            return listM7445o.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static int m83390y(AbstractC20312j2 abstractC20312j2) {
        if (abstractC20312j2 instanceof C20332p1) {
            return 1;
        }
        return abstractC20312j2 instanceof ImageCapture ? 4 : 2;
    }

    /* JADX INFO: renamed from: A */
    public Map<AbstractC20312j2, AbstractC15844f> m83391A(C15150n0 c15150n0, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (AbstractC20312j2 abstractC20312j2 : this.f86466a) {
            C15150n0 c15150n1 = c15150n0;
            map.put(abstractC20312j2, m83403s(abstractC20312j2, this.f86476k, this.f86471f, c15150n1, i10, z10));
            c15150n0 = c15150n1;
        }
        return map;
    }

    /* JADX INFO: renamed from: B */
    public Map<AbstractC20312j2, AbstractC15591d> m83392B(C15150n0 c15150n0, C15150n0 c15150n1, int i10, boolean z10) {
        HashMap map = new HashMap();
        for (AbstractC20312j2 abstractC20312j2 : this.f86466a) {
            C15150n0 c15150n2 = c15150n0;
            int i11 = i10;
            boolean z11 = z10;
            AbstractC15844f abstractC15844fM83403s = m83403s(abstractC20312j2, this.f86476k, this.f86471f, c15150n2, i11, z11);
            C16623b c16623b = this.f86477l;
            InterfaceC1368g0 interfaceC1368g0 = this.f86472g;
            Objects.requireNonNull(interfaceC1368g0);
            C15150n0 c15150n3 = c15150n1;
            map.put(abstractC20312j2, AbstractC15591d.m80092c(abstractC15844fM83403s, m83403s(abstractC20312j2, c16623b, interfaceC1368g0, c15150n3, i11, z11)));
            c15150n0 = c15150n2;
            c15150n1 = c15150n3;
            i10 = i11;
            z10 = z11;
        }
        return map;
    }

    /* JADX INFO: renamed from: D */
    public AbstractC1391m m83393D() {
        return this.f86473h;
    }

    /* JADX INFO: renamed from: E */
    public final C15150n0 m83394E(AbstractC20312j2 abstractC20312j2) {
        C15150n0 c15150n0 = this.f86467b.get(abstractC20312j2);
        Objects.requireNonNull(c15150n0);
        return c15150n0;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m83395F(AbstractC20312j2 abstractC20312j2) {
        Boolean bool = this.f86469d.get(abstractC20312j2);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    /* JADX INFO: renamed from: G */
    public void m83396G(InterfaceC1421t1 interfaceC1421t1) {
        interfaceC1421t1.mo7586v(InterfaceC1385k1.f6394s, this.f86476k.m83341o(interfaceC1421t1));
        interfaceC1421t1.mo7586v(InterfaceC1357d3.f6283x, Integer.valueOf(m83384C(this.f86474i)));
        C20286d0 c20286d0M83307d = C16622a.m83307d(this.f86474i);
        if (c20286d0M83307d == null) {
            C16412h0.m82600a("Failed to merge child dynamic ranges, can not find a dynamic range that satisfies all children.");
            return;
        }
        interfaceC1421t1.mo7586v(InterfaceC1381j1.f6378i, c20286d0M83307d);
        for (AbstractC20312j2 abstractC20312j2 : this.f86466a) {
            if (abstractC20312j2.m95860j().m7259w() != 0) {
                interfaceC1421t1.mo7586v(InterfaceC1357d3.f6278D, Integer.valueOf(abstractC20312j2.m95860j().m7259w()));
            }
            if (abstractC20312j2.m95860j().m7250C() != 0) {
                interfaceC1421t1.mo7586v(InterfaceC1357d3.f6277C, Integer.valueOf(abstractC20312j2.m95860j().m7250C()));
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public void m83397H() {
        for (AbstractC20312j2 abstractC20312j2 : this.f86466a) {
            abstractC20312j2.mo83359L();
            abstractC20312j2.mo3008J();
        }
    }

    /* JADX INFO: renamed from: I */
    public void m83398I() {
        Iterator<AbstractC20312j2> it = this.f86466a.iterator();
        while (it.hasNext()) {
            it.next().mo3010M();
        }
    }

    /* JADX INFO: renamed from: J */
    public void m83399J() {
        C2082p.m8933a();
        Iterator<AbstractC20312j2> it = this.f86466a.iterator();
        while (it.hasNext()) {
            mo83380d(it.next());
        }
    }

    /* JADX INFO: renamed from: L */
    public void m83400L(Map<AbstractC20312j2, C15150n0> map) {
        this.f86467b.clear();
        this.f86467b.putAll(map);
        for (Map.Entry<AbstractC20312j2, C15150n0> entry : this.f86467b.entrySet()) {
            AbstractC20312j2 key = entry.getKey();
            C15150n0 value = entry.getValue();
            key.mo95846T(value.m78230n());
            key.mo95845S(value.m78234r());
            key.m95849W(value.m78235s(), null);
            key.m95842H();
        }
    }

    /* JADX INFO: renamed from: N */
    public void m83401N() {
        for (AbstractC20312j2 abstractC20312j2 : this.f86466a) {
            C16630i c16630i = this.f86468c.get(abstractC20312j2);
            Objects.requireNonNull(c16630i);
            abstractC20312j2.m95847U(c16630i);
        }
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: c */
    public void mo83379c(AbstractC20312j2 abstractC20312j2) {
        C2082p.m8933a();
        if (m83395F(abstractC20312j2)) {
            this.f86469d.put(abstractC20312j2, Boolean.FALSE);
            m83394E(abstractC20312j2).m78229m();
        }
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: d */
    public void mo83380d(AbstractC20312j2 abstractC20312j2) {
        AbstractC1440y0 abstractC1440y0M83389x;
        C2082p.m8933a();
        C15150n0 c15150n0M83394E = m83394E(abstractC20312j2);
        if (m83395F(abstractC20312j2) && (abstractC1440y0M83389x = m83389x(abstractC20312j2)) != null) {
            m83387u(c15150n0M83394E, abstractC1440y0M83389x, abstractC20312j2.m95872w());
        }
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: l */
    public void mo83381l(AbstractC20312j2 abstractC20312j2) {
        C2082p.m8933a();
        if (m83395F(abstractC20312j2)) {
            C15150n0 c15150n0M83394E = m83394E(abstractC20312j2);
            AbstractC1440y0 abstractC1440y0M83389x = m83389x(abstractC20312j2);
            if (abstractC1440y0M83389x != null) {
                m83387u(c15150n0M83394E, abstractC1440y0M83389x, abstractC20312j2.m95872w());
            } else {
                c15150n0M83394E.m78229m();
            }
        }
    }

    @Override // p742y.AbstractC20312j2.b
    /* JADX INFO: renamed from: q */
    public void mo83382q(AbstractC20312j2 abstractC20312j2) {
        C2082p.m8933a();
        if (m83395F(abstractC20312j2)) {
            return;
        }
        this.f86469d.put(abstractC20312j2, Boolean.TRUE);
        AbstractC1440y0 abstractC1440y0M83389x = m83389x(abstractC20312j2);
        if (abstractC1440y0M83389x != null) {
            m83387u(m83394E(abstractC20312j2), abstractC1440y0M83389x, abstractC20312j2.m95872w());
        }
    }

    /* JADX INFO: renamed from: r */
    public void m83402r() {
        for (AbstractC20312j2 abstractC20312j2 : this.f86466a) {
            C16630i c16630i = this.f86468c.get(abstractC20312j2);
            Objects.requireNonNull(c16630i);
            abstractC20312j2.m95852b(c16630i, null, null, abstractC20312j2.mo3020k(true, this.f86470e));
        }
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC15844f m83403s(AbstractC20312j2 abstractC20312j2, C16623b c16623b, InterfaceC1368g0 interfaceC1368g0, C15150n0 c15150n0, int i10, boolean z10) {
        int iMo7286j = interfaceC1368g0.mo7292b().mo7286j(i10);
        boolean zM8948l = C2083q.m8948l(c15150n0.m78234r());
        InterfaceC1357d3<?> interfaceC1357d3 = this.f86475j.get(abstractC20312j2);
        Objects.requireNonNull(interfaceC1357d3);
        Pair<Rect, Size> pairM83344s = c16623b.m83344s(interfaceC1357d3, c15150n0.m78230n(), C2083q.m8943g(c15150n0.m78234r()), z10);
        Rect rect = (Rect) pairM83344s.first;
        Size size = (Size) pairM83344s.second;
        int iM83405w = m83405w(abstractC20312j2, this.f86471f);
        C16630i c16630i = this.f86468c.get(abstractC20312j2);
        Objects.requireNonNull(c16630i);
        c16630i.m83383r(iM83405w);
        int iM8957u = C2083q.m8957u((c15150n0.m78233q() + iM83405w) - iMo7286j);
        return AbstractC15844f.m81041h(m83390y(abstractC20312j2), m83388v(abstractC20312j2), rect, C2083q.m8951o(size, iM8957u), iM8957u, abstractC20312j2.m95837C(interfaceC1368g0) ^ zM8948l);
    }

    /* JADX INFO: renamed from: t */
    public AbstractC1391m m83404t() {
        return new a();
    }

    /* JADX INFO: renamed from: w */
    public final int m83405w(AbstractC20312j2 abstractC20312j2, InterfaceC1368g0 interfaceC1368g0) {
        return interfaceC1368g0.mo7292b().mo7286j(((InterfaceC1385k1) abstractC20312j2.m95860j()).m7383E(0));
    }

    /* JADX INFO: renamed from: z */
    public Set<AbstractC20312j2> m83406z() {
        return this.f86466a;
    }
}
