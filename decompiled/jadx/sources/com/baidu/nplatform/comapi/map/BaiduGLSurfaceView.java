package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.p057b.p065d.C3573d;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;
import p490n6.C16412h0;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes3.dex */
public class BaiduGLSurfaceView extends SurfaceView implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: n */
    private static final C7524i f36151n = new C7524i();

    /* JADX INFO: renamed from: a */
    private final WeakReference<BaiduGLSurfaceView> f36152a;

    /* JADX INFO: renamed from: b */
    private C7523h f36153b;

    /* JADX INFO: renamed from: c */
    private GLSurfaceView.Renderer f36154c;

    /* JADX INFO: renamed from: d */
    private boolean f36155d;

    /* JADX INFO: renamed from: e */
    private GLSurfaceView.EGLConfigChooser f36156e;

    /* JADX INFO: renamed from: f */
    private GLSurfaceView.EGLContextFactory f36157f;

    /* JADX INFO: renamed from: g */
    private GLSurfaceView.EGLWindowSurfaceFactory f36158g;

    /* JADX INFO: renamed from: h */
    private GLSurfaceView.GLWrapper f36159h;

    /* JADX INFO: renamed from: i */
    private int f36160i;

    /* JADX INFO: renamed from: j */
    private int f36161j;

    /* JADX INFO: renamed from: k */
    private boolean f36162k;

    /* JADX INFO: renamed from: l */
    private InterfaceC7521f f36163l;

    /* JADX INFO: renamed from: m */
    private boolean f36164m;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$b */
    public abstract class AbstractC7517b implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: a */
        protected int[] f36165a;

        public AbstractC7517b(int[] iArr) {
            this.f36165a = m39885a(iArr);
        }

        /* JADX INFO: renamed from: a */
        private int[] m39885a(int[] iArr) {
            if (BaiduGLSurfaceView.this.f36161j != 2 && BaiduGLSurfaceView.this.f36161j != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i10 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            iArr2[i10] = 12352;
            if (BaiduGLSurfaceView.this.f36161j == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        /* JADX INFO: renamed from: a */
        public abstract EGLConfig mo39886a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f36165a, null, 0, iArr)) {
                C16412h0.m82600a("eglChooseConfig failed");
                return null;
            }
            int i10 = iArr[0];
            if (i10 <= 0) {
                C16412h0.m82600a("No configs match configSpec");
                return null;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f36165a, eGLConfigArr, i10, iArr)) {
                C16412h0.m82600a("eglChooseConfig#2 failed");
                return null;
            }
            EGLConfig eGLConfigMo39886a = mo39886a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo39886a != null) {
                return eGLConfigMo39886a;
            }
            C16412h0.m82600a("No config chosen");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$d */
    public class C7519d implements GLSurfaceView.EGLContextFactory {

        /* JADX INFO: renamed from: a */
        private int f36175a;

        private C7519d() {
            this.f36175a = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f36175a, BaiduGLSurfaceView.this.f36161j, 12344};
            if (BaiduGLSurfaceView.this.f36161j == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            C7522g.m39894b("eglDestroyContex", egl10.eglGetError());
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$e */
    public static class C7520e implements GLSurfaceView.EGLWindowSurfaceFactory {
        private C7520e() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                LogUtil.m37974e("BaiduGLSurfaceView", "eglCreateWindowSurface IllegalArgumentException: " + e10);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$f */
    public interface InterfaceC7521f {
        /* JADX INFO: renamed from: a */
        void m39888a(BaiduGLSurfaceView baiduGLSurfaceView);
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$j */
    public static class C7525j extends Writer {

        /* JADX INFO: renamed from: a */
        private StringBuilder f36211a = new StringBuilder();

        /* JADX INFO: renamed from: a */
        private void m39923a() {
            if (this.f36211a.length() > 0) {
                StringBuilder sb2 = this.f36211a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m39923a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m39923a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                char c10 = cArr[i10 + i12];
                if (c10 == '\n') {
                    m39923a();
                } else {
                    this.f36211a.append(c10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$k */
    public class C7526k extends C7518c {
        public C7526k(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0);
        }
    }

    public BaiduGLSurfaceView(Context context) {
        super(context);
        this.f36152a = new WeakReference<>(this);
        this.f36164m = true;
        m39877f();
    }

    /* JADX INFO: renamed from: e */
    private void m39875e() {
        if (this.f36153b == null) {
            return;
        }
        C18248r0.m88772a("setRenderer has already been called for this instance.");
    }

    /* JADX INFO: renamed from: f */
    private void m39877f() {
        getHolder().addCallback(this);
    }

    /* JADX INFO: renamed from: a */
    public void m39882a(int i10, int i11, int i12, int i13, int i14, int i15) {
        setEGLConfigChooser(new C7518c(i10, i11, i12, i13, i14, i15));
    }

    /* JADX INFO: renamed from: b */
    public void m39883b() {
        this.f36153b.m39913e();
    }

    public void finalize() throws Throwable {
        try {
            C7523h c7523h = this.f36153b;
            if (c7523h != null) {
                c7523h.m39911c();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f36160i;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f36162k;
    }

    public int getRenderMode() {
        return this.f36153b.m39910b();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        boolean z10;
        super.onAttachedToWindow();
        if (this.f36155d && this.f36154c != null) {
            C7523h c7523h = this.f36153b;
            int iM39910b = c7523h != null ? c7523h.m39910b() : 1;
            if (this.f36153b == null || m39884c()) {
                this.f36153b = new C7523h(this.f36152a);
                z10 = true;
            } else {
                z10 = false;
            }
            if (iM39910b != 1) {
                this.f36153b.m39907a(iM39910b);
            }
            if (z10) {
                this.f36153b.start();
            }
        }
        this.f36155d = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        C7523h c7523h;
        if (m39884c() && (c7523h = this.f36153b) != null) {
            c7523h.m39911c();
        }
        this.f36155d = true;
        super.onDetachedFromWindow();
    }

    public void setDebugFlags(int i10) {
        this.f36160i = i10;
    }

    public void setEGLConfigChooser(boolean z10) {
        setEGLConfigChooser(new C7526k(z10));
    }

    public void setEGLContextClientVersion(int i10) {
        m39875e();
        this.f36161j = i10;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        m39875e();
        this.f36157f = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        m39875e();
        this.f36158g = eGLWindowSurfaceFactory;
    }

    public void setEglSwapListener(InterfaceC7521f interfaceC7521f) {
        this.f36163l = interfaceC7521f;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.f36159h = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z10) {
        this.f36162k = z10;
    }

    public void setRenderMode(int i10) {
        this.f36153b.m39907a(i10);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        m39875e();
        if (this.f36156e == null) {
            this.f36156e = new C7526k(true);
        }
        if (this.f36157f == null) {
            this.f36157f = new C7519d();
        }
        if (this.f36158g == null) {
            this.f36158g = new C7520e();
        }
        this.f36154c = renderer;
        C7523h c7523h = new C7523h(this.f36152a);
        this.f36153b = c7523h;
        c7523h.start();
    }

    public void setRestartGLThreadOnAttach(boolean z10) {
        this.f36164m = z10;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.f36153b.m39908a(i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        C7523h c7523h = this.f36153b;
        if (c7523h != null) {
            c7523h.m39914f();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f36153b.m39915g();
    }

    /* JADX INFO: renamed from: c */
    public boolean m39884c() {
        return this.f36164m;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        m39875e();
        this.f36156e = eGLConfigChooser;
    }

    public BaiduGLSurfaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36152a = new WeakReference<>(this);
        this.f36164m = true;
        m39877f();
    }

    /* JADX INFO: renamed from: a */
    public void m39881a() {
        C7523h c7523h;
        if (m39884c() || (c7523h = this.f36153b) == null) {
            return;
        }
        c7523h.m39911c();
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$i */
    public static class C7524i {

        /* JADX INFO: renamed from: g */
        private static final Class f36203g;

        /* JADX INFO: renamed from: h */
        private static final Method f36204h;

        /* JADX INFO: renamed from: a */
        private boolean f36205a;

        /* JADX INFO: renamed from: b */
        private int f36206b;

        /* JADX INFO: renamed from: c */
        private boolean f36207c;

        /* JADX INFO: renamed from: d */
        private boolean f36208d;

        /* JADX INFO: renamed from: e */
        private boolean f36209e;

        /* JADX INFO: renamed from: f */
        private C7523h f36210f;

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                f36203g = cls;
                Method declaredMethod = cls.getDeclaredMethod("getInt", String.class, Integer.TYPE);
                f36204h = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e10) {
                C3573d.m15456a(e10);
            }
        }

        private C7524i() {
        }

        /* JADX INFO: renamed from: c */
        private void m39916c() {
            if (this.f36205a) {
                return;
            }
            try {
                this.f36206b = ((Integer) f36204h.invoke(null, "ro.opengles.version", 0)).intValue();
            } catch (Exception unused) {
                this.f36206b = 65536;
            }
            if (this.f36206b >= 131072) {
                this.f36208d = true;
            }
            this.f36205a = true;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m39918a(GL10 gl10) {
            try {
                if (!this.f36207c) {
                    m39916c();
                    String strGlGetString = gl10.glGetString(7937);
                    if (this.f36206b < 131072) {
                        this.f36208d = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                        notifyAll();
                    }
                    this.f36209e = !this.f36208d;
                    this.f36207c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m39920b(C7523h c7523h) {
            try {
                c7523h.f36184b = true;
                if (this.f36210f == c7523h) {
                    this.f36210f = null;
                }
                notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized boolean m39921b() {
            m39916c();
            return !this.f36208d;
        }

        /* JADX INFO: renamed from: a */
        public synchronized boolean m39919a() {
            return this.f36209e;
        }

        /* JADX INFO: renamed from: c */
        public boolean m39922c(C7523h c7523h) {
            C7523h c7523h2 = this.f36210f;
            if (c7523h2 != c7523h && c7523h2 != null) {
                m39916c();
                if (this.f36208d) {
                    return true;
                }
                C7523h c7523h3 = this.f36210f;
                if (c7523h3 == null) {
                    return false;
                }
                c7523h3.m39912d();
                return false;
            }
            this.f36210f = c7523h;
            notifyAll();
            return true;
        }

        /* JADX INFO: renamed from: a */
        public void m39917a(C7523h c7523h) {
            if (this.f36210f == c7523h) {
                this.f36210f = null;
            }
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$g */
    public static class C7522g {

        /* JADX INFO: renamed from: a */
        private WeakReference<BaiduGLSurfaceView> f36177a;

        /* JADX INFO: renamed from: b */
        EGL10 f36178b;

        /* JADX INFO: renamed from: c */
        EGLDisplay f36179c;

        /* JADX INFO: renamed from: d */
        EGLSurface f36180d;

        /* JADX INFO: renamed from: e */
        EGLConfig f36181e;

        /* JADX INFO: renamed from: f */
        EGLContext f36182f;

        public C7522g(WeakReference<BaiduGLSurfaceView> weakReference) {
            this.f36177a = weakReference;
        }

        /* JADX INFO: renamed from: a */
        private static String m39889a(int i10) {
            switch (i10) {
                case 12288:
                    return "EGL_SUCCESS";
                case 12289:
                    return "EGL_NOT_INITIALIZED";
                case 12290:
                    return "EGL_BAD_ACCESS";
                case 12291:
                    return "EGL_BAD_ALLOC";
                case 12292:
                    return "EGL_BAD_ATTRIBUTE";
                case 12293:
                    return "EGL_BAD_CONFIG";
                case 12294:
                    return "EGL_BAD_CONTEXT";
                case ErrorCode.SUB_ERR_SEND_TIMEOUT /* 12295 */:
                    return "EGL_BAD_CURRENT_SURFACE";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_STATUS /* 12296 */:
                    return "EGL_BAD_DISPLAY";
                case 12297:
                    return "EGL_BAD_MATCH";
                case ErrorCode.SUB_ERR_RESPONSE_BAD_RESULT /* 12298 */:
                    return "EGL_BAD_NATIVE_PIXMAP";
                case ErrorCode.SUB_ERR_WAITING_COMMAND_TIMEOUT /* 12299 */:
                    return "EGL_BAD_NATIVE_WINDOW";
                case 12300:
                    return "EGL_BAD_PARAMETER";
                case 12301:
                    return "EGL_BAD_SURFACE";
                case 12302:
                    return "EGL_CONTEXT_LOST";
                default:
                    return m39893b(i10);
            }
        }

        /* JADX INFO: renamed from: g */
        private void m39895g() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f36180d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f36178b.eglMakeCurrent(this.f36179c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            BaiduGLSurfaceView baiduGLSurfaceView = this.f36177a.get();
            if (baiduGLSurfaceView != null) {
                baiduGLSurfaceView.f36158g.destroySurface(this.f36178b, this.f36179c, this.f36180d);
            }
            this.f36180d = null;
        }

        /* JADX INFO: renamed from: b */
        public boolean m39897b() {
            if (this.f36178b == null) {
                C3552j.m15396a("egl not initialized");
                return false;
            }
            if (this.f36179c == null) {
                C3552j.m15396a("eglDisplay not initialized");
                return false;
            }
            if (this.f36181e == null) {
                C3552j.m15396a("mEglConfig not initialized");
                return false;
            }
            m39895g();
            BaiduGLSurfaceView baiduGLSurfaceView = this.f36177a.get();
            if (baiduGLSurfaceView != null) {
                this.f36180d = baiduGLSurfaceView.f36158g.createWindowSurface(this.f36178b, this.f36179c, this.f36181e, baiduGLSurfaceView.getHolder());
            } else {
                this.f36180d = null;
            }
            EGLSurface eGLSurface = this.f36180d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f36178b.eglGetError() == 12299) {
                    LogUtil.m37974e("BaiduGLSurfaceView-EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f36178b.eglMakeCurrent(this.f36179c, eGLSurface, eGLSurface, this.f36182f)) {
                return true;
            }
            m39892a("EGLHelper", "eglMakeCurrent", this.f36178b.eglGetError());
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m39898c() {
            m39895g();
        }

        /* JADX INFO: renamed from: d */
        public void m39899d() {
            if (this.f36182f != null) {
                BaiduGLSurfaceView baiduGLSurfaceView = this.f36177a.get();
                if (baiduGLSurfaceView != null) {
                    baiduGLSurfaceView.f36157f.destroyContext(this.f36178b, this.f36179c, this.f36182f);
                }
                this.f36182f = null;
            }
            EGLDisplay eGLDisplay = this.f36179c;
            if (eGLDisplay != null) {
                this.f36178b.eglTerminate(eGLDisplay);
                this.f36179c = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m39900e() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f36178b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f36179c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                C3552j.m15396a("eglGetDisplay failed");
                return;
            }
            if (!this.f36178b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                C3552j.m15396a("eglInitialize failed");
                return;
            }
            BaiduGLSurfaceView baiduGLSurfaceView = this.f36177a.get();
            if (baiduGLSurfaceView == null) {
                this.f36181e = null;
                this.f36182f = null;
            } else {
                this.f36181e = baiduGLSurfaceView.f36156e.chooseConfig(this.f36178b, this.f36179c);
                this.f36182f = baiduGLSurfaceView.f36157f.createContext(this.f36178b, this.f36179c, this.f36181e);
            }
            EGLContext eGLContext = this.f36182f;
            if (eGLContext != null && eGLContext != EGL10.EGL_NO_CONTEXT) {
                this.f36180d = null;
            } else {
                this.f36182f = null;
                m39891a("createContext");
                throw null;
            }
        }

        /* JADX INFO: renamed from: f */
        public int m39901f() {
            if (this.f36178b.eglSwapBuffers(this.f36179c, this.f36180d)) {
                return 12288;
            }
            return this.f36178b.eglGetError();
        }

        /* JADX INFO: renamed from: a */
        private void m39891a(String str) {
            m39894b(str, this.f36178b.eglGetError());
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static void m39892a(String str, String str2, int i10) {
            LogUtil.m37974e(str, m39890a(str2, i10));
        }

        /* JADX INFO: renamed from: a */
        public static String m39890a(String str, int i10) {
            return str + " failed: " + m39889a(i10);
        }

        /* JADX INFO: renamed from: a */
        public GL m39896a() {
            GL gl2 = this.f36182f.getGL();
            BaiduGLSurfaceView baiduGLSurfaceView = this.f36177a.get();
            if (baiduGLSurfaceView == null) {
                return gl2;
            }
            if (baiduGLSurfaceView.f36159h != null) {
                gl2 = baiduGLSurfaceView.f36159h.wrap(gl2);
            }
            if ((baiduGLSurfaceView.f36160i & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (baiduGLSurfaceView.f36160i & 1) == 0 ? 0 : 1, (baiduGLSurfaceView.f36160i & 2) != 0 ? new C7525j() : null);
            }
            return gl2;
        }

        /* JADX INFO: renamed from: b */
        public static void m39894b(String str, int i10) {
            throw new RuntimeException(m39890a(str, i10));
        }

        /* JADX INFO: renamed from: b */
        private static String m39893b(int i10) {
            return "0x" + Integer.toHexString(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$h */
    public static class C7523h extends Thread {

        /* JADX INFO: renamed from: a */
        private boolean f36183a;

        /* JADX INFO: renamed from: b */
        private boolean f36184b;

        /* JADX INFO: renamed from: c */
        private boolean f36185c;

        /* JADX INFO: renamed from: d */
        private boolean f36186d;

        /* JADX INFO: renamed from: e */
        private boolean f36187e;

        /* JADX INFO: renamed from: f */
        private boolean f36188f;

        /* JADX INFO: renamed from: g */
        private boolean f36189g;

        /* JADX INFO: renamed from: h */
        private boolean f36190h;

        /* JADX INFO: renamed from: i */
        private boolean f36191i;

        /* JADX INFO: renamed from: j */
        private boolean f36192j;

        /* JADX INFO: renamed from: k */
        private boolean f36193k;

        /* JADX INFO: renamed from: p */
        private boolean f36198p;

        /* JADX INFO: renamed from: s */
        private C7522g f36201s;

        /* JADX INFO: renamed from: t */
        private WeakReference<BaiduGLSurfaceView> f36202t;

        /* JADX INFO: renamed from: q */
        private ArrayList<Runnable> f36199q = new ArrayList<>();

        /* JADX INFO: renamed from: r */
        private boolean f36200r = true;

        /* JADX INFO: renamed from: l */
        private int f36194l = 0;

        /* JADX INFO: renamed from: m */
        private int f36195m = 0;

        /* JADX INFO: renamed from: o */
        private boolean f36197o = true;

        /* JADX INFO: renamed from: n */
        private int f36196n = 1;

        public C7523h(WeakReference<BaiduGLSurfaceView> weakReference) {
            this.f36202t = weakReference;
        }

        /* JADX WARN: Code duplicated, block: B:164:0x023a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: h */
        private void m39903h() throws InterruptedException {
            boolean z10;
            boolean z11;
            BaiduGLSurfaceView baiduGLSurfaceView;
            this.f36201s = new C7522g(this.f36202t);
            this.f36190h = false;
            this.f36191i = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            int i10 = 0;
            int i11 = 0;
            boolean z19 = false;
            GL10 gl10 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (BaiduGLSurfaceView.f36151n) {
                            while (true) {
                                if (this.f36183a) {
                                    synchronized (BaiduGLSurfaceView.f36151n) {
                                        m39906k();
                                        m39905j();
                                    }
                                    return;
                                }
                                if (!this.f36199q.isEmpty()) {
                                    runnableRemove = this.f36199q.remove(0);
                                    z10 = false;
                                    break;
                                }
                                boolean z20 = this.f36186d;
                                boolean z21 = this.f36185c;
                                if (z20 != z21) {
                                    this.f36186d = z21;
                                    BaiduGLSurfaceView.f36151n.notifyAll();
                                } else {
                                    z21 = false;
                                }
                                if (this.f36193k) {
                                    m39906k();
                                    m39905j();
                                    this.f36193k = false;
                                    z14 = true;
                                }
                                if (z12) {
                                    m39906k();
                                    m39905j();
                                    z12 = false;
                                }
                                if (z21 && this.f36191i) {
                                    m39906k();
                                }
                                if (z21 && this.f36190h && ((baiduGLSurfaceView = this.f36202t.get()) == null || !baiduGLSurfaceView.f36162k || BaiduGLSurfaceView.f36151n.m39919a())) {
                                    m39905j();
                                }
                                if (z21 && BaiduGLSurfaceView.f36151n.m39921b()) {
                                    this.f36201s.m39899d();
                                }
                                if (!this.f36187e && !this.f36189g) {
                                    if (this.f36191i) {
                                        m39906k();
                                    }
                                    this.f36189g = true;
                                    this.f36188f = false;
                                    BaiduGLSurfaceView.f36151n.notifyAll();
                                }
                                if (this.f36187e && this.f36189g) {
                                    this.f36189g = false;
                                    BaiduGLSurfaceView.f36151n.notifyAll();
                                }
                                if (z13) {
                                    this.f36198p = true;
                                    BaiduGLSurfaceView.f36151n.notifyAll();
                                    z13 = false;
                                    z19 = false;
                                }
                                if (m39904i()) {
                                    if (!this.f36190h) {
                                        if (z14) {
                                            z14 = false;
                                        } else if (BaiduGLSurfaceView.f36151n.m39922c(this)) {
                                            try {
                                                this.f36201s.m39900e();
                                                this.f36190h = true;
                                                BaiduGLSurfaceView.f36151n.notifyAll();
                                                z15 = true;
                                            } catch (RuntimeException e10) {
                                                BaiduGLSurfaceView.f36151n.m39917a(this);
                                                throw e10;
                                            }
                                        }
                                    }
                                    if (this.f36190h && !this.f36191i) {
                                        this.f36191i = true;
                                        z16 = true;
                                        z17 = true;
                                        z18 = true;
                                    }
                                    if (this.f36191i) {
                                        if (this.f36200r) {
                                            i10 = this.f36194l;
                                            i11 = this.f36195m;
                                            z10 = false;
                                            this.f36200r = false;
                                            z16 = true;
                                            z18 = true;
                                            z19 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        this.f36197o = z10;
                                        BaiduGLSurfaceView.f36151n.notifyAll();
                                        break;
                                    }
                                }
                                BaiduGLSurfaceView.f36151n.wait();
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z16) {
                            if (this.f36201s.m39897b()) {
                                synchronized (BaiduGLSurfaceView.f36151n) {
                                    this.f36192j = true;
                                    BaiduGLSurfaceView.f36151n.notifyAll();
                                }
                                z16 = z10;
                            } else {
                                synchronized (BaiduGLSurfaceView.f36151n) {
                                    this.f36192j = true;
                                    this.f36188f = true;
                                    BaiduGLSurfaceView.f36151n.notifyAll();
                                }
                            }
                            synchronized (BaiduGLSurfaceView.f36151n) {
                                m39906k();
                                m39905j();
                                throw th;
                            }
                        }
                        if (z17) {
                            GL10 gl11 = (GL10) this.f36201s.m39896a();
                            BaiduGLSurfaceView.f36151n.m39918a(gl11);
                            gl10 = gl11;
                            z17 = z10;
                        }
                        if (z15) {
                            BaiduGLSurfaceView baiduGLSurfaceView2 = this.f36202t.get();
                            if (baiduGLSurfaceView2 != null) {
                                baiduGLSurfaceView2.f36154c.onSurfaceCreated(gl10, this.f36201s.f36181e);
                            }
                            z15 = z10;
                        }
                        if (z18) {
                            BaiduGLSurfaceView baiduGLSurfaceView3 = this.f36202t.get();
                            if (baiduGLSurfaceView3 != null) {
                                baiduGLSurfaceView3.f36154c.onSurfaceChanged(gl10, i10, i11);
                            }
                            z18 = z10;
                        }
                        BaiduGLSurfaceView baiduGLSurfaceView4 = this.f36202t.get();
                        if (baiduGLSurfaceView4 != null) {
                            baiduGLSurfaceView4.f36154c.onDrawFrame(gl10);
                        }
                        int iM39901f = this.f36201s.m39901f();
                        if (iM39901f == 12288) {
                            z11 = true;
                            BaiduGLSurfaceView baiduGLSurfaceView5 = this.f36202t.get();
                            if (baiduGLSurfaceView5 != null && baiduGLSurfaceView5.f36163l != null) {
                                baiduGLSurfaceView5.f36163l.m39888a(baiduGLSurfaceView5);
                            }
                        } else if (iM39901f != 12302) {
                            C7522g.m39892a("GLThread", "eglSwapBuffers", iM39901f);
                            synchronized (BaiduGLSurfaceView.f36151n) {
                                z11 = true;
                                this.f36188f = true;
                                BaiduGLSurfaceView.f36151n.notifyAll();
                            }
                        } else {
                            z11 = true;
                            z12 = true;
                        }
                        if (z19) {
                            z13 = z11;
                        }
                    } catch (Throwable th2) {
                        synchronized (BaiduGLSurfaceView.f36151n) {
                            m39906k();
                            m39905j();
                            throw th2;
                        }
                    }
                }
                runnableRemove.run();
            }
        }

        /* JADX INFO: renamed from: i */
        private boolean m39904i() {
            if (this.f36186d || !this.f36187e || this.f36188f || this.f36194l <= 0 || this.f36195m <= 0) {
                return false;
            }
            return this.f36197o || this.f36196n == 1;
        }

        /* JADX INFO: renamed from: j */
        private void m39905j() {
            if (this.f36190h) {
                this.f36201s.m39899d();
                this.f36190h = false;
                BaiduGLSurfaceView.f36151n.m39917a(this);
            }
        }

        /* JADX INFO: renamed from: k */
        private void m39906k() {
            if (this.f36191i) {
                this.f36191i = false;
                this.f36201s.m39898c();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m39908a(int i10, int i11) {
            synchronized (BaiduGLSurfaceView.f36151n) {
                this.f36194l = i10;
                this.f36195m = i11;
                this.f36200r = true;
                this.f36197o = true;
                this.f36198p = false;
                BaiduGLSurfaceView.f36151n.notifyAll();
                while (!this.f36184b && !this.f36186d && !this.f36198p && m39909a()) {
                    try {
                        BaiduGLSurfaceView.f36151n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public int m39910b() {
            int i10;
            synchronized (BaiduGLSurfaceView.f36151n) {
                i10 = this.f36196n;
            }
            return i10;
        }

        /* JADX INFO: renamed from: c */
        public void m39911c() {
            synchronized (BaiduGLSurfaceView.f36151n) {
                this.f36183a = true;
                BaiduGLSurfaceView.f36151n.notifyAll();
                while (!this.f36184b) {
                    try {
                        BaiduGLSurfaceView.f36151n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m39912d() {
            this.f36193k = true;
            BaiduGLSurfaceView.f36151n.notifyAll();
        }

        /* JADX INFO: renamed from: e */
        public void m39913e() {
            synchronized (BaiduGLSurfaceView.f36151n) {
                this.f36197o = true;
                BaiduGLSurfaceView.f36151n.notifyAll();
            }
        }

        /* JADX INFO: renamed from: f */
        public void m39914f() {
            synchronized (BaiduGLSurfaceView.f36151n) {
                this.f36187e = true;
                this.f36192j = false;
                BaiduGLSurfaceView.f36151n.notifyAll();
                while (this.f36189g && !this.f36192j && !this.f36184b) {
                    try {
                        BaiduGLSurfaceView.f36151n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public void m39915g() {
            synchronized (BaiduGLSurfaceView.f36151n) {
                this.f36187e = false;
                BaiduGLSurfaceView.f36151n.notifyAll();
                while (!this.f36189g && !this.f36184b) {
                    try {
                        BaiduGLSurfaceView.f36151n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName("GLThread " + getId());
            try {
                m39903h();
            } catch (InterruptedException unused) {
            } finally {
                BaiduGLSurfaceView.f36151n.m39920b(this);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m39909a() {
            return this.f36190h && this.f36191i && m39904i();
        }

        /* JADX INFO: renamed from: a */
        public void m39907a(int i10) {
            if (i10 >= 0 && i10 <= 1) {
                synchronized (BaiduGLSurfaceView.f36151n) {
                    this.f36196n = i10;
                    BaiduGLSurfaceView.f36151n.notifyAll();
                }
                return;
            }
            C16412h0.m82600a("renderMode");
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BaiduGLSurfaceView$c */
    public class C7518c extends AbstractC7517b {

        /* JADX INFO: renamed from: c */
        private int[] f36167c;

        /* JADX INFO: renamed from: d */
        protected int f36168d;

        /* JADX INFO: renamed from: e */
        protected int f36169e;

        /* JADX INFO: renamed from: f */
        protected int f36170f;

        /* JADX INFO: renamed from: g */
        protected int f36171g;

        /* JADX INFO: renamed from: h */
        protected int f36172h;

        /* JADX INFO: renamed from: i */
        protected int f36173i;

        public C7518c(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12344});
            this.f36167c = new int[1];
            this.f36168d = i10;
            this.f36169e = i11;
            this.f36170f = i12;
            this.f36171g = i13;
            this.f36172h = i14;
            this.f36173i = i15;
        }

        @Override // com.baidu.nplatform.comapi.map.BaiduGLSurfaceView.AbstractC7517b
        /* JADX INFO: renamed from: a */
        public EGLConfig mo39886a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            int i10 = 0;
            while (i10 < length) {
                EGLConfig eGLConfig = eGLConfigArr[i10];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM39887a = m39887a(egl11, eGLDisplay2, eGLConfig, 12325, 0);
                int iM39887a2 = m39887a(egl11, eGLDisplay2, eGLConfig, 12326, 0);
                if (iM39887a >= this.f36172h && iM39887a2 >= this.f36173i) {
                    int iM39887a3 = m39887a(egl11, eGLDisplay2, eGLConfig, 12324, 0);
                    int iM39887a4 = m39887a(egl11, eGLDisplay2, eGLConfig, 12323, 0);
                    int iM39887a5 = m39887a(egl11, eGLDisplay2, eGLConfig, 12322, 0);
                    int iM39887a6 = m39887a(egl11, eGLDisplay2, eGLConfig, 12321, 0);
                    if (iM39887a3 == this.f36168d && iM39887a4 == this.f36169e && iM39887a5 == this.f36170f && iM39887a6 == this.f36171g) {
                        return eGLConfig;
                    }
                }
                i10++;
                egl10 = egl11;
                eGLDisplay = eGLDisplay2;
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        private int m39887a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f36167c) ? this.f36167c[0] : i11;
        }
    }
}
