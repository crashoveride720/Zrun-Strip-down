package p368hc;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15683c0;
import p456ld.C15686e;
import p456ld.C15703m0;
import p456ld.C15715x;
import p640tb.C18822o1;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: hc.p */
/* JADX INFO: loaded from: classes3.dex */
public final class C14230p implements InterfaceC14227m {

    /* JADX INFO: renamed from: a */
    public final C14211d0 f78559a;

    /* JADX INFO: renamed from: b */
    public final boolean f78560b;

    /* JADX INFO: renamed from: c */
    public final boolean f78561c;

    /* JADX INFO: renamed from: g */
    public long f78565g;

    /* JADX INFO: renamed from: i */
    public String f78567i;

    /* JADX INFO: renamed from: j */
    public InterfaceC20606y f78568j;

    /* JADX INFO: renamed from: k */
    public b f78569k;

    /* JADX INFO: renamed from: l */
    public boolean f78570l;

    /* JADX INFO: renamed from: n */
    public boolean f78572n;

    /* JADX INFO: renamed from: h */
    public final boolean[] f78566h = new boolean[3];

    /* JADX INFO: renamed from: d */
    public final C14235u f78562d = new C14235u(7, 128);

    /* JADX INFO: renamed from: e */
    public final C14235u f78563e = new C14235u(8, 128);

    /* JADX INFO: renamed from: f */
    public final C14235u f78564f = new C14235u(6, 128);

    /* JADX INFO: renamed from: m */
    public long f78571m = -9223372036854775807L;

    /* JADX INFO: renamed from: o */
    public final C15681b0 f78573o = new C15681b0();

    /* JADX INFO: renamed from: hc.p$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC20606y f78574a;

        /* JADX INFO: renamed from: b */
        public final boolean f78575b;

        /* JADX INFO: renamed from: c */
        public final boolean f78576c;

        /* JADX INFO: renamed from: d */
        public final SparseArray<C15715x.c> f78577d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        public final SparseArray<C15715x.b> f78578e = new SparseArray<>();

        /* JADX INFO: renamed from: f */
        public final C15683c0 f78579f;

        /* JADX INFO: renamed from: g */
        public byte[] f78580g;

        /* JADX INFO: renamed from: h */
        public int f78581h;

        /* JADX INFO: renamed from: i */
        public int f78582i;

        /* JADX INFO: renamed from: j */
        public long f78583j;

        /* JADX INFO: renamed from: k */
        public boolean f78584k;

        /* JADX INFO: renamed from: l */
        public long f78585l;

        /* JADX INFO: renamed from: m */
        public a f78586m;

        /* JADX INFO: renamed from: n */
        public a f78587n;

        /* JADX INFO: renamed from: o */
        public boolean f78588o;

        /* JADX INFO: renamed from: p */
        public long f78589p;

        /* JADX INFO: renamed from: q */
        public long f78590q;

        /* JADX INFO: renamed from: r */
        public boolean f78591r;

        /* JADX INFO: renamed from: hc.p$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f78592a;

            /* JADX INFO: renamed from: b */
            public boolean f78593b;

            /* JADX INFO: renamed from: c */
            public C15715x.c f78594c;

            /* JADX INFO: renamed from: d */
            public int f78595d;

            /* JADX INFO: renamed from: e */
            public int f78596e;

            /* JADX INFO: renamed from: f */
            public int f78597f;

            /* JADX INFO: renamed from: g */
            public int f78598g;

            /* JADX INFO: renamed from: h */
            public boolean f78599h;

            /* JADX INFO: renamed from: i */
            public boolean f78600i;

            /* JADX INFO: renamed from: j */
            public boolean f78601j;

            /* JADX INFO: renamed from: k */
            public boolean f78602k;

            /* JADX INFO: renamed from: l */
            public int f78603l;

            /* JADX INFO: renamed from: m */
            public int f78604m;

            /* JADX INFO: renamed from: n */
            public int f78605n;

            /* JADX INFO: renamed from: o */
            public int f78606o;

            /* JADX INFO: renamed from: p */
            public int f78607p;

            public a() {
            }

            /* JADX INFO: renamed from: b */
            public void m74826b() {
                this.f78593b = false;
                this.f78592a = false;
            }

