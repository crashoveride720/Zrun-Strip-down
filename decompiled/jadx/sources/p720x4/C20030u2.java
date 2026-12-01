package p720x4;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Looper;
import androidx.media3.common.C1072a;
import androidx.media3.effect.DefaultVideoFrameProcessor;
import com.umeng.analytics.pro.C11759a0;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import kg.AbstractC15407z;
import p428k3.ExecutorC15217n;
import p518og.C16844h;
import p518og.InterfaceC16843g;
import p518og.InterfaceFutureC16850n;
import p567q2.C17549a0;
import p567q2.C17578p;
import p567q2.C17590w;
import p567q2.C17591x;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17574n;
import p567q2.InterfaceC17583r0;
import p593r2.InterfaceC17979g;
import p614rp.C18248r0;
import p631t2.C18598a;
import p631t2.C18640v;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;
import p694w4.InterfaceC19658b;
import p718x2.C19874l;

/* JADX INFO: renamed from: x4.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20030u2 {

    /* JADX INFO: renamed from: M */
    public static final long f99404M;

    /* JADX INFO: renamed from: A */
    public C19941a3 f99405A;

    /* JADX INFO: renamed from: B */
    public C19950c2 f99406B;

    /* JADX INFO: renamed from: C */
    public C19991l f99407C;

    /* JADX INFO: renamed from: D */
    public String f99408D;

    /* JADX INFO: renamed from: E */
    public String f99409E;

    /* JADX INFO: renamed from: F */
    public int f99410F;

    /* JADX INFO: renamed from: G */
    public C19966f3.c f99411G;

    /* JADX INFO: renamed from: H */
    public InterfaceFutureC16850n<C19966f3.c> f99412H;

    /* JADX INFO: renamed from: I */
    public C19939a1 f99413I;

    /* JADX INFO: renamed from: J */
    public InterfaceFutureC16850n<Void> f99414J;

    /* JADX INFO: renamed from: K */
    public C19945b2 f99415K;

    /* JADX INFO: renamed from: L */
    public C19986j3 f99416L;

    /* JADX INFO: renamed from: a */
    public final Context f99417a;

    /* JADX INFO: renamed from: b */
    public final C20010p2 f99418b;

    /* JADX INFO: renamed from: c */
    public final AbstractC15407z<InterfaceC17979g> f99419c;

    /* JADX INFO: renamed from: d */
    public final AbstractC15407z<InterfaceC17574n> f99420d;

    /* JADX INFO: renamed from: e */
    public final boolean f99421e;

    /* JADX INFO: renamed from: f */
    public final boolean f99422f;

    /* JADX INFO: renamed from: g */
    public final boolean f99423g;

    /* JADX INFO: renamed from: h */
    public final boolean f99424h;

    /* JADX INFO: renamed from: i */
    public final AbstractC15407z<Integer> f99425i;

    /* JADX INFO: renamed from: j */
    public final boolean f99426j;

    /* JADX INFO: renamed from: k */
    public final boolean f99427k;

    /* JADX INFO: renamed from: l */
    public final long f99428l;

    /* JADX INFO: renamed from: m */
    public final int f99429m;

    /* JADX INFO: renamed from: n */
    public final C18640v<e> f99430n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC19937a.b f99431o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC19957e.a f99432p;

    /* JADX INFO: renamed from: q */
    public final InterfaceC17583r0.b f99433q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC19977i.b f99434r;

    /* JADX INFO: renamed from: s */
    public final InterfaceC19658b.a f99435s;

    /* JADX INFO: renamed from: t */
    public final Looper f99436t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC17570l f99437u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC18614i f99438v;

    /* JADX INFO: renamed from: w */
    public final InterfaceC18634s f99439w;

    /* JADX INFO: renamed from: x */
    public final d f99440x;

    /* JADX INFO: renamed from: y */
    public final C20017r1.b f99441y;

    /* JADX INFO: renamed from: z */
    public final C19939a1.c.a f99442z;

    /* JADX INFO: renamed from: x4.u2$a */
    public class a implements InterfaceC16843g<Void> {
        public a() {
        }

        @Override // p518og.InterfaceC16843g
        /* JADX INFO: renamed from: a */
        public void mo72458a(Throwable th2) {
            C20030u2.this.m95085P(C20013q1.m95013e(new IOException("Copy output task failed for the resumed export", th2)));
        }

        @Override // p518og.InterfaceC16843g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r10) {
            C20030u2.this.m95086Q();
        }
    }

    /* JADX INFO: renamed from: x4.u2$b */
    public class b implements InterfaceC16843g<C19945b2> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f99444a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ long f99445b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C20047z f99446c;

        public b(long j10, long j11, C20047z c20047z) {
            this.f99444a = j10;
            this.f99445b = j11;
            this.f99446c = c20047z;
        }

        @Override // p518og.InterfaceC16843g
        /* JADX INFO: renamed from: a */
        public void mo72458a(Throwable th2) {
            C20030u2.this.f99441y.m95030n(5);
            C20030u2.this.m95088S();
        }

        @Override // p518og.InterfaceC16843g
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(C19945b2 c19945b2) {
            C1072a c1072a;
            int i10;
            long j10 = c19945b2.f98932d;
            if (j10 == -9223372036854775807L) {
                C20030u2.this.f99441y.m95030n(4);
                C20030u2.this.m95088S();
                return;
            }
            if (j10 != Long.MIN_VALUE) {
                long j11 = this.f99444a;
                if (j11 == Long.MIN_VALUE || j11 >= j10) {
                    C1072a c1072a2 = c19945b2.f98935g;
                    long jM90391U0 = (c1072a2 == null || (i10 = c1072a2.f4680H) == -1) ? 0L : C18643w0.m90391U0(1024L, i10);
                    long j12 = c19945b2.f98932d;
                    if (j12 == c19945b2.f98931c) {
                        C20030u2 c20030u2 = C20030u2.this;
                        c20030u2.f99407C = C19966f3.m94763b(c20030u2.f99407C, this.f99445b, this.f99444a, c19945b2.f98929a, true, false);
                        C20030u2.this.f99441y.m95030n(2);
                        C20030u2.this.m95088S();
                        return;
                    }
                    if (j12 - this.f99445b <= jM90391U0 || c19945b2.f98933e) {
                        C20030u2 c20030u3 = C20030u2.this;
                        c20030u3.f99407C = C19966f3.m94763b(c20030u3.f99407C, c19945b2.f98932d, this.f99444a, c19945b2.f98929a, true, false);
                        C20030u2.this.f99441y.m95030n(2);
                        C20030u2.this.m95088S();
                        return;
                    }
                    C20030u2.this.f99406B = new C19950c2((String) C18598a.m90016e(C20030u2.this.f99408D), C20030u2.this.f99435s, C20030u2.this.f99440x, 1, false, c19945b2.f98934f, false);
                    if (C19961e3.m94742m((C1072a) C18598a.m90016e(c19945b2.f98934f), C20030u2.this.f99407C, 0, C20030u2.this.f99418b, C20030u2.this.f99434r, C20030u2.this.f99406B) || ((c1072a = c19945b2.f98935g) != null && C19961e3.m94741l(c1072a, C20030u2.this.f99407C, 0, C20030u2.this.f99418b, C20030u2.this.f99434r, C20030u2.this.f99406B))) {
                        C20030u2.this.f99406B = null;
                        C20030u2.this.f99441y.m95030n(3);
                        C20030u2.this.m95088S();
                        return;
                    } else {
                        C20030u2.this.f99415K = c19945b2;
                        C19961e3.m94740k(C20030u2.this.f99406B, this.f99446c.f99528g.f99018b, (C1072a) C18598a.m90016e(c19945b2.f98934f));
                        C19991l c19991lM94763b = C19966f3.m94763b(C20030u2.this.f99407C, this.f99445b, c19945b2.f98932d, c19945b2.f98929a, false, true);
                        C20030u2 c20030u4 = C20030u2.this;
                        c20030u4.m95095Z(c19991lM94763b, (C19950c2) C18598a.m90016e(c20030u4.f99406B), C20030u2.this.f99440x, 0L, false);
                        return;
                    }
                }
            }
            C20030u2.this.f99441y.m95030n(2);
            C20030u2.this.m95088S();
        }
    }

    /* JADX INFO: renamed from: x4.u2$c */
    public static final class c {

        /* JADX INFO: renamed from: z */
        public static final AbstractC15407z<Integer> f99448z = AbstractC15407z.m79723G(0, 90, 180, 270);

        /* JADX INFO: renamed from: a */
        public final Context f99449a;

        /* JADX INFO: renamed from: b */
        public String f99450b;

        /* JADX INFO: renamed from: c */
        public String f99451c;

        /* JADX INFO: renamed from: d */
        public C20010p2 f99452d;

        /* JADX INFO: renamed from: e */
        public final AbstractC15407z<InterfaceC17979g> f99453e;

        /* JADX INFO: renamed from: f */
        public final AbstractC15407z<InterfaceC17574n> f99454f;

        /* JADX INFO: renamed from: g */
        public boolean f99455g;

        /* JADX INFO: renamed from: h */
        public boolean f99456h;

        /* JADX INFO: renamed from: i */
        public boolean f99457i;

        /* JADX INFO: renamed from: j */
        public boolean f99458j;

        /* JADX INFO: renamed from: k */
        public AbstractC15407z<Integer> f99459k;

        /* JADX INFO: renamed from: l */
        public boolean f99460l;

        /* JADX INFO: renamed from: m */
        public boolean f99461m;

        /* JADX INFO: renamed from: n */
        public long f99462n;

        /* JADX INFO: renamed from: o */
        public int f99463o;

        /* JADX INFO: renamed from: p */
        public C18640v<e> f99464p;

        /* JADX INFO: renamed from: q */
        public InterfaceC19937a.b f99465q;

        /* JADX INFO: renamed from: r */
        public InterfaceC19957e.a f99466r;

        /* JADX INFO: renamed from: s */
        public InterfaceC17583r0.b f99467s;

        /* JADX INFO: renamed from: t */
        public InterfaceC19977i.b f99468t;

        /* JADX INFO: renamed from: u */
        public InterfaceC19658b.a f99469u;

        /* JADX INFO: renamed from: v */
        public Looper f99470v;

        /* JADX INFO: renamed from: w */
        public InterfaceC17570l f99471w;

        /* JADX INFO: renamed from: x */
        public InterfaceC18614i f99472x;

        /* JADX INFO: renamed from: y */
        public C19939a1.c.a f99473y;

        public c(Context context) {
            Context applicationContext = context.getApplicationContext();
            this.f99449a = applicationContext;
            this.f99462n = C20030u2.f99404M;
            this.f99463o = -1;
            this.f99453e = AbstractC15407z.m79719C();
            this.f99454f = AbstractC15407z.m79719C();
            this.f99466r = new C19999n.b();
            this.f99467s = new DefaultVideoFrameProcessor.Factory.Builder().build();
            this.f99468t = new C20039x.b(applicationContext).m95144h();
            this.f99469u = new C20043y.b();
            Looper looperM90386S = C18643w0.m90386S();
            this.f99470v = looperM90386S;
            this.f99471w = InterfaceC17570l.f89553a;
            InterfaceC18614i interfaceC18614i = InterfaceC18614i.f94451a;
            this.f99472x = interfaceC18614i;
            this.f99464p = new C18640v<>(looperM90386S, interfaceC18614i, new C18640v.b() { // from class: x4.v2
                @Override // p631t2.C18640v.b
                /* JADX INFO: renamed from: a */
                public final void mo90332a(Object obj, C17578p c17578p) {
                    C20030u2.c.m95099a((C20030u2.e) obj, c17578p);
                }
            });
            if (Build.VERSION.SDK_INT >= 35) {
                this.f99461m = true;
                this.f99473y = new C19939a1.b.a(context);
            }
            this.f99459k = f99448z;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m95099a(e eVar, C17578p c17578p) {
        }

        /* JADX INFO: renamed from: b */
        public c m95100b(e eVar) {
            this.f99464p.m90323c(eVar);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public C20030u2 m95101c() {
            C20010p2 c20010p2 = this.f99452d;
            C20010p2.b bVar = c20010p2 == null ? new C20010p2.b() : c20010p2.m94979a();
            String str = this.f99450b;
            if (str != null) {
                bVar.m94981b(str);
            }
            String str2 = this.f99451c;
            if (str2 != null) {
                bVar.m94984e(str2);
            }
            C20010p2 c20010p2M94980a = bVar.m94980a();
            this.f99452d = c20010p2M94980a;
            String str3 = c20010p2M94980a.f99311b;
            if (str3 != null) {
                m95102d(str3);
            }
            String str4 = this.f99452d.f99312c;
            if (str4 != null) {
                m95102d(str4);
            }
            C18598a.m90019h(!this.f99458j || this.f99469u.m94080b(), String.format("Muxer.Factory %s does not support writing negative timestamps to an edit list.", this.f99469u));
            return new C20030u2(this.f99449a, this.f99452d, this.f99453e, this.f99454f, this.f99455g, this.f99456h, this.f99457i, this.f99458j, this.f99459k, this.f99460l, this.f99461m, this.f99462n, this.f99463o, this.f99464p, this.f99465q, this.f99466r, this.f99467s, this.f99468t, this.f99469u, this.f99470v, this.f99471w, this.f99472x, this.f99473y, null);
        }

        /* JADX INFO: renamed from: d */
        public final void m95102d(String str) {
            C18598a.m90019h(this.f99469u.mo94079a(C17549a0.m85621j(str)).contains(str), "Unsupported sample MIME type " + str);
        }

        /* JADX INFO: renamed from: e */
        public c m95103e(InterfaceC19977i.b bVar) {
            this.f99468t = bVar;
            return this;
        }
    }

    /* JADX INFO: renamed from: x4.u2$e */
    public interface e {
        default void onCompleted(C19991l c19991l, C20017r1 c20017r1) {
        }

        default void onError(C19991l c19991l, C20017r1 c20017r1, C20013q1 c20013q1) {
        }

        default void onFallbackApplied(C19991l c19991l, C20010p2 c20010p2, C20010p2 c20010p3) {
        }
    }

    static {
        C17591x.m85906a("media3.transformer");
        f99404M = C18643w0.m90353B0() ? 25000L : 10000L;
    }

    public C20030u2(Context context, C20010p2 c20010p2, AbstractC15407z<InterfaceC17979g> abstractC15407z, AbstractC15407z<InterfaceC17574n> abstractC15407z2, boolean z10, boolean z11, boolean z12, boolean z13, AbstractC15407z<Integer> abstractC15407z3, boolean z14, boolean z15, long j10, int i10, C18640v<e> c18640v, InterfaceC19937a.b bVar, InterfaceC19957e.a aVar, InterfaceC17583r0.b bVar2, InterfaceC19977i.b bVar3, InterfaceC19658b.a aVar2, Looper looper, InterfaceC17570l interfaceC17570l, InterfaceC18614i interfaceC18614i, C19939a1.c.a aVar3) {
        C18598a.m90019h((z10 && z11) ? false : true, "Audio and video cannot both be removed.");
        this.f99417a = context;
        this.f99418b = c20010p2;
        this.f99419c = abstractC15407z;
        this.f99420d = abstractC15407z2;
        this.f99421e = z10;
        this.f99422f = z11;
        this.f99423g = z12;
        this.f99424h = z13;
        this.f99425i = abstractC15407z3;
        this.f99426j = z14;
        this.f99427k = z15;
        this.f99428l = j10;
        this.f99429m = i10;
        this.f99430n = c18640v;
        this.f99431o = bVar;
        this.f99432p = aVar;
        this.f99433q = bVar2;
        this.f99434r = bVar3;
        this.f99435s = aVar2;
        this.f99436t = looper;
        this.f99437u = interfaceC17570l;
        this.f99438v = interfaceC18614i;
        this.f99442z = aVar3;
        this.f99410F = 0;
        this.f99439w = interfaceC18614i.mo90080d(looper, null);
        this.f99440x = new d(this, null);
        this.f99441y = new C20017r1.b();
    }

    /* JADX INFO: renamed from: D */
    public final boolean m95073D() {
        return Build.VERSION.SDK_INT >= 35 && this.f99427k;
    }

    /* JADX INFO: renamed from: E */
    public void m95074E() {
        m95096a0();
        C19941a3 c19941a3 = this.f99405A;
        if (c19941a3 == null) {
            m95084O();
            return;
        }
        try {
            c19941a3.m94638w();
            C19960e2 c19960e2 = new C19960e2();
            int iM95076G = m95076G(c19960e2);
            this.f99405A = null;
            if (m95073D()) {
                ((C19939a1) C18598a.m90016e(this.f99413I)).m94591g(iM95076G == 2 ? c19960e2.f99006a : -1);
            }
            InterfaceFutureC16850n<C19966f3.c> interfaceFutureC16850n = this.f99412H;
            if (interfaceFutureC16850n != null && !interfaceFutureC16850n.isDone()) {
                this.f99412H.cancel(false);
            }
            InterfaceFutureC16850n<Void> interfaceFutureC16850n2 = this.f99414J;
            if (interfaceFutureC16850n2 != null && !interfaceFutureC16850n2.isDone()) {
                this.f99414J.cancel(false);
            }
            m95084O();
        } catch (Throwable th2) {
            C19960e2 c19960e3 = new C19960e2();
            int iM95076G2 = m95076G(c19960e3);
            this.f99405A = null;
            if (m95073D()) {
                ((C19939a1) C18598a.m90016e(this.f99413I)).m94591g(iM95076G2 == 2 ? c19960e3.f99006a : -1);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m95075F() {
        this.f99410F = 4;
        InterfaceFutureC16850n<Void> interfaceFutureC16850nM94764c = C19966f3.m94764c(new File((String) C18598a.m90016e(this.f99409E)), new File((String) C18598a.m90016e(this.f99408D)));
        this.f99414J = interfaceFutureC16850nM94764c;
        a aVar = new a();
        InterfaceC18634s interfaceC18634s = this.f99439w;
        Objects.requireNonNull(interfaceC18634s);
        C16844h.m84192a(interfaceFutureC16850nM94764c, aVar, new ExecutorC15217n(interfaceC18634s));
    }

    /* JADX INFO: renamed from: G */
    public int m95076G(C19960e2 c19960e2) {
        m95096a0();
        if (m95079J()) {
            return 3;
        }
        if (m95080K()) {
            return m95077H(c19960e2);
        }
        C19941a3 c19941a3 = this.f99405A;
        if (c19941a3 == null) {
            return 0;
        }
        return c19941a3.m94631D(c19960e2);
    }

    /* JADX INFO: renamed from: H */
    public final int m95077H(C19960e2 c19960e2) {
        int iM94631D;
        if (this.f99415K == null) {
            return 1;
        }
        long j10 = ((C19991l) C18598a.m90016e(this.f99407C)).f99146a.get(0).f98846a.get(0).f99522a.f89740f.f89766b;
        C19945b2 c19945b2 = this.f99415K;
        float f10 = (c19945b2.f98932d - j10) / c19945b2.f98929a;
        int i10 = this.f99410F;
        C19941a3 c19941a3 = this.f99405A;
        if (i10 == 5) {
            if (c19941a3 == null || (iM94631D = c19941a3.m94631D(c19960e2)) == 0 || iM94631D == 1) {
                return 1;
            }
            if (iM94631D == 2) {
                c19960e2.f99006a = Math.round(c19960e2.f99006a * f10);
                return 2;
            }
            if (iM94631D == 3) {
                return 3;
            }
            C11759a0.m64510a();
            return 0;
        }
        float f11 = 100.0f * f10;
        if (c19941a3 == null) {
            c19960e2.f99006a = Math.round(f11);
            return 2;
        }
        int iM94631D2 = c19941a3.m94631D(c19960e2);
        if (iM94631D2 == 0 || iM94631D2 == 1) {
            c19960e2.f99006a = Math.round(f11);
            return 2;
        }
        if (iM94631D2 == 2) {
            c19960e2.f99006a = Math.round(f11 + ((1.0f - f10) * c19960e2.f99006a));
            return 2;
        }
        if (iM94631D2 == 3) {
            return 3;
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: I */
    public final void m95078I(C19991l c19991l, String str) {
        m95083N();
        this.f99407C = c19991l;
        this.f99408D = str;
        this.f99441y.m95019c();
    }

    /* JADX INFO: renamed from: J */
    public final boolean m95079J() {
        int i10 = this.f99410F;
        return i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4;
    }

    /* JADX INFO: renamed from: K */
    public final boolean m95080K() {
        int i10 = this.f99410F;
        return i10 == 5 || i10 == 6;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m95081L() {
        return ((C19991l) C18598a.m90016e(this.f99407C)).f99146a.size() > 1 || this.f99407C.f99146a.get(0).f98846a.size() > 1;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m95082M() {
        if (m95081L()) {
            return false;
        }
        return !((C19991l) C18598a.m90016e(this.f99407C)).f99146a.get(0).f98846a.get(0).f99522a.f89740f.equals(C17590w.d.f89756i);
    }

    /* JADX INFO: renamed from: N */
    public final void m95083N() {
        long j10 = this.f99428l;
        if (j10 == -9223372036854775807L) {
            return;
        }
        C19986j3 c19986j3 = new C19986j3(j10, new C19986j3.a() { // from class: x4.q2
            @Override // p720x4.C19986j3.a
            /* JADX INFO: renamed from: a */
            public final void mo94854a() {
                C20030u2 c20030u2 = this.f99340a;
                ((C19941a3) C18598a.m90016e(c20030u2.f99405A)).m94629B(C20013q1.m95012d(new IllegalStateException(C18643w0.m90358E("Abort: no output sample written in the last %d milliseconds. DebugTrace: %s", Long.valueOf(c20030u2.f99428l), C19874l.m94506b())), 7002));
            }
        });
        this.f99416L = c19986j3;
        c19986j3.m94852d();
    }

    /* JADX INFO: renamed from: O */
    public final void m95084O() {
        C19986j3 c19986j3 = this.f99416L;
        if (c19986j3 != null) {
            c19986j3.m94853e();
            this.f99416L = null;
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m95085P(final C20013q1 c20013q1) {
        m95084O();
        final C20017r1 c20017r1M95018b = this.f99441y.m95018b();
        this.f99430n.m90328h(-1, new C18640v.a() { // from class: x4.r2
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C20030u2.e eVar = (C20030u2.e) obj;
                eVar.onError((C19991l) C18598a.m90016e(this.f99383a.f99407C), c20017r1M95018b, c20013q1);
            }
        });
        this.f99430n.m90326f();
        if (m95073D()) {
            C19960e2 c19960e2 = new C19960e2();
            ((C19939a1) C18598a.m90016e(this.f99413I)).m94592h(m95076G(c19960e2) == 2 ? c19960e2.f99006a : -1, c20013q1, c20017r1M95018b);
        }
        this.f99410F = 0;
    }

    /* JADX INFO: renamed from: Q */
    public final void m95086Q() {
        m95084O();
        final C20017r1 c20017r1M95018b = this.f99441y.m95018b();
        this.f99430n.m90328h(-1, new C18640v.a() { // from class: x4.s2
            @Override // p631t2.C18640v.a
            public final void invoke(Object obj) {
                C20030u2.e eVar = (C20030u2.e) obj;
                eVar.onCompleted((C19991l) C18598a.m90016e(this.f99390a.f99407C), c20017r1M95018b);
            }
        });
        this.f99430n.m90326f();
        if (m95073D()) {
            ((C19939a1) C18598a.m90016e(this.f99413I)).m94593i(c20017r1M95018b);
        }
        this.f99410F = 0;
    }

    /* JADX INFO: renamed from: R */
    public final void m95087R() {
        this.f99410F = 3;
        m95095Z(C19966f3.m94765d((C19991l) C18598a.m90016e(this.f99407C), (String) C18598a.m90016e(this.f99408D)), new C19950c2((String) C18598a.m90016e(this.f99409E), this.f99435s, this.f99440x, 0, false, null, m95092W()), this.f99440x, 0L, false);
    }

    /* JADX INFO: renamed from: S */
    public final void m95088S() {
        this.f99410F = 0;
        m95095Z((C19991l) C18598a.m90016e(this.f99407C), new C19950c2((String) C18598a.m90016e(this.f99408D), this.f99435s, this.f99440x, 0, false, null, false), this.f99440x, 0L, false);
    }

    /* JADX INFO: renamed from: T */
    public final void m95089T() {
        this.f99410F = 5;
        C20047z c20047z = ((C19991l) C18598a.m90016e(this.f99407C)).f99146a.get(0).f98846a.get(0);
        C17590w c17590w = c20047z.f99522a;
        C17590w.d dVar = c17590w.f89740f;
        long j10 = dVar.f89766b;
        long j11 = dVar.f89768d;
        InterfaceFutureC16850n<C19945b2> interfaceFutureC16850nM94766e = C19966f3.m94766e(this.f99417a, ((C17590w.h) C18598a.m90016e(c17590w.f89736b)).f89831a.toString(), j10);
        b bVar = new b(j11, j10, c20047z);
        InterfaceC18634s interfaceC18634s = this.f99439w;
        Objects.requireNonNull(interfaceC18634s);
        C16844h.m84192a(interfaceFutureC16850nM94766e, bVar, new ExecutorC15217n(interfaceC18634s));
    }

    /* JADX INFO: renamed from: U */
    public final void m95090U() {
        this.f99410F = 2;
        C19991l c19991lM94762a = C19966f3.m94762a((C19991l) C18598a.m90016e(this.f99407C), true, false, this.f99411G);
        C18598a.m90016e(this.f99406B);
        this.f99406B.m94686c();
        m95095Z(c19991lM94762a, this.f99406B, this.f99440x, ((C19966f3.c) C18598a.m90016e(this.f99411G)).f99026a, false);
    }

    /* JADX INFO: renamed from: V */
    public final void m95091V() {
        this.f99410F = 6;
        C20047z c20047z = ((C19991l) C18598a.m90016e(this.f99407C)).f99146a.get(0).f98846a.get(0);
        C19945b2 c19945b2 = (C19945b2) C18598a.m90016e(this.f99415K);
        C17590w.d dVar = c20047z.f99522a.f89740f;
        long j10 = dVar.f89766b;
        C19991l c19991lM94763b = C19966f3.m94763b(this.f99407C, c19945b2.f98932d, dVar.f89768d, c19945b2.f98929a, true, true);
        C18598a.m90016e(this.f99406B);
        this.f99406B.m94686c();
        m95095Z(c19991lM94763b, this.f99406B, this.f99440x, c19945b2.f98932d - j10, false);
    }

    /* JADX INFO: renamed from: W */
    public final boolean m95092W() {
        return this.f99424h && m95082M();
    }

    /* JADX INFO: renamed from: X */
    public void m95093X(C19991l c19991l, String str) {
        m95096a0();
        m95078I(c19991l, str);
        if (this.f99423g && m95082M()) {
            m95089T();
        } else {
            m95095Z(c19991l, new C19950c2(str, this.f99435s, this.f99440x, 0, this.f99426j, null, m95092W()), this.f99440x, 0L, false);
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m95094Y(C20047z c20047z, String str) {
        m95093X(new C19991l.b(new C19938a0.b(c20047z).m94582e(), new C19938a0[0]).m94879a(), str);
    }

    /* JADX INFO: renamed from: Z */
    public final void m95095Z(C19991l c19991l, C19950c2 c19950c2, d dVar, long j10, boolean z10) {
        C18598a.m90019h(this.f99405A == null, "There is already an export in progress.");
        C20010p2 c20010p2M94980a = this.f99418b;
        if (c19991l.f99152g != 0) {
            c20010p2M94980a = c20010p2M94980a.m94979a().m94982c(c19991l.f99152g).m94980a();
        }
        C20010p2 c20010p2 = c20010p2M94980a;
        LogSessionId logSessionIdM94594g = null;
        if (m95073D()) {
            String str = this.f99435s instanceof C20043y.b ? C20043y.f99513b : null;
            C19939a1.c cVarCreate = ((C19939a1.c.a) C18598a.m90016e(this.f99442z)).create();
            logSessionIdM94594g = cVarCreate instanceof C19939a1.b ? ((C19939a1.b) cVarCreate).m94594g() : null;
            this.f99413I = new C19939a1(cVarCreate, "androidx.media3:media3-transformer:1.8.0", str);
        }
        C20029u1 c20029u1 = new C20029u1(c19991l, this.f99430n, this.f99439w, c20010p2);
        InterfaceC19937a.b c19995m = this.f99431o;
        if (z10 || c19995m == null) {
            Context context = this.f99417a;
            c19995m = new C19995m(context, new C20011q.b(context).m95006i(), this.f99438v, logSessionIdM94594g);
        }
        InterfaceC19937a.b bVar = c19995m;
        C19874l.m94512h();
        C19941a3 c19941a3 = new C19941a3(this.f99417a, c19991l, c20010p2, bVar, this.f99432p, this.f99433q, this.f99434r, this.f99425i, this.f99429m, c19950c2, dVar, c20029u1, this.f99439w, this.f99437u, this.f99438v, j10, logSessionIdM94594g, m95092W());
        this.f99405A = c19941a3;
        c19941a3.m94634G();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m95096a0() {
        if (Looper.myLooper() == this.f99436t) {
            return;
        }
        C18248r0.m88772a("Transformer is accessed on the wrong thread.");
    }

    /* JADX INFO: renamed from: x4.u2$d */
    public final class d implements C19941a3.b, C19950c2.b {
        public d() {
        }

        @Override // p720x4.C19941a3.b
        /* JADX INFO: renamed from: a */
        public void mo94657a(AbstractC15407z<C20017r1.c> abstractC15407z, String str, String str2) {
            C20030u2.this.f99441y.m95017a(abstractC15407z);
            if (str != null) {
                C20030u2.this.f99441y.m95020d(str);
            }
            if (str2 != null) {
                C20030u2.this.f99441y.m95032p(str2);
            }
            C20030u2.this.f99405A = null;
            int i10 = C20030u2.this.f99410F;
            C20030u2 c20030u2 = C20030u2.this;
            if (i10 == 1) {
                c20030u2.m95090U();
                return;
            }
            int i11 = c20030u2.f99410F;
            C20030u2 c20030u3 = C20030u2.this;
            if (i11 == 2) {
                c20030u3.f99406B = null;
                C20030u2.this.m95087R();
                return;
            }
            int i12 = c20030u3.f99410F;
            C20030u2 c20030u4 = C20030u2.this;
            if (i12 == 3) {
                c20030u4.m95075F();
                return;
            }
            int i13 = c20030u4.f99410F;
            C20030u2 c20030u5 = C20030u2.this;
            if (i13 == 5) {
                c20030u5.m95091V();
                return;
            }
            int i14 = c20030u5.f99410F;
            C20030u2 c20030u6 = C20030u2.this;
            if (i14 != 6) {
                c20030u6.m95086Q();
                return;
            }
            c20030u6.f99415K = null;
            C20030u2.this.f99441y.m95030n(1);
            C20030u2.this.m95086Q();
        }

        @Override // p720x4.C19950c2.b
        /* JADX INFO: renamed from: b */
        public void mo94697b(int i10, C1072a c1072a, int i11, int i12) {
            if (i10 == 1) {
                C20030u2.this.f99441y.m95021e(c1072a.f4704o).m95022f(i11);
                if (c1072a.f4679G != -1) {
                    C20030u2.this.f99441y.m95024h(c1072a.f4679G);
                }
                if (c1072a.f4680H != -1) {
                    C20030u2.this.f99441y.m95031o(c1072a.f4680H);
                    return;
                }
                return;
            }
            if (i10 == 2) {
                C20030u2.this.f99441y.m95034r(c1072a.f4704o).m95023g(i11).m95025i(c1072a.f4677E).m95033q(i12);
                if (c1072a.f4712w != -1) {
                    C20030u2.this.f99441y.m95029m(c1072a.f4712w);
                }
                if (c1072a.f4711v != -1) {
                    C20030u2.this.f99441y.m95035s(c1072a.f4711v);
                }
            }
        }

        @Override // p720x4.C19941a3.b
        /* JADX INFO: renamed from: c */
        public void mo94658c(AbstractC15407z<C20017r1.c> abstractC15407z, String str, String str2, C20013q1 c20013q1) {
            if (c20013q1.f99333a == 7003 && (C20030u2.this.m95080K() || C20030u2.this.m95079J())) {
                C20030u2.this.f99406B = null;
                C20030u2.this.f99405A = null;
                C20030u2.this.f99441y.m95019c();
                C20030u2.this.f99441y.m95030n(6);
                C20030u2.this.m95088S();
                return;
            }
            C20030u2.this.f99441y.m95017a(abstractC15407z);
            if (str != null) {
                C20030u2.this.f99441y.m95020d(str);
            }
            if (str2 != null) {
                C20030u2.this.f99441y.m95032p(str2);
            }
            C20030u2.this.f99441y.m95027k(c20013q1);
            C20030u2.this.m95085P(c20013q1);
            C20030u2.this.f99405A = null;
        }

        @Override // p720x4.C19950c2.b
        /* JADX INFO: renamed from: d */
        public void mo94698d() {
            C19986j3 c19986j3 = C20030u2.this.f99416L;
            C20030u2 c20030u2 = C20030u2.this;
            if (c19986j3 != null) {
                c20030u2.f99416L.m94850b();
            } else {
                C18598a.m90018g(c20030u2.f99428l == -9223372036854775807L);
            }
        }

        @Override // p720x4.C19950c2.b
        /* JADX INFO: renamed from: e */
        public void mo94699e(long j10, long j11) {
            C20030u2.this.f99441y.m95026j(j10).m95028l(j11);
            ((C19941a3) C18598a.m90016e(C20030u2.this.f99405A)).m94628A();
        }

        public /* synthetic */ d(C20030u2 c20030u2, C20026t2 c20026t2) {
            this();
        }
    }

    public /* synthetic */ C20030u2(Context context, C20010p2 c20010p2, AbstractC15407z abstractC15407z, AbstractC15407z abstractC15407z2, boolean z10, boolean z11, boolean z12, boolean z13, AbstractC15407z abstractC15407z3, boolean z14, boolean z15, long j10, int i10, C18640v c18640v, InterfaceC19937a.b bVar, InterfaceC19957e.a aVar, InterfaceC17583r0.b bVar2, InterfaceC19977i.b bVar3, InterfaceC19658b.a aVar2, Looper looper, InterfaceC17570l interfaceC17570l, InterfaceC18614i interfaceC18614i, C19939a1.c.a aVar3, C20026t2 c20026t2) {
        this(context, c20010p2, abstractC15407z, abstractC15407z2, z10, z11, z12, z13, abstractC15407z3, z14, z15, j10, i10, c18640v, bVar, aVar, bVar2, bVar3, aVar2, looper, interfaceC17570l, interfaceC18614i, aVar3);
    }
}
