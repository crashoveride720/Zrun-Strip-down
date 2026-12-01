package p655ub;

import android.os.Looper;
import android.util.SparseArray;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.google.android.exoplayer2.metadata.Metadata;
import id.C14607u;
import id.C14612z;
import java.io.IOException;
import java.util.List;
import kg.AbstractC15348b0;
import kg.AbstractC15407z;
import kg.C15369i0;
import md.C15977z;
import p416jg.C14888k;
import p456ld.C15678a;
import p456ld.C15702m;
import p456ld.C15703m0;
import p456ld.C15709r;
import p456ld.InterfaceC15684d;
import p456ld.InterfaceC15706o;
import p603rc.C18070l;
import p603rc.C18076o;
import p603rc.C18080q;
import p603rc.C18081q0;
import p603rc.InterfaceC18082r;
import p640tb.AbstractC18809l3;
import p640tb.C18758b2;
import p640tb.C18818n2;
import p640tb.C18822o1;
import p640tb.C18825p;
import p640tb.C18833q2;
import p640tb.C18834q3;
import p640tb.C18835r;
import p640tb.C18863x1;
import p640tb.InterfaceC18838r2;
import p679vb.C19292e;
import p701wb.C19690e;
import p701wb.C19694i;
import p755yc.C20609b;

