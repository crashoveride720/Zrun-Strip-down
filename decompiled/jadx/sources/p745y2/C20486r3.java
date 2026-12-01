package p745y2;

import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p025b3.InterfaceC1507t;
import p321f3.C13499a0;
import p321f3.C13556x;
import p321f3.C13558y;
import p321f3.C13560z;
import p321f3.InterfaceC13502b0;
import p321f3.InterfaceC13503b1;
import p321f3.InterfaceC13505c0;
import p321f3.InterfaceC13526j0;
import p384i3.InterfaceC14464b;
import p567q2.AbstractC17569k0;
import p567q2.C17590w;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18634s;
import p671v2.InterfaceC19176a0;
import p771z2.C20942a4;
import p771z2.InterfaceC20937a;

/* JADX INFO: renamed from: y2.r3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20486r3 {

    /* JADX INFO: renamed from: a */
    public final C20942a4 f100917a;

    /* JADX INFO: renamed from: e */
    public final d f100921e;

    /* JADX INFO: renamed from: h */
    public final InterfaceC20937a f100924h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC18634s f100925i;

    /* JADX INFO: renamed from: k */
    public boolean f100927k;

    /* JADX INFO: renamed from: l */
    public InterfaceC19176a0 f100928l;

    /* JADX INFO: renamed from: j */
    public InterfaceC13503b1 f100926j = new InterfaceC13503b1.a(0);

    /* JADX INFO: renamed from: c */
    public final IdentityHashMap<InterfaceC13502b0, c> f100919c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d */
    public final Map<Object, c> f100920d = new HashMap();

    /* JADX INFO: renamed from: b */
    public final List<c> f100918b = new ArrayList();

    /* JADX INFO: renamed from: f */
    public final HashMap<c, b> f100922f = new HashMap<>();

    /* JADX INFO: renamed from: g */
    public final Set<c> f100923g = new HashSet();

    /* JADX INFO: renamed from: y2.r3$a */
    public final class a implements InterfaceC13526j0, InterfaceC1507t {

        /* JADX INFO: renamed from: a */
        public final c f100929a;

        public a(c cVar) {
            this.f100929a = cVar;
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: C */
        public void mo72363C(int i10, InterfaceC13505c0.b bVar, final C13499a0 c13499a0) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.j3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100703a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo72363C(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second, c13499a0);
                    }
                });
            }
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: D */
        public void mo72364D(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0, final IOException iOException, final boolean z10) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.o3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100823a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo72364D(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second, c13556x, c13499a0, iOException, z10);
                    }
                });
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: F */
        public void mo7951F(int i10, InterfaceC13505c0.b bVar) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.p3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100856a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo7951F(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second);
                    }
                });
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: H */
        public void mo7952H(int i10, InterfaceC13505c0.b bVar) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.q3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100908a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo7952H(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second);
                    }
                });
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: J */
        public void mo7953J(int i10, InterfaceC13505c0.b bVar) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.k3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100715a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo7953J(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second);
                    }
                });
            }
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: K */
        public void mo72365K(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0, final int i11) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.n3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100801a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo72365K(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second, c13556x, c13499a0, i11);
                    }
                });
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: M */
        public void mo7954M(int i10, InterfaceC13505c0.b bVar) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.h3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100661a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo7954M(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second);
                    }
                });
            }
        }

        /* JADX INFO: renamed from: N */
        public final Pair<Integer, InterfaceC13505c0.b> m96610N(int i10, InterfaceC13505c0.b bVar) {
            InterfaceC13505c0.b bVar2 = null;
            if (bVar != null) {
                InterfaceC13505c0.b bVarM96574n = C20486r3.m96574n(this.f100929a, bVar);
                if (bVarM96574n == null) {
                    return null;
                }
                bVar2 = bVarM96574n;
            }
            return Pair.create(Integer.valueOf(C20486r3.m96577s(this.f100929a, i10)), bVar2);
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: U */
        public void mo72366U(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.l3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100758a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo72366U(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second, c13556x, c13499a0);
                    }
                });
            }
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: V */
        public void mo72367V(int i10, InterfaceC13505c0.b bVar, final C13556x c13556x, final C13499a0 c13499a0) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.g3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100647a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo72367V(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second, c13556x, c13499a0);
                    }
                });
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: X */
        public void mo7955X(int i10, InterfaceC13505c0.b bVar, final Exception exc) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.i3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100685a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo7955X(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second, exc);
                    }
                });
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: Y */
        public void mo7956Y(int i10, InterfaceC13505c0.b bVar, final int i11) {
            final Pair<Integer, InterfaceC13505c0.b> pairM96610N = m96610N(i10, bVar);
            if (pairM96610N != null) {
                C20486r3.this.f100925i.mo90197g(new Runnable() { // from class: y2.m3
                    @Override // java.lang.Runnable
                    public final void run() {
                        C20486r3.a aVar = this.f100788a;
                        Pair pair = pairM96610N;
                        C20486r3.this.f100924h.mo7956Y(((Integer) pair.first).intValue(), (InterfaceC13505c0.b) pair.second, i11);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: y2.r3$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13505c0 f100931a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13505c0.c f100932b;

        /* JADX INFO: renamed from: c */
        public final a f100933c;

        public b(InterfaceC13505c0 interfaceC13505c0, InterfaceC13505c0.c cVar, a aVar) {
            this.f100931a = interfaceC13505c0;
            this.f100932b = cVar;
            this.f100933c = aVar;
        }
    }

    /* JADX INFO: renamed from: y2.r3$c */
    public static final class c implements InterfaceC20408e3 {

        /* JADX INFO: renamed from: a */
        public final C13560z f100934a;

        /* JADX INFO: renamed from: d */
        public int f100937d;

        /* JADX INFO: renamed from: e */
        public boolean f100938e;

        /* JADX INFO: renamed from: c */
        public final List<InterfaceC13505c0.b> f100936c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f100935b = new Object();

        public c(InterfaceC13505c0 interfaceC13505c0, boolean z10) {
            this.f100934a = new C13560z(interfaceC13505c0, z10);
        }

        @Override // p745y2.InterfaceC20408e3
        /* JADX INFO: renamed from: a */
        public Object mo96330a() {
            return this.f100935b;
        }

        @Override // p745y2.InterfaceC20408e3
        /* JADX INFO: renamed from: b */
        public AbstractC17569k0 mo96331b() {
            return this.f100934a.m72616U();
        }

        /* JADX INFO: renamed from: c */
        public void m96611c(int i10) {
            this.f100937d = i10;
            this.f100938e = false;
            this.f100936c.clear();
        }
    }

    /* JADX INFO: renamed from: y2.r3$d */
    public interface d {
        /* JADX INFO: renamed from: b */
        void mo96612b();
    }

    public C20486r3(d dVar, InterfaceC20937a interfaceC20937a, InterfaceC18634s interfaceC18634s, C20942a4 c20942a4) {
        this.f100917a = c20942a4;
        this.f100921e = dVar;
        this.f100924h = interfaceC20937a;
        this.f100925i = interfaceC18634s;
    }

    /* JADX INFO: renamed from: m */
    public static Object m96573m(Object obj) {
        return AbstractC20380a.m96156v(obj);
    }

    /* JADX INFO: renamed from: n */
    public static InterfaceC13505c0.b m96574n(c cVar, InterfaceC13505c0.b bVar) {
        for (int i10 = 0; i10 < cVar.f100936c.size(); i10++) {
            if (cVar.f100936c.get(i10).f75580d == bVar.f75580d) {
                return bVar.m72294a(m96576p(cVar, bVar.f75577a));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Object m96575o(Object obj) {
        return AbstractC20380a.m96157w(obj);
    }

    /* JADX INFO: renamed from: p */
    public static Object m96576p(c cVar, Object obj) {
        return AbstractC20380a.m96158y(cVar.f100935b, obj);
    }

    /* JADX INFO: renamed from: s */
    public static int m96577s(c cVar, int i10) {
        return i10 + cVar.f100937d;
    }

    /* JADX INFO: renamed from: A */
    public AbstractC17569k0 m96578A(int i10, int i11, InterfaceC13503b1 interfaceC13503b1) {
        C18598a.m90012a(i10 >= 0 && i10 <= i11 && i11 <= m96591r());
        this.f100926j = interfaceC13503b1;
        m96579B(i10, i11);
        return m96586i();
    }

    /* JADX INFO: renamed from: B */
    public final void m96579B(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVarRemove = this.f100918b.remove(i12);
            this.f100920d.remove(cVarRemove.f100935b);
            m96584g(i12, -cVarRemove.f100934a.m72616U().mo72302p());
            cVarRemove.f100938e = true;
            if (this.f100927k) {
                m96593u(cVarRemove);
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public AbstractC17569k0 m96580C(List<c> list, InterfaceC13503b1 interfaceC13503b1) {
        m96579B(0, this.f100918b.size());
        return m96583f(this.f100918b.size(), list, interfaceC13503b1);
    }

    /* JADX INFO: renamed from: D */
    public AbstractC17569k0 m96581D(InterfaceC13503b1 interfaceC13503b1) {
        int iM96591r = m96591r();
        if (interfaceC13503b1.getLength() != iM96591r) {
            interfaceC13503b1 = interfaceC13503b1.mo72270e().mo72272g(0, iM96591r);
        }
        this.f100926j = interfaceC13503b1;
        return m96586i();
    }

    /* JADX INFO: renamed from: E */
    public AbstractC17569k0 m96582E(int i10, int i11, List<C17590w> list) {
        C18598a.m90012a(i10 >= 0 && i10 <= i11 && i11 <= m96591r());
        C18598a.m90012a(list.size() == i11 - i10);
        for (int i12 = i10; i12 < i11; i12++) {
            this.f100918b.get(i12).f100934a.mo72286o(list.get(i12 - i10));
        }
        return m96586i();
    }

    /* JADX INFO: renamed from: f */
    public AbstractC17569k0 m96583f(int i10, List<c> list, InterfaceC13503b1 interfaceC13503b1) {
        if (!list.isEmpty()) {
            this.f100926j = interfaceC13503b1;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = this.f100918b.get(i11 - 1);
                    cVar.m96611c(cVar2.f100937d + cVar2.f100934a.m72616U().mo72302p());
                } else {
                    cVar.m96611c(0);
                }
                m96584g(i11, cVar.f100934a.m72616U().mo72302p());
                this.f100918b.add(i11, cVar);
                this.f100920d.put(cVar.f100935b, cVar);
                if (this.f100927k) {
                    m96596x(cVar);
                    if (this.f100919c.isEmpty()) {
                        this.f100923g.add(cVar);
                    } else {
                        m96587j(cVar);
                    }
                }
            }
        }
        return m96586i();
    }

    /* JADX INFO: renamed from: g */
    public final void m96584g(int i10, int i11) {
        while (i10 < this.f100918b.size()) {
            this.f100918b.get(i10).f100937d += i11;
            i10++;
        }
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC13502b0 m96585h(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        Object objM96575o = m96575o(bVar.f75577a);
        InterfaceC13505c0.b bVarM72294a = bVar.m72294a(m96573m(bVar.f75577a));
        c cVar = (c) C18598a.m90016e(this.f100920d.get(objM96575o));
        m96589l(cVar);
        cVar.f100936c.add(bVarM72294a);
        C13558y c13558yMo72285k = cVar.f100934a.mo72285k(bVarM72294a, interfaceC14464b, j10);
        this.f100919c.put(c13558yMo72285k, cVar);
        m96588k();
        return c13558yMo72285k;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC17569k0 m96586i() {
        if (this.f100918b.isEmpty()) {
            return AbstractC17569k0.f89505a;
        }
        int iMo72302p = 0;
        for (int i10 = 0; i10 < this.f100918b.size(); i10++) {
            c cVar = this.f100918b.get(i10);
            cVar.f100937d = iMo72302p;
            iMo72302p += cVar.f100934a.m72616U().mo72302p();
        }
        return new C20508v3(this.f100918b, this.f100926j);
    }

    /* JADX INFO: renamed from: j */
    public final void m96587j(c cVar) {
        b bVar = this.f100922f.get(cVar);
        if (bVar != null) {
            bVar.f100931a.mo72238m(bVar.f100932b);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m96588k() {
        Iterator<c> it = this.f100923g.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f100936c.isEmpty()) {
                m96587j(next);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m96589l(c cVar) {
        this.f100923g.add(cVar);
        b bVar = this.f100922f.get(cVar);
        if (bVar != null) {
            bVar.f100931a.mo72236j(bVar.f100932b);
        }
    }

    /* JADX INFO: renamed from: q */
    public InterfaceC13503b1 m96590q() {
        return this.f100926j;
    }

    /* JADX INFO: renamed from: r */
    public int m96591r() {
        return this.f100918b.size();
    }

    /* JADX INFO: renamed from: t */
    public boolean m96592t() {
        return this.f100927k;
    }

    /* JADX INFO: renamed from: u */
    public final void m96593u(c cVar) {
        if (cVar.f100938e && cVar.f100936c.isEmpty()) {
            b bVar = (b) C18598a.m90016e(this.f100922f.remove(cVar));
            bVar.f100931a.mo72240p(bVar.f100932b);
            bVar.f100931a.mo72235i(bVar.f100933c);
            bVar.f100931a.mo72233e(bVar.f100933c);
            this.f100923g.remove(cVar);
        }
    }

    /* JADX INFO: renamed from: v */
    public AbstractC17569k0 m96594v(int i10, int i11, int i12, InterfaceC13503b1 interfaceC13503b1) {
        C18598a.m90012a(i10 >= 0 && i10 <= i11 && i11 <= m96591r() && i12 >= 0);
        this.f100926j = interfaceC13503b1;
        if (i10 == i11 || i10 == i12) {
            return m96586i();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int iMo72302p = this.f100918b.get(iMin).f100937d;
        C18643w0.m90369J0(this.f100918b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = this.f100918b.get(iMin);
            cVar.f100937d = iMo72302p;
            iMo72302p += cVar.f100934a.m72616U().mo72302p();
            iMin++;
        }
        return m96586i();
    }

    /* JADX INFO: renamed from: w */
    public void m96595w(InterfaceC19176a0 interfaceC19176a0) {
        C18598a.m90018g(!this.f100927k);
        this.f100928l = interfaceC19176a0;
        for (int i10 = 0; i10 < this.f100918b.size(); i10++) {
            c cVar = this.f100918b.get(i10);
            m96596x(cVar);
            this.f100923g.add(cVar);
        }
        this.f100927k = true;
    }

    /* JADX INFO: renamed from: x */
    public final void m96596x(c cVar) {
        C13560z c13560z = cVar.f100934a;
        InterfaceC13505c0.c cVar2 = new InterfaceC13505c0.c() { // from class: y2.f3
            @Override // p321f3.InterfaceC13505c0.c
            /* JADX INFO: renamed from: a */
            public final void mo72296a(InterfaceC13505c0 interfaceC13505c0, AbstractC17569k0 abstractC17569k0) {
                this.f100641a.f100921e.mo96612b();
            }
        };
        a aVar = new a(cVar);
        this.f100922f.put(cVar, new b(c13560z, cVar2, aVar));
        c13560z.mo72234g(C18643w0.m90350A(), aVar);
        c13560z.mo72239n(C18643w0.m90350A(), aVar);
        c13560z.mo72237l(cVar2, this.f100928l, this.f100917a);
    }

    /* JADX INFO: renamed from: y */
    public void m96597y() {
        for (b bVar : this.f100922f.values()) {
            try {
                bVar.f100931a.mo72240p(bVar.f100932b);
            } catch (RuntimeException e10) {
                C18642w.m90340e("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f100931a.mo72235i(bVar.f100933c);
            bVar.f100931a.mo72233e(bVar.f100933c);
        }
        this.f100922f.clear();
        this.f100923g.clear();
        this.f100927k = false;
    }

    /* JADX INFO: renamed from: z */
    public void m96598z(InterfaceC13502b0 interfaceC13502b0) {
        c cVar = (c) C18598a.m90016e(this.f100919c.remove(interfaceC13502b0));
        cVar.f100934a.mo72284f(interfaceC13502b0);
        cVar.f100936c.remove(((C13558y) interfaceC13502b0).f75930a);
        if (!this.f100919c.isEmpty()) {
            m96588k();
        }
        m96593u(cVar);
    }
}
