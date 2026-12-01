package com.baidu.xclient.gdid.p238j;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.baidu.xclient.gdid.j.e */
/* JADX INFO: loaded from: classes3.dex */
public class C8174e {

    /* JADX INFO: renamed from: a */
    public EGL10 f39580a;

    /* JADX INFO: renamed from: b */
    public EGLDisplay f39581b;

    /* JADX INFO: renamed from: c */
    public EGLConfig f39582c;

    /* JADX INFO: renamed from: d */
    public EGLSurface f39583d;

    /* JADX INFO: renamed from: e */
    public EGLContext f39584e;

    /* JADX INFO: renamed from: f */
    public GL10 f39585f;

    /* JADX INFO: renamed from: h */
    public Object f39587h;

    /* JADX INFO: renamed from: g */
    public int f39586g = 1;

    /* JADX INFO: renamed from: i */
    public int f39588i = 8;

    /* JADX INFO: renamed from: j */
    public int f39589j = 8;

    /* JADX INFO: renamed from: k */
    public int f39590k = 8;

    /* JADX INFO: renamed from: l */
    public int f39591l = 8;

    /* JADX INFO: renamed from: m */
    public int f39592m = 16;

    /* JADX INFO: renamed from: n */
    public int f39593n = 4;

    /* JADX INFO: renamed from: o */
    public EGLContext f39594o = EGL10.EGL_NO_CONTEXT;

    /* JADX INFO: renamed from: a */
    public boolean m43272a(int i10, int i11) {
        int[] iArr = {12324, this.f39588i, 12323, this.f39589j, 12322, this.f39590k, 12321, this.f39591l, 12325, this.f39592m, 12352, this.f39593n, 12344};
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f39580a = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f39581b = eGLDisplayEglGetDisplay;
        this.f39580a.eglInitialize(eGLDisplayEglGetDisplay, new int[2]);
        int[] iArr2 = new int[1];
        this.f39580a.eglChooseConfig(this.f39581b, iArr, null, 0, iArr2);
        int i12 = iArr2[0];
        if (i12 == 0) {
            return false;
        }
        EGLConfig[] eGLConfigArr = new EGLConfig[i12];
        this.f39580a.eglChooseConfig(this.f39581b, iArr, eGLConfigArr, i12, iArr2);
        this.f39582c = eGLConfigArr[0];
        this.f39583d = m43270a(new int[]{12375, i10, 12374, i11, 12344});
        this.f39584e = this.f39580a.eglCreateContext(this.f39581b, this.f39582c, this.f39594o, new int[]{12440, 2, 12344});
        m43271a();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m43273b() {
        EGL10 egl10 = this.f39580a;
        EGLDisplay eGLDisplay = this.f39581b;
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        this.f39580a.eglDestroySurface(this.f39581b, this.f39583d);
        this.f39580a.eglDestroyContext(this.f39581b, this.f39584e);
        this.f39580a.eglTerminate(this.f39581b);
    }

    /* JADX INFO: renamed from: a */
    public void m43271a() {
        EGL10 egl10 = this.f39580a;
        EGLDisplay eGLDisplay = this.f39581b;
        EGLSurface eGLSurface = this.f39583d;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.f39584e);
        this.f39585f = (GL10) this.f39584e.getGL();
    }

    /* JADX INFO: renamed from: a */
    public final EGLSurface m43270a(int[] iArr) {
        int i10 = this.f39586g;
        if (i10 == 2) {
            return this.f39580a.eglCreatePixmapSurface(this.f39581b, this.f39582c, this.f39587h, iArr);
        }
        EGL10 egl10 = this.f39580a;
        return i10 != 3 ? egl10.eglCreatePbufferSurface(this.f39581b, this.f39582c, iArr) : egl10.eglCreateWindowSurface(this.f39581b, this.f39582c, this.f39587h, iArr);
    }
}
