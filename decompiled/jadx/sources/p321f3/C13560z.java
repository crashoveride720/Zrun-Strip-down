package p321f3;

import android.util.Pair;
import java.util.Objects;
import p384i3.InterfaceC14464b;
import p567q2.AbstractC17569k0;
import p567q2.C17548a;
import p567q2.C17590w;
import p631t2.C18598a;

/* JADX INFO: renamed from: f3.z */
/* JADX INFO: loaded from: classes.dex */
public final class C13560z extends AbstractC13533l1 {

    /* JADX INFO: renamed from: m */
    public final boolean f75977m;

    /* JADX INFO: renamed from: n */
    public final AbstractC17569k0.c f75978n;

    /* JADX INFO: renamed from: o */
    public final AbstractC17569k0.b f75979o;

    /* JADX INFO: renamed from: p */
    public a f75980p;

    /* JADX INFO: renamed from: q */
    public C13558y f75981q;

    /* JADX INFO: renamed from: r */
    public boolean f75982r;

    /* JADX INFO: renamed from: s */
    public boolean f75983s;

    /* JADX INFO: renamed from: t */
    public boolean f75984t;

    /* JADX INFO: renamed from: f3.z$a */
    public static final class a extends AbstractC13552v {

        /* JADX INFO: renamed from: h */
        public static final Object f75985h = new Object();

        /* JADX INFO: renamed from: f */
        public final Object f75986f;

        /* JADX INFO: renamed from: g */
        public final Object f75987g;

        public a(AbstractC17569k0 abstractC17569k0, Object obj, Object obj2) {
            super(abstractC17569k0);
            this.f75986f = obj;
            this.f75987g = obj2;
        }

        /* JADX INFO: renamed from: u */
        public static a m72619u(C17590w c17590w) {
            return new a(new b(c17590w), AbstractC17569k0.c.f89527q, f75985h);
        }

