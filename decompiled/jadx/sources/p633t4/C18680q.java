package p633t4;

import androidx.media3.common.C1072a;
import java.util.Collections;
import p416jg.C14892o;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.C17564i;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18616j;
import p631t2.C18643w0;
import p647u2.C18949g;

/* JADX INFO: renamed from: t4.q */
/* JADX INFO: loaded from: classes.dex */
public final class C18680q implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final C18662g0 f94873a;

    /* JADX INFO: renamed from: b */
    public final String f94874b;

    /* JADX INFO: renamed from: c */
    public String f94875c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15888o0 f94876d;

    /* JADX INFO: renamed from: e */
    public a f94877e;

    /* JADX INFO: renamed from: f */
    public boolean f94878f;

    /* JADX INFO: renamed from: m */
    public long f94885m;

    /* JADX INFO: renamed from: g */
    public final boolean[] f94879g = new boolean[3];

    /* JADX INFO: renamed from: h */
    public final C18686w f94880h = new C18686w(32, 128);

    /* JADX INFO: renamed from: i */
    public final C18686w f94881i = new C18686w(33, 128);

    /* JADX INFO: renamed from: j */
    public final C18686w f94882j = new C18686w(34, 128);

    /* JADX INFO: renamed from: k */
    public final C18686w f94883k = new C18686w(39, 128);

    /* JADX INFO: renamed from: l */
    public final C18686w f94884l = new C18686w(40, 128);

    /* JADX INFO: renamed from: n */
    public long f94886n = -9223372036854775807L;

    /* JADX INFO: renamed from: o */
    public final C18615i0 f94887o = new C18615i0();

    /* JADX INFO: renamed from: t4.q$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15888o0 f94888a;

        /* JADX INFO: renamed from: b */
        public long f94889b;

        /* JADX INFO: renamed from: c */
        public boolean f94890c;

        /* JADX INFO: renamed from: d */
        public int f94891d;

        /* JADX INFO: renamed from: e */
        public long f94892e;

        /* JADX INFO: renamed from: f */
        public boolean f94893f;

        /* JADX INFO: renamed from: g */
        public boolean f94894g;

        /* JADX INFO: renamed from: h */
        public boolean f94895h;

        /* JADX INFO: renamed from: i */
        public boolean f94896i;

        /* JADX INFO: renamed from: j */
        public boolean f94897j;

        /* JADX INFO: renamed from: k */
        public long f94898k;

        /* JADX INFO: renamed from: l */
        public long f94899l;

        /* JADX INFO: renamed from: m */
        public boolean f94900m;

        public a(InterfaceC15888o0 interfaceC15888o0) {
            this.f94888a = interfaceC15888o0;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m90659b(int i10) {
            return (32 <= i10 && i10 <= 35) || i10 == 39;
        }

        /* JADX INFO: renamed from: c */
        public static boolean m90660c(int i10) {
            return i10 < 32 || i10 == 40;
        }

        /* JADX INFO: renamed from: a */
        public void m90661a(long j10, int i10, boolean z10) {
            if (this.f94897j && this.f94894g) {
                this.f94900m = this.f94890c;
                this.f94897j = false;
            } else if (this.f94895h || this.f94894g) {
                if (z10 && this.f94896i) {
                    m90662d(i10 + ((int) (j10 - this.f94889b)));
                }
                this.f94898k = this.f94889b;
                this.f94899l = this.f94892e;
                this.f94900m = this.f94890c;
                this.f94896i = true;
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
        public final void m90662d(int i10) {
            long j10 = this.f94899l;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f94889b;
                long j12 = this.f94898k;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f94888a.mo72593b(j10, this.f94900m ? 1 : 0, i11, i10, null);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m90663e(byte[] bArr, int i10, int i11) {
            if (this.f94893f) {
                int i12 = this.f94891d;
                int i13 = (i10 + 2) - i12;
                if (i13 >= i11) {
                    this.f94891d = i12 + (i11 - i10);
                } else {
                    this.f94894g = (bArr[i13] & 128) != 0;
                    this.f94893f = false;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m90664f() {
            this.f94893f = false;
            this.f94894g = false;
            this.f94895h = false;
            this.f94896i = false;
            this.f94897j = false;
        }

        /* JADX INFO: renamed from: g */
        public void m90665g(long j10, int i10, int i11, long j11, boolean z10) {
            this.f94894g = false;
            this.f94895h = false;
            this.f94892e = j11;
            this.f94891d = 0;
            this.f94889b = j10;
            if (!m90660c(i11)) {
                if (this.f94896i && !this.f94897j) {
                    if (z10) {
                        m90662d(i10);
                    }
                    this.f94896i = false;
                }
                if (m90659b(i11)) {
                    this.f94895h = !this.f94897j;
                    this.f94897j = true;
                }
            }
            boolean z11 = i11 >= 16 && i11 <= 21;
            this.f94890c = z11;
            this.f94893f = z11 || i11 <= 9;
        }
    }

    public C18680q(C18662g0 c18662g0, String str) {
        this.f94873a = c18662g0;
        this.f94874b = str;
    }

    /* JADX INFO: renamed from: b */
    private void m90654b() {
        C18598a.m90020i(this.f94876d);
        C18643w0.m90423h(this.f94877e);
    }

    /* JADX INFO: renamed from: g */
    private void m90655g(long j10, int i10, int i11, long j11) {
        this.f94877e.m90661a(j10, i10, this.f94878f);
        if (!this.f94878f) {
            this.f94880h.m90701b(i11);
            this.f94881i.m90701b(i11);
            this.f94882j.m90701b(i11);
            if (this.f94880h.m90702c() && this.f94881i.m90702c() && this.f94882j.m90702c()) {
                C1072a c1072aM90657i = m90657i(this.f94875c, this.f94880h, this.f94881i, this.f94882j, this.f94874b);
                this.f94876d.mo72592a(c1072aM90657i);
                C14892o.m77299q(c1072aM90657i.f4706q != -1);
                this.f94873a.m90541f(c1072aM90657i.f4706q);
                this.f94878f = true;
            }
        }
        if (this.f94883k.m90701b(i11)) {
            C18686w c18686w = this.f94883k;
            this.f94887o.m90109Y(this.f94883k.f94977d, C18949g.m92068L(c18686w.f94977d, c18686w.f94978e));
            this.f94887o.m90114b0(5);
            this.f94873a.m90538c(j11, this.f94887o);
        }
        if (this.f94884l.m90701b(i11)) {
            C18686w c18686w2 = this.f94884l;
            this.f94887o.m90109Y(this.f94884l.f94977d, C18949g.m92068L(c18686w2.f94977d, c18686w2.f94978e));
            this.f94887o.m90114b0(5);
            this.f94873a.m90538c(j11, this.f94887o);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m90656h(byte[] bArr, int i10, int i11) {
        this.f94877e.m90663e(bArr, i10, i11);
        if (!this.f94878f) {
            this.f94880h.m90700a(bArr, i10, i11);
            this.f94881i.m90700a(bArr, i10, i11);
            this.f94882j.m90700a(bArr, i10, i11);
        }
        this.f94883k.m90700a(bArr, i10, i11);
        this.f94884l.m90700a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: i */
    public static C1072a m90657i(String str, C18686w c18686w, C18686w c18686w2, C18686w c18686w3, String str2) {
        int i10 = c18686w.f94978e;
        byte[] bArr = new byte[c18686w2.f94978e + i10 + c18686w3.f94978e];
        System.arraycopy(c18686w.f94977d, 0, bArr, 0, i10);
        System.arraycopy(c18686w2.f94977d, 0, bArr, c18686w.f94978e, c18686w2.f94978e);
        System.arraycopy(c18686w3.f94977d, 0, bArr, c18686w.f94978e + c18686w2.f94978e, c18686w3.f94978e);
        C18949g.h hVarM92089u = C18949g.m92089u(c18686w2.f94977d, 3, c18686w2.f94978e, null);
        C18949g.c cVar = hVarM92089u.f96257c;
        return new C1072a.b().m5474j0(str).m5461W(str2).m5489y0("video/hevc").m5459U(cVar != null ? C18616j.m90154j(cVar.f96231a, cVar.f96232b, cVar.f96233c, cVar.f96234d, cVar.f96235e, cVar.f96236f) : null).m5453D0(hVarM92089u.f96262h).m5472h0(hVarM92089u.f96263i).m5466b0(hVarM92089u.f96264j).m5465a0(hVarM92089u.f96265k).m5460V(new C17564i.b().m85726d(hVarM92089u.f96268n).m85725c(hVarM92089u.f96269o).m85727e(hVarM92089u.f96270p).m85729g(hVarM92089u.f96259e + 8).m85724b(hVarM92089u.f96260f + 8).m85723a()).m5485u0(hVarM92089u.f96266l).m5480p0(hVarM92089u.f96267m).m5481q0(hVarM92089u.f96256b + 1).m5475k0(Collections.singletonList(bArr)).m5454P();
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94885m = 0L;
        this.f94886n = -9223372036854775807L;
        C18949g.m92071c(this.f94879g);
        this.f94880h.m90703d();
        this.f94881i.m90703d();
        this.f94882j.m90703d();
        this.f94883k.m90703d();
        this.f94884l.m90703d();
        this.f94873a.m90537b();
        a aVar = this.f94877e;
        if (aVar != null) {
            aVar.m90664f();
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        int i10;
        m90654b();
        while (c18615i0.m90111a() > 0) {
            int iM90120g = c18615i0.m90120g();
            int iM90121j = c18615i0.m90121j();
            byte[] bArrM90119f = c18615i0.m90119f();
            this.f94885m += (long) c18615i0.m90111a();
            this.f94876d.m81268f(c18615i0, c18615i0.m90111a());
            while (iM90120g < iM90121j) {
                int iM92073e = C18949g.m92073e(bArrM90119f, iM90120g, iM90121j, this.f94879g);
                if (iM92073e == iM90121j) {
                    m90656h(bArrM90119f, iM90120g, iM90121j);
                    return;
                }
                int iM92077i = C18949g.m92077i(bArrM90119f, iM92073e);
                if (iM92073e <= 0 || bArrM90119f[iM92073e - 1] != 0) {
                    i10 = 3;
                } else {
                    iM92073e--;
                    i10 = 4;
                }
                int i11 = iM92073e;
                int i12 = i10;
                int i13 = i11 - iM90120g;
                if (i13 > 0) {
                    m90656h(bArrM90119f, iM90120g, i11);
                }
                int i14 = iM90121j - i11;
                long j10 = this.f94885m - ((long) i14);
                m90655g(j10, i14, i13 < 0 ? -i13 : 0, this.f94886n);
                m90658j(j10, i14, iM92077i, this.f94886n);
                iM90120g = i11 + i12;
            }
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94886n = j10;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
        m90654b();
        if (z10) {
            this.f94873a.m90540e();
            m90655g(this.f94885m, 0, 0, this.f94886n);
            m90658j(this.f94885m, 0, 48, this.f94886n);
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94875c = dVar.m90613b();
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 2);
        this.f94876d = interfaceC15888o0Mo72503l;
        this.f94877e = new a(interfaceC15888o0Mo72503l);
        this.f94873a.m90539d(interfaceC15893r, dVar);
    }

    /* JADX INFO: renamed from: j */
    public final void m90658j(long j10, int i10, int i11, long j11) {
        this.f94877e.m90665g(j10, i10, i11, j11, this.f94878f);
        if (!this.f94878f) {
            this.f94880h.m90704e(i11);
            this.f94881i.m90704e(i11);
            this.f94882j.m90704e(i11);
        }
        this.f94883k.m90704e(i11);
        this.f94884l.m90704e(i11);
    }
}
