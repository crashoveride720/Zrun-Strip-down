package p321f3;

import androidx.media3.common.C1072a;
import androidx.media3.common.DrmInitData;
import com.artillery.ctc.uitls.MemoryConstants;
import java.io.IOException;
import java.util.Objects;
import p025b3.InterfaceC1496m;
import p025b3.InterfaceC1507t;
import p025b3.InterfaceC1508u;
import p384i3.InterfaceC14464b;
import p472m3.InterfaceC15888o0;
import p567q2.C17549a0;
import p567q2.InterfaceC17566j;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.InterfaceC18624n;
import p692w2.C19652f;
import p745y2.C20507v2;

/* JADX INFO: renamed from: f3.y0 */
/* JADX INFO: loaded from: classes.dex */
public class C13559y0 implements InterfaceC15888o0 {

    /* JADX INFO: renamed from: A */
    public C1072a f75939A;

    /* JADX INFO: renamed from: B */
    public C1072a f75940B;

    /* JADX INFO: renamed from: C */
    public long f75941C;

    /* JADX INFO: renamed from: E */
    public boolean f75943E;

    /* JADX INFO: renamed from: F */
    public long f75944F;

    /* JADX INFO: renamed from: G */
    public boolean f75945G;

    /* JADX INFO: renamed from: a */
    public final C13555w0 f75946a;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1508u f75949d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC1507t.a f75950e;

    /* JADX INFO: renamed from: f */
    public d f75951f;

    /* JADX INFO: renamed from: g */
    public C1072a f75952g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1496m f75953h;

    /* JADX INFO: renamed from: p */
    public int f75961p;

    /* JADX INFO: renamed from: q */
    public int f75962q;

    /* JADX INFO: renamed from: r */
    public int f75963r;

    /* JADX INFO: renamed from: s */
    public int f75964s;

    /* JADX INFO: renamed from: w */
    public boolean f75968w;

    /* JADX INFO: renamed from: z */
    public boolean f75971z;

    /* JADX INFO: renamed from: b */
    public final b f75947b = new b();

    /* JADX INFO: renamed from: i */
    public int f75954i = 1000;

    /* JADX INFO: renamed from: j */
    public long[] f75955j = new long[1000];

    /* JADX INFO: renamed from: k */
    public long[] f75956k = new long[1000];

    /* JADX INFO: renamed from: n */
    public long[] f75959n = new long[1000];

    /* JADX INFO: renamed from: m */
    public int[] f75958m = new int[1000];

    /* JADX INFO: renamed from: l */
    public int[] f75957l = new int[1000];

    /* JADX INFO: renamed from: o */
    public InterfaceC15888o0.a[] f75960o = new InterfaceC15888o0.a[1000];

    /* JADX INFO: renamed from: c */
    public final C13515f1<c> f75948c = new C13515f1<>(new InterfaceC18624n() { // from class: f3.x0
        @Override // p631t2.InterfaceC18624n
        public final void accept(Object obj) {
            ((C13559y0.c) obj).f75976b.release();
        }
    });

    /* JADX INFO: renamed from: t */
    public long f75965t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: u */
    public long f75966u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    public long f75967v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: y */
    public boolean f75970y = true;

    /* JADX INFO: renamed from: x */
    public boolean f75969x = true;

    /* JADX INFO: renamed from: D */
    public boolean f75942D = true;

    /* JADX INFO: renamed from: f3.y0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public int f75972a;

        /* JADX INFO: renamed from: b */
        public long f75973b;

