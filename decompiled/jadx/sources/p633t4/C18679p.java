package p633t4;

import android.util.SparseArray;
import androidx.media3.common.C1072a;
import java.util.ArrayList;
import java.util.Arrays;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.C17564i;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18616j;
import p631t2.C18643w0;
import p647u2.C18949g;
import p647u2.C18951i;

/* JADX INFO: renamed from: t4.p */
/* JADX INFO: loaded from: classes.dex */
public final class C18679p implements InterfaceC18673m {

    /* JADX INFO: renamed from: a */
    public final C18662g0 f94822a;

    /* JADX INFO: renamed from: b */
    public final boolean f94823b;

    /* JADX INFO: renamed from: c */
    public final boolean f94824c;

    /* JADX INFO: renamed from: d */
    public final String f94825d;

    /* JADX INFO: renamed from: h */
    public long f94829h;

    /* JADX INFO: renamed from: j */
    public String f94831j;

    /* JADX INFO: renamed from: k */
    public InterfaceC15888o0 f94832k;

    /* JADX INFO: renamed from: l */
    public b f94833l;

    /* JADX INFO: renamed from: m */
    public boolean f94834m;

    /* JADX INFO: renamed from: o */
    public boolean f94836o;

    /* JADX INFO: renamed from: i */
    public final boolean[] f94830i = new boolean[3];

    /* JADX INFO: renamed from: e */
    public final C18686w f94826e = new C18686w(7, 128);

    /* JADX INFO: renamed from: f */
    public final C18686w f94827f = new C18686w(8, 128);

    /* JADX INFO: renamed from: g */
    public final C18686w f94828g = new C18686w(6, 128);

    /* JADX INFO: renamed from: n */
    public long f94835n = -9223372036854775807L;

    /* JADX INFO: renamed from: p */
    public final C18615i0 f94837p = new C18615i0();

    /* JADX INFO: renamed from: t4.p$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15888o0 f94838a;

        /* JADX INFO: renamed from: b */
        public final boolean f94839b;

        /* JADX INFO: renamed from: c */
        public final boolean f94840c;

        /* JADX INFO: renamed from: d */
        public final SparseArray<C18949g.m> f94841d = new SparseArray<>();

        /* JADX INFO: renamed from: e */
        public final SparseArray<C18949g.l> f94842e = new SparseArray<>();

        /* JADX INFO: renamed from: f */
        public final C18951i f94843f;

        /* JADX INFO: renamed from: g */
        public byte[] f94844g;

        /* JADX INFO: renamed from: h */
        public int f94845h;

        /* JADX INFO: renamed from: i */
        public int f94846i;

        /* JADX INFO: renamed from: j */
        public long f94847j;

        /* JADX INFO: renamed from: k */
        public boolean f94848k;

        /* JADX INFO: renamed from: l */
        public long f94849l;

        /* JADX INFO: renamed from: m */
        public a f94850m;

        /* JADX INFO: renamed from: n */
        public a f94851n;

        /* JADX INFO: renamed from: o */
        public boolean f94852o;

        /* JADX INFO: renamed from: p */
        public long f94853p;

        /* JADX INFO: renamed from: q */
        public long f94854q;

        /* JADX INFO: renamed from: r */
        public boolean f94855r;

        /* JADX INFO: renamed from: s */
        public boolean f94856s;

        /* JADX INFO: renamed from: t4.p$b$a */
        public static final class a {

            /* JADX INFO: renamed from: a */
            public boolean f94857a;

            /* JADX INFO: renamed from: b */
            public boolean f94858b;

            /* JADX INFO: renamed from: c */
            public C18949g.m f94859c;

            /* JADX INFO: renamed from: d */
            public int f94860d;

            /* JADX INFO: renamed from: e */
            public int f94861e;

            /* JADX INFO: renamed from: f */
            public int f94862f;

            /* JADX INFO: renamed from: g */
            public int f94863g;

