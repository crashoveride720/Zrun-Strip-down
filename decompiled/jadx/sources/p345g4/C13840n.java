package p345g4;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kg.AbstractC15407z;
import p026b4.C1514a;
import p405j4.C14754t;
import p405j4.InterfaceC14753s;
import p416jg.InterfaceC14884g;
import p472m3.C15862b0;
import p472m3.C15863c;
import p472m3.C15876i0;
import p472m3.C15880k0;
import p472m3.C15890p0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15886n0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15889p;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p472m3.InterfaceC15898u;
import p567q2.C17555d0;
import p567q2.C17593z;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;
import p647u2.AbstractC18946d;
import p647u2.C18944b;
import p647u2.C18949g;

/* JADX INFO: renamed from: g4.n */
/* JADX INFO: loaded from: classes.dex */
public final class C13840n implements InterfaceC15889p, InterfaceC15878j0 {

    /* JADX INFO: renamed from: G */
    @Deprecated
    public static final InterfaceC15898u f76933G = new InterfaceC15898u() { // from class: g4.m
        @Override // p472m3.InterfaceC15898u
        /* JADX INFO: renamed from: b */
        public final InterfaceC15889p[] mo71418b() {
            return C13840n.m73488o();
        }
    };

    /* JADX INFO: renamed from: A */
    public a[] f76934A;

    /* JADX INFO: renamed from: B */
    public long[][] f76935B;

    /* JADX INFO: renamed from: C */
    public int f76936C;

    /* JADX INFO: renamed from: D */
    public long f76937D;

    /* JADX INFO: renamed from: E */
    public int f76938E;

    /* JADX INFO: renamed from: F */
    public C1514a f76939F;

    /* JADX INFO: renamed from: a */
    public final InterfaceC14753s.a f76940a;

    /* JADX INFO: renamed from: b */
    public final int f76941b;

    /* JADX INFO: renamed from: c */
    public final C18615i0 f76942c;

    /* JADX INFO: renamed from: d */
    public final C18615i0 f76943d;

    /* JADX INFO: renamed from: e */
    public final C18615i0 f76944e;

    /* JADX INFO: renamed from: f */
    public final C18615i0 f76945f;

    /* JADX INFO: renamed from: g */
    public final ArrayDeque<AbstractC18946d.b> f76946g;

    /* JADX INFO: renamed from: h */
    public final C13843q f76947h;

    /* JADX INFO: renamed from: i */
    public final List<C17593z.a> f76948i;

    /* JADX INFO: renamed from: j */
    public AbstractC15407z<InterfaceC15886n0> f76949j;

    /* JADX INFO: renamed from: k */
    public int f76950k;

    /* JADX INFO: renamed from: l */
    public int f76951l;

    /* JADX INFO: renamed from: m */
    public long f76952m;

    /* JADX INFO: renamed from: n */
    public int f76953n;

    /* JADX INFO: renamed from: o */
    public C18615i0 f76954o;

    /* JADX INFO: renamed from: p */
    public int f76955p;

    /* JADX INFO: renamed from: q */
    public int f76956q;

    /* JADX INFO: renamed from: r */
    public int f76957r;

    /* JADX INFO: renamed from: s */
    public int f76958s;

    /* JADX INFO: renamed from: t */
    public boolean f76959t;

    /* JADX INFO: renamed from: u */
    public boolean f76960u;

    /* JADX INFO: renamed from: v */
    public boolean f76961v;

    /* JADX INFO: renamed from: w */
    public long f76962w;

    /* JADX INFO: renamed from: x */
    public boolean f76963x;

    /* JADX INFO: renamed from: y */
    public long f76964y;

    /* JADX INFO: renamed from: z */
    public InterfaceC15893r f76965z;

    /* JADX INFO: renamed from: g4.n$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C13846t f76966a;

        /* JADX INFO: renamed from: b */
        public final C13849w f76967b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC15888o0 f76968c;

        /* JADX INFO: renamed from: d */
        public final C15890p0 f76969d;

        /* JADX INFO: renamed from: e */
        public int f76970e;