            /* JADX INFO: renamed from: c */
            public final boolean m74827c(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f78592a) {
                    return false;
                }
                if (!aVar.f78592a) {
                    return true;
                }
                C15715x.c cVar = (C15715x.c) C15678a.m80396h(this.f78594c);
                C15715x.c cVar2 = (C15715x.c) C15678a.m80396h(aVar.f78594c);
                return (this.f78597f == aVar.f78597f && this.f78598g == aVar.f78598g && this.f78599h == aVar.f78599h && (!this.f78600i || !aVar.f78600i || this.f78601j == aVar.f78601j) && (((i10 = this.f78595d) == (i11 = aVar.f78595d) || (i10 != 0 && i11 != 0)) && (((i12 = cVar.f83907k) != 0 || cVar2.f83907k != 0 || (this.f78604m == aVar.f78604m && this.f78605n == aVar.f78605n)) && ((i12 != 1 || cVar2.f83907k != 1 || (this.f78606o == aVar.f78606o && this.f78607p == aVar.f78607p)) && (z10 = this.f78602k) == aVar.f78602k && (!z10 || this.f78603l == aVar.f78603l))))) ? false : true;
            }

            /* JADX INFO: renamed from: d */
            public boolean m74828d() {
                if (!this.f78593b) {
                    return false;
                }
                int i10 = this.f78596e;
                return i10 == 7 || i10 == 2;
            }

            /* JADX INFO: renamed from: e */
            public void m74829e(C15715x.c cVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f78594c = cVar;
                this.f78595d = i10;
                this.f78596e = i11;
                this.f78597f = i12;
                this.f78598g = i13;
                this.f78599h = z10;
                this.f78600i = z11;
                this.f78601j = z12;
                this.f78602k = z13;
                this.f78603l = i14;
                this.f78604m = i15;
                this.f78605n = i16;
                this.f78606o = i17;
                this.f78607p = i18;
                this.f78592a = true;
                this.f78593b = true;
            }

            /* JADX INFO: renamed from: f */
            public void m74830f(int i10) {
                this.f78596e = i10;
                this.f78593b = true;
            }
        }

        public b(InterfaceC20606y interfaceC20606y, boolean z10, boolean z11) {
            this.f78574a = interfaceC20606y;
            this.f78575b = z10;
            this.f78576c = z11;
            this.f78586m = new a();
            this.f78587n = new a();
            byte[] bArr = new byte[128];
            this.f78580g = bArr;
            this.f78579f = new C15683c0(bArr, 0, 0);
            m74823g();
        }

        /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:53:0x0109  */
        /* JADX WARN: Code duplicated, block: B:54:0x010c  */
        /* JADX WARN: Code duplicated, block: B:56:0x0110  */
        /* JADX WARN: Code duplicated, block: B:59:0x011a  */
        /* JADX WARN: Code duplicated, block: B:60:0x0123  */
        /* JADX WARN: Code duplicated, block: B:63:0x0129  */
        /* JADX WARN: Code duplicated, block: B:66:0x0134  */
        /* JADX WARN: Code duplicated, block: B:76:0x0161  */
        /* JADX INFO: renamed from: a */
        public void m74817a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean zM80471d;
            boolean z12;
            int iM80475h;
            int i12;
            int i13;
            int iM80474g;
            int i14;
            int iM80474g2;
            int iM80472e;
            if (this.f78584k) {
                int i15 = i11 - i10;
                byte[] bArr2 = this.f78580g;
                int length = bArr2.length;
                int i16 = this.f78581h;
                if (length < i16 + i15) {
                    this.f78580g = Arrays.copyOf(bArr2, (i16 + i15) * 2);
                }
                System.arraycopy(bArr, i10, this.f78580g, this.f78581h, i15);
                int i17 = this.f78581h + i15;
                this.f78581h = i17;
                this.f78579f.m80476i(this.f78580g, 0, i17);
                if (this.f78579f.m80469b(8)) {
                    this.f78579f.m80478k();
                    int iM80472e2 = this.f78579f.m80472e(2);
                    this.f78579f.m80479l(5);
                    if (this.f78579f.m80470c()) {
                        this.f78579f.m80475h();
                        if (this.f78579f.m80470c()) {
                            int iM80475h2 = this.f78579f.m80475h();
                            if (!this.f78576c) {
                                this.f78584k = false;
                                this.f78587n.m74830f(iM80475h2);
                                return;
                            }
                            if (this.f78579f.m80470c()) {
                                int iM80475h3 = this.f78579f.m80475h();
                                if (this.f78578e.indexOfKey(iM80475h3) < 0) {
                                    this.f78584k = false;
                                    return;
                                }
                                C15715x.b bVar = this.f78578e.get(iM80475h3);
                                C15715x.c cVar = this.f78577d.get(bVar.f83895b);
                                if (cVar.f83904h) {
                                    if (!this.f78579f.m80469b(2)) {
                                        return;
                                    } else {
                                        this.f78579f.m80479l(2);
                                    }
                                }
                                if (this.f78579f.m80469b(cVar.f83906j)) {
                                    int iM80472e3 = this.f78579f.m80472e(cVar.f83906j);
                                    if (!cVar.f83905i) {
                                        if (this.f78579f.m80469b(1)) {
                                            boolean zM80471d2 = this.f78579f.m80471d();
                                            if (!zM80471d2) {
                                                z10 = zM80471d2;
                                                z11 = false;
                                            } else {
                                                if (!this.f78579f.m80469b(1)) {
                                                    return;
                                                }
                                                z10 = zM80471d2;
                                                z11 = true;
                                                zM80471d = this.f78579f.m80471d();
                                            }
                                            if (this.f78582i == 5) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                iM80475h = 0;
                                            } else if (!this.f78579f.m80470c()) {
                                                return;
                                            } else {
                                                iM80475h = this.f78579f.m80475h();
                                            }
                                            i12 = cVar.f83907k;
                                            if (i12 != 0) {
                                                if (this.f78579f.m80469b(cVar.f83908l)) {
                                                    iM80472e = this.f78579f.m80472e(cVar.f83908l);
                                                    if (bVar.f83896c || z10) {
                                                        i13 = iM80472e;
                                                        iM80474g = 0;
                                                    } else {
                                                        if (!this.f78579f.m80470c()) {
                                                            return;
                                                        }
                                                        iM80474g = this.f78579f.m80474g();
                                                        i13 = iM80472e;
                                                        i14 = 0;
                                                    }
                                                    iM80474g2 = i14;
                                                    this.f78587n.m74829e(cVar, iM80472e2, iM80475h2, iM80472e3, iM80475h3, z10, z11, zM80471d, z12, iM80475h, i13, iM80474g, i14, iM80474g2);
                                                    this.f78584k = false;
                                                }
                                                return;
                                            }
                                            if (i12 == 1 || cVar.f83909m) {
                                                i13 = 0;
                                                iM80474g = 0;
                                            } else {
                                                if (!this.f78579f.m80470c()) {
                                                    return;
                                                }
                                                int iM80474g3 = this.f78579f.m80474g();
                                                if (!bVar.f83896c || z10) {
                                                    i14 = iM80474g3;
                                                    i13 = 0;
                                                    iM80474g = 0;
                                                    iM80474g2 = 0;
                                                } else {
                                                    if (!this.f78579f.m80470c()) {
                                                        return;
                                                    }
                                                    iM80474g2 = this.f78579f.m80474g();
                                                    i14 = iM80474g3;
                                                    i13 = 0;
                                                    iM80474g = 0;
                                                }
                                            }
                                            this.f78587n.m74829e(cVar, iM80472e2, iM80475h2, iM80472e3, iM80475h3, z10, z11, zM80471d, z12, iM80475h, i13, iM80474g, i14, iM80474g2);
                                            this.f78584k = false;
                                            i14 = iM80474g;
                                            iM80474g2 = i14;
                                            this.f78587n.m74829e(cVar, iM80472e2, iM80475h2, iM80472e3, iM80475h3, z10, z11, zM80471d, z12, iM80475h, i13, iM80474g, i14, iM80474g2);
                                            this.f78584k = false;
                                        }
                                        return;
                                    }
                                    z10 = false;
                                    z11 = false;
                                    zM80471d = z11;
                                    if (this.f78582i == 5) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        iM80475h = 0;
                                    } else if (!this.f78579f.m80470c()) {
                                        return;
                                    } else {
                                        iM80475h = this.f78579f.m80475h();
                                    }
                                    i12 = cVar.f83907k;
                                    if (i12 != 0) {
                                        if (i12 == 1) {
                                        }
                                        i13 = 0;
                                        iM80474g = 0;
                                    } else {
                                        if (this.f78579f.m80469b(cVar.f83908l)) {
                                            return;
                                        }
                                        iM80472e = this.f78579f.m80472e(cVar.f83908l);
                                        if (bVar.f83896c) {
                                        }
                                        i13 = iM80472e;
                                        iM80474g = 0;
                                    }
                                    i14 = iM80474g;
                                    iM80474g2 = i14;
                                    this.f78587n.m74829e(cVar, iM80472e2, iM80475h2, iM80472e3, iM80475h3, z10, z11, zM80471d, z12, iM80475h, i13, iM80474g, i14, iM80474g2);
                                    this.f78584k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m74818b(long j10, int i10, boolean z10, boolean z11) {
            boolean z12 = false;
            if (this.f78582i == 9 || (this.f78576c && this.f78587n.m74827c(this.f78586m))) {
                if (z10 && this.f78588o) {
                    m74820d(i10 + ((int) (j10 - this.f78583j)));
                }
                this.f78589p = this.f78583j;
                this.f78590q = this.f78585l;
                this.f78591r = false;
                this.f78588o = true;
            }
            if (this.f78575b) {
                z11 = this.f78587n.m74828d();
            }
            boolean z13 = this.f78591r;
            int i11 = this.f78582i;
            if (i11 == 5 || (z11 && i11 == 1)) {
                z12 = true;
            }
            boolean z14 = z13 | z12;
            this.f78591r = z14;
            return z14;
        }

        /* JADX INFO: renamed from: c */
        public boolean m74819c() {
            return this.f78576c;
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
        public final void m74820d(int i10) {
            long j10 = this.f78590q;
            if (j10 == -9223372036854775807L) {
                return;
            }
            boolean z10 = this.f78591r;
            this.f78574a.mo88146b(j10, z10 ? 1 : 0, (int) (this.f78583j - this.f78589p), i10, null);
        }

        /* JADX INFO: renamed from: e */
        public void m74821e(C15715x.b bVar) {
            this.f78578e.append(bVar.f83894a, bVar);
        }

        /* JADX INFO: renamed from: f */
        public void m74822f(C15715x.c cVar) {
            this.f78577d.append(cVar.f83900d, cVar);
        }

        /* JADX INFO: renamed from: g */
        public void m74823g() {
            this.f78584k = false;
            this.f78588o = false;
            this.f78587n.m74826b();
        }

        /* JADX INFO: renamed from: h */
        public void m74824h(long j10, int i10, long j11) {
            this.f78582i = i10;
            this.f78585l = j11;
            this.f78583j = j10;
            if (!this.f78575b || i10 != 1) {
                if (!this.f78576c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f78586m;
            this.f78586m = this.f78587n;
            this.f78587n = aVar;
            aVar.m74826b();
            this.f78581h = 0;
            this.f78584k = true;
        }
    }

    public C14230p(C14211d0 c14211d0, boolean z10, boolean z11) {
        this.f78559a = c14211d0;
        this.f78560b = z10;
        this.f78561c = z11;
    }

    /* JADX INFO: renamed from: b */
    private void m74813b() {
        C15678a.m80396h(this.f78568j);
        C15703m0.m80634j(this.f78569k);
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: a */
    public void mo74707a() {
        this.f78565g = 0L;
        this.f78572n = false;
        this.f78571m = -9223372036854775807L;
        C15715x.m80745a(this.f78566h);
        this.f78562d.m74859d();
        this.f78563e.m74859d();
        this.f78564f.m74859d();
        b bVar = this.f78569k;
        if (bVar != null) {
            bVar.m74823g();
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: c */
    public void mo74709c(C15681b0 c15681b0) {
        m74813b();
        int iM80440e = c15681b0.m80440e();
        int iM80441f = c15681b0.m80441f();
        byte[] bArrM80439d = c15681b0.m80439d();
        this.f78565g += (long) c15681b0.m80436a();
        this.f78568j.m97150a(c15681b0, c15681b0.m80436a());
        while (true) {
            int iM80747c = C15715x.m80747c(bArrM80439d, iM80440e, iM80441f, this.f78566h);
            if (iM80747c == iM80441f) {
                m74815h(bArrM80439d, iM80440e, iM80441f);
                return;
            }
            int iM80750f = C15715x.m80750f(bArrM80439d, iM80747c);
            int i10 = iM80747c - iM80440e;
            if (i10 > 0) {
                m74815h(bArrM80439d, iM80440e, iM80747c);
            }
            int i11 = iM80441f - iM80747c;
            long j10 = this.f78565g - ((long) i11);
            m74814g(j10, i11, i10 < 0 ? -i10 : 0, this.f78571m);
            m74816i(j10, iM80750f, this.f78571m);
            iM80440e = iM80747c + 3;
        }
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: d */
    public void mo74710d(long j10, int i10) {
        if (j10 != -9223372036854775807L) {
            this.f78571m = j10;
        }
        this.f78572n |= (i10 & 2) != 0;
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: e */
    public void mo74711e() {
    }

    @Override // p368hc.InterfaceC14227m
    /* JADX INFO: renamed from: f */
    public void mo74712f(InterfaceC20591j interfaceC20591j, InterfaceC14221i0.d dVar) {
        dVar.m74783a();
        this.f78567i = dVar.m74784b();
        InterfaceC20606y interfaceC20606yMo9215l = interfaceC20591j.mo9215l(dVar.m74785c(), 2);
        this.f78568j = interfaceC20606yMo9215l;
        this.f78569k = new b(interfaceC20606yMo9215l, this.f78560b, this.f78561c);
        this.f78559a.m74719b(interfaceC20591j, dVar);
    }

    /* JADX INFO: renamed from: g */
    public final void m74814g(long j10, int i10, int i11, long j11) {
        if (!this.f78570l || this.f78569k.m74819c()) {
            this.f78562d.m74857b(i11);
            this.f78563e.m74857b(i11);
            boolean z10 = this.f78570l;
            C14235u c14235u = this.f78562d;
            if (z10) {
                if (c14235u.m74858c()) {
                    C14235u c14235u2 = this.f78562d;
                    this.f78569k.m74822f(C15715x.m80756l(c14235u2.f78677d, 3, c14235u2.f78678e));
                    this.f78562d.m74859d();
                } else if (this.f78563e.m74858c()) {
                    C14235u c14235u3 = this.f78563e;
                    this.f78569k.m74821e(C15715x.m80754j(c14235u3.f78677d, 3, c14235u3.f78678e));
                    this.f78563e.m74859d();
                }
            } else if (c14235u.m74858c() && this.f78563e.m74858c()) {
                ArrayList arrayList = new ArrayList();
                C14235u c14235u4 = this.f78562d;
                arrayList.add(Arrays.copyOf(c14235u4.f78677d, c14235u4.f78678e));
                C14235u c14235u5 = this.f78563e;
                arrayList.add(Arrays.copyOf(c14235u5.f78677d, c14235u5.f78678e));
                C14235u c14235u6 = this.f78562d;
                C15715x.c cVarM80756l = C15715x.m80756l(c14235u6.f78677d, 3, c14235u6.f78678e);
                C14235u c14235u7 = this.f78563e;
                C15715x.b bVarM80754j = C15715x.m80754j(c14235u7.f78677d, 3, c14235u7.f78678e);
                this.f78568j.mo88149e(new C18822o1.b().m91462S(this.f78567i).m91474e0("video/avc").m91452I(C15686e.m80486a(cVarM80756l.f83897a, cVarM80756l.f83898b, cVarM80756l.f83899c)).m91479j0(cVarM80756l.f83901e).m91460Q(cVarM80756l.f83902f).m91470a0(cVarM80756l.f83903g).m91463T(arrayList).m91448E());
                this.f78570l = true;
                this.f78569k.m74822f(cVarM80756l);
                this.f78569k.m74821e(bVarM80754j);
                this.f78562d.m74859d();
                this.f78563e.m74859d();
            }
        }
        if (this.f78564f.m74857b(i11)) {
            C14235u c14235u8 = this.f78564f;
            this.f78573o.m80432N(this.f78564f.f78677d, C15715x.m80761q(c14235u8.f78677d, c14235u8.f78678e));
            this.f78573o.m80434P(4);
            this.f78559a.m74718a(j11, this.f78573o);
        }
        if (this.f78569k.m74818b(j10, i10, this.f78570l, this.f78572n)) {
            this.f78572n = false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m74815h(byte[] bArr, int i10, int i11) {
        if (!this.f78570l || this.f78569k.m74819c()) {
            this.f78562d.m74856a(bArr, i10, i11);
            this.f78563e.m74856a(bArr, i10, i11);
        }
        this.f78564f.m74856a(bArr, i10, i11);
        this.f78569k.m74817a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: i */
    public final void m74816i(long j10, int i10, long j11) {
        if (!this.f78570l || this.f78569k.m74819c()) {
            this.f78562d.m74860e(i10);
            this.f78563e.m74860e(i10);
        }
        this.f78564f.m74860e(i10);
        this.f78569k.m74824h(j10, i10, j11);
    }
}
