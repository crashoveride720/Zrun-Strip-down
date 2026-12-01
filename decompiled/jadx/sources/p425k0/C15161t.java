package p425k0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import com.baidu.p055ar.C3119f0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import p002a1.C0064c;
import p038c0.C2079m;
import p038c0.C2083q;
import p270d0.C12936a;
import p293e0.C13238n;
import p469m0.C15842d;
import p483n.InterfaceC16370a;
import p518og.InterfaceFutureC16850n;
import p630t1.C18595i;
import p630t1.InterfaceC18587a;
import p739xn.C20237s;
import p742y.C20286d0;
import p742y.C20303h1;
import p742y.C20308i2;
import p742y.InterfaceC20356x1;

/* JADX INFO: renamed from: k0.t */
/* JADX INFO: loaded from: classes.dex */
public class C15161t implements InterfaceC15158r0, SurfaceTexture.OnFrameAvailableListener {

    /* JADX INFO: renamed from: a */
    public final C15173z f81899a;

    /* JADX INFO: renamed from: b */
    public final HandlerThread f81900b;

    /* JADX INFO: renamed from: c */
    public final Executor f81901c;

    /* JADX INFO: renamed from: d */
    public final Handler f81902d;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f81903e;

    /* JADX INFO: renamed from: f */
    public final float[] f81904f;

    /* JADX INFO: renamed from: g */
    public final float[] f81905g;

    /* JADX INFO: renamed from: h */
    public final Map<InterfaceC20356x1, Surface> f81906h;

    /* JADX INFO: renamed from: i */
    public int f81907i;

    /* JADX INFO: renamed from: j */
    public boolean f81908j;

    /* JADX INFO: renamed from: k */
    public final List<b> f81909k;

