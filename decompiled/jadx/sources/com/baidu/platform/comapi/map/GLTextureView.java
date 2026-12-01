package com.baidu.platform.comapi.map;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.p057b.p065d.C3573d;
import com.baidu.platform.comapi.util.EglConfigUtils;
import com.baidu.platform.p227gl.GLThreadShareLock;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.nio.IntBuffer;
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
public class GLTextureView extends TextureView implements TextureView.SurfaceTextureListener {
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int RENDERMODE_WHEN_DIRTY = 0;

    /* JADX INFO: renamed from: a */
    private static final C7624h f36736a = new C7624h(null);

    /* JADX INFO: renamed from: b */
    private int f36737b;

    /* JADX INFO: renamed from: c */
    private final View.OnLayoutChangeListener f36738c;

    /* JADX INFO: renamed from: d */
    private final WeakReference<GLTextureView> f36739d;

    /* JADX INFO: renamed from: e */
    private C7623g f36740e;

    /* JADX INFO: renamed from: f */
    private SurfaceRenderer f36741f;

    /* JADX INFO: renamed from: g */
    private boolean f36742g;

    /* JADX INFO: renamed from: h */
    private GLSurfaceView.EGLConfigChooser f36743h;

    /* JADX INFO: renamed from: i */
    private GLSurfaceView.EGLContextFactory f36744i;

    /* JADX INFO: renamed from: j */
    private GLSurfaceView.EGLWindowSurfaceFactory f36745j;

    /* JADX INFO: renamed from: k */
    private GLSurfaceView.GLWrapper f36746k;

    /* JADX INFO: renamed from: l */
    private int f36747l;

    /* JADX INFO: renamed from: m */
    private int f36748m;

    /* JADX INFO: renamed from: n */
    private boolean f36749n;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$a */
    public class ViewOnLayoutChangeListenerC7617a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC7617a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            GLTextureView gLTextureView = GLTextureView.this;
            gLTextureView.onSurfaceTextureSizeChanged(gLTextureView.getSurfaceTexture(), i12 - i10, i13 - i11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$b */
    public abstract class AbstractC7618b implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: a */
        protected int[] f36751a;

        public AbstractC7618b(int[] iArr) {
            this.f36751a = m40687a(iArr);
        }

        /* JADX INFO: renamed from: a */
        private int[] m40687a(int[] iArr) {
            if (GLTextureView.this.f36748m != 2 && GLTextureView.this.f36748m != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i10 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            iArr2[i10] = 12352;
            if (GLTextureView.this.f36748m == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        /* JADX INFO: renamed from: a */
        public abstract EGLConfig mo40688a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f36751a, null, 0, iArr)) {
                C16412h0.m82600a("eglChooseConfig failed");
                return null;
            }
            int i10 = iArr[0];
            if (i10 <= 0) {
                C16412h0.m82600a("No configs match configSpec");
                return null;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f36751a, eGLConfigArr, i10, iArr)) {
                C16412h0.m82600a("eglChooseConfig#2 failed");
                return null;
            }
            EGLConfig eGLConfigMo40688a = mo40688a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo40688a != null) {
                return eGLConfigMo40688a;
            }
            C16412h0.m82600a("No config chosen");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$i */
    public static class C7625i extends Writer {

        /* JADX INFO: renamed from: a */
        private StringBuilder f36798a = new StringBuilder();

