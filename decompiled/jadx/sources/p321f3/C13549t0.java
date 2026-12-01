package p321f3;

import android.net.Uri;
import android.os.Handler;
import androidx.media3.common.C1072a;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p025b3.InterfaceC1507t;
import p025b3.InterfaceC1508u;
import p359h3.InterfaceC14142y;
import p384i3.C14474l;
import p384i3.InterfaceC14464b;
import p384i3.InterfaceC14472j;
import p404j3.InterfaceExecutorC14734a;
import p472m3.C15860a0;
import p472m3.C15868e0;
import p472m3.C15876i0;
import p472m3.C15885n;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15893r;
import p567q2.C17549a0;
import p567q2.C17555d0;
import p567q2.C17571l0;
import p567q2.C17593z;
import p567q2.InterfaceC17566j;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18620l;
import p631t2.C18642w;
import p631t2.C18643w0;
import p671v2.C19188l;
import p671v2.C19189m;
import p671v2.C19202z;
import p671v2.InterfaceC19182f;
import p692w2.C19652f;
import p745y2.C20397c4;
import p745y2.C20507v2;
import p745y2.C20522y2;
import p772z3.C21069b;

/* JADX INFO: renamed from: f3.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C13549t0 implements InterfaceC13502b0, InterfaceC15893r, C14474l.b<b>, C14474l.f, C13559y0.d {

    /* JADX INFO: renamed from: R */
    public static final Map<String, String> f75808R = m72471N();

    /* JADX INFO: renamed from: S */
    public static final C1072a f75809S = new C1072a.b().m5474j0("icy").m5489y0("application/x-icy").m5454P();

    /* JADX INFO: renamed from: A */
    public boolean f75810A;

    /* JADX INFO: renamed from: B */
    public f f75811B;

    /* JADX INFO: renamed from: C */
    public InterfaceC15878j0 f75812C;

    /* JADX INFO: renamed from: D */
    public long f75813D;

    /* JADX INFO: renamed from: E */
    public boolean f75814E;

    /* JADX INFO: renamed from: F */
    public int f75815F;

    /* JADX INFO: renamed from: G */
    public boolean f75816G;

    /* JADX INFO: renamed from: H */
    public boolean f75817H;

    /* JADX INFO: renamed from: I */
    public boolean f75818I;

    /* JADX INFO: renamed from: J */
    public int f75819J;

    /* JADX INFO: renamed from: K */
    public boolean f75820K;

    /* JADX INFO: renamed from: L */
    public long f75821L;

    /* JADX INFO: renamed from: M */
    public long f75822M;

    /* JADX INFO: renamed from: N */
    public boolean f75823N;

    /* JADX INFO: renamed from: O */
    public int f75824O;

    /* JADX INFO: renamed from: P */
    public boolean f75825P;

    /* JADX INFO: renamed from: Q */
    public boolean f75826Q;

    /* JADX INFO: renamed from: a */
    public final Uri f75827a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19182f f75828b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1508u f75829c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC14472j f75830d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC13526j0.a f75831e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1507t.a f75832f;

    /* JADX INFO: renamed from: g */
    public final c f75833g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC14464b f75834h;

    /* JADX INFO: renamed from: i */
    public final String f75835i;

    /* JADX INFO: renamed from: j */
    public final long f75836j;

    /* JADX INFO: renamed from: k */
    public final int f75837k;

    /* JADX INFO: renamed from: l */
    public final C1072a f75838l;

    /* JADX INFO: renamed from: m */
    public final long f75839m;

    /* JADX INFO: renamed from: n */
    public final C14474l f75840n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC13539o0 f75841o;

    /* JADX INFO: renamed from: p */
    public final C18620l f75842p;

    /* JADX INFO: renamed from: q */
    public final Runnable f75843q;

    /* JADX INFO: renamed from: r */
    public final Runnable f75844r;

    /* JADX INFO: renamed from: s */
    public final Handler f75845s;

    /* JADX INFO: renamed from: t */
    public InterfaceC13502b0.a f75846t;

    /* JADX INFO: renamed from: u */
    public C21069b f75847u;

    /* JADX INFO: renamed from: v */
    public C13559y0[] f75848v;

    /* JADX INFO: renamed from: w */
    public e[] f75849w;

    /* JADX INFO: renamed from: x */
    public boolean f75850x;

    /* JADX INFO: renamed from: y */
    public boolean f75851y;

    /* JADX INFO: renamed from: z */
    public boolean f75852z;

    /* JADX INFO: renamed from: f3.t0$a */
    public class a extends C15860a0 {
        public a(InterfaceC15878j0 interfaceC15878j0) {
            super(interfaceC15878j0);
        }

        @Override // p472m3.C15860a0, p472m3.InterfaceC15878j0
        /* JADX INFO: renamed from: f */
        public long mo72506f() {
            return C13549t0.this.f75813D;
        }
    }

    /* JADX INFO: renamed from: f3.t0$b */
    public final class b implements C14474l.e, C13554w.a {

        /* JADX INFO: renamed from: b */
        public final Uri f75855b;

        /* JADX INFO: renamed from: c */
        public final C19202z f75856c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC13539o0 f75857d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC15893r f75858e;

        /* JADX INFO: renamed from: f */
        public final C18620l f75859f;

        /* JADX INFO: renamed from: h */
        public volatile boolean f75861h;

        /* JADX INFO: renamed from: j */
        public long f75863j;

        /* JADX INFO: renamed from: l */
        public InterfaceC15888o0 f75865l;

        /* JADX INFO: renamed from: m */
        public boolean f75866m;

        /* JADX INFO: renamed from: g */
        public final C15876i0 f75860g = new C15876i0();

        /* JADX INFO: renamed from: i */
        public boolean f75862i = true;

        /* JADX INFO: renamed from: a */
        public final long f75854a = C13556x.m72555a();

        /* JADX INFO: renamed from: k */
        public C19189m f75864k = m72513i(0);

        public b(Uri uri, InterfaceC19182f interfaceC19182f, InterfaceC13539o0 interfaceC13539o0, InterfaceC15893r interfaceC15893r, C18620l c18620l) {
            this.f75855b = uri;
            this.f75856c = new C19202z(interfaceC19182f);
            this.f75857d = interfaceC13539o0;
            this.f75858e = interfaceC15893r;
            this.f75859f = c18620l;
        }

        @Override // p384i3.C14474l.e
        /* JADX INFO: renamed from: a */
        public void mo72329a() throws IOException {
            int iMo72279e = 0;
            while (iMo72279e == 0 && !this.f75861h) {
                try {
                    long j10 = this.f75860g.f84255a;
                    C19189m c19189mM72513i = m72513i(j10);
                    this.f75864k = c19189mM72513i;
                    long jMo72531l = this.f75856c.mo72531l(c19189mM72513i);
                    if (this.f75861h) {
                        if (iMo72279e != 1 && this.f75857d.mo72277c() != -1) {
                            this.f75860g.f84255a = this.f75857d.mo72277c();
                        }
                        C19188l.m92685a(this.f75856c);
                        return;
                    }
                    if (jMo72531l != -1) {
                        jMo72531l += j10;
                        C13549t0.this.m72488Y();
                    }
                    long j11 = jMo72531l;
                    C13549t0.this.f75847u = C21069b.m98422b(this.f75856c.mo72530c());
                    InterfaceC17566j c13554w = this.f75856c;
                    if (C13549t0.this.f75847u != null && C13549t0.this.f75847u.f102402f != -1) {
                        c13554w = new C13554w(this.f75856c, C13549t0.this.f75847u.f102402f, this);
                        InterfaceC15888o0 interfaceC15888o0M72480Q = C13549t0.this.m72480Q();
                        this.f75865l = interfaceC15888o0M72480Q;
                        interfaceC15888o0M72480Q.mo72592a(C13549t0.f75809S);
                    }
                    this.f75857d.mo72278d(c13554w, this.f75855b, this.f75856c.mo72530c(), j10, j11, this.f75858e);
                    if (C13549t0.this.f75847u != null) {
                        this.f75857d.mo72276b();
                    }
                    if (this.f75862i) {
                        this.f75857d.mo72275a(j10, this.f75863j);
                        this.f75862i = false;
                    }
                    while (iMo72279e == 0 && !this.f75861h) {
                        try {
                            this.f75859f.m90179a();
                            iMo72279e = this.f75857d.mo72279e(this.f75860g);
                            long jMo72277c = this.f75857d.mo72277c();
                            if (jMo72277c > C13549t0.this.f75836j + j10) {
                                this.f75859f.m90182d();
                                C13549t0.this.f75845s.post(C13549t0.this.f75844r);
                                j10 = jMo72277c;
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    }
                    if (iMo72279e == 1) {
                        iMo72279e = 0;
                    } else if (this.f75857d.mo72277c() != -1) {
                        this.f75860g.f84255a = this.f75857d.mo72277c();
                    }
                    C19188l.m92685a(this.f75856c);
                } catch (Throwable th2) {
                    if (iMo72279e != 1 && this.f75857d.mo72277c() != -1) {
                        this.f75860g.f84255a = this.f75857d.mo72277c();
                    }
                    C19188l.m92685a(this.f75856c);
                    throw th2;
                }
            }
        }

        @Override // p384i3.C14474l.e
        /* JADX INFO: renamed from: b */
        public void mo72330b() {
            this.f75861h = true;
        }

        @Override // p321f3.C13554w.a
        /* JADX INFO: renamed from: c */
        public void mo72512c(C18615i0 c18615i0) {
            long jMax = !this.f75866m ? this.f75863j : Math.max(C13549t0.this.m72479P(true), this.f75863j);
            int iM90111a = c18615i0.m90111a();
            InterfaceC15888o0 interfaceC15888o0 = (InterfaceC15888o0) C18598a.m90016e(this.f75865l);
            interfaceC15888o0.m81268f(c18615i0, iM90111a);
            interfaceC15888o0.mo72593b(jMax, 1, iM90111a, 0, null);
            this.f75866m = true;
        }

        /* JADX INFO: renamed from: i */
        public final C19189m m72513i(long j10) {
            return new C19189m.b().m92698h(this.f75855b).m92697g(j10).m92696f(C13549t0.this.f75835i).m92692b(6).m92695e(C13549t0.f75808R).m92691a();
        }

        /* JADX INFO: renamed from: j */
        public final void m72514j(long j10, long j11) {
            this.f75860g.f84255a = j10;
            this.f75863j = j11;
            this.f75862i = true;
            this.f75866m = false;
        }
    }

    /* JADX INFO: renamed from: f3.t0$c */
    public interface c {
        /* JADX INFO: renamed from: h */
        void mo72515h(long j10, InterfaceC15878j0 interfaceC15878j0, boolean z10);
    }

    /* JADX INFO: renamed from: f3.t0$d */
    public final class d implements InterfaceC13561z0 {

        /* JADX INFO: renamed from: a */
        public final int f75868a;

        public d(int i10) {
            this.f75868a = i10;
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: c */
        public boolean mo72311c() {
            return C13549t0.this.m72482S(this.f75868a);
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: d */
        public void mo72312d() throws IOException {
            C13549t0.this.m72487X(this.f75868a);
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: e */
        public int mo72313e(long j10) {
            return C13549t0.this.m72499i0(this.f75868a, j10);
        }

        @Override // p321f3.InterfaceC13561z0
        /* JADX INFO: renamed from: f */
        public int mo72314f(C20507v2 c20507v2, C19652f c19652f, int i10) {
            return C13549t0.this.m72494e0(this.f75868a, c20507v2, c19652f, i10);
        }
    }

    /* JADX INFO: renamed from: f3.t0$e */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final int f75870a;

        /* JADX INFO: renamed from: b */
        public final boolean f75871b;

        public e(int i10, boolean z10) {
            this.f75870a = i10;
            this.f75871b = z10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (this.f75870a == eVar.f75870a && this.f75871b == eVar.f75871b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f75870a * 31) + (this.f75871b ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: f3.t0$f */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final C13527j1 f75872a;

        /* JADX INFO: renamed from: b */
        public final boolean[] f75873b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f75874c;

        /* JADX INFO: renamed from: d */
        public final boolean[] f75875d;

        public f(C13527j1 c13527j1, boolean[] zArr) {
            this.f75872a = c13527j1;
            this.f75873b = zArr;
            int i10 = c13527j1.f75720a;
            this.f75874c = new boolean[i10];
            this.f75875d = new boolean[i10];
        }
    }

    public C13549t0(Uri uri, InterfaceC19182f interfaceC19182f, InterfaceC13539o0 interfaceC13539o0, InterfaceC1508u interfaceC1508u, InterfaceC1507t.a aVar, InterfaceC14472j interfaceC14472j, InterfaceC13526j0.a aVar2, c cVar, InterfaceC14464b interfaceC14464b, String str, int i10, int i11, C1072a c1072a, long j10, InterfaceExecutorC14734a interfaceExecutorC14734a) {
        this.f75827a = uri;
        this.f75828b = interfaceC19182f;
        this.f75829c = interfaceC1508u;
        this.f75832f = aVar;
        this.f75830d = interfaceC14472j;
        this.f75831e = aVar2;
        this.f75833g = cVar;
        this.f75834h = interfaceC14464b;
        this.f75835i = str;
        this.f75836j = i10;
        this.f75837k = i11;
        this.f75838l = c1072a;
        this.f75840n = interfaceExecutorC14734a != null ? new C14474l(interfaceExecutorC14734a) : new C14474l("ProgressiveMediaPeriod");
        this.f75841o = interfaceC13539o0;
        this.f75839m = j10;
        this.f75842p = new C18620l();
        this.f75843q = new Runnable() { // from class: f3.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f75792a.m72483T();
            }
        };
        this.f75844r = new Runnable() { // from class: f3.r0
            @Override // java.lang.Runnable
            public final void run() {
                C13549t0.m72474y(this.f75793a);
            }
        };
        this.f75845s = C18643w0.m90458y();
        this.f75849w = new e[0];
        this.f75848v = new C13559y0[0];
        this.f75822M = -9223372036854775807L;
        this.f75815F = 1;
    }

    /* JADX INFO: renamed from: N */
    public static Map<String, String> m72471N() {
        HashMap map = new HashMap();
        map.put(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_NAME, "1");
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ void m72474y(C13549t0 c13549t0) {
        if (c13549t0.f75826Q) {
            return;
        }
        ((InterfaceC13502b0.a) C18598a.m90016e(c13549t0.f75846t)).mo72256j(c13549t0);
    }

    /* JADX INFO: renamed from: L */
    public final void m72476L() {
        C18598a.m90018g(this.f75851y);
        C18598a.m90016e(this.f75811B);
        C18598a.m90016e(this.f75812C);
    }

    /* JADX INFO: renamed from: M */
    public final boolean m72477M(b bVar, int i10) {
        InterfaceC15878j0 interfaceC15878j0;
        if (this.f75820K || !((interfaceC15878j0 = this.f75812C) == null || interfaceC15878j0.mo72506f() == -9223372036854775807L)) {
            this.f75824O = i10;
            return true;
        }
        if (this.f75851y && !m72502k0()) {
            this.f75823N = true;
            return false;
        }
        this.f75817H = this.f75851y;
        this.f75821L = 0L;
        this.f75824O = 0;
        for (C13559y0 c13559y0 : this.f75848v) {
            c13559y0.m72583P();
        }
        bVar.m72514j(0L, 0L);
        return true;
    }

    /* JADX INFO: renamed from: O */
    public final int m72478O() {
        int iM72571D = 0;
        for (C13559y0 c13559y0 : this.f75848v) {
            iM72571D += c13559y0.m72571D();
        }
        return iM72571D;
    }

    /* JADX INFO: renamed from: P */
    public final long m72479P(boolean z10) {
        long jMax = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.f75848v.length; i10++) {
            if (z10 || ((f) C18598a.m90016e(this.f75811B)).f75874c[i10]) {
                jMax = Math.max(jMax, this.f75848v[i10].m72609w());
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: Q */
    public InterfaceC15888o0 m72480Q() {
        return m72493d0(new e(0, true));
    }

    /* JADX INFO: renamed from: R */
    public final boolean m72481R() {
        return this.f75822M != -9223372036854775807L;
    }

    /* JADX INFO: renamed from: S */
    public boolean m72482S(int i10) {
        return !m72502k0() && this.f75848v[i10].m72574G(this.f75825P);
    }

    /* JADX INFO: renamed from: T */
    public final void m72483T() {
        if (this.f75826Q || this.f75851y || !this.f75850x || this.f75812C == null) {
            return;
        }
        for (C13559y0 c13559y0 : this.f75848v) {
            if (c13559y0.m72570C() == null) {
                return;
            }
        }
        this.f75842p.m90182d();
        int length = this.f75848v.length;
        C17571l0[] c17571l0Arr = new C17571l0[length];
        boolean[] zArr = new boolean[length];
        for (int i10 = 0; i10 < length; i10++) {
            C1072a c1072aM5454P = (C1072a) C18598a.m90016e(this.f75848v[i10].m72570C());
            String str = c1072aM5454P.f4704o;
            boolean zM85623l = C17549a0.m85623l(str);
            boolean z10 = zM85623l || C17549a0.m85626o(str);
            zArr[i10] = z10;
            this.f75852z = z10 | this.f75852z;
            this.f75810A = this.f75839m != -9223372036854775807L && length == 1 && C17549a0.m85624m(str);
            C21069b c21069b = this.f75847u;
            if (c21069b != null) {
                if (zM85623l || this.f75849w[i10].f75871b) {
                    C17593z c17593z = c1072aM5454P.f4701l;
                    c1072aM5454P = c1072aM5454P.m5405b().m5482r0(c17593z == null ? new C17593z(c21069b) : c17593z.m85983a(c21069b)).m5454P();
                }
                if (zM85623l && c1072aM5454P.f4697h == -1 && c1072aM5454P.f4698i == -1 && c21069b.f102397a != -1) {
                    c1072aM5454P = c1072aM5454P.m5405b().m5457S(c21069b.f102397a).m5454P();
                }
            }
            C1072a c1072aM5406c = c1072aM5454P.m5406c(this.f75829c.mo7906e(c1072aM5454P));
            c17571l0Arr[i10] = new C17571l0(Integer.toString(i10), c1072aM5406c);
            this.f75818I = c1072aM5406c.f4710u | this.f75818I;
        }
        this.f75811B = new f(new C13527j1(c17571l0Arr), zArr);
        if (this.f75810A && this.f75813D == -9223372036854775807L) {
            this.f75813D = this.f75839m;
            this.f75812C = new a(this.f75812C);
        }
        this.f75833g.mo72515h(this.f75813D, this.f75812C, this.f75814E);
        this.f75851y = true;
        ((InterfaceC13502b0.a) C18598a.m90016e(this.f75846t)).mo72265h(this);
    }

    /* JADX INFO: renamed from: U */
    public final void m72484U(int i10) {
        m72476L();
        f fVar = this.f75811B;
        boolean[] zArr = fVar.f75875d;
        if (zArr[i10]) {
            return;
        }
        C1072a c1072aM85769a = fVar.f75872a.m72396b(i10).m85769a(0);
        this.f75831e.m72383i(C17549a0.m85621j(c1072aM85769a.f4704o), c1072aM85769a, 0, null, this.f75821L);
        zArr[i10] = true;
    }

    /* JADX INFO: renamed from: V */
    public final void m72485V(int i10) {
        m72476L();
        if (this.f75823N) {
            if (!this.f75852z || this.f75811B.f75873b[i10]) {
                if (this.f75848v[i10].m72574G(false)) {
                    return;
                }
                this.f75822M = 0L;
                this.f75823N = false;
                this.f75817H = true;
                this.f75821L = 0L;
                this.f75824O = 0;
                for (C13559y0 c13559y0 : this.f75848v) {
                    c13559y0.m72583P();
                }
                ((InterfaceC13502b0.a) C18598a.m90016e(this.f75846t)).mo72256j(this);
            }
        }
    }

    /* JADX INFO: renamed from: W */
    public void m72486W() throws IOException {
        this.f75840n.m75746k(this.f75830d.mo75733a(this.f75815F));
    }

    /* JADX INFO: renamed from: X */
    public void m72487X(int i10) throws IOException {
        this.f75848v[i10].m72576I();
        m72486W();
    }

    /* JADX INFO: renamed from: Y */
    public final void m72488Y() {
        this.f75845s.post(new Runnable() { // from class: f3.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f75768a.f75820K = true;
            }
        });
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void mo72321s(b bVar, long j10, long j11, boolean z10) {
        C19202z c19202z = bVar.f75856c;
        C13556x c13556x = new C13556x(bVar.f75854a, bVar.f75864k, c19202z.m92736p(), c19202z.m92737q(), j10, j11, c19202z.m92735o());
        this.f75830d.m75735b(bVar.f75854a);
        this.f75831e.m72385k(c13556x, 1, -1, null, 0, null, bVar.f75863j, this.f75813D);
        if (z10) {
            return;
        }
        for (C13559y0 c13559y0 : this.f75848v) {
            c13559y0.m72583P();
        }
        if (this.f75819J > 0) {
            ((InterfaceC13502b0.a) C18598a.m90016e(this.f75846t)).mo72256j(this);
        }
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: a */
    public long mo72251a() {
        return mo72253c();
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public void mo72320r(b bVar, long j10, long j11) {
        if (this.f75813D == -9223372036854775807L && this.f75812C != null) {
            long jM72479P = m72479P(true);
            long j12 = jM72479P == Long.MIN_VALUE ? 0L : jM72479P + 10000;
            this.f75813D = j12;
            this.f75833g.mo72515h(j12, this.f75812C, this.f75814E);
        }
        C19202z c19202z = bVar.f75856c;
        C13556x c13556x = new C13556x(bVar.f75854a, bVar.f75864k, c19202z.m92736p(), c19202z.m92737q(), j10, j11, c19202z.m92735o());
        this.f75830d.m75735b(bVar.f75854a);
        this.f75831e.m72387m(c13556x, 1, -1, null, 0, null, bVar.f75863j, this.f75813D);
        this.f75825P = true;
        ((InterfaceC13502b0.a) C18598a.m90016e(this.f75846t)).mo72256j(this);
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: b */
    public boolean mo72252b() {
        return this.f75840n.m75744i() && this.f75842p.m90183e();
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public C14474l.c mo72319q(b bVar, long j10, long j11, IOException iOException, int i10) {
        b bVar2;
        C14474l.c cVarM75740g;
        C19202z c19202z = bVar.f75856c;
        C13556x c13556x = new C13556x(bVar.f75854a, bVar.f75864k, c19202z.m92736p(), c19202z.m92737q(), j10, j11, c19202z.m92735o());
        long jMo75734c = this.f75830d.mo75734c(new InterfaceC14472j.a(c13556x, new C13499a0(1, -1, null, 0, null, C18643w0.m90425h1(bVar.f75863j), C18643w0.m90425h1(this.f75813D)), iOException, i10));
        if (jMo75734c == -9223372036854775807L) {
            cVarM75740g = C14474l.f79557g;
            bVar2 = bVar;
        } else {
            int iM72478O = m72478O();
            bVar2 = bVar;
            cVarM75740g = m72477M(bVar2, iM72478O) ? C14474l.m75740g(iM72478O > this.f75824O, jMo75734c) : C14474l.f79556f;
        }
        boolean zM75752c = cVarM75740g.m75752c();
        this.f75831e.m72389o(c13556x, 1, -1, null, 0, null, bVar2.f75863j, this.f75813D, iOException, !zM75752c);
        if (!zM75752c) {
            this.f75830d.m75735b(bVar2.f75854a);
        }
        return cVarM75740g;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: c */
    public long mo72253c() {
        long jM72479P;
        m72476L();
        if (this.f75825P || this.f75819J == 0) {
            return Long.MIN_VALUE;
        }
        if (m72481R()) {
            return this.f75822M;
        }
        if (this.f75852z) {
            int length = this.f75848v.length;
            jM72479P = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                f fVar = this.f75811B;
                if (fVar.f75873b[i10] && fVar.f75874c[i10] && !this.f75848v[i10].m72573F()) {
                    jM72479P = Math.min(jM72479P, this.f75848v[i10].m72609w());
                }
            }
        } else {
            jM72479P = Long.MAX_VALUE;
        }
        if (jM72479P == Long.MAX_VALUE) {
            jM72479P = m72479P(false);
        }
        return jM72479P == Long.MIN_VALUE ? this.f75821L : jM72479P;
    }

    @Override // p384i3.C14474l.b
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void mo72322t(b bVar, long j10, long j11, int i10) {
        C19202z c19202z = bVar.f75856c;
        this.f75831e.m72391q(i10 == 0 ? new C13556x(bVar.f75854a, bVar.f75864k, j10) : new C13556x(bVar.f75854a, bVar.f75864k, c19202z.m92736p(), c19202z.m92737q(), j10, j11, c19202z.m92735o()), 1, -1, null, 0, null, bVar.f75863j, this.f75813D, i10);
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: d */
    public void mo72254d(long j10) {
    }

    /* JADX INFO: renamed from: d0 */
    public final InterfaceC15888o0 m72493d0(e eVar) {
        int length = this.f75848v.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (eVar.equals(this.f75849w[i10])) {
                return this.f75848v[i10];
            }
        }
        if (this.f75850x) {
            C18642w.m90344i("ProgressiveMediaPeriod", "Extractor added new track (id=" + eVar.f75870a + ") after finishing tracks.");
            return new C15885n();
        }
        C13559y0 c13559y0M72567l = C13559y0.m72567l(this.f75834h, this.f75829c, this.f75832f);
        c13559y0M72567l.m72590W(this);
        int i11 = length + 1;
        e[] eVarArr = (e[]) Arrays.copyOf(this.f75849w, i11);
        eVarArr[length] = eVar;
        this.f75849w = (e[]) C18643w0.m90426i(eVarArr);
        C13559y0[] c13559y0Arr = (C13559y0[]) Arrays.copyOf(this.f75848v, i11);
        c13559y0Arr[length] = c13559y0M72567l;
        this.f75848v = (C13559y0[]) C18643w0.m90426i(c13559y0Arr);
        return c13559y0M72567l;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: e */
    public long mo72257e(long j10) {
        m72476L();
        boolean[] zArr = this.f75811B.f75873b;
        if (!this.f75812C.mo72629d()) {
            j10 = 0;
        }
        int i10 = 0;
        this.f75817H = false;
        boolean z10 = this.f75821L == j10;
        this.f75821L = j10;
        if (m72481R()) {
            this.f75822M = j10;
            return j10;
        }
        if (this.f75815F == 7 || ((!this.f75825P && !this.f75840n.m75744i()) || !m72496g0(zArr, j10, z10))) {
            this.f75823N = false;
            this.f75822M = j10;
            this.f75825P = false;
            this.f75818I = false;
            if (this.f75840n.m75744i()) {
                C13559y0[] c13559y0Arr = this.f75848v;
                int length = c13559y0Arr.length;
                while (i10 < length) {
                    c13559y0Arr[i10].m72603q();
                    i10++;
                }
                this.f75840n.m75741e();
                return j10;
            }
            this.f75840n.m75742f();
            C13559y0[] c13559y0Arr2 = this.f75848v;
            int length2 = c13559y0Arr2.length;
            while (i10 < length2) {
                c13559y0Arr2[i10].m72583P();
                i10++;
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: e0 */
    public int m72494e0(int i10, C20507v2 c20507v2, C19652f c19652f, int i11) {
        if (m72502k0()) {
            return -3;
        }
        m72484U(i10);
        int iM72580M = this.f75848v[i10].m72580M(c20507v2, c19652f, i11, this.f75825P);
        if (iM72580M == -3) {
            m72485V(i10);
        }
        return iM72580M;
    }

    @Override // p321f3.InterfaceC13502b0, p321f3.InterfaceC13500a1
    /* JADX INFO: renamed from: f */
    public boolean mo72255f(C20522y2 c20522y2) {
        if (this.f75825P || this.f75840n.m75743h() || this.f75823N) {
            return false;
        }
        if ((this.f75851y || this.f75838l != null) && this.f75819J == 0) {
            return false;
        }
        boolean zM90184f = this.f75842p.m90184f();
        if (this.f75840n.m75744i()) {
            return zM90184f;
        }
        m72501j0();
        return true;
    }

    /* JADX INFO: renamed from: f0 */
    public void m72495f0() {
        if (this.f75851y) {
            for (C13559y0 c13559y0 : this.f75848v) {
                c13559y0.m72579L();
            }
        }
        this.f75840n.m75748m(this);
        this.f75845s.removeCallbacksAndMessages(null);
        this.f75846t = null;
        this.f75826Q = true;
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: g */
    public long mo72258g() {
        if (this.f75818I) {
            this.f75818I = false;
            return this.f75821L;
        }
        if (!this.f75817H) {
            return -9223372036854775807L;
        }
        if (!this.f75825P && m72478O() <= this.f75824O) {
            return -9223372036854775807L;
        }
        this.f75817H = false;
        return this.f75821L;
    }

    /* JADX INFO: renamed from: g0 */
    public final boolean m72496g0(boolean[] zArr, long j10, boolean z10) {
        int length = this.f75848v.length;
        for (int i10 = 0; i10 < length; i10++) {
            C13559y0 c13559y0 = this.f75848v[i10];
            if (c13559y0.m72612z() != 0 || !z10) {
                if (!(this.f75810A ? c13559y0.m72586S(c13559y0.m72608v()) : c13559y0.m72587T(j10, this.f75825P)) && (zArr[i10] || !this.f75852z)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p384i3.C14474l.f
    /* JADX INFO: renamed from: h */
    public void mo72497h() {
        for (C13559y0 c13559y0 : this.f75848v) {
            c13559y0.m72581N();
        }
        this.f75841o.release();
    }

    /* JADX INFO: renamed from: h0 */
    public final void m72498h0(InterfaceC15878j0 interfaceC15878j0) {
        this.f75812C = this.f75847u == null ? interfaceC15878j0 : new InterfaceC15878j0.b(-9223372036854775807L);
        this.f75813D = interfaceC15878j0.mo72506f();
        boolean z10 = !this.f75820K && interfaceC15878j0.mo72506f() == -9223372036854775807L;
        this.f75814E = z10;
        this.f75815F = z10 ? 7 : 1;
        if (this.f75851y) {
            this.f75833g.mo72515h(this.f75813D, interfaceC15878j0, z10);
        } else {
            m72483T();
        }
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: i */
    public void mo72259i() throws IOException {
        m72486W();
        if (this.f75825P && !this.f75851y) {
            throw C17555d0.m85644a("Loading finished before preparation is complete.", null);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public int m72499i0(int i10, long j10) throws Throwable {
        if (m72502k0()) {
            return 0;
        }
        m72484U(i10);
        C13559y0 c13559y0 = this.f75848v[i10];
        int iM72569B = c13559y0.m72569B(j10, this.f75825P);
        c13559y0.m72591X(iM72569B);
        if (iM72569B == 0) {
            m72485V(i10);
        }
        return iM72569B;
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: j */
    public void mo72500j() {
        this.f75850x = true;
        this.f75845s.post(this.f75843q);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m72501j0() {
        b bVar = new b(this.f75827a, this.f75828b, this.f75841o, this, this.f75842p);
        if (this.f75851y) {
            C18598a.m90018g(m72481R());
            long j10 = this.f75813D;
            if (j10 != -9223372036854775807L && this.f75822M > j10) {
                this.f75825P = true;
                this.f75822M = -9223372036854775807L;
                return;
            }
            bVar.m72514j(((InterfaceC15878j0) C18598a.m90016e(this.f75812C)).mo72628b(this.f75822M).f84263a.f84269b, this.f75822M);
            for (C13559y0 c13559y0 : this.f75848v) {
                c13559y0.m72588U(this.f75822M);
            }
            this.f75822M = -9223372036854775807L;
        }
        this.f75824O = m72478O();
        this.f75840n.m75749n(bVar, this, this.f75830d.mo75733a(this.f75815F));
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: k */
    public C13527j1 mo72260k() {
        m72476L();
        return this.f75811B.f75872a;
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m72502k0() {
        return this.f75817H || m72481R();
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: l */
    public InterfaceC15888o0 mo72503l(int i10, int i11) {
        return m72493d0(new e(i10, false));
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: m */
    public void mo72261m(long j10, boolean z10) {
        if (this.f75810A) {
            return;
        }
        m72476L();
        if (m72481R()) {
            return;
        }
        boolean[] zArr = this.f75811B.f75874c;
        int length = this.f75848v.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f75848v[i10].m72602p(j10, z10, zArr[i10]);
        }
    }

    @Override // p321f3.C13559y0.d
    /* JADX INFO: renamed from: n */
    public void mo72504n(C1072a c1072a) {
        this.f75845s.post(this.f75843q);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: o */
    public long mo72262o(long j10, C20397c4 c20397c4) {
        m72476L();
        if (!this.f75812C.mo72629d()) {
            return 0L;
        }
        InterfaceC15878j0.a aVarMo72628b = this.f75812C.mo72628b(j10);
        return c20397c4.m96333a(j10, aVarMo72628b.f84263a.f84268a, aVarMo72628b.f84264b.f84268a);
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: p */
    public long mo72263p(InterfaceC14142y[] interfaceC14142yArr, boolean[] zArr, InterfaceC13561z0[] interfaceC13561z0Arr, boolean[] zArr2, long j10) {
        InterfaceC14142y interfaceC14142y;
        m72476L();
        f fVar = this.f75811B;
        C13527j1 c13527j1 = fVar.f75872a;
        boolean[] zArr3 = fVar.f75874c;
        int i10 = this.f75819J;
        int i11 = 0;
        for (int i12 = 0; i12 < interfaceC14142yArr.length; i12++) {
            InterfaceC13561z0 interfaceC13561z0 = interfaceC13561z0Arr[i12];
            if (interfaceC13561z0 != null && (interfaceC14142yArr[i12] == null || !zArr[i12])) {
                int i13 = ((d) interfaceC13561z0).f75868a;
                C18598a.m90018g(zArr3[i13]);
                this.f75819J--;
                zArr3[i13] = false;
                interfaceC13561z0Arr[i12] = null;
            }
        }
        boolean z10 = !this.f75816G ? j10 == 0 || this.f75810A : i10 != 0;
        for (int i14 = 0; i14 < interfaceC14142yArr.length; i14++) {
            if (interfaceC13561z0Arr[i14] == null && (interfaceC14142y = interfaceC14142yArr[i14]) != null) {
                C18598a.m90018g(interfaceC14142y.length() == 1);
                C18598a.m90018g(interfaceC14142y.mo74341b(0) == 0);
                int iM72398d = c13527j1.m72398d(interfaceC14142y.mo72415h());
                C18598a.m90018g(!zArr3[iM72398d]);
                this.f75819J++;
                zArr3[iM72398d] = true;
                this.f75818I = interfaceC14142y.mo72416k().f4710u | this.f75818I;
                interfaceC13561z0Arr[i14] = new d(iM72398d);
                zArr2[i14] = true;
                if (!z10) {
                    C13559y0 c13559y0 = this.f75848v[iM72398d];
                    z10 = (c13559y0.m72612z() == 0 || c13559y0.m72587T(j10, true)) ? false : true;
                }
            }
        }
        if (this.f75819J == 0) {
            this.f75823N = false;
            this.f75817H = false;
            this.f75818I = false;
            if (this.f75840n.m75744i()) {
                C13559y0[] c13559y0Arr = this.f75848v;
                int length = c13559y0Arr.length;
                while (i11 < length) {
                    c13559y0Arr[i11].m72603q();
                    i11++;
                }
                this.f75840n.m75741e();
            } else {
                this.f75825P = false;
                C13559y0[] c13559y0Arr2 = this.f75848v;
                int length2 = c13559y0Arr2.length;
                while (i11 < length2) {
                    c13559y0Arr2[i11].m72583P();
                    i11++;
                }
            }
        } else if (z10) {
            j10 = mo72257e(j10);
            while (i11 < interfaceC13561z0Arr.length) {
                if (interfaceC13561z0Arr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.f75816G = true;
        return j10;
    }

    @Override // p472m3.InterfaceC15893r
    /* JADX INFO: renamed from: u */
    public void mo72505u(final InterfaceC15878j0 interfaceC15878j0) {
        this.f75845s.post(new Runnable() { // from class: f3.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f75795a.m72498h0(interfaceC15878j0);
            }
        });
    }

    @Override // p321f3.InterfaceC13502b0
    /* JADX INFO: renamed from: v */
    public void mo72264v(InterfaceC13502b0.a aVar, long j10) {
        this.f75846t = aVar;
        if (this.f75838l == null) {
            this.f75842p.m90184f();
            m72501j0();
        } else {
            mo72503l(this.f75837k, 3).mo72592a(this.f75838l);
            m72498h0(new C15868e0(new long[]{0}, new long[]{0}, -9223372036854775807L));
            mo72500j();
            this.f75822M = j10;
        }
    }
}