        public a(C13846t c13846t, C13849w c13849w, InterfaceC15888o0 interfaceC15888o0) {
            this.f76966a = c13846t;
            this.f76967b = c13849w;
            this.f76968c = interfaceC15888o0;
            this.f76969d = "audio/true-hd".equals(c13846t.f76991g.f4704o) ? new C15890p0() : null;
        }
    }

    public C13840n(InterfaceC14753s.a aVar, int i10) {
        this.f76940a = aVar;
        this.f76941b = i10;
        this.f76949j = AbstractC15407z.m79719C();
        this.f76950k = (i10 & 4) != 0 ? 3 : 0;
        this.f76947h = new C13843q();
        this.f76948i = new ArrayList();
        this.f76945f = new C18615i0(16);
        this.f76946g = new ArrayDeque<>();
        this.f76942c = new C18615i0(C18949g.f96222a);
        this.f76943d = new C18615i0(6);
        this.f76944e = new C18615i0();
        this.f76955p = -1;
        this.f76965z = InterfaceC15893r.f84333m1;
        this.f76934A = new a[0];
    }

    /* JADX INFO: renamed from: A */
    public static long m73483A(C13849w c13849w, long j10, long j11) {
        int iM73492y = m73492y(c13849w, j10);
        return iM73492y == -1 ? j11 : Math.min(c13849w.f77022c[iM73492y], j11);
    }

    /* JADX INFO: renamed from: F */
    public static int m73484F(C18615i0 c18615i0) {
        c18615i0.m90112a0(8);
        int iM73489p = m73489p(c18615i0.m90132u());
        if (iM73489p != 0) {
            return iM73489p;
        }
        c18615i0.m90114b0(4);
        while (c18615i0.m90111a() > 0) {
            int iM73489p2 = m73489p(c18615i0.m90132u());
            if (iM73489p2 != 0) {
                return iM73489p2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: M */
    public static boolean m73485M(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473 || i10 == 1635284069;
    }

    /* JADX INFO: renamed from: N */
    public static boolean m73486N(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ C13846t m73487n(C13846t c13846t) {
        return c13846t;
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ InterfaceC15889p[] m73488o() {
        return new InterfaceC15889p[]{new C13840n(InterfaceC14753s.a.f80380a, 16)};
    }

    /* JADX INFO: renamed from: p */
    public static int m73489p(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: q */
    public static long[][] m73490q(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f76967b.f77021b];
            jArr2[i10] = aVarArr[i10].f76967b.f77025f[0];
        }
        long j10 = 0;
        int i11 = 0;
        while (i11 < aVarArr.length) {
            long j11 = Long.MAX_VALUE;
            int i12 = -1;
            for (int i13 = 0; i13 < aVarArr.length; i13++) {
                if (!zArr[i13]) {
                    long j12 = jArr2[i13];
                    if (j12 <= j11) {
                        i12 = i13;
                        j11 = j12;
                    }
                }
            }
            int i14 = iArr[i12];
            long[] jArr3 = jArr[i12];
            jArr3[i14] = j10;
            C13849w c13849w = aVarArr[i12].f76967b;
            j10 += (long) c13849w.f77023d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = c13849w.f77025f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: s */
    public static int m73491s(int i10) {
        int i11 = (i10 & 1) != 0 ? 32 : 0;
        return (i10 & 2) != 0 ? i11 | 128 : i11;
    }

    /* JADX INFO: renamed from: y */
    public static int m73492y(C13849w c13849w, long j10) {
        int iM73542a = c13849w.m73542a(j10);
        return iM73542a == -1 ? c13849w.m73543b(j10) : iM73542a;
    }

    /* JADX INFO: renamed from: B */
    public final void m73493B(C17593z c17593z) {
        C18944b c18944bM73468a = C13836j.m73468a(c17593z, "auxiliary.tracks.interleaved");
        if (c18944bM73468a == null || c18944bM73468a.f96208b[0] != 0) {
            return;
        }
        this.f76964y = this.f76962w + 16;
    }

    /* JADX INFO: renamed from: C */
    public final void m73494C(InterfaceC15891q interfaceC15891q) throws IOException {
        this.f76944e.m90107W(8);
        interfaceC15891q.mo81226k(this.f76944e.m90119f(), 0, 8);
        C13828b.m73364g(this.f76944e);
        interfaceC15891q.mo81224i(this.f76944e.m90120g());
        interfaceC15891q.mo81219d();
    }

    /* JADX INFO: renamed from: D */
    public final void m73495D(long j10) throws C17555d0 {
        while (!this.f76946g.isEmpty() && this.f76946g.peek().f96213b == j10) {
            AbstractC18946d.b bVarPop = this.f76946g.pop();
            if (bVarPop.f96212a == 1836019574) {
                m73497G(bVarPop);
                this.f76946g.clear();
                if (!this.f76961v) {
                    this.f76950k = 2;
                }
            } else if (!this.f76946g.isEmpty()) {
                this.f76946g.peek().m92053b(bVarPop);
            }
        }
        if (this.f76950k != 2) {
            m73506t();
        }
    }

    /* JADX INFO: renamed from: E */
    public final void m73496E() {
        if (this.f76938E != 2 || (this.f76941b & 2) == 0) {
            return;
        }
        InterfaceC15888o0 interfaceC15888o0Mo72503l = this.f76965z.mo72503l(0, 4);
        C1514a c1514a = this.f76939F;
        interfaceC15888o0Mo72503l.mo72592a(new C1072a.b().m5482r0(c1514a == null ? null : new C17593z(c1514a)).m5454P());
        this.f76965z.mo72500j();
        this.f76965z.mo72505u(new InterfaceC15878j0.b(-9223372036854775807L));
    }

    /* JADX INFO: renamed from: G */
    public final void m73497G(AbstractC18946d.b bVar) throws C17555d0 {
        List<Integer> list;
        C17593z c17593z;
        C17593z c17593z2;
        C17593z c17593z3;
        String str;
        ArrayList arrayList;
        AbstractC18946d.b bVarM92055d = bVar.m92055d(1835365473);
        List<Integer> arrayList2 = new ArrayList<>();
        if (bVarM92055d != null) {
            C17593z c17593zM73378u = C13828b.m73378u(bVarM92055d);
            if (this.f76963x) {
                C18598a.m90020i(c17593zM73378u);
                m73493B(c17593zM73378u);
                arrayList2 = m73507u(c17593zM73378u);
            } else if (m73503O(c17593zM73378u)) {
                this.f76961v = true;
                return;
            }
            c17593z = c17593zM73378u;
            list = arrayList2;
        } else {
            list = arrayList2;
            c17593z = null;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z10 = this.f76938E == 1;
        C15862b0 c15862b0 = new C15862b0();
        AbstractC18946d.c cVarM92056e = bVar.m92056e(1969517665);
        if (cVarM92056e != null) {
            C17593z c17593zM73352I = C13828b.m73352I(cVarM92056e);
            c15862b0.m81118c(c17593zM73352I);
            c17593z2 = c17593zM73352I;
        } else {
            c17593z2 = null;
        }
        C17593z c17593z4 = new C17593z(C13828b.m73380w(((AbstractC18946d.c) C18598a.m90016e(bVar.m92056e(1836476516))).f96216b));
        List<C13849w> listM73351H = C13828b.m73351H(bVar, c15862b0, -9223372036854775807L, null, (this.f76941b & 1) != 0, z10, new InterfaceC14884g() { // from class: g4.l
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return C13840n.m73487n((C13846t) obj);
            }
        });
        if (this.f76963x) {
            C18598a.m90019h(list.size() == listM73351H.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(listM73351H.size())));
        }
        String strM73482b = C13837k.m73482b(listM73351H);
        int i10 = 0;
        int i11 = 0;
        long jMax = -9223372036854775807L;
        int size = -1;
        while (i10 < listM73351H.size()) {
            C13849w c13849w = listM73351H.get(i10);
            if (c13849w.f77021b == 0) {
                c15862b0 = c15862b0;
                str = strM73482b;
                c17593z3 = c17593z;
                arrayList = arrayList3;
            } else {
                C13846t c13846t = c13849w.f77020a;
                ArrayList arrayList4 = arrayList3;
                int i12 = i11 + 1;
                String str2 = strM73482b;
                a aVar = new a(c13846t, c13849w, this.f76965z.mo72503l(i11, c13846t.f76986b));
                c17593z3 = c17593z;
                long j10 = c13846t.f76989e;
                if (j10 == -9223372036854775807L) {
                    j10 = c13849w.f77027h;
                }
                aVar.f76968c.m81266d(j10);
                jMax = Math.max(jMax, j10);
                boolean zEquals = "audio/true-hd".equals(c13846t.f76991g.f4704o);
                int i13 = c13849w.f77024e;
                int i14 = zEquals ? i13 * 16 : i13 + 30;
                C1072a.b bVarM5405b = c13846t.f76991g.m5405b();
                bVarM5405b.m5479o0(i14);
                if (c13846t.f76986b == 2) {
                    int i15 = c13846t.f76991g.f4695f;
                    if ((this.f76941b & 8) != 0) {
                        i15 |= size == -1 ? 1 : 2;
                    }
                    if (this.f76963x) {
                        i15 |= 32768;
                        bVarM5405b.m5456R(list.get(i10).intValue());
                    }
                    bVarM5405b.m5487w0(i15);
                }
                C13836j.m73479l(c13846t.f76986b, c15862b0, bVarM5405b);
                C13836j.m73480m(c13846t.f76986b, c17593z3, bVarM5405b, c13846t.f76991g.f4701l, this.f76948i.isEmpty() ? null : new C17593z(this.f76948i), c17593z2, c17593z4);
                str = str2;
                bVarM5405b.m5461W(str);
                aVar.f76968c.mo72592a(bVarM5405b.m5454P());
                if (c13846t.f76986b == 2 && size == -1) {
                    size = arrayList4.size();
                }
                arrayList = arrayList4;
                arrayList.add(aVar);
                i11 = i12;
            }
            i10++;
            c17593z = c17593z3;
            arrayList3 = arrayList;
            listM73351H = listM73351H;
            strM73482b = str;
            c15862b0 = c15862b0;
        }
        this.f76936C = size;
        this.f76937D = jMax;
        a[] aVarArr = (a[]) arrayList3.toArray(new a[0]);
        this.f76934A = aVarArr;
        this.f76935B = m73490q(aVarArr);
        this.f76965z.mo72500j();
        this.f76965z.mo72505u(this);
    }

    /* JADX INFO: renamed from: H */
    public final void m73498H(long j10) {
        if (this.f76951l == 1836086884) {
            int i10 = this.f76953n;
            this.f76939F = new C1514a(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f76952m - ((long) i10));
        }
    }

    /* JADX INFO: renamed from: I */
    public final boolean m73499I(InterfaceC15891q interfaceC15891q) throws IOException {
        AbstractC18946d.b bVarPeek;
        if (this.f76953n == 0) {
            if (!interfaceC15891q.mo81220e(this.f76945f.m90119f(), 0, 8, true)) {
                m73496E();
                return false;
            }
            this.f76953n = 8;
            this.f76945f.m90112a0(0);
            this.f76952m = this.f76945f.m90098N();
            this.f76951l = this.f76945f.m90132u();
        }
        long j10 = this.f76952m;
        if (j10 == 1) {
            interfaceC15891q.readFully(this.f76945f.m90119f(), 8, 8);
            this.f76953n += 8;
            this.f76952m = this.f76945f.m90103S();
        } else if (j10 == 0) {
            long length = interfaceC15891q.getLength();
            if (length == -1 && (bVarPeek = this.f76946g.peek()) != null) {
                length = bVarPeek.f96213b;
            }
            if (length != -1) {
                this.f76952m = (length - interfaceC15891q.getPosition()) + ((long) this.f76953n);
            }
        }
        if (this.f76952m < this.f76953n) {
            throw C17555d0.m85646c("Atom size less than header length (unsupported).");
        }
        if (m73485M(this.f76951l)) {
            long position = interfaceC15891q.getPosition();
            long j11 = this.f76952m;
            int i10 = this.f76953n;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.f76951l == 1835365473) {
                m73494C(interfaceC15891q);
            }
            this.f76946g.push(new AbstractC18946d.b(this.f76951l, j12));
            if (this.f76952m == this.f76953n) {
                m73495D(j12);
            } else {
                m73506t();
            }
        } else if (m73486N(this.f76951l)) {
            C18598a.m90018g(this.f76953n == 8);
            C18598a.m90018g(this.f76952m <= 2147483647L);
            C18615i0 c18615i0 = new C18615i0((int) this.f76952m);
            System.arraycopy(this.f76945f.m90119f(), 0, c18615i0.m90119f(), 0, 8);
            this.f76954o = c18615i0;
            this.f76950k = 1;
        } else {
            m73498H(interfaceC15891q.getPosition() - ((long) this.f76953n));
            this.f76954o = null;
            this.f76950k = 1;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX INFO: renamed from: J */
    public final boolean m73500J(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        boolean z10;
        long j10 = this.f76952m - ((long) this.f76953n);
        long position = interfaceC15891q.getPosition() + j10;
        C18615i0 c18615i0 = this.f76954o;
        if (c18615i0 == null) {
            if (!this.f76960u && this.f76951l == 1835295092) {
                this.f76938E = 1;
            }
            if (j10 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                interfaceC15891q.mo81224i((int) j10);
            } else {
                c15876i0.f84255a = interfaceC15891q.getPosition() + j10;
                z10 = true;
            }
            m73495D(position);
            if (this.f76961v) {
                this.f76963x = true;
                c15876i0.f84255a = this.f76962w;
                this.f76961v = false;
                z10 = true;
            }
            return (z10 || this.f76950k == 2) ? false : true;
        }
        interfaceC15891q.readFully(c18615i0.m90119f(), this.f76953n, (int) j10);
        if (this.f76951l == 1718909296) {
            this.f76960u = true;
            this.f76938E = m73484F(c18615i0);
        } else if (!this.f76946g.isEmpty()) {
            this.f76946g.peek().m92054c(new AbstractC18946d.c(this.f76951l, c18615i0));
        }
        z10 = false;
        m73495D(position);
        if (this.f76961v) {
            this.f76963x = true;
            c15876i0.f84255a = this.f76962w;
            this.f76961v = false;
            z10 = true;
        }
        if (z10) {
        }
    }

    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [boolean, int] */
    /* JADX INFO: renamed from: K */
    public final int m73501K(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        InterfaceC15888o0.a aVar;
        ?? r10;
        int iM92083o;
        long position = interfaceC15891q.getPosition();
        if (this.f76955p == -1) {
            int iM73511z = m73511z(position);
            this.f76955p = iM73511z;
            if (iM73511z == -1) {
                return -1;
            }
        }
        a aVar2 = this.f76934A[this.f76955p];
        InterfaceC15888o0 interfaceC15888o0 = aVar2.f76968c;
        int i10 = aVar2.f76970e;
        C13849w c13849w = aVar2.f76967b;
        long j10 = c13849w.f77022c[i10] + this.f76964y;
        int i11 = c13849w.f77023d[i10];
        C15890p0 c15890p0 = aVar2.f76969d;
        long j11 = (j10 - position) + ((long) this.f76956q);
        if (j11 < 0 || j11 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            c15876i0.f84255a = j10;
            return 1;
        }
        if (aVar2.f76966a.f76992h == 1) {
            j11 += 8;
            i11 -= 8;
        }
        interfaceC15891q.mo81224i((int) j11);
        if (!m73505r(aVar2.f76966a.f76991g)) {
            this.f76959t = true;
        }
        C13846t c13846t = aVar2.f76966a;
        if (c13846t.f76995k == 0) {
            aVar = null;
            if ("audio/ac4".equals(c13846t.f76991g.f4704o)) {
                if (this.f76957r == 0) {
                    C15863c.m81120b(i11, this.f76944e);
                    interfaceC15888o0.m81268f(this.f76944e, 7);
                    this.f76957r += 7;
                }
                i11 += 7;
            } else if (c15890p0 != null) {
                c15890p0.m81273d(interfaceC15891q);
            }
            while (true) {
                int i12 = this.f76957r;
                if (i12 >= i11) {
                    break;
                }
                int iM81267e = interfaceC15888o0.m81267e(interfaceC15891q, i11 - i12, false);
                this.f76956q += iM81267e;
                this.f76957r += iM81267e;
                this.f76958s -= iM81267e;
            }
        } else {
            byte[] bArrM90119f = this.f76943d.m90119f();
            bArrM90119f[0] = 0;
            bArrM90119f[1] = 0;
            bArrM90119f[2] = 0;
            int i13 = 4 - aVar2.f76966a.f76995k;
            i11 += i13;
            while (this.f76957r < i11) {
                int i14 = this.f76958s;
                if (i14 == 0) {
                    C13846t c13846t2 = aVar2.f76966a;
                    int i15 = c13846t2.f76995k;
                    if (this.f76959t || C18949g.m92083o(c13846t2.f76991g) + i15 > aVar2.f76967b.f77023d[i10] - this.f76956q) {
                        iM92083o = 0;
                    } else {
                        iM92083o = C18949g.m92083o(aVar2.f76966a.f76991g);
                        i15 = aVar2.f76966a.f76995k + iM92083o;
                    }
                    interfaceC15891q.readFully(bArrM90119f, i13, i15);
                    this.f76956q += i15;
                    this.f76943d.m90112a0(0);
                    int iM90132u = this.f76943d.m90132u();
                    if (iM90132u < 0) {
                        throw C17555d0.m85644a("Invalid NAL length", null);
                    }
                    this.f76958s = iM90132u - iM92083o;
                    this.f76942c.m90112a0(0);
                    interfaceC15888o0.m81268f(this.f76942c, 4);
                    this.f76957r += 4;
                    if (iM92083o > 0) {
                        interfaceC15888o0.m81268f(this.f76943d, iM92083o);
                        this.f76957r += iM92083o;
                        if (C18949g.m92079k(bArrM90119f, 4, iM92083o, aVar2.f76966a.f76991g)) {
                            this.f76959t = true;
                        }
                    }
                } else {
                    int iM81267e2 = interfaceC15888o0.m81267e(interfaceC15891q, i14, false);
                    this.f76956q += iM81267e2;
                    this.f76957r += iM81267e2;
                    this.f76958s -= iM81267e2;
                }
            }
            aVar = null;
        }
        int i16 = i11;
        C13849w c13849w2 = aVar2.f76967b;
        long j12 = c13849w2.f77025f[i10];
        int i17 = c13849w2.f77026g[i10];
        if (!this.f76959t) {
            i17 |= 67108864;
        }
        int i18 = i17;
        if (c15890p0 != null) {
            boolean z10 = false;
            c15890p0.m81272c(interfaceC15888o0, j12, i18, i16, 0, null);
            r10 = z10;
            if (i10 + 1 == aVar2.f76967b.f77021b) {
                c15890p0.m81270a(interfaceC15888o0, aVar);
                r10 = z10;
            }
        } else {
            r10 = 0;
            interfaceC15888o0.mo72593b(j12, i18, i16, 0, null);
        }
        aVar2.f76970e++;
        this.f76955p = -1;
        this.f76956q = r10;
        this.f76957r = r10;
        this.f76958s = r10;
        this.f76959t = r10;
        return r10;
    }

    /* JADX INFO: renamed from: L */
    public final int m73502L(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        int iM73522c = this.f76947h.m73522c(interfaceC15891q, c15876i0, this.f76948i);
        if (iM73522c == 1 && c15876i0.f84255a == 0) {
            m73506t();
        }
        return iM73522c;
    }

    /* JADX INFO: renamed from: O */
    public final boolean m73503O(C17593z c17593z) {
        C18944b c18944bM73468a;
        if (c17593z != null && (this.f76941b & 64) != 0 && (c18944bM73468a = C13836j.m73468a(c17593z, "auxiliary.tracks.offset")) != null) {
            long jM90103S = new C18615i0(c18944bM73468a.f96208b).m90103S();
            if (jM90103S > 0) {
                this.f76962w = jM90103S;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: P */
    public final void m73504P(a aVar, long j10) {
        C13849w c13849w = aVar.f76967b;
        int iM73542a = c13849w.m73542a(j10);
        if (iM73542a == -1) {
            iM73542a = c13849w.m73543b(j10);
        }
        aVar.f76970e = iM73542a;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: a */
    public void mo71439a(long j10, long j11) {
        this.f76946g.clear();
        this.f76953n = 0;
        this.f76955p = -1;
        this.f76956q = 0;
        this.f76957r = 0;
        this.f76958s = 0;
        this.f76959t = false;
        if (j10 == 0) {
            if (this.f76950k != 3) {
                m73506t();
                return;
            } else {
                this.f76947h.m73525g();
                this.f76948i.clear();
                return;
            }
        }
        for (a aVar : this.f76934A) {
            m73504P(aVar, j11);
            C15890p0 c15890p0 = aVar.f76969d;
            if (c15890p0 != null) {
                c15890p0.m81271b();
            }
        }
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: b */
    public InterfaceC15878j0.a mo72628b(long j10) {
        return m73509w(j10, -1);
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: d */
    public boolean mo72629d() {
        return true;
    }

    @Override // p472m3.InterfaceC15878j0
    /* JADX INFO: renamed from: f */
    public long mo72506f() {
        return this.f76937D;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: g */
    public void mo71441g(InterfaceC15893r interfaceC15893r) {
        if ((this.f76941b & 16) == 0) {
            interfaceC15893r = new C14754t(interfaceC15893r, this.f76940a);
        }
        this.f76965z = interfaceC15893r;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: i */
    public boolean mo71443i(InterfaceC15891q interfaceC15891q) throws IOException {
        InterfaceC15886n0 interfaceC15886n0M73531d = C13845s.m73531d(interfaceC15891q, (this.f76941b & 2) != 0);
        this.f76949j = interfaceC15886n0M73531d != null ? AbstractC15407z.m79720D(interfaceC15886n0M73531d) : AbstractC15407z.m79719C();
        return interfaceC15886n0M73531d == null;
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: l */
    public int mo71444l(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        while (true) {
            int i10 = this.f76950k;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return m73501K(interfaceC15891q, c15876i0);
                    }
                    if (i10 == 3) {
                        return m73502L(interfaceC15891q, c15876i0);
                    }
                    C11759a0.m64510a();
                    return 0;
                }
                if (m73500J(interfaceC15891q, c15876i0)) {
                    return 1;
                }
            } else if (!m73499I(interfaceC15891q)) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: r */
    public final boolean m73505r(C1072a c1072a) {
        if (Objects.equals(c1072a.f4704o, "video/avc")) {
            return (this.f76941b & 32) != 0;
        }
        return Objects.equals(c1072a.f4704o, "video/hevc") && (this.f76941b & 128) != 0;
    }

    @Override // p472m3.InterfaceC15889p
    public void release() {
    }

    /* JADX INFO: renamed from: t */
    public final void m73506t() {
        this.f76950k = 0;
        this.f76953n = 0;
    }

    /* JADX INFO: renamed from: u */
    public final List<Integer> m73507u(C17593z c17593z) {
        List<Integer> listM92051b = ((C18944b) C18598a.m90020i(C13836j.m73468a(c17593z, "auxiliary.tracks.map"))).m92051b();
        ArrayList arrayList = new ArrayList(listM92051b.size());
        for (int i10 = 0; i10 < listM92051b.size(); i10++) {
            int iIntValue = listM92051b.get(i10).intValue();
            int i11 = 1;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i11 = 3;
                    if (iIntValue != 2) {
                        i11 = iIntValue != 3 ? 0 : 4;
                    }
                } else {
                    i11 = 2;
                }
            }
            arrayList.add(Integer.valueOf(i11));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: v */
    public long[] m73508v(int i10) {
        a[] aVarArr = this.f76934A;
        return aVarArr.length <= i10 ? new long[0] : aVarArr[i10].f76967b.f77025f;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    public InterfaceC15878j0.a m73509w(long j10, int i10) {
        long j11;
        long j12;
        long jM73483A;
        long j13;
        int i11;
        a[] aVarArr;
        C13849w c13849w;
        int iM73543b;
        a[] aVarArr2 = this.f76934A;
        if (aVarArr2.length == 0) {
            return new InterfaceC15878j0.a(C15880k0.f84267c);
        }
        int i12 = i10 != -1 ? i10 : this.f76936C;
        if (i12 != -1) {
            C13849w c13849w2 = aVarArr2[i12].f76967b;
            int iM73492y = m73492y(c13849w2, j10);
            if (iM73492y == -1) {
                return new InterfaceC15878j0.a(C15880k0.f84267c);
            }
            j12 = c13849w2.f77025f[iM73492y];
            j11 = c13849w2.f77022c[iM73492y];
            if (j12 < j10 && iM73492y < c13849w2.f77021b - 1 && (iM73543b = c13849w2.m73543b(j10)) != -1 && iM73543b != iM73492y) {
                j13 = c13849w2.f77025f[iM73543b];
                jM73483A = c13849w2.f77022c[iM73543b];
            }
            if (i10 == -1) {
                i11 = 0;
                while (true) {
                    aVarArr = this.f76934A;
                    if (i11 < aVarArr.length) {
                        break;
                    }
                    if (i11 != this.f76936C) {
                        c13849w = aVarArr[i11].f76967b;
                        long jM73483A2 = m73483A(c13849w, j12, j11);
                        if (j13 != -9223372036854775807L) {
                            jM73483A = m73483A(c13849w, j13, jM73483A);
                        }
                        j11 = jM73483A2;
                    }
                    i11++;
                }
            }
            C15880k0 c15880k0 = new C15880k0(j12, j11);
            return j13 == -9223372036854775807L ? new InterfaceC15878j0.a(c15880k0) : new InterfaceC15878j0.a(c15880k0, new C15880k0(j13, jM73483A));
        }
        j11 = Long.MAX_VALUE;
        j12 = j10;
        jM73483A = -1;
        j13 = -9223372036854775807L;
        if (i10 == -1) {
            i11 = 0;
            while (true) {
                aVarArr = this.f76934A;
                if (i11 < aVarArr.length) {
                    break;
                    break;
                }
                if (i11 != this.f76936C) {
                    c13849w = aVarArr[i11].f76967b;
                    long jM73483A3 = m73483A(c13849w, j12, j11);
                    if (j13 != -9223372036854775807L) {
                        jM73483A = m73483A(c13849w, j13, jM73483A);
                    }
                    j11 = jM73483A3;
                }
                i11++;
            }
        }
        C15880k0 c15880k1 = new C15880k0(j12, j11);
        if (j13 == -9223372036854775807L) {
        }
    }

    @Override // p472m3.InterfaceC15889p
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public AbstractC15407z<InterfaceC15886n0> mo73443k() {
        return this.f76949j;
    }

    /* JADX INFO: renamed from: z */
    public final int m73511z(long j10) {
        int i10 = -1;
        int i11 = -1;
        int i12 = 0;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        while (true) {
            a[] aVarArr = this.f76934A;
            if (i12 >= aVarArr.length) {
                break;
            }
            a aVar = aVarArr[i12];
            int i13 = aVar.f76970e;
            C13849w c13849w = aVar.f76967b;
            if (i13 != c13849w.f77021b) {
                long j14 = c13849w.f77022c[i13];
                long j15 = ((long[][]) C18643w0.m90423h(this.f76935B))[i12][i13];
                long j16 = j14 - j10;
                boolean z12 = j16 < 0 || j16 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z12 && z11) || (z12 == z11 && j16 < j13)) {
                    z11 = z12;
                    j12 = j15;
                    i11 = i12;
                    j13 = j16;
                }
                if (j15 < j11) {
                    z10 = z12;
                    j11 = j15;
                    i10 = i12;
                }
            }
            i12++;
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + 10485760) ? i11 : i10;
    }

    @Deprecated
    public C13840n() {
        this(InterfaceC14753s.a.f80380a, 16);
    }
}
