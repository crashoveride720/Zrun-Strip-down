package p321f3;

import com.efs.sdk.base.core.util.NetworkUtil;
import java.io.IOException;
import java.util.ArrayList;
import p384i3.InterfaceC14464b;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: f3.e */
/* JADX INFO: loaded from: classes.dex */
public final class C13510e extends AbstractC13533l1 {

    /* JADX INFO: renamed from: m */
    public final long f75630m;

    /* JADX INFO: renamed from: n */
    public final long f75631n;

    /* JADX INFO: renamed from: o */
    public final boolean f75632o;

    /* JADX INFO: renamed from: p */
    public final boolean f75633p;

    /* JADX INFO: renamed from: q */
    public final boolean f75634q;

    /* JADX INFO: renamed from: r */
    public final boolean f75635r;

    /* JADX INFO: renamed from: s */
    public final ArrayList<C13507d> f75636s;

    /* JADX INFO: renamed from: t */
    public final AbstractC17569k0.c f75637t;

    /* JADX INFO: renamed from: u */
    public c f75638u;

    /* JADX INFO: renamed from: v */
    public d f75639v;

    /* JADX INFO: renamed from: w */
    public long f75640w;

    /* JADX INFO: renamed from: x */
    public long f75641x;

    /* JADX INFO: renamed from: f3.e$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13505c0 f75642a;

        /* JADX INFO: renamed from: b */
        public long f75643b;

        /* JADX INFO: renamed from: e */
        public boolean f75646e;

        /* JADX INFO: renamed from: f */
        public boolean f75647f;

        /* JADX INFO: renamed from: g */
        public boolean f75648g;

        /* JADX INFO: renamed from: h */
        public boolean f75649h;

        /* JADX INFO: renamed from: d */
        public boolean f75645d = true;

        /* JADX INFO: renamed from: c */
        public long f75644c = Long.MIN_VALUE;

        public b(InterfaceC13505c0 interfaceC13505c0) {
            this.f75642a = (InterfaceC13505c0) C18598a.m90016e(interfaceC13505c0);
        }

        /* JADX INFO: renamed from: h */
        public C13510e m72340h() {
            this.f75649h = true;
            return new C13510e(this);
        }

        /* JADX INFO: renamed from: i */
        public b m72341i(boolean z10) {
            C18598a.m90018g(!this.f75649h);
            this.f75646e = z10;
            return this;
        }

        /* JADX INFO: renamed from: j */
        public b m72342j(boolean z10) {
            C18598a.m90018g(!this.f75649h);
            this.f75648g = z10;
            return this;
        }

        /* JADX INFO: renamed from: k */
        public b m72343k(boolean z10) {
            C18598a.m90018g(!this.f75649h);
            this.f75645d = z10;
            return this;
        }