/* JADX INFO: renamed from: ub.n1 */
/* JADX INFO: loaded from: classes3.dex */
public class C19024n1 implements InterfaceC18983a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15684d f96572a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18809l3.b f96573b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18809l3.d f96574c;

    /* JADX INFO: renamed from: d */
    public final a f96575d;

    /* JADX INFO: renamed from: e */
    public final SparseArray<InterfaceC18986b.a> f96576e;

    /* JADX INFO: renamed from: f */
    public C15709r<InterfaceC18986b> f96577f;

    /* JADX INFO: renamed from: g */
    public InterfaceC18838r2 f96578g;

    /* JADX INFO: renamed from: h */
    public InterfaceC15706o f96579h;

    /* JADX INFO: renamed from: i */
    public boolean f96580i;

    /* JADX INFO: renamed from: ub.n1$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final AbstractC18809l3.b f96581a;

        /* JADX INFO: renamed from: b */
        public AbstractC15407z<InterfaceC18082r.b> f96582b = AbstractC15407z.m79719C();

        /* JADX INFO: renamed from: c */
        public AbstractC15348b0<InterfaceC18082r.b, AbstractC18809l3> f96583c = AbstractC15348b0.m79337p();

        /* JADX INFO: renamed from: d */
        public InterfaceC18082r.b f96584d;

        /* JADX INFO: renamed from: e */
        public InterfaceC18082r.b f96585e;

        /* JADX INFO: renamed from: f */
        public InterfaceC18082r.b f96586f;

        public a(AbstractC18809l3.b bVar) {
            this.f96581a = bVar;
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC18082r.b m92383c(InterfaceC18838r2 interfaceC18838r2, AbstractC15407z<InterfaceC18082r.b> abstractC15407z, InterfaceC18082r.b bVar, AbstractC18809l3.b bVar2) {
            AbstractC18809l3 abstractC18809l3Mo91547m = interfaceC18838r2.mo91547m();
            int iMo91549o = interfaceC18838r2.mo91549o();
            Object objMo88174q = abstractC18809l3Mo91547m.m91354u() ? null : abstractC18809l3Mo91547m.mo88174q(iMo91549o);
            int iM91363g = (interfaceC18838r2.mo91539b() || abstractC18809l3Mo91547m.m91354u()) ? -1 : abstractC18809l3Mo91547m.m91350j(iMo91549o, bVar2).m91363g(C15703m0.m80659v0(interfaceC18838r2.getCurrentPosition()) - bVar2.m91373q());
            for (int i10 = 0; i10 < abstractC15407z.size(); i10++) {
                InterfaceC18082r.b bVar3 = abstractC15407z.get(i10);
                if (m92384i(bVar3, objMo88174q, interfaceC18838r2.mo91539b(), interfaceC18838r2.mo91545j(), interfaceC18838r2.mo91550q(), iM91363g)) {
                    return bVar3;
                }
            }
            if (abstractC15407z.isEmpty() && bVar != null && m92384i(bVar, objMo88174q, interfaceC18838r2.mo91539b(), interfaceC18838r2.mo91545j(), interfaceC18838r2.mo91550q(), iM91363g)) {
                return bVar;
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        public static boolean m92384i(InterfaceC18082r.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f92961a.equals(obj)) {
                return false;
            }
            if (z10 && bVar.f92962b == i10 && bVar.f92963c == i11) {
                return true;
            }
            return !z10 && bVar.f92962b == -1 && bVar.f92965e == i12;
        }

        /* JADX INFO: renamed from: b */
        public final void m92385b(AbstractC15348b0.a<InterfaceC18082r.b, AbstractC18809l3> aVar, InterfaceC18082r.b bVar, AbstractC18809l3 abstractC18809l3) {
            if (bVar == null) {
                return;
            }
            if (abstractC18809l3.mo88169f(bVar.f92961a) != -1) {
                aVar.mo79352f(bVar, abstractC18809l3);
                return;
            }
            AbstractC18809l3 abstractC18809l4 = this.f96583c.get(bVar);
            if (abstractC18809l4 != null) {
                aVar.mo79352f(bVar, abstractC18809l4);
            }
        }

        /* JADX INFO: renamed from: d */
        public InterfaceC18082r.b m92386d() {
            return this.f96584d;
        }

        /* JADX INFO: renamed from: e */
        public InterfaceC18082r.b m92387e() {
            if (this.f96582b.isEmpty()) {
                return null;
            }
            return (InterfaceC18082r.b) C15369i0.m79513f(this.f96582b);
        }

        /* JADX INFO: renamed from: f */
        public AbstractC18809l3 m92388f(InterfaceC18082r.b bVar) {
            return this.f96583c.get(bVar);
        }

        /* JADX INFO: renamed from: g */
        public InterfaceC18082r.b m92389g() {
            return this.f96585e;
        }

        /* JADX INFO: renamed from: h */
        public InterfaceC18082r.b m92390h() {
            return this.f96586f;
        }

        /* JADX INFO: renamed from: j */
        public void m92391j(InterfaceC18838r2 interfaceC18838r2) {
            this.f96584d = m92383c(interfaceC18838r2, this.f96582b, this.f96585e, this.f96581a);
        }

        /* JADX INFO: renamed from: k */
        public void m92392k(List<InterfaceC18082r.b> list, InterfaceC18082r.b bVar, InterfaceC18838r2 interfaceC18838r2) {
            this.f96582b = AbstractC15407z.m79735w(list);
            if (!list.isEmpty()) {
                this.f96585e = list.get(0);
                this.f96586f = (InterfaceC18082r.b) C15678a.m80393e(bVar);
            }
            if (this.f96584d == null) {
                this.f96584d = m92383c(interfaceC18838r2, this.f96582b, this.f96585e, this.f96581a);
            }
            m92394m(interfaceC18838r2.mo91547m());
        }

        /* JADX INFO: renamed from: l */
        public void m92393l(InterfaceC18838r2 interfaceC18838r2) {
            this.f96584d = m92383c(interfaceC18838r2, this.f96582b, this.f96585e, this.f96581a);
            m92394m(interfaceC18838r2.mo91547m());
        }

        /* JADX INFO: renamed from: m */
        public final void m92394m(AbstractC18809l3 abstractC18809l3) {
            AbstractC15407z<InterfaceC18082r.b> abstractC15407z;
            AbstractC15348b0.a<InterfaceC18082r.b, AbstractC18809l3> aVarM79332a = AbstractC15348b0.m79332a();
            if (this.f96582b.isEmpty()) {
                m92385b(aVarM79332a, this.f96585e, abstractC18809l3);
                if (!C14888k.m77276a(this.f96586f, this.f96585e)) {
                    m92385b(aVarM79332a, this.f96586f, abstractC18809l3);
                }
                if (!C14888k.m77276a(this.f96584d, this.f96585e) && !C14888k.m77276a(this.f96584d, this.f96586f)) {
                    m92385b(aVarM79332a, this.f96584d, abstractC18809l3);
                }
            } else {
                int i10 = 0;
                while (true) {
                    int size = this.f96582b.size();
                    abstractC15407z = this.f96582b;
                    if (i10 >= size) {
                        break;
                    }
                    m92385b(aVarM79332a, abstractC15407z.get(i10), abstractC18809l3);
                    i10++;
                }
                if (!abstractC15407z.contains(this.f96584d)) {
                    m92385b(aVarM79332a, this.f96584d, abstractC18809l3);
                }
            }
            this.f96583c = aVarM79332a.mo79349c();
        }
    }

    public C19024n1(InterfaceC15684d interfaceC15684d) {
        this.f96572a = (InterfaceC15684d) C15678a.m80393e(interfaceC15684d);
        this.f96577f = new C15709r<>(C15703m0.m80595K(), interfaceC15684d, new C15709r.b() { // from class: ub.w
            @Override // p456ld.C15709r.b
            /* JADX INFO: renamed from: a */
            public final void mo80705a(Object obj, C15702m c15702m) {
                C19024n1.m92329O((InterfaceC18986b) obj, c15702m);
            }
        });
        AbstractC18809l3.b bVar = new AbstractC18809l3.b();
        this.f96573b = bVar;
        this.f96574c = new AbstractC18809l3.d();
        this.f96575d = new a(bVar);
        this.f96576e = new SparseArray<>();
    }

    /* JADX INFO: renamed from: A0 */
    public static /* synthetic */ void m92309A0(InterfaceC18986b.a aVar, int i10, InterfaceC18838r2.e eVar, InterfaceC18838r2.e eVar2, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92300t(aVar, i10);
        interfaceC18986b.m92292p(aVar, eVar, eVar2, i10);
    }

    /* JADX INFO: renamed from: B0 */
    public static /* synthetic */ void m92310B0(InterfaceC18986b.a aVar, C18822o1 c18822o1, C19694i c19694i, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92293p0(aVar, c18822o1);
        interfaceC18986b.m92236A(aVar, c18822o1, c19694i);
        interfaceC18986b.m92261Z(aVar, 1, c18822o1);
    }

    /* JADX INFO: renamed from: C0 */
    public static /* synthetic */ void m92311C0(InterfaceC18986b.a aVar, C18822o1 c18822o1, C19694i c19694i, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92272f(aVar, c18822o1);
        interfaceC18986b.m92252Q(aVar, c18822o1, c19694i);
        interfaceC18986b.m92261Z(aVar, 2, c18822o1);
    }

    /* JADX INFO: renamed from: K */
    public static /* synthetic */ void m92321K(InterfaceC18986b.a aVar, C19690e c19690e, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92295q0(aVar, c19690e);
        interfaceC18986b.m92308z(aVar, 1, c19690e);
    }

    /* JADX INFO: renamed from: N0 */
    public static /* synthetic */ void m92328N0(InterfaceC18986b.a aVar, String str, long j10, long j11, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92303u0(aVar, str, j10);
        interfaceC18986b.m92256U(aVar, str, j11, j10);
        interfaceC18986b.m92260Y(aVar, 1, str, j10);
    }

    /* JADX INFO: renamed from: O */
    public static /* synthetic */ void m92329O(InterfaceC18986b interfaceC18986b, C15702m c15702m) {
    }

    /* JADX INFO: renamed from: O0 */
    public static /* synthetic */ void m92330O0(InterfaceC18986b.a aVar, String str, long j10, long j11, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92306x(aVar, str, j10);
        interfaceC18986b.m92258W(aVar, str, j11, j10);
        interfaceC18986b.m92260Y(aVar, 2, str, j10);
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ void m92331P(InterfaceC18986b.a aVar, C19690e c19690e, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92274g(aVar, c19690e);
        interfaceC18986b.m92284l(aVar, 2, c19690e);
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ void m92340U(InterfaceC18986b.a aVar, C19690e c19690e, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92266c(aVar, c19690e);
        interfaceC18986b.m92308z(aVar, 2, c19690e);
    }

    /* JADX INFO: renamed from: f0 */
    public static /* synthetic */ void m92351f0(InterfaceC18986b.a aVar, int i10, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92253R(aVar);
        interfaceC18986b.m92254S(aVar, i10);
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ void m92361p0(InterfaceC18986b.a aVar, C15977z c15977z, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92242G(aVar, c15977z);
        interfaceC18986b.m92291o0(aVar, c15977z.f84641a, c15977z.f84642b, c15977z.f84643c, c15977z.f84644d);
    }

    /* JADX INFO: renamed from: x0 */
    public static /* synthetic */ void m92369x0(InterfaceC18986b.a aVar, C19690e c19690e, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92248M(aVar, c19690e);
        interfaceC18986b.m92284l(aVar, 1, c19690e);
    }

    /* JADX INFO: renamed from: z0 */
    public static /* synthetic */ void m92371z0(InterfaceC18986b.a aVar, boolean z10, InterfaceC18986b interfaceC18986b) {
        interfaceC18986b.m92273f0(aVar, z10);
        interfaceC18986b.m92289n0(aVar, z10);
    }

    @Override // p603rc.InterfaceC18089x
    /* JADX INFO: renamed from: A */
    public final void mo88097A(int i10, InterfaceC18082r.b bVar, final C18070l c18070l, final C18076o c18076o) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1000, new C15709r.a() { // from class: ub.j0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92278i(aVarM92376X0, c18070l, c18076o);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
    /* JADX INFO: renamed from: B */
    public final void mo45158B(int i10, InterfaceC18082r.b bVar) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1025, new C15709r.a() { // from class: ub.g1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92290o(aVarM92376X0);
            }
        });
    }

    @Override // p603rc.InterfaceC18089x
    /* JADX INFO: renamed from: C */
    public final void mo88098C(int i10, InterfaceC18082r.b bVar, final C18070l c18070l, final C18076o c18076o) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1002, new C15709r.a() { // from class: ub.w0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92296r(aVarM92376X0, c18070l, c18076o);
            }
        });
    }

    @Override // p603rc.InterfaceC18089x
    /* JADX INFO: renamed from: E */
    public final void mo88099E(int i10, InterfaceC18082r.b bVar, final C18070l c18070l, final C18076o c18076o, final IOException iOException, final boolean z10) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1003, new C15709r.a() { // from class: ub.b1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92250O(aVarM92376X0, c18070l, c18076o, iOException, z10);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: F */
    public void mo92215F(final InterfaceC18838r2 interfaceC18838r2, Looper looper) {
        C15678a.m80394f(this.f96578g == null || this.f96575d.f96582b.isEmpty());
        this.f96578g = (InterfaceC18838r2) C15678a.m80393e(interfaceC18838r2);
        this.f96579h = this.f96572a.mo80482d(looper, null);
        this.f96577f = this.f96577f.m80698e(looper, new C15709r.b() { // from class: ub.j
            @Override // p456ld.C15709r.b
            /* JADX INFO: renamed from: a */
            public final void mo80705a(Object obj, C15702m c15702m) {
                InterfaceC18986b interfaceC18986b = (InterfaceC18986b) obj;
                interfaceC18986b.m92271e0(interfaceC18838r2, new InterfaceC18986b.b(c15702m, this.f96539a.f96576e));
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: G */
    public final void mo92216G(List<InterfaceC18082r.b> list, InterfaceC18082r.b bVar) {
        this.f96575d.m92392k(list, bVar, (InterfaceC18838r2) C15678a.m80393e(this.f96578g));
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
    /* JADX INFO: renamed from: H */
    public final void mo45160H(int i10, InterfaceC18082r.b bVar) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1023, new C15709r.a() { // from class: ub.c1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92307y(aVarM92376X0);
            }
        });
    }

    /* JADX INFO: renamed from: T0 */
    public final InterfaceC18986b.a m92372T0() {
        return m92373U0(this.f96575d.m92386d());
    }

    /* JADX INFO: renamed from: U0 */
    public final InterfaceC18986b.a m92373U0(InterfaceC18082r.b bVar) {
        C15678a.m80393e(this.f96578g);
        AbstractC18809l3 abstractC18809l3M92388f = bVar == null ? null : this.f96575d.m92388f(bVar);
        if (bVar != null && abstractC18809l3M92388f != null) {
            return m92374V0(abstractC18809l3M92388f, abstractC18809l3M92388f.mo90918l(bVar.f92961a, this.f96573b).f95541c, bVar);
        }
        int iMo91552t = this.f96578g.mo91552t();
        AbstractC18809l3 abstractC18809l3Mo91547m = this.f96578g.mo91547m();
        if (iMo91552t >= abstractC18809l3Mo91547m.mo88175t()) {
            abstractC18809l3Mo91547m = AbstractC18809l3.f95536a;
        }
        return m92374V0(abstractC18809l3Mo91547m, iMo91552t, null);
    }

    /* JADX INFO: renamed from: V0 */
    public final InterfaceC18986b.a m92374V0(AbstractC18809l3 abstractC18809l3, int i10, InterfaceC18082r.b bVar) {
        InterfaceC18082r.b bVar2 = abstractC18809l3.m91354u() ? null : bVar;
        long jMo80480a = this.f96572a.mo80480a();
        boolean z10 = abstractC18809l3.equals(this.f96578g.mo91547m()) && i10 == this.f96578g.mo91552t();
        long jM91383d = 0;
        if (bVar2 == null || !bVar2.m88221b()) {
            if (z10) {
                jM91383d = this.f96578g.mo91551r();
            } else if (!abstractC18809l3.m91354u()) {
                jM91383d = abstractC18809l3.m91353r(i10, this.f96574c).m91383d();
            }
        } else if (z10 && this.f96578g.mo91545j() == bVar2.f92962b && this.f96578g.mo91550q() == bVar2.f92963c) {
            jM91383d = this.f96578g.getCurrentPosition();
        }
        return new InterfaceC18986b.a(jMo80480a, abstractC18809l3, i10, bVar2, jM91383d, this.f96578g.mo91547m(), this.f96578g.mo91552t(), this.f96575d.m92386d(), this.f96578g.getCurrentPosition(), this.f96578g.mo91540c());
    }

    /* JADX INFO: renamed from: W0 */
    public final InterfaceC18986b.a m92375W0() {
        return m92373U0(this.f96575d.m92387e());
    }

    /* JADX INFO: renamed from: X0 */
    public final InterfaceC18986b.a m92376X0(int i10, InterfaceC18082r.b bVar) {
        C15678a.m80393e(this.f96578g);
        if (bVar != null) {
            return this.f96575d.m92388f(bVar) != null ? m92373U0(bVar) : m92374V0(AbstractC18809l3.f95536a, i10, bVar);
        }
        AbstractC18809l3 abstractC18809l3Mo91547m = this.f96578g.mo91547m();
        if (i10 >= abstractC18809l3Mo91547m.mo88175t()) {
            abstractC18809l3Mo91547m = AbstractC18809l3.f95536a;
        }
        return m92374V0(abstractC18809l3Mo91547m, i10, null);
    }

    /* JADX INFO: renamed from: Y0 */
    public final InterfaceC18986b.a m92377Y0() {
        return m92373U0(this.f96575d.m92389g());
    }

    /* JADX INFO: renamed from: Z0 */
    public final InterfaceC18986b.a m92378Z0() {
        return m92373U0(this.f96575d.m92390h());
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: a */
    public final void mo92217a(final Exception exc) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1014, new C15709r.a() { // from class: ub.h0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92241F(aVarM92378Z0, exc);
            }
        });
    }

    /* JADX INFO: renamed from: a1 */
    public final InterfaceC18986b.a m92379a1(C18818n2 c18818n2) {
        C18080q c18080q;
        return (!(c18818n2 instanceof C18835r) || (c18080q = ((C18835r) c18818n2).f95707i) == null) ? m92372T0() : m92373U0(new InterfaceC18082r.b(c18080q));
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: b */
    public final void mo92218b(final String str) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1019, new C15709r.a() { // from class: ub.s0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92265b0(aVarM92378Z0, str);
            }
        });
    }

    /* JADX INFO: renamed from: b1 */
    public final void m92380b1() {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 1028, new C15709r.a() { // from class: ub.a1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92287m0(aVarM92372T0);
            }
        });
        this.f96577f.m80702i();
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: c */
    public final void mo92219c(final C19690e c19690e) {
        final InterfaceC18986b.a aVarM92377Y0 = m92377Y0();
        m92381c1(aVarM92377Y0, 1020, new C15709r.a() { // from class: ub.y
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92340U(aVarM92377Y0, c19690e, (InterfaceC18986b) obj);
            }
        });
    }

    /* JADX INFO: renamed from: c1 */
    public final void m92381c1(InterfaceC18986b.a aVar, int i10, C15709r.a<InterfaceC18986b> aVar2) {
        this.f96576e.put(i10, aVar);
        this.f96577f.m80704k(i10, aVar2);
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: d */
    public final void mo92220d(final String str, final long j10, final long j11) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1016, new C15709r.a() { // from class: ub.v
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92330O0(aVarM92378Z0, str, j11, j10, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: e */
    public final void mo92221e(final String str) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, ARPMessageType.MSG_TYPE_MUSIC_RESET, new C15709r.a() { // from class: ub.z
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92270e(aVarM92378Z0, str);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: f */
    public final void mo92222f(final String str, final long j10, final long j11) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1008, new C15709r.a() { // from class: ub.c
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92328N0(aVarM92378Z0, str, j11, j10, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: g */
    public final void mo92223g(final long j10) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1010, new C15709r.a() { // from class: ub.b0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92255T(aVarM92378Z0, j10);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: h */
    public final void mo92224h(final Exception exc) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1030, new C15709r.a() { // from class: ub.k1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92276h(aVarM92378Z0, exc);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: i */
    public final void mo92225i(final int i10, final long j10) {
        final InterfaceC18986b.a aVarM92377Y0 = m92377Y0();
        m92381c1(aVarM92377Y0, 1018, new C15709r.a() { // from class: ub.e0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92299s0(aVarM92377Y0, i10, j10);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: j */
    public final void mo92226j(final Object obj, final long j10) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 26, new C15709r.a() { // from class: ub.x0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj2) {
                ((InterfaceC18986b) obj2).m92249N(aVarM92378Z0, obj, j10);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: k */
    public final void mo92227k(final Exception exc) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1029, new C15709r.a() { // from class: ub.l1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92239D(aVarM92378Z0, exc);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: l */
    public final void mo92228l(final int i10, final long j10, final long j11) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1011, new C15709r.a() { // from class: ub.y0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92283k0(aVarM92378Z0, i10, j10, j11);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: m */
    public final void mo92229m(final long j10, final int i10) {
        final InterfaceC18986b.a aVarM92377Y0 = m92377Y0();
        m92381c1(aVarM92377Y0, 1021, new C15709r.a() { // from class: ub.i0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92279i0(aVarM92377Y0, j10, i10);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: n */
    public final void mo92230n(final C18822o1 c18822o1, final C19694i c19694i) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1017, new C15709r.a() { // from class: ub.s
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92311C0(aVarM92378Z0, c18822o1, c19694i, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: o */
    public final void mo92231o(final C18822o1 c18822o1, final C19694i c19694i) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1009, new C15709r.a() { // from class: ub.d
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92310B0(aVarM92378Z0, c18822o1, c19694i, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onAudioAttributesChanged(final C19292e c19292e) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 20, new C15709r.a() { // from class: ub.j1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92304v(aVarM92378Z0, c19292e);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onAvailableCommandsChanged(final InterfaceC18838r2.b bVar) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 13, new C15709r.a() { // from class: ub.r
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92238C(aVarM92372T0, bVar);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onCues(final List<C20609b> list) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 27, new C15709r.a() { // from class: ub.d0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92243H(aVarM92372T0, list);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onDeviceInfoChanged(final C18825p c18825p) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 29, new C15709r.a() { // from class: ub.p0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92264b(aVarM92372T0, c18825p);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onDeviceVolumeChanged(final int i10, final boolean z10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 30, new C15709r.a() { // from class: ub.q0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92263a0(aVarM92372T0, i10, z10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onEvents(InterfaceC18838r2 interfaceC18838r2, InterfaceC18838r2.c cVar) {
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onIsLoadingChanged(final boolean z10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 3, new C15709r.a() { // from class: ub.u0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92371z0(aVarM92372T0, z10, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onIsPlayingChanged(final boolean z10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 7, new C15709r.a() { // from class: ub.f1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92240E(aVarM92372T0, z10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onLoadingChanged(boolean z10) {
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onMediaItemTransition(final C18863x1 c18863x1, final int i10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 1, new C15709r.a() { // from class: ub.q
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92259X(aVarM92372T0, c18863x1, i10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onMediaMetadataChanged(final C18758b2 c18758b2) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 14, new C15709r.a() { // from class: ub.e
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92244I(aVarM92372T0, c18758b2);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onMetadata(final Metadata metadata) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 28, new C15709r.a() { // from class: ub.r0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92257V(aVarM92372T0, metadata);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onPlayWhenReadyChanged(final boolean z10, final int i10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 5, new C15709r.a() { // from class: ub.n
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92301t0(aVarM92372T0, z10, i10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onPlaybackParametersChanged(final C18833q2 c18833q2) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 12, new C15709r.a() { // from class: ub.g
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92269d0(aVarM92372T0, c18833q2);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onPlaybackStateChanged(final int i10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 4, new C15709r.a() { // from class: ub.u
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92288n(aVarM92372T0, i10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onPlaybackSuppressionReasonChanged(final int i10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 6, new C15709r.a() { // from class: ub.g0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92277h0(aVarM92372T0, i10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onPlayerError(final C18818n2 c18818n2) {
        final InterfaceC18986b.a aVarM92379a1 = m92379a1(c18818n2);
        m92381c1(aVarM92379a1, 10, new C15709r.a() { // from class: ub.p
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92251P(aVarM92379a1, c18818n2);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onPlayerErrorChanged(final C18818n2 c18818n2) {
        final InterfaceC18986b.a aVarM92379a1 = m92379a1(c18818n2);
        m92381c1(aVarM92379a1, 10, new C15709r.a() { // from class: ub.f0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92286m(aVarM92379a1, c18818n2);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onPlayerStateChanged(final boolean z10, final int i10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, -1, new C15709r.a() { // from class: ub.h
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92297r0(aVarM92372T0, z10, i10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onPositionDiscontinuity(final InterfaceC18838r2.e eVar, final InterfaceC18838r2.e eVar2, final int i10) {
        if (i10 == 1) {
            this.f96580i = false;
        }
        this.f96575d.m92391j((InterfaceC18838r2) C15678a.m80393e(this.f96578g));
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 11, new C15709r.a() { // from class: ub.k0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92309A0(aVarM92372T0, i10, eVar, eVar2, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onRenderedFirstFrame() {
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onRepeatModeChanged(final int i10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 8, new C15709r.a() { // from class: ub.a0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92282k(aVarM92372T0, i10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onSeekProcessed() {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, -1, new C15709r.a() { // from class: ub.k
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92305w(aVarM92372T0);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onShuffleModeEnabledChanged(final boolean z10) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 9, new C15709r.a() { // from class: ub.m1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92262a(aVarM92372T0, z10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onSkipSilenceEnabledChanged(final boolean z10) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 23, new C15709r.a() { // from class: ub.i1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92245J(aVarM92378Z0, z10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onSurfaceSizeChanged(final int i10, final int i11) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 24, new C15709r.a() { // from class: ub.m
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92237B(aVarM92378Z0, i10, i11);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onTimelineChanged(AbstractC18809l3 abstractC18809l3, final int i10) {
        this.f96575d.m92393l((InterfaceC18838r2) C15678a.m80393e(this.f96578g));
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 0, new C15709r.a() { // from class: ub.n0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92268d(aVarM92372T0, i10);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onTrackSelectionParametersChanged(final C14612z c14612z) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 19, new C15709r.a() { // from class: ub.d1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92280j(aVarM92372T0, c14612z);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onTracksChanged(final C18081q0 c18081q0, final C14607u c14607u) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 2, new C15709r.a() { // from class: ub.l0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92285l0(aVarM92372T0, c18081q0, c14607u);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onTracksInfoChanged(final C18834q3 c18834q3) {
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        m92381c1(aVarM92372T0, 2, new C15709r.a() { // from class: ub.o
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92267c0(aVarM92372T0, c18834q3);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public final void onVideoSizeChanged(final C15977z c15977z) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 25, new C15709r.a() { // from class: ub.v0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92361p0(aVarM92378Z0, c15977z, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p438kd.InterfaceC15300e.a
    /* JADX INFO: renamed from: p */
    public final void mo79160p(final int i10, final long j10, final long j11) {
        final InterfaceC18986b.a aVarM92375W0 = m92375W0();
        m92381c1(aVarM92375W0, 1006, new C15709r.a() { // from class: ub.h1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92281j0(aVarM92375W0, i10, j10, j11);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
    /* JADX INFO: renamed from: q */
    public final void mo45161q(int i10, InterfaceC18082r.b bVar) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1027, new C15709r.a() { // from class: ub.c0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92302u(aVarM92376X0);
            }
        });
    }

    @Override // p603rc.InterfaceC18089x
    /* JADX INFO: renamed from: r */
    public final void mo88101r(int i10, InterfaceC18082r.b bVar, final C18070l c18070l, final C18076o c18076o) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1001, new C15709r.a() { // from class: ub.z0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92298s(aVarM92376X0, c18070l, c18076o);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    public void release() {
        ((InterfaceC15706o) C15678a.m80396h(this.f96579h)).mo80517g(new Runnable() { // from class: ub.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f96514a.m92380b1();
            }
        });
    }

    @Override // p603rc.InterfaceC18089x
    /* JADX INFO: renamed from: s */
    public final void mo88102s(int i10, InterfaceC18082r.b bVar, final C18076o c18076o) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1004, new C15709r.a() { // from class: ub.l
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92294q(aVarM92376X0, c18076o);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: t */
    public final void mo92232t(final C19690e c19690e) {
        final InterfaceC18986b.a aVarM92377Y0 = m92377Y0();
        m92381c1(aVarM92377Y0, ARPMessageType.MSG_TYPE_MUSIC_RESET_RES, new C15709r.a() { // from class: ub.x
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92321K(aVarM92377Y0, c19690e, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: u */
    public final void mo92233u(final C19690e c19690e) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1007, new C15709r.a() { // from class: ub.m0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92369x0(aVarM92378Z0, c19690e, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: v */
    public final void mo92234v() {
        if (this.f96580i) {
            return;
        }
        final InterfaceC18986b.a aVarM92372T0 = m92372T0();
        this.f96580i = true;
        m92381c1(aVarM92372T0, -1, new C15709r.a() { // from class: ub.i
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92246K(aVarM92372T0);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
    /* JADX INFO: renamed from: w */
    public final void mo45162w(int i10, InterfaceC18082r.b bVar, final Exception exc) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1024, new C15709r.a() { // from class: ub.e1
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92275g0(aVarM92376X0, exc);
            }
        });
    }

    @Override // p655ub.InterfaceC18983a
    /* JADX INFO: renamed from: x */
    public final void mo92235x(final C19690e c19690e) {
        final InterfaceC18986b.a aVarM92378Z0 = m92378Z0();
        m92381c1(aVarM92378Z0, 1015, new C15709r.a() { // from class: ub.t
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92331P(aVarM92378Z0, c19690e, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
    /* JADX INFO: renamed from: y */
    public final void mo45163y(int i10, InterfaceC18082r.b bVar, final int i11) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1022, new C15709r.a() { // from class: ub.o0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                C19024n1.m92351f0(aVarM92376X0, i11, (InterfaceC18986b) obj);
            }
        });
    }

    @Override // com.google.android.exoplayer2.drm.InterfaceC8539e
    /* JADX INFO: renamed from: z */
    public final void mo45164z(int i10, InterfaceC18082r.b bVar) {
        final InterfaceC18986b.a aVarM92376X0 = m92376X0(i10, bVar);
        m92381c1(aVarM92376X0, 1026, new C15709r.a() { // from class: ub.t0
            @Override // p456ld.C15709r.a
            public final void invoke(Object obj) {
                ((InterfaceC18986b) obj).m92247L(aVarM92376X0);
            }
        });
    }

    @Override // p640tb.InterfaceC18838r2.d
    public void onPositionDiscontinuity(int i10) {
    }
}
