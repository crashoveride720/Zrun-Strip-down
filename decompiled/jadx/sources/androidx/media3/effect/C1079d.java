package androidx.media3.effect;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import java.util.Objects;
import java.util.concurrent.Executor;
import kg.AbstractC15407z;
import p518og.C16853q;
import p567q2.C17564i;
import p567q2.C17581q0;
import p567q2.C17586t;
import p567q2.InterfaceC17570l;
import p567q2.InterfaceC17584s;
import p631t2.C18598a;
import p631t2.C18632r;
import p631t2.C18642w;
import p718x2.C19873k2;
import p718x2.C19906t;

/* JADX INFO: renamed from: androidx.media3.effect.d */
/* JADX INFO: loaded from: classes.dex */
public final class C1079d implements InterfaceC1084i {

    /* JADX INFO: renamed from: a */
    public final Context f4847a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17570l f4848b;

    /* JADX INFO: renamed from: c */
    public SurfaceView f4849c;

    /* JADX INFO: renamed from: d */
    public C19906t f4850d;

    /* JADX INFO: renamed from: e */
    public c f4851e;

    /* JADX INFO: renamed from: f */
    public final C17564i f4852f;

    /* JADX INFO: renamed from: k */
    public EGLDisplay f4857k;

    /* JADX INFO: renamed from: l */
    public int f4858l = -1;

    /* JADX INFO: renamed from: m */
    public int f4859m = -1;

    /* JADX INFO: renamed from: g */
    public InterfaceC1084i.b f4853g = new a();

    /* JADX INFO: renamed from: h */
    public InterfaceC1084i.c f4854h = new b();

    /* JADX INFO: renamed from: i */
    public InterfaceC1084i.a f4855i = new InterfaceC1084i.a() { // from class: x2.n
        @Override // androidx.media3.effect.InterfaceC1084i.a
        /* JADX INFO: renamed from: b */
        public final void mo5686b(C17581q0 c17581q0) {
            C18642w.m90340e("DebugViewShaderProgram", "Exception caught by errorListener.", c17581q0);
        }
    };

    /* JADX INFO: renamed from: j */
    public Executor f4856j = C16853q.m84205a();

    /* JADX INFO: renamed from: androidx.media3.effect.d$a */
    public class a implements InterfaceC1084i.b {
        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.d$b */
    public class b implements InterfaceC1084i.c {
        public b() {
        }
    }

    /* JADX INFO: renamed from: androidx.media3.effect.d$c */
    public static final class c implements SurfaceHolder.Callback {

        /* JADX INFO: renamed from: a */
        public final int f4862a;

        /* JADX INFO: renamed from: b */
        public final EGLDisplay f4863b;

        /* JADX INFO: renamed from: c */
        public final EGLContext f4864c;

        /* JADX INFO: renamed from: d */
        public Surface f4865d;

        /* JADX INFO: renamed from: e */
        public EGLSurface f4866e;

        /* JADX INFO: renamed from: f */
        public int f4867f;

        /* JADX INFO: renamed from: g */
        public int f4868g;

