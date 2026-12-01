package p631t2;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;

/* JADX INFO: renamed from: t2.p */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC18628p implements SurfaceTexture.OnFrameAvailableListener, Runnable {

    /* JADX INFO: renamed from: g */
    public static final int[] f94493g = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12327, 12344, 12339, 4, 12344};

    /* JADX INFO: renamed from: a */
    public final Handler f94494a;

    /* JADX INFO: renamed from: b */
    public final int[] f94495b;

    /* JADX INFO: renamed from: c */
    public EGLDisplay f94496c;

    /* JADX INFO: renamed from: d */
    public EGLContext f94497d;

    /* JADX INFO: renamed from: e */
    public EGLSurface f94498e;

    /* JADX INFO: renamed from: f */
    public SurfaceTexture f94499f;

    /* JADX INFO: renamed from: t2.p$a */
    public interface a {
    }

    public RunnableC18628p(Handler handler, a aVar) {
        this.f94494a = handler;
        this.f94495b = new int[1];
    }

    /* JADX INFO: renamed from: a */
    public static EGLConfig m90233a(EGLDisplay eGLDisplay) throws C18632r.a {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        int[] iArr = new int[1];
        boolean zEglChooseConfig = EGL14.eglChooseConfig(eGLDisplay, f94493g, 0, eGLConfigArr, 0, 1, iArr, 0);
        C18632r.m90295e(zEglChooseConfig && iArr[0] > 0 && eGLConfigArr[0] != null, C18643w0.m90358E("eglChooseConfig failed: success=%b, numConfigs[0]=%d, configs[0]=%s", Boolean.valueOf(zEglChooseConfig), Integer.valueOf(iArr[0]), eGLConfigArr[0]));
        return eGLConfigArr[0];
    }

    /* JADX INFO: renamed from: b */
    public static EGLContext m90234b(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10) throws C18632r.a {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, i10 == 0 ? new int[]{12440, 2, 12344} : new int[]{12440, 2, 12992, 1, 12344}, 0);
        C18632r.m90295e(eGLContextEglCreateContext != null, "eglCreateContext failed");
        return eGLContextEglCreateContext;
    }

    /* JADX INFO: renamed from: c */
    public static EGLSurface m90235c(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EGLContext eGLContext, int i10) throws C18632r.a {
        EGLSurface eGLSurfaceEglCreatePbufferSurface;
        if (i10 == 1) {
            eGLSurfaceEglCreatePbufferSurface = EGL14.EGL_NO_SURFACE;
        } else {
            eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, i10 == 2 ? new int[]{12375, 1, 12374, 1, 12992, 1, 12344} : new int[]{12375, 1, 12374, 1, 12344}, 0);
            C18632r.m90295e(eGLSurfaceEglCreatePbufferSurface != null, "eglCreatePbufferSurface failed");
        }
        C18632r.m90295e(EGL14.eglMakeCurrent(eGLDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContext), "eglMakeCurrent failed");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    /* JADX INFO: renamed from: e */
    public static void m90236e(int[] iArr) throws C18632r.a {
        GLES20.glGenTextures(1, iArr, 0);
        C18632r.m90294d();
    }

    /* JADX INFO: renamed from: f */
    public static EGLDisplay m90237f() throws C18632r.a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        C18632r.m90295e(eGLDisplayEglGetDisplay != null, "eglGetDisplay failed");
        int[] iArr = new int[2];
        C18632r.m90295e(EGL14.eglInitialize(eGLDisplayEglGetDisplay, iArr, 0, iArr, 1), "eglInitialize failed");
        return eGLDisplayEglGetDisplay;
    }

    /* JADX INFO: renamed from: d */
    public final void m90238d() {
    }

    /* JADX INFO: renamed from: g */
    public SurfaceTexture m90239g() {
        return (SurfaceTexture) C18598a.m90016e(this.f94499f);
    }

    /* JADX INFO: renamed from: h */
    public void m90240h(int i10) throws C18632r.a {
        EGLDisplay eGLDisplayM90237f = m90237f();
        this.f94496c = eGLDisplayM90237f;
        EGLConfig eGLConfigM90233a = m90233a(eGLDisplayM90237f);
        EGLContext eGLContextM90234b = m90234b(this.f94496c, eGLConfigM90233a, i10);
        this.f94497d = eGLContextM90234b;
        this.f94498e = m90235c(this.f94496c, eGLConfigM90233a, eGLContextM90234b, i10);
        m90236e(this.f94495b);
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.f94495b[0]);
        this.f94499f = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m90241i() {
        this.f94494a.removeCallbacks(this);
        try {
            SurfaceTexture surfaceTexture = this.f94499f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                GLES20.glDeleteTextures(1, this.f94495b, 0);
            }
        } finally {
            EGLDisplay eGLDisplay = this.f94496c;
            if (eGLDisplay != null && !eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
                EGLDisplay eGLDisplay2 = this.f94496c;
                EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
                EGL14.eglMakeCurrent(eGLDisplay2, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            }
            EGLSurface eGLSurface2 = this.f94498e;
            if (eGLSurface2 != null && !eGLSurface2.equals(EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.f94496c, this.f94498e);
            }
            EGLContext eGLContext = this.f94497d;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(this.f94496c, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGLDisplay eGLDisplay3 = this.f94496c;
            if (eGLDisplay3 != null && !eGLDisplay3.equals(EGL14.EGL_NO_DISPLAY)) {
                EGL14.eglTerminate(this.f94496c);
            }
            this.f94496c = null;
            this.f94497d = null;
            this.f94498e = null;
            this.f94499f = null;
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f94494a.post(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        m90238d();
        SurfaceTexture surfaceTexture = this.f94499f;
        if (surfaceTexture != null) {
            try {
                surfaceTexture.updateTexImage();
            } catch (RuntimeException unused) {
            }
        }
    }

    public RunnableC18628p(Handler handler) {
        this(handler, null);
    }
}