            /* JADX INFO: renamed from: h */
            public boolean f94864h;

            /* JADX INFO: renamed from: i */
            public boolean f94865i;

            /* JADX INFO: renamed from: j */
            public boolean f94866j;

            /* JADX INFO: renamed from: k */
            public boolean f94867k;

            /* JADX INFO: renamed from: l */
            public int f94868l;

            /* JADX INFO: renamed from: m */
            public int f94869m;

            /* JADX INFO: renamed from: n */
            public int f94870n;

            /* JADX INFO: renamed from: o */
            public int f94871o;

            /* JADX INFO: renamed from: p */
            public int f94872p;

            public a() {
            }

            /* JADX INFO: renamed from: b */
            public void m90649b() {
                this.f94858b = false;
                this.f94857a = false;
            }

            /* JADX INFO: renamed from: c */
            public final boolean m90650c(a aVar) {
                int i10;
                int i11;
                int i12;
                boolean z10;
                if (!this.f94857a) {
                    return false;
                }
                if (!aVar.f94857a) {
                    return true;
                }
                C18949g.m mVar = (C18949g.m) C18598a.m90020i(this.f94859c);
                C18949g.m mVar2 = (C18949g.m) C18598a.m90020i(aVar.f94859c);
                return (this.f94862f == aVar.f94862f && this.f94863g == aVar.f94863g && this.f94864h == aVar.f94864h && (!this.f94865i || !aVar.f94865i || this.f94866j == aVar.f94866j) && (((i10 = this.f94860d) == (i11 = aVar.f94860d) || (i10 != 0 && i11 != 0)) && (((i12 = mVar.f96297n) != 0 || mVar2.f96297n != 0 || (this.f94869m == aVar.f94869m && this.f94870n == aVar.f94870n)) && ((i12 != 1 || mVar2.f96297n != 1 || (this.f94871o == aVar.f94871o && this.f94872p == aVar.f94872p)) && (z10 = this.f94867k) == aVar.f94867k && (!z10 || this.f94868l == aVar.f94868l))))) ? false : true;
            }

            /* JADX INFO: renamed from: d */
            public boolean m90651d() {
                if (!this.f94858b) {
                    return false;
                }
                int i10 = this.f94861e;
                return i10 == 7 || i10 == 2;
            }

            /* JADX INFO: renamed from: e */
            public void m90652e(C18949g.m mVar, int i10, int i11, int i12, int i13, boolean z10, boolean z11, boolean z12, boolean z13, int i14, int i15, int i16, int i17, int i18) {
                this.f94859c = mVar;
                this.f94860d = i10;
                this.f94861e = i11;
                this.f94862f = i12;
                this.f94863g = i13;
                this.f94864h = z10;
                this.f94865i = z11;
                this.f94866j = z12;
                this.f94867k = z13;
                this.f94868l = i14;
                this.f94869m = i15;
                this.f94870n = i16;
                this.f94871o = i17;
                this.f94872p = i18;
                this.f94857a = true;
                this.f94858b = true;
            }

            /* JADX INFO: renamed from: f */
            public void m90653f(int i10) {
                this.f94861e = i10;
                this.f94858b = true;
            }
        }

