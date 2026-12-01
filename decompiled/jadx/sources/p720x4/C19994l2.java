package p720x4;

import android.graphics.Bitmap;
import android.os.Looper;
import android.view.Surface;
import androidx.media3.common.C1072a;
import com.jieli.component.audio.AudioConfig;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kg.AbstractC15348b0;
import kg.AbstractC15407z;
import p567q2.C17564i;
import p567q2.C17590w;
import p631t2.C18598a;
import p631t2.C18622m;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18631q0;
import p631t2.InterfaceC18634s;
import p692w2.C19652f;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.l2 */
/* JADX INFO: loaded from: classes.dex */
public final class C19994l2 implements InterfaceC19937a, InterfaceC19937a.c {

    /* JADX INFO: renamed from: E */
    public static final C1072a f99165E = new C1072a.b().m5489y0("audio/mp4a-latm").m5490z0(44100).m5458T(2).m5454P();

    /* JADX INFO: renamed from: F */
    public static final C1072a f99166F = new C1072a.b().m5453D0(1).m5472h0(1).m5489y0("image/raw").m5460V(C17564i.f89480i).m5454P();

    /* JADX INFO: renamed from: A */
    public volatile long f99167A;

    /* JADX INFO: renamed from: B */
    public volatile boolean f99168B;

    /* JADX INFO: renamed from: C */
    public volatile boolean f99169C;

    /* JADX INFO: renamed from: D */
    public volatile boolean f99170D;

    /* JADX INFO: renamed from: a */
    public final List<C20047z> f99171a;

    /* JADX INFO: renamed from: b */
    public final boolean f99172b;

    /* JADX INFO: renamed from: c */
    public final boolean f99173c;

    /* JADX INFO: renamed from: d */
    public final boolean f99174d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC19937a.b f99175e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC19937a.a f99176f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC19937a.c f99177g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC18634s f99178h;

    /* JADX INFO: renamed from: i */
    public final Map<Integer, e> f99179i;

    /* JADX INFO: renamed from: j */
    public final Map<Integer, InterfaceC19955d2> f99180j;

    /* JADX INFO: renamed from: k */
    public final AbstractC15407z.a<C20017r1.c> f99181k;

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f99182l;

    /* JADX INFO: renamed from: m */
    public final AtomicInteger f99183m;

    /* JADX INFO: renamed from: n */
    public boolean f99184n;

    /* JADX INFO: renamed from: o */
    public int f99185o;

    /* JADX INFO: renamed from: p */
    public InterfaceC19937a f99186p;

    /* JADX INFO: renamed from: q */
    public boolean f99187q;

    /* JADX INFO: renamed from: r */
    public boolean f99188r;

    /* JADX INFO: renamed from: s */
    public boolean f99189s;

    /* JADX INFO: renamed from: t */
    public int f99190t;

    /* JADX INFO: renamed from: u */
    public int f99191u;

    /* JADX INFO: renamed from: v */
    public C1072a f99192v;

    /* JADX INFO: renamed from: w */
    public C1072a f99193w;

    /* JADX INFO: renamed from: x */
    public volatile boolean f99194x;

    /* JADX INFO: renamed from: y */
    public volatile long f99195y;

    /* JADX INFO: renamed from: z */
    public volatile long f99196z;

    /* JADX INFO: renamed from: x4.l2$b */
    public static final class b implements InterfaceC18631q0 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18631q0 f99197a;

        /* JADX INFO: renamed from: b */
        public final long f99198b;

        /* JADX INFO: renamed from: c */
        public boolean f99199c;

        public b(InterfaceC18631q0 interfaceC18631q0, long j10) {
            this.f99197a = interfaceC18631q0;
            this.f99198b = j10;
        }

        @Override // p631t2.InterfaceC18631q0
        /* JADX INFO: renamed from: a */
        public InterfaceC18631q0 mo90185a() {
            return new b(this.f99197a.mo90185a(), this.f99198b);
        }

        @Override // p631t2.InterfaceC18631q0
        public boolean hasNext() {
            return !this.f99199c && this.f99197a.hasNext();
        }

