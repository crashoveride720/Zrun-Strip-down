package p456ld;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* JADX INFO: renamed from: ld.j */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC15696j implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: g */
    public static final int[] f83807g = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: a */
    public final Handler f83808a;

    /* JADX INFO: renamed from: b */
    public final int[] f83809b;

    /* JADX INFO: renamed from: c */
    public EGLDisplay f83810c;

    /* JADX INFO: renamed from: d */
    public EGLContext f83811d;

    /* JADX INFO: renamed from: e */
    public EGLSurface f83812e;

    /* JADX INFO: renamed from: f */
    public SurfaceTexture f83813f;

    /* JADX INFO: renamed from: ld.j$c */
    public interface c {
    }

    public RunnableC15696j(Handler handler, c cVar) {
        this.f83808a = handler;
        this.f83809b = new int[1];
    }

    /* JADX INFO: renamed from: a */
    public static EGLConfig m80542a(EGLDisplay eGLDisplay) {
        EGLConfig eGLConfig;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f83807g, 0, eGLConfigArr, 0, 1, iArr, 0);
        if (!zEglChooseConfig || iArr[0] <= 0 || (eGLConfig = eGLConfigArr[0]) == null) {
            throw new b(C15703m0.m80666z("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        }
        return eGLConfig;
    }

    /* JADX INFO: renamed from: b */
    public static EGLContext m80543b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        if (eGLContextEglCreateContext != null) {
            return eGLContextEglCreateContext;
        }
        throw new b("eglCreateContext failed");
    }

    /* JADX INFO: renamed from: c */
    public static EGLSurface m80544c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i10) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i10 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            if (eGLSurfaceEglCreatePbufferSurface == null) {
                throw new b("eglCreatePbufferSurface failed");
            }
        }
        if (EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext)) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        throw new b("eglMakeCurrent failed");
    }

    /* JADX INFO: renamed from: e */
    public static void m80545e(int[] iArr) {
        GLES20.glGenTextures(1, iArr, 0);
        C15704n.m80674g();
    }

    /* JADX INFO: renamed from: f */
    public static EGLDisplay m80546f() {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        if (eGLDisplayEglGetDisplay == null) {
            throw new b("eglGetDisplay failed");
        }
        int[] iArr = new int[2];
        if (EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1)) {
            return eGLDisplayEglGetDisplay;
        }
        throw new b("eglInitialize failed");
    }

    /* JADX INFO: renamed from: d */
    public final void m80547d() {
    }

    /* JADX INFO: renamed from: g */
    public SurfaceTexture m80548g() {
        return (SurfaceTexture) C15678a.m80393e(this.f83813f);
    }

    /* JADX INFO: renamed from: h */
    public void m80549h(int i10) {
        EGLDisplay eGLDisplayM80546f = m80546f();
        this.f83810c = eGLDisplayM80546f;
        EGLConfig eGLConfigM80542a = m80542a(eGLDisplayM80546f);
        EGLContext eGLContextM80543b = m80543b(this.f83810c, eGLConfigM80542a, i10);
        this.f83811d = eGLContextM80543b;
        this.f83812e = m80544c(this.f83810c, eGLConfigM80542a, eGLContextM80543b, i10);
        m80545e(this.f83809b);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f83809b[0]);
        this.f83813f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m80550i() {
        this.f83808a.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f83813f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f83809b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f83810c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f83810c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f83812e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f83810c, this.f83812e);
            }
            EGLContext eGLContext = this.f83811d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f83810c, eGLContext);
            }
            if (C15703m0.f83822a >= 19) {
                EGL14.eglReleaseThread();
            }
            EGLDisplay eGLDisplay3 = this.f83810c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f83810c);
            }
            this.f83810c = null;
            this.f83811d = null;
            this.f83812e = null;
            this.f83813f = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f83808a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m80547d();
        SurfaceTexture surfaceTexture = this.f83813f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ld.j$b */
    public static final class b extends RuntimeException {
        public b(String str) {
            super(str);
        }
    }

    public RunnableC15696j(Handler handler) {
        this(handler, null);
    }
}