        /* JADX INFO: renamed from: a */
        private void m40725a() {
            if (this.f36798a.length() > 0) {
                StringBuilder sb2 = this.f36798a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m40725a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m40725a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                char c10 = cArr[i10 + i12];
                if (c10 == '\n') {
                    m40725a();
                } else {
                    this.f36798a.append(c10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$j */
    public class C7626j extends C7619c {
        public C7626j(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0);
        }
    }

    public GLTextureView(Context context) {
        super(context);
        this.f36737b = 60;
        this.f36738c = new ViewOnLayoutChangeListenerC7617a();
        this.f36739d = new WeakReference<>(this);
        m40681c();
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m40675a(int i10, int i11, int i12, int i13, GL10 gl10, Bitmap.Config config) {
        int i14 = i12 * i13;
        int[] iArr = new int[i14];
        int[] iArr2 = new int[i14];
        IntBuffer intBufferWrap = IntBuffer.wrap(iArr);
        intBufferWrap.position(0);
        try {
            gl10.glReadPixels(i10, i11, i12, i13, 6408, 5121, intBufferWrap);
            for (int i15 = 0; i15 < i13; i15++) {
                int i16 = i15 * i12;
                int i17 = ((i13 - i15) - 1) * i12;
                for (int i18 = 0; i18 < i12; i18++) {
                    int i19 = iArr[i16 + i18];
                    iArr2[i17 + i18] = (i19 & (-16711936)) | ((i19 << 16) & 16711680) | ((i19 >> 16) & 255);
                }
            }
            return config == null ? Bitmap.createBitmap(iArr2, i12, i13, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i12, i13, config);
        } catch (GLException unused) {
            return null;
        } catch (OutOfMemoryError e10) {
            Log.e("OutOfMemoryError", " createBitmap cause OutOfMemoryError : " + e10.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m40679b() {
        if (this.f36740e == null) {
            return;
        }
        C18248r0.m88772a("setRenderer has already been called for this instance.");
    }

    /* JADX INFO: renamed from: c */
    private void m40681c() {
        setSurfaceTextureListener(this);
        addOnLayoutChangeListener(this.f36738c);
    }

    public Bitmap captureImageFromSurface(int i10, int i11, int i12, int i13, Object obj, Bitmap.Config config) {
        return m40675a(i10, i11, i12, i13, (GL10) obj, config);
    }

    public void finalize() throws Throwable {
        try {
            C7623g c7623g = this.f36740e;
            if (c7623g != null) {
                c7623g.m40713g();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f36747l;
    }

    public int getFPS() {
        return this.f36737b;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f36749n;
    }

    public int getRenderMode() {
        return this.f36740e.m40710b();
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d("GLTextureView", "onAttachedToWindow reattach =" + this.f36742g);
        if (this.f36742g && this.f36741f != null) {
            C7623g c7623g = this.f36740e;
            int iM40710b = c7623g != null ? c7623g.m40710b() : 1;
            C7623g c7623g2 = new C7623g(this.f36739d);
            this.f36740e = c7623g2;
            if (iM40710b != 1) {
                c7623g2.m40706a(iM40710b);
            }
            this.f36740e.start();
        }
        this.f36742g = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        Log.d("GLTextureView", "onDetachedFromWindow");
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40713g();
        }
        this.f36742g = true;
        super.onDetachedFromWindow();
    }

    public void onPause() {
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40711d();
        }
    }

    public void onResume() {
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40712e();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        surfaceCreated(surfaceTexture);
        surfaceChanged(surfaceTexture, 0, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceDestroyed(surfaceTexture);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        surfaceChanged(surfaceTexture, 0, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void queueEvent(Runnable runnable) {
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40708a(runnable);
        }
    }

    public void requestRender() {
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40715i();
        }
    }

    public void setDebugFlags(int i10) {
        this.f36747l = i10;
    }

    public void setEGLConfigChooser(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        setEGLConfigChooser(new C7619c(i10, i11, i12, i13, i14, i15, i16));
    }

    public void setEGLContextClientVersion(int i10) {
        m40679b();
        this.f36748m = i10;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        m40679b();
        this.f36744i = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        m40679b();
        this.f36745j = eGLWindowSurfaceFactory;
    }

    public void setFPS(int i10) {
        this.f36737b = i10;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.f36746k = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z10) {
        this.f36749n = z10;
    }

    public void setRenderMode(int i10) {
        this.f36740e.m40706a(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.baidu.platform.comapi.map.GLTextureView] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        ?? r10;
        m40679b();
        if (this.f36743h == null) {
            r10 = 8;
            try {
                try {
                    if (EglConfigUtils.isSupportConfig(8, 8, 8, 0, 24, 8, 0, 0)) {
                        GLTextureView gLTextureView = this;
                        gLTextureView.setEGLConfigChooser(8, 8, 8, 0, 24, 8);
                        r10 = gLTextureView;
                    } else {
                        r10 = this;
                        setEGLConfigChooser(true);
                    }
                } catch (IllegalArgumentException unused) {
                    setEGLConfigChooser(true);
                }
            } catch (IllegalArgumentException unused2) {
                r10 = this;
            }
        } else {
            r10 = this;
        }
        ViewOnLayoutChangeListenerC7617a viewOnLayoutChangeListenerC7617a = null;
        if (r10.f36744i == null) {
            r10.f36744i = new C7620d(this, viewOnLayoutChangeListenerC7617a);
        }
        if (r10.f36745j == null) {
            r10.f36745j = new C7621e(viewOnLayoutChangeListenerC7617a);
        }
        r10.f36741f = surfaceRenderer;
        C7623g c7623g = new C7623g(r10.f36739d);
        r10.f36740e = c7623g;
        c7623g.start();
    }

    public void surfaceChanged(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40707a(i11, i12);
        }
    }

    public void surfaceCreated(SurfaceTexture surfaceTexture) {
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40716l();
        }
    }

    public void surfaceDestroyed(SurfaceTexture surfaceTexture) {
        C7623g c7623g = this.f36740e;
        if (c7623g != null) {
            c7623g.m40717m();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$e */
    public static class C7621e implements GLSurfaceView.EGLWindowSurfaceFactory {
        private C7621e() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                Log.e("GLTextureView", "eglCreateWindowSurface", e10);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        public /* synthetic */ C7621e(ViewOnLayoutChangeListenerC7617a viewOnLayoutChangeListenerC7617a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$h */
    public static class C7624h {

        /* JADX INFO: renamed from: a */
        private static String f36789a = "GLThreadManager";

        /* JADX INFO: renamed from: b */
        private static final Class f36790b;

        /* JADX INFO: renamed from: c */
        private static final Method f36791c;

        /* JADX INFO: renamed from: d */
        private boolean f36792d;

        /* JADX INFO: renamed from: e */
        private int f36793e;

        /* JADX INFO: renamed from: f */
        private boolean f36794f;

        /* JADX INFO: renamed from: g */
        private boolean f36795g;

        /* JADX INFO: renamed from: h */
        private boolean f36796h;

        /* JADX INFO: renamed from: i */
        private C7623g f36797i;

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                f36790b = cls;
                Method declaredMethod = cls.getDeclaredMethod("getInt", String.class, Integer.TYPE);
                f36791c = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e10) {
                C3573d.m15456a(e10);
            }
        }

        private C7624h() {
        }

        /* JADX INFO: renamed from: a */
        public void m40720a(GL10 gl10) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                try {
                    if (!this.f36794f) {
                        m40718a();
                        String strGlGetString = gl10.glGetString(7937);
                        if (this.f36793e < 131072) {
                            this.f36795g = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                            obj.notifyAll();
                        }
                        this.f36796h = !this.f36795g;
                        Log.w(f36789a, "checkGLDriver renderer = \"" + strGlGetString + "\" multipleContextsAllowed = " + this.f36795g + " mLimitedGLESContexts = " + this.f36796h);
                        this.f36794f = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m40721b(C7623g c7623g) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                try {
                    c7623g.f36771b = true;
                    if (this.f36797i == c7623g) {
                        this.f36797i = null;
                    }
                    obj.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m40724c(C7623g c7623g) {
            C7623g c7623g2 = this.f36797i;
            if (c7623g2 == c7623g || c7623g2 == null) {
                this.f36797i = c7623g;
                GLThreadShareLock.LOCK.notifyAll();
                return true;
            }
            m40718a();
            if (this.f36795g) {
                return true;
            }
            C7623g c7623g3 = this.f36797i;
            if (c7623g3 == null) {
                return false;
            }
            c7623g3.m40714h();
            return false;
        }

        public /* synthetic */ C7624h(ViewOnLayoutChangeListenerC7617a viewOnLayoutChangeListenerC7617a) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public boolean m40722b() {
            boolean z10;
            synchronized (GLThreadShareLock.LOCK) {
                z10 = this.f36796h;
            }
            return z10;
        }

        /* JADX INFO: renamed from: c */
        public boolean m40723c() {
            boolean z10;
            synchronized (GLThreadShareLock.LOCK) {
                m40718a();
                z10 = !this.f36795g;
            }
            return z10;
        }

        /* JADX INFO: renamed from: a */
        public void m40719a(C7623g c7623g) {
            if (this.f36797i == c7623g) {
                this.f36797i = null;
            }
            GLThreadShareLock.LOCK.notifyAll();
        }

        /* JADX INFO: renamed from: a */
        private void m40718a() {
            if (this.f36792d) {
                return;
            }
            try {
                this.f36793e = ((Integer) f36791c.invoke(null, "ro.opengles.version", 0)).intValue();
            } catch (Exception unused) {
                this.f36793e = 65536;
            }
            if (this.f36793e >= 131072) {
                this.f36795g = true;
            }
            Log.w(f36789a, "checkGLESVersion mGLESVersion = " + this.f36793e + " mMultipleGLESContextsAllowed = " + this.f36795g);
            this.f36792d = true;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$d */
    public class C7620d implements GLSurfaceView.EGLContextFactory {

        /* JADX INFO: renamed from: a */
        private int f36762a;

        private C7620d() {
            this.f36762a = 12440;
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f36762a, GLTextureView.this.f36748m, 12344};
            if (GLTextureView.this.f36748m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            C7622f.m40693b("eglDestroyContex", egl10.eglGetError());
        }

        public /* synthetic */ C7620d(GLTextureView gLTextureView, ViewOnLayoutChangeListenerC7617a viewOnLayoutChangeListenerC7617a) {
            this();
        }
    }

    public void setEGLConfigChooser(boolean z10) {
        setEGLConfigChooser(new C7626j(z10));
    }

    public void setEGLConfigChooser(int i10, int i11, int i12, int i13, int i14, int i15) {
        setEGLConfigChooser(new C7619c(i10, i11, i12, i13, i14, i15));
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        m40679b();
        this.f36743h = eGLConfigChooser;
    }

    public GLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36737b = 60;
        this.f36738c = new ViewOnLayoutChangeListenerC7617a();
        this.f36739d = new WeakReference<>(this);
        m40681c();
    }

    public GLTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f36737b = 60;
        this.f36738c = new ViewOnLayoutChangeListenerC7617a();
        this.f36739d = new WeakReference<>(this);
        m40681c();
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$c */
    public class C7619c extends AbstractC7618b {

        /* JADX INFO: renamed from: c */
        private int[] f36753c;

        /* JADX INFO: renamed from: d */
        protected int f36754d;

        /* JADX INFO: renamed from: e */
        protected int f36755e;

        /* JADX INFO: renamed from: f */
        protected int f36756f;

        /* JADX INFO: renamed from: g */
        protected int f36757g;

        /* JADX INFO: renamed from: h */
        protected int f36758h;

        /* JADX INFO: renamed from: i */
        protected int f36759i;

        /* JADX INFO: renamed from: j */
        protected int f36760j;

        public C7619c(int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12338, 1, 12337, i16, 12344});
            this.f36753c = new int[1];
            this.f36754d = i10;
            this.f36755e = i11;
            this.f36756f = i12;
            this.f36757g = i13;
            this.f36758h = i14;
            this.f36759i = i15;
            this.f36760j = i16;
        }

        @Override // com.baidu.platform.comapi.map.GLTextureView.AbstractC7618b
        /* JADX INFO: renamed from: a */
        public EGLConfig mo40688a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i10 = 0;
            while (i10 < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i10];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM40689a = m40689a(egl11, eGLDisplay2, eGLConfig2, 12325, 0);
                int iM40689a2 = m40689a(egl11, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iM40689a >= this.f36758h && iM40689a2 >= this.f36759i) {
                    int iM40689a3 = m40689a(egl11, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iM40689a4 = m40689a(egl11, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iM40689a5 = m40689a(egl11, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iM40689a6 = m40689a(egl11, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iM40689a3 == this.f36754d && iM40689a4 == this.f36755e && iM40689a5 == this.f36756f && iM40689a6 == this.f36757g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (m40689a(egl11, eGLDisplay2, eGLConfig2, 12337, 0) == this.f36760j) {
                            return eGLConfig2;
                        }
                    }
                }
                i10++;
                egl10 = egl11;
                eGLDisplay = eGLDisplay2;
            }
            return eGLConfig;
        }

        public C7619c(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12344});
            this.f36753c = new int[1];
            this.f36754d = i10;
            this.f36755e = i11;
            this.f36756f = i12;
            this.f36757g = i13;
            this.f36758h = i14;
            this.f36759i = i15;
            this.f36760j = 1;
        }

        /* JADX INFO: renamed from: a */
        private int m40689a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f36753c) ? this.f36753c[0] : i11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$f */
    public static class C7622f {

        /* JADX INFO: renamed from: a */
        private WeakReference<GLTextureView> f36764a;

        /* JADX INFO: renamed from: b */
        EGL10 f36765b;

        /* JADX INFO: renamed from: c */
        EGLDisplay f36766c;

        /* JADX INFO: renamed from: d */
        EGLSurface f36767d;

        /* JADX INFO: renamed from: e */
        EGLConfig f36768e;

        /* JADX INFO: renamed from: f */
        EGLContext f36769f;

        public C7622f(WeakReference<GLTextureView> weakReference) {
            this.f36764a = weakReference;
        }

        /* JADX INFO: renamed from: d */
        private void m40694d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f36767d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f36765b.eglMakeCurrent(this.f36766c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            GLTextureView gLTextureView = this.f36764a.get();
            if (gLTextureView != null) {
                gLTextureView.f36745j.destroySurface(this.f36765b, this.f36766c, this.f36767d);
            }
            this.f36767d = null;
        }

        /* JADX INFO: renamed from: a */
        public GL m40695a() {
            GL gl2 = this.f36769f.getGL();
            GLTextureView gLTextureView = this.f36764a.get();
            if (gLTextureView == null) {
                return gl2;
            }
            if (gLTextureView.f36746k != null) {
                gl2 = gLTextureView.f36746k.wrap(gl2);
            }
            if ((gLTextureView.f36747l & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (gLTextureView.f36747l & 1) == 0 ? 0 : 1, (gLTextureView.f36747l & 2) != 0 ? new C7625i() : null);
            }
            return gl2;
        }

        /* JADX INFO: renamed from: b */
        public boolean m40696b() {
            Log.w("EglHelper", "createSurface()  tid=" + Thread.currentThread().getId());
            if (this.f36765b == null) {
                C3552j.m15396a("egl not initialized");
                return false;
            }
            if (this.f36766c == null) {
                C3552j.m15396a("eglDisplay not initialized");
                return false;
            }
            if (this.f36768e == null) {
                C3552j.m15396a("mEglConfig not initialized");
                return false;
            }
            m40694d();
            GLTextureView gLTextureView = this.f36764a.get();
            if (gLTextureView != null) {
                this.f36767d = gLTextureView.f36745j.createWindowSurface(this.f36765b, this.f36766c, this.f36768e, gLTextureView.getSurfaceTexture());
            } else {
                this.f36767d = null;
            }
            EGLSurface eGLSurface = this.f36767d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f36765b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f36765b.eglMakeCurrent(this.f36766c, eGLSurface, eGLSurface, this.f36769f)) {
                return true;
            }
            m40692a("EGLHelper", "eglMakeCurrent", this.f36765b.eglGetError());
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m40697c() {
            Log.w("EglHelper", "destroySurface()  tid=" + Thread.currentThread().getId());
            m40694d();
        }

        /* JADX INFO: renamed from: e */
        public void m40698e() {
            Log.w("EglHelper", "finish() tid=" + Thread.currentThread().getId());
            if (this.f36769f != null) {
                GLTextureView gLTextureView = this.f36764a.get();
                if (gLTextureView != null) {
                    gLTextureView.f36744i.destroyContext(this.f36765b, this.f36766c, this.f36769f);
                }
                this.f36769f = null;
            }
            EGLDisplay eGLDisplay = this.f36766c;
            if (eGLDisplay != null) {
                this.f36765b.eglTerminate(eGLDisplay);
                this.f36766c = null;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m40699f() {
            Log.w("EglHelper", "start() tid=" + Thread.currentThread().getId());
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f36765b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f36766c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                C3552j.m15396a("eglGetDisplay failed");
                return;
            }
            if (!this.f36765b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                C3552j.m15396a("eglInitialize failed");
                return;
            }
            GLTextureView gLTextureView = this.f36764a.get();
            if (gLTextureView == null) {
                this.f36768e = null;
                this.f36769f = null;
            } else {
                this.f36768e = gLTextureView.f36743h.chooseConfig(this.f36765b, this.f36766c);
                this.f36769f = gLTextureView.f36744i.createContext(this.f36765b, this.f36766c, this.f36768e);
            }
            EGLContext eGLContext = this.f36769f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f36769f = null;
                m40691a("createContext");
            }
            Log.w("EglHelper", "createContext " + this.f36769f + " tid=" + Thread.currentThread().getId());
            this.f36767d = null;
        }

        /* JADX INFO: renamed from: g */
        public int m40700g() {
            if (this.f36765b.eglSwapBuffers(this.f36766c, this.f36767d)) {
                return 12288;
            }
            return this.f36765b.eglGetError();
        }

        /* JADX INFO: renamed from: a */
        public static void m40692a(String str, String str2, int i10) {
        }

        /* JADX INFO: renamed from: a */
        private void m40691a(String str) {
            m40693b(str, this.f36765b.eglGetError());
        }

        /* JADX INFO: renamed from: a */
        public static String m40690a(String str, int i10) {
            return str + " EGL failed code: " + i10;
        }

        /* JADX INFO: renamed from: b */
        public static void m40693b(String str, int i10) {
            throw new RuntimeException(m40690a(str, i10));
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.GLTextureView$g */
    public static class C7623g extends Thread {

        /* JADX INFO: renamed from: a */
        private boolean f36770a;

        /* JADX INFO: renamed from: b */
        private boolean f36771b;

        /* JADX INFO: renamed from: c */
        private boolean f36772c;

        /* JADX INFO: renamed from: d */
        private boolean f36773d;

        /* JADX INFO: renamed from: e */
        private boolean f36774e;

        /* JADX INFO: renamed from: f */
        private boolean f36775f;

        /* JADX INFO: renamed from: g */
        private boolean f36776g;

        /* JADX INFO: renamed from: h */
        private boolean f36777h;

        /* JADX INFO: renamed from: i */
        private boolean f36778i;

        /* JADX INFO: renamed from: j */
        private boolean f36779j;

        /* JADX INFO: renamed from: o */
        private boolean f36784o;

        /* JADX INFO: renamed from: r */
        private C7622f f36787r;

        /* JADX INFO: renamed from: s */
        private WeakReference<GLTextureView> f36788s;

        /* JADX INFO: renamed from: p */
        private ArrayList<Runnable> f36785p = new ArrayList<>();

        /* JADX INFO: renamed from: q */
        private boolean f36786q = true;

        /* JADX INFO: renamed from: k */
        private int f36780k = 0;

        /* JADX INFO: renamed from: l */
        private int f36781l = 0;

        /* JADX INFO: renamed from: n */
        private boolean f36783n = true;

        /* JADX INFO: renamed from: m */
        private int f36782m = 1;

        public C7623g(WeakReference<GLTextureView> weakReference) {
            this.f36788s = weakReference;
        }

        /* JADX WARN: Code duplicated, block: B:160:0x0359  */
        /* JADX WARN: Code duplicated, block: B:163:0x0362 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:166:0x0371 A[Catch: all -> 0x0250, TryCatch #0 {all -> 0x0250, blocks: (B:4:0x001c, B:5:0x001e, B:106:0x0248, B:110:0x0255, B:112:0x0264, B:113:0x0266, B:120:0x0275, B:123:0x0279, B:126:0x028f, B:128:0x02a0, B:135:0x02c2, B:137:0x02ed, B:139:0x02f5, B:141:0x0303, B:143:0x0311, B:147:0x031f, B:148:0x0328, B:155:0x0335, B:157:0x0339, B:161:0x035a, B:164:0x0364, B:166:0x0371, B:167:0x0373, B:173:0x037b, B:178:0x0392, B:6:0x001f, B:8:0x0023, B:19:0x0035, B:21:0x003d, B:104:0x0245, B:22:0x004b, B:24:0x0051, B:26:0x005c, B:28:0x0089, B:31:0x008f, B:33:0x00b3, B:36:0x00bf, B:39:0x00c5, B:42:0x00e7, B:44:0x00eb, B:46:0x00f5, B:48:0x00fb, B:50:0x0105, B:52:0x010a, B:54:0x0124, B:56:0x012e, B:58:0x0135, B:59:0x014d, B:61:0x0151, B:64:0x0157, B:66:0x0173, B:67:0x0176, B:68:0x0181, B:70:0x0185, B:73:0x018b, B:76:0x01af, B:77:0x01d1, B:79:0x01d7, B:83:0x01df, B:85:0x01e9, B:87:0x01ef, B:89:0x01f9, B:90:0x0200, B:91:0x0201, B:93:0x0205, B:95:0x0209, B:96:0x020f, B:98:0x0213, B:100:0x0217, B:102:0x021d, B:103:0x023b, B:176:0x0384, B:150:0x032a, B:151:0x032f, B:115:0x0268, B:116:0x026d, B:168:0x0374, B:169:0x0377), top: B:187:0x001c, inners: #2, #3, #4, #5 }] */
        /* JADX WARN: Code duplicated, block: B:195:0x0374 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: c */
        private void m40702c() throws InterruptedException {
            GL10 gl10;
            boolean z10;
            int fps;
            long jCurrentTimeMillis;
            long j10;
            Object obj;
            boolean z11;
            boolean z12;
            GLTextureView gLTextureView;
            C7623g c7623g = this;
            c7623g.f36787r = new C7622f(c7623g.f36788s);
            c7623g.f36777h = false;
            c7623g.f36778i = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            int i10 = 0;
            int i11 = 0;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            GL10 gl11 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (GLThreadShareLock.LOCK) {
                            while (true) {
                                if (c7623g.f36770a) {
                                    synchronized (GLThreadShareLock.LOCK) {
                                        c7623g.m40705k();
                                        c7623g.m40704j();
                                    }
                                    return;
                                }
                                if (!c7623g.f36785p.isEmpty()) {
                                    runnableRemove = c7623g.f36785p.remove(0);
                                    gl11 = gl11;
                                    break;
                                }
                                boolean z21 = c7623g.f36773d;
                                boolean z22 = c7623g.f36772c;
                                if (z21 != z22) {
                                    c7623g.f36773d = z22;
                                    GLThreadShareLock.LOCK.notifyAll();
                                    z11 = z22;
                                    Log.i("GLThread", "mPaused is now " + c7623g.f36773d + " tid=" + c7623g.getId());
                                } else {
                                    z11 = false;
                                }
                                if (c7623g.f36779j) {
                                    Log.i("GLThread", "releasing EGL context because asked to tid=" + c7623g.getId());
                                    c7623g.m40705k();
                                    c7623g.m40704j();
                                    c7623g.f36779j = false;
                                    z20 = true;
                                }
                                if (z13 != 0) {
                                    c7623g.m40705k();
                                    c7623g.m40704j();
                                    z12 = false;
                                } else {
                                    z12 = z13;
                                }
                                if (z11 && c7623g.f36778i) {
                                    Log.i("GLThread", "releasing EGL surface because paused tid=" + c7623g.getId());
                                    c7623g.m40705k();
                                }
                                if (z11 && c7623g.f36777h && ((gLTextureView = c7623g.f36788s.get()) == null || !gLTextureView.f36749n || GLTextureView.f36736a.m40722b())) {
                                    c7623g.m40704j();
                                    Log.i("GLThread", "releasing EGL context because paused tid=" + c7623g.getId());
                                }
                                if (z11 && GLTextureView.f36736a.m40723c()) {
                                    c7623g.f36787r.m40698e();
                                    Log.i("GLThread", "terminating EGL because paused tid=" + c7623g.getId());
                                }
                                if (!c7623g.f36774e && !c7623g.f36776g) {
                                    Log.i("GLThread", "noticed surfaceView surface lost tid=" + c7623g.getId());
                                    if (c7623g.f36778i) {
                                        c7623g.m40705k();
                                    }
                                    c7623g.f36776g = true;
                                    c7623g.f36775f = false;
                                    GLThreadShareLock.LOCK.notifyAll();
                                }
                                if (c7623g.f36774e && c7623g.f36776g) {
                                    Log.i("GLThread", "noticed surfaceView surface acquired tid=" + c7623g.getId());
                                    c7623g.f36776g = false;
                                    GLThreadShareLock.LOCK.notifyAll();
                                }
                                if (z19) {
                                    Log.i("GLThread", "sending render notification tid=" + c7623g.getId());
                                    c7623g.f36784o = true;
                                    GLThreadShareLock.LOCK.notifyAll();
                                    z18 = false;
                                    z19 = false;
                                }
                                if (c7623g.m40703f()) {
                                    if (!c7623g.f36777h) {
                                        if (z20) {
                                            z20 = false;
                                        } else if (GLTextureView.f36736a.m40724c(c7623g)) {
                                            try {
                                                c7623g.f36787r.m40699f();
                                                c7623g.f36777h = true;
                                                GLThreadShareLock.LOCK.notifyAll();
                                                z14 = true;
                                            } catch (RuntimeException e10) {
                                                GLTextureView.f36736a.m40719a(c7623g);
                                                throw e10;
                                            }
                                        }
                                    }
                                    if (c7623g.f36777h && !c7623g.f36778i) {
                                        c7623g.f36778i = true;
                                        z15 = true;
                                        z16 = true;
                                        z17 = true;
                                    }
                                    if (c7623g.f36778i) {
                                        if (c7623g.f36786q) {
                                            i10 = c7623g.f36780k;
                                            i11 = c7623g.f36781l;
                                            Log.i("GLThread", "noticing that we want render notification tid=" + c7623g.getId());
                                            c7623g.f36786q = false;
                                            z15 = true;
                                            z17 = true;
                                            z18 = true;
                                        }
                                        c7623g.f36783n = false;
                                        GLThreadShareLock.LOCK.notifyAll();
                                        z13 = z12;
                                        break;
                                    }
                                }
                                GLThreadShareLock.LOCK.wait();
                                c7623g = this;
                                z13 = z12;
                                gl11 = gl11;
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z15) {
                            Log.w("GLThread", "egl createSurface");
                            if (c7623g.f36787r.m40696b()) {
                                z15 = false;
                            } else {
                                Object obj2 = GLThreadShareLock.LOCK;
                                synchronized (obj2) {
                                    c7623g.f36775f = true;
                                    obj2.notifyAll();
                                }
                                gl11 = gl11;
                            }
                        }
                        if (z16) {
                            GL10 gl12 = (GL10) c7623g.f36787r.m40695a();
                            GLTextureView.f36736a.m40720a(gl12);
                            gl10 = gl12;
                            z16 = false;
                        } else {
                            gl10 = gl11;
                        }
                        if (z14) {
                            Log.w("GLThread", "onSurfaceCreated");
                            GLTextureView gLTextureView2 = c7623g.f36788s.get();
                            if (gLTextureView2 != null) {
                                z10 = false;
                                gLTextureView2.f36741f.onSurfaceCreated(null, gLTextureView2.getWidth(), gLTextureView2.getHeight(), 0);
                            } else {
                                z10 = false;
                            }
                            z14 = z10;
                        } else {
                            z13 = z13;
                            z10 = false;
                        }
                        if (z17) {
                            Log.w("GLThread", "onSurfaceChanged(" + i10 + ", " + i11 + ")");
                            GLTextureView gLTextureView3 = c7623g.f36788s.get();
                            if (gLTextureView3 != null) {
                                gLTextureView3.f36741f.onSurfaceChanged(i10, i11);
                            }
                            z17 = z10;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        GLTextureView gLTextureView4 = c7623g.f36788s.get();
                        if (gLTextureView4 != null) {
                            gLTextureView4.f36741f.onDrawFrame(gl10);
                            fps = gLTextureView4.getFPS();
                        } else {
                            fps = 60;
                        }
                        int iM40700g = c7623g.f36787r.m40700g();
                        if (iM40700g == 12288) {
                            z13 = z13;
                            if (z18) {
                                z19 = true;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60 && fps > 0) {
                                j10 = ((long) (1000 / fps)) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j10 > 1) {
                                    obj = GLThreadShareLock.LOCK;
                                    synchronized (obj) {
                                        obj.wait(j10);
                                    }
                                }
                            }
                            c7623g = this;
                            gl11 = gl10;
                        } else if (iM40700g != 12302) {
                            C7622f.m40692a("GLThread", "eglSwapBuffers", iM40700g);
                            Object obj3 = GLThreadShareLock.LOCK;
                            synchronized (obj3) {
                                c7623g.f36775f = true;
                                obj3.notifyAll();
                            }
                            z13 = z13;
                            if (z18) {
                                z19 = true;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60) {
                                j10 = ((long) (1000 / fps)) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j10 > 1) {
                                    obj = GLThreadShareLock.LOCK;
                                    synchronized (obj) {
                                        obj.wait(j10);
                                    }
                                }
                            }
                            c7623g = this;
                            gl11 = gl10;
                        } else {
                            Log.i("GLThread", "egl context lost tid=" + c7623g.getId());
                            z13 = true;
                            if (z18) {
                                z19 = true;
                            }
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (fps < 60) {
                                j10 = ((long) (1000 / fps)) - (jCurrentTimeMillis - jCurrentTimeMillis2);
                                if (j10 > 1) {
                                    obj = GLThreadShareLock.LOCK;
                                    synchronized (obj) {
                                        obj.wait(j10);
                                    }
                                }
                            }
                            c7623g = this;
                            gl11 = gl10;
                        }
                    } catch (Throwable th2) {
                        synchronized (GLThreadShareLock.LOCK) {
                            m40705k();
                            m40704j();
                            throw th2;
                        }
                    }
                }
                runnableRemove.run();
                gl11 = gl11;
            }
        }

        /* JADX INFO: renamed from: f */
        private boolean m40703f() {
            if (this.f36773d || !this.f36774e || this.f36775f || this.f36780k <= 0 || this.f36781l <= 0) {
                return false;
            }
            return this.f36783n || this.f36782m == 1;
        }

        /* JADX INFO: renamed from: j */
        private void m40704j() {
            if (this.f36777h) {
                this.f36787r.m40698e();
                this.f36777h = false;
                GLTextureView.f36736a.m40719a(this);
            }
        }

        /* JADX INFO: renamed from: k */
        private void m40705k() {
            if (this.f36778i) {
                this.f36778i = false;
                this.f36787r.m40697c();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m40707a(int i10, int i11) {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f36780k = i10;
                this.f36781l = i11;
                this.f36786q = true;
                this.f36783n = true;
                this.f36784o = false;
                obj.notifyAll();
                while (!this.f36771b && !this.f36773d && !this.f36784o && m40709a()) {
                    Log.i("Main thread", "onWindowResize waiting for render complete from tid=" + getId());
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public int m40710b() {
            int i10;
            synchronized (GLThreadShareLock.LOCK) {
                i10 = this.f36782m;
            }
            return i10;
        }

        /* JADX INFO: renamed from: d */
        public void m40711d() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                Log.i("GLThread", "onPause tid=" + getId());
                this.f36772c = true;
                obj.notifyAll();
                while (!this.f36771b && !this.f36773d) {
                    Log.i("Main thread", "onPause waiting for mPaused.");
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public void m40712e() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                Log.i("GLThread", "onResume tid=" + getId());
                this.f36772c = false;
                this.f36783n = true;
                this.f36784o = false;
                obj.notifyAll();
                while (!this.f36771b && this.f36773d && !this.f36784o) {
                    Log.i("Main thread", "onResume waiting for !mPaused.");
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public void m40713g() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f36770a = true;
                obj.notifyAll();
                while (!this.f36771b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public void m40714h() {
            this.f36779j = true;
            GLThreadShareLock.LOCK.notifyAll();
        }

        /* JADX INFO: renamed from: i */
        public void m40715i() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f36783n = true;
                obj.notifyAll();
            }
        }

        /* JADX INFO: renamed from: l */
        public void m40716l() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f36774e = true;
                obj.notifyAll();
                while (this.f36776g && !this.f36771b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public void m40717m() {
            Object obj = GLThreadShareLock.LOCK;
            synchronized (obj) {
                this.f36774e = false;
                obj.notifyAll();
                while (!this.f36776g && !this.f36771b) {
                    try {
                        GLThreadShareLock.LOCK.wait();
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
                m40702c();
            } catch (InterruptedException unused) {
            } finally {
                GLTextureView.f36736a.m40721b(this);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m40709a() {
            return this.f36777h && this.f36778i && m40703f();
        }

        /* JADX INFO: renamed from: a */
        public void m40706a(int i10) {
            if (i10 >= 0 && i10 <= 1) {
                Object obj = GLThreadShareLock.LOCK;
                synchronized (obj) {
                    this.f36782m = i10;
                    obj.notifyAll();
                }
                return;
            }
            C16412h0.m82600a("renderMode");
        }

        /* JADX INFO: renamed from: a */
        public void m40708a(Runnable runnable) {
            if (runnable != null) {
                Object obj = GLThreadShareLock.LOCK;
                synchronized (obj) {
                    this.f36785p.add(runnable);
                    obj.notifyAll();
                }
                return;
            }
            C16412h0.m82600a("r must not be null");
        }
    }
}
