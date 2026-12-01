package p640tb;

import android.os.Handler;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p438kd.InterfaceC15294b;
import p438kd.InterfaceC15313k0;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p603rc.C18070l;
import p603rc.C18072m;
import p603rc.C18074n;
import p603rc.C18076o;
import p603rc.InterfaceC18069k0;
import p603rc.InterfaceC18078p;
import p603rc.InterfaceC18082r;
import p603rc.InterfaceC18089x;
import p655ub.C19027o1;
import p655ub.InterfaceC18983a;

/* JADX INFO: renamed from: tb.i2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18793i2 {

    /* JADX INFO: renamed from: a */
    public final C19027o1 f95385a;

    /* JADX INFO: renamed from: e */
    public final d f95389e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18089x.a f95390f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC8539e.a f95391g;

    /* JADX INFO: renamed from: h */
    public final HashMap<c, b> f95392h;

    /* JADX INFO: renamed from: i */
    public final Set<c> f95393i;

    /* JADX INFO: renamed from: k */
    public boolean f95395k;

    /* JADX INFO: renamed from: l */
    public InterfaceC15313k0 f95396l;

    /* JADX INFO: renamed from: j */
    public InterfaceC18069k0 f95394j = new InterfaceC18069k0.a(0);

    /* JADX INFO: renamed from: c */
    public final IdentityHashMap<InterfaceC18078p, c> f95387c = new IdentityHashMap<>();

    /* JADX INFO: renamed from: d */
    public final Map<Object, c> f95388d = new HashMap();

    /* JADX INFO: renamed from: b */
    public final List<c> f95386b = new ArrayList();

    /* JADX INFO: renamed from: tb.i2$a */
    public final class a implements InterfaceC18089x, InterfaceC8539e {

        /* JADX INFO: renamed from: a */
        public final c f95397a;

        /* JADX INFO: renamed from: b */
        public InterfaceC18089x.a f95398b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8539e.a f95399c;

        public a(c cVar) {
            this.f95398b = C18793i2.this.f95390f;
            this.f95399c = C18793i2.this.f95391g;
            this.f95397a = cVar;
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: A */
        public void mo88097A(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
            if (m91180p(i10, bVar)) {
                this.f95398b.m88246q(c18070l, c18076o);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: B */
        public void mo45158B(int i10, InterfaceC18082r.b bVar) {
            if (m91180p(i10, bVar)) {
                this.f95399c.m45174j();
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: C */
        public void mo88098C(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
            if (m91180p(i10, bVar)) {
                this.f95398b.m88240k(c18070l, c18076o);
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: E */
        public void mo88099E(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o, IOException iOException, boolean z10) {
            if (m91180p(i10, bVar)) {
                this.f95398b.m88244o(c18070l, c18076o, iOException, z10);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: H */
        public void mo45160H(int i10, InterfaceC18082r.b bVar) {
            if (m91180p(i10, bVar)) {
                this.f95399c.m45172h();
            }
        }

        /* JADX INFO: renamed from: p */
        public final boolean m91180p(int i10, InterfaceC18082r.b bVar) {
            InterfaceC18082r.b bVarM91157n;
            if (bVar != null) {
                bVarM91157n = C18793i2.m91157n(this.f95397a, bVar);
                if (bVarM91157n == null) {
                    return false;
                }
            } else {
                bVarM91157n = null;
            }
            int iM91160r = C18793i2.m91160r(this.f95397a, i10);
            InterfaceC18089x.a aVar = this.f95398b;
            if (aVar.f92993a != iM91160r || !C15703m0.m80620c(aVar.f92994b, bVarM91157n)) {
                this.f95398b = C18793i2.this.f95390f.m88248s(iM91160r, bVarM91157n, 0L);
            }
            InterfaceC8539e.a aVar2 = this.f95399c;
            if (aVar2.f41843a == iM91160r && C15703m0.m80620c(aVar2.f41844b, bVarM91157n)) {
                return true;
            }
            this.f95399c = C18793i2.this.f95391g.m45179o(iM91160r, bVarM91157n);
            return true;
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: q */
        public void mo45161q(int i10, InterfaceC18082r.b bVar) {
            if (m91180p(i10, bVar)) {
                this.f95399c.m45177m();
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: r */
        public void mo88101r(int i10, InterfaceC18082r.b bVar, C18070l c18070l, C18076o c18076o) {
            if (m91180p(i10, bVar)) {
                this.f95398b.m88242m(c18070l, c18076o);
            }
        }

        @Override // p603rc.InterfaceC18089x
        /* JADX INFO: renamed from: s */
        public void mo88102s(int i10, InterfaceC18082r.b bVar, C18076o c18076o) {
            if (m91180p(i10, bVar)) {
                this.f95398b.m88238i(c18076o);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: w */
        public void mo45162w(int i10, InterfaceC18082r.b bVar, Exception exc) {
            if (m91180p(i10, bVar)) {
                this.f95399c.m45176l(exc);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: y */
        public void mo45163y(int i10, InterfaceC18082r.b bVar, int i11) {
            if (m91180p(i10, bVar)) {
                this.f95399c.m45175k(i11);
            }
        }

        @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
        /* JADX INFO: renamed from: z */
        public void mo45164z(int i10, InterfaceC18082r.b bVar) {
            if (m91180p(i10, bVar)) {
                this.f95399c.m45173i();
            }
        }
    }

    /* JADX INFO: renamed from: tb.i2$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18082r f95401a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18082r.c f95402b;

        /* JADX INFO: renamed from: c */
        public final a f95403c;

        public b(InterfaceC18082r interfaceC18082r, InterfaceC18082r.c cVar, a aVar) {
            this.f95401a = interfaceC18082r;
            this.f95402b = cVar;
            this.f95403c = aVar;
        }
    }

    /* JADX INFO: renamed from: tb.i2$c */
    public static final class c implements InterfaceC18783g2 {

        /* JADX INFO: renamed from: a */
        public final C18074n f95404a;

        /* JADX INFO: renamed from: d */
        public int f95407d;

        /* JADX INFO: renamed from: e */
        public boolean f95408e;

        /* JADX INFO: renamed from: c */
        public final List<InterfaceC18082r.b> f95406c = new ArrayList();

        /* JADX INFO: renamed from: b */
        public final Object f95405b = new Object();

        public c(InterfaceC18082r interfaceC18082r, boolean z10) {
            this.f95404a = new C18074n(interfaceC18082r, z10);
        }

        @Override // p640tb.InterfaceC18783g2
        /* JADX INFO: renamed from: a */
        public Object mo91136a() {
            return this.f95405b;
        }

        @Override // p640tb.InterfaceC18783g2
        /* JADX INFO: renamed from: b */
        public AbstractC18809l3 mo91137b() {
            return this.f95404a.m88205K();
        }

        /* JADX INFO: renamed from: c */
        public void m91181c(int i10) {
            this.f95407d = i10;
            this.f95408e = false;
            this.f95406c.clear();
        }
    }

    /* JADX INFO: renamed from: tb.i2$d */
    public interface d {
        /* JADX INFO: renamed from: b */
        void mo91182b();
    }

    public C18793i2(d dVar, InterfaceC18983a interfaceC18983a, Handler handler, C19027o1 c19027o1) {
        this.f95385a = c19027o1;
        this.f95389e = dVar;
        InterfaceC18089x.a aVar = new InterfaceC18089x.a();
        this.f95390f = aVar;
        InterfaceC8539e.a aVar2 = new InterfaceC8539e.a();
        this.f95391g = aVar2;
        this.f95392h = new HashMap<>();
        this.f95393i = new HashSet();
        aVar.m88235f(handler, interfaceC18983a);
        aVar2.m45171g(handler, interfaceC18983a);
    }

    /* JADX INFO: renamed from: m */
    public static Object m91156m(Object obj) {
        return AbstractC18750a.m90909A(obj);
    }

    /* JADX INFO: renamed from: n */
    public static InterfaceC18082r.b m91157n(c cVar, InterfaceC18082r.b bVar) {
        for (int i10 = 0; i10 < cVar.f95406c.size(); i10++) {
            if (cVar.f95406c.get(i10).f92964d == bVar.f92964d) {
                return bVar.m88229c(m91159p(cVar, bVar.f92961a));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Object m91158o(Object obj) {
        return AbstractC18750a.m90910B(obj);
    }

    /* JADX INFO: renamed from: p */
    public static Object m91159p(c cVar, Object obj) {
        return AbstractC18750a.m90911D(cVar.f95405b, obj);
    }

    /* JADX INFO: renamed from: r */
    public static int m91160r(c cVar, int i10) {
        return i10 + cVar.f95407d;
    }

    /* JADX INFO: renamed from: A */
    public final void m91161A(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            c cVarRemove = this.f95386b.remove(i12);
            this.f95388d.remove(cVarRemove.f95405b);
            m91165g(i12, -cVarRemove.f95404a.m88205K().mo88175t());
            cVarRemove.f95408e = true;
            if (this.f95395k) {
                m91173t(cVarRemove);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public AbstractC18809l3 m91162B(List<c> list, InterfaceC18069k0 interfaceC18069k0) {
        m91161A(0, this.f95386b.size());
        return m91164f(this.f95386b.size(), list, interfaceC18069k0);
    }

    /* JADX INFO: renamed from: C */
    public AbstractC18809l3 m91163C(InterfaceC18069k0 interfaceC18069k0) {
        int iM91171q = m91171q();
        if (interfaceC18069k0.getLength() != iM91171q) {
            interfaceC18069k0 = interfaceC18069k0.mo88181e().mo88183g(0, iM91171q);
        }
        this.f95394j = interfaceC18069k0;
        return m91167i();
    }

    /* JADX INFO: renamed from: f */
    public AbstractC18809l3 m91164f(int i10, List<c> list, InterfaceC18069k0 interfaceC18069k0) {
        if (!list.isEmpty()) {
            this.f95394j = interfaceC18069k0;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                if (i11 > 0) {
                    c cVar2 = this.f95386b.get(i11 - 1);
                    cVar.m91181c(cVar2.f95407d + cVar2.f95404a.m88205K().mo88175t());
                } else {
                    cVar.m91181c(0);
                }
                m91165g(i11, cVar.f95404a.m88205K().mo88175t());
                this.f95386b.add(i11, cVar);
                this.f95388d.put(cVar.f95405b, cVar);
                if (this.f95395k) {
                    m91176w(cVar);
                    if (this.f95387c.isEmpty()) {
                        this.f95393i.add(cVar);
                    } else {
                        m91168j(cVar);
                    }
                }
            }
        }
        return m91167i();
    }

    /* JADX INFO: renamed from: g */
    public final void m91165g(int i10, int i11) {
        while (i10 < this.f95386b.size()) {
            this.f95386b.get(i10).f95407d += i11;
            i10++;
        }
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC18078p m91166h(InterfaceC18082r.b bVar, InterfaceC15294b interfaceC15294b, long j10) {
        Object objM91158o = m91158o(bVar.f92961a);
        InterfaceC18082r.b bVarM88229c = bVar.m88229c(m91156m(bVar.f92961a));
        c cVar = (c) C15678a.m80393e(this.f95388d.get(objM91158o));
        m91170l(cVar);
        cVar.f95406c.add(bVarM88229c);
        C18072m c18072mMo88084e = cVar.f95404a.mo88084e(bVarM88229c, interfaceC15294b, j10);
        this.f95387c.put(c18072mMo88084e, cVar);
        m91169k();
        return c18072mMo88084e;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC18809l3 m91167i() {
        if (this.f95386b.isEmpty()) {
            return AbstractC18809l3.f95536a;
        }
        int iMo88175t = 0;
        for (int i10 = 0; i10 < this.f95386b.size(); i10++) {
            c cVar = this.f95386b.get(i10);
            cVar.f95407d = iMo88175t;
            iMo88175t += cVar.f95404a.m88205K().mo88175t();
        }
        return new C18856v2(this.f95386b, this.f95394j);
    }

    /* JADX INFO: renamed from: j */
    public final void m91168j(c cVar) {
        b bVar = this.f95392h.get(cVar);
        if (bVar != null) {
            bVar.f95401a.mo87983h(bVar.f95402b);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m91169k() {
        Iterator<c> it = this.f95393i.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.f95406c.isEmpty()) {
                m91168j(next);
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m91170l(c cVar) {
        this.f95393i.add(cVar);
        b bVar = this.f95392h.get(cVar);
        if (bVar != null) {
            bVar.f95401a.mo87985k(bVar.f95402b);
        }
    }

    /* JADX INFO: renamed from: q */
    public int m91171q() {
        return this.f95386b.size();
    }

    /* JADX INFO: renamed from: s */
    public boolean m91172s() {
        return this.f95395k;
    }

    /* JADX INFO: renamed from: t */
    public final void m91173t(c cVar) {
        if (cVar.f95408e && cVar.f95406c.isEmpty()) {
            b bVar = (b) C15678a.m80393e(this.f95392h.remove(cVar));
            bVar.f95401a.mo87982g(bVar.f95402b);
            bVar.f95401a.mo87987m(bVar.f95403c);
            bVar.f95401a.mo87986l(bVar.f95403c);
            this.f95393i.remove(cVar);
        }
    }

    /* JADX INFO: renamed from: u */
    public AbstractC18809l3 m91174u(int i10, int i11, int i12, InterfaceC18069k0 interfaceC18069k0) {
        C15678a.m80389a(i10 >= 0 && i10 <= i11 && i11 <= m91171q() && i12 >= 0);
        this.f95394j = interfaceC18069k0;
        if (i10 == i11 || i10 == i12) {
            return m91167i();
        }
        int iMin = Math.min(i10, i12);
        int iMax = Math.max(((i11 - i10) + i12) - 1, i11 - 1);
        int iMo88175t = this.f95386b.get(iMin).f95407d;
        C15703m0.m80657u0(this.f95386b, i10, i11, i12);
        while (iMin <= iMax) {
            c cVar = this.f95386b.get(iMin);
            cVar.f95407d = iMo88175t;
            iMo88175t += cVar.f95404a.m88205K().mo88175t();
            iMin++;
        }
        return m91167i();
    }

    /* JADX INFO: renamed from: v */
    public void m91175v(InterfaceC15313k0 interfaceC15313k0) {
        C15678a.m80394f(!this.f95395k);
        this.f95396l = interfaceC15313k0;
        for (int i10 = 0; i10 < this.f95386b.size(); i10++) {
            c cVar = this.f95386b.get(i10);
            m91176w(cVar);
            this.f95393i.add(cVar);
        }
        this.f95395k = true;
    }

    /* JADX INFO: renamed from: w */
    public final void m91176w(c cVar) {
        C18074n c18074n = cVar.f95404a;
        InterfaceC18082r.c cVar2 = new InterfaceC18082r.c() { // from class: tb.h2
            @Override // p603rc.InterfaceC18082r.c
            /* JADX INFO: renamed from: a */
            public final void mo88080a(InterfaceC18082r interfaceC18082r, AbstractC18809l3 abstractC18809l3) {
                this.f95381a.f95389e.mo91182b();
            }
        };
        a aVar = new a(cVar);
        this.f95392h.put(cVar, new b(c18074n, cVar2, aVar));
        c18074n.mo87989o(C15703m0.m80660w(), aVar);
        c18074n.mo87984j(C15703m0.m80660w(), aVar);
        c18074n.mo87988n(cVar2, this.f95396l, this.f95385a);
    }

    /* JADX INFO: renamed from: x */
    public void m91177x() {
        for (b bVar : this.f95392h.values()) {
            try {
                bVar.f95401a.mo87982g(bVar.f95402b);
            } catch (RuntimeException e10) {
                C15710s.m80712d("MediaSourceList", "Failed to release child source.", e10);
            }
            bVar.f95401a.mo87987m(bVar.f95403c);
            bVar.f95401a.mo87986l(bVar.f95403c);
        }
        this.f95392h.clear();
        this.f95393i.clear();
        this.f95395k = false;
    }

    /* JADX INFO: renamed from: y */
    public void m91178y(InterfaceC18078p interfaceC18078p) {
        c cVar = (c) C15678a.m80393e(this.f95387c.remove(interfaceC18078p));
        cVar.f95404a.mo88085f(interfaceC18078p);
        cVar.f95406c.remove(((C18072m) interfaceC18078p).f92926a);
        if (!this.f95387c.isEmpty()) {
            m91169k();
        }
        m91173t(cVar);
    }

    /* JADX INFO: renamed from: z */
    public AbstractC18809l3 m91179z(int i10, int i11, InterfaceC18069k0 interfaceC18069k0) {
        C15678a.m80389a(i10 >= 0 && i10 <= i11 && i11 <= m91171q());
        this.f95394j = interfaceC18069k0;
        m91161A(i10, i11);
        return m91167i();
    }
}
