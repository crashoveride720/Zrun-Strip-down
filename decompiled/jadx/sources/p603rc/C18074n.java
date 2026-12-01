package p603rc;

import android.util.Pair;
import p438kd.InterfaceC15294b;
import p438kd.InterfaceC15313k0;
import p456ld.C15678a;
import p456ld.C15703m0;
import p640tb.AbstractC18809l3;
import p640tb.C18863x1;
import sc.C18457c;

/* JADX INFO: renamed from: rc.n */
/* JADX INFO: loaded from: classes3.dex */
public final class C18074n extends AbstractC18056e<Void> {

    /* JADX INFO: renamed from: k */
    public final InterfaceC18082r f92936k;

    /* JADX INFO: renamed from: l */
    public final boolean f92937l;

    /* JADX INFO: renamed from: m */
    public final AbstractC18809l3.d f92938m;

    /* JADX INFO: renamed from: n */
    public final AbstractC18809l3.b f92939n;

    /* JADX INFO: renamed from: o */
    public a f92940o;

    /* JADX INFO: renamed from: p */
    public C18072m f92941p;

    /* JADX INFO: renamed from: q */
    public boolean f92942q;

    /* JADX INFO: renamed from: r */
    public boolean f92943r;

    /* JADX INFO: renamed from: s */
    public boolean f92944s;

    /* JADX INFO: renamed from: rc.n$a */
    public static final class a extends AbstractC18066j {

        /* JADX INFO: renamed from: f */
        public static final Object f92945f = new Object();

        /* JADX INFO: renamed from: d */
        public final Object f92946d;

        /* JADX INFO: renamed from: e */
        public final Object f92947e;

        public a(AbstractC18809l3 abstractC18809l3, Object obj, Object obj2) {
            super(abstractC18809l3);
            this.f92946d = obj;
            this.f92947e = obj2;
        }

        /* JADX INFO: renamed from: A */
        public static a m88208A(AbstractC18809l3 abstractC18809l3, Object obj, Object obj2) {
            return new a(abstractC18809l3, obj, obj2);
        }

        /* JADX INFO: renamed from: z */
        public static a m88210z(C18863x1 c18863x1) {
            return new a(new b(c18863x1), AbstractC18809l3.d.f95550r, f92945f);
        }

        @Override // p603rc.AbstractC18066j, p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: f */
        public int mo88169f(Object obj) {
            Object obj2;
            AbstractC18809l3 abstractC18809l3 = this.f92894c;
            if (f92945f.equals(obj) && (obj2 = this.f92947e) != null) {
                obj = obj2;
            }
            return abstractC18809l3.mo88169f(obj);
        }

        @Override // p603rc.AbstractC18066j, p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: k */
        public AbstractC18809l3.b mo88086k(int i10, AbstractC18809l3.b bVar, boolean z10) {
            this.f92894c.mo88086k(i10, bVar, z10);
            if (C15703m0.m80620c(bVar.f95540b, this.f92947e) && z10) {
                bVar.f95540b = f92945f;
            }
            return bVar;
        }

        @Override // p603rc.AbstractC18066j, p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: q */
        public Object mo88174q(int i10) {
            Object objMo88174q = this.f92894c.mo88174q(i10);
            return C15703m0.m80620c(objMo88174q, this.f92947e) ? f92945f : objMo88174q;
        }

        @Override // p603rc.AbstractC18066j, p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: s */
        public AbstractC18809l3.d mo88087s(int i10, AbstractC18809l3.d dVar, long j10) {
            this.f92894c.mo88087s(i10, dVar, j10);
            if (C15703m0.m80620c(dVar.f95554a, this.f92946d)) {
                dVar.f95554a = AbstractC18809l3.d.f95550r;
            }
            return dVar;
        }

        /* JADX INFO: renamed from: y */
        public a m88211y(AbstractC18809l3 abstractC18809l3) {
            return new a(abstractC18809l3, this.f92946d, this.f92947e);
        }
    }

    /* JADX INFO: renamed from: rc.n$b */
    public static final class b extends AbstractC18809l3 {

        /* JADX INFO: renamed from: c */
        public final C18863x1 f92948c;

