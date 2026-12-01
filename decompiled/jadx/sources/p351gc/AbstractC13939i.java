package p351gc;

import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p640tb.C18822o1;
import p754yb.C20603v;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: gc.i */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC13939i {

    /* JADX INFO: renamed from: b */
    public InterfaceC20606y f77313b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20591j f77314c;

    /* JADX INFO: renamed from: d */
    public InterfaceC13937g f77315d;

    /* JADX INFO: renamed from: e */
    public long f77316e;

    /* JADX INFO: renamed from: f */
    public long f77317f;

    /* JADX INFO: renamed from: g */
    public long f77318g;

    /* JADX INFO: renamed from: h */
    public int f77319h;

    /* JADX INFO: renamed from: i */
    public int f77320i;

    /* JADX INFO: renamed from: k */
    public long f77322k;

    /* JADX INFO: renamed from: l */
    public boolean f77323l;

    /* JADX INFO: renamed from: m */
    public boolean f77324m;

    /* JADX INFO: renamed from: a */
    public final C13935e f77312a = new C13935e();

    /* JADX INFO: renamed from: j */
    public b f77321j = new b();

    /* JADX INFO: renamed from: gc.i$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C18822o1 f77325a;

        /* JADX INFO: renamed from: b */
        public InterfaceC13937g f77326b;
    }

    /* JADX INFO: renamed from: gc.i$c */
    public static final class c implements InterfaceC13937g {
        public c() {
        }

        @Override // p351gc.InterfaceC13937g
        /* JADX INFO: renamed from: a */
        public long mo73715a(InterfaceC20590i interfaceC20590i) {
            return -1L;
        }

        @Override // p351gc.InterfaceC13937g
        /* JADX INFO: renamed from: b */
        public InterfaceC20604w mo73716b() {
            return new InterfaceC20604w.b(-9223372036854775807L);
        }

        @Override // p351gc.InterfaceC13937g
        /* JADX INFO: renamed from: c */
        public void mo73717c(long j10) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m73745a() {
        C15678a.m80396h(this.f77313b);
        C15703m0.m80634j(this.f77314c);
    }

    /* JADX INFO: renamed from: b */
    public long m73746b(long j10) {
        return (j10 * 1000000) / ((long) this.f77320i);
    }

    /* JADX INFO: renamed from: c */
    public long m73747c(long j10) {
        return (((long) this.f77320i) * j10) / 1000000;
    }

    /* JADX INFO: renamed from: d */
    public void m73748d(InterfaceC20591j interfaceC20591j, InterfaceC20606y interfaceC20606y) {
        this.f77314c = interfaceC20591j;
        this.f77313b = interfaceC20606y;
        mo73726l(true);
    }

    /* JADX INFO: renamed from: e */
    public void mo73749e(long j10) {
        this.f77318g = j10;
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo73724f(C15681b0 c15681b0);

    /* JADX INFO: renamed from: g */
    public final int m73750g(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        m73745a();
        int i10 = this.f77319h;
        if (i10 == 0) {
            return m73752j(interfaceC20590i);
        }
        if (i10 == 1) {
            interfaceC20590i.mo97094i((int) this.f77317f);
            this.f77319h = 2;
            return 0;
        }
        if (i10 == 2) {
            C15703m0.m80634j(this.f77315d);
            return m73753k(interfaceC20590i, c20603v);
        }
        if (i10 == 3) {
            return -1;
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public abstract boolean mo73725h(C15681b0 c15681b0, long j10, b bVar) throws IOException;

    /* JADX INFO: renamed from: i */
    public final boolean m73751i(InterfaceC20590i interfaceC20590i) throws IOException {
        while (this.f77312a.m73735d(interfaceC20590i)) {
            this.f77322k = interfaceC20590i.getPosition() - this.f77317f;
            if (!mo73725h(this.f77312a.m73734c(), this.f77317f, this.f77321j)) {
                return true;
            }
            this.f77317f = interfaceC20590i.getPosition();
        }
        this.f77319h = 3;
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final int m73752j(InterfaceC20590i interfaceC20590i) throws IOException {
        if (!m73751i(interfaceC20590i)) {
            return -1;
        }
        C18822o1 c18822o1 = this.f77321j.f77325a;
        this.f77320i = c18822o1.f95628z;
        if (!this.f77324m) {
            this.f77313b.mo88149e(c18822o1);
            this.f77324m = true;
        }
        InterfaceC13937g interfaceC13937g = this.f77321j.f77326b;
        if (interfaceC13937g != null) {
            this.f77315d = interfaceC13937g;
        } else if (interfaceC20590i.getLength() == -1) {
            this.f77315d = new c();
        } else {
            C13936f c13936fM73733b = this.f77312a.m73733b();
            this.f77315d = new C13931a(this, this.f77317f, interfaceC20590i.getLength(), c13936fM73733b.f77306h + c13936fM73733b.f77307i, c13936fM73733b.f77301c, (c13936fM73733b.f77300b & 4) != 0);
        }
        this.f77319h = 2;
        this.f77312a.m73737f();
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m73753k(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        long jMo73715a = this.f77315d.mo73715a(interfaceC20590i);
        if (jMo73715a >= 0) {
            c20603v.f101369a = jMo73715a;
            return 1;
        }
        if (jMo73715a < -1) {
            mo73749e(-(jMo73715a + 2));
        }
        if (!this.f77323l) {
            this.f77314c.mo9216u((InterfaceC20604w) C15678a.m80396h(this.f77315d.mo73716b()));
            this.f77323l = true;
        }
        if (this.f77322k <= 0 && !this.f77312a.m73735d(interfaceC20590i)) {
            this.f77319h = 3;
            return -1;
        }
        this.f77322k = 0L;
        C15681b0 c15681b0M73734c = this.f77312a.m73734c();
        long jMo73724f = mo73724f(c15681b0M73734c);
        if (jMo73724f >= 0) {
            long j10 = this.f77318g;
            if (j10 + jMo73724f >= this.f77316e) {
                long jM73746b = m73746b(j10);
                this.f77313b.m97150a(c15681b0M73734c, c15681b0M73734c.m80441f());
                this.f77313b.mo88146b(jM73746b, 1, c15681b0M73734c.m80441f(), 0, null);
                this.f77316e = -1L;
            }
        }
        this.f77318g += jMo73724f;
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public void mo73726l(boolean z10) {
        if (z10) {
            this.f77321j = new b();
            this.f77317f = 0L;
            this.f77319h = 0;
        } else {
            this.f77319h = 1;
        }
        this.f77316e = -1L;
        this.f77318g = 0L;
    }

    /* JADX INFO: renamed from: m */
    public final void m73754m(long j10, long j11) {
        this.f77312a.m73736e();
        if (j10 == 0) {
            mo73726l(!this.f77323l);
        } else if (this.f77319h != 0) {
            this.f77316e = m73747c(j11);
            ((InterfaceC13937g) C15703m0.m80634j(this.f77315d)).mo73717c(this.f77316e);
            this.f77319h = 2;
        }
    }
}
