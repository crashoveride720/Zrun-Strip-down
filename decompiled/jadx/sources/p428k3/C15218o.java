package p428k3;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.common.C1072a;
import androidx.media3.effect.DefaultVideoFrameProcessor;
import androidx.media3.effect.SingleInputVideoGraph;
import com.baidu.p055ar.C3007c0;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kg.AbstractC15407z;
import p416jg.C14898u;
import p416jg.InterfaceC14897t;
import p567q2.C17564i;
import p567q2.C17567j0;
import p567q2.C17581q0;
import p567q2.C17587t0;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17574n;
import p567q2.InterfaceC17579p0;
import p567q2.InterfaceC17583r0;
import p567q2.InterfaceC17585s0;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.C18625n0;
import p631t2.C18632r;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p631t2.InterfaceC18634s;

/* JADX INFO: renamed from: k3.o */
/* JADX INFO: loaded from: classes.dex */
public final class C15218o implements InterfaceC17585s0.b {

    /* JADX INFO: renamed from: B */
    public static final Executor f82160B = new Executor() { // from class: k3.m
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            C15218o.m78647f(runnable);
        }
    };

    /* JADX INFO: renamed from: A */
    public int f82161A;

    /* JADX INFO: renamed from: a */
    public final Context f82162a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17585s0.a f82163b;

    /* JADX INFO: renamed from: c */
    public final SparseArray<d> f82164c;

    /* JADX INFO: renamed from: d */
    public final boolean f82165d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC15216m0 f82166e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC15216m0.b f82167f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC18614i f82168g;

    /* JADX INFO: renamed from: h */
    public final CopyOnWriteArraySet<e> f82169h;

    /* JADX INFO: renamed from: i */
    public C18625n0<h> f82170i;

    /* JADX INFO: renamed from: j */
    public C1072a f82171j;

    /* JADX INFO: renamed from: k */
    public InterfaceC17579p0 f82172k;

    /* JADX INFO: renamed from: l */
    public AbstractC15407z<InterfaceC17574n> f82173l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18634s f82174m;

    /* JADX INFO: renamed from: n */
    public InterfaceC17585s0 f82175n;

    /* JADX INFO: renamed from: o */
    public InterfaceC15225v f82176o;

    /* JADX INFO: renamed from: p */
    public boolean f82177p;

    /* JADX INFO: renamed from: q */
    public boolean f82178q;

    /* JADX INFO: renamed from: r */
    public long f82179r;

    /* JADX INFO: renamed from: s */
    public int f82180s;

    /* JADX INFO: renamed from: t */
    public Pair<Surface, C18617j0> f82181t;

    /* JADX INFO: renamed from: u */
    public int f82182u;

    /* JADX INFO: renamed from: v */
    public int f82183v;

    /* JADX INFO: renamed from: w */
    public long f82184w;

    /* JADX INFO: renamed from: x */
    public long f82185x;

    /* JADX INFO: renamed from: y */
    public boolean f82186y;

    /* JADX INFO: renamed from: z */
    public int f82187z;

    /* JADX INFO: renamed from: k3.o$a */
    public class a implements InterfaceC15216m0.b {
        public a() {
        }

        @Override // p428k3.InterfaceC15216m0.b
        /* JADX INFO: renamed from: a */
        public void mo78585a() {
            ((InterfaceC17585s0) C18598a.m90020i(C15218o.this.f82175n)).mo5549a(-2L);
        }

        @Override // p428k3.InterfaceC15216m0.b
        public void render(long j10) {
            ((InterfaceC17585s0) C18598a.m90020i(C15218o.this.f82175n)).mo5549a(j10);
        }
    }

    /* JADX INFO: renamed from: k3.o$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Context f82189a;

        /* JADX INFO: renamed from: b */
        public final C15226w f82190b;

        /* JADX INFO: renamed from: c */
        public InterfaceC17585s0.a f82191c;

        /* JADX INFO: renamed from: d */
        public boolean f82192d;

        /* JADX INFO: renamed from: e */
        public InterfaceC18614i f82193e = InterfaceC18614i.f94451a;

        /* JADX INFO: renamed from: f */
        public boolean f82194f;

        /* JADX INFO: renamed from: g */
        public boolean f82195g;

        public b(Context context, C15226w c15226w) {
            this.f82189a = context.getApplicationContext();
            this.f82190b = c15226w;
        }

        /* JADX INFO: renamed from: f */
        public C15218o m78702f() {
            C18598a.m90018g(!this.f82194f);
            if (this.f82191c == null) {
                this.f82191c = new g(this.f82195g);
            }
            C15218o c15218o = new C15218o(this, null);
            this.f82194f = true;
            return c15218o;
        }

        /* JADX INFO: renamed from: g */
        public b m78703g(InterfaceC18614i interfaceC18614i) {
            this.f82193e = interfaceC18614i;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public b m78704h(boolean z10) {
            this.f82192d = z10;
            return this;
        }
    }

    /* JADX INFO: renamed from: k3.o$d */
    public final class d implements InterfaceC15216m0, e {

        /* JADX INFO: renamed from: a */
        public final int f82197a;

        /* JADX INFO: renamed from: b */
        public final int f82198b;

        /* JADX INFO: renamed from: d */
        public C1072a f82200d;

        /* JADX INFO: renamed from: e */
        public int f82201e;

        /* JADX INFO: renamed from: f */
        public long f82202f;

        /* JADX INFO: renamed from: j */
        public boolean f82206j;

        /* JADX INFO: renamed from: k */
        public boolean f82207k;

        /* JADX INFO: renamed from: c */
        public AbstractC15407z<InterfaceC17574n> f82199c = AbstractC15407z.m79719C();

        /* JADX INFO: renamed from: g */
        public long f82203g = -9223372036854775807L;

        /* JADX INFO: renamed from: h */
        public InterfaceC15216m0.a f82204h = InterfaceC15216m0.a.f82157a;

        /* JADX INFO: renamed from: i */
        public Executor f82205i = C15218o.f82160B;

        public d(Context context, int i10) {
            this.f82198b = i10;
            this.f82197a = C18643w0.m90400Z(context);
        }

        /* JADX INFO: renamed from: C */
        public static /* synthetic */ void m78706C(d dVar, InterfaceC15216m0.a aVar, C17581q0 c17581q0) {
            dVar.getClass();
            aVar.mo78580a(new InterfaceC15216m0.c(c17581q0, (C1072a) C18598a.m90020i(dVar.f82200d)));
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: A */
        public void mo78472A(boolean z10) {
            if (C15218o.this.f82165d) {
                C15218o.this.m78677O(z10);
            }
        }

        /* JADX INFO: renamed from: D */
        public final void m78707D(C1072a c1072a) {
            ((InterfaceC17585s0) C18598a.m90016e(C15218o.this.f82175n)).mo5554f(this.f82198b, this.f82201e != 1 ? 2 : 1, c1072a.m5405b().m5460V(C15218o.this.m78672J(c1072a.f4677E)).m5454P(), this.f82199c, 0L);
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: a */
        public boolean mo78473a() {
            return isInitialized() && C15218o.this.m78674L();
        }

        @Override // p428k3.C15218o.e
        /* JADX INFO: renamed from: b */
        public void mo78708b(final C17581q0 c17581q0) {
            final InterfaceC15216m0.a aVar = this.f82204h;
            this.f82205i.execute(new Runnable() { // from class: k3.t
                @Override // java.lang.Runnable
                public final void run() {
                    C15218o.d.m78706C(this.f82220a, aVar, c17581q0);
                }
            });
        }

        @Override // p428k3.C15218o.e
        /* JADX INFO: renamed from: c */
        public void mo78709c(final C17587t0 c17587t0) {
            final InterfaceC15216m0.a aVar = this.f82204h;
            this.f82205i.execute(new Runnable() { // from class: k3.s
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo78581c(c17587t0);
                }
            });
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: d */
        public Surface mo78474d() {
            C18598a.m90018g(isInitialized());
            return ((InterfaceC17585s0) C18598a.m90016e(C15218o.this.f82175n)).mo5557i(this.f82198b);
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: e */
        public void mo78475e() {
            if (isInitialized()) {
                boolean z10 = this.f82206j;
                long j10 = C15218o.this.f82184w;
                C15218o.this.m78671I(false);
                ((InterfaceC17585s0) C18598a.m90016e(C15218o.this.f82175n)).mo5553e();
                C15218o.this.f82184w = j10;
                if (z10) {
                    mo78476g();
                }
            }
        }

        @Override // p428k3.C15218o.e
        /* JADX INFO: renamed from: f */
        public void mo78710f() {
            final InterfaceC15216m0.a aVar = this.f82204h;
            Executor executor = this.f82205i;
            Objects.requireNonNull(aVar);
            executor.execute(new Runnable() { // from class: k3.r
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo78582f();
                }
            });
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: g */
        public void mo78476g() {
            C15218o.this.f82185x = this.f82203g;
            if (C15218o.this.f82184w >= C15218o.this.f82185x) {
                C15218o.this.m78690a0();
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: h */
        public void mo78477h(long j10, long j11) throws InterfaceC15216m0.c {
            C15218o.this.m78682T(j10 + this.f82202f, j11);
        }

        @Override // p428k3.C15218o.e
        /* JADX INFO: renamed from: i */
        public void mo78711i() {
            final InterfaceC15216m0.a aVar = this.f82204h;
            Executor executor = this.f82205i;
            Objects.requireNonNull(aVar);
            executor.execute(new Runnable() { // from class: k3.q
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo78583i();
                }
            });
        }

        @Override // p428k3.InterfaceC15216m0
        public boolean isInitialized() {
            return this.f82207k;
        }

        @Override // p428k3.C15218o.e
        /* JADX INFO: renamed from: j */
        public void mo78712j() {
            final InterfaceC15216m0.a aVar = this.f82204h;
            Executor executor = this.f82205i;
            Objects.requireNonNull(aVar);
            executor.execute(new Runnable() { // from class: k3.p
                @Override // java.lang.Runnable
                public final void run() {
                    aVar.mo78584j();
                }
            });
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: k */
        public void mo78478k(int i10, C1072a c1072a, long j10, int i11, List<InterfaceC17574n> list) {
            C18598a.m90018g(isInitialized());
            this.f82199c = AbstractC15407z.m79735w(list);
            this.f82201e = i10;
            this.f82200d = c1072a;
            C15218o.this.f82185x = -9223372036854775807L;
            C15218o.this.f82186y = false;
            m78707D(c1072a);
            boolean z10 = this.f82203g == -9223372036854775807L;
            if (C15218o.this.f82165d || (this.f82198b == 0 && z10)) {
                long j11 = z10 ? -4611686018427387904L : this.f82203g + 1;
                C15218o.this.f82170i.m90209a(j11, new h(this.f82202f + j10, i11, j11));
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: l */
        public void mo78479l(long j10) {
            this.f82202f = j10;
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: m */
        public boolean mo78480m(long j10, InterfaceC15216m0.b bVar) {
            C18598a.m90018g(isInitialized());
            if (!C15218o.this.m78688Z() || ((InterfaceC17585s0) C18598a.m90016e(C15218o.this.f82175n)).mo5560l(this.f82198b) >= this.f82197a || !((InterfaceC17585s0) C18598a.m90016e(C15218o.this.f82175n)).mo5552d(this.f82198b)) {
                return false;
            }
            long j11 = j10 + this.f82202f;
            this.f82203g = j11;
            bVar.render(j11 * 1000);
            return true;
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: n */
        public void mo78481n(Surface surface, C18617j0 c18617j0) {
            C15218o.this.m78684V(surface, c18617j0);
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: o */
        public void mo78482o(List<InterfaceC17574n> list) {
            if (this.f82199c.equals(list)) {
                return;
            }
            this.f82199c = AbstractC15407z.m79735w(list);
            C1072a c1072a = this.f82200d;
            if (c1072a != null) {
                m78707D(c1072a);
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: p */
        public void mo78483p(InterfaceC15216m0.a aVar, Executor executor) {
            this.f82204h = aVar;
            this.f82205i = executor;
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: q */
        public boolean mo78484q(boolean z10) {
            return C15218o.this.m78676N(z10 && isInitialized());
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: r */
        public void mo78485r(InterfaceC15225v interfaceC15225v) {
            if (this.f82198b == 0) {
                C15218o.this.m78687Y(interfaceC15225v);
            }
        }

        @Override // p428k3.InterfaceC15216m0
        public void release() {
            C15218o.this.m78681S();
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: s */
        public boolean mo78486s(C1072a c1072a) throws InterfaceC15216m0.c {
            C18598a.m90018g(!isInitialized());
            boolean zM78680R = C15218o.this.m78680R(c1072a, this.f82198b);
            this.f82207k = zM78680R;
            return zM78680R;
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: t */
        public void mo78487t() {
            if (C15218o.this.f82170i.m90218k() == 0) {
                C15218o.this.m78669G();
                return;
            }
            C18625n0 c18625n0 = new C18625n0();
            boolean z10 = true;
            while (true) {
                int iM90218k = C15218o.this.f82170i.m90218k();
                C15218o c15218o = C15218o.this;
                if (iM90218k <= 0) {
                    c15218o.f82170i = c18625n0;
                    return;
                }
                h hVar = (h) C18598a.m90016e((h) c15218o.f82170i.m90215h());
                if (z10) {
                    int i10 = hVar.f82213b;
                    if (i10 == 0 || i10 == 1) {
                        hVar = new h(hVar.f82212a, 0, hVar.f82214c);
                    } else {
                        C15218o.this.m78669G();
                    }
                    z10 = false;
                }
                c18625n0.m90209a(hVar.f82214c, hVar);
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: u */
        public void mo78488u() {
            if (C15218o.this.f82165d) {
                C15218o.this.m78694c0();
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: v */
        public void mo78489v() {
            if (C15218o.this.f82165d) {
                C15218o.this.m78692b0();
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: w */
        public void mo78490w(int i10) {
            if (this.f82198b == 0) {
                C15218o.this.m78683U(i10);
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: x */
        public void mo78491x(float f10) {
            if (this.f82198b == 0) {
                C15218o.this.m78685W(f10);
            }
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: y */
        public void mo78492y() {
            C15218o.this.m78670H();
        }

        @Override // p428k3.InterfaceC15216m0
        /* JADX INFO: renamed from: z */
        public void mo78493z(boolean z10) {
            if (isInitialized()) {
                ((InterfaceC17585s0) C18598a.m90016e(C15218o.this.f82175n)).flush();
            }
            this.f82203g = -9223372036854775807L;
            C15218o.this.m78671I(z10);
            this.f82206j = false;
        }
    }

    /* JADX INFO: renamed from: k3.o$e */
    public interface e {
        /* JADX INFO: renamed from: b */
        default void mo78708b(C17581q0 c17581q0) {
        }

        /* JADX INFO: renamed from: c */
        default void mo78709c(C17587t0 c17587t0) {
        }

        /* JADX INFO: renamed from: f */
        default void mo78710f() {
        }

        /* JADX INFO: renamed from: i */
        default void mo78711i() {
        }

        /* JADX INFO: renamed from: j */
        default void mo78712j() {
        }
    }

    /* JADX INFO: renamed from: k3.o$f */
    public static final class f implements InterfaceC17583r0.b {

        /* JADX INFO: renamed from: b */
        public static final InterfaceC14897t<Class<?>> f82209b = C14898u.m77322a(new InterfaceC14897t() { // from class: k3.u
            @Override // p416jg.InterfaceC14897t
            public final Object get() {
                return C15218o.f.m78713b();
            }
        });

        /* JADX INFO: renamed from: a */
        public final boolean f82210a;

        public f(boolean z10) {
            this.f82210a = z10;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ Class m78713b() {
            return DefaultVideoFrameProcessor.Factory.Builder.class;
        }

        @Override // p567q2.InterfaceC17583r0.b
        /* JADX INFO: renamed from: a */
        public InterfaceC17583r0 mo5537a(Context context, InterfaceC17570l interfaceC17570l, C17564i c17564i, boolean z10, Executor executor, InterfaceC17583r0.c cVar) throws C17581q0 {
            try {
                Class<?> cls = f82209b.get();
                Object objNewInstance = cls.getConstructor(null).newInstance(null);
                cls.getMethod("setEnableReplayableCache", Boolean.TYPE).invoke(objNewInstance, Boolean.valueOf(this.f82210a));
                return ((InterfaceC17583r0.b) C18598a.m90016e(cls.getMethod("build", null).invoke(objNewInstance, null))).mo5537a(context, interfaceC17570l, c17564i, z10, executor, cVar);
            } catch (Exception e10) {
                throw new C17581q0(e10);
            }
        }
    }

    /* JADX INFO: renamed from: k3.o$g */
    public static final class g implements InterfaceC17585s0.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17583r0.b f82211a;

        public g(boolean z10) {
            this.f82211a = new f(z10);
        }

        @Override // p567q2.InterfaceC17585s0.a
        /* JADX INFO: renamed from: a */
        public InterfaceC17585s0 mo5563a(Context context, C17564i c17564i, InterfaceC17570l interfaceC17570l, InterfaceC17585s0.b bVar, Executor executor, long j10, boolean z10) {
            try {
                return ((InterfaceC17585s0.a) SingleInputVideoGraph.Factory.class.getConstructor(InterfaceC17583r0.b.class).newInstance(this.f82211a)).mo5563a(context, c17564i, interfaceC17570l, bVar, executor, j10, z10);
            } catch (Exception e10) {
                C3007c0.m13286a(e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: k3.o$h */
    public static final class h {

        /* JADX INFO: renamed from: a */
        public final long f82212a;

        /* JADX INFO: renamed from: b */
        public final int f82213b;

        /* JADX INFO: renamed from: c */
        public final long f82214c;

        public h(long j10, int i10, long j11) {
            this.f82212a = j10;
            this.f82213b = i10;
            this.f82214c = j11;
        }
    }

    public C15218o(b bVar) {
        this.f82162a = bVar.f82189a;
        this.f82170i = new C18625n0<>();
        this.f82163b = (InterfaceC17585s0.a) C18598a.m90020i(bVar.f82191c);
        this.f82164c = new SparseArray<>();
        this.f82173l = AbstractC15407z.m79719C();
        this.f82172k = InterfaceC17579p0.f89701a;
        this.f82165d = bVar.f82192d;
        InterfaceC18614i interfaceC18614i = bVar.f82193e;
        this.f82168g = interfaceC18614i;
        this.f82166e = new C15199e(bVar.f82190b, interfaceC18614i);
        this.f82167f = new a();
        this.f82169h = new CopyOnWriteArraySet<>();
        this.f82171j = new C1072a.b().m5454P();
        this.f82179r = -9223372036854775807L;
        this.f82184w = -9223372036854775807L;
        this.f82185x = -9223372036854775807L;
        this.f82187z = -1;
        this.f82183v = 0;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m78647f(Runnable runnable) {
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m78648g(C15218o c15218o) {
        c15218o.f82182u--;
    }

    /* JADX INFO: renamed from: F */
    public void m78668F(e eVar) {
        this.f82169h.add(eVar);
    }

    /* JADX INFO: renamed from: G */
    public final void m78669G() {
        this.f82166e.mo78487t();
    }

    /* JADX INFO: renamed from: H */
    public void m78670H() {
        C18617j0 c18617j0 = C18617j0.f94461c;
        m78678P(null, c18617j0.m90172b(), c18617j0.m90171a());
        this.f82181t = null;
    }

    /* JADX INFO: renamed from: I */
    public final void m78671I(boolean z10) {
        C18625n0<h> c18625n0;
        if (m78675M()) {
            this.f82182u++;
            this.f82166e.mo78493z(z10);
            while (true) {
                int iM90218k = this.f82170i.m90218k();
                c18625n0 = this.f82170i;
                if (iM90218k <= 1) {
                    break;
                } else {
                    c18625n0.m90215h();
                }
            }
            if (c18625n0.m90218k() == 1) {
                h hVar = (h) C18598a.m90016e(this.f82170i.m90215h());
                this.f82179r = hVar.f82212a;
                this.f82180s = hVar.f82213b;
                m78679Q();
            }
            this.f82184w = -9223372036854775807L;
            this.f82185x = -9223372036854775807L;
            this.f82186y = false;
            ((InterfaceC18634s) C18598a.m90020i(this.f82174m)).mo90197g(new Runnable() { // from class: k3.l
                @Override // java.lang.Runnable
                public final void run() {
                    C15218o.m78648g(this.f82154a);
                }
            });
        }
    }

    /* JADX INFO: renamed from: J */
    public final C17564i m78672J(C17564i c17564i) {
        return (c17564i == null || !c17564i.m85720g() || this.f82178q) ? C17564i.f89479h : c17564i;
    }

    /* JADX INFO: renamed from: K */
    public InterfaceC15216m0 m78673K(int i10) {
        if (C18643w0.m90440p(this.f82164c, i10)) {
            return this.f82164c.get(i10);
        }
        d dVar = new d(this.f82162a, i10);
        if (i10 == 0) {
            m78668F(dVar);
        }
        this.f82164c.put(i10, dVar);
        return dVar;
    }

    /* JADX INFO: renamed from: L */
    public final boolean m78674L() {
        return this.f82182u == 0 && this.f82186y && this.f82166e.mo78473a();
    }

    /* JADX INFO: renamed from: M */
    public final boolean m78675M() {
        return this.f82183v == 1;
    }

    /* JADX INFO: renamed from: N */
    public final boolean m78676N(boolean z10) {
        return this.f82166e.mo78484q(z10 && this.f82182u == 0);
    }

    /* JADX INFO: renamed from: O */
    public final void m78677O(boolean z10) {
        this.f82166e.mo78472A(z10);
    }

    /* JADX INFO: renamed from: P */
    public final void m78678P(Surface surface, int i10, int i11) {
        InterfaceC17585s0 interfaceC17585s0 = this.f82175n;
        if (interfaceC17585s0 == null) {
            return;
        }
        if (surface != null) {
            interfaceC17585s0.mo5551c(new C17567j0(surface, i10, i11));
            this.f82166e.mo78481n(surface, new C18617j0(i10, i11));
        } else {
            interfaceC17585s0.mo5551c(null);
            this.f82166e.mo78492y();
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m78679Q() {
        this.f82166e.mo78478k(1, this.f82171j, this.f82179r, this.f82180s, AbstractC15407z.m79719C());
    }

    /* JADX INFO: renamed from: R */
    public final boolean m78680R(C1072a c1072a, int i10) throws InterfaceC15216m0.c {
        C15218o c15218o;
        C18632r.a aVar;
        if (i10 == 0) {
            C18598a.m90018g(this.f82183v == 0);
            C17564i c17564iM78672J = m78672J(c1072a.f4677E);
            try {
                try {
                    if (this.f82177p) {
                        c17564iM78672J = C17564i.f89479h;
                    } else if (c17564iM78672J.f89489c == 7 && Build.VERSION.SDK_INT < 34 && C18632r.m90283M()) {
                        c17564iM78672J = c17564iM78672J.m85718a().m85727e(6).m85723a();
                    } else if (!C18632r.m90284N(c17564iM78672J.f89489c) && Build.VERSION.SDK_INT >= 29) {
                        C18642w.m90344i("PlaybackVidGraphWrapper", C18643w0.m90358E("Color transfer %d is not supported. Falling back to OpenGl tone mapping.", Integer.valueOf(c17564iM78672J.f89489c)));
                        c17564iM78672J = C17564i.f89479h;
                    }
                    C17564i c17564i = c17564iM78672J;
                    a aVar2 = null;
                    InterfaceC18634s interfaceC18634sMo90080d = this.f82168g.mo90080d((Looper) C18598a.m90020i(Looper.myLooper()), null);
                    this.f82174m = interfaceC18634sMo90080d;
                    try {
                        InterfaceC17585s0.a aVar3 = this.f82163b;
                        Context context = this.f82162a;
                        InterfaceC17570l interfaceC17570l = InterfaceC17570l.f89553a;
                        Objects.requireNonNull(interfaceC18634sMo90080d);
                        c15218o = this;
                        try {
                            InterfaceC17585s0 interfaceC17585s0Mo5563a = aVar3.mo5563a(context, c17564i, interfaceC17570l, c15218o, new ExecutorC15217n(interfaceC18634sMo90080d), 0L, false);
                            c15218o.f82175n = interfaceC17585s0Mo5563a;
                            interfaceC17585s0Mo5563a.mo5555g(c15218o.f82173l);
                            c15218o.f82175n.mo5559k(c15218o.f82172k);
                            c15218o.f82175n.mo5550b();
                            Pair<Surface, C18617j0> pair = c15218o.f82181t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                C18617j0 c18617j0 = (C18617j0) pair.second;
                                m78678P(surface, c18617j0.m90172b(), c18617j0.m90171a());
                            }
                            c15218o.f82166e.mo78486s(c1072a);
                            InterfaceC15216m0 interfaceC15216m0 = c15218o.f82166e;
                            c cVar = new c(this, aVar2);
                            InterfaceC18634s interfaceC18634s = c15218o.f82174m;
                            Objects.requireNonNull(interfaceC18634s);
                            interfaceC15216m0.mo78483p(cVar, new ExecutorC15217n(interfaceC18634s));
                            c15218o.f82183v = 1;
                        } catch (C17581q0 e10) {
                            e = e10;
                            throw new InterfaceC15216m0.c(e, c1072a);
                        }
                    } catch (C17581q0 e11) {
                        e = e11;
                    }
                } catch (C18632r.a e12) {
                    aVar = e12;
                    throw new InterfaceC15216m0.c(aVar, c1072a);
                }
            } catch (C18632r.a e13) {
                aVar = e13;
            }
        } else {
            c15218o = this;
            if (!m78675M()) {
                return false;
            }
        }
        try {
            ((InterfaceC17585s0) C18598a.m90016e(c15218o.f82175n)).mo5561m(i10);
            c15218o.f82161A++;
            return true;
        } catch (C17581q0 e14) {
            throw new InterfaceC15216m0.c(e14, c1072a);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m78681S() {
        if (this.f82183v == 2) {
            return;
        }
        InterfaceC18634s interfaceC18634s = this.f82174m;
        if (interfaceC18634s != null) {
            interfaceC18634s.mo90195e(null);
        }
        InterfaceC17585s0 interfaceC17585s0 = this.f82175n;
        if (interfaceC17585s0 != null) {
            interfaceC17585s0.release();
        }
        this.f82181t = null;
        this.f82183v = 2;
    }

    /* JADX INFO: renamed from: T */
    public final void m78682T(long j10, long j11) throws InterfaceC15216m0.c {
        this.f82166e.mo78477h(j10, j11);
    }

    /* JADX INFO: renamed from: U */
    public final void m78683U(int i10) {
        this.f82166e.mo78490w(i10);
    }

    /* JADX INFO: renamed from: V */
    public void m78684V(Surface surface, C18617j0 c18617j0) {
        Pair<Surface, C18617j0> pair = this.f82181t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((C18617j0) this.f82181t.second).equals(c18617j0)) {
            return;
        }
        this.f82181t = Pair.create(surface, c18617j0);
        m78678P(surface, c18617j0.m90172b(), c18617j0.m90171a());
    }

    /* JADX INFO: renamed from: W */
    public final void m78685W(float f10) {
        this.f82166e.mo78491x(f10);
    }

    /* JADX INFO: renamed from: X */
    public void m78686X(int i10) {
        this.f82187z = i10;
    }

    /* JADX INFO: renamed from: Y */
    public final void m78687Y(InterfaceC15225v interfaceC15225v) {
        this.f82176o = interfaceC15225v;
        this.f82166e.mo78485r(interfaceC15225v);
    }

    /* JADX INFO: renamed from: Z */
    public final boolean m78688Z() {
        int i10 = this.f82187z;
        return i10 != -1 && i10 == this.f82161A;
    }

    @Override // p567q2.InterfaceC17585s0.b
    /* JADX INFO: renamed from: a */
    public void mo78689a(long j10, boolean z10) {
        if (this.f82182u > 0) {
            return;
        }
        Iterator<e> it = this.f82169h.iterator();
        while (it.hasNext()) {
            it.next().mo78712j();
        }
        if (z10) {
            InterfaceC15225v interfaceC15225v = this.f82176o;
            if (interfaceC15225v != null) {
                interfaceC15225v.mo78463g(j10, -9223372036854775807L, this.f82171j, null);
                return;
            }
            return;
        }
        this.f82184w = j10;
        h hVarM90216i = this.f82170i.m90216i(j10);
        if (hVarM90216i != null) {
            this.f82179r = hVarM90216i.f82212a;
            this.f82180s = hVarM90216i.f82213b;
            m78679Q();
        }
        this.f82166e.mo78480m(j10, this.f82167f);
        long j11 = this.f82185x;
        if (j11 == -9223372036854775807L || j10 < j11) {
            return;
        }
        m78690a0();
    }

    /* JADX INFO: renamed from: a0 */
    public final void m78690a0() {
        this.f82166e.mo78476g();
        this.f82186y = true;
    }

    @Override // p567q2.InterfaceC17585s0.b
    /* JADX INFO: renamed from: b */
    public void mo78691b(C17581q0 c17581q0) {
        Iterator<e> it = this.f82169h.iterator();
        while (it.hasNext()) {
            it.next().mo78708b(c17581q0);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m78692b0() {
        this.f82166e.mo78489v();
    }

    @Override // p567q2.InterfaceC17585s0.b
    /* JADX INFO: renamed from: c */
    public void mo78693c(long j10) {
    }

    /* JADX INFO: renamed from: c0 */
    public void m78694c0() {
        this.f82166e.mo78488u();
    }

    @Override // p567q2.InterfaceC17585s0.b
    /* JADX INFO: renamed from: d */
    public void mo78695d(int i10, int i11) {
        this.f82171j = this.f82171j.m5405b().m5453D0(i10).m5472h0(i11).m5454P();
        m78679Q();
    }

    @Override // p567q2.InterfaceC17585s0.b
    /* JADX INFO: renamed from: e */
    public void mo78696e(float f10) {
        this.f82171j = this.f82171j.m5405b().m5470f0(f10).m5454P();
        m78679Q();
    }

    /* JADX INFO: renamed from: k3.o$c */
    public final class c implements InterfaceC15216m0.a {
        public c() {
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: a */
        public void mo78580a(InterfaceC15216m0.c cVar) {
            Iterator it = C15218o.this.f82169h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).mo78708b(C17581q0.m85838a(cVar));
            }
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: c */
        public void mo78581c(C17587t0 c17587t0) {
            Iterator it = C15218o.this.f82169h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).mo78709c(c17587t0);
            }
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: f */
        public void mo78582f() {
            Iterator it = C15218o.this.f82169h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).mo78710f();
            }
        }

        @Override // p428k3.InterfaceC15216m0.a
        /* JADX INFO: renamed from: i */
        public void mo78583i() {
            Iterator it = C15218o.this.f82169h.iterator();
            while (it.hasNext()) {
                ((e) it.next()).mo78711i();
            }
        }

        public /* synthetic */ c(C15218o c15218o, a aVar) {
            this();
        }
    }

    public /* synthetic */ C15218o(b bVar, a aVar) {
        this(bVar);
    }
}
