package p368hc;

import java.util.Collections;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15683c0;
import p456ld.C15686e;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15715x;
import p640tb.C18822o1;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C14231q implements InterfaceC14227m {

    /* JADX INFO: renamed from: a */
    public final C14211d0 f78608a;

    /* JADX INFO: renamed from: b */
    public String f78609b;

    /* JADX INFO: renamed from: c */
    public InterfaceC20606y f78610c;

    /* JADX INFO: renamed from: d */
    public a f78611d;

    /* JADX INFO: renamed from: e */
    public boolean f78612e;

    /* JADX INFO: renamed from: l */
    public long f78619l;

    /* JADX INFO: renamed from: f */
    public final boolean[] f78613f = new boolean[3];

    /* JADX INFO: renamed from: g */
    public final C14235u f78614g = new C14235u(32, 128);

    /* JADX INFO: renamed from: h */
    public final C14235u f78615h = new C14235u(33, 128);

    /* JADX INFO: renamed from: i */
    public final C14235u f78616i = new C14235u(34, 128);

    /* JADX INFO: renamed from: j */
    public final C14235u f78617j = new C14235u(39, 128);

    /* JADX INFO: renamed from: k */
    public final C14235u f78618k = new C14235u(40, 128);

    /* JADX INFO: renamed from: m */
    public long f78620m = -9223372036854775807L;

    /* JADX INFO: renamed from: n */
    public final C15681b0 f78621n = new C15681b0();

    /* JADX INFO: renamed from: hc.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20606y f78622a;

        /* JADX INFO: renamed from: b */
        public long f78623b;

        /* JADX INFO: renamed from: c */
        public boolean f78624c;

        /* JADX INFO: renamed from: d */
        public int f78625d;

        /* JADX INFO: renamed from: e */
        public long f78626e;

        /* JADX INFO: renamed from: f */
        public boolean f78627f;

        /* JADX INFO: renamed from: g */
        public boolean f78628g;

        /* JADX INFO: renamed from: h */
        public boolean f78629h;

        /* JADX INFO: renamed from: i */
        public boolean f78630i;

        /* JADX INFO: renamed from: j */
        public boolean f78631j;

        /* JADX INFO: renamed from: k */
        public long f78632k;

        /* JADX INFO: renamed from: l */
        public long f78633l;

        /* JADX INFO: renamed from: m */
        public boolean f78634m;

        public a(InterfaceC20606y interfaceC20606y) {
            this.f78622a = interfaceC20606y;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m74838b(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m74839c(int i10) {
            return i10 < 32 || i10 == 40;
        }

        /* JADX INFO: renamed from: a */
        public void m74840a(long j10, int i10, boolean z10) {
            if (this.f78631j && this.f78628g) {
                this.f78634m = this.f78624c;
                this.f78631j = false;
            } else if (this.f78629h || this.f78628g) {
                if (z10 && this.f78630i) {
                    m74841d(i10 + ((int) (j10 - this.f78623b)));
                }
                this.f78632k = this.f78623b;
                this.f78633l = this.f78626e;
                this.f78634m = this.f78624c;
                this.f78630i = true;
            }
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: d */
        public final void m74841d(int i10) {
            long j10 = this.f78633l;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f78634m;
            this.f78622a.mo88146b(j10, z10 ? 1 : 0, (int) (this.f78623b - this.f78632k), i10, null);
        }

        /* JADX INFO: renamed from: e */
        public void m74842e(byte[] bArr, int i10, int i11) {
            if (this.f78627f) {
                int i12 = this.f78625d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f78625d = i12 + (i11 - i10);
                } else {
                    this.f78628g = (bArr[i13] & 128) != 0;
                    this.f78627f = false;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m74843f() {
            this.f78627f = false;
            this.f78628g = false;
            this.f78629h = false;
            this.f78630i = false;
            this.f78631j = false;
        }

        /* JADX INFO: renamed from: g */
        public void m74844g(long j10, int i10, int i11, long j11, boolean z10) {
            this.f78628g = false;
            this.f78629h = false;
            this.f78626e = j11;
            this.f78625d = 0;
            this.f78623b = j10;
            if (!m74839c(i11)) {
                if (this.f78630i && !this.f78631j) {
                    if (z10) {
                        m74841d(i10);
                    }
                    this.f78630i = false;
                }
                if (m74838b(i11)) {
                    this.f78629h = !this.f78631j;
                    this.f78631j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f78624c = z11;
            this.f78627f = z11 || i11 <= 9;
        }
    }

    public C14231q(C14211d0 c14211d0) {
        this.f78608a = c14211d0;
    }

    /* JADX INFO: renamed from: b */
    private void m74831b() {
        C15678a.m80396h(this.f78610c);
        C15703m0.m80634j(this.f78611d);
    }

    /* JADX INFO: renamed from: g */
    private void m74832g(long j10, int i10, int i11, long j11) {
        this.f78611d.m74840a(j10, i10, this.f78612e);
        if (!this.f78612e) {
            this.f78614g.m74857b(i11);
            this.f78615h.m74857b(i11);
            this.f78616i.m74857b(i11);
            if (this.f78614g.m74858c() && this.f78615h.m74858c() && this.f78616i.m74858c()) {
                this.f78610c.mo88149e(m74834i(this.f78609b, this.f78614g, this.f78615h, this.f78616i));
                this.f78612e = true;
            }
        }
        if (this.f78617j.m74857b(i11)) {
            C14235u c14235u = this.f78617j;
            this.f78621n.m80432N(this.f78617j.f78677d, C15715x.m80761q(c14235u.f78677d, c14235u.f78678e));
            this.f78621n.m80435Q(5);
            this.f78608a.m74718a(j11, this.f78621n);
        }
        if (this.f78618k.m74857b(i11)) {
            C14235u c14235u2 = this.f78618k;
            this.f78621n.m80432N(this.f78618k.f78677d, C15715x.m80761q(c14235u2.f78677d, c14235u2.f78678e));
            this.f78621n.m80435Q(5);
            this.f78608a.m74718a(j11, this.f78621n);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m74833h(byte[] bArr, int i10, int i11) {
        this.f78611d.m74842e(bArr, i10, i11);
        if (!this.f78612e) {
            this.f78614g.m74856a(bArr, i10, i11);
            this.f78615h.m74856a(bArr, i10, i11);
            this.f78616i.m74856a(bArr, i10, i11);
        }
        this.f78617j.m74856a(bArr, i10, i11);
        this.f78618k.m74856a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: i */
    public static C18822o1 m74834i(String str, C14235u c14235u, C14235u c14235u2, C14235u c14235u3) {
        int i10 = c14235u.f78678e;
        byte[] bArr = new byte[c14235u2.f78678e + i10 + c14235u3.f78678e];
        System.arraycopy(c14235u.f78677d, 0, bArr, 0, i10);
        System.arraycopy(c14235u2.f78677d, 0, bArr, c14235u.f78678e, c14235u2.f78678e);
        System.arraycopy(c14235u3.f78677d, 0, bArr, c14235u.f78678e + c14235u2.f78678e, c14235u3.f78678e);
        C15683c0 c15683c0 = new C15683c0(c14235u2.f78677d, 0, c14235u2.f78678e);
        c15683c0.m80479l(44);
        int iM80472e = c15683c0.m80472e(3);
        c15683c0.m80478k();
        int iM80472e2 = c15683c0.m80472e(2);
        boolean zM80471d = c15683c0.m80471d();
        int iM80472e3 = c15683c0.m80472e(5);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= 32) {
                break;
            }
            if (c15683c0.m80471d()) {
                i12 |= 1 << i11;
            }
            i11++;
        }
        int i13 = i12;
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = c15683c0.m80472e(8);
        }
        int iM80472e4 = c15683c0.m80472e(8);
        int i15 = 0;
        for (int i16 = 0; i16 < iM80472e; i16++) {
            if (c15683c0.m80471d()) {
                i15 += 89;
            }
            if (c15683c0.m80471d()) {
                i15 += 8;
            }
        }
        c15683c0.m80479l(i15);
        if (iM80472e > 0) {
            c15683c0.m80479l((8 - iM80472e) * 2);
        }
        c15683c0.m80475h();
        int iM80475h = c15683c0.m80475h();
        if (iM80475h == 3) {
            c15683c0.m80478k();
        }
        int iM80475h2 = c15683c0.m80475h();
        int iM80475h3 = c15683c0.m80475h();
        if (c15683c0.m80471d()) {
            int iM80475h4 = c15683c0.m80475h();
            int iM80475h5 = c15683c0.m80475h();
            int iM80475h6 = c15683c0.m80475h();
            int iM80475h7 = c15683c0.m80475h();
            iM80475h2 -= ((iM80475h == 1 || iM80475h == 2) ? 2 : 1) * (iM80475h4 + iM80475h5);
            iM80475h3 -= (iM80475h == 1 ? 2 : 1) * (iM80475h6 + iM80475h7);
        }
        c15683c0.m80475h();
        c15683c0.m80475h();
        int iM80475h8 = c15683c0.m80475h();
        for (int i17 = c15683c0.m80471d() ? 0 : iM80472e; i17 <= iM80472e; i17++) {
            c15683c0.m80475h();
            c15683c0.m80475h();
            c15683c0.m80475h();
        }
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        c15683c0.m80475h();
        if (c15683c0.m80471d() && c15683c0.m80471d()) {
            m74835j(c15683c0);
        }
        c15683c0.m80479l(2);
        if (c15683c0.m80471d()) {
            c15683c0.m80479l(8);
            c15683c0.m80475h();
            c15683c0.m80475h();
            c15683c0.m80478k();
        }
        m74836k(c15683c0);
        if (c15683c0.m80471d()) {
            for (int i18 = 0; i18 < c15683c0.m80475h(); i18++) {
                c15683c0.m80479l(iM80475h8 + 5);
            }
        }
        c15683c0.m80479l(2);
        float f10 = 1.0f;
        if (c15683c0.m80471d()) {
            if (c15683c0.m80471d()) {
                int iM80472e5 = c15683c0.m80472e(8);
                if (iM80472e5 == 255) {
                    int iM80472e6 = c15683c0.m80472e(16);
                    int iM80472e7 = c15683c0.m80472e(16);
                    if (iM80472e6 != 0 && iM80472e7 != 0) {
                        f10 = iM80472e6 / iM80472e7;
                    }
                } else {
                    float[] fArr = C15715x.f83881b;
                    if (iM80472e5 < fArr.length) {
                        f10 = fArr[iM80472e5];
                    } else {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Unexpected aspect_ratio_idc value: ");
                        sb2.append(iM80472e5);
                        C15710s.m80717i("H265Reader", sb2.toString());
                    }
                }
            }
            if (c15683c0.m80471d()) {
                c15683c0.m80478k();
            }
            if (c15683c0.m80471d()) {
                c15683c0.m80479l(4);
                if (c15683c0.m80471d()) {
                    c15683c0.m80479l(24);
                }
            }
            if (c15683c0.m80471d()) {
                c15683c0.m80475h();
                c15683c0.m80475h();
            }
            c15683c0.m80478k();
            if (c15683c0.m80471d()) {
                iM80475h3 *= 2;
            }
        }
        return new C18822o1.b().m91462S(str).m91474e0("video/hevc").m91452I(C15686e.m80488c(iM80472e2, zM80471d, iM80472e3, i13, iArr, iM80472e4)).m91479j0(iM80475h2).m91460Q(iM80475h3).m91470a0(f10).m91463T(Collections.singletonList(bArr)).m91448E();
    }

    /* JADX INFO: renamed from: j */
    public static void m74835j(C15683c0 c15683c0) {
        for (int i10 = 0; i10 < 4; i10++) {
            int i11 = 0;
            while (i11 < 6) {
                int i12 = 1;
                if (c15683c0.m80471d()) {
                    int iMin = Math.min(64, 1 << ((i10 << 1) + 4));
                    if (i10 > 1) {
                        c15683c0.m80474g();
                    }
                    for (int i13 = 0; i13 < iMin; i13++) {
                        c15683c0.m80474g();
                    }
                } else {
                    c15683c0.m80475h();
                }
                if (i10 == 3) {
                    i12 = 3;
                }
                i11 += i12;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m74836k(C15683c0 c15683c0) {
        int iM80475h = c15683c0.m80475h();
        boolean zM80471d = false;
        int i10 = 0;
        for (int i11 = 0; i11 < iM80475h; i11++) {
            if (i11 != 0) {
                zM80471d = c15683c0.m80471d();
            }
            if (zM80471d) {
                c15683c0.m80478k();
                c15683c0.m80475h();
                for (int i12 = 0; i12 <= i10; i12++) {
                    if (c15683c0.m80471d()) {
                        c15683c0.m80478k();
                    }
                }
            } else {
                int iM80475h2 = c15683c0.m80475h();
                int iM80475h3 = c15683c0.m80475h();
                int i13 = iM80475h2 + iM80475h3;
                for (int i14 = 0; i14 < iM80475h2; i14++) {
                    c15683c0.m80475h();
                    c15683c0.m80478k();
                }
                for (int i15 = 0; i15 < iM80475h3; i15++) {
                    c15683c0.m80475h();
                    c15683c0.m80478k();
                }
                i10 = i13;
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78619l = 0L;
        this.f78620m = -9223372036854775807L;
        C15715x.m80745a(this.f78613f);
        this.f78614g.m74859d();
        this.f78615h.m74859d();
        this.f78616i.m74859d();
        this.f78617j.m74859d();
        this.f78618k.m74859d();
        a aVar = this.f78611d;
        if (aVar != null) {
            aVar.m74843f();
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        m74831b();
        while (c15681b0.m80436a() > 0) {
            int iM80440e = c15681b0.m80440e();
            int iM80441f = c15681b0.m80441f();
            byte[] bArrM80439d = c15681b0.m80439d();
            this.f78619l += (long) c15681b0.m80436a();
            this.f78610c.m97150a(c15681b0, c15681b0.m80436a());
            while (iM80440e < iM80441f) {
                int iM80747c = C15715x.m80747c(bArrM80439d, iM80440e, iM80441f, this.f78613f);
                if (iM80747c == iM80441f) {
                    m74833h(bArrM80439d, iM80440e, iM80441f);
                    return;
                }
                int iM80749e = C15715x.m80749e(bArrM80439d, iM80747c);
                int i10 = iM80747c - iM80440e;
                if (i10 > 0) {
                    m74833h(bArrM80439d, iM80440e, iM80747c);
                }
                int i11 = iM80441f - iM80747c;
                long j10 = this.f78619l - ((long) i11);
                m74832g(j10, i11, i10 < 0 ? -i10 : 0, this.f78620m);
                m74837l(j10, i11, iM80749e, this.f78620m);
                iM80440e = iM80747c + 3;
            }
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78620m = j10;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        dVar.m74783a();
        this.f78609b = dVar.m74784b();
        InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 2);
        this.f78610c = interfaceC20606yMo9215l;
        this.f78611d = new a(interfaceC20606yMo9215l);
        this.f78608a.m74719b(interfaceC20591j, dVar);
    }

    /* JADX INFO: renamed from: l */
    public final void m74837l(long j10, int i10, int i11, long j11) {
        this.f78611d.m74844g(j10, i10, i11, j11, this.f78612e);
        if (!this.f78612e) {
            this.f78614g.m74860e(i11);
            this.f78615h.m74860e(i11);
            this.f78616i.m74860e(i11);
        }
        this.f78617j.m74860e(i11);
        this.f78618k.m74860e(i11);
    }
}
