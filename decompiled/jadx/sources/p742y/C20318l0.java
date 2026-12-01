package p742y;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.C0666c;
import androidx.camera.core.C0669f;
import androidx.camera.core.InterfaceC0667d;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import com.baidu.navisdk.util.common.ScreenUtil;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;
import p022b0.AbstractC1418s2;
import p022b0.AbstractC1440y0;
import p022b0.C1373h1;
import p022b0.C1393m1;
import p022b0.C1398n2;
import p022b0.C1425u1;
import p022b0.C1445z1;
import p022b0.InterfaceC1357d3;
import p022b0.InterfaceC1362e3;
import p022b0.InterfaceC1364f0;
import p022b0.InterfaceC1368g0;
import p022b0.InterfaceC1381j1;
import p022b0.InterfaceC1385k1;
import p022b0.InterfaceC1420t0;
import p022b0.InterfaceC1421t1;
import p038c0.C2082p;
import p270d0.C12936a;
import p318f0.InterfaceC13467m;
import p401j0.C14713d;
import p484n0.C16371a;
import p484n0.C16373c;
import p484n0.C16374d;
import p484n0.InterfaceC16372b;
import p614rp.C18237m;
import p630t1.C18595i;
import retrofit2.C18113c0;

/* JADX INFO: renamed from: y.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C20318l0 extends AbstractC20312j2 {

    /* JADX INFO: renamed from: w */
    public static final d f100221w = new d();

    /* JADX INFO: renamed from: x */
    public static final Boolean f100222x = null;

    /* JADX INFO: renamed from: q */
    public final AbstractC20328o0 f100223q;

    /* JADX INFO: renamed from: r */
    public final Object f100224r;

    /* JADX INFO: renamed from: s */
    public a f100225s;

    /* JADX INFO: renamed from: t */
    public C1398n2.b f100226t;

    /* JADX INFO: renamed from: u */
    public AbstractC1440y0 f100227u;

    /* JADX INFO: renamed from: v */
    public C1398n2.c f100228v;

    /* JADX INFO: renamed from: y.l0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        default Size m95897a() {
            return null;
        }

        /* JADX INFO: renamed from: b */
        void mo76314b(InterfaceC0667d interfaceC0667d);
    }

    /* JADX INFO: renamed from: y.l0$b */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: renamed from: y.l0$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public static final Size f100230a;

        /* JADX INFO: renamed from: b */
        public static final C20286d0 f100231b;

        /* JADX INFO: renamed from: c */
        public static final C16373c f100232c;

        /* JADX INFO: renamed from: d */
        public static final C1373h1 f100233d;

        static {
            Size size = new Size(ScreenUtil.SCREEN_SIZE_Y_LARGE, 480);
            f100230a = size;
            C20286d0 c20286d0 = C20286d0.f100103d;
            f100231b = c20286d0;
            C16373c c16373cM82472a = new C16373c.a().m82474d(C16371a.f85605c).m82476f(new C16374d(C14713d.f80318c, 1)).m82472a();
            f100232c = c16373cM82472a;
            f100233d = new c().m95903h(size).m95906k(1).m95907l(0).m95905j(c16373cM82472a).m95904i(c20286d0).mo3050b();
        }

        /* JADX INFO: renamed from: a */
        public C1373h1 m95911a() {
            return f100233d;
        }
    }

    /* JADX INFO: renamed from: y.l0$e */
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    public C20318l0(C1373h1 c1373h1) {
        super(c1373h1);
        this.f100224r = new Object();
        if (((C1373h1) m95860j()).m7326Y(0) == 1) {
            this.f100223q = new C20331p0();
        } else {
            this.f100223q = new C0666c(c1373h1.m72096W(C12936a.m69825b()));
        }
        this.f100223q.m95933r(m95892h0());
        this.f100223q.m95934s(m95894j0());
    }

    /* JADX INFO: renamed from: Y */
    public static /* synthetic */ void m95883Y(C20318l0 c20318l0, C1398n2 c1398n2, C1398n2.g gVar) {
        if (c20318l0.m95857g() == null) {
            return;
        }
        c20318l0.m95887c0();
        c20318l0.f100223q.mo3093g();
        C1398n2.b bVarM95888d0 = c20318l0.m95888d0(c20318l0.m95859i(), (C1373h1) c20318l0.m95860j(), (AbstractC1418s2) C18595i.m90007g(c20318l0.m95855e()));
        c20318l0.f100226t = bVarM95888d0;
        c20318l0.m95848V(C20298g0.m95767a(new Object[]{bVarM95888d0.m7462o()}));
        c20318l0.m95841G();
    }

    /* JADX INFO: renamed from: Z */
    public static /* synthetic */ void m95884Z(C0669f c0669f, C0669f c0669f2) {
        c0669f.m3113j();
        if (c0669f2 != null) {
            c0669f2.m3113j();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static /* synthetic */ List m95886b0(Size size, List list, int i10) {
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.contains(size)) {
            arrayList.remove(size);
            arrayList.add(0, size);
        }
        return arrayList;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: I */
    public void mo3007I() {
        this.f100223q.m95926f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: K */
    public InterfaceC1357d3<?> mo3009K(InterfaceC1364f0 interfaceC1364f0, InterfaceC1357d3.a<?, ?, ?> aVar) {
        final Size sizeM95897a;
        Boolean boolM95891g0 = m95891g0();
        boolean zM7333a = interfaceC1364f0.mo7279g().m7333a(OnePixelShiftQuirk.class);
        AbstractC20328o0 abstractC20328o0 = this.f100223q;
        if (boolM95891g0 != null) {
            zM7333a = boolM95891g0.booleanValue();
        }
        abstractC20328o0.m95932q(zM7333a);
        synchronized (this.f100224r) {
            try {
                a aVar2 = this.f100225s;
                sizeM95897a = aVar2 != null ? aVar2.m95897a() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (sizeM95897a == null) {
            return aVar.mo3050b();
        }
        if (interfaceC1364f0.mo7286j(((Integer) aVar.mo3049a().mo7353h(InterfaceC1385k1.f6386k, 0)).intValue()) % 180 == 90) {
            sizeM95897a = new Size(sizeM95897a.getHeight(), sizeM95897a.getWidth());
        }
        InterfaceC1357d3 interfaceC1357d3Mo3050b = aVar.mo3050b();
        InterfaceC1420t0.a<Size> aVar3 = InterfaceC1385k1.f6389n;
        if (!interfaceC1357d3Mo3050b.mo7350e(aVar3)) {
            aVar.mo3049a().mo7586v(aVar3, sizeM95897a);
        }
        InterfaceC1357d3 interfaceC1357d3Mo3050b2 = aVar.mo3050b();
        InterfaceC1420t0.a aVar4 = InterfaceC1385k1.f6393r;
        if (interfaceC1357d3Mo3050b2.mo7350e(aVar4)) {
            C16373c c16373c = (C16373c) m95853c().mo7353h(aVar4, null);
            C16373c.a aVar5 = c16373c == null ? new C16373c.a() : C16373c.a.m82471b(c16373c);
            if (c16373c == null || c16373c.m82470d() == null) {
                aVar5.m82476f(new C16374d(sizeM95897a, 1));
            }
            if (c16373c == null) {
                aVar5.m82475e(new InterfaceC16372b() { // from class: y.i0
                    @Override // p484n0.InterfaceC16372b
                    /* JADX INFO: renamed from: a */
                    public final List mo82466a(List list, int i10) {
                        return C20318l0.m95886b0(sizeM95897a, list, i10);
                    }
                });
            }
            aVar.mo3049a().mo7586v(aVar4, aVar5.m82472a());
        }
        return aVar.mo3050b();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: N */
    public AbstractC1418s2 mo3011N(InterfaceC1420t0 interfaceC1420t0) {
        this.f100226t.m7454g(interfaceC1420t0);
        m95848V(C20298g0.m95767a(new Object[]{this.f100226t.m7462o()}));
        return m95855e().mo7360g().mo7364d(interfaceC1420t0).mo7361a();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: O */
    public AbstractC1418s2 mo3012O(AbstractC1418s2 abstractC1418s2, AbstractC1418s2 abstractC1418s3) {
        C1398n2.b bVarM95888d0 = m95888d0(m95859i(), (C1373h1) m95860j(), abstractC1418s2);
        this.f100226t = bVarM95888d0;
        m95848V(C20298g0.m95767a(new Object[]{bVarM95888d0.m7462o()}));
        return abstractC1418s2;
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: P */
    public void mo3013P() {
        m95887c0();
        this.f100223q.m95928j();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: S */
    public void mo95845S(Matrix matrix) {
        super.mo95845S(matrix);
        this.f100223q.m95937v(matrix);
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: T */
    public void mo95846T(Rect rect) {
        super.mo95846T(rect);
        this.f100223q.m95938w(rect);
    }

    /* JADX INFO: renamed from: c0 */
    public void m95887c0() {
        C2082p.m8933a();
        C1398n2.c cVar = this.f100228v;
        if (cVar != null) {
            cVar.m7473b();
            this.f100228v = null;
        }
        AbstractC1440y0 abstractC1440y0 = this.f100227u;
        if (abstractC1440y0 != null) {
            abstractC1440y0.mo7631d();
            this.f100227u = null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public C1398n2.b m95888d0(String str, C1373h1 c1373h1, AbstractC1418s2 abstractC1418s2) {
        C2082p.m8933a();
        Size sizeMo7358e = abstractC1418s2.mo7358e();
        Executor executor = (Executor) C18595i.m90007g(c1373h1.m72096W(C12936a.m69825b()));
        boolean z10 = true;
        int iM95890f0 = m95889e0() == 1 ? m95890f0() : 4;
        final C0669f c0669f = c1373h1.m7328a0() != null ? new C0669f(c1373h1.m7328a0().m95753a(sizeMo7358e.getWidth(), sizeMo7358e.getHeight(), m95862m(), iM95890f0, 0L)) : new C0669f(C20287d1.m95759a(sizeMo7358e.getWidth(), sizeMo7358e.getHeight(), m95862m(), iM95890f0));
        boolean zM95893i0 = m95857g() != null ? m95893i0(m95857g()) : false;
        int height = zM95893i0 ? sizeMo7358e.getHeight() : sizeMo7358e.getWidth();
        int width = zM95893i0 ? sizeMo7358e.getWidth() : sizeMo7358e.getHeight();
        int i10 = m95892h0() == 2 ? 1 : 35;
        boolean z11 = m95862m() == 35 && m95892h0() == 2;
        if (m95862m() != 35 || ((m95857g() == null || m95866q(m95857g()) == 0) && !Boolean.TRUE.equals(m95891g0()))) {
            z10 = false;
        }
        final C0669f c0669f2 = (z11 || z10) ? new C0669f(C20287d1.m95759a(height, width, i10, c0669f.mo55f())) : null;
        if (c0669f2 != null) {
            this.f100223q.m95935t(c0669f2);
        }
        m95896l0();
        c0669f.mo54e(this.f100223q, executor);
        C1398n2.b bVarM7447p = C1398n2.b.m7447p(c1373h1, abstractC1418s2.mo7358e());
        if (abstractC1418s2.mo7357d() != null) {
            bVarM7447p.m7454g(abstractC1418s2.mo7357d());
        }
        AbstractC1440y0 abstractC1440y0 = this.f100227u;
        if (abstractC1440y0 != null) {
            abstractC1440y0.mo7631d();
        }
        C1393m1 c1393m1 = new C1393m1(c0669f.getSurface(), sizeMo7358e, m95862m());
        this.f100227u = c1393m1;
        c1393m1.m7638k().mo245e(new Runnable() { // from class: y.j0
            @Override // java.lang.Runnable
            public final void run() {
                C20318l0.m95884Z(c0669f, c0669f2);
            }
        }, C12936a.m69827d());
        bVarM7447p.m7465s(abstractC1418s2.mo7356c());
        bVarM7447p.m7460m(this.f100227u, abstractC1418s2.mo7355b(), null, -1);
        C1398n2.c cVar = this.f100228v;
        if (cVar != null) {
            cVar.m7473b();
        }
        C1398n2.c cVar2 = new C1398n2.c(new C1398n2.d() { // from class: y.k0
            @Override // p022b0.C1398n2.d
            /* JADX INFO: renamed from: a */
            public final void mo7472a(C1398n2 c1398n2, C1398n2.g gVar) {
                C20318l0.m95883Y(this.f100211a, c1398n2, gVar);
            }
        });
        this.f100228v = cVar2;
        bVarM7447p.m7464r(cVar2);
        return bVarM7447p;
    }

    /* JADX INFO: renamed from: e0 */
    public int m95889e0() {
        return ((C1373h1) m95860j()).m7326Y(0);
    }

    /* JADX INFO: renamed from: f0 */
    public int m95890f0() {
        return ((C1373h1) m95860j()).m7327Z(6);
    }

    /* JADX INFO: renamed from: g0 */
    public Boolean m95891g0() {
        return ((C1373h1) m95860j()).m7329b0(f100222x);
    }

    /* JADX INFO: renamed from: h0 */
    public int m95892h0() {
        return ((C1373h1) m95860j()).m7330c0(1);
    }

    /* JADX INFO: renamed from: i0 */
    public final boolean m95893i0(InterfaceC1368g0 interfaceC1368g0) {
        return m95894j0() && m95866q(interfaceC1368g0) % 180 != 0;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m95894j0() {
        return ((C1373h1) m95860j()).m7331d0(Boolean.FALSE).booleanValue();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: k */
    public InterfaceC1357d3<?> mo3020k(boolean z10, InterfaceC1362e3 interfaceC1362e3) {
        d dVar = f100221w;
        InterfaceC1420t0 interfaceC1420t0Mo7273a = interfaceC1362e3.mo7273a(dVar.m95911a().mo7255O(), 1);
        if (z10) {
            interfaceC1420t0Mo7273a = InterfaceC1420t0.m7580z(interfaceC1420t0Mo7273a, dVar.m95911a());
        }
        if (interfaceC1420t0Mo7273a == null) {
            return null;
        }
        return mo3035z(interfaceC1420t0Mo7273a).mo3050b();
    }

    /* JADX INFO: renamed from: k0 */
    public void m95895k0(Executor executor, final a aVar) {
        synchronized (this.f100224r) {
            try {
                this.f100223q.m95931p(executor, new a() { // from class: y.h0
                    @Override // p742y.C20318l0.a
                    /* JADX INFO: renamed from: b */
                    public final void mo76314b(InterfaceC0667d interfaceC0667d) {
                        aVar.mo76314b(interfaceC0667d);
                    }
                });
                if (this.f100225s == null) {
                    m95839E();
                }
                this.f100225s = aVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m95896l0() {
        InterfaceC1368g0 interfaceC1368g0M95857g = m95857g();
        if (interfaceC1368g0M95857g != null) {
            this.f100223q.m95936u(m95866q(interfaceC1368g0M95857g));
        }
    }

    public String toString() {
        return "ImageAnalysis:" + m95864o();
    }

    @Override // p742y.AbstractC20312j2
    /* JADX INFO: renamed from: z */
    public InterfaceC1357d3.a<?, ?, ?> mo3035z(InterfaceC1420t0 interfaceC1420t0) {
        return c.m95898d(interfaceC1420t0);
    }

    /* JADX INFO: renamed from: y.l0$c */
    public static final class c implements InterfaceC1357d3.a<C20318l0, C1373h1, c> {

        /* JADX INFO: renamed from: a */
        public final C1425u1 f100229a;

        public c(C1425u1 c1425u1) {
            this.f100229a = c1425u1;
            Class cls = (Class) c1425u1.mo7353h(InterfaceC13467m.f75434G, null);
            if (cls != null && !cls.equals(C20318l0.class)) {
                C18113c0.m88308a("Invalid target class configuration for ", this, ": ", cls);
                throw null;
            }
            m95902g(InterfaceC1362e3.b.IMAGE_ANALYSIS);
            m95908m(C20318l0.class);
        }

        /* JADX INFO: renamed from: d */
        public static c m95898d(InterfaceC1420t0 interfaceC1420t0) {
            return new c(C1425u1.m7594c0(interfaceC1420t0));
        }

        @Override // p742y.InterfaceC20290e0
        /* JADX INFO: renamed from: a */
        public InterfaceC1421t1 mo3049a() {
            return this.f100229a;
        }

        /* JADX INFO: renamed from: c */
        public C20318l0 m95899c() {
            C1373h1 c1373h1Mo3050b = mo3050b();
            InterfaceC1385k1.m7381k(c1373h1Mo3050b);
            return new C20318l0(c1373h1Mo3050b);
        }

        @Override // p022b0.InterfaceC1357d3.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public C1373h1 mo3050b() {
            return new C1373h1(C1445z1.m7646a0(this.f100229a));
        }

        /* JADX INFO: renamed from: f */
        public c m95901f(int i10) {
            mo3049a().mo7586v(C1373h1.f6336J, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: g */
        public c m95902g(InterfaceC1362e3.b bVar) {
            mo3049a().mo7586v(InterfaceC1357d3.f6276B, bVar);
            return this;
        }

        /* JADX INFO: renamed from: h */
        public c m95903h(Size size) {
            mo3049a().mo7586v(InterfaceC1385k1.f6390o, size);
            return this;
        }

        /* JADX INFO: renamed from: i */
        public c m95904i(C20286d0 c20286d0) {
            if (Objects.equals(C20286d0.f100103d, c20286d0)) {
                mo3049a().mo7586v(InterfaceC1381j1.f6378i, c20286d0);
                return this;
            }
            C18237m.m88688a("ImageAnalysis currently only supports SDR");
            return null;
        }

        /* JADX INFO: renamed from: j */
        public c m95905j(C16373c c16373c) {
            mo3049a().mo7586v(InterfaceC1385k1.f6393r, c16373c);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public c m95906k(int i10) {
            mo3049a().mo7586v(InterfaceC1357d3.f6283x, Integer.valueOf(i10));
            return this;
        }

        @Deprecated
        /* JADX INFO: renamed from: l */
        public c m95907l(int i10) {
            if (i10 == -1) {
                i10 = 0;
            }
            mo3049a().mo7586v(InterfaceC1385k1.f6385j, Integer.valueOf(i10));
            return this;
        }

        /* JADX INFO: renamed from: m */
        public c m95908m(Class<C20318l0> cls) {
            mo3049a().mo7586v(InterfaceC13467m.f75434G, cls);
            if (mo3049a().mo7353h(InterfaceC13467m.f75433F, null) == null) {
                m95909n(cls.getCanonicalName() + "-" + UUID.randomUUID());
            }
            return this;
        }

        /* JADX INFO: renamed from: n */
        public c m95909n(String str) {
            mo3049a().mo7586v(InterfaceC13467m.f75433F, str);
            return this;
        }

        /* JADX INFO: renamed from: o */
        public c m95910o(int i10) {
            mo3049a().mo7586v(InterfaceC1385k1.f6386k, Integer.valueOf(i10));
            return this;
        }

        public c() {
            this(C1425u1.m7593b0());
        }
    }
}