        /* JADX INFO: renamed from: c */
        public InterfaceC15888o0.a f75974c;
    }

    /* JADX INFO: renamed from: f3.y0$c */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final C1072a f75975a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC1508u.b f75976b;

        public c(C1072a c1072a, InterfaceC1508u.b bVar) {
            this.f75975a = c1072a;
            this.f75976b = bVar;
        }
    }

    /* JADX INFO: renamed from: f3.y0$d */
    public interface d {
        /* JADX INFO: renamed from: n */
        void mo72504n(C1072a c1072a);
    }

    public C13559y0(InterfaceC14464b interfaceC14464b, InterfaceC1508u interfaceC1508u, InterfaceC1507t.a aVar) {
        this.f75949d = interfaceC1508u;
        this.f75950e = aVar;
        this.f75946a = new C13555w0(interfaceC14464b);
    }

    /* JADX INFO: renamed from: l */
    public static C13559y0 m72567l(InterfaceC14464b interfaceC14464b, InterfaceC1508u interfaceC1508u, InterfaceC1507t.a aVar) {
        return new C13559y0(interfaceC14464b, (InterfaceC1508u) C18598a.m90016e(interfaceC1508u), (InterfaceC1507t.a) C18598a.m90016e(aVar));
    }

    /* JADX INFO: renamed from: A */
    public final int m72568A(int i10) {
        int i11 = this.f75963r + i10;
        int i12 = this.f75954i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    /* JADX INFO: renamed from: B */
    public final synchronized int m72569B(long j10, boolean z10) throws Throwable {
        Throwable th2;
        try {
            try {
                int iM72568A = m72568A(this.f75964s);
                if (!m72572E() || j10 < this.f75959n[iM72568A]) {
                    return 0;
                }
                if (j10 <= this.f75967v || !z10) {
                    int iM72606t = m72606t(iM72568A, this.f75961p - this.f75964s, j10, true);
                    if (iM72606t == -1) {
                        return 0;
                    }
                    return iM72606t;
                }
                try {
                    return this.f75961p - this.f75964s;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: C */
    public final synchronized C1072a m72570C() {
        return this.f75970y ? null : this.f75940B;
    }

    /* JADX INFO: renamed from: D */
    public final int m72571D() {
        return this.f75962q + this.f75961p;
    }

    /* JADX INFO: renamed from: E */
    public final boolean m72572E() {
        return this.f75964s != this.f75961p;
    }

    /* JADX INFO: renamed from: F */
    public final synchronized boolean m72573F() {
        return this.f75968w;
    }

    /* JADX INFO: renamed from: G */
    public synchronized boolean m72574G(boolean z10) {
        C1072a c1072a;
        boolean z11 = true;
        if (m72572E()) {
            if (this.f75948c.m72354e(m72612z()).f75975a != this.f75952g) {
                return true;
            }
            return m72575H(m72568A(this.f75964s));
        }
        if (!z10 && !this.f75968w && ((c1072a = this.f75940B) == null || c1072a == this.f75952g)) {
            z11 = false;
        }
        return z11;
    }

    /* JADX INFO: renamed from: H */
    public final boolean m72575H(int i10) {
        InterfaceC1496m interfaceC1496m = this.f75953h;
        if (interfaceC1496m == null || interfaceC1496m.getState() == 4) {
            return true;
        }
        return (this.f75958m[i10] & MemoryConstants.f12967GB) == 0 && this.f75953h.mo7853b();
    }

    /* JADX INFO: renamed from: I */
    public void m72576I() throws IOException {
        InterfaceC1496m interfaceC1496m = this.f75953h;
        if (interfaceC1496m != null && interfaceC1496m.getState() == 1) {
            throw ((InterfaceC1496m.a) C18598a.m90016e(this.f75953h.getError()));
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m72577J(C1072a c1072a, C20507v2 c20507v2) {
        C1072a c1072a2 = this.f75952g;
        boolean z10 = c1072a2 == null;
        DrmInitData drmInitData = c1072a2 == null ? null : c1072a2.f4708s;
        this.f75952g = c1072a;
        DrmInitData drmInitData2 = c1072a.f4708s;
        InterfaceC1508u interfaceC1508u = this.f75949d;
        c20507v2.f101089b = interfaceC1508u != null ? c1072a.m5406c(interfaceC1508u.mo7906e(c1072a)) : c1072a;
        c20507v2.f101088a = this.f75953h;
        if (this.f75949d == null) {
            return;
        }
        if (z10 || !Objects.equals(drmInitData, drmInitData2)) {
            InterfaceC1496m interfaceC1496m = this.f75953h;
            InterfaceC1496m interfaceC1496mMo7904c = this.f75949d.mo7904c(this.f75950e, c1072a);
            this.f75953h = interfaceC1496mMo7904c;
            c20507v2.f101088a = interfaceC1496mMo7904c;
            if (interfaceC1496m != null) {
                interfaceC1496m.mo7857g(this.f75950e);
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final synchronized int m72578K(C20507v2 c20507v2, C19652f c19652f, boolean z10, boolean z11, b bVar) {
        try {
            c19652f.f98246e = false;
            if (!m72572E()) {
                if (!z11 && !this.f75968w) {
                    C1072a c1072a = this.f75940B;
                    if (c1072a == null || (!z10 && c1072a == this.f75952g)) {
                        return -3;
                    }
                    m72577J((C1072a) C18598a.m90016e(c1072a), c20507v2);
                    return -5;
                }
                c19652f.m94049r(4);
                c19652f.f98247f = Long.MIN_VALUE;
                return -4;
            }
            C1072a c1072a2 = this.f75948c.m72354e(m72612z()).f75975a;
            if (!z10 && c1072a2 == this.f75952g) {
                int iM72568A = m72568A(this.f75964s);
                if (!m72575H(iM72568A)) {
                    c19652f.f98246e = true;
                    return -3;
                }
                c19652f.m94049r(this.f75958m[iM72568A]);
                if (this.f75964s == this.f75961p - 1 && (z11 || this.f75968w)) {
                    c19652f.m94041e(536870912);
                }
                c19652f.f98247f = this.f75959n[iM72568A];
                bVar.f75972a = this.f75957l[iM72568A];
                bVar.f75973b = this.f75956k[iM72568A];
                bVar.f75974c = this.f75960o[iM72568A];
                return -4;
            }
            m72577J(c1072a2, c20507v2);
            return -5;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: L */
    public void m72579L() {
        m72603q();
        m72582O();
    }

    /* JADX INFO: renamed from: M */
    public int m72580M(C20507v2 c20507v2, C19652f c19652f, int i10, boolean z10) {
        int iM72578K = m72578K(c20507v2, c19652f, (i10 & 2) != 0, z10, this.f75947b);
        if (iM72578K == -4 && !c19652f.m94044l()) {
            boolean z11 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                C13555w0 c13555w0 = this.f75946a;
                if (z11) {
                    c13555w0.m72542e(c19652f, this.f75947b);
                } else {
                    c13555w0.m72545l(c19652f, this.f75947b);
                }
            }
            if (!z11) {
                this.f75964s++;
            }
        }
        return iM72578K;
    }

    /* JADX INFO: renamed from: N */
    public void m72581N() {
        m72584Q(true);
        m72582O();
    }

    /* JADX INFO: renamed from: O */
    public final void m72582O() {
        InterfaceC1496m interfaceC1496m = this.f75953h;
        if (interfaceC1496m != null) {
            interfaceC1496m.mo7857g(this.f75950e);
            this.f75953h = null;
            this.f75952g = null;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m72583P() {
        m72584Q(false);
    }

    /* JADX INFO: renamed from: Q */
    public void m72584Q(boolean z10) {
        this.f75946a.m72546m();
        this.f75961p = 0;
        this.f75962q = 0;
        this.f75963r = 0;
        this.f75964s = 0;
        this.f75969x = true;
        this.f75965t = Long.MIN_VALUE;
        this.f75966u = Long.MIN_VALUE;
        this.f75967v = Long.MIN_VALUE;
        this.f75968w = false;
        this.f75948c.m72351b();
        if (z10) {
            this.f75939A = null;
            this.f75940B = null;
            this.f75970y = true;
            this.f75942D = true;
        }
    }

    /* JADX INFO: renamed from: R */
    public final synchronized void m72585R() {
        this.f75964s = 0;
        this.f75946a.m72547n();
    }

    /* JADX INFO: renamed from: S */
    public final synchronized boolean m72586S(int i10) {
        m72585R();
        int i11 = this.f75962q;
        if (i10 >= i11 && i10 <= this.f75961p + i11) {
            this.f75965t = Long.MIN_VALUE;
            this.f75964s = i10 - i11;
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004f A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[Catch: all -> 0x005b, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x005b, blocks: (B:31:0x0051, B:43:0x0065, B:26:0x0048), top: B:49:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x004f, please report this as an issue */
    /* JADX INFO: renamed from: T */
    public final synchronized boolean m72587T(long j10, boolean z10) throws Throwable {
        Throwable th2;
        long j11;
        int iM72605s;
        C13559y0 c13559y0;
        try {
            try {
                m72585R();
                int iM72568A = m72568A(this.f75964s);
                if (!m72572E() || j10 < this.f75959n[iM72568A] || (j10 > this.f75967v && !z10)) {
                    return false;
                }
                boolean z11 = this.f75942D;
                int i10 = this.f75961p;
                if (z11) {
                    try {
                        j11 = j10;
                        try {
                            iM72605s = m72605s(iM72568A, i10 - this.f75964s, j11, z10);
                            c13559y0 = this;
                            if (iM72605s == -1) {
                                return false;
                            }
                            c13559y0.f75965t = j11;
                            c13559y0.f75964s += iM72605s;
                            return true;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th2 = th4;
                    }
                } else {
                    j11 = j10;
                    try {
                        int i11 = i10 - this.f75964s;
                        c13559y0 = this;
                        iM72605s = c13559y0.m72606t(iM72568A, i11, j11, true);
                        if (iM72605s == -1) {
                            return false;
                        }
                        c13559y0.f75965t = j11;
                        c13559y0.f75964s += iM72605s;
                        return true;
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                throw th2;
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        th2 = th;
        throw th2;
    }

    /* JADX INFO: renamed from: U */
    public final void m72588U(long j10) {
        this.f75965t = j10;
    }

    /* JADX INFO: renamed from: V */
    public final synchronized boolean m72589V(C1072a c1072a) {
        try {
            this.f75970y = false;
            if (Objects.equals(c1072a, this.f75940B)) {
                return false;
            }
            if (this.f75948c.m72356g() || !this.f75948c.m72355f().f75975a.equals(c1072a)) {
                this.f75940B = c1072a;
            } else {
                this.f75940B = this.f75948c.m72355f().f75975a;
            }
            boolean z10 = this.f75942D;
            C1072a c1072a2 = this.f75940B;
            this.f75942D = z10 & C17549a0.m85612a(c1072a2.f4704o, c1072a2.f4700k);
            this.f75943E = false;
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m72590W(d dVar) {
        this.f75951f = dVar;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: X */
    public final synchronized void m72591X(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f75964s + i10 <= this.f75961p) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            z10 = false;
        }
        C18598a.m90012a(z10);
        this.f75964s += i10;
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: a */
    public final void mo72592a(C1072a c1072a) {
        C1072a c1072aM72607u = m72607u(c1072a);
        this.f75971z = false;
        this.f75939A = c1072a;
        boolean zM72589V = m72589V(c1072aM72607u);
        d dVar = this.f75951f;
        if (dVar == null || !zM72589V) {
            return;
        }
        dVar.mo72504n(c1072aM72607u);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: b */
    public void mo72593b(long j10, int i10, int i11, int i12, InterfaceC15888o0.a aVar) {
        int i13;
        if (this.f75971z) {
            mo72592a((C1072a) C18598a.m90020i(this.f75939A));
        }
        int i14 = i10 & 1;
        boolean z10 = i14 != 0;
        if (this.f75969x) {
            if (!z10) {
                return;
            } else {
                this.f75969x = false;
            }
        }
        long j11 = this.f75944F + j10;
        if (!this.f75942D) {
            i13 = i10;
        } else {
            if (j11 < this.f75965t) {
                return;
            }
            if (i14 == 0) {
                if (!this.f75943E) {
                    C18642w.m90344i("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.f75940B);
                    this.f75943E = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f75945G) {
            if (!z10 || !m72596i(j11)) {
                return;
            } else {
                this.f75945G = false;
            }
        }
        m72597j(j11, i13, (this.f75946a.m72541d() - ((long) i11)) - ((long) i12), i11, aVar);
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: c */
    public final int mo72594c(InterfaceC17566j interfaceC17566j, int i10, boolean z10, int i11) throws IOException {
        return this.f75946a.m72548o(interfaceC17566j, i10, z10);
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: g */
    public final void mo72595g(C18615i0 c18615i0, int i10, int i11) {
        this.f75946a.m72549p(c18615i0, i10);
    }

    /* JADX INFO: renamed from: i */
    public final synchronized boolean m72596i(long j10) {
        if (this.f75961p == 0) {
            return j10 > this.f75966u;
        }
        if (m72610x() >= j10) {
            return false;
        }
        m72604r(this.f75962q + m72598k(j10));
        return true;
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m72597j(long j10, int i10, long j11, int i11, InterfaceC15888o0.a aVar) {
        try {
            int i12 = this.f75961p;
            if (i12 > 0) {
                int iM72568A = m72568A(i12 - 1);
                C18598a.m90012a(this.f75956k[iM72568A] + ((long) this.f75957l[iM72568A]) <= j11);
            }
            this.f75968w = (536870912 & i10) != 0;
            this.f75967v = Math.max(this.f75967v, j10);
            int iM72568A2 = m72568A(this.f75961p);
            this.f75959n[iM72568A2] = j10;
            this.f75956k[iM72568A2] = j11;
            this.f75957l[iM72568A2] = i11;
            this.f75958m[iM72568A2] = i10;
            this.f75960o[iM72568A2] = aVar;
            this.f75955j[iM72568A2] = this.f75941C;
            if (this.f75948c.m72356g() || !this.f75948c.m72355f().f75975a.equals(this.f75940B)) {
                C1072a c1072a = (C1072a) C18598a.m90016e(this.f75940B);
                InterfaceC1508u interfaceC1508u = this.f75949d;
                this.f75948c.m72350a(m72571D(), new c(c1072a, interfaceC1508u != null ? interfaceC1508u.mo7905d(this.f75950e, c1072a) : InterfaceC1508u.b.f6983a));
            }
            int i13 = this.f75961p + 1;
            this.f75961p = i13;
            int i14 = this.f75954i;
            if (i13 == i14) {
                int i15 = i14 + 1000;
                long[] jArr = new long[i15];
                long[] jArr2 = new long[i15];
                long[] jArr3 = new long[i15];
                int[] iArr = new int[i15];
                int[] iArr2 = new int[i15];
                InterfaceC15888o0.a[] aVarArr = new InterfaceC15888o0.a[i15];
                int i16 = this.f75963r;
                int i17 = i14 - i16;
                System.arraycopy(this.f75956k, i16, jArr2, 0, i17);
                System.arraycopy(this.f75959n, this.f75963r, jArr3, 0, i17);
                System.arraycopy(this.f75958m, this.f75963r, iArr, 0, i17);
                System.arraycopy(this.f75957l, this.f75963r, iArr2, 0, i17);
                System.arraycopy(this.f75960o, this.f75963r, aVarArr, 0, i17);
                System.arraycopy(this.f75955j, this.f75963r, jArr, 0, i17);
                int i18 = this.f75963r;
                System.arraycopy(this.f75956k, 0, jArr2, i17, i18);
                System.arraycopy(this.f75959n, 0, jArr3, i17, i18);
                System.arraycopy(this.f75958m, 0, iArr, i17, i18);
                System.arraycopy(this.f75957l, 0, iArr2, i17, i18);
                System.arraycopy(this.f75960o, 0, aVarArr, i17, i18);
                System.arraycopy(this.f75955j, 0, jArr, i17, i18);
                this.f75956k = jArr2;
                this.f75959n = jArr3;
                this.f75958m = iArr;
                this.f75957l = iArr2;
                this.f75960o = aVarArr;
                this.f75955j = jArr;
                this.f75963r = 0;
                this.f75954i = i15;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m72598k(long j10) {
        int i10 = this.f75961p;
        int iM72568A = m72568A(i10 - 1);
        while (i10 > this.f75964s && this.f75959n[iM72568A] >= j10) {
            i10--;
            iM72568A--;
            if (iM72568A == -1) {
                iM72568A = this.f75954i - 1;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: m */
    public final synchronized long m72599m(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        try {
            try {
                int i10 = this.f75961p;
                if (i10 != 0) {
                    long[] jArr = this.f75959n;
                    int i11 = this.f75963r;
                    if (j10 >= jArr[i11]) {
                        if (z11) {
                            try {
                                int i12 = this.f75964s;
                                if (i12 != i10) {
                                    i10 = i12 + 1;
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        }
                        int iM72606t = m72606t(i11, i10, j10, z10);
                        if (iM72606t == -1) {
                            return -1L;
                        }
                        return m72601o(iM72606t);
                    }
                }
                return -1L;
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: n */
    public final synchronized long m72600n() {
        int i10 = this.f75961p;
        if (i10 == 0) {
            return -1L;
        }
        return m72601o(i10);
    }

    /* JADX INFO: renamed from: o */
    public final long m72601o(int i10) {
        this.f75966u = Math.max(this.f75966u, m72611y(i10));
        this.f75961p -= i10;
        int i11 = this.f75962q + i10;
        this.f75962q = i11;
        int i12 = this.f75963r + i10;
        this.f75963r = i12;
        int i13 = this.f75954i;
        if (i12 >= i13) {
            this.f75963r = i12 - i13;
        }
        int i14 = this.f75964s - i10;
        this.f75964s = i14;
        if (i14 < 0) {
            this.f75964s = 0;
        }
        this.f75948c.m72353d(i11);
        if (this.f75961p != 0) {
            return this.f75956k[this.f75963r];
        }
        int i15 = this.f75963r;
        if (i15 == 0) {
            i15 = this.f75954i;
        }
        int i16 = i15 - 1;
        return this.f75956k[i16] + ((long) this.f75957l[i16]);
    }

    /* JADX INFO: renamed from: p */
    public final void m72602p(long j10, boolean z10, boolean z11) {
        this.f75946a.m72540b(m72599m(j10, z10, z11));
    }

    /* JADX INFO: renamed from: q */
    public final void m72603q() {
        this.f75946a.m72540b(m72600n());
    }

    /* JADX INFO: renamed from: r */
    public final long m72604r(int i10) {
        int iM72571D = m72571D() - i10;
        boolean z10 = false;
        C18598a.m90012a(iM72571D >= 0 && iM72571D <= this.f75961p - this.f75964s);
        int i11 = this.f75961p - iM72571D;
        this.f75961p = i11;
        this.f75967v = Math.max(this.f75966u, m72611y(i11));
        if (iM72571D == 0 && this.f75968w) {
            z10 = true;
        }
        this.f75968w = z10;
        this.f75948c.m72352c(i10);
        int i12 = this.f75961p;
        if (i12 == 0) {
            return 0L;
        }
        int iM72568A = m72568A(i12 - 1);
        return this.f75956k[iM72568A] + ((long) this.f75957l[iM72568A]);
    }

    /* JADX INFO: renamed from: s */
    public final int m72605s(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f75959n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f75954i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    public final int m72606t(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f75959n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f75958m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f75954i) {
                i10 = 0;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: u */
    public C1072a m72607u(C1072a c1072a) {
        return (this.f75944F == 0 || c1072a.f4709t == Long.MAX_VALUE) ? c1072a : c1072a.m5405b().m5452C0(c1072a.f4709t + this.f75944F).m5454P();
    }

    /* JADX INFO: renamed from: v */
    public final int m72608v() {
        return this.f75962q;
    }

    /* JADX INFO: renamed from: w */
    public final synchronized long m72609w() {
        return this.f75967v;
    }

    /* JADX INFO: renamed from: x */
    public final synchronized long m72610x() {
        return Math.max(this.f75966u, m72611y(this.f75964s));
    }

    /* JADX INFO: renamed from: y */
    public final long m72611y(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iM72568A = m72568A(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f75959n[iM72568A]);
            if ((this.f75958m[iM72568A] & 1) != 0) {
                return jMax;
            }
            iM72568A--;
            if (iM72568A == -1) {
                iM72568A = this.f75954i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: z */
    public final int m72612z() {
        return this.f75962q + this.f75964s;
    }
}
