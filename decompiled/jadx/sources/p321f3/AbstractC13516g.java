package p321f3;

import android.os.Handler;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import p025b3.InterfaceC1507t;
import p567q2.AbstractC17569k0;
import p631t2.C18598a;
import p631t2.C18643w0;
import p671v2.InterfaceC19176a0;

/* JADX INFO: renamed from: f3.g */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC13516g<T> extends AbstractC13498a {

    /* JADX INFO: renamed from: h */
    public final HashMap<T, b<T>> f75683h = new HashMap<>();

    /* JADX INFO: renamed from: i */
    public Handler f75684i;

    /* JADX INFO: renamed from: j */
    public InterfaceC19176a0 f75685j;

    /* JADX INFO: renamed from: f3.g$a */
    public final class a implements InterfaceC13526j0, InterfaceC1507t {

        /* JADX INFO: renamed from: a */
        public final T f75686a;

        /* JADX INFO: renamed from: b */
        public InterfaceC13526j0.a f75687b;

        /* JADX INFO: renamed from: c */
        public InterfaceC1507t.a f75688c;

        public a(T t10) {
            this.f75687b = AbstractC13516g.this.m72244t(null);
            this.f75688c = AbstractC13516g.this.m72242r(null);
            this.f75686a = t10;
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: C */
        public void mo72363C(int i10, InterfaceC13505c0.b bVar, C13499a0 c13499a0) {
            if (m72368c(i10, bVar)) {
                this.f75687b.m72384j(m72369p(c13499a0, bVar));
            }
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: D */
        public void mo72364D(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0, IOException iOException, boolean z10) {
            if (m72368c(i10, bVar)) {
                this.f75687b.m72390p(c13556x, m72369p(c13499a0, bVar), iOException, z10);
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: F */
        public void mo7951F(int i10, InterfaceC13505c0.b bVar) {
            if (m72368c(i10, bVar)) {
                this.f75688c.m7965i();
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: H */
        public void mo7952H(int i10, InterfaceC13505c0.b bVar) {
            if (m72368c(i10, bVar)) {
                this.f75688c.m7966j();
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: J */
        public void mo7953J(int i10, InterfaceC13505c0.b bVar) {
            if (m72368c(i10, bVar)) {
                this.f75688c.m7969m();
            }
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: K */
        public void mo72365K(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0, int i11) {
            if (m72368c(i10, bVar)) {
                this.f75687b.m72392r(c13556x, m72369p(c13499a0, bVar), i11);
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: M */
        public void mo7954M(int i10, InterfaceC13505c0.b bVar) {
            if (m72368c(i10, bVar)) {
                this.f75688c.m7964h();
            }
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: U */
        public void mo72366U(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0) {
            if (m72368c(i10, bVar)) {
                this.f75687b.m72388n(c13556x, m72369p(c13499a0, bVar));
            }
        }

        @Override // p321f3.InterfaceC13526j0
        /* JADX INFO: renamed from: V */
        public void mo72367V(int i10, InterfaceC13505c0.b bVar, C13556x c13556x, C13499a0 c13499a0) {
            if (m72368c(i10, bVar)) {
                this.f75687b.m72386l(c13556x, m72369p(c13499a0, bVar));
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: X */
        public void mo7955X(int i10, InterfaceC13505c0.b bVar, Exception exc) {
            if (m72368c(i10, bVar)) {
                this.f75688c.m7968l(exc);
            }
        }

        @Override // p025b3.InterfaceC1507t
        /* JADX INFO: renamed from: Y */
        public void mo7956Y(int i10, InterfaceC13505c0.b bVar, int i11) {
            if (m72368c(i10, bVar)) {
                this.f75688c.m7967k(i11);
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m72368c(int i10, InterfaceC13505c0.b bVar) {
            InterfaceC13505c0.b bVarMo72358C;
            if (bVar != null) {
                bVarMo72358C = AbstractC13516g.this.mo72358C(this.f75686a, bVar);
                if (bVarMo72358C == null) {
                    return false;
                }
            } else {
                bVarMo72358C = null;
            }
            int iMo72360E = AbstractC13516g.this.mo72360E(this.f75686a, i10);
            InterfaceC13526j0.a aVar = this.f75687b;
            if (aVar.f75713a != iMo72360E || !Objects.equals(aVar.f75714b, bVarMo72358C)) {
                this.f75687b = AbstractC13516g.this.m72243s(iMo72360E, bVarMo72358C);
            }
            InterfaceC1507t.a aVar2 = this.f75688c;
            if (aVar2.f6977a == iMo72360E && Objects.equals(aVar2.f6978b, bVarMo72358C)) {
                return true;
            }
            this.f75688c = AbstractC13516g.this.m72241q(iMo72360E, bVarMo72358C);
            return true;
        }

        /* JADX INFO: renamed from: p */
        public final C13499a0 m72369p(C13499a0 c13499a0, InterfaceC13505c0.b bVar) {
            long jMo72359D = AbstractC13516g.this.mo72359D(this.f75686a, c13499a0.f75568f, bVar);
            long jMo72359D2 = AbstractC13516g.this.mo72359D(this.f75686a, c13499a0.f75569g, bVar);
            return (jMo72359D == c13499a0.f75568f && jMo72359D2 == c13499a0.f75569g) ? c13499a0 : new C13499a0(c13499a0.f75563a, c13499a0.f75564b, c13499a0.f75565c, c13499a0.f75566d, c13499a0.f75567e, jMo72359D, jMo72359D2);
        }
    }

    /* JADX INFO: renamed from: f3.g$b */
    public static final class b<T> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13505c0 f75690a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC13505c0.c f75691b;

        /* JADX INFO: renamed from: c */
        public final AbstractC13516g<T>.a f75692c;

        public b(InterfaceC13505c0 interfaceC13505c0, InterfaceC13505c0.c cVar, AbstractC13516g<T>.a aVar) {
            this.f75690a = interfaceC13505c0;
            this.f75691b = cVar;
            this.f75692c = aVar;
        }
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: A */
    public void mo72232A() {
        for (b<T> bVar : this.f75683h.values()) {
            bVar.f75690a.mo72240p(bVar.f75691b);
            bVar.f75690a.mo72235i(bVar.f75692c);
            bVar.f75690a.mo72233e(bVar.f75692c);
        }
        this.f75683h.clear();
    }

    /* JADX INFO: renamed from: C */
    public abstract InterfaceC13505c0.b mo72358C(T t10, InterfaceC13505c0.b bVar);

    /* JADX INFO: renamed from: D */
    public long mo72359D(T t10, long j10, InterfaceC13505c0.b bVar) {
        return j10;
    }

    /* JADX INFO: renamed from: E */
    public int mo72360E(T t10, int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: F */
    public abstract void mo72361F(T t10, InterfaceC13505c0 interfaceC13505c0, AbstractC17569k0 abstractC17569k0);

    /* JADX INFO: renamed from: G */
    public final void m72362G(final T t10, InterfaceC13505c0 interfaceC13505c0) {
        C18598a.m90012a(!this.f75683h.containsKey(t10));
        InterfaceC13505c0.c cVar = new InterfaceC13505c0.c() { // from class: f3.f
            @Override // p321f3.InterfaceC13505c0.c
            /* JADX INFO: renamed from: a */
            public final void mo72296a(InterfaceC13505c0 interfaceC13505c1, AbstractC17569k0 abstractC17569k0) {
                this.f75675a.mo72361F(t10, interfaceC13505c1, abstractC17569k0);
            }
        };
        a aVar = new a(t10);
        this.f75683h.put(t10, new b<>(interfaceC13505c0, cVar, aVar));
        interfaceC13505c0.mo72234g((Handler) C18598a.m90016e(this.f75684i), aVar);
        interfaceC13505c0.mo72239n((Handler) C18598a.m90016e(this.f75684i), aVar);
        interfaceC13505c0.mo72237l(cVar, this.f75685j, m72247w());
        if (m72248x()) {
            return;
        }
        interfaceC13505c0.mo72238m(cVar);
    }

    @Override // p321f3.InterfaceC13505c0
    /* JADX INFO: renamed from: b */
    public void mo72281b() throws IOException {
        Iterator<b<T>> it = this.f75683h.values().iterator();
        while (it.hasNext()) {
            it.next().f75690a.mo72281b();
        }
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: u */
    public void mo72245u() {
        for (b<T> bVar : this.f75683h.values()) {
            bVar.f75690a.mo72238m(bVar.f75691b);
        }
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: v */
    public void mo72246v() {
        for (b<T> bVar : this.f75683h.values()) {
            bVar.f75690a.mo72236j(bVar.f75691b);
        }
    }

    @Override // p321f3.AbstractC13498a
    /* JADX INFO: renamed from: y */
    public void mo72249y(InterfaceC19176a0 interfaceC19176a0) {
        this.f75685j = interfaceC19176a0;
        this.f75684i = C18643w0.m90458y();
    }
}
