package p022b0;

import android.util.Range;
import androidx.room.C1207l0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: renamed from: b0.r0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1412r0 {

    /* JADX INFO: renamed from: i */
    public static final InterfaceC1420t0.a<Integer> f6487i = InterfaceC1420t0.a.m7581a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: j */
    public static final InterfaceC1420t0.a<Integer> f6488j = InterfaceC1420t0.a.m7581a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: k */
    public static final InterfaceC1420t0.a<Range<Integer>> f6489k = InterfaceC1420t0.a.m7581a("camerax.core.captureConfig.resolvedFrameRate", Range.class);

    /* JADX INFO: renamed from: a */
    public final List<AbstractC1440y0> f6490a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1420t0 f6491b;

    /* JADX INFO: renamed from: c */
    public final int f6492c;

    /* JADX INFO: renamed from: d */
    public final boolean f6493d;

    /* JADX INFO: renamed from: e */
    public final List<AbstractC1391m> f6494e;

    /* JADX INFO: renamed from: f */
    public final boolean f6495f;

    /* JADX INFO: renamed from: g */
    public final C1434w2 f6496g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC1431w f6497h;

    /* JADX INFO: renamed from: b0.r0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7551a(InterfaceC1357d3<?> interfaceC1357d3, a aVar);
    }

    public C1412r0(List<AbstractC1440y0> list, InterfaceC1420t0 interfaceC1420t0, int i10, boolean z10, List<AbstractC1391m> list2, boolean z11, C1434w2 c1434w2, InterfaceC1431w interfaceC1431w) {
        this.f6490a = list;
        this.f6491b = interfaceC1420t0;
        this.f6492c = i10;
        this.f6494e = Collections.unmodifiableList(list2);
        this.f6495f = z11;
        this.f6496g = c1434w2;
        this.f6497h = interfaceC1431w;
        this.f6493d = z10;
    }

    /* JADX INFO: renamed from: b */
    public static C1412r0 m7515b() {
        return new a().m7537h();
    }

    /* JADX INFO: renamed from: c */
    public List<AbstractC1391m> m7516c() {
        return this.f6494e;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1431w m7517d() {
        return this.f6497h;
    }

    /* JADX INFO: renamed from: e */
    public Range<Integer> m7518e() {
        Range<Integer> range = (Range) this.f6491b.mo7353h(f6489k, AbstractC1418s2.f6537a);
        Objects.requireNonNull(range);
        return range;
    }

    /* JADX INFO: renamed from: f */
    public int m7519f() {
        Object objM7620d = this.f6496g.m7620d("CAPTURE_CONFIG_ID_KEY");
        if (objM7620d == null) {
            return -1;
        }
        return ((Integer) objM7620d).intValue();
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC1420t0 m7520g() {
        return this.f6491b;
    }

    /* JADX INFO: renamed from: h */
    public int m7521h() {
        Integer num = (Integer) this.f6491b.mo7353h(InterfaceC1357d3.f6277C, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: i */
    public List<AbstractC1440y0> m7522i() {
        return Collections.unmodifiableList(this.f6490a);
    }

    /* JADX INFO: renamed from: j */
    public C1434w2 m7523j() {
        return this.f6496g;
    }

    /* JADX INFO: renamed from: k */
    public int m7524k() {
        return this.f6492c;
    }

    /* JADX INFO: renamed from: l */
    public int m7525l() {
        Integer num = (Integer) this.f6491b.mo7353h(InterfaceC1357d3.f6278D, 0);
        Objects.requireNonNull(num);
        return num.intValue();
    }

    /* JADX INFO: renamed from: m */
    public boolean m7526m() {
        return this.f6493d;
    }

    /* JADX INFO: renamed from: n */
    public boolean m7527n() {
        return this.f6495f;
    }

    /* JADX INFO: renamed from: b0.r0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Set<AbstractC1440y0> f6498a;

        /* JADX INFO: renamed from: b */
        public InterfaceC1421t1 f6499b;

        /* JADX INFO: renamed from: c */
        public int f6500c;

        /* JADX INFO: renamed from: d */
        public boolean f6501d;

        /* JADX INFO: renamed from: e */
        public List<AbstractC1391m> f6502e;

        /* JADX INFO: renamed from: f */
        public boolean f6503f;

        /* JADX INFO: renamed from: g */
        public C1433w1 f6504g;

        /* JADX INFO: renamed from: h */
        public InterfaceC1431w f6505h;

        public a(C1412r0 c1412r0) {
            HashSet hashSet = new HashSet();
            this.f6498a = hashSet;
            this.f6499b = C1425u1.m7593b0();
            this.f6500c = -1;
            this.f6501d = false;
            this.f6502e = new ArrayList();
            this.f6503f = false;
            this.f6504g = C1433w1.m7613g();
            hashSet.addAll(c1412r0.f6490a);
            this.f6499b = C1425u1.m7594c0(c1412r0.f6491b);
            this.f6500c = c1412r0.f6492c;
            this.f6502e.addAll(c1412r0.m7516c());
            this.f6503f = c1412r0.m7527n();
            this.f6504g = C1433w1.m7614h(c1412r0.m7523j());
            this.f6501d = c1412r0.f6493d;
        }

        /* JADX INFO: renamed from: j */
        public static a m7528j(InterfaceC1357d3<?> interfaceC1357d3) {
            b bVarM7257l = interfaceC1357d3.m7257l(null);
            if (bVarM7257l == null) {
                C1207l0.m6522a("Implementation is missing option unpacker for ", interfaceC1357d3.m72095t(interfaceC1357d3.toString()));
                return null;
            }
            a aVar = new a();
            bVarM7257l.mo7551a(interfaceC1357d3, aVar);
            return aVar;
        }

        /* JADX INFO: renamed from: k */
        public static a m7529k(C1412r0 c1412r0) {
            return new a(c1412r0);
        }

        /* JADX INFO: renamed from: a */
        public void m7530a(Collection<AbstractC1391m> collection) {
            Iterator<AbstractC1391m> it = collection.iterator();
            while (it.hasNext()) {
                m7532c(it.next());
            }
        }

        /* JADX INFO: renamed from: b */
        public void m7531b(C1434w2 c1434w2) {
            this.f6504g.m7615f(c1434w2);
        }

        /* JADX INFO: renamed from: c */
        public void m7532c(AbstractC1391m abstractC1391m) {
            if (this.f6502e.contains(abstractC1391m)) {
                return;
            }
            this.f6502e.add(abstractC1391m);
        }

        /* JADX INFO: renamed from: d */
        public <T> void m7533d(InterfaceC1420t0.a<T> aVar, T t10) {
            this.f6499b.mo7586v(aVar, t10);
        }

        /* JADX INFO: renamed from: e */
        public void m7534e(InterfaceC1420t0 interfaceC1420t0) {
            for (InterfaceC1420t0.a<?> aVar : interfaceC1420t0.mo7347a()) {
                Object objMo7353h = this.f6499b.mo7353h(aVar, null);
                Object objMo7351f = interfaceC1420t0.mo7351f(aVar);
                if (objMo7353h instanceof AbstractC1417s1) {
                    ((AbstractC1417s1) objMo7353h).m7573a(((AbstractC1417s1) objMo7351f).m7575c());
                } else {
                    if (objMo7351f instanceof AbstractC1417s1) {
                        objMo7351f = ((AbstractC1417s1) objMo7351f).clone();
                    }
                    this.f6499b.mo7585R(aVar, interfaceC1420t0.mo7349d(aVar), objMo7351f);
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m7535f(AbstractC1440y0 abstractC1440y0) {
            this.f6498a.add(abstractC1440y0);
        }

        /* JADX INFO: renamed from: g */
        public void m7536g(String str, Object obj) {
            this.f6504g.m7616i(str, obj);
        }

        /* JADX INFO: renamed from: h */
        public C1412r0 m7537h() {
            return new C1412r0(new ArrayList(this.f6498a), C1445z1.m7646a0(this.f6499b), this.f6500c, this.f6501d, new ArrayList(this.f6502e), this.f6503f, C1434w2.m7619c(this.f6504g), this.f6505h);
        }

        /* JADX INFO: renamed from: i */
        public void m7538i() {
            this.f6498a.clear();
        }

        /* JADX INFO: renamed from: l */
        public Range<Integer> m7539l() {
            return (Range) this.f6499b.mo7353h(C1412r0.f6489k, AbstractC1418s2.f6537a);
        }

        /* JADX INFO: renamed from: m */
        public Set<AbstractC1440y0> m7540m() {
            return this.f6498a;
        }

        /* JADX INFO: renamed from: n */
        public int m7541n() {
            return this.f6500c;
        }

        /* JADX INFO: renamed from: o */
        public void m7542o(InterfaceC1431w interfaceC1431w) {
            this.f6505h = interfaceC1431w;
        }

        /* JADX INFO: renamed from: p */
        public void m7543p(Range<Integer> range) {
            m7533d(C1412r0.f6489k, range);
        }

        /* JADX INFO: renamed from: q */
        public void m7544q(int i10) {
            this.f6504g.m7616i("CAPTURE_CONFIG_ID_KEY", Integer.valueOf(i10));
        }

        /* JADX INFO: renamed from: r */
        public void m7545r(InterfaceC1420t0 interfaceC1420t0) {
            this.f6499b = C1425u1.m7594c0(interfaceC1420t0);
        }

        /* JADX INFO: renamed from: s */
        public void m7546s(boolean z10) {
            this.f6501d = z10;
        }

        /* JADX INFO: renamed from: t */
        public void m7547t(int i10) {
            if (i10 != 0) {
                m7533d(InterfaceC1357d3.f6277C, Integer.valueOf(i10));
            }
        }

        /* JADX INFO: renamed from: u */
        public void m7548u(int i10) {
            this.f6500c = i10;
        }

        /* JADX INFO: renamed from: v */
        public void m7549v(boolean z10) {
            this.f6503f = z10;
        }

        /* JADX INFO: renamed from: w */
        public void m7550w(int i10) {
            if (i10 != 0) {
                m7533d(InterfaceC1357d3.f6278D, Integer.valueOf(i10));
            }
        }

        public a() {
            this.f6498a = new HashSet();
            this.f6499b = C1425u1.m7593b0();
            this.f6500c = -1;
            this.f6501d = false;
            this.f6502e = new ArrayList();
            this.f6503f = false;
            this.f6504g = C1433w1.m7613g();
        }
    }
}