        @Override // p631t2.InterfaceC18631q0
        public long next() {
            C18598a.m90018g(hasNext());
            long next = this.f99197a.next();
            if (this.f99198b <= next) {
                this.f99199c = true;
            }
            return next;
        }
    }

    /* JADX INFO: renamed from: x4.l2$c */
    public final class c implements InterfaceC19937a.b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19937a.b f99200a;

        public c(InterfaceC19937a.b bVar) {
            this.f99200a = bVar;
        }

        @Override // p720x4.InterfaceC19937a.b
        /* JADX INFO: renamed from: a */
        public InterfaceC19937a mo94570a(C20047z c20047z, Looper looper, InterfaceC19937a.c cVar, InterfaceC19937a.a aVar) {
            return c20047z.m95151c() ? new d(c20047z.f99526e) : this.f99200a.mo94570a(c20047z, looper, cVar, aVar);
        }
    }

    /* JADX INFO: renamed from: x4.l2$d */
    public final class d implements InterfaceC19937a {

        /* JADX INFO: renamed from: a */
        public final long f99202a;

        /* JADX INFO: renamed from: b */
        public final boolean f99203b;

        /* JADX INFO: renamed from: c */
        public final boolean f99204c;

        /* JADX INFO: renamed from: d */
        public final C1072a f99205d;

        /* JADX INFO: renamed from: e */
        public final C1072a f99206e;

        /* JADX INFO: renamed from: f */
        public boolean f99207f;

        /* JADX INFO: renamed from: g */
        public boolean f99208g;

        public d(long j10) {
            this.f99202a = j10;
            boolean z10 = true;
            boolean z11 = C19994l2.this.f99169C || C19994l2.this.f99173c;
            this.f99203b = z11;
            boolean z12 = C19994l2.this.f99170D || C19994l2.this.f99174d;
            this.f99204c = z12;
            if (!z11 && !z12) {
                z10 = false;
            }
            C18598a.m90018g(z10);
            this.f99205d = new C1072a.b().m5489y0("audio/raw").m5454P();
            this.f99206e = new C1072a.b().m5489y0("audio/raw").m5490z0(44100).m5458T(2).m5483s0(2).m5454P();
        }

        /* JADX INFO: renamed from: b */
        public final void m94925b() {
            boolean z10 = false;
            boolean z11 = true;
            boolean z12 = this.f99203b && !this.f99207f;
            boolean z13 = this.f99204c && !this.f99208g;
            C18598a.m90018g(z12 || z13);
            if (z12) {
                try {
                    e eVarMo94571a = C19994l2.this.mo94571a(this.f99206e);
                    if (eVarMo94571a == null) {
                        z10 = true;
                    } else {
                        eVarMo94571a.m94928j();
                        this.f99207f = true;
                    }
                } catch (RuntimeException e10) {
                    C19994l2.this.mo94575f(C20013q1.m95009a(e10, 1000));
                    return;
                } catch (C20013q1 e11) {
                    C19994l2.this.mo94575f(e11);
                    return;
                }
            }
            if (!z13) {
                z11 = z10;
            } else if (C19994l2.this.mo94571a(C19994l2.f99166F) != null) {
                C19994l2.this.m94919O(C19994l2.m94896M());
                this.f99208g = true;
                z11 = z10;
            }
            if (z11) {
                C19994l2.this.f99178h.postDelayed(new Runnable() { // from class: x4.m2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f99237a.m94925b();
                    }
                }, 10L);
            }
        }

        @Override // p720x4.InterfaceC19937a
        /* JADX INFO: renamed from: d */
        public int mo94568d(C19960e2 c19960e2) {
            boolean z10 = this.f99203b && !this.f99207f;
            boolean z11 = this.f99204c && !this.f99208g;
            if (z10 && z11) {
                c19960e2.f99006a = 0;
                return 2;
            }
            if (z10 || z11) {
                c19960e2.f99006a = 50;
                return 2;
            }
            c19960e2.f99006a = 99;
            return 2;
        }

        @Override // p720x4.InterfaceC19937a
        /* JADX INFO: renamed from: g */
        public AbstractC15348b0<Integer, String> mo94569g() {
            return AbstractC15348b0.m79337p();
        }

        @Override // p720x4.InterfaceC19937a
        public void release() {
        }

        @Override // p720x4.InterfaceC19937a
        public void start() {
            C19994l2.this.mo94574e(this.f99202a);
            C19994l2.this.mo94573c((this.f99203b && this.f99204c) ? 2 : 1);
            if (this.f99203b) {
                C19994l2.this.mo94572b(this.f99205d, 2);
            }
            if (this.f99204c) {
                C19994l2.this.mo94572b(C19994l2.f99166F, 2);
            }
            m94925b();
        }
    }

    /* JADX INFO: renamed from: x4.l2$e */
    public final class e implements InterfaceC19965f2 {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19965f2 f99210a;

        /* JADX INFO: renamed from: b */
        public final int f99211b;

        /* JADX INFO: renamed from: c */
        public long f99212c;

        /* JADX INFO: renamed from: d */
        public boolean f99213d;

        /* JADX INFO: renamed from: e */
        public boolean f99214e;

        public e(InterfaceC19965f2 interfaceC19965f2, int i10) {
            this.f99210a = interfaceC19965f2;
            this.f99211b = i10;
        }

        /* JADX INFO: renamed from: e */
        public static /* synthetic */ void m94926e(e eVar) {
            eVar.getClass();
            try {
                if (C19994l2.this.f99194x) {
                    return;
                }
                C19994l2.this.m94916K();
                eVar.f99212c += C19994l2.this.f99196z;
                C19994l2.this.f99186p.release();
                C19994l2.this.f99184n = false;
                C19994l2.m94906q(C19994l2.this);
                if (C19994l2.this.f99185o == C19994l2.this.f99171a.size()) {
                    C19994l2.this.f99185o = 0;
                    C19994l2.m94908s(C19994l2.this);
                }
                C20047z c20047z = (C20047z) C19994l2.this.f99171a.get(C19994l2.this.f99185o);
                C19994l2 c19994l2 = C19994l2.this;
                InterfaceC19937a.b bVar = c19994l2.f99175e;
                Looper looper = (Looper) C18598a.m90016e(Looper.myLooper());
                C19994l2 c19994l3 = C19994l2.this;
                c19994l2.f99186p = bVar.mo94570a(c20047z, looper, c19994l3, c19994l3.f99176f);
                C19994l2.this.f99186p.start();
            } catch (RuntimeException e10) {
                C19994l2.this.mo94575f(C20013q1.m95009a(e10, 1000));
            }
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: a */
        public boolean mo94702a() {
            C19652f c19652f = (C19652f) C18598a.m90020i(this.f99210a.mo94703f());
            long j10 = this.f99212c + c19652f.f98247f;
            if (C19994l2.this.f99172b && (j10 >= C19994l2.this.f99167A || this.f99213d)) {
                if (C19994l2.this.f99168B && !this.f99213d) {
                    ((ByteBuffer) C18598a.m90016e(c19652f.f98245d)).limit(0);
                    c19652f.m94049r(4);
                    C18598a.m90018g(this.f99210a.mo94702a());
                    this.f99213d = true;
                    C19994l2.this.f99183m.decrementAndGet();
                }
                return false;
            }
            if (c19652f.m94044l()) {
                C19994l2.this.f99183m.decrementAndGet();
                if (!C19994l2.this.m94920P() || C19994l2.this.f99172b) {
                    if (this.f99211b == 1 && !C19994l2.this.f99172b && C19994l2.this.f99188r) {
                        C18598a.m90018g(this.f99210a.mo94702a());
                    } else {
                        c19652f.mo9047f();
                        c19652f.f98247f = 0L;
                    }
                    if (C19994l2.this.f99183m.get() == 0) {
                        m94929k();
                    }
                    return true;
                }
            }
            C18598a.m90018g(this.f99210a.mo94702a());
            return true;
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: b */
        public int mo94757b(Bitmap bitmap, InterfaceC18631q0 interfaceC18631q0) {
            if (C19994l2.this.f99172b) {
                long j10 = -9223372036854775807L;
                while (interfaceC18631q0.hasNext()) {
                    long next = interfaceC18631q0.next();
                    if (this.f99212c + next > C19994l2.this.f99167A) {
                        if (!C19994l2.this.f99168B) {
                            return 2;
                        }
                        if (j10 != -9223372036854775807L) {
                            b bVar = new b(interfaceC18631q0.mo90185a(), j10);
                            this.f99214e = true;
                            interfaceC18631q0 = bVar;
                            break;
                        }
                        if (this.f99214e) {
                            return 2;
                        }
                        this.f99214e = true;
                        mo94760g();
                        return 3;
                    }
                    j10 = next;
                }
            }
            return this.f99210a.mo94757b(bitmap, interfaceC18631q0.mo90185a());
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: c */
        public int mo94758c() {
            return this.f99210a.mo94758c();
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: d */
        public Surface mo94759d() {
            return this.f99210a.mo94759d();
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: f */
        public C19652f mo94703f() {
            return this.f99210a.mo94703f();
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: g */
        public void mo94760g() {
            C19994l2.this.f99183m.decrementAndGet();
            if (C19994l2.this.f99172b ? this.f99214e : C19994l2.this.m94920P()) {
                this.f99210a.mo94760g();
            } else if (C19994l2.this.f99183m.get() == 0) {
                m94929k();
            }
        }

        @Override // p720x4.InterfaceC19965f2
        /* JADX INFO: renamed from: h */
        public boolean mo94761h(long j10) {
            long j11 = this.f99212c + j10;
            if (!C19994l2.this.f99172b || j11 < C19994l2.this.f99167A) {
                return this.f99210a.mo94761h(j10);
            }
            if (!C19994l2.this.f99168B || this.f99214e) {
                return false;
            }
            this.f99214e = true;
            mo94760g();
            return false;
        }

        /* JADX INFO: renamed from: j */
        public final void m94928j() {
            if (C19994l2.this.f99183m.decrementAndGet() != 0 || C19994l2.this.m94920P()) {
                return;
            }
            m94929k();
        }

        /* JADX INFO: renamed from: k */
        public final void m94929k() {
            C19994l2.this.f99178h.mo90197g(new Runnable() { // from class: x4.n2
                @Override // java.lang.Runnable
                public final void run() {
                    C19994l2.e.m94926e(this.f99269a);
                }
            });
        }
    }

    public C19994l2(C19938a0 c19938a0, InterfaceC19937a.b bVar, InterfaceC19937a.a aVar, InterfaceC19937a.c cVar, InterfaceC18614i interfaceC18614i, Looper looper) {
        AbstractC15407z<C20047z> abstractC15407z = c19938a0.f98846a;
        this.f99171a = abstractC15407z;
        this.f99172b = c19938a0.f98847b;
        this.f99173c = c19938a0.f98848c;
        this.f99174d = c19938a0.f98849d;
        c cVar2 = new c(bVar);
        this.f99175e = cVar2;
        this.f99176f = aVar;
        this.f99177g = cVar;
        this.f99178h = interfaceC18614i.mo90080d(looper, null);
        this.f99179i = new HashMap();
        this.f99180j = new HashMap();
        this.f99181k = new AbstractC15407z.a<>();
        this.f99182l = new AtomicInteger();
        this.f99183m = new AtomicInteger();
        this.f99184n = true;
        this.f99186p = cVar2.mo94570a(abstractC15407z.get(0), looper, this, aVar);
    }

    /* JADX INFO: renamed from: M */
    public static Bitmap m94896M() {
        return Bitmap.createBitmap(new int[]{-16777216}, 1, 1, Bitmap.Config.ARGB_8888);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m94898i(C19994l2 c19994l2) {
        c19994l2.getClass();
        c19994l2.m94919O(m94896M());
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ int m94906q(C19994l2 c19994l2) {
        int i10 = c19994l2.f99185o;
        c19994l2.f99185o = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ int m94908s(C19994l2 c19994l2) {
        int i10 = c19994l2.f99190t;
        c19994l2.f99190t = i10 + 1;
        return i10;
    }

    /* JADX INFO: renamed from: K */
    public final void m94916K() {
        int size = this.f99190t * this.f99171a.size();
        int i10 = this.f99185o;
        if (size + i10 >= this.f99191u) {
            C17590w c17590w = this.f99171a.get(i10).f99522a;
            AbstractC15348b0<Integer, String> abstractC15348b0Mo94569g = mo94569g();
            this.f99181k.mo79454a(new C20017r1.c(c17590w, this.f99195y, this.f99192v, this.f99193w, abstractC15348b0Mo94569g.get(1), abstractC15348b0Mo94569g.get(2)));
            this.f99191u++;
        }
    }

    /* JADX INFO: renamed from: L */
    public void m94917L(InterfaceC19955d2 interfaceC19955d2, int i10) {
        C18598a.m90012a(i10 == 1 || i10 == 2);
        C18598a.m90012a(this.f99180j.get(Integer.valueOf(i10)) == null);
        this.f99180j.put(Integer.valueOf(i10), interfaceC19955d2);
    }

    /* JADX INFO: renamed from: N */
    public AbstractC15407z<C20017r1.c> m94918N() {
        m94916K();
        return this.f99181k.m79747m();
    }

    /* JADX INFO: renamed from: O */
    public final void m94919O(final Bitmap bitmap) {
        e eVar = (e) C18598a.m90016e(this.f99179i.get(2));
        if (eVar.mo94757b(bitmap, new C18622m(this.f99195y, 30.0f)) != 1) {
            this.f99178h.postDelayed(new Runnable() { // from class: x4.j2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f99138a.m94919O(bitmap);
                }
            }, 10L);
        } else {
            eVar.mo94760g();
        }
    }

    /* JADX INFO: renamed from: P */
    public final boolean m94920P() {
        return this.f99185o == this.f99171a.size() - 1;
    }

    /* JADX INFO: renamed from: Q */
    public final void m94921Q(int i10, C1072a c1072a) {
        InterfaceC19955d2 interfaceC19955d2 = this.f99180j.get(Integer.valueOf(i10));
        if (interfaceC19955d2 == null) {
            return;
        }
        C20047z c20047z = this.f99171a.get(this.f99185o);
        long j10 = (i10 == 1 && this.f99172b && this.f99188r) ? -9223372036854775807L : this.f99195y;
        if (c20047z.m95151c() && i10 == 1) {
            c1072a = null;
        }
        interfaceC19955d2.mo94668e(c20047z, j10, c1072a, m94920P());
    }

    @Override // p720x4.InterfaceC19937a.c
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public e mo94571a(C1072a c1072a) throws C20013q1 {
        e eVar;
        int iM94736g = C19961e3.m94736g(c1072a.f4704o);
        C19874l.m94510f("AssetLoader", "OutputFormat", -9223372036854775807L, "%s:%s", C18643w0.m90437n0(iM94736g), c1072a);
        if (this.f99184n) {
            if (iM94736g == 2) {
                this.f99170D = true;
            } else {
                this.f99169C = true;
            }
            InterfaceC19965f2 interfaceC19965f2Mo94571a = this.f99177g.mo94571a(c1072a);
            if (interfaceC19965f2Mo94571a == null) {
                return null;
            }
            eVar = new e(interfaceC19965f2Mo94571a, iM94736g);
            this.f99179i.put(Integer.valueOf(iM94736g), eVar);
            if (this.f99182l.get() == 1) {
                if (this.f99173c && iM94736g == 2) {
                    this.f99179i.put(1, new e((InterfaceC19965f2) C18598a.m90020i(this.f99177g.mo94571a(f99165E.m5405b().m5489y0("audio/raw").m5483s0(2).m5454P())), 1));
                } else if (this.f99174d && iM94736g == 1) {
                    this.f99179i.put(2, new e((InterfaceC19965f2) C18598a.m90020i(this.f99177g.mo94571a(f99166F)), 2));
                }
            }
        } else {
            eVar = (e) C18598a.m90021j(this.f99179i.get(Integer.valueOf(iM94736g)), iM94736g == 1 ? "The preceding MediaItem does not contain any audio track. If the sequence starts with an item without audio track (like images), followed by items with audio tracks, then EditedMediaItemSequence.Builder.experimentalSetForceAudioTrack() needs to be set to true." : "The preceding MediaItem does not contain any video track. If the sequence starts with an item without video track (audio only), followed by items with video tracks, then EditedMediaItemSequence.Builder.experimentalSetForceVideoTrack() needs to be set to true.");
        }
        m94921Q(iM94736g, c1072a);
        if (this.f99182l.get() == 1 && this.f99179i.size() == 2) {
            if (iM94736g == 1) {
                m94921Q(2, f99166F);
                this.f99183m.incrementAndGet();
                this.f99178h.mo90197g(new Runnable() { // from class: x4.k2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C19994l2.m94898i(this.f99145a);
                    }
                });
                return eVar;
            }
            m94921Q(1, null);
        }
        return eVar;
    }

    /* JADX INFO: renamed from: S */
    public void m94923S(long j10, boolean z10) {
        this.f99167A = j10;
        this.f99168B = z10;
    }

    @Override // p720x4.InterfaceC19937a.c
    /* JADX INFO: renamed from: b */
    public boolean mo94572b(C1072a c1072a, int i10) {
        boolean z10;
        boolean z11;
        boolean z12 = C19961e3.m94736g(c1072a.f4704o) == 1;
        C19874l.m94510f("AssetLoader", "InputFormat", -9223372036854775807L, "%s:%s", z12 ? AudioConfig.DIR_AUDIO : "video", c1072a);
        if (z12) {
            this.f99192v = c1072a;
        } else {
            this.f99193w = c1072a;
        }
        if (!this.f99184n) {
            boolean z13 = z12 ? this.f99188r : this.f99189s;
            if (z13) {
                C18598a.m90012a((i10 & 2) != 0);
                return z13;
            }
            C18598a.m90012a((i10 & 1) != 0);
            return z13;
        }
        if (this.f99182l.get() == 1) {
            boolean z14 = this.f99173c && !z12;
            if (this.f99174d && z12) {
                z11 = true;
                z10 = z14;
            } else {
                z11 = false;
                z10 = z14;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        if (!this.f99187q) {
            this.f99177g.mo94573c(this.f99182l.get() + ((z10 || z11) ? 1 : 0));
            this.f99187q = true;
        }
        boolean zMo94572b = this.f99177g.mo94572b(c1072a, i10);
        if (z12) {
            this.f99188r = zMo94572b;
        } else {
            this.f99189s = zMo94572b;
        }
        if (z10) {
            this.f99177g.mo94572b(f99165E, 2);
            this.f99188r = true;
        }
        if (z11) {
            this.f99177g.mo94572b(f99166F, 2);
            this.f99189s = true;
        }
        return zMo94572b;
    }

    @Override // p720x4.InterfaceC19937a.c
    /* JADX INFO: renamed from: c */
    public void mo94573c(int i10) {
        this.f99182l.set(i10);
        this.f99183m.set(i10);
    }

    @Override // p720x4.InterfaceC19937a
    /* JADX INFO: renamed from: d */
    public int mo94568d(C19960e2 c19960e2) {
        if (this.f99172b) {
            return 3;
        }
        int iMo94568d = this.f99186p.mo94568d(c19960e2);
        int size = this.f99171a.size();
        if (size == 1 || iMo94568d == 0) {
            return iMo94568d;
        }
        int iM90385R0 = C18643w0.m90385R0(this.f99185o, size);
        if (iMo94568d == 2) {
            iM90385R0 += c19960e2.f99006a / size;
        }
        c19960e2.f99006a = iM90385R0;
        return 2;
    }

    @Override // p720x4.InterfaceC19937a.c
    /* JADX INFO: renamed from: e */
    public void mo94574e(long j10) {
        C18598a.m90013b(j10 != -9223372036854775807L || m94920P(), "Could not retrieve required duration for EditedMediaItem " + this.f99185o);
        this.f99196z = this.f99171a.get(this.f99185o).m95150b(j10);
        this.f99195y = j10;
        if (this.f99171a.size() != 1 || this.f99172b) {
            return;
        }
        this.f99177g.mo94574e(this.f99196z);
    }

    @Override // p720x4.InterfaceC19937a.c
    /* JADX INFO: renamed from: f */
    public void mo94575f(C20013q1 c20013q1) {
        this.f99177g.mo94575f(c20013q1);
    }

    @Override // p720x4.InterfaceC19937a
    /* JADX INFO: renamed from: g */
    public AbstractC15348b0<Integer, String> mo94569g() {
        return this.f99186p.mo94569g();
    }

    @Override // p720x4.InterfaceC19937a
    public void release() {
        this.f99186p.release();
        this.f99194x = true;
    }

    @Override // p720x4.InterfaceC19937a
    public void start() {
        this.f99186p.start();
        if (this.f99171a.size() > 1 || this.f99172b) {
            this.f99177g.mo94574e(-9223372036854775807L);
        }
    }
}
