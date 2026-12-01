package androidx.media3.effect;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.common.C1072a;
import androidx.media3.effect.C1087l;
import androidx.media3.effect.InterfaceC1085j;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kg.AbstractC15407z;
import p518og.C16853q;
import p567q2.C17564i;
import p567q2.C17567j0;
import p567q2.C17581q0;
import p567q2.C17586t;
import p567q2.InterfaceC17551b0;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17574n;
import p567q2.InterfaceC17579p0;
import p567q2.InterfaceC17583r0;
import p567q2.InterfaceC17584s;
import p567q2.InterfaceC17585s0;
import p631t2.C18598a;
import p631t2.C18617j0;
import p631t2.C18632r;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18631q0;
import p718x2.C19874l;
import p718x2.C19894q;
import p718x2.C19933z2;

/* JADX INFO: renamed from: androidx.media3.effect.l */
/* JADX INFO: loaded from: classes.dex */
public final class C1087l implements InterfaceC17585s0 {

    /* JADX INFO: renamed from: a */
    public final Context f4966a;

    /* JADX INFO: renamed from: b */
    public final C17564i f4967b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17584s f4968c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC17570l f4969d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC17585s0.b f4970e;

    /* JADX INFO: renamed from: f */
    public final Executor f4971f;

    /* JADX INFO: renamed from: g */
    public final SparseArray<InterfaceC17583r0> f4972g;

    /* JADX INFO: renamed from: h */
    public final ExecutorService f4973h;

    /* JADX INFO: renamed from: i */
    public final DefaultVideoFrameProcessor.Factory f4974i;

    /* JADX INFO: renamed from: j */
    public final Queue<C19933z2> f4975j;

    /* JADX INFO: renamed from: k */
    public final SparseArray<d> f4976k;

    /* JADX INFO: renamed from: l */
    public final boolean f4977l;

    /* JADX INFO: renamed from: m */
    public List<InterfaceC17574n> f4978m;

    /* JADX INFO: renamed from: n */
    public InterfaceC17579p0 f4979n;

    /* JADX INFO: renamed from: o */
    public InterfaceC17583r0 f4980o;

    /* JADX INFO: renamed from: p */
    public InterfaceC1092q f4981p;

    /* JADX INFO: renamed from: q */
    public C18617j0 f4982q;

    /* JADX INFO: renamed from: r */
    public boolean f4983r;

    /* JADX INFO: renamed from: s */
    public boolean f4984s;

    /* JADX INFO: renamed from: t */
    public long f4985t;

    /* JADX INFO: renamed from: u */
    public volatile boolean f4986u;