        public c(EGLDisplay eGLDisplay, EGLContext eGLContext, SurfaceView surfaceView, int i10) {
            this.f4863b = eGLDisplay;
            this.f4864c = eGLContext;
            if (i10 == 7 && Build.VERSION.SDK_INT < 34) {
                i10 = 6;
            }
            this.f4862a = i10;
            surfaceView.getHolder().addCallback(this);
            this.f4865d = surfaceView.getHolder().getSurface();
            this.f4867f = surfaceView.getWidth();
            this.f4868g = surfaceView.getHeight();
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m5612a(C1093r.b bVar, InterfaceC17584s interfaceC17584s) throws C17581q0, C18632r.a {
            try {
                Surface surface = this.f4865d;
                if (surface == null) {
                    return;
                }
                if (this.f4866e == null) {
                    this.f4866e = interfaceC17584s.mo5735a(this.f4863b, surface, this.f4862a, false);
                }
                EGLSurface eGLSurface = this.f4866e;
                C18632r.m90273C(this.f4863b, this.f4864c, eGLSurface, this.f4867f, this.f4868g);
                bVar.run();
                EGL14.eglSwapBuffers(this.f4863b, eGLSurface);
                GLES20.glFinish();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public synchronized void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            this.f4867f = i11;
            this.f4868g = i12;
            Surface surface = surfaceHolder.getSurface();
            if (!surface.equals(this.f4865d)) {
                this.f4865d = surface;
                this.f4866e = null;
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public synchronized void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            this.f4865d = null;
            this.f4866e = null;
            this.f4867f = -1;
            this.f4868g = -1;
        }
    }

    public C1079d(Context context, InterfaceC17570l interfaceC17570l, C17564i c17564i) {
        this.f4847a = context;
        this.f4848b = interfaceC17570l;
        this.f4852f = c17564i;
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    public void flush() {
        C19906t c19906t = this.f4850d;
        if (c19906t != null) {
            c19906t.flush();
        }
        this.f4853g.mo5605b();
        this.f4853g.mo5592e();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: g */
    public void mo5578g() {
        this.f4854h.mo5606c();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: h */
    public void mo5579h(C17586t c17586t) {
        this.f4853g.mo5604a(c17586t);
        this.f4853g.mo5592e();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: i */
    public void mo5580i(Executor executor, InterfaceC1084i.a aVar) {
        this.f4855i = aVar;
        this.f4856j = executor;
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: j */
    public void mo5581j(InterfaceC17584s interfaceC17584s, final C17586t c17586t, final long j10) {
        try {
            m5611k(c17586t.f89711d, c17586t.f89712e);
            final C19906t c19906t = (C19906t) C18598a.m90016e(this.f4850d);
            ((c) C18598a.m90016e(this.f4851e)).m5612a(new C1093r.b() { // from class: x2.o
                @Override // androidx.media3.effect.C1093r.b
                public final void run() throws C17581q0 {
                    c19906t.mo5582k(c17586t.f89708a, j10);
                }
            }, interfaceC17584s);
            this.f4854h.mo5607d(c17586t, j10);
        } catch (C17581q0 | C18632r.a e10) {
            this.f4856j.execute(new Runnable() { // from class: x2.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f98757a.f4855i.mo5686b(C17581q0.m85839b(e10, j10));
                }
            });
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5611k(int i10, int i11) throws C17581q0, C18632r.a {
        if (this.f4857k == null) {
            this.f4857k = C18632r.m90279I();
        }
        EGLContext eGLContextM90278H = C18632r.m90278H();
        if (this.f4858l == -1 || this.f4859m == -1) {
            this.f4858l = i10;
            this.f4859m = i11;
        }
        SurfaceView surfaceViewMo85730b = this.f4848b.mo85730b(this.f4858l, this.f4859m);
        if (surfaceViewMo85730b != null && !Objects.equals(this.f4849c, surfaceViewMo85730b)) {
            this.f4851e = new c(this.f4857k, eGLContextM90278H, surfaceViewMo85730b, this.f4852f.f89489c);
        }
        this.f4849c = surfaceViewMo85730b;
        if (this.f4850d == null) {
            AbstractC15407z.a aVar = new AbstractC15407z.a();
            aVar.mo79454a(C19873k2.m94502k(this.f4858l, this.f4859m, 0));
            Context context = this.f4847a;
            AbstractC15407z abstractC15407zM79747m = aVar.m79747m();
            AbstractC15407z abstractC15407zM79719C = AbstractC15407z.m79719C();
            C17564i c17564i = this.f4852f;
            this.f4850d = C19906t.m94528r(context, abstractC15407zM79747m, abstractC15407zM79719C, c17564i, c17564i.f89489c == 1 ? 2 : 0);
        }
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: l */
    public void mo5583l(InterfaceC1084i.c cVar) {
        this.f4854h = cVar;
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    /* JADX INFO: renamed from: n */
    public void mo5585n(InterfaceC1084i.b bVar) {
        this.f4853g = bVar;
        bVar.mo5592e();
    }

    @Override // androidx.media3.effect.InterfaceC1084i
    public void release() throws C17581q0 {
        C19906t c19906t = this.f4850d;
        if (c19906t != null) {
            c19906t.release();
        }
        try {
            C18632r.m90294d();
        } catch (C18632r.a e10) {
            throw new C17581q0(e10);
        }
    }
}