        /* JADX INFO: renamed from: l */
        public b m72344l(long j10) {
            C18598a.m90018g(!this.f75649h);
            this.f75644c = j10;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public b m72345m(boolean z10) {
            C18598a.m90018g(!this.f75649h);
            this.f75647f = z10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        public b m72346n(long j10) {
            C18598a.m90012a(j10 >= 0);
            C18598a.m90018g(!this.f75649h);
            this.f75643b = j10;
            return this;
        }
    }

    /* JADX INFO: renamed from: f3.e$c */
    public static final class c extends AbstractC13552v {

        /* JADX INFO: renamed from: f */
        public final long f75650f;

        /* JADX INFO: renamed from: g */
        public final long f75651g;

        /* JADX INFO: renamed from: h */
        public final long f75652h;

        /* JADX INFO: renamed from: i */
        public final boolean f75653i;

        public c(AbstractC17569k0 abstractC17569k0, long j10, long j11, boolean z10) throws d {
            super(abstractC17569k0);
            if (j11 != Long.MIN_VALUE && j11 < j10) {
                throw new d(2, j10, j11);
            }
            boolean z11 = false;
            if (abstractC17569k0.mo72299i() != 1) {
                throw new d(0);
            }
            AbstractC17569k0.c cVarM85735n = abstractC17569k0.m85735n(0, new AbstractC17569k0.c());
            long jMax = Math.max(0L, j10);
            if (!z10 && !cVarM85735n.f89547k && jMax != 0 && !cVarM85735n.f89544h) {
                throw new d(1);
            }
            long jMax2 = j11 == Long.MIN_VALUE ? cVarM85735n.f89549m : Math.max(0L, j11);
            long j12 = cVarM85735n.f89549m;
            if (j12 != -9223372036854775807L) {
                jMax2 = jMax2 > j12 ? j12 : jMax2;
                if (jMax > jMax2) {
                    jMax = jMax2;
                }
            }
            this.f75650f = jMax;
            this.f75651g = jMax2;
            this.f75652h = jMax2 == -9223372036854775807L ? -9223372036854775807L : jMax2 - jMax;
            if (cVarM85735n.f89545i && (jMax2 == -9223372036854775807L || (j12 != -9223372036854775807L && jMax2 == j12))) {
                z11 = true;
            }
            this.f75653i = z11;
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: g */
        public AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
            this.f75904e.mo72298g(0, bVar, z10);
            long jM85751n = bVar.m85751n() - this.f75650f;
            long j10 = this.f75652h;
            return bVar.m85756s(bVar.f89514a, bVar.f89515b, 0, j10 != -9223372036854775807L ? j10 - jM85751n : -9223372036854775807L, jM85751n);
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: o */
        public AbstractC17569k0.c mo72301o(int i10, AbstractC17569k0.c cVar, long j10) {
            this.f75904e.mo72301o(0, cVar, 0L);
            long j11 = cVar.f89552p;
            long j12 = this.f75650f;
            cVar.f89552p = j11 + j12;
            cVar.f89549m = this.f75652h;
            cVar.f89545i = this.f75653i;
            long j13 = cVar.f89548l;
            if (j13 != -9223372036854775807L) {
                long jMax = Math.max(j13, j12);
                cVar.f89548l = jMax;
                long j14 = this.f75651g;
                if (j14 != -9223372036854775807L) {
                    jMax = Math.min(jMax, j14);
                }
                cVar.f89548l = jMax - this.f75650f;
            }
            long jM90425h1 = C18643w0.m90425h1(this.f75650f);
            long j15 = cVar.f89541e;
            if (j15 != -9223372036854775807L) {
                cVar.f89541e = j15 + jM90425h1;
            }
            long j16 = cVar.f89542f;
            if (j16 != -9223372036854775807L) {
                cVar.f89542f = j16 + jM90425h1;
            }
            return cVar;
        }
    }

    public C13510e(b bVar) {
        super(bVar.f75642a);
        this.f75630m = bVar.f75643b;
        this.f75631n = bVar.f75644c;
        this.f75632o = bVar.f75645d;
        this.f75633p = bVar.f75646e;
        this.f75634q = bVar.f75647f;
        this.f75635r = bVar.f75648g;
        this.f75636s = new ArrayList<>();
        this.f75637t = new AbstractC17569k0.c();
    }

    @Override // p321f3.AbstractC13516g, p321f3.AbstractC13498a
    /* JADX INFO: renamed from: A */
    public void mo72232A() {
        super.mo72232A();
        this.f75639v = null;
        this.f75638u = null;
    }

    @Override // p321f3.AbstractC13533l1
    /* JADX INFO: renamed from: O */
    public void mo72331O(AbstractC17569k0 abstractC17569k0) {
        if (this.f75639v != null) {
            return;
        }
        m72332R(abstractC17569k0);
    }

    /* JADX INFO: renamed from: R */
    public final void m72332R(AbstractC17569k0 abstractC17569k0) {
        long j10;
        abstractC17569k0.m85735n(0, this.f75637t);
        long jM85762e = this.f75637t.m85762e();
        long j11 = Long.MIN_VALUE;
        if (this.f75638u == null || this.f75636s.isEmpty() || this.f75633p) {
            j10 = this.f75630m;
            long j12 = this.f75631n;
            if (this.f75634q) {
                long jM85760c = this.f75637t.m85760c();
                j10 += jM85760c;
                j12 += jM85760c;
            }
            this.f75640w = jM85762e + j10;
            this.f75641x = this.f75631n != Long.MIN_VALUE ? jM85762e + j12 : Long.MIN_VALUE;
            int size = this.f75636s.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f75636s.get(i10).m72309u(this.f75640w, this.f75641x);
            }
            j11 = j12;
        } else {
            j10 = this.f75640w - jM85762e;
            if (this.f75631n != Long.MIN_VALUE) {
                j11 = this.f75641x - jM85762e;
            }
        }
        try {
            c cVar = new c(abstractC17569k0, j10, j11, this.f75635r);
            this.f75638u = cVar;
            m72250z(cVar);
        } catch (d e10) {
            this.f75639v = e10;
            for (int i11 = 0; i11 < this.f75636s.size(); i11++) {
                this.f75636s.get(i11).m72308s(this.f75639v);
            }
        }
    }

    @Override // p321f3.AbstractC13516g, p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: b */
    public void mo72281b() throws IOException {
        d dVar = this.f75639v;
        if (dVar != null) {
            throw dVar;
        }
        super.mo72281b();
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: f */
    public void mo72284f(InterfaceC13502b0 interfaceC13502b0) {
        C18598a.m90018g(this.f75636s.remove(interfaceC13502b0));
        this.f75731k.mo72284f(((C13507d) interfaceC13502b0).f75597a);
        if (!this.f75636s.isEmpty() || this.f75633p) {
            return;
        }
        m72332R(((c) C18598a.m90016e(this.f75638u)).f75904e);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: k */
    public InterfaceC13502b0 mo72285k(InterfaceC13505c0.b bVar, InterfaceC14464b interfaceC14464b, long j10) {
        C13507d c13507d = new C13507d(this.f75731k.mo72285k(bVar, interfaceC14464b, j10), this.f75632o, this.f75640w, this.f75641x);
        this.f75636s.add(c13507d);
        return c13507d;
    }

    /* JADX INFO: renamed from: f3.e$d */
    public static final class d extends IOException {

        /* JADX INFO: renamed from: a */
        public final int f75654a;

        public d(int i10, long j10, long j11) {
            super("Illegal clipping: " + m72347a(i10, j10, j11));
            this.f75654a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static String m72347a(int i10, long j10, long j11) {
            if (i10 == 0) {
                return "invalid period count";
            }
            if (i10 == 1) {
                return "not seekable to start";
            }
            if (i10 != 2) {
                return NetworkUtil.NETWORK_CLASS_UNKNOWN;
            }
            C18598a.m90018g((j10 == -9223372036854775807L || j11 == -9223372036854775807L) ? false : true);
            return "start exceeds end. Start time: " + j10 + ", End time: " + j11;
        }

        public d(int i10) {
            this(i10, -9223372036854775807L, -9223372036854775807L);
        }
    }
}