    /* JADX INFO: renamed from: k0.t$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static InterfaceC16370a<C20286d0, InterfaceC15158r0> f81910a = new InterfaceC16370a() { // from class: k0.s
            @Override // p483n.InterfaceC16370a
            public final Object apply(Object obj) {
                return new C15161t((C20286d0) obj);
            }
        };

        /* JADX INFO: renamed from: a */
        public static InterfaceC15158r0 m78281a(C20286d0 c20286d0) {
            return f81910a.apply(c20286d0);
        }
    }

    /* JADX INFO: renamed from: k0.t$b */
    public static abstract class b {
        /* JADX INFO: renamed from: d */
        public static C15123a m78282d(int i10, int i11, C0064c.a<Void> aVar) {
            return new C15123a(i10, i11, aVar);
        }

        /* JADX INFO: renamed from: a */
        public abstract C0064c.a<Void> mo78198a();

        /* JADX INFO: renamed from: b */
        public abstract int mo78199b();

        /* JADX INFO: renamed from: c */
        public abstract int mo78200c();
    }

    public C15161t(C20286d0 c20286d0, Map<C15842d.e, InterfaceC15128c0> map) {
        this.f81903e = new AtomicBoolean(false);
        this.f81904f = new float[16];
        this.f81905g = new float[16];
        this.f81906h = new LinkedHashMap();
        this.f81907i = 0;
        this.f81908j = false;
        this.f81909k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("GL Thread");
        this.f81900b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f81902d = handler;
        this.f81901c = C12936a.m69828e(handler);
        this.f81899a = new C15173z();
        try {
            m78279v(c20286d0, map);
        } catch (RuntimeException e10) {
            release();
            throw e10;
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m78260e(C15161t c15161t, C20308i2 c20308i2, SurfaceTexture surfaceTexture, Surface surface, C20308i2.g gVar) {
        c15161t.getClass();
        c20308i2.m95809k();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        c15161t.f81907i--;
        c15161t.m78274q();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m78261f(C15161t c15161t) {
        c15161t.f81908j = true;
        c15161t.m78274q();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m78262g(C15161t c15161t, C20286d0 c20286d0, Map map, C0064c.a aVar) throws Throwable {
        c15161t.getClass();
        try {
            c15161t.f81899a.mo78309h(c20286d0, map);
            aVar.m264c(null);
        } catch (RuntimeException e10) {
            aVar.m267f(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m78263h(final C15161t c15161t, int i10, int i11, final C0064c.a aVar) {
        c15161t.getClass();
        final C15123a c15123aM78282d = b.m78282d(i10, i11, aVar);
        c15161t.m78276s(new Runnable() { // from class: k0.h
            @Override // java.lang.Runnable
            public final void run() {
                this.f81824a.f81909k.add(c15123aM78282d);
            }
        }, new Runnable() { // from class: k0.i
            @Override // java.lang.Runnable
            public final void run() {
                aVar.m267f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
            }
        });
        return "DefaultSurfaceProcessor#snapshot";
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m78264i(C15161t c15161t, C20308i2 c20308i2, C20308i2.h hVar) {
        c15161t.getClass();
        C15842d.e eVar = C15842d.e.DEFAULT;
        if (c20308i2.m95812n().m95757d() && hVar.mo95833e()) {
            eVar = C15842d.e.YUV;
        }
        c15161t.f81899a.m78316o(eVar);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m78265j(final C15161t c15161t, final InterfaceC20356x1 interfaceC20356x1) {
        Surface surfaceMo78254F0 = interfaceC20356x1.mo78254F0(c15161t.f81901c, new InterfaceC18587a() { // from class: k0.o
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C15161t.m78266k(this.f81863a, interfaceC20356x1, (InterfaceC20356x1.b) obj);
            }
        });
        c15161t.f81899a.m78311j(surfaceMo78254F0);
        c15161t.f81906h.put(interfaceC20356x1, surfaceMo78254F0);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m78266k(C15161t c15161t, InterfaceC20356x1 interfaceC20356x1, InterfaceC20356x1.b bVar) {
        c15161t.getClass();
        interfaceC20356x1.close();
        Surface surfaceRemove = c15161t.f81906h.remove(interfaceC20356x1);
        if (surfaceRemove != null) {
            c15161t.f81899a.m78319r(surfaceRemove);
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m78267l(final C15161t c15161t, final C20286d0 c20286d0, final Map map, final C0064c.a aVar) {
        c15161t.getClass();
        c15161t.m78275r(new Runnable() { // from class: k0.r
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C15161t.m78262g(this.f81892a, c20286d0, map, aVar);
            }
        });
        return "Init GlRenderer";
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m78268m() {
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ void m78270o(final C15161t c15161t, final C20308i2 c20308i2) {
        c15161t.f81907i++;
        final SurfaceTexture surfaceTexture = new SurfaceTexture(c15161t.f81899a.m78308g());
        surfaceTexture.setDefaultBufferSize(c20308i2.m95813o().getWidth(), c20308i2.m95813o().getHeight());
        final Surface surface = new Surface(surfaceTexture);
        c20308i2.m95818t(c15161t.f81901c, new C20308i2.i() { // from class: k0.p
            @Override // p742y.C20308i2.i
            /* JADX INFO: renamed from: a */
            public final void mo78248a(C20308i2.h hVar) {
                C15161t.m78264i(this.f81866a, c20308i2, hVar);
            }
        });
        c20308i2.m95817s(surface, c15161t.f81901c, new InterfaceC18587a() { // from class: k0.q
            @Override // p630t1.InterfaceC18587a
            public final void accept(Object obj) {
                C15161t.m78260e(this.f81870a, c20308i2, surfaceTexture, surface, (C20308i2.g) obj);
            }
        });
        surfaceTexture.setOnFrameAvailableListener(c15161t, c15161t.f81902d);
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ void m78271p(C15161t c15161t, Runnable runnable, Runnable runnable2) {
        if (c15161t.f81908j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    @Override // p425k0.InterfaceC15158r0
    /* JADX INFO: renamed from: a */
    public InterfaceFutureC16850n<Void> mo78258a(final int i10, final int i11) {
        return C13238n.m71012s(C0064c.m261a(new C0064c.c() { // from class: k0.g
            @Override // p002a1.C0064c.c
            /* JADX INFO: renamed from: a */
            public final Object mo138a(C0064c.a aVar) {
                return C15161t.m78263h(this.f81818a, i10, i11, aVar);
            }
        }));
    }

    @Override // p742y.InterfaceC20359y1
    /* JADX INFO: renamed from: b */
    public void mo78272b(final C20308i2 c20308i2) {
        if (this.f81903e.get()) {
            c20308i2.m95820v();
            return;
        }
        Runnable runnable = new Runnable() { // from class: k0.l
            @Override // java.lang.Runnable
            public final void run() {
                C15161t.m78270o(this.f81838a, c20308i2);
            }
        };
        Objects.requireNonNull(c20308i2);
        m78276s(runnable, new RunnableC15147m(c20308i2));
    }

    @Override // p742y.InterfaceC20359y1
    /* JADX INFO: renamed from: c */
    public void mo78273c(final InterfaceC20356x1 interfaceC20356x1) {
        if (this.f81903e.get()) {
            interfaceC20356x1.close();
            return;
        }
        Runnable runnable = new Runnable() { // from class: k0.j
            @Override // java.lang.Runnable
            public final void run() {
                C15161t.m78265j(this.f81833a, interfaceC20356x1);
            }
        };
        Objects.requireNonNull(interfaceC20356x1);
        m78276s(runnable, new RunnableC15143k(interfaceC20356x1));
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.f81903e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f81904f);
        C20237s<Surface, Size, float[]> c20237s = null;
        for (Map.Entry<InterfaceC20356x1, Surface> entry : this.f81906h.entrySet()) {
            Surface value = entry.getValue();
            InterfaceC20356x1 key = entry.getKey();
            key.mo78253D0(this.f81905g, this.f81904f);
            if (key.getFormat() == 34) {
                try {
                    this.f81899a.m78315n(surfaceTexture.getTimestamp(), this.f81905g, value);
                } catch (RuntimeException e10) {
                    C20303h1.m95787d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e10);
                }
            } else {
                C18595i.m90010j(key.getFormat() == 256, "Unsupported format: " + key.getFormat());
                C18595i.m90010j(c20237s == null, "Only one JPEG output is supported.");
                c20237s = new C20237s<>(value, key.getSize(), (float[]) this.f81905g.clone());
            }
        }
        try {
            m78280w(c20237s);
        } catch (RuntimeException e11) {
            m78277t(e11);
        }
    }

    /* JADX INFO: renamed from: q */
    public final void m78274q() {
        if (this.f81908j && this.f81907i == 0) {
            Iterator<InterfaceC20356x1> it = this.f81906h.keySet().iterator();
            while (it.hasNext()) {
                it.next().close();
            }
            Iterator<b> it2 = this.f81909k.iterator();
            while (it2.hasNext()) {
                it2.next().mo78198a().m267f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.f81906h.clear();
            this.f81899a.mo78312k();
            this.f81900b.quit();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m78275r(Runnable runnable) {
        m78276s(runnable, new Runnable() { // from class: k0.e
            @Override // java.lang.Runnable
            public final void run() {
                C15161t.m78268m();
            }
        });
    }

    @Override // p425k0.InterfaceC15158r0
    public void release() {
        if (this.f81903e.getAndSet(true)) {
            return;
        }
        m78275r(new Runnable() { // from class: k0.n
            @Override // java.lang.Runnable
            public final void run() {
                C15161t.m78261f(this.f81843a);
            }
        });
    }

    /* JADX INFO: renamed from: s */
    public final void m78276s(final Runnable runnable, final Runnable runnable2) {
        try {
            this.f81901c.execute(new Runnable() { // from class: k0.f
                @Override // java.lang.Runnable
                public final void run() {
                    C15161t.m78271p(this.f81814a, runnable2, runnable);
                }
            });
        } catch (RejectedExecutionException e10) {
            C20303h1.m95796m("DefaultSurfaceProcessor", "Unable to executor runnable", e10);
            runnable2.run();
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m78277t(Throwable th2) {
        Iterator<b> it = this.f81909k.iterator();
        while (it.hasNext()) {
            it.next().mo78198a().m267f(th2);
        }
        this.f81909k.clear();
    }

    /* JADX INFO: renamed from: u */
    public final Bitmap m78278u(Size size, float[] fArr, int i10) {
        float[] fArr2 = (float[]) fArr.clone();
        C2079m.m8929c(fArr2, i10, 0.5f, 0.5f);
        C2079m.m8930d(fArr2, 0.5f);
        return this.f81899a.m78317p(C2083q.m8951o(size, i10), fArr2);
    }

    /* JADX INFO: renamed from: v */
    public final void m78279v(final C20286d0 c20286d0, final Map<C15842d.e, InterfaceC15128c0> map) {
        try {
            C0064c.m261a(new C0064c.c() { // from class: k0.d
                @Override // p002a1.C0064c.c
                /* JADX INFO: renamed from: a */
                public final Object mo138a(C0064c.a aVar) {
                    return C15161t.m78267l(this.f81809a, c20286d0, map, aVar);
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

    /* JADX INFO: renamed from: w */
    public final void m78280w(C20237s<Surface, Size, float[]> c20237s) {
        if (this.f81909k.isEmpty()) {
            return;
        }
        if (c20237s == null) {
            m78277t(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator<b> it = this.f81909k.iterator();
                int iMo78200c = -1;
                int iMo78199b = -1;
                Bitmap bitmapM78278u = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    b next = it.next();
                    if (iMo78200c != next.mo78200c() || bitmapM78278u == null) {
                        iMo78200c = next.mo78200c();
                        if (bitmapM78278u != null) {
                            bitmapM78278u.recycle();
                        }
                        bitmapM78278u = m78278u(c20237s.m95626e(), c20237s.m95627f(), iMo78200c);
                        iMo78199b = -1;
                    }
                    if (iMo78199b != next.mo78199b()) {
                        byteArrayOutputStream.reset();
                        iMo78199b = next.mo78199b();
                        bitmapM78278u.compress(Bitmap.CompressFormat.JPEG, iMo78199b, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surfaceM95625d = c20237s.m95625d();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.m3088o(surfaceM95625d, byteArray);
                    next.mo78198a().m264c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (IOException e10) {
            m78277t(e10);
        }
    }

    public C15161t(C20286d0 c20286d0) {
        this(c20286d0, Collections.EMPTY_MAP);
    }
}
