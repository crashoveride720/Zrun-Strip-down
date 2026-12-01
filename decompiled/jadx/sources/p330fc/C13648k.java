package p330fc;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import p416jg.InterfaceC14884g;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p456ld.C15715x;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p679vb.C19288c;
import p754yb.C20600s;
import p754yb.C20603v;
import p754yb.C20605x;
import p754yb.C20607z;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20594m;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: fc.k */
/* JADX INFO: loaded from: classes3.dex */
public final class C13648k implements InterfaceC20589h, InterfaceC20604w {

    /* JADX INFO: renamed from: y */
    public static final InterfaceC20594m f76289y = new InterfaceC20594m() { // from class: fc.j
        @Override // p754yb.InterfaceC20594m
        /* JADX INFO: renamed from: b */
        public final InterfaceC20589h[] mo805b() {
            return C13648k.m72825k();
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f76290a;

    /* JADX INFO: renamed from: b */
    public final C15681b0 f76291b;

    /* JADX INFO: renamed from: c */
    public final C15681b0 f76292c;

    /* JADX INFO: renamed from: d */
    public final C15681b0 f76293d;

    /* JADX INFO: renamed from: e */
    public final C15681b0 f76294e;

    /* JADX INFO: renamed from: f */
    public final ArrayDeque<AbstractC13638a.a> f76295f;

    /* JADX INFO: renamed from: g */
    public final C13650m f76296g;

    /* JADX INFO: renamed from: h */
    public final List<Metadata.Entry> f76297h;

    /* JADX INFO: renamed from: i */
    public int f76298i;

    /* JADX INFO: renamed from: j */
    public int f76299j;

    /* JADX INFO: renamed from: k */
    public long f76300k;

    /* JADX INFO: renamed from: l */
    public int f76301l;

    /* JADX INFO: renamed from: m */
    public C15681b0 f76302m;

    /* JADX INFO: renamed from: n */
    public int f76303n;

    /* JADX INFO: renamed from: o */
    public int f76304o;

    /* JADX INFO: renamed from: p */
    public int f76305p;

    /* JADX INFO: renamed from: q */
    public int f76306q;

    /* JADX INFO: renamed from: r */
    public InterfaceC20591j f76307r;

    /* JADX INFO: renamed from: s */
    public a[] f76308s;

    /* JADX INFO: renamed from: t */
    public long[][] f76309t;

    /* JADX INFO: renamed from: u */
    public int f76310u;

    /* JADX INFO: renamed from: v */
    public long f76311v;

    /* JADX INFO: renamed from: w */
    public int f76312w;

    /* JADX INFO: renamed from: x */
    public MotionPhotoMetadata f76313x;

    /* JADX INFO: renamed from: fc.k$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C13652o f76314a;

        /* JADX INFO: renamed from: b */
        public final C13655r f76315b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC20606y f76316c;

        /* JADX INFO: renamed from: d */
        public final C20607z f76317d;

        /* JADX INFO: renamed from: e */
        public int f76318e;

        public a(C13652o c13652o, C13655r c13655r, InterfaceC20606y interfaceC20606y) {
            this.f76314a = c13652o;
            this.f76315b = c13655r;
            this.f76316c = interfaceC20606y;
            this.f76317d = "audio/true-hd".equals(c13652o.f76336f.f95614l) ? new C20607z() : null;
        }
    }

    public C13648k(int i10) {
        this.f76290a = i10;
        this.f76298i = (i10 & 4) != 0 ? 3 : 0;
        this.f76296g = new C13650m();
        this.f76297h = new ArrayList();
        this.f76294e = new C15681b0(16);
        this.f76295f = new ArrayDeque<>();
        this.f76291b = new C15681b0(C15715x.f83880a);
        this.f76292c = new C15681b0(4);
        this.f76293d = new C15681b0();
        this.f76303n = -1;
    }

    /* JADX INFO: renamed from: B */
    public static boolean m72822B(int i10) {
        return i10 == 1836019574 || i10 == 1953653099 || i10 == 1835297121 || i10 == 1835626086 || i10 == 1937007212 || i10 == 1701082227 || i10 == 1835365473;
    }

    /* JADX INFO: renamed from: C */
    public static boolean m72823C(int i10) {
        return i10 == 1835296868 || i10 == 1836476516 || i10 == 1751411826 || i10 == 1937011556 || i10 == 1937011827 || i10 == 1937011571 || i10 == 1668576371 || i10 == 1701606260 || i10 == 1937011555 || i10 == 1937011578 || i10 == 1937013298 || i10 == 1937007471 || i10 == 1668232756 || i10 == 1953196132 || i10 == 1718909296 || i10 == 1969517665 || i10 == 1801812339 || i10 == 1768715124;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ C13652o m72824j(C13652o c13652o) {
        return c13652o;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ InterfaceC20589h[] m72825k() {
        return new InterfaceC20589h[]{new C13648k()};
    }

    /* JADX INFO: renamed from: l */
    public static int m72826l(int i10) {
        if (i10 != 1751476579) {
            return i10 != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: m */
    public static long[][] m72827m(a[] aVarArr) {
        long[][] jArr = new long[aVarArr.length][];
        int[] iArr = new int[aVarArr.length];
        long[] jArr2 = new long[aVarArr.length];
        boolean[] zArr = new boolean[aVarArr.length];
        for (int i10 = 0; i10 < aVarArr.length; i10++) {
            jArr[i10] = new long[aVarArr[i10].f76315b.f76366b];
            jArr2[i10] = aVarArr[i10].f76315b.f76370f[0];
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
            C13655r c13655r = aVarArr[i12].f76315b;
            j10 += (long) c13655r.f76368d[i14];
            int i15 = i14 + 1;
            iArr[i12] = i15;
            if (i15 < jArr3.length) {
                jArr2[i12] = c13655r.f76370f[i15];
            } else {
                zArr[i12] = true;
                i11++;
            }
        }
        return jArr;
    }

    /* JADX INFO: renamed from: o */
    public static int m72828o(C13655r c13655r, long j10) {
        int iM72873a = c13655r.m72873a(j10);
        return iM72873a == -1 ? c13655r.m72874b(j10) : iM72873a;
    }

    /* JADX INFO: renamed from: q */
    public static long m72829q(C13655r c13655r, long j10, long j11) {
        int iM72828o = m72828o(c13655r, j10);
        return iM72828o == -1 ? j11 : Math.min(c13655r.f76367c[iM72828o], j11);
    }

    /* JADX INFO: renamed from: u */
    public static int m72830u(C15681b0 c15681b0) {
        c15681b0.m80434P(8);
        int iM72826l = m72826l(c15681b0.m80449n());
        if (iM72826l != 0) {
            return iM72826l;
        }
        c15681b0.m80435Q(4);
        while (c15681b0.m80436a() > 0) {
            int iM72826l2 = m72826l(c15681b0.m80449n());
            if (iM72826l2 != 0) {
                return iM72826l2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: A */
    public final int m72831A(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        int iM72856c = this.f76296g.m72856c(interfaceC20590i, c20603v, this.f76297h);
        if (iM72856c == 1 && c20603v.f101369a == 0) {
            m72833n();
        }
        return iM72856c;
    }

    /* JADX INFO: renamed from: D */
    public final void m72832D(a aVar, long j10) {
        C13655r c13655r = aVar.f76315b;
        int iM72873a = c13655r.m72873a(j10);
        if (iM72873a == -1) {
            iM72873a = c13655r.m72874b(j10);
        }
        aVar.f76318e = iM72873a;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        this.f76295f.clear();
        this.f76301l = 0;
        this.f76303n = -1;
        this.f76304o = 0;
        this.f76305p = 0;
        this.f76306q = 0;
        if (j10 == 0) {
            if (this.f76298i != 3) {
                m72833n();
                return;
            } else {
                this.f76296g.m72859g();
                this.f76297h.clear();
                return;
            }
        }
        a[] aVarArr = this.f76308s;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                m72832D(aVar, j11);
                C20607z c20607z = aVar.f76317d;
                if (c20607z != null) {
                    c20607z.m97153b();
                }
            }
        }
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: b */
    public InterfaceC20604w.a mo9217b(long j10) {
        long j11;
        long jM72829q;
        long j12;
        long j13;
        int iM72874b;
        if (((a[]) C15678a.m80393e(this.f76308s)).length == 0) {
            return new InterfaceC20604w.a(C20605x.f101374c);
        }
        int i10 = this.f76310u;
        if (i10 != -1) {
            C13655r c13655r = this.f76308s[i10].f76315b;
            int iM72828o = m72828o(c13655r, j10);
            if (iM72828o == -1) {
                return new InterfaceC20604w.a(C20605x.f101374c);
            }
            long j14 = c13655r.f76370f[iM72828o];
            j11 = c13655r.f76367c[iM72828o];
            if (j14 >= j10 || iM72828o >= c13655r.f76366b - 1 || (iM72874b = c13655r.m72874b(j10)) == -1 || iM72874b == iM72828o) {
                j13 = -1;
                j12 = -9223372036854775807L;
            } else {
                j12 = c13655r.f76370f[iM72874b];
                j13 = c13655r.f76367c[iM72874b];
            }
            jM72829q = j13;
            j10 = j14;
        } else {
            j11 = Long.MAX_VALUE;
            jM72829q = -1;
            j12 = -9223372036854775807L;
        }
        int i11 = 0;
        while (true) {
            a[] aVarArr = this.f76308s;
            if (i11 >= aVarArr.length) {
                break;
            }
            if (i11 != this.f76310u) {
                C13655r c13655r2 = aVarArr[i11].f76315b;
                long jM72829q2 = m72829q(c13655r2, j10, j11);
                if (j12 != -9223372036854775807L) {
                    jM72829q = m72829q(c13655r2, j12, jM72829q);
                }
                j11 = jM72829q2;
            }
            i11++;
        }
        C20605x c20605x = new C20605x(j10, j11);
        return j12 == -9223372036854775807L ? new InterfaceC20604w.a(c20605x) : new InterfaceC20604w.a(c20605x, new C20605x(j12, jM72829q));
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: d */
    public boolean mo9218d() {
        return true;
    }

    @Override // p754yb.InterfaceC20604w
    /* JADX INFO: renamed from: f */
    public long mo9219f() {
        return this.f76311v;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f76307r = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        while (true) {
            int i10 = this.f76298i;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        return m72842z(interfaceC20590i, c20603v);
                    }
                    if (i10 == 3) {
                        return m72831A(interfaceC20590i, c20603v);
                    }
                    C11759a0.m64510a();
                    return 0;
                }
                if (m72841y(interfaceC20590i, c20603v)) {
                    return 1;
                }
            } else if (!m72840x(interfaceC20590i)) {
                return -1;
            }
        }
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        return C13651n.m72863d(interfaceC20590i, (this.f76290a & 2) != 0);
    }

    /* JADX INFO: renamed from: n */
    public final void m72833n() {
        this.f76298i = 0;
        this.f76301l = 0;
    }

    /* JADX INFO: renamed from: p */
    public final int m72834p(long j10) {
        int i10 = -1;
        int i11 = -1;
        long j11 = Long.MAX_VALUE;
        boolean z10 = true;
        long j12 = Long.MAX_VALUE;
        boolean z11 = true;
        long j13 = Long.MAX_VALUE;
        for (int i12 = 0; i12 < ((a[]) C15703m0.m80634j(this.f76308s)).length; i12++) {
            a aVar = this.f76308s[i12];
            int i13 = aVar.f76318e;
            C13655r c13655r = aVar.f76315b;
            if (i13 != c13655r.f76366b) {
                long j14 = c13655r.f76367c[i13];
                long j15 = ((long[][]) C15703m0.m80634j(this.f76309t))[i12][i13];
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
        }
        return (j11 == Long.MAX_VALUE || !z10 || j12 < j11 + 10485760) ? i11 : i10;
    }

    /* JADX INFO: renamed from: r */
    public final void m72835r(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f76293d.m80430L(8);
        interfaceC20590i.mo97096k(this.f76293d.m80439d(), 0, 8);
        C13639b.m72730e(this.f76293d);
        interfaceC20590i.mo97094i(this.f76293d.m80440e());
        interfaceC20590i.mo97090d();
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
    }

    /* JADX INFO: renamed from: s */
    public final void m72836s(long j10) throws C18798j2 {
        while (!this.f76295f.isEmpty() && this.f76295f.peek().f76196b == j10) {
            AbstractC13638a.a aVarPop = this.f76295f.pop();
            if (aVarPop.f76195a == 1836019574) {
                m72838v(aVarPop);
                this.f76295f.clear();
                this.f76298i = 2;
            } else if (!this.f76295f.isEmpty()) {
                this.f76295f.peek().m72718d(aVarPop);
            }
        }
        if (this.f76298i != 2) {
            m72833n();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m72837t() {
        if (this.f76312w != 2 || (this.f76290a & 2) == 0) {
            return;
        }
        InterfaceC20591j interfaceC20591j = (InterfaceC20591j) C15678a.m80393e(this.f76307r);
        interfaceC20591j.mo9215l(0, 4).mo88149e(new C18822o1.b().m91467X(this.f76313x == null ? null : new Metadata(this.f76313x)).m91448E());
        interfaceC20591j.mo9214j();
        interfaceC20591j.mo9216u(new InterfaceC20604w.b(-9223372036854775807L));
    }

    /* JADX INFO: renamed from: v */
    public final void m72838v(AbstractC13638a.a aVar) throws C18798j2 {
        Metadata metadata;
        Metadata metadata2;
        C13655r c13655r;
        long j10;
        int i10;
        int size;
        int i11;
        ArrayList arrayList = new ArrayList();
        boolean z10 = this.f76312w == 1;
        C20600s c20600s = new C20600s();
        AbstractC13638a.b bVarM72721g = aVar.m72721g(1969517665);
        if (bVarM72721g != null) {
            Pair<Metadata, Metadata> pairM72723B = C13639b.m72723B(bVarM72721g);
            Metadata metadata3 = (Metadata) pairM72723B.first;
            Metadata metadata4 = (Metadata) pairM72723B.second;
            if (metadata3 != null) {
                c20600s.m97147c(metadata3);
            }
            metadata = metadata4;
            metadata2 = metadata3;
        } else {
            metadata = null;
            metadata2 = null;
        }
        AbstractC13638a.a aVarM72720f = aVar.m72720f(1835365473);
        Metadata metadataM72739n = aVarM72720f != null ? C13639b.m72739n(aVarM72720f) : null;
        List<C13655r> listM72722A = C13639b.m72722A(aVar, c20600s, -9223372036854775807L, null, (this.f76290a & 1) != 0, z10, new InterfaceC14884g() { // from class: fc.i
            @Override // p416jg.InterfaceC14884g
            public final Object apply(Object obj) {
                return C13648k.m72824j((C13652o) obj);
            }
        });
        InterfaceC20591j interfaceC20591j = (InterfaceC20591j) C15678a.m80393e(this.f76307r);
        long j11 = -9223372036854775807L;
        int i12 = -1;
        int i13 = 0;
        for (int size2 = listM72722A.size(); i13 < size2; size2 = size2) {
            C13655r c13655r2 = listM72722A.get(i13);
            if (c13655r2.f76366b == 0) {
                i11 = i12;
                metadata2 = metadata2;
            } else {
                C13652o c13652o = c13655r2.f76365a;
                long j12 = c13652o.f76335e;
                if (j12 != -9223372036854775807L) {
                    c13655r = c13655r2;
                    j10 = j12;
                } else {
                    c13655r = c13655r2;
                    j10 = c13655r.f76372h;
                }
                long jMax = Math.max(j11, j10);
                a aVar2 = new a(c13652o, c13655r, interfaceC20591j.mo9215l(i13, c13652o.f76332b));
                boolean zEquals = "audio/true-hd".equals(c13652o.f76336f.f95614l);
                int i14 = c13655r.f76369e;
                int i15 = zEquals ? i14 * 16 : i14 + 30;
                C18822o1.b bVarM91414b = c13652o.f76336f.m91414b();
                bVarM91414b.m91466W(i15);
                if (c13652o.f76332b == 2 && j10 > 0) {
                    int i16 = c13655r.f76366b;
                    if (i16 > 1) {
                        bVarM91414b.m91459P(i16 / (j10 / 1000000.0f));
                    }
                }
                C13645h.m72820k(c13652o.f76332b, c20600s, bVarM91414b);
                metadataM72739n = metadataM72739n;
                C13645h.m72821l(c13652o.f76332b, metadata2, metadataM72739n, bVarM91414b, metadata, this.f76297h.isEmpty() ? null : new Metadata(this.f76297h));
                aVar2.f76316c.mo88149e(bVarM91414b.m91448E());
                if (c13652o.f76332b == 2) {
                    i10 = i12;
                    if (i10 == -1) {
                        size = arrayList.size();
                    }
                    arrayList.add(aVar2);
                    i11 = size;
                    j11 = jMax;
                } else {
                    i10 = i12;
                }
                size = i10;
                arrayList.add(aVar2);
                i11 = size;
                j11 = jMax;
            }
            i13++;
            i12 = i11;
            metadata2 = metadata2;
            listM72722A = listM72722A;
        }
        this.f76310u = i12;
        this.f76311v = j11;
        a[] aVarArr = (a[]) arrayList.toArray(new a[0]);
        this.f76308s = aVarArr;
        this.f76309t = m72827m(aVarArr);
        interfaceC20591j.mo9214j();
        interfaceC20591j.mo9216u(this);
    }

    /* JADX INFO: renamed from: w */
    public final void m72839w(long j10) {
        if (this.f76299j == 1836086884) {
            int i10 = this.f76301l;
            this.f76313x = new MotionPhotoMetadata(0L, j10, -9223372036854775807L, j10 + ((long) i10), this.f76300k - ((long) i10));
        }
    }

    /* JADX INFO: renamed from: x */
    public final boolean m72840x(InterfaceC20590i interfaceC20590i) throws IOException {
        AbstractC13638a.a aVarPeek;
        if (this.f76301l == 0) {
            if (!interfaceC20590i.mo97091e(this.f76294e.m80439d(), 0, 8, true)) {
                m72837t();
                return false;
            }
            this.f76301l = 8;
            this.f76294e.m80434P(0);
            this.f76300k = this.f76294e.m80424F();
            this.f76299j = this.f76294e.m80449n();
        }
        long j10 = this.f76300k;
        if (j10 == 1) {
            interfaceC20590i.readFully(this.f76294e.m80439d(), 8, 8);
            this.f76301l += 8;
            this.f76300k = this.f76294e.m80427I();
        } else if (j10 == 0) {
            long length = interfaceC20590i.getLength();
            if (length == -1 && (aVarPeek = this.f76295f.peek()) != null) {
                length = aVarPeek.f76196b;
            }
            if (length != -1) {
                this.f76300k = (length - interfaceC20590i.getPosition()) + ((long) this.f76301l);
            }
        }
        if (this.f76300k < this.f76301l) {
            throw C18798j2.m91186c("Atom size less than header length (unsupported).");
        }
        if (m72822B(this.f76299j)) {
            long position = interfaceC20590i.getPosition();
            long j11 = this.f76300k;
            int i10 = this.f76301l;
            long j12 = (position + j11) - ((long) i10);
            if (j11 != i10 && this.f76299j == 1835365473) {
                m72835r(interfaceC20590i);
            }
            this.f76295f.push(new AbstractC13638a.a(this.f76299j, j12));
            if (this.f76300k == this.f76301l) {
                m72836s(j12);
            } else {
                m72833n();
            }
        } else if (m72823C(this.f76299j)) {
            C15678a.m80394f(this.f76301l == 8);
            C15678a.m80394f(this.f76300k <= 2147483647L);
            C15681b0 c15681b0 = new C15681b0((int) this.f76300k);
            System.arraycopy(this.f76294e.m80439d(), 0, c15681b0.m80439d(), 0, 8);
            this.f76302m = c15681b0;
            this.f76298i = 1;
        } else {
            m72839w(interfaceC20590i.getPosition() - ((long) this.f76301l));
            this.f76302m = null;
            this.f76298i = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m72841y(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        boolean z10;
        long j10 = this.f76300k - ((long) this.f76301l);
        long position = interfaceC20590i.getPosition() + j10;
        C15681b0 c15681b0 = this.f76302m;
        if (c15681b0 == null) {
            if (j10 < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                interfaceC20590i.mo97094i((int) j10);
            } else {
                c20603v.f101369a = interfaceC20590i.getPosition() + j10;
                z10 = true;
            }
            m72836s(position);
            return (z10 || this.f76298i == 2) ? false : true;
        }
        interfaceC20590i.readFully(c15681b0.m80439d(), this.f76301l, (int) j10);
        if (this.f76299j == 1718909296) {
            this.f76312w = m72830u(c15681b0);
        } else if (!this.f76295f.isEmpty()) {
            this.f76295f.peek().m72719e(new AbstractC13638a.b(this.f76299j, c15681b0));
        }
        z10 = false;
        m72836s(position);
        if (z10) {
        }
    }

    /* JADX INFO: renamed from: z */
    public final int m72842z(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        int i10;
        long position = interfaceC20590i.getPosition();
        if (this.f76303n == -1) {
            int iM72834p = m72834p(position);
            this.f76303n = iM72834p;
            if (iM72834p == -1) {
                return -1;
            }
        }
        a aVar = ((a[]) C15703m0.m80634j(this.f76308s))[this.f76303n];
        InterfaceC20606y interfaceC20606y = aVar.f76316c;
        int i11 = aVar.f76318e;
        C13655r c13655r = aVar.f76315b;
        long j10 = c13655r.f76367c[i11];
        int i12 = c13655r.f76368d[i11];
        C20607z c20607z = aVar.f76317d;
        long j11 = (j10 - position) + ((long) this.f76304o);
        if (j11 < 0 || j11 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            c20603v.f101369a = j10;
            return 1;
        }
        if (aVar.f76314a.f76337g == 1) {
            j11 += 8;
            i12 -= 8;
        }
        interfaceC20590i.mo97094i((int) j11);
        C13652o c13652o = aVar.f76314a;
        if (c13652o.f76340j == 0) {
            if ("audio/ac4".equals(c13652o.f76336f.f95614l)) {
                if (this.f76305p == 0) {
                    C19288c.m93174a(i12, this.f76293d);
                    interfaceC20606y.m97150a(this.f76293d, 7);
                    this.f76305p += 7;
                }
                i12 += 7;
            } else if (c20607z != null) {
                c20607z.m97155d(interfaceC20590i);
            }
            while (true) {
                int i13 = this.f76305p;
                if (i13 >= i12) {
                    break;
                }
                int iM97151f = interfaceC20606y.m97151f(interfaceC20590i, i12 - i13, false);
                this.f76304o += iM97151f;
                this.f76305p += iM97151f;
                this.f76306q -= iM97151f;
            }
        } else {
            byte[] bArrM80439d = this.f76292c.m80439d();
            bArrM80439d[0] = 0;
            bArrM80439d[1] = 0;
            bArrM80439d[2] = 0;
            int i14 = aVar.f76314a.f76340j;
            int i15 = 4 - i14;
            while (this.f76305p < i12) {
                int i16 = this.f76306q;
                if (i16 == 0) {
                    interfaceC20590i.readFully(bArrM80439d, i15, i14);
                    this.f76304o += i14;
                    this.f76292c.m80434P(0);
                    int iM80449n = this.f76292c.m80449n();
                    if (iM80449n < 0) {
                        throw C18798j2.m91184a("Invalid NAL length", null);
                    }
                    this.f76306q = iM80449n;
                    this.f76291b.m80434P(0);
                    interfaceC20606y.m97150a(this.f76291b, 4);
                    this.f76305p += 4;
                    i12 += i15;
                } else {
                    int iM97151f2 = interfaceC20606y.m97151f(interfaceC20590i, i16, false);
                    this.f76304o += iM97151f2;
                    this.f76305p += iM97151f2;
                    this.f76306q -= iM97151f2;
                }
            }
        }
        int i17 = i12;
        C13655r c13655r2 = aVar.f76315b;
        long j12 = c13655r2.f76370f[i11];
        int i18 = c13655r2.f76371g[i11];
        if (c20607z != null) {
            i10 = 0;
            c20607z.m97154c(interfaceC20606y, j12, i18, i17, 0, null);
            if (i11 + 1 == aVar.f76315b.f76366b) {
                c20607z.m97152a(interfaceC20606y, null);
            }
        } else {
            i10 = 0;
            interfaceC20606y.mo88146b(j12, i18, i17, 0, null);
        }
        aVar.f76318e++;
        this.f76303n = -1;
        this.f76304o = i10;
        this.f76305p = i10;
        this.f76306q = i10;
        return i10;
    }

    public C13648k() {
        this(0);
    }
}