        public b(InterfaceC15888o0 interfaceC15888o0, boolean z10, boolean z11) {
            this.f94838a = interfaceC15888o0;
            this.f94839b = z10;
            this.f94840c = z11;
            this.f94850m = new a();
            this.f94851n = new a();
            byte[] bArr = new byte[128];
            this.f94844g = bArr;
            this.f94843f = new C18951i(bArr, 0, 0);
            m90645g();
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
        public void m90639a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean zM92109e;
            boolean z12;
            int iM92113i;
            int i12;
            int i13;
            int iM92112h;
            int i14;
            int iM92112h2;
            int iM92110f;
            if (this.f94848k) {
                int i15 = i11 - i10;
                byte[] bArr2 = this.f94844g;
                int length = bArr2.length;
                int i16 = this.f94845h;
                if (length < i16 + i15) {
                    this.f94844g = Arrays.copyOf(bArr2, (i16 + i15) * 2);
                }
                System.arraycopy(bArr, i10, this.f94844g, this.f94845h, i15);
                int i17 = this.f94845h + i15;
                this.f94845h = i17;
                this.f94843f.m92114j(this.f94844g, 0, i17);
                if (this.f94843f.m92107c(8)) {
                    this.f94843f.m92116l();
                    int iM92110f2 = this.f94843f.m92110f(2);
                    this.f94843f.m92117m(5);
                    if (this.f94843f.m92108d()) {
                        this.f94843f.m92113i();
                        if (this.f94843f.m92108d()) {
                            int iM92113i2 = this.f94843f.m92113i();
                            if (!this.f94840c) {
                                this.f94848k = false;
                                this.f94851n.m90653f(iM92113i2);
                                return;
                            }
                            if (this.f94843f.m92108d()) {
                                int iM92113i3 = this.f94843f.m92113i();
                                if (this.f94842e.indexOfKey(iM92113i3) < 0) {
                                    this.f94848k = false;
                                    return;
                                }
                                C18949g.l lVar = this.f94842e.get(iM92113i3);
                                C18949g.m mVar = this.f94841d.get(lVar.f96282b);
                                if (mVar.f96294k) {
                                    if (!this.f94843f.m92107c(2)) {
                                        return;
                                    } else {
                                        this.f94843f.m92117m(2);
                                    }
                                }
                                if (this.f94843f.m92107c(mVar.f96296m)) {
                                    int iM92110f3 = this.f94843f.m92110f(mVar.f96296m);
                                    if (!mVar.f96295l) {
                                        if (this.f94843f.m92107c(1)) {
                                            boolean zM92109e2 = this.f94843f.m92109e();
                                            if (!zM92109e2) {
                                                z10 = zM92109e2;
                                                z11 = false;
                                            } else {
                                                if (!this.f94843f.m92107c(1)) {
                                                    return;
                                                }
                                                z10 = zM92109e2;
                                                z11 = true;
                                                zM92109e = this.f94843f.m92109e();
                                            }
                                            if (this.f94846i == 5) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (z12) {
                                                iM92113i = 0;
                                            } else if (!this.f94843f.m92108d()) {
                                                return;
                                            } else {
                                                iM92113i = this.f94843f.m92113i();
                                            }
                                            i12 = mVar.f96297n;
                                            if (i12 != 0) {
                                                if (this.f94843f.m92107c(mVar.f96298o)) {
                                                    iM92110f = this.f94843f.m92110f(mVar.f96298o);
                                                    if (lVar.f96283c || z10) {
                                                        i13 = iM92110f;
                                                        iM92112h = 0;
                                                    } else {
                                                        if (!this.f94843f.m92108d()) {
                                                            return;
                                                        }
                                                        iM92112h = this.f94843f.m92112h();
                                                        i13 = iM92110f;
                                                        i14 = 0;
                                                    }
                                                    iM92112h2 = i14;
                                                    this.f94851n.m90652e(mVar, iM92110f2, iM92113i2, iM92110f3, iM92113i3, z10, z11, zM92109e, z12, iM92113i, i13, iM92112h, i14, iM92112h2);
                                                    this.f94848k = false;
                                                }
                                                return;
                                            }
                                            if (i12 == 1 || mVar.f96299p) {
                                                i13 = 0;
                                                iM92112h = 0;
                                            } else {
                                                if (!this.f94843f.m92108d()) {
                                                    return;
                                                }
                                                int iM92112h3 = this.f94843f.m92112h();
                                                if (!lVar.f96283c || z10) {
                                                    i14 = iM92112h3;
                                                    i13 = 0;
                                                    iM92112h = 0;
                                                    iM92112h2 = 0;
                                                } else {
                                                    if (!this.f94843f.m92108d()) {
                                                        return;
                                                    }
                                                    iM92112h2 = this.f94843f.m92112h();
                                                    i14 = iM92112h3;
                                                    i13 = 0;
                                                    iM92112h = 0;
                                                }
                                            }
                                            this.f94851n.m90652e(mVar, iM92110f2, iM92113i2, iM92110f3, iM92113i3, z10, z11, zM92109e, z12, iM92113i, i13, iM92112h, i14, iM92112h2);
                                            this.f94848k = false;
                                            i14 = iM92112h;
                                            iM92112h2 = i14;
                                            this.f94851n.m90652e(mVar, iM92110f2, iM92113i2, iM92110f3, iM92113i3, z10, z11, zM92109e, z12, iM92113i, i13, iM92112h, i14, iM92112h2);
                                            this.f94848k = false;
                                        }
                                        return;
                                    }
                                    z10 = false;
                                    z11 = false;
                                    zM92109e = z11;
                                    if (this.f94846i == 5) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        iM92113i = 0;
                                    } else if (!this.f94843f.m92108d()) {
                                        return;
                                    } else {
                                        iM92113i = this.f94843f.m92113i();
                                    }
                                    i12 = mVar.f96297n;
                                    if (i12 != 0) {
                                        if (i12 == 1) {
                                        }
                                        i13 = 0;
                                        iM92112h = 0;
                                    } else {
                                        if (this.f94843f.m92107c(mVar.f96298o)) {
                                            return;
                                        }
                                        iM92110f = this.f94843f.m92110f(mVar.f96298o);
                                        if (lVar.f96283c) {
                                        }
                                        i13 = iM92110f;
                                        iM92112h = 0;
                                    }
                                    i14 = iM92112h;
                                    iM92112h2 = i14;
                                    this.f94851n.m90652e(mVar, iM92110f2, iM92113i2, iM92110f3, iM92113i3, z10, z11, zM92109e, z12, iM92113i, i13, iM92112h, i14, iM92112h2);
                                    this.f94848k = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public boolean m90640b(long j10, int i10, boolean z10) {
            if (this.f94846i == 9 || (this.f94840c && this.f94851n.m90650c(this.f94850m))) {
                if (z10 && this.f94852o) {
                    m90642d(i10 + ((int) (j10 - this.f94847j)));
                }
                this.f94853p = this.f94847j;
                this.f94854q = this.f94849l;
                this.f94855r = false;
                this.f94852o = true;
            }
            m90646h();
            this.f94846i = 24;
            return this.f94855r;
        }

        /* JADX INFO: renamed from: c */
        public boolean m90641c() {
            return this.f94840c;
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
        public final void m90642d(int i10) {
            long j10 = this.f94854q;
            if (j10 != -9223372036854775807L) {
                long j11 = this.f94847j;
                long j12 = this.f94853p;
                if (j11 == j12) {
                    return;
                }
                int i11 = (int) (j11 - j12);
                this.f94838a.mo72593b(j10, this.f94855r ? 1 : 0, i11, i10, null);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m90643e(C18949g.l lVar) {
            this.f94842e.append(lVar.f96281a, lVar);
        }

        /* JADX INFO: renamed from: f */
        public void m90644f(C18949g.m mVar) {
            this.f94841d.append(mVar.f96287d, mVar);
        }

        /* JADX INFO: renamed from: g */
        public void m90645g() {
            this.f94848k = false;
            this.f94852o = false;
            this.f94851n.m90649b();
        }

        /* JADX INFO: renamed from: h */
        public final void m90646h() {
            boolean zM90651d = this.f94839b ? this.f94851n.m90651d() : this.f94856s;
            boolean z10 = this.f94855r;
            int i10 = this.f94846i;
            boolean z11 = true;
            if (i10 != 5 && (!zM90651d || i10 != 1)) {
                z11 = false;
            }
            this.f94855r = z10 | z11;
        }

        /* JADX INFO: renamed from: i */
        public void m90647i(long j10, int i10, long j11, boolean z10) {
            this.f94846i = i10;
            this.f94849l = j11;
            this.f94847j = j10;
            this.f94856s = z10;
            if (!this.f94839b || i10 != 1) {
                if (!this.f94840c) {
                    return;
                }
                if (i10 != 5 && i10 != 1 && i10 != 2) {
                    return;
                }
            }
            a aVar = this.f94850m;
            this.f94850m = this.f94851n;
            this.f94851n = aVar;
            aVar.m90649b();
            this.f94845h = 0;
            this.f94848k = true;
        }
    }

    public C18679p(C18662g0 c18662g0, boolean z10, boolean z11, String str) {
        this.f94822a = c18662g0;
        this.f94823b = z10;
        this.f94824c = z11;
        this.f94825d = str;
    }

    /* JADX INFO: renamed from: b */
    private void m90635b() {
        C18598a.m90020i(this.f94832k);
        C18643w0.m90423h(this.f94833l);
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: a */
    public void mo90513a() {
        this.f94829h = 0L;
        this.f94836o = false;
        this.f94835n = -9223372036854775807L;
        C18949g.m92071c(this.f94830i);
        this.f94826e.m90703d();
        this.f94827f.m90703d();
        this.f94828g.m90703d();
        this.f94822a.m90537b();
        b bVar = this.f94833l;
        if (bVar != null) {
            bVar.m90645g();
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: c */
    public void mo90515c(C18615i0 c18615i0) {
        int i10;
        m90635b();
        int iM90120g = c18615i0.m90120g();
        int iM90121j = c18615i0.m90121j();
        byte[] bArrM90119f = c18615i0.m90119f();
        this.f94829h += (long) c18615i0.m90111a();
        this.f94832k.m81268f(c18615i0, c18615i0.m90111a());
        while (true) {
            int iM92073e = C18949g.m92073e(bArrM90119f, iM90120g, iM90121j, this.f94830i);
            if (iM92073e == iM90121j) {
                m90637h(bArrM90119f, iM90120g, iM90121j);
                return;
            }
            int iM92078j = C18949g.m92078j(bArrM90119f, iM92073e);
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
                m90637h(bArrM90119f, iM90120g, i11);
            }
            int i14 = iM90121j - i11;
            long j10 = this.f94829h - ((long) i14);
            m90636g(j10, i14, i13 < 0 ? -i13 : 0, this.f94835n);
            m90638i(j10, iM92078j, this.f94835n);
            iM90120g = i11 + i12;
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: d */
    public void mo90516d(long j10, int i10) {
        this.f94835n = j10;
        this.f94836o |= (i10 & 2) != 0;
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: e */
    public void mo90517e(boolean z10) {
        m90635b();
        if (z10) {
            this.f94822a.m90540e();
            m90636g(this.f94829h, 0, 0, this.f94835n);
            m90638i(this.f94829h, 9, this.f94835n);
            m90636g(this.f94829h, 0, 0, this.f94835n);
        }
    }

    @Override // p633t4.InterfaceC18673m
    /* JADX INFO: renamed from: f */
    public void mo90518f(InterfaceC15893r interfaceC15893r, InterfaceC18672l0.d dVar) {
        dVar.m90612a();
        this.f94831j = dVar.m90613b();
        InterfaceC15888o0 interfaceC15888o0Mo72503l = interfaceC15893r.mo72503l(dVar.m90614c(), 2);
        this.f94832k = interfaceC15888o0Mo72503l;
        this.f94833l = new b(interfaceC15888o0Mo72503l, this.f94823b, this.f94824c);
        this.f94822a.m90539d(interfaceC15893r, dVar);
    }

    /* JADX INFO: renamed from: g */
    public final void m90636g(long j10, int i10, int i11, long j11) {
        if (!this.f94834m || this.f94833l.m90641c()) {
            this.f94826e.m90701b(i11);
            this.f94827f.m90701b(i11);
            boolean z10 = this.f94834m;
            C18686w c18686w = this.f94826e;
            if (z10) {
                if (c18686w.m90702c()) {
                    C18686w c18686w2 = this.f94826e;
                    C18949g.m mVarM92059C = C18949g.m92059C(c18686w2.f94977d, 3, c18686w2.f94978e);
                    this.f94822a.m90541f(mVarM92059C.f96303t);
                    this.f94833l.m90644f(mVarM92059C);
                    this.f94826e.m90703d();
                } else if (this.f94827f.m90702c()) {
                    C18686w c18686w3 = this.f94827f;
                    this.f94833l.m90643e(C18949g.m92057A(c18686w3.f94977d, 3, c18686w3.f94978e));
                    this.f94827f.m90703d();
                }
            } else if (c18686w.m90702c() && this.f94827f.m90702c()) {
                ArrayList arrayList = new ArrayList();
                C18686w c18686w4 = this.f94826e;
                arrayList.add(Arrays.copyOf(c18686w4.f94977d, c18686w4.f94978e));
                C18686w c18686w5 = this.f94827f;
                arrayList.add(Arrays.copyOf(c18686w5.f94977d, c18686w5.f94978e));
                C18686w c18686w6 = this.f94826e;
                C18949g.m mVarM92059C2 = C18949g.m92059C(c18686w6.f94977d, 3, c18686w6.f94978e);
                C18686w c18686w7 = this.f94827f;
                C18949g.l lVarM92057A = C18949g.m92057A(c18686w7.f94977d, 3, c18686w7.f94978e);
                this.f94832k.mo72592a(new C1072a.b().m5474j0(this.f94831j).m5461W(this.f94825d).m5489y0("video/avc").m5459U(C18616j.m90150f(mVarM92059C2.f96284a, mVarM92059C2.f96285b, mVarM92059C2.f96286c)).m5453D0(mVarM92059C2.f96289f).m5472h0(mVarM92059C2.f96290g).m5460V(new C17564i.b().m85726d(mVarM92059C2.f96300q).m85725c(mVarM92059C2.f96301r).m85727e(mVarM92059C2.f96302s).m85729g(mVarM92059C2.f96292i + 8).m85724b(mVarM92059C2.f96293j + 8).m85723a()).m5485u0(mVarM92059C2.f96291h).m5475k0(arrayList).m5480p0(mVarM92059C2.f96303t).m5454P());
                this.f94834m = true;
                this.f94822a.m90541f(mVarM92059C2.f96303t);
                this.f94833l.m90644f(mVarM92059C2);
                this.f94833l.m90643e(lVarM92057A);
                this.f94826e.m90703d();
                this.f94827f.m90703d();
            }
        }
        if (this.f94828g.m90701b(i11)) {
            C18686w c18686w8 = this.f94828g;
            this.f94837p.m90109Y(this.f94828g.f94977d, C18949g.m92068L(c18686w8.f94977d, c18686w8.f94978e));
            this.f94837p.m90112a0(4);
            this.f94822a.m90538c(j11, this.f94837p);
        }
        if (this.f94833l.m90640b(j10, i10, this.f94834m)) {
            this.f94836o = false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m90637h(byte[] bArr, int i10, int i11) {
        if (!this.f94834m || this.f94833l.m90641c()) {
            this.f94826e.m90700a(bArr, i10, i11);
            this.f94827f.m90700a(bArr, i10, i11);
        }
        this.f94828g.m90700a(bArr, i10, i11);
        this.f94833l.m90639a(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: i */
    public final void m90638i(long j10, int i10, long j11) {
        if (!this.f94834m || this.f94833l.m90641c()) {
            this.f94826e.m90704e(i10);
            this.f94827f.m90704e(i10);
        }
        this.f94828g.m90704e(i10);
        this.f94833l.m90647i(j10, i10, j11, this.f94836o);
    }
}