    /* JADX INFO: renamed from: androidx.media3.effect.l$a */
    public class a implements InterfaceC17583r0.c {
        public a() {
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: a */
        public void mo5570a(final long j10, final boolean z10) {
            if (j10 == 0) {
                C1087l.this.f4986u = true;
            }
            C1087l.this.f4985t = j10;
            C1087l.this.f4971f.execute(new Runnable() { // from class: x2.i2
                @Override // java.lang.Runnable
                public final void run() {
                    C1087l.this.f4970e.mo78689a(j10, z10);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: b */
        public void mo5571b(C17581q0 c17581q0) {
            C1087l.this.m5719D(c17581q0);
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: c */
        public void mo5572c() {
            C1087l.this.f4971f.execute(new Runnable() { // from class: x2.g2
                @Override // java.lang.Runnable
                public final void run() {
                    C1087l.a aVar = this.f98687a;
                    C1087l.this.f4970e.mo78693c(C1087l.this.f4985t);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: d */
        public void mo5573d(final int i10, final int i11) {
            C1087l.this.f4971f.execute(new Runnable() { // from class: x2.h2
                @Override // java.lang.Runnable
                public final void run() {
                    C1087l.this.f4970e.mo78695d(i10, i11);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: e */
        public void mo5574e(final float f10) {
            C1087l.this.f4971f.execute(new Runnable() { // from class: x2.f2
                @Override // java.lang.Runnable
                public final void run() {
                    C1087l.this.f4970e.mo78696e(f10);
                }
            });
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: f */
        public void mo5730f(int i10, C1072a c1072a, List<InterfaceC17574n> list) {
            C1087l.this.m5724I();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.l$b */
    public class b implements InterfaceC1092q.a {
        public b() {
        }

        @Override // androidx.media3.effect.InterfaceC1092q.a
        /* JADX INFO: renamed from: b */
        public void mo5731b(C17581q0 c17581q0) {
            C1087l.this.m5719D(c17581q0);
        }

        @Override // androidx.media3.effect.InterfaceC1092q.a
        /* JADX INFO: renamed from: c */
        public void mo5732c() {
            C1087l.this.m5722G();
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.l$c */
    public class c implements InterfaceC17583r0.c {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f4989a;

        public c(int i10) {
            this.f4989a = i10;
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: b */
        public void mo5571b(C17581q0 c17581q0) {
            C1087l.this.m5719D(c17581q0);
        }

        @Override // p567q2.InterfaceC17583r0.c
        /* JADX INFO: renamed from: c */
        public void mo5572c() {
            C1087l.this.m5721F(this.f4989a);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.l$d */
    public static final class d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1085j f4991a;

        /* JADX INFO: renamed from: b */
        public final long f4992b;

        public d(InterfaceC1085j interfaceC1085j, long j10) {
            this.f4991a = interfaceC1085j;
            this.f4992b = j10;
        }

        /* JADX INFO: renamed from: a */
        public void m5733a() {
            this.f4991a.mo5624k(this.f4992b);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.l$e */
    public static final class e implements InterfaceC17585s0.a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17583r0.b f4993a;

        public e(InterfaceC17583r0.b bVar) {
            this.f4993a = bVar;
        }

        @Override // p567q2.InterfaceC17585s0.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C1087l mo5563a(Context context, C17564i c17564i, InterfaceC17570l interfaceC17570l, InterfaceC17585s0.b bVar, Executor executor, long j10, boolean z10) {
            return new C1087l(context, this.f4993a, c17564i, interfaceC17570l, bVar, executor, z10, null);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.l$f */
    public static final class f implements InterfaceC17584s {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17584s f4994a = new C19894q();

        /* JADX INFO: renamed from: b */
        public EGLContext f4995b;

        @Override // p567q2.InterfaceC17584s
        /* JADX INFO: renamed from: a */
        public EGLSurface mo5735a(EGLDisplay eGLDisplay, Object obj, int i10, boolean z10) throws C18632r.a {
            return this.f4994a.mo5735a(eGLDisplay, obj, i10, z10);
        }

        @Override // p567q2.InterfaceC17584s
        /* JADX INFO: renamed from: b */
        public C17586t mo5736b(int i10, int i11, int i12) throws C18632r.a {
            return this.f4994a.mo5736b(i10, i11, i12);
        }

        @Override // p567q2.InterfaceC17584s
        /* JADX INFO: renamed from: c */
        public EGLSurface mo5737c(EGLContext eGLContext, EGLDisplay eGLDisplay) throws C18632r.a {
            return this.f4994a.mo5737c(eGLContext, eGLDisplay);
        }

        @Override // p567q2.InterfaceC17584s
        /* JADX INFO: renamed from: d */
        public EGLContext mo5738d(EGLDisplay eGLDisplay, int i10, int[] iArr) throws C18632r.a {
            if (this.f4995b == null) {
                this.f4995b = this.f4994a.mo5738d(eGLDisplay, i10, iArr);
            }
            return this.f4995b;
        }

        @Override // p567q2.InterfaceC17584s
        /* JADX INFO: renamed from: e */
        public void mo5739e(EGLDisplay eGLDisplay) throws C18632r.a {
            EGLContext eGLContext = this.f4995b;
            if (eGLContext != null) {
                C18632r.m90271A(eGLDisplay, eGLContext);
            }
        }
    }

    public C1087l(Context context, InterfaceC17583r0.b bVar, C17564i c17564i, InterfaceC17570l interfaceC17570l, InterfaceC17585s0.b bVar2, Executor executor, boolean z10) {
        C18598a.m90012a(bVar instanceof DefaultVideoFrameProcessor.Factory);
        this.f4966a = context;
        this.f4967b = c17564i;
        this.f4969d = interfaceC17570l;
        this.f4970e = bVar2;
        this.f4971f = executor;
        this.f4977l = z10;
        this.f4985t = -9223372036854775807L;
        this.f4972g = new SparseArray<>();
        ScheduledExecutorService scheduledExecutorServiceM90375M0 = C18643w0.m90375M0("Effect:MultipleInputVideoGraph:Thread");
        this.f4973h = scheduledExecutorServiceM90375M0;
        f fVar = new f();
        this.f4968c = fVar;
        this.f4974i = ((DefaultVideoFrameProcessor.Factory) bVar).m5538l().m5541b(fVar).m5540a(scheduledExecutorServiceM90375M0).build();
        this.f4975j = new ArrayDeque();
        this.f4976k = new SparseArray<>();
        this.f4982q = C18617j0.f94461c;
        this.f4978m = AbstractC15407z.m79719C();
        this.f4979n = InterfaceC17579p0.f89701a;
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m5708q(C1087l c1087l) {
        c1087l.getClass();
        try {
            c1087l.f4968c.mo5739e(C18632r.m90279I());
        } catch (Exception e10) {
            C18642w.m90340e("MultiInputVG", "Error releasing GlObjectsProvider", e10);
        }
    }

    /* JADX INFO: renamed from: C */
    public final InterfaceC17583r0 m5718C(int i10) {
        C18598a.m90018g(C18643w0.m90440p(this.f4972g, i10));
        return this.f4972g.get(i10);
    }

    /* JADX INFO: renamed from: D */
    public final void m5719D(final Exception exc) {
        this.f4971f.execute(new Runnable() { // from class: x2.e2
            @Override // java.lang.Runnable
            public final void run() {
                C1087l c1087l = this.f98670a;
                Exception exc2 = exc;
                c1087l.f4970e.mo78691b(exc2 instanceof C17581q0 ? (C17581q0) exc2 : C17581q0.m85838a(exc2));
            }
        });
    }

    /* JADX INFO: renamed from: E */
    public final void m5720E(int i10, long j10) {
        C18598a.m90018g(C18643w0.m90440p(this.f4976k, i10));
        this.f4976k.get(i10).m5733a();
        this.f4976k.remove(i10);
        m5724I();
    }

    /* JADX INFO: renamed from: F */
    public final void m5721F(int i10) {
        ((InterfaceC1092q) C18598a.m90016e(this.f4981p)).mo5621d(i10);
    }

    /* JADX INFO: renamed from: G */
    public final void m5722G() {
        this.f4983r = true;
        if (this.f4975j.isEmpty()) {
            ((InterfaceC17583r0) C18598a.m90016e(this.f4980o)).mo5520f();
        } else {
            m5724I();
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m5723H(InterfaceC1085j interfaceC1085j, C17586t c17586t, long j10, long j11) {
        C18598a.m90018g(!this.f4983r);
        C19874l.m94509e("Compositor", "OutputTextureRendered", j10);
        this.f4975j.add(new C19933z2(c17586t, j10));
        this.f4976k.put(c17586t.f89708a, new d(interfaceC1085j, j10));
        m5724I();
    }

    /* JADX INFO: renamed from: I */
    public final void m5724I() {
        C19933z2 c19933z2Peek = this.f4975j.peek();
        if (c19933z2Peek == null) {
            return;
        }
        InterfaceC17583r0 interfaceC17583r0 = (InterfaceC17583r0) C18598a.m90020i(this.f4980o);
        C17586t c17586t = c19933z2Peek.f98832a;
        int i10 = c17586t.f89711d;
        int i11 = c17586t.f89712e;
        if (i10 != this.f4982q.m90172b() || i11 != this.f4982q.m90171a()) {
            interfaceC17583r0.mo5523i(3, new C1072a.b().m5460V(this.f4967b).m5453D0(i10).m5472h0(i11).m5454P(), this.f4978m, 0L);
            this.f4982q = new C18617j0(i10, i11);
        }
        if (interfaceC17583r0.mo5521g(c19933z2Peek.f98832a.f89708a, c19933z2Peek.f98833b)) {
            this.f4975j.remove();
            if (this.f4983r && this.f4975j.isEmpty()) {
                interfaceC17583r0.mo5520f();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m5725J(int i10, InterfaceC1085j interfaceC1085j, C17586t c17586t, long j10) {
        C19874l.m94509e("VideoFrameProcessor", "OutputTextureRendered", j10);
        ((InterfaceC1092q) C18598a.m90016e(this.f4981p)).mo5620c(i10, interfaceC1085j, c17586t, this.f4967b, j10);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: a */
    public void mo5549a(long j10) {
        ((InterfaceC17583r0) C18598a.m90016e(this.f4980o)).mo5515a(j10);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: b */
    public void mo5550b() throws C17581q0 {
        C18598a.m90018g(this.f4972g.size() == 0 && this.f4981p == null && this.f4980o == null && !this.f4984s);
        DefaultVideoFrameProcessor defaultVideoFrameProcessorMo5537a = this.f4974i.mo5537a(this.f4966a, this.f4969d, this.f4967b, this.f4977l, C16853q.m84205a(), new a());
        this.f4980o = defaultVideoFrameProcessorMo5537a;
        defaultVideoFrameProcessorMo5537a.mo5522h(new InterfaceC17551b0() { // from class: x2.a2
            @Override // p567q2.InterfaceC17551b0
            /* JADX INFO: renamed from: a */
            public final void mo85637a(int i10, long j10) {
                this.f98644a.m5720E(i10, j10);
            }
        });
        C1080e c1080e = new C1080e(this.f4966a, this.f4968c, this.f4973h, new b(), new InterfaceC1085j.a() { // from class: x2.b2
            @Override // androidx.media3.effect.InterfaceC1085j.a
            /* JADX INFO: renamed from: a */
            public final void mo5687a(InterfaceC1085j interfaceC1085j, C17586t c17586t, long j10, long j11) {
                this.f98649a.m5723H(interfaceC1085j, c17586t, j10, j11);
            }
        }, 1);
        this.f4981p = c1080e;
        c1080e.mo5626m(this.f4979n);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: c */
    public void mo5551c(C17567j0 c17567j0) {
        ((InterfaceC17583r0) C18598a.m90016e(this.f4980o)).mo5517c(c17567j0);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: d */
    public boolean mo5552d(int i10) {
        return m5718C(i10).mo5524j();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: e */
    public void mo5553e() {
        throw new UnsupportedOperationException();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: f */
    public void mo5554f(int i10, int i11, C1072a c1072a, List<InterfaceC17574n> list, long j10) {
        m5718C(i10).mo5523i(i11, c1072a, list, j10);
    }

    @Override // p567q2.InterfaceC17585s0
    public void flush() {
        for (int i10 = 0; i10 < this.f4972g.size(); i10++) {
            SparseArray<InterfaceC17583r0> sparseArray = this.f4972g;
            sparseArray.get(sparseArray.keyAt(i10)).flush();
        }
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: g */
    public void mo5555g(List<InterfaceC17574n> list) {
        this.f4978m = list;
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: h */
    public boolean mo5556h(int i10, Bitmap bitmap, InterfaceC18631q0 interfaceC18631q0) {
        return m5718C(i10).mo5516b(bitmap, interfaceC18631q0);
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: i */
    public Surface mo5557i(int i10) {
        return m5718C(i10).mo5518d();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: j */
    public boolean mo5558j() {
        return this.f4986u;
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: k */
    public void mo5559k(InterfaceC17579p0 interfaceC17579p0) {
        this.f4979n = interfaceC17579p0;
        InterfaceC1092q interfaceC1092q = this.f4981p;
        if (interfaceC1092q != null) {
            interfaceC1092q.mo5626m(interfaceC17579p0);
        }
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: l */
    public int mo5560l(int i10) {
        return m5718C(i10).mo5525k();
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: m */
    public void mo5561m(final int i10) throws C17581q0 {
        C18598a.m90018g(!C18643w0.m90440p(this.f4972g, i10));
        ((InterfaceC1092q) C18598a.m90016e(this.f4981p)).mo5619b(i10);
        this.f4972g.put(i10, this.f4974i.m5538l().m5542c(new InterfaceC1085j.a() { // from class: x2.c2
            @Override // androidx.media3.effect.InterfaceC1085j.a
            /* JADX INFO: renamed from: a */
            public final void mo5687a(InterfaceC1085j interfaceC1085j, C17586t c17586t, long j10, long j11) {
                this.f98657a.m5725J(i10, interfaceC1085j, c17586t, j10);
            }
        }, 2).build().mo5537a(this.f4966a, InterfaceC17570l.f89553a, this.f4967b, true, this.f4971f, new c(i10)));
    }

    @Override // p567q2.InterfaceC17585s0
    /* JADX INFO: renamed from: n */
    public void mo5562n(int i10) {
        m5718C(i10).mo5520f();
    }

    @Override // p567q2.InterfaceC17585s0
    public void release() {
        if (this.f4984s) {
            return;
        }
        for (int i10 = 0; i10 < this.f4972g.size(); i10++) {
            SparseArray<InterfaceC17583r0> sparseArray = this.f4972g;
            sparseArray.get(sparseArray.keyAt(i10)).release();
        }
        InterfaceC1092q interfaceC1092q = this.f4981p;
        if (interfaceC1092q != null) {
            interfaceC1092q.release();
            this.f4981p = null;
        }
        InterfaceC17583r0 interfaceC17583r0 = this.f4980o;
        if (interfaceC17583r0 != null) {
            interfaceC17583r0.release();
            this.f4980o = null;
        }
        this.f4973h.submit(new Runnable() { // from class: x2.d2
            @Override // java.lang.Runnable
            public final void run() {
                C1087l.m5708q(this.f98663a);
            }
        });
        this.f4973h.shutdown();
        try {
            this.f4973h.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            C18642w.m90339d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.f4984s = true;
    }

    public /* synthetic */ C1087l(Context context, InterfaceC17583r0.b bVar, C17564i c17564i, InterfaceC17570l interfaceC17570l, InterfaceC17585s0.b bVar2, Executor executor, boolean z10, a aVar) {
        this(context, bVar, c17564i, interfaceC17570l, bVar2, executor, z10);
    }
}
