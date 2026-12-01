package androidx.media3.effect;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.C1072a;
import androidx.media3.effect.DefaultVideoFrameProcessor;
import com.baidu.p055ar.C3007c0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kg.AbstractC15407z;
import kg.C15369i0;
import p490n6.C16412h0;
import p567q2.C17564i;
import p567q2.C17567j0;
import p567q2.C17581q0;
import p567q2.C17582r;
import p567q2.C17591x;
import p567q2.InterfaceC17551b0;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17574n;
import p567q2.InterfaceC17583r0;
import p567q2.InterfaceC17584s;
import p614rp.C18237m;
import p631t2.C18598a;
import p631t2.C18620l;
import p631t2.C18632r;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18631q0;
import p718x2.C19826a0;
import p718x2.C19874l;
import p718x2.C19878m;
import p718x2.C19894q;
import p718x2.C19906t;
import p718x2.InterfaceC19885n2;
import p718x2.InterfaceC19920w1;
import p718x2.InterfaceC19924x1;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultVideoFrameProcessor implements InterfaceC17583r0 {

    /* JADX INFO: renamed from: b */
    public final Context f4757b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC17584s f4758c;

    /* JADX INFO: renamed from: d */
    public final boolean f4759d;

    /* JADX INFO: renamed from: e */
    public final EGLDisplay f4760e;

    /* JADX INFO: renamed from: f */
    public final C1086k f4761f;

    /* JADX INFO: renamed from: g */
    public final C1093r f4762g;

    /* JADX INFO: renamed from: h */
    public final InterfaceC17583r0.c f4763h;

    /* JADX INFO: renamed from: i */
    public final Executor f4764i;

    /* JADX INFO: renamed from: j */
    public final boolean f4765j;

    /* JADX INFO: renamed from: k */
    public final C1082g f4766k;

    /* JADX INFO: renamed from: m */
    public final C18620l f4768m;

    /* JADX INFO: renamed from: n */
    public C1074b f4769n;

    /* JADX INFO: renamed from: o */
    public C1074b f4770o;

    /* JADX INFO: renamed from: p */
    public boolean f4771p;

    /* JADX INFO: renamed from: q */
    public Runnable f4772q;

    /* JADX INFO: renamed from: t */
    public final C17564i f4775t;

    /* JADX INFO: renamed from: u */
    public final InterfaceC17570l f4776u;

    /* JADX INFO: renamed from: v */
    public final C1088m f4777v;

    /* JADX INFO: renamed from: w */
    public volatile C17582r f4778w;

    /* JADX INFO: renamed from: x */
    public volatile boolean f4779x;

    /* JADX INFO: renamed from: y */
    public volatile boolean f4780y;

    /* JADX INFO: renamed from: r */
    public final List<InterfaceC17574n> f4773r = new ArrayList();

    /* JADX INFO: renamed from: s */
    public final Object f4774s = new Object();

    /* JADX INFO: renamed from: l */
    public final List<InterfaceC1084i> f4767l = new ArrayList();

    /* JADX INFO: renamed from: androidx.media3.effect.DefaultVideoFrameProcessor$a */
    public class C1073a implements C1082g.b {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Executor f4799a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC17583r0.c f4800b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C1093r f4801c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1088m f4802d;

        public C1073a(Executor executor, InterfaceC17583r0.c cVar, C1093r c1093r, C1088m c1088m) {
            this.f4799a = executor;
            this.f4800b = cVar;
            this.f4801c = c1093r;
            this.f4802d = c1088m;
        }

        @Override // androidx.media3.effect.C1082g.b
        /* JADX INFO: renamed from: a */
        public void mo5544a() {
            if (!DefaultVideoFrameProcessor.this.f4779x) {
                C1093r c1093r = this.f4801c;
                final DefaultVideoFrameProcessor defaultVideoFrameProcessor = DefaultVideoFrameProcessor.this;
                c1093r.m5764j(new C1093r.b() { // from class: x2.n0
                    @Override // androidx.media3.effect.C1093r.b
                    public final void run() throws C17581q0 {
                        defaultVideoFrameProcessor.m5513B();
                    }
                });
            } else {
                Executor executor = this.f4799a;
                final InterfaceC17583r0.c cVar = this.f4800b;
                Objects.requireNonNull(cVar);
                executor.execute(new Runnable() { // from class: x2.m0
                    @Override // java.lang.Runnable
                    public final void run() {
                        cVar.mo5572c();
                    }
                });
                C19874l.m94509e("VideoFrameProcessor", "SignalEnded", Long.MIN_VALUE);
            }
        }

        @Override // androidx.media3.effect.C1082g.b
        /* JADX INFO: renamed from: b */
        public void mo5545b(long j10) {
            C1088m c1088m = this.f4802d;
            if (c1088m == null) {
                return;
            }
            c1088m.m5742r(j10);
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.DefaultVideoFrameProcessor$b */
    public static final class C1074b {

        /* JADX INFO: renamed from: a */
        public final int f4804a;

        /* JADX INFO: renamed from: b */
        public final C1072a f4805b;

        /* JADX INFO: renamed from: c */
        public final List<InterfaceC17574n> f4806c;

        /* JADX INFO: renamed from: d */
        public final long f4807d;

        public C1074b(int i10, C1072a c1072a, List<InterfaceC17574n> list, long j10) {
            this.f4804a = i10;
            this.f4805b = c1072a;
            this.f4806c = list;
            this.f4807d = j10;
        }
    }

    static {
        C17591x.m85906a("media3.effect");
    }

    public DefaultVideoFrameProcessor(Context context, InterfaceC17584s interfaceC17584s, boolean z10, EGLDisplay eGLDisplay, C1086k c1086k, C1093r c1093r, InterfaceC17583r0.c cVar, Executor executor, C1082g c1082g, boolean z11, C17564i c17564i, InterfaceC17570l interfaceC17570l, C1088m c1088m) {
        this.f4757b = context;
        this.f4758c = interfaceC17584s;
        this.f4759d = z10;
        this.f4760e = eGLDisplay;
        this.f4761f = c1086k;
        this.f4762g = c1093r;
        this.f4763h = cVar;
        this.f4764i = executor;
        this.f4765j = z11;
        this.f4775t = c17564i;
        this.f4777v = c1088m;
        this.f4776u = interfaceC17570l;
        this.f4766k = c1082g;
        C18620l c18620l = new C18620l();
        this.f4768m = c18620l;
        c18620l.m90184f();
        c1082g.m5673H(new C1073a(executor, cVar, c1093r, c1088m));
    }

    /* JADX INFO: renamed from: C */
    public static Pair<EGLContext, EGLSurface> m5491C(InterfaceC17584s interfaceC17584s, EGLDisplay eGLDisplay, int i10, int[] iArr) throws C18632r.a {
        EGLContext eGLContextMo5738d = interfaceC17584s.mo5738d(eGLDisplay, i10, iArr);
        return Pair.create(eGLContextMo5738d, interfaceC17584s.mo5737c(eGLContextMo5738d, eGLDisplay));
    }

    /* JADX INFO: renamed from: D */
    public static Pair<EGLContext, EGLSurface> m5492D(InterfaceC17584s interfaceC17584s, EGLDisplay eGLDisplay, int[] iArr) throws C18632r.a {
        try {
            return m5491C(interfaceC17584s, eGLDisplay, 3, iArr);
        } catch (C18632r.a unused) {
            return m5491C(interfaceC17584s, eGLDisplay, 2, iArr);
        }
    }

    /* JADX INFO: renamed from: E */
    public static AbstractC15407z<InterfaceC1084i> m5493E(Context context, List<InterfaceC17574n> list, C17564i c17564i, C1082g c1082g) throws C17581q0 {
        AbstractC15407z.a aVar = new AbstractC15407z.a();
        AbstractC15407z.a aVar2 = new AbstractC15407z.a();
        AbstractC15407z.a aVar3 = new AbstractC15407z.a();
        for (int i10 = 0; i10 < list.size(); i10++) {
            InterfaceC17574n interfaceC17574n = list.get(i10);
            C18598a.m90013b(interfaceC17574n instanceof InterfaceC19920w1, "DefaultVideoFrameProcessor only supports GlEffects");
            InterfaceC19920w1 interfaceC19920w1 = (InterfaceC19920w1) interfaceC17574n;
            if (interfaceC19920w1 instanceof InterfaceC19924x1) {
                aVar2.mo79454a((InterfaceC19924x1) interfaceC19920w1);
            } else if (interfaceC19920w1 instanceof InterfaceC19885n2) {
                aVar3.mo79454a((InterfaceC19885n2) interfaceC19920w1);
            } else {
                boolean zM85714i = C17564i.m85714i(c17564i);
                AbstractC15407z abstractC15407zM79747m = aVar2.m79747m();
                AbstractC15407z abstractC15407zM79747m2 = aVar3.m79747m();
                if (!abstractC15407zM79747m.isEmpty() || !abstractC15407zM79747m2.isEmpty()) {
                    aVar.mo79454a(C19906t.m94527q(context, abstractC15407zM79747m, abstractC15407zM79747m2, zM85714i));
                    aVar2 = new AbstractC15407z.a();
                    aVar3 = new AbstractC15407z.a();
                }
                aVar.mo79454a(interfaceC19920w1.mo94516a(context, zM85714i));
            }
        }
        c1082g.m5674I(aVar2.m79747m(), aVar3.m79747m());
        return aVar.m79747m();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x007f  */
    /* JADX WARN: Code duplicated, block: B:18:0x009d  */
    /* JADX INFO: renamed from: F */
    public static DefaultVideoFrameProcessor m5494F(Context context, InterfaceC17570l interfaceC17570l, C17564i c17564i, int i10, boolean z10, C1093r c1093r, Executor executor, InterfaceC17583r0.c cVar, InterfaceC17584s interfaceC17584s, boolean z11, boolean z12, InterfaceC1085j.a aVar, int i11, boolean z13, boolean z14, boolean z15) throws C17581q0, C18632r.a {
        int i12;
        C17564i c17564i2;
        C1088m c1088m;
        Context context2;
        EGLDisplay eGLDisplayM90279I = C18632r.m90279I();
        boolean zM85714i = C17564i.m85714i(c17564i);
        Pair<EGLContext, EGLSurface> pairM5492D = m5492D(interfaceC17584s, eGLDisplayM90279I, zM85714i ? C18632r.f94519b : C18632r.f94518a);
        C17564i c17564iM85723a = c17564i.m85718a().m85727e(1).m85728f(null).m85723a();
        if (!zM85714i) {
            i12 = i10;
            if (i12 != 2) {
                c17564i2 = c17564i;
            }
            Objects.requireNonNull(cVar);
            C1086k c1086k = new C1086k(context, c17564i2, interfaceC17584s, c1093r, executor, new C19826a0(cVar), i12, z13, z14, z15);
            C1082g c1082g = new C1082g(context, eGLDisplayM90279I, (EGLContext) pairM5492D.first, (EGLSurface) pairM5492D.second, c17564i, c1093r, executor, cVar, aVar, i11, i10, z10);
            if (z12) {
                context2 = context;
                c1088m = new C1088m(context, zM85714i);
            } else {
                c1088m = null;
                context2 = context;
            }
            new DefaultVideoFrameProcessor(context2, interfaceC17584s, z11, eGLDisplayM90279I, c1086k, c1093r, cVar, executor, c1082g, z10, c17564i, interfaceC17570l, c1088m);
            return r1;
        }
        i12 = i10;
        c17564i2 = c17564iM85723a;
        Objects.requireNonNull(cVar);
        C1086k c1086k2 = new C1086k(context, c17564i2, interfaceC17584s, c1093r, executor, new C19826a0(cVar), i12, z13, z14, z15);
        C1082g c1082g2 = new C1082g(context, eGLDisplayM90279I, (EGLContext) pairM5492D.first, (EGLSurface) pairM5492D.second, c17564i, c1093r, executor, cVar, aVar, i11, i10, z10);
        if (z12) {
            context2 = context;
            c1088m = new C1088m(context, zM85714i);
        } else {
            c1088m = null;
            context2 = context;
        }
        new DefaultVideoFrameProcessor(context2, interfaceC17584s, z11, eGLDisplayM90279I, c1086k2, c1093r, cVar, executor, c1082g2, z10, c17564i, interfaceC17570l, c1088m);
        return r1;
    }

    /* JADX INFO: renamed from: G */
    public static String m5495G(int i10) {
        if (i10 == 1) {
            return "Surface";
        }
        if (i10 == 2) {
            return "Bitmap";
        }
        if (i10 == 3) {
            return "Texture ID";
        }
        if (i10 == 4) {
            return "Surface with automatic frame registration";
        }
        C16412h0.m82600a(String.valueOf(i10));
        return null;
    }

    /* JADX INFO: renamed from: H */
    public static boolean m5496H(C17564i c17564i, C17564i c17564i2) {
        if (c17564i.f89487a != 6 || c17564i2.f89487a == 6 || !C17564i.m85714i(c17564i)) {
            return false;
        }
        int i10 = c17564i2.f89489c;
        return i10 == 10 || i10 == 3;
    }

    /* JADX INFO: renamed from: I */
    public static boolean m5497I(C17564i c17564i, C17564i c17564i2) {
        return c17564i.equals(C17564i.f89480i) && c17564i2.f89487a == 6 && C17564i.m85714i(c17564i2);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m5502p(DefaultVideoFrameProcessor defaultVideoFrameProcessor) {
        defaultVideoFrameProcessor.f4766k.m5667B(((C1088m) C18643w0.m90423h(defaultVideoFrameProcessor.f4777v)).m5740p());
        defaultVideoFrameProcessor.f4777v.m5743s();
    }

    /* JADX INFO: renamed from: y */
    public static void m5510y(InterfaceC17584s interfaceC17584s, List<InterfaceC1084i> list, C1082g c1082g, C1093r c1093r, InterfaceC17583r0.c cVar, Executor executor) {
        ArrayList arrayList = new ArrayList(list);
        arrayList.add(c1082g);
        int i10 = 0;
        while (i10 < arrayList.size() - 1) {
            InterfaceC1084i interfaceC1084i = (InterfaceC1084i) arrayList.get(i10);
            i10++;
            InterfaceC1084i interfaceC1084i2 = (InterfaceC1084i) arrayList.get(i10);
            C1078c c1078c = new C1078c(interfaceC17584s, interfaceC1084i, interfaceC1084i2, c1093r);
            interfaceC1084i.mo5583l(c1078c);
            Objects.requireNonNull(cVar);
            interfaceC1084i.mo5580i(executor, new C19826a0(cVar));
            interfaceC1084i2.mo5585n(c1078c);
        }
    }

    /* JADX INFO: renamed from: z */
    public static void m5511z(C17564i c17564i, C17564i c17564i2) throws C17581q0 {
        if (C17564i.m85714i(c17564i)) {
            C18598a.m90012a(c17564i.f89487a == 6);
        }
        if (C17564i.m85714i(c17564i) || C17564i.m85714i(c17564i2)) {
            try {
                if (C18632r.m90277G() != 3) {
                    throw new C17581q0("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (C18632r.a e10) {
                throw C17581q0.m85838a(e10);
            }
        }
        C18598a.m90012a(c17564i.m85720g());
        C18598a.m90012a(c17564i.f89489c != 1);
        C18598a.m90012a(c17564i2.m85720g());
        C18598a.m90012a(c17564i2.f89489c != 1);
        if (C17564i.m85714i(c17564i) != C17564i.m85714i(c17564i2)) {
            C18598a.m90012a(m5496H(c17564i, c17564i2) || m5497I(c17564i, c17564i2));
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m5512A(final C1074b c1074b, boolean z10) throws C17581q0 {
        List<InterfaceC1084i> list;
        m5511z((C17564i) C18598a.m90016e(c1074b.f4805b.f4677E), this.f4775t);
        if (z10 || !this.f4773r.equals(c1074b.f4806c)) {
            if (!this.f4767l.isEmpty()) {
                int i10 = this.f4777v == null ? 0 : 1;
                while (true) {
                    int size = this.f4767l.size();
                    list = this.f4767l;
                    if (i10 >= size) {
                        break;
                    }
                    list.get(i10).release();
                    i10++;
                }
                list.clear();
            }
            C1088m c1088m = this.f4777v;
            if (c1088m != null) {
                this.f4767l.add(c1088m);
            }
            AbstractC15407z.a aVarM79745k = new AbstractC15407z.a().m79745k(c1074b.f4806c);
            InterfaceC17570l interfaceC17570l = this.f4776u;
            if (interfaceC17570l != InterfaceC17570l.f89553a) {
                aVarM79745k.mo79454a(new C19878m(interfaceC17570l, this.f4775t));
            }
            this.f4767l.addAll(m5493E(this.f4757b, aVarM79745k.m79747m(), this.f4775t, this.f4766k));
            this.f4761f.m5693f((InterfaceC1084i) C15369i0.m79512e(this.f4767l, this.f4766k));
            m5510y(this.f4758c, this.f4767l, this.f4766k, this.f4762g, this.f4763h, this.f4764i);
            this.f4773r.clear();
            this.f4773r.addAll(c1074b.f4806c);
        }
        this.f4761f.m5696i(c1074b.f4804a, new C17582r(c1074b.f4805b, c1074b.f4807d));
        this.f4768m.m90184f();
        synchronized (this.f4774s) {
            try {
                Runnable runnable = this.f4772q;
                if (runnable != null) {
                    runnable.run();
                    this.f4772q = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f4764i.execute(new Runnable() { // from class: x2.b0
            @Override // java.lang.Runnable
            public final void run() {
                DefaultVideoFrameProcessor defaultVideoFrameProcessor = this.f98645a;
                DefaultVideoFrameProcessor.C1074b c1074b2 = c1074b;
                defaultVideoFrameProcessor.f4763h.mo5730f(c1074b2.f4804a, c1074b2.f4805b, c1074b2.f4806c);
            }
        });
        C1074b c1074b2 = this.f4769n;
        if (c1074b2 == null || c1074b.f4805b.f4715z != c1074b2.f4805b.f4715z) {
            this.f4764i.execute(new Runnable() { // from class: x2.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98653a.f4763h.mo5574e(c1074b.f4805b.f4715z);
                }
            });
        }
        this.f4769n = c1074b;
    }

    /* JADX INFO: renamed from: B */
    public final void m5513B() throws C17581q0 {
        C1074b c1074b;
        this.f4762g.m5767m();
        synchronized (this.f4774s) {
            try {
                c1074b = this.f4770o;
                if (c1074b != null) {
                    this.f4770o = null;
                } else {
                    c1074b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c1074b != null) {
            m5512A(c1074b, false);
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m5514J() {
        try {
            try {
                this.f4761f.m5692e();
                for (int i10 = 0; i10 < this.f4767l.size(); i10++) {
                    this.f4767l.get(i10).release();
                }
                this.f4766k.release();
            } finally {
                if (this.f4759d) {
                    try {
                        this.f4758c.mo5739e(this.f4760e);
                    } catch (C18632r.a e10) {
                        C18642w.m90340e("DefaultFrameProcessor", "Error releasing GL objects", e10);
                    }
                }
            }
        } catch (Exception e11) {
            C18642w.m90340e("DefaultFrameProcessor", "Error releasing shader program", e11);
        }
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: a */
    public void mo5515a(final long j10) {
        C18598a.m90019h(!this.f4765j, "Calling this method is not allowed when renderFramesAutomatically is enabled");
        this.f4762g.m5766l(new C1093r.b() { // from class: x2.j0
            @Override // androidx.media3.effect.C1093r.b
            public final void run() {
                DefaultVideoFrameProcessor defaultVideoFrameProcessor = this.f98706a;
                defaultVideoFrameProcessor.f4766k.m5672G(defaultVideoFrameProcessor.f4758c, j10);
            }
        });
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: b */
    public boolean mo5516b(Bitmap bitmap, InterfaceC18631q0 interfaceC18631q0) {
        C18598a.m90018g(!this.f4779x);
        boolean z10 = false;
        if (!this.f4768m.m90183e() || this.f4780y) {
            return false;
        }
        if (C17564i.m85714i(this.f4775t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z10 = true;
            }
            C18598a.m90013b(z10, "VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.");
        }
        this.f4761f.m5688a().mo5594h(bitmap, (C17582r) C18598a.m90016e(this.f4778w), interfaceC18631q0);
        return true;
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: c */
    public void mo5517c(C17567j0 c17567j0) {
        this.f4766k.m5675J(c17567j0);
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: d */
    public Surface mo5518d() {
        return this.f4761f.m5690c();
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: e */
    public void mo5519e() {
        C1088m c1088m = this.f4777v;
        if (c1088m == null) {
            C18237m.m88688a("Replaying when enableReplayableCache is set to false");
        } else {
            if (c1088m.m5741q()) {
                return;
            }
            this.f4762g.m5764j(new C1093r.b() { // from class: x2.l0
                @Override // androidx.media3.effect.C1093r.b
                public final void run() {
                    DefaultVideoFrameProcessor.m5502p(this.f98743a);
                }
            });
        }
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: f */
    public void mo5520f() {
        C19874l.m94509e("VideoFrameProcessor", "ReceiveEndOfAllInput", Long.MIN_VALUE);
        C18598a.m90018g(!this.f4779x);
        this.f4779x = true;
        if (this.f4780y) {
            return;
        }
        this.f4761f.m5695h();
    }

    @Override // p567q2.InterfaceC17583r0
    public void flush() {
        if (this.f4761f.m5691d()) {
            this.f4779x = false;
            try {
                AbstractC1091p abstractC1091pM5688a = this.f4761f.m5688a();
                abstractC1091pM5688a.mo5653c();
                this.f4762g.m5759e();
                abstractC1091pM5688a.mo5656l();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                abstractC1091pM5688a.m5754n(new C1093r.b() { // from class: x2.f0
                    @Override // androidx.media3.effect.C1093r.b
                    public final void run() {
                        countDownLatch.countDown();
                    }
                });
                C1093r c1093r = this.f4762g;
                final C1082g c1082g = this.f4766k;
                Objects.requireNonNull(c1082g);
                c1093r.m5764j(new C1093r.b() { // from class: x2.g0
                    @Override // androidx.media3.effect.C1093r.b
                    public final void run() {
                        c1082g.flush();
                    }
                });
                countDownLatch.await();
                abstractC1091pM5688a.m5754n(null);
                this.f4762g.m5761g(new C1093r.b() { // from class: x2.h0
                    @Override // androidx.media3.effect.C1093r.b
                    public final void run() throws C17581q0 {
                        this.f98689a.m5513B();
                    }
                });
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                this.f4764i.execute(new Runnable() { // from class: x2.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f98697a.f4763h.mo5571b(new C17581q0(e10));
                    }
                });
            }
        }
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: g */
    public boolean mo5521g(int i10, long j10) {
        C18598a.m90018g(!this.f4779x);
        if (!this.f4768m.m90183e() || this.f4780y) {
            return false;
        }
        this.f4761f.m5688a().mo5752i(i10, j10);
        return true;
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: h */
    public void mo5522h(InterfaceC17551b0 interfaceC17551b0) {
        this.f4761f.m5694g(interfaceC17551b0);
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: i */
    public void mo5523i(int i10, C1072a c1072a, List<InterfaceC17574n> list, long j10) {
        if (this.f4780y) {
            return;
        }
        C19874l.m94510f("VideoFrameProcessor", "RegisterNewInputStream", j10, "InputType %s - %dx%d", m5495G(i10), Integer.valueOf(c1072a.f4711v), Integer.valueOf(c1072a.f4712w));
        this.f4778w = new C17582r(m5526x(c1072a), j10);
        try {
            this.f4768m.m90179a();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            this.f4764i.execute(new Runnable() { // from class: x2.d0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98659a.f4763h.mo5571b(C17581q0.m85838a(e10));
                }
            });
        }
        synchronized (this.f4774s) {
            try {
                final C1074b c1074b = new C1074b(i10, c1072a, list, j10);
                if (this.f4771p) {
                    this.f4770o = c1074b;
                    this.f4768m.m90182d();
                    this.f4761f.m5695h();
                } else {
                    this.f4771p = true;
                    this.f4768m.m90182d();
                    this.f4762g.m5764j(new C1093r.b() { // from class: x2.e0
                        @Override // androidx.media3.effect.C1093r.b
                        public final void run() throws C17581q0 {
                            this.f98666a.m5512A(c1074b, true);
                        }
                    });
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: j */
    public boolean mo5524j() {
        C18598a.m90018g(!this.f4779x);
        C18598a.m90021j(this.f4778w, "registerInputStream must be called before registering input frames");
        if (!this.f4768m.m90183e() || this.f4780y) {
            return false;
        }
        this.f4761f.m5688a().mo5655j(this.f4778w);
        return true;
    }

    @Override // p567q2.InterfaceC17583r0
    /* JADX INFO: renamed from: k */
    public int mo5525k() {
        if (this.f4761f.m5691d()) {
            return this.f4761f.m5688a().mo5593g();
        }
        return 0;
    }

    @Override // p567q2.InterfaceC17583r0
    public void release() {
        this.f4780y = true;
        try {
            this.f4762g.m5763i(new C1093r.b() { // from class: x2.k0
                @Override // androidx.media3.effect.C1093r.b
                public final void run() {
                    this.f98720a.m5514J();
                }
            });
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            C3007c0.m13286a(e10);
        }
    }

    /* JADX INFO: renamed from: x */
    public final C1072a m5526x(C1072a c1072a) {
        float f10 = c1072a.f4674B;
        if (f10 > 1.0f) {
            return c1072a.m5405b().m5453D0((int) (c1072a.f4711v * c1072a.f4674B)).m5485u0(1.0f).m5454P();
        }
        return f10 < 1.0f ? c1072a.m5405b().m5472h0((int) (c1072a.f4712w / c1072a.f4674B)).m5485u0(1.0f).m5454P() : c1072a;
    }

    public static final class Factory implements InterfaceC17583r0.b {

        /* JADX INFO: renamed from: a */
        public final int f4781a;

        /* JADX INFO: renamed from: b */
        public final boolean f4782b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC17584s f4783c;

        /* JADX INFO: renamed from: d */
        public final ExecutorService f4784d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC1085j.a f4785e;

        /* JADX INFO: renamed from: f */
        public final int f4786f;

        /* JADX INFO: renamed from: g */
        public final boolean f4787g;

        /* JADX INFO: renamed from: h */
        public final boolean f4788h;

        /* JADX INFO: renamed from: i */
        public final boolean f4789i;

        public Factory(int i10, boolean z10, InterfaceC17584s interfaceC17584s, ExecutorService executorService, InterfaceC1085j.a aVar, int i11, boolean z11, boolean z12, boolean z13) {
            this.f4781a = i10;
            this.f4782b = z10;
            this.f4783c = interfaceC17584s;
            this.f4784d = executorService;
            this.f4785e = aVar;
            this.f4786f = i11;
            this.f4787g = z11;
            this.f4788h = z12;
            this.f4789i = z13;
        }

        /* JADX INFO: renamed from: l */
        public Builder m5538l() {
            return new Builder(this, null);
        }

        @Override // p567q2.InterfaceC17583r0.b
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public DefaultVideoFrameProcessor mo5537a(final Context context, final InterfaceC17570l interfaceC17570l, final C17564i c17564i, final boolean z10, final Executor executor, final InterfaceC17583r0.c cVar) throws C17581q0 {
            ExecutorService executorServiceM90373L0 = this.f4784d;
            if (executorServiceM90373L0 == null) {
                executorServiceM90373L0 = C18643w0.m90373L0("Effect:DefaultVideoFrameProcessor:GlThread");
            }
            ExecutorService executorService = executorServiceM90373L0;
            boolean z11 = this.f4784d == null;
            Objects.requireNonNull(cVar);
            final C1093r c1093r = new C1093r(executorService, z11, new C1093r.a() { // from class: x2.o0
                @Override // androidx.media3.effect.C1093r.a
                /* JADX INFO: renamed from: b */
                public final void mo5769b(C17581q0 c17581q0) {
                    cVar.mo5571b(c17581q0);
                }
            });
            InterfaceC17584s c19894q = this.f4783c;
            final boolean z12 = c19894q == null || this.f4784d == null;
            if (c19894q == null) {
                c19894q = new C19894q();
            }
            final InterfaceC17584s interfaceC17584s = c19894q;
            try {
                return (DefaultVideoFrameProcessor) executorService.submit(new Callable() { // from class: x2.p0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        DefaultVideoFrameProcessor.Factory factory = this.f98760a;
                        return DefaultVideoFrameProcessor.m5494F(context, interfaceC17570l, c17564i, factory.f4781a, z10, c1093r, executor, cVar, interfaceC17584s, z12, factory.f4787g, factory.f4785e, factory.f4786f, factory.f4782b, factory.f4788h, factory.f4789i);
                    }
                }).get();
            } catch (InterruptedException e10) {
                Thread.currentThread().interrupt();
                throw new C17581q0(e10);
            } catch (ExecutionException e11) {
                throw new C17581q0(e11);
            }
        }

        public /* synthetic */ Factory(int i10, boolean z10, InterfaceC17584s interfaceC17584s, ExecutorService executorService, InterfaceC1085j.a aVar, int i11, boolean z11, boolean z12, boolean z13, C1073a c1073a) {
            this(i10, z10, interfaceC17584s, executorService, aVar, i11, z11, z12, z13);
        }

        public static final class Builder {

            /* JADX INFO: renamed from: a */
            public int f4790a;

            /* JADX INFO: renamed from: b */
            public ExecutorService f4791b;

            /* JADX INFO: renamed from: c */
            public InterfaceC17584s f4792c;

            /* JADX INFO: renamed from: d */
            public InterfaceC1085j.a f4793d;

            /* JADX INFO: renamed from: e */
            public int f4794e;

            /* JADX INFO: renamed from: f */
            public boolean f4795f;

            /* JADX INFO: renamed from: g */
            public boolean f4796g;

            /* JADX INFO: renamed from: h */
            public boolean f4797h;

            /* JADX INFO: renamed from: i */
            public boolean f4798i;

            public Builder(Factory factory) {
                this.f4790a = factory.f4781a;
                this.f4791b = factory.f4784d;
                this.f4792c = factory.f4783c;
                this.f4793d = factory.f4785e;
                this.f4794e = factory.f4786f;
                this.f4795f = factory.f4787g;
                this.f4796g = !factory.f4782b;
                this.f4797h = factory.f4788h;
                this.f4798i = factory.f4789i;
            }

            /* JADX INFO: renamed from: a */
            public Builder m5540a(ExecutorService executorService) {
                this.f4791b = executorService;
                return this;
            }

            /* JADX INFO: renamed from: b */
            public Builder m5541b(InterfaceC17584s interfaceC17584s) {
                this.f4792c = interfaceC17584s;
                return this;
            }

            public Factory build() {
                return new Factory(this.f4790a, !this.f4796g, this.f4792c, this.f4791b, this.f4793d, this.f4794e, this.f4795f, this.f4797h, this.f4798i, null);
            }

            /* JADX INFO: renamed from: c */
            public Builder m5542c(InterfaceC1085j.a aVar, int i10) {
                this.f4793d = aVar;
                C18598a.m90012a(i10 >= 1);
                this.f4794e = i10;
                return this;
            }

            public Builder setEnableReplayableCache(boolean z10) {
                this.f4795f = z10;
                return this;
            }

            public Builder() {
                this.f4790a = 0;
                this.f4796g = true;
                this.f4797h = true;
                this.f4798i = true;
            }

            public /* synthetic */ Builder(Factory factory, C1073a c1073a) {
                this(factory);
            }
        }
    }
}