        /* JADX INFO: renamed from: v */
        public static a m72620v(AbstractC17569k0 abstractC17569k0, Object obj, Object obj2) {
            return new a(abstractC17569k0, obj, obj2);
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: b */
        public int mo72297b(Object obj) {
            Object obj2;
            AbstractC17569k0 abstractC17569k0 = this.f75904e;
            if (f75985h.equals(obj) && (obj2 = this.f75987g) != null) {
                obj = obj2;
            }
            return abstractC17569k0.mo72297b(obj);
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: g */
        public AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
            this.f75904e.mo72298g(i10, bVar, z10);
            if (Objects.equals(bVar.f89515b, this.f75987g) && z10) {
                bVar.f89515b = f75985h;
            }
            return bVar;
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: m */
        public Object mo72300m(int i10) {
            Object objMo72300m = this.f75904e.mo72300m(i10);
            return Objects.equals(objMo72300m, this.f75987g) ? f75985h : objMo72300m;
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: o */
        public AbstractC17569k0.c mo72301o(int i10, AbstractC17569k0.c cVar, long j10) {
            this.f75904e.mo72301o(i10, cVar, j10);
            if (Objects.equals(cVar.f89537a, this.f75986f)) {
                cVar.f89537a = AbstractC17569k0.c.f89527q;
            }
            return cVar;
        }

        /* JADX INFO: renamed from: t */
        public a m72621t(AbstractC17569k0 abstractC17569k0) {
            return new a(abstractC17569k0, this.f75986f, this.f75987g);
        }
    }

    /* JADX INFO: renamed from: f3.z$b */
    public static final class b extends AbstractC17569k0 {

        /* JADX INFO: renamed from: e */
        public final C17590w f75988e;

        public b(C17590w c17590w) {
            this.f75988e = c17590w;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: b */
        public int mo72297b(Object obj) {
            return obj == a.f75985h ? 0 : -1;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: g */
        public AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
            bVar.m85757t(z10 ? 0 : null, z10 ? a.f75985h : null, 0, -9223372036854775807L, 0L, C17548a.f89363g, true);
            return bVar;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: i */
        public int mo72299i() {
            return 1;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: m */
        public Object mo72300m(int i10) {
            return a.f75985h;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: o */
        public AbstractC17569k0.c mo72301o(int i10, AbstractC17569k0.c cVar, long j10) {
            cVar.m85764g(AbstractC17569k0.c.f89527q, this.f75988e, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            cVar.f89547k = true;
            return cVar;
        }

        @Override // p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: p */
        public int mo72302p() {
            return 1;
        }
    }

    public C13560z(InterfaceC13505c0 interfaceC13505c0, boolean z10) {
        super(interfaceC13505c0);
        this.f75977m = z10 && interfaceC13505c0.mo72282c();
        this.f75978n = new AbstractC17569k0.c();
        this.f75979o = new AbstractC17569k0.b();
        AbstractC17569k0 abstractC17569k0Mo72283d = interfaceC13505c0.mo72283d();
        if (abstractC17569k0Mo72283d == null) {
            this.f75980p = a.m72619u(interfaceC13505c0.mo72280a());
        } else {
            this.f75980p = a.m72620v(abstractC17569k0Mo72283d, null, null);
            this.f75984t = true;
        }
    }

    @Override // p321f3.AbstractC13516g, p321f3.AbstractC13498a
    /* JADX INFO: renamed from: A */
    public void mo72232A() {
        this.f75983s = false;
        this.f75982r = false;
        super.mo72232A();
    }

    @Override // p321f3.AbstractC13533l1
    /* JADX INFO: renamed from: H */
    public InterfaceC13505c0.b mo72402H(InterfaceC13505c0.b bVar) {
        return bVar.m72294a(m72614S(bVar.f75577a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // p321f3.AbstractC13533l1
    /* JADX INFO: renamed from: O */
    public void mo72331O(AbstractC17569k0 abstractC17569k0) {
        long j10;
        InterfaceC13505c0.b bVarM72294a;
        if (this.f75983s) {
            this.f75980p = this.f75980p.m72621t(abstractC17569k0);
            C13558y c13558y = this.f75981q;
            if (c13558y != null) {
                m72617V(c13558y.m72557n());
            }
        } else {
            if (!abstractC17569k0.m85736q()) {
                abstractC17569k0.m85735n(0, this.f75978n);
                long jM85760c = this.f75978n.m85760c();
                Object obj = this.f75978n.f89537a;
                C13558y c13558y2 = this.f75981q;
                if (c13558y2 != null) {
                    long jM72558q = c13558y2.m72558q();
                    this.f75980p.mo72528h(this.f75981q.f75930a.f75577a, this.f75979o);
                    long jM85751n = this.f75979o.m85751n() + jM72558q;
                    if (jM85751n != this.f75980p.m85735n(0, this.f75978n).m85760c()) {
                        j10 = jM85751n;
                    } else {
                        j10 = jM85760c;
                    }
                } else {
                    j10 = jM85760c;
                }
                Pair<Object, Long> pairM85733j = abstractC17569k0.m85733j(this.f75978n, this.f75979o, 0, j10);
                Object obj2 = pairM85733j.first;
                long jLongValue = ((Long) pairM85733j.second).longValue();
                this.f75980p = this.f75984t ? this.f75980p.m72621t(abstractC17569k0) : a.m72620v(abstractC17569k0, obj, obj2);
                C13558y c13558y3 = this.f75981q;
                if (c13558y3 != null && m72617V(jLongValue)) {
                    InterfaceC13505c0.b bVar = c13558y3.f75930a;
                    bVarM72294a = bVar.m72294a(m72615T(bVar.f75577a));
                }
                this.f75984t = true;
                this.f75983s = true;
                m72250z(this.f75980p);
                if (bVarM72294a != null) {
                    ((C13558y) C18598a.m90016e(this.f75981q)).m72556l(bVarM72294a);
                }
            }
            this.f75980p = this.f75984t ? this.f75980p.m72621t(abstractC17569k0) : a.m72620v(abstractC17569k0, AbstractC17569k0.c.f89527q, a.f75985h);
        }
        bVarM72294a = null;
        this.f75984t = true;
        this.f75983s = true;
        m72250z(this.f75980p);
        if (bVarM72294a != null) {
            ((C13558y) C18598a.m90016e(this.f75981q)).m72556l(bVarM72294a);
        }
    }

    @Override // p321f3.AbstractC13533l1
    /* JADX INFO: renamed from: Q */
    public void mo72410Q() {
        if (this.f75977m) {
            return;
        }
        this.f75982r = true;
        m72409P();
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public C13558y mo72285k(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        C13558y c13558y = new C13558y(bVar, interfaceC14464b, j10);
        c13558y.m72563w(this.f75731k);
        if (this.f75983s) {
            c13558y.m72556l(bVar.m72294a(m72615T(bVar.f75577a)));
            return c13558y;
        }
        this.f75981q = c13558y;
        if (!this.f75982r) {
            this.f75982r = true;
            m72409P();
        }
        return c13558y;
    }

    /* JADX INFO: renamed from: S */
    public final Object m72614S(Object obj) {
        return (this.f75980p.f75987g == null || !this.f75980p.f75987g.equals(obj)) ? obj : a.f75985h;
    }

    /* JADX INFO: renamed from: T */
    public final Object m72615T(Object obj) {
        return (this.f75980p.f75987g == null || !obj.equals(a.f75985h)) ? obj : this.f75980p.f75987g;
    }

    /* JADX INFO: renamed from: U */
    public AbstractC17569k0 m72616U() {
        return this.f75980p;
    }

    /* JADX INFO: renamed from: V */
    public final boolean m72617V(long j10) {
        C13558y c13558y = this.f75981q;
        int iMo72297b = this.f75980p.mo72297b(c13558y.f75930a.f75577a);
        if (iMo72297b == -1) {
            return false;
        }
        long j11 = this.f75980p.m85732f(iMo72297b, this.f75979o).f89517d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        c13558y.m72561t(j10);
        return true;
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: f */
    public void mo72284f(InterfaceC13502b0 interfaceC13502b0) {
        ((C13558y) interfaceC13502b0).m72562u();
        if (interfaceC13502b0 == this.f75981q) {
            this.f75981q = null;
        }
    }

    @Override // p321f3.AbstractC13533l1, p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: o */
    public void mo72286o(C17590w c17590w) {
        if (this.f75984t) {
            this.f75980p = this.f75980p.m72621t(new C13521h1(this.f75980p.f75904e, c17590w));
        } else {
            this.f75980p = a.m72619u(c17590w);
        }
        this.f75731k.mo72286o(c17590w);
    }
}
