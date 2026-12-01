package p603rc;

import android.net.Uri;
import android.os.Handler;
import com.google.android.exoplayer2.drm.InterfaceC8539e;
import com.google.android.exoplayer2.drm.InterfaceC8540f;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import id.InterfaceC14603q;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p438kd.C15301e0;
import p438kd.C15311j0;
import p438kd.C15320q;
import p438kd.C15321r;
import p438kd.InterfaceC15294b;
import p438kd.InterfaceC15299d0;
import p438kd.InterfaceC15314l;
import p438kd.InterfaceC15317n;
import p456ld.C15678a;
import p456ld.C15681b0;
import p456ld.C15690g;
import p456ld.C15703m0;
import p456ld.C15714w;
import p640tb.C18769d3;
import p640tb.C18798j2;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p701wb.C19692g;
import p754yb.C20603v;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20604w;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: rc.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18053c0 implements InterfaceC18078p, InterfaceC20591j, C15301e0.b<a>, C15301e0.f, C18063h0.d {

    /* JADX INFO: renamed from: M */
    public static final Map<String, String> f92738M = m88038K();

    /* JADX INFO: renamed from: N */
    public static final C18822o1 f92739N = new C18822o1.b().m91462S("icy").m91474e0("application/x-icy").m91448E();

    /* JADX INFO: renamed from: A */
    public boolean f92740A;

    /* JADX INFO: renamed from: C */
    public boolean f92742C;

    /* JADX INFO: renamed from: D */
    public boolean f92743D;

    /* JADX INFO: renamed from: E */
    public int f92744E;

    /* JADX INFO: renamed from: G */
    public long f92746G;

    /* JADX INFO: renamed from: I */
    public boolean f92748I;

    /* JADX INFO: renamed from: J */
    public int f92749J;

    /* JADX INFO: renamed from: K */
    public boolean f92750K;

    /* JADX INFO: renamed from: L */
    public boolean f92751L;

    /* JADX INFO: renamed from: a */
    public final Uri f92752a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15317n f92753b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8540f f92754c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC15299d0 f92755d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC18089x.a f92756e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC8539e.a f92757f;

    /* JADX INFO: renamed from: g */
    public final b f92758g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC15294b f92759h;

    /* JADX INFO: renamed from: i */
    public final String f92760i;

    /* JADX INFO: renamed from: j */
    public final long f92761j;

    /* JADX INFO: renamed from: l */
    public final InterfaceC18090y f92763l;

    /* JADX INFO: renamed from: q */
    public InterfaceC18078p.a f92768q;

    /* JADX INFO: renamed from: r */
    public IcyHeaders f92769r;

    /* JADX INFO: renamed from: u */
    public boolean f92772u;

    /* JADX INFO: renamed from: v */
    public boolean f92773v;

    /* JADX INFO: renamed from: w */
    public boolean f92774w;

    /* JADX INFO: renamed from: x */
    public e f92775x;

    /* JADX INFO: renamed from: y */
    public InterfaceC20604w f92776y;

    /* JADX INFO: renamed from: k */
    public final C15301e0 f92762k = new C15301e0("ProgressiveMediaPeriod");

    /* JADX INFO: renamed from: m */
    public final C15690g f92764m = new C15690g();

    /* JADX INFO: renamed from: n */
    public final Runnable f92765n = new Runnable() { // from class: rc.z
        @Override // java.lang.Runnable
        public final void run() {
            this.f92999a.m88052Q();
        }
    };

    /* JADX INFO: renamed from: o */
    public final Runnable f92766o = new Runnable() { // from class: rc.a0
        @Override // java.lang.Runnable
        public final void run() {
            C18053c0.m88040w(this.f92723a);
        }
    };

    /* JADX INFO: renamed from: p */
    public final Handler f92767p = C15703m0.m80656u();

    /* JADX INFO: renamed from: t */
    public d[] f92771t = new d[0];

    /* JADX INFO: renamed from: s */
    public C18063h0[] f92770s = new C18063h0[0];

    /* JADX INFO: renamed from: H */
    public long f92747H = -9223372036854775807L;

    /* JADX INFO: renamed from: F */
    public long f92745F = -1;

    /* JADX INFO: renamed from: z */
    public long f92777z = -9223372036854775807L;

    /* JADX INFO: renamed from: B */
    public int f92741B = 1;

    /* JADX INFO: renamed from: rc.c0$a */
    public final class a implements C15301e0.e, C18068k.a {

        /* JADX INFO: renamed from: b */
        public final Uri f92779b;

        /* JADX INFO: renamed from: c */
        public final C15311j0 f92780c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC18090y f92781d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC20591j f92782e;

        /* JADX INFO: renamed from: f */
        public final C15690g f92783f;

        /* JADX INFO: renamed from: h */
        public volatile boolean f92785h;

        /* JADX INFO: renamed from: j */
        public long f92787j;

        /* JADX INFO: renamed from: m */
        public InterfaceC20606y f92790m;

        /* JADX INFO: renamed from: n */
        public boolean f92791n;

        /* JADX INFO: renamed from: g */
        public final C20603v f92784g = new C20603v();

        /* JADX INFO: renamed from: i */
        public boolean f92786i = true;

        /* JADX INFO: renamed from: l */
        public long f92789l = -1;

        /* JADX INFO: renamed from: a */
        public final long f92778a = C18070l.m88185a();

        /* JADX INFO: renamed from: k */
        public C15321r f92788k = m88076j(0);

        public a(Uri uri, InterfaceC15317n interfaceC15317n, InterfaceC18090y interfaceC18090y, InterfaceC20591j interfaceC20591j, C15690g c15690g) {
            this.f92779b = uri;
            this.f92780c = new C15311j0(interfaceC15317n);
            this.f92781d = interfaceC18090y;
            this.f92782e = interfaceC20591j;
            this.f92783f = c15690g;
        }

        @Override // p438kd.C15301e0.e
        /* JADX INFO: renamed from: a */
        public void mo79193a() throws IOException {
            int iMo88005e = 0;
            while (iMo88005e == 0 && !this.f92785h) {
                try {
                    long j10 = this.f92784g.f101369a;
                    C15321r c15321rM88076j = m88076j(j10);
                    this.f92788k = c15321rM88076j;
                    long jMo79138l = this.f92780c.mo79138l(c15321rM88076j);
                    this.f92789l = jMo79138l;
                    if (jMo79138l != -1) {
                        this.f92789l = jMo79138l + j10;
                    }
                    C18053c0.this.f92769r = IcyHeaders.parse(this.f92780c.mo79212c());
                    InterfaceC15314l c18068k = this.f92780c;
                    if (C18053c0.this.f92769r != null && C18053c0.this.f92769r.metadataInterval != -1) {
                        c18068k = new C18068k(this.f92780c, C18053c0.this.f92769r.metadataInterval, this);
                        InterfaceC20606y interfaceC20606yM88049N = C18053c0.this.m88049N();
                        this.f92790m = interfaceC20606yM88049N;
                        interfaceC20606yM88049N.mo88149e(C18053c0.f92739N);
                    }
                    this.f92781d.mo88004d(c18068k, this.f92779b, this.f92780c.mo79212c(), j10, this.f92789l, this.f92782e);
                    if (C18053c0.this.f92769r != null) {
                        this.f92781d.mo88002b();
                    }
                    if (this.f92786i) {
                        this.f92781d.mo88001a(j10, this.f92787j);
                        this.f92786i = false;
                    }
                    while (iMo88005e == 0 && !this.f92785h) {
                        try {
                            this.f92783f.m80503a();
                            iMo88005e = this.f92781d.mo88005e(this.f92784g);
                            long jMo88003c = this.f92781d.mo88003c();
                            if (jMo88003c > C18053c0.this.f92761j + j10) {
                                this.f92783f.m80505c();
                                C18053c0.this.f92767p.post(C18053c0.this.f92766o);
                                j10 = jMo88003c;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iMo88005e == 1) {
                        iMo88005e = 0;
                    } else if (this.f92781d.mo88003c() != -1) {
                        this.f92784g.f101369a = this.f92781d.mo88003c();
                    }
                    C15320q.m79223a(this.f92780c);
                } catch (Throwable th2) {
                    if (iMo88005e != 1 && this.f92781d.mo88003c() != -1) {
                        this.f92784g.f101369a = this.f92781d.mo88003c();
                    }
                    C15320q.m79223a(this.f92780c);
                    throw th2;
                }
            }
        }

        @Override // p438kd.C15301e0.e
        /* JADX INFO: renamed from: b */
        public void mo79194b() {
            this.f92785h = true;
        }

        @Override // p603rc.C18068k.a
        /* JADX INFO: renamed from: c */
        public void mo88075c(C15681b0 c15681b0) {
            long jMax = !this.f92791n ? this.f92787j : Math.max(C18053c0.this.m88048M(), this.f92787j);
            int iM80436a = c15681b0.m80436a();
            InterfaceC20606y interfaceC20606y = (InterfaceC20606y) C15678a.m80393e(this.f92790m);
            interfaceC20606y.m97150a(c15681b0, iM80436a);
            interfaceC20606y.mo88146b(jMax, 1, iM80436a, 0, null);
            this.f92791n = true;
        }

        /* JADX INFO: renamed from: j */
        public final C15321r m88076j(long j10) {
            return new C15321r.b().m79235h(this.f92779b).m79234g(j10).m79233f(C18053c0.this.f92760i).m79229b(6).m79232e(C18053c0.f92738M).m79228a();
        }

        /* JADX INFO: renamed from: k */
        public final void m88077k(long j10, long j11) {
            this.f92784g.f101369a = j10;
            this.f92787j = j11;
            this.f92786i = true;
            this.f92791n = false;
        }
    }

    /* JADX INFO: renamed from: rc.c0$b */
    public interface b {
        /* JADX INFO: renamed from: i */
        void mo88078i(long j10, boolean z10, boolean z11);
    }

    /* JADX INFO: renamed from: rc.c0$c */
    public final class c implements InterfaceC18065i0 {

        /* JADX INFO: renamed from: a */
        public final int f92793a;

        public c(int i10) {
            this.f92793a = i10;
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: a */
        public int mo88026a(C18827p1 c18827p1, C19692g c19692g, int i10) {
            return C18053c0.this.m88061Z(this.f92793a, c18827p1, c19692g, i10);
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: c */
        public boolean mo88028c() {
            return C18053c0.this.m88051P(this.f92793a);
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: d */
        public void mo88029d() throws IOException {
            C18053c0.this.m88056U(this.f92793a);
        }

        @Override // p603rc.InterfaceC18065i0
        /* JADX INFO: renamed from: e */
        public int mo88030e(long j10) {
            return C18053c0.this.m88065d0(this.f92793a, j10);
        }
    }

    /* JADX INFO: renamed from: rc.c0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final int f92795a;

        /* JADX INFO: renamed from: b */
        public final boolean f92796b;

        public d(int i10, boolean z10) {
            this.f92795a = i10;
            this.f92796b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && d.class == obj.getClass()) {
                d dVar = (d) obj;
                if (this.f92795a == dVar.f92795a && this.f92796b == dVar.f92796b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f92795a * 31) + (this.f92796b ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: rc.c0$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final C18081q0 f92797a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f92798b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f92799c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f92800d;

        public e(C18081q0 c18081q0, boolean[] zArr) {
            this.f92797a = c18081q0;
            this.f92798b = zArr;
            int i10 = c18081q0.f92968a;
            this.f92799c = new boolean[i10];
            this.f92800d = new boolean[i10];
        }
    }

    public C18053c0(Uri uri, InterfaceC15317n interfaceC15317n, InterfaceC18090y interfaceC18090y, InterfaceC8540f interfaceC8540f, InterfaceC8539e.a aVar, InterfaceC15299d0 interfaceC15299d0, InterfaceC18089x.a aVar2, b bVar, InterfaceC15294b interfaceC15294b, String str, int i10) {
        this.f92752a = uri;
        this.f92753b = interfaceC15317n;
        this.f92754c = interfaceC8540f;
        this.f92757f = aVar;
        this.f92755d = interfaceC15299d0;
        this.f92756e = aVar2;
        this.f92758g = bVar;
        this.f92759h = interfaceC15294b;
        this.f92760i = str;
        this.f92761j = i10;
        this.f92763l = interfaceC18090y;
    }

    /* JADX INFO: renamed from: K */
    public static Map<String, String> m88038K() {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ void m88040w(C18053c0 c18053c0) {
        if (c18053c0.f92751L) {
            return;
        }
        ((InterfaceC18078p.a) C15678a.m80393e(c18053c0.f92768q)).mo88012f(c18053c0);
    }

    /* JADX INFO: renamed from: H */
    public final void m88044H() {
        C15678a.m80394f(this.f92773v);
        C15678a.m80393e(this.f92775x);
        C15678a.m80393e(this.f92776y);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m88045I(a aVar, int i10) {
        InterfaceC20604w interfaceC20604w;
        if (this.f92745F != -1 || ((interfaceC20604w = this.f92776y) != null && interfaceC20604w.mo9219f() != -9223372036854775807L)) {
            this.f92749J = i10;
            return true;
        }
        if (this.f92773v && !m88067f0()) {
            this.f92748I = true;
            return false;
        }
        this.f92743D = this.f92773v;
        this.f92746G = 0L;
        this.f92749J = 0;
        for (C18063h0 c18063h0 : this.f92770s) {
            c18063h0.m88138M();
        }
        aVar.m88077k(0L, 0L);
        return true;
    }

    /* JADX INFO: renamed from: J */
    public final void m88046J(a aVar) {
        if (this.f92745F == -1) {
            this.f92745F = aVar.f92789l;
        }
    }

    /* JADX INFO: renamed from: L */
    public final int m88047L() {
        int iM88126A = 0;
        for (C18063h0 c18063h0 : this.f92770s) {
            iM88126A += c18063h0.m88126A();
        }
        return iM88126A;
    }

    /* JADX INFO: renamed from: M */
    public final long m88048M() {
        long jMax = Long.MIN_VALUE;
        for (C18063h0 c18063h0 : this.f92770s) {
            jMax = Math.max(jMax, c18063h0.m88161t());
        }
        return jMax;
    }

    /* JADX INFO: renamed from: N */
    public InterfaceC20606y m88049N() {
        return m88060Y(new d(0, true));
    }

    /* JADX INFO: renamed from: O */
    public final boolean m88050O() {
        return this.f92747H != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: P */
    public boolean m88051P(int i10) {
        return !m88067f0() && this.f92770s[i10].m88129D(this.f92750K);
    }

    /* JADX INFO: renamed from: Q */
    public final void m88052Q() {
        if (this.f92751L || this.f92773v || !this.f92772u || this.f92776y == null) {
            return;
        }
        for (C18063h0 c18063h0 : this.f92770s) {
            if (c18063h0.m88167z() == null) {
                return;
            }
        }
        this.f92764m.m80505c();
        int length = this.f92770s.length;
        C18077o0[] c18077o0Arr = new C18077o0[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            C18822o1 c18822o1M91448E = (C18822o1) C15678a.m80393e(this.f92770s[i10].m88167z());
            String str = c18822o1M91448E.f95614l;
            boolean zM80739l = C15714w.m80739l(str);
            boolean z10 = zM80739l || C15714w.m80742o(str);
            zArr[i10] = z10;
            this.f92774w = z10 | this.f92774w;
            IcyHeaders icyHeaders = this.f92769r;
            if (icyHeaders != null) {
                if (zM80739l || this.f92771t[i10].f92796b) {
                    Metadata metadata = c18822o1M91448E.f95612j;
                    c18822o1M91448E = c18822o1M91448E.m91414b().m91467X(metadata == null ? new Metadata(icyHeaders) : metadata.copyWithAppendedEntries(icyHeaders)).m91448E();
                }
                if (zM80739l && c18822o1M91448E.f95608f == -1 && c18822o1M91448E.f95609g == -1 && icyHeaders.bitrate != -1) {
                    c18822o1M91448E = c18822o1M91448E.m91414b().m91450G(icyHeaders.bitrate).m91448E();
                }
            }
            c18077o0Arr[i10] = new C18077o0(Integer.toString(i10), c18822o1M91448E.m91415c(this.f92754c.mo45138e(c18822o1M91448E)));
        }
        this.f92775x = new e(new C18081q0(c18077o0Arr), zArr);
        this.f92773v = true;
        ((InterfaceC18078p.a) C15678a.m80393e(this.f92768q)).mo88014h(this);
    }

    /* JADX INFO: renamed from: R */
    public final void m88053R(int i10) {
        m88044H();
        e eVar = this.f92775x;
        boolean[] zArr = eVar.f92800d;
        if (zArr[i10]) {
            return;
        }
        C18822o1 c18822o1M88217b = eVar.f92797a.m88225b(i10).m88217b(0);
        this.f92756e.m88237h(C15714w.m80736i(c18822o1M88217b.f95614l), c18822o1M88217b, 0, null, this.f92746G);
        zArr[i10] = true;
    }

    /* JADX INFO: renamed from: S */
    public final void m88054S(int i10) {
        m88044H();
        boolean[] zArr = this.f92775x.f92798b;
        if (this.f92748I && zArr[i10]) {
            if (this.f92770s[i10].m88129D(false)) {
                return;
            }
            this.f92747H = 0L;
            this.f92748I = false;
            this.f92743D = true;
            this.f92746G = 0L;
            this.f92749J = 0;
            for (C18063h0 c18063h0 : this.f92770s) {
                c18063h0.m88138M();
            }
            ((InterfaceC18078p.a) C15678a.m80393e(this.f92768q)).mo88012f(this);
        }
    }

    /* JADX INFO: renamed from: T */
    public void m88055T() throws IOException {
        this.f92762k.m79178j(this.f92755d.mo79154a(this.f92741B));
    }

    /* JADX INFO: renamed from: U */
    public void m88056U(int i10) throws IOException {
        this.f92770s[i10].m88131F();
        m88055T();
    }

    @Override // p438kd.C15301e0.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void mo79182n(a aVar, long j10, long j11, boolean z10) {
        C15311j0 c15311j0 = aVar.f92780c;
        C18070l c18070l = new C18070l(aVar.f92778a, aVar.f92788k, c15311j0.m79214o(), c15311j0.m79215p(), j10, j11, c15311j0.m79213n());
        this.f92755d.m79155b(aVar.f92778a);
        this.f92756e.m88239j(c18070l, 1, -1, null, 0, null, aVar.f92787j, this.f92777z);
        if (z10) {
            return;
        }
        m88046J(aVar);
        for (C18063h0 c18063h0 : this.f92770s) {
            c18063h0.m88138M();
        }
        if (this.f92744E > 0) {
            ((InterfaceC18078p.a) C15678a.m80393e(this.f92768q)).mo88012f(this);
        }
    }

    @Override // p438kd.C15301e0.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void mo79183r(a aVar, long j10, long j11) {
        InterfaceC20604w interfaceC20604w;
        if (this.f92777z == -9223372036854775807L && (interfaceC20604w = this.f92776y) != null) {
            boolean zMo9218d = interfaceC20604w.mo9218d();
            long jM88048M = m88048M();
            long j12 = jM88048M == Long.MIN_VALUE ? 0L : jM88048M + 10000;
            this.f92777z = j12;
            this.f92758g.mo88078i(j12, zMo9218d, this.f92740A);
        }
        C15311j0 c15311j0 = aVar.f92780c;
        C18070l c18070l = new C18070l(aVar.f92778a, aVar.f92788k, c15311j0.m79214o(), c15311j0.m79215p(), j10, j11, c15311j0.m79213n());
        this.f92755d.m79155b(aVar.f92778a);
        this.f92756e.m88241l(c18070l, 1, -1, null, 0, null, aVar.f92787j, this.f92777z);
        m88046J(aVar);
        this.f92750K = true;
        ((InterfaceC18078p.a) C15678a.m80393e(this.f92768q)).mo88012f(this);
    }

    @Override // p438kd.C15301e0.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public C15301e0.c mo79181f(a aVar, long j10, long j11, IOException iOException, int i10) {
        a aVar2;
        C15301e0.c cVarM79173g;
        m88046J(aVar);
        C15311j0 c15311j0 = aVar.f92780c;
        C18070l c18070l = new C18070l(aVar.f92778a, aVar.f92788k, c15311j0.m79214o(), c15311j0.m79215p(), j10, j11, c15311j0.m79213n());
        long jMo79156c = this.f92755d.mo79156c(new InterfaceC15299d0.a(c18070l, new C18076o(1, -1, null, 0, null, C15703m0.m80602N0(aVar.f92787j), C15703m0.m80602N0(this.f92777z)), iOException, i10));
        if (jMo79156c == -9223372036854775807L) {
            cVarM79173g = C15301e0.f82725g;
            aVar2 = aVar;
        } else {
            int iM88047L = m88047L();
            aVar2 = aVar;
            cVarM79173g = m88045I(aVar2, iM88047L) ? C15301e0.m79173g(iM88047L > this.f92749J, jMo79156c) : C15301e0.f82724f;
        }
        boolean zM79186c = cVarM79173g.m79186c();
        this.f92756e.m88243n(c18070l, 1, -1, null, 0, null, aVar2.f92787j, this.f92777z, iOException, !zM79186c);
        if (!zM79186c) {
            this.f92755d.m79155b(aVar2.f92778a);
        }
        return cVarM79173g;
    }

    /* JADX INFO: renamed from: Y */
    public final InterfaceC20606y m88060Y(d dVar) {
        int length = this.f92770s.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (dVar.equals(this.f92771t[i10])) {
                return this.f92770s[i10];
            }
        }
        C18063h0 c18063h0M88125k = C18063h0.m88125k(this.f92759h, this.f92754c, this.f92757f);
        c18063h0M88125k.m88144S(this);
        int i11 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.f92771t, i11);
        dVarArr[length] = dVar;
        this.f92771t = (d[]) C15703m0.m80636k(dVarArr);
        C18063h0[] c18063h0Arr = (C18063h0[]) Arrays.copyOf(this.f92770s, i11);
        c18063h0Arr[length] = c18063h0M88125k;
        this.f92770s = (C18063h0[]) C15703m0.m80636k(c18063h0Arr);
        return c18063h0M88125k;
    }

    /* JADX INFO: renamed from: Z */
    public int m88061Z(int i10, C18827p1 c18827p1, C19692g c19692g, int i11) {
        if (m88067f0()) {
            return -3;
        }
        m88053R(i10);
        int iM88135J = this.f92770s[i10].m88135J(c18827p1, c19692g, i11, this.f92750K);
        if (iM88135J == -3) {
            m88054S(i10);
        }
        return iM88135J;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: a */
    public long mo88007a() {
        if (this.f92744E == 0) {
            return Long.MIN_VALUE;
        }
        return mo88009c();
    }

    /* JADX INFO: renamed from: a0 */
    public void m88062a0() {
        if (this.f92773v) {
            for (C18063h0 c18063h0 : this.f92770s) {
                c18063h0.m88134I();
            }
        }
        this.f92762k.m79179k(this);
        this.f92767p.removeCallbacksAndMessages(null);
        this.f92768q = null;
        this.f92751L = true;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: b */
    public boolean mo88008b() {
        return this.f92762k.m79177i() && this.f92764m.m80506d();
    }

    /* JADX INFO: renamed from: b0 */
    public final boolean m88063b0(boolean[] zArr, long j10) {
        int length = this.f92770s.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (!this.f92770s[i10].m88141P(j10, false) && (zArr[i10] || !this.f92774w)) {
                return false;
            }
        }
        return true;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: c */
    public long mo88009c() {
        long jM88048M;
        m88044H();
        boolean[] zArr = this.f92775x.f92798b;
        if (this.f92750K) {
            return Long.MIN_VALUE;
        }
        if (m88050O()) {
            return this.f92747H;
        }
        if (this.f92774w) {
            int length = this.f92770s.length;
            jM88048M = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                if (zArr[i10] && !this.f92770s[i10].m88128C()) {
                    jM88048M = Math.min(jM88048M, this.f92770s[i10].m88161t());
                }
            }
        } else {
            jM88048M = Long.MAX_VALUE;
        }
        if (jM88048M == Long.MAX_VALUE) {
            jM88048M = m88048M();
        }
        return jM88048M == Long.MIN_VALUE ? this.f92746G : jM88048M;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m88064c0(InterfaceC20604w interfaceC20604w) {
        this.f92776y = this.f92769r == null ? interfaceC20604w : new InterfaceC20604w.b(-9223372036854775807L);
        this.f92777z = interfaceC20604w.mo9219f();
        boolean z10 = this.f92745F == -1 && interfaceC20604w.mo9219f() == -9223372036854775807L;
        this.f92740A = z10;
        this.f92741B = z10 ? 7 : 1;
        this.f92758g.mo88078i(this.f92777z, interfaceC20604w.mo9218d(), this.f92740A);
        if (this.f92773v) {
            return;
        }
        m88052Q();
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: d */
    public void mo88010d(long j10) {
    }

    /* JADX INFO: renamed from: d0 */
    public int m88065d0(int i10, long j10) throws Throwable {
        if (m88067f0()) {
            return 0;
        }
        m88053R(i10);
        C18063h0 c18063h0 = this.f92770s[i10];
        int iM88166y = c18063h0.m88166y(j10, this.f92750K);
        c18063h0.m88145T(iM88166y);
        if (iM88166y == 0) {
            m88054S(i10);
        }
        return iM88166y;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: e */
    public long mo88011e(long j10) {
        m88044H();
        boolean[] zArr = this.f92775x.f92798b;
        if (!this.f92776y.mo9218d()) {
            j10 = 0;
        }
        int i10 = 0;
        this.f92743D = false;
        this.f92746G = j10;
        if (m88050O()) {
            this.f92747H = j10;
            return j10;
        }
        if (this.f92741B == 7 || !m88063b0(zArr, j10)) {
            this.f92748I = false;
            this.f92747H = j10;
            this.f92750K = false;
            if (this.f92762k.m79177i()) {
                C18063h0[] c18063h0Arr = this.f92770s;
                int length = c18063h0Arr.length;
                while (i10 < length) {
                    c18063h0Arr[i10].m88157p();
                    i10++;
                }
                this.f92762k.m79174e();
                return j10;
            }
            this.f92762k.m79175f();
            C18063h0[] c18063h0Arr2 = this.f92770s;
            int length2 = c18063h0Arr2.length;
            while (i10 < length2) {
                c18063h0Arr2[i10].m88138M();
                i10++;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m88066e0() {
        a aVar = new a(this.f92752a, this.f92753b, this.f92763l, this, this.f92764m);
        if (this.f92773v) {
            C15678a.m80394f(m88050O());
            long j10 = this.f92777z;
            if (j10 != -9223372036854775807L && this.f92747H > j10) {
                this.f92750K = true;
                this.f92747H = -9223372036854775807L;
                return;
            }
            aVar.m88077k(((InterfaceC20604w) C15678a.m80393e(this.f92776y)).mo9217b(this.f92747H).f101370a.f101376b, this.f92747H);
            for (C18063h0 c18063h0 : this.f92770s) {
                c18063h0.m88142Q(this.f92747H);
            }
            this.f92747H = -9223372036854775807L;
        }
        this.f92749J = m88047L();
        this.f92756e.m88245p(new C18070l(aVar.f92778a, aVar.f92788k, this.f92762k.m79180l(aVar, this, this.f92755d.mo79154a(this.f92741B))), 1, -1, null, 0, null, aVar.f92787j, this.f92777z);
    }

    /* JADX INFO: renamed from: f0 */
    public final boolean m88067f0() {
        return this.f92743D || m88050O();
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: g */
    public long mo88013g() {
        if (!this.f92743D) {
            return -9223372036854775807L;
        }
        if (!this.f92750K && m88047L() <= this.f92749J) {
            return -9223372036854775807L;
        }
        this.f92743D = false;
        return this.f92746G;
    }

    @Override // p438kd.C15301e0.f
    /* JADX INFO: renamed from: h */
    public void mo79195h() {
        for (C18063h0 c18063h0 : this.f92770s) {
            c18063h0.m88136K();
        }
        this.f92763l.release();
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: i */
    public void mo88015i() throws IOException {
        m88055T();
        if (this.f92750K && !this.f92773v) {
            throw C18798j2.m91184a("Loading finished before preparation is complete.", null);
        }
    }

    @Override // p754yb.InterfaceC20591j
    /* JADX INFO: renamed from: j */
    public void mo9214j() {
        this.f92772u = true;
        this.f92767p.post(this.f92765n);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: k */
    public C18081q0 mo88017k() {
        m88044H();
        return this.f92775x.f92797a;
    }

    @Override // p754yb.InterfaceC20591j
    /* JADX INFO: renamed from: l */
    public InterfaceC20606y mo9215l(int i10, int i11) {
        return m88060Y(new d(i10, false));
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: m */
    public void mo88019m(long j10, boolean z10) {
        m88044H();
        if (m88050O()) {
            return;
        }
        boolean[] zArr = this.f92775x.f92799c;
        int length = this.f92770s.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f92770s[i10].m88156o(j10, z10, zArr[i10]);
        }
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: o */
    public long mo88021o(InterfaceC14603q[] interfaceC14603qArr, boolean[] zArr, InterfaceC18065i0[] interfaceC18065i0Arr, boolean[] zArr2, long j10) {
        InterfaceC14603q interfaceC14603q;
        m88044H();
        e eVar = this.f92775x;
        C18081q0 c18081q0 = eVar.f92797a;
        boolean[] zArr3 = eVar.f92799c;
        int i10 = this.f92744E;
        int i11 = 0;
        for (int i12 = 0; i12 < interfaceC14603qArr.length; i12++) {
            InterfaceC18065i0 interfaceC18065i0 = interfaceC18065i0Arr[i12];
            if (interfaceC18065i0 != null && (interfaceC14603qArr[i12] == null || !zArr[i12])) {
                int i13 = ((c) interfaceC18065i0).f92793a;
                C15678a.m80394f(zArr3[i13]);
                this.f92744E--;
                zArr3[i13] = false;
                interfaceC18065i0Arr[i12] = null;
            }
        }
        boolean z10 = !this.f92742C ? j10 == 0 : i10 != 0;
        for (int i14 = 0; i14 < interfaceC14603qArr.length; i14++) {
            if (interfaceC18065i0Arr[i14] == null && (interfaceC14603q = interfaceC14603qArr[i14]) != null) {
                C15678a.m80394f(interfaceC14603q.length() == 1);
                C15678a.m80394f(interfaceC14603q.mo75944b(0) == 0);
                int iM88226c = c18081q0.m88226c(interfaceC14603q.mo75946h());
                C15678a.m80394f(!zArr3[iM88226c]);
                this.f92744E++;
                zArr3[iM88226c] = true;
                interfaceC18065i0Arr[i14] = new c(iM88226c);
                zArr2[i14] = true;
                if (!z10) {
                    C18063h0 c18063h0 = this.f92770s[iM88226c];
                    z10 = (c18063h0.m88141P(j10, true) || c18063h0.m88164w() == 0) ? false : true;
                }
            }
        }
        if (this.f92744E == 0) {
            this.f92748I = false;
            this.f92743D = false;
            boolean zM79177i = this.f92762k.m79177i();
            C18063h0[] c18063h0Arr = this.f92770s;
            if (zM79177i) {
                int length = c18063h0Arr.length;
                while (i11 < length) {
                    c18063h0Arr[i11].m88157p();
                    i11++;
                }
                this.f92762k.m79174e();
            } else {
                int length2 = c18063h0Arr.length;
                while (i11 < length2) {
                    c18063h0Arr[i11].m88138M();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = mo88011e(j10);
            while (i11 < interfaceC18065i0Arr.length) {
                if (interfaceC18065i0Arr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.f92742C = true;
        return j10;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: p */
    public void mo88022p(InterfaceC18078p.a aVar, long j10) {
        this.f92768q = aVar;
        this.f92764m.m80507e();
        m88066e0();
    }

    @Override // p603rc.C18063h0.d
    /* JADX INFO: renamed from: q */
    public void mo88068q(C18822o1 c18822o1) {
        this.f92767p.post(this.f92765n);
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: s */
    public boolean mo88024s(long j10) {
        if (this.f92750K || this.f92762k.m79176h() || this.f92748I) {
            return false;
        }
        if (this.f92773v && this.f92744E == 0) {
            return false;
        }
        boolean zM80507e = this.f92764m.m80507e();
        if (this.f92762k.m79177i()) {
            return zM80507e;
        }
        m88066e0();
        return true;
    }

    @Override // p603rc.InterfaceC18078p
    /* JADX INFO: renamed from: t */
    public long mo88025t(long j10, C18769d3 c18769d3) {
        m88044H();
        if (!this.f92776y.mo9218d()) {
            return 0L;
        }
        InterfaceC20604w.a aVarMo9217b = this.f92776y.mo9217b(j10);
        return c18769d3.m91056a(j10, aVarMo9217b.f101370a.f101375a, aVarMo9217b.f101371b.f101375a);
    }

    @Override // p754yb.InterfaceC20591j
    /* JADX INFO: renamed from: u */
    public void mo9216u(final InterfaceC20604w interfaceC20604w) {
        this.f92767p.post(new Runnable() { // from class: rc.b0
            @Override // java.lang.Runnable
            public final void run() {
                this.f92727a.m88064c0(interfaceC20604w);
            }
        });
    }
}