        public b(C18863x1 c18863x1) {
            this.f92948c = c18863x1;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: f */
        public int mo88169f(Object obj) {
            return obj == a.f92945f ? 0 : -1;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: k */
        public AbstractC18809l3.b mo88086k(int i10, AbstractC18809l3.b bVar, boolean z10) {
            bVar.m91378w(z10 ? 0 : null, z10 ? a.f92945f : null, 0, -9223372036854775807L, 0L, C18457c.f94130g, true);
            return bVar;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: m */
        public int mo88172m() {
            return 1;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: q */
        public Object mo88174q(int i10) {
            return a.f92945f;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: s */
        public AbstractC18809l3.d mo88087s(int i10, AbstractC18809l3.d dVar, long j10) {
            dVar.m91387i(AbstractC18809l3.d.f95550r, this.f92948c, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0L, -9223372036854775807L, 0, 0, 0L);
            dVar.f95565l = true;
            return dVar;
        }

        @Override // p640tb.AbstractC18809l3
        /* JADX INFO: renamed from: t */
        public int mo88175t() {
            return 1;
        }
    }

    public C18074n(InterfaceC18082r interfaceC18082r, boolean z10) {
        this.f92936k = interfaceC18082r;
        this.f92937l = z10 && interfaceC18082r.m88227c();
        this.f92938m = new AbstractC18809l3.d();
        this.f92939n = new AbstractC18809l3.b();
        AbstractC18809l3 abstractC18809l3M88228d = interfaceC18082r.m88228d();
        if (abstractC18809l3M88228d == null) {
            this.f92940o = a.m88210z(interfaceC18082r.mo88082a());
        } else {
            this.f92940o = a.m88208A(abstractC18809l3M88228d, null, null);
            this.f92944s = true;
        }
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public C18072m mo88084e(InterfaceC18082r.b bVar, InterfaceC15294b interfaceC15294b, long j10) {
        C18072m c18072m = new C18072m(bVar, interfaceC15294b, j10);
        c18072m.m88193w(this.f92936k);
        if (this.f92943r) {
            c18072m.m88186j(bVar.m88229c(m88203I(bVar.f92961a)));
            return c18072m;
        }
        this.f92941p = c18072m;
        if (!this.f92942q) {
            this.f92942q = true;
            m88095F(null, this.f92936k);
        }
        return c18072m;
    }

    /* JADX INFO: renamed from: H */
    public final Object m88202H(Object obj) {
        return (this.f92940o.f92947e == null || !this.f92940o.f92947e.equals(obj)) ? obj : a.f92945f;
    }

    /* JADX INFO: renamed from: I */
    public final Object m88203I(Object obj) {
        return (this.f92940o.f92947e == null || !obj.equals(a.f92945f)) ? obj : this.f92940o.f92947e;
    }

    @Override // p603rc.AbstractC18056e
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public InterfaceC18082r.b mo88091B(Void r10, InterfaceC18082r.b bVar) {
        return bVar.m88229c(m88202H(bVar.f92961a));
    }

    /* JADX INFO: renamed from: K */
    public AbstractC18809l3 m88205K() {
        return this.f92940o;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // p603rc.AbstractC18056e
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void mo88094E(Void r13, InterfaceC18082r interfaceC18082r, AbstractC18809l3 abstractC18809l3) {
        long j10;
        InterfaceC18082r.b bVarM88229c;
        if (this.f92943r) {
            this.f92940o = this.f92940o.m88211y(abstractC18809l3);
            C18072m c18072m = this.f92941p;
            if (c18072m != null) {
                m88207M(c18072m.m88187l());
            }
        } else {
            if (!abstractC18809l3.m91354u()) {
                abstractC18809l3.m91353r(0, this.f92938m);
                long jM91384e = this.f92938m.m91384e();
                Object obj = this.f92938m.f95554a;
                C18072m c18072m2 = this.f92941p;
                if (c18072m2 != null) {
                    long jM88188n = c18072m2.m88188n();
                    this.f92940o.mo90918l(this.f92941p.f92926a.f92961a, this.f92939n);
                    long jM91373q = this.f92939n.m91373q() + jM88188n;
                    if (jM91373q != this.f92940o.m91353r(0, this.f92938m).m91384e()) {
                        j10 = jM91373q;
                    } else {
                        j10 = jM91384e;
                    }
                } else {
                    j10 = jM91384e;
                }
                Pair<Object, Long> pairM91351n = abstractC18809l3.m91351n(this.f92938m, this.f92939n, 0, j10);
                Object obj2 = pairM91351n.first;
                long jLongValue = ((Long) pairM91351n.second).longValue();
                this.f92940o = this.f92944s ? this.f92940o.m88211y(abstractC18809l3) : a.m88208A(abstractC18809l3, obj, obj2);
                C18072m c18072m3 = this.f92941p;
                if (c18072m3 != null) {
                    m88207M(jLongValue);
                    InterfaceC18082r.b bVar = c18072m3.f92926a;
                    bVarM88229c = bVar.m88229c(m88203I(bVar.f92961a));
                }
                this.f92944s = true;
                this.f92943r = true;
                m87999y(this.f92940o);
                if (bVarM88229c != null) {
                    ((C18072m) C15678a.m80393e(this.f92941p)).m88186j(bVarM88229c);
                }
            }
            this.f92940o = this.f92944s ? this.f92940o.m88211y(abstractC18809l3) : a.m88208A(abstractC18809l3, AbstractC18809l3.d.f95550r, a.f92945f);
        }
        bVarM88229c = null;
        this.f92944s = true;
        this.f92943r = true;
        m87999y(this.f92940o);
        if (bVarM88229c != null) {
            ((C18072m) C15678a.m80393e(this.f92941p)).m88186j(bVarM88229c);
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m88207M(long j10) {
        C18072m c18072m = this.f92941p;
        int iMo88169f = this.f92940o.mo88169f(c18072m.f92926a.f92961a);
        if (iMo88169f == -1) {
            return;
        }
        long j11 = this.f92940o.m91350j(iMo88169f, this.f92939n).f95542d;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        c18072m.m88191u(j10);
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: a */
    public C18863x1 mo88082a() {
        return this.f92936k.mo88082a();
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: b */
    public void mo88083b() {
    }

    @Override // p603rc.InterfaceC18082r
    /* JADX INFO: renamed from: f */
    public void mo88085f(InterfaceC18078p interfaceC18078p) {
        ((C18072m) interfaceC18078p).m88192v();
        if (interfaceC18078p == this.f92941p) {
            this.f92941p = null;
        }
    }

    @Override // p603rc.AbstractC18056e, p603rc.AbstractC18048a
    /* JADX INFO: renamed from: x */
    public void mo87998x(InterfaceC15313k0 interfaceC15313k0) {
        super.mo87998x(interfaceC15313k0);
        if (this.f92937l) {
            return;
        }
        this.f92942q = true;
        m88095F(null, this.f92936k);
    }

    @Override // p603rc.AbstractC18056e, p603rc.AbstractC18048a
    /* JADX INFO: renamed from: z */
    public void mo88000z() {
        this.f92943r = false;
        this.f92942q = false;
        super.mo88000z();
    }
}
