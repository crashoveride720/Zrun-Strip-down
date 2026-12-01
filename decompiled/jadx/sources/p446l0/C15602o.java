package p446l0;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.baidu.p055ar.C3119f0;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import no.InterfaceC16572q;
import p002a1.C0064c;
import p270d0.C12936a;
import p425k0.InterfaceC15128c0;
import p425k0.InterfaceC15158r0;
import p425k0.RunnableC15143k;
import p425k0.RunnableC15147m;
import p469m0.C15842d;
import p630t1.InterfaceC18587a;
import p742y.C20286d0;
import p742y.C20299g1;
import p742y.C20303h1;
import p742y.C20308i2;
import p742y.C20335q1;
import p742y.InterfaceC20356x1;

/* JADX INFO: renamed from: l0.o */
/* JADX INFO: loaded from: classes.dex */
public class C15602o implements InterfaceC15158r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a */
    public final C15590c f83486a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f83487b;

    /* JADX INFO: renamed from: c */
    public final Executor f83488c;

    /* JADX INFO: renamed from: d */
    public final Handler f83489d;

    /* JADX INFO: renamed from: e */
    public int f83490e;

    /* JADX INFO: renamed from: f */
    public boolean f83491f;

    /* JADX INFO: renamed from: g */
    public final AtomicBoolean f83492g;

    /* JADX INFO: renamed from: h */
    public final Map<InterfaceC20356x1, Surface> f83493h;

    /* JADX INFO: renamed from: i */
    public SurfaceTexture f83494i;

    /* JADX INFO: renamed from: j */
    public SurfaceTexture f83495j;

    /* JADX INFO: renamed from: l0.o$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static InterfaceC16572q<C20286d0, C20299g1, C20299g1, InterfaceC15158r0> f83496a = new InterfaceC16572q() { // from class: l0.n
            @Override // no.InterfaceC16572q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return new C15602o((C20286d0) obj, (C20299g1) obj2, (C20299g1) obj3);
            }
        };

        /* JADX INFO: renamed from: a */
        public static InterfaceC15158r0 m80106a(C20286d0 c20286d0, C20299g1 c20299g1, C20299g1 c20299g2) {
            return f83496a.invoke(c20286d0, c20299g1, c20299g2);
        }
    }

    public C15602o(C20286d0 c20286d0, Map<C15842d.e, InterfaceC15128c0> map, C20299g1 c20299g1, C20299g1 c20299g2) {
        this.f83490e = 0;
        this.f83491f = false;
        this.f83492g = new AtomicBoolean(false);
        this.f83493h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f83487b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f83489d = handler;
        this.f83488c = C12936a.m69828e(handler);
        this.f83486a = new C15590c(c20299g1, c20299g2);
        try {
            m80105p(c20286d0, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m80093d(C15602o c15602o, Runnable runnable, Runnable runnable2) {
        if (c15602o.f83491f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m80094e() {
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m80095f(C15602o c15602o, SurfaceTexture surfaceTexture, Surface surface, C20308i2.g gVar) {
        c15602o.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c15602o.f83490e--;
        c15602o.m80102m();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m80096g(C15602o c15602o) {
        c15602o.f83491f = true;
        c15602o.m80102m();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m80097h(C15602o c15602o, InterfaceC20356x1 interfaceC20356x1, InterfaceC20356x1.b bVar) {
        c15602o.getClass();
        interfaceC20356x1.close();
        Surface surfaceRemove = c15602o.f83493h.remove(interfaceC20356x1);
        if (surfaceRemove != null) {
            c15602o.f83486a.m78319r(surfaceRemove);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m80098i(final C15602o c15602o, final InterfaceC20356x1 interfaceC20356x1) {
        Surface surfaceMo78254F0 = interfaceC20356x1.mo78254F0(c15602o.f83488c, new InterfaceC18587a() { // from class: l0.j
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C15602o.m80097h(this.f83478a, interfaceC20356x1, (InterfaceC20356x1.b) obj);
            }
        });
        c15602o.f83486a.m78311j(surfaceMo78254F0);
        c15602o.f83493h.put(interfaceC20356x1, surfaceMo78254F0);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m80099j(final C15602o c15602o, C20308i2 c20308i2) {
        c15602o.f83490e++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c15602o.f83486a.m80089t(c20308i2.m95816r()));
        surfaceTexture.setDefaultBufferSize(c20308i2.m95813o().getWidth(), c20308i2.m95813o().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        c20308i2.m95817s(surface, c15602o.f83488c, new InterfaceC18587a() { // from class: l0.m
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C15602o.m80095f(this.f83483a, surfaceTexture, surface, (C20308i2.g) obj);
            }
        });
        if (c20308i2.m95816r()) {
            c15602o.f83494i = surfaceTexture;
        } else {
            c15602o.f83495j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(c15602o, c15602o.f83489d);
        }
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m80100k(C15602o c15602o, C20286d0 c20286d0, Map map, C0064c.a aVar) throws Throwable {
        c15602o.getClass();
        try {
            c15602o.f83486a.mo78309h(c20286d0, map);
            aVar.m264c(null);
        } catch (RuntimeException e10) {
            aVar.m267f(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m80101l(final C15602o c15602o, final C20286d0 c20286d0, final Map map, final C0064c.a aVar) {
        c15602o.getClass();
        c15602o.m80103n(new Runnable() { // from class: l0.i
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C15602o.m80100k(this.f83474a, c20286d0, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    /* JADX INFO: renamed from: m */
    private void m80102m() {
        if (this.f83491f && this.f83490e == 0) {
            Iterator<InterfaceC20356x1> it = this.f83493h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            this.f83493h.clear();
            this.f83486a.mo78312k();
            this.f83487b.quit();
        }
    }

    /* JADX INFO: renamed from: n */
    private void m80103n(Runnable runnable) {
        m80104o(runnable, new Runnable() { // from class: l0.l
            @Override // java.lang.Runnable
            public final void run() {
                C15602o.m80094e();
            }
        });
    }

    /* JADX INFO: renamed from: o */
    private void m80104o(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f83488c.execute(new Runnable() { // from class: l0.k
                @Override // java.lang.Runnable
                public final void run() {
                    C15602o.m80093d(this.f83480a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            C20303h1.m95796m("DualSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m80105p(final C20286d0 c20286d0, final Map<C15842d.e, InterfaceC15128c0> map) {
        try {
            C0064c.m261a(new C0064c.c() { // from class: l0.g
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C15602o.m80101l(this.f83469a, c20286d0, map, aVar);
                }
            }).get();
        } catch (InterruptedException | ExecutionException e10) {
            e = e10;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            C3119f0.m13693a("Failed to create DefaultSurfaceProcessor", e);
        }
    }

    @Override // p742y.InterfaceC20359y1
    /* JADX INFO: renamed from: b */
    public void mo78272b(final C20308i2 c20308i2) throws C20335q1 {
        if (this.f83492g.get()) {
            c20308i2.m95820v();
            return;
        }
        Runnable runnable = new Runnable() { // from class: l0.f
            @Override // java.lang.Runnable
            public final void run() {
                C15602o.m80099j(this.f83467a, c20308i2);
            }
        };
        Objects.requireNonNull(c20308i2);
        m80104o(runnable, new RunnableC15147m(c20308i2));
    }

    @Override // p742y.InterfaceC20359y1
    /* JADX INFO: renamed from: c */
    public void mo78273c(final InterfaceC20356x1 interfaceC20356x1) throws C20335q1 {
        if (this.f83492g.get()) {
            interfaceC20356x1.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: l0.h
            @Override // java.lang.Runnable
            public final void run() {
                C15602o.m80098i(this.f83472a, interfaceC20356x1);
            }
        };
        Objects.requireNonNull(interfaceC20356x1);
        m80104o(runnable, new RunnableC15143k(interfaceC20356x1));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.f83492g.get() || (surfaceTexture2 = this.f83494i) == null || this.f83495j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.f83495j.updateTexImage();
        for (Map.Entry<InterfaceC20356x1, Surface> entry : this.f83493h.entrySet()) {
            Surface value = entry.getValue();
            InterfaceC20356x1 key = entry.getKey();
            if (key.getFormat() == 34) {
                try {
                    this.f83486a.m80090v(surfaceTexture.getTimestamp(), value, key, this.f83494i, this.f83495j);
                } catch (RuntimeException e10) {
                    C20303h1.m95787d("DualSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            }
        }
    }

    @Override // p425k0.InterfaceC15158r0
    public void release() {
        if (this.f83492g.getAndSet(true)) {
            return;
        }
        m80103n(new Runnable() { // from class: l0.e
            @Override // java.lang.Runnable
            public final void run() {
                C15602o.m80096g(this.f83466a);
            }
        });
    }

    public C15602o(C20286d0 c20286d0, C20299g1 c20299g1, C20299g1 c20299g2) {
        this(c20286d0, Collections.EMPTY_MAP, c20299g1, c20299g2);
    }
}
