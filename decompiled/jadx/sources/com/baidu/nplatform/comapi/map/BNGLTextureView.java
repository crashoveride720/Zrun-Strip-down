package com.baidu.nplatform.comapi.map;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.baidu.p057b.p065d.C3573d;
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
public class BNGLTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: n */
    private static final boolean f36086n;

    /* JADX INFO: renamed from: o */
    private static final boolean f36087o;

    /* JADX INFO: renamed from: p */
    private static final boolean f36088p;

    /* JADX INFO: renamed from: q */
    private static final C7513h f36089q;

    /* JADX INFO: renamed from: a */
    private final View.OnLayoutChangeListener f36090a;

    /* JADX INFO: renamed from: b */
    private final WeakReference<BNGLTextureView> f36091b;

    /* JADX INFO: renamed from: c */
    private C7512g f36092c;

    /* JADX INFO: renamed from: d */
    private GLSurfaceView.Renderer f36093d;

    /* JADX INFO: renamed from: e */
    private boolean f36094e;

    /* JADX INFO: renamed from: f */
    private GLSurfaceView.EGLConfigChooser f36095f;

    /* JADX INFO: renamed from: g */
    private GLSurfaceView.EGLContextFactory f36096g;

    /* JADX INFO: renamed from: h */
    private GLSurfaceView.EGLWindowSurfaceFactory f36097h;

    /* JADX INFO: renamed from: i */
    private GLSurfaceView.GLWrapper f36098i;

    /* JADX INFO: renamed from: j */
    private int f36099j;

    /* JADX INFO: renamed from: k */
    private int f36100k;

    /* JADX INFO: renamed from: l */
    private boolean f36101l;

    /* JADX INFO: renamed from: m */
    private boolean f36102m;

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$a */
    public class ViewOnLayoutChangeListenerC7506a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC7506a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            BNGLTextureView bNGLTextureView = BNGLTextureView.this;
            bNGLTextureView.onSurfaceTextureSizeChanged(bNGLTextureView.getSurfaceTexture(), i12 - i10, i13 - i11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$b */
    public abstract class AbstractC7507b implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: a */
        protected int[] f36104a;

        public AbstractC7507b(int[] iArr) {
            this.f36104a = m39828a(iArr);
        }

        /* JADX INFO: renamed from: a */
        private int[] m39828a(int[] iArr) {
            if (BNGLTextureView.this.f36100k != 2) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i10 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            iArr2[i10] = 12352;
            iArr2[length] = 4;
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        /* JADX INFO: renamed from: a */
        public abstract EGLConfig mo39829a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f36104a, null, 0, iArr)) {
                C16412h0.m82600a("eglChooseConfig failed");
                return null;
            }
            int i10 = iArr[0];
            if (i10 <= 0) {
                C16412h0.m82600a("No configs match configSpec");
                return null;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f36104a, eGLConfigArr, i10, iArr)) {
                C16412h0.m82600a("eglChooseConfig#2 failed");
                return null;
            }
            EGLConfig eGLConfigMo39829a = mo39829a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo39829a != null) {
                return eGLConfigMo39829a;
            }
            C16412h0.m82600a("No config chosen");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$i */
    public static class C7514i extends Writer {

        /* JADX INFO: renamed from: a */
        private StringBuilder f36149a = new StringBuilder();

        /* JADX INFO: renamed from: a */
        private void m39868a() {
            if (this.f36149a.length() > 0) {
                StringBuilder sb2 = this.f36149a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m39868a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m39868a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                char c10 = cArr[i10 + i12];
                if (c10 == '\n') {
                    m39868a();
                } else {
                    this.f36149a.append(c10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$j */
    public class C7515j extends C7508c {
        public C7515j(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0);
        }
    }

    static {
        boolean z10 = LogUtil.LOGGABLE;
        f36086n = z10;
        f36087o = z10;
        f36088p = z10;
        f36089q = new C7513h(null);
    }

    public BNGLTextureView(Context context) {
        super(context);
        this.f36090a = new ViewOnLayoutChangeListenerC7506a();
        this.f36091b = new WeakReference<>(this);
        this.f36102m = true;
        m39816k();
    }

    /* JADX INFO: renamed from: j */
    private void m39815j() {
        if (this.f36092c == null) {
            return;
        }
        C18248r0.m88772a("setRenderer has already been called for this instance.");
    }

    /* JADX INFO: renamed from: k */
    private void m39816k() {
        setSurfaceTextureListener(this);
        addOnLayoutChangeListener(this.f36090a);
    }

    /* JADX INFO: renamed from: a */
    public void m39818a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        setEGLConfigChooser(new C7508c(i10, i11, i12, i13, i14, i15, i16, i17));
    }

    /* JADX INFO: renamed from: b */
    public void mo39823b(SurfaceTexture surfaceTexture) {
        C7512g c7512g = this.f36092c;
        if (c7512g != null) {
            c7512g.m39860j();
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo39824c() {
        C7512g c7512g = this.f36092c;
        if (c7512g != null) {
            c7512g.m39855e();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m39825d() {
        C7512g c7512g;
        if (m39827f() || (c7512g = this.f36092c) == null) {
            return;
        }
        c7512g.m39856f();
    }

    /* JADX INFO: renamed from: e */
    public void m39826e() {
        C7512g c7512g = this.f36092c;
        if (c7512g != null) {
            c7512g.m39858h();
        }
    }

    public void finalize() throws Throwable {
        try {
            C7512g c7512g = this.f36092c;
            if (c7512g != null) {
                c7512g.m39856f();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f36099j;
    }

    public String getName() {
        return "";
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f36101l;
    }

    public int getRenderMode() {
        return this.f36092c.m39852b();
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        boolean z10;
        super.onAttachedToWindow();
        boolean z11 = f36086n;
        if (z11) {
            LogUtil.m37974e("BNGLTextureView", "onAttachedToWindow reattach =" + this.f36094e + ",mGLThread name: " + this.f36092c.getName());
        }
        if (this.f36094e && this.f36093d != null) {
            C7512g c7512g = this.f36092c;
            int iM39852b = c7512g != null ? c7512g.m39852b() : 1;
            if (this.f36092c == null || m39827f()) {
                this.f36092c = new C7512g(this.f36091b);
                z10 = true;
            } else {
                z10 = false;
            }
            if (iM39852b != 1) {
                this.f36092c.m39849a(iM39852b);
            }
            if (z11) {
                LogUtil.m37974e("BNGLTextureView", "onAttachedToWindow glThreadNewlyCreated =" + z10);
            }
            if (z10) {
                this.f36092c.start();
            }
        }
        this.f36094e = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        C7512g c7512g;
        if (f36086n) {
            LogUtil.m37974e("BNGLTextureView", "onDetachedFromWindow");
        }
        if (m39827f() && (c7512g = this.f36092c) != null) {
            c7512g.m39856f();
        }
        this.f36094e = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        mo39819a(surfaceTexture);
        mo39820a(surfaceTexture, 0, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        mo39823b(surfaceTexture);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        mo39820a(surfaceTexture, 0, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void setDebugFlags(int i10) {
        this.f36099j = i10;
    }

    public void setEGLConfigChooser(boolean z10) {
        setEGLConfigChooser(new C7515j(z10));
    }

    public void setEGLContextClientVersion(int i10) {
        m39815j();
        this.f36100k = i10;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        m39815j();
        this.f36096g = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        m39815j();
        this.f36097h = eGLWindowSurfaceFactory;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.f36098i = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z10) {
        this.f36101l = z10;
    }

    public void setRenderMode(int i10) {
        this.f36092c.m39849a(i10);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        m39815j();
        if (this.f36095f == null) {
            this.f36095f = new C7515j(true);
        }
        ViewOnLayoutChangeListenerC7506a viewOnLayoutChangeListenerC7506a = null;
        if (this.f36096g == null) {
            this.f36096g = new C7509d(this, viewOnLayoutChangeListenerC7506a);
        }
        if (this.f36097h == null) {
            this.f36097h = new C7510e(viewOnLayoutChangeListenerC7506a);
        }
        this.f36093d = renderer;
        C7512g c7512g = new C7512g(this.f36091b);
        this.f36092c = c7512g;
        c7512g.start();
    }

    public void setRestartGLThreadOnAttach(boolean z10) {
        this.f36102m = z10;
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        super.setSurfaceTexture(surfaceTexture);
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$e */
    public static class C7510e implements GLSurfaceView.EGLWindowSurfaceFactory {
        private C7510e() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                LogUtil.printException(e10.toString(), e10);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        public /* synthetic */ C7510e(ViewOnLayoutChangeListenerC7506a viewOnLayoutChangeListenerC7506a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$h */
    public static class C7513h {

        /* JADX INFO: renamed from: g */
        private static final Class f36141g;

        /* JADX INFO: renamed from: h */
        private static final Method f36142h;

        /* JADX INFO: renamed from: a */
        private boolean f36143a;

        /* JADX INFO: renamed from: b */
        private int f36144b;

        /* JADX INFO: renamed from: c */
        private boolean f36145c;

        /* JADX INFO: renamed from: d */
        private boolean f36146d;

        /* JADX INFO: renamed from: e */
        private boolean f36147e;

        /* JADX INFO: renamed from: f */
        private C7512g f36148f;

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                f36141g = cls;
                Method declaredMethod = cls.getDeclaredMethod("getInt", String.class, Integer.TYPE);
                f36142h = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e10) {
                C3573d.m15456a(e10);
            }
        }

        private C7513h() {
        }

        /* JADX INFO: renamed from: c */
        private void m39861c() {
            if (this.f36143a) {
                return;
            }
            try {
                this.f36144b = ((Integer) f36142h.invoke(null, "ro.opengles.version", 0)).intValue();
            } catch (Exception unused) {
                this.f36144b = 65536;
            }
            if (this.f36144b >= 131072) {
                this.f36146d = true;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNGLTextureView-GLThreadManager", "checkGLESVersion mGLESVersion = " + this.f36144b + " mMultipleGLESContextsAllowed = " + this.f36146d);
            }
            this.f36143a = true;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m39863a(GL10 gl10) {
            try {
                if (!this.f36145c) {
                    m39861c();
                    String strGlGetString = gl10.glGetString(7937);
                    if (this.f36144b < 131072) {
                        this.f36146d = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                        notifyAll();
                    }
                    this.f36147e = !this.f36146d;
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e("BNGLTextureView-GLThreadManager", "checkGLDriver renderer = \"" + strGlGetString + "\" multipleContextsAllowed = " + this.f36146d + " mLimitedGLESContexts = " + this.f36147e);
                    }
                    this.f36145c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m39865b(C7512g c7512g) {
            try {
                if (c7512g.m39853c()) {
                    LogUtil.m37974e("BNGLTextureView-GLThreadManager", "GLThread exiting tid=" + c7512g.getId());
                }
                c7512g.f36123b = true;
                if (this.f36148f == c7512g) {
                    this.f36148f = null;
                }
                notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public /* synthetic */ C7513h(ViewOnLayoutChangeListenerC7506a viewOnLayoutChangeListenerC7506a) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public synchronized boolean m39866b() {
            m39861c();
            return !this.f36146d;
        }

        /* JADX INFO: renamed from: c */
        public boolean m39867c(C7512g c7512g) {
            C7512g c7512g2 = this.f36148f;
            if (c7512g2 != c7512g && c7512g2 != null) {
                m39861c();
                if (this.f36146d) {
                    return true;
                }
                C7512g c7512g3 = this.f36148f;
                if (c7512g3 == null) {
                    return false;
                }
                c7512g3.m39857g();
                return false;
            }
            this.f36148f = c7512g;
            notifyAll();
            return true;
        }

        /* JADX INFO: renamed from: a */
        public synchronized boolean m39864a() {
            return this.f36147e;
        }

        /* JADX INFO: renamed from: a */
        public void m39862a(C7512g c7512g) {
            if (this.f36148f == c7512g) {
                this.f36148f = null;
            }
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m39827f() {
        return this.f36102m;
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$d */
    public class C7509d implements GLSurfaceView.EGLContextFactory {
        private C7509d() {
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {12440, BNGLTextureView.this.f36100k, 12344};
            if (BNGLTextureView.this.f36100k == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            if (BNGLTextureView.this.mo39821a()) {
                LogUtil.m37974e("BNGLTextureView", "DefaultContextFactory tid=" + Thread.currentThread().getId());
            }
            C7511f.m39834b("eglDestroyContex", egl10.eglGetError());
            throw null;
        }

        public /* synthetic */ C7509d(BNGLTextureView bNGLTextureView, ViewOnLayoutChangeListenerC7506a viewOnLayoutChangeListenerC7506a) {
            this();
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo39822b() {
        C7512g c7512g = this.f36092c;
        if (c7512g != null) {
            c7512g.m39854d();
        }
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        m39815j();
        this.f36095f = eGLConfigChooser;
    }

    /* JADX INFO: renamed from: a */
    public void m39817a(int i10, int i11, int i12, int i13, int i14, int i15) {
        setEGLConfigChooser(new C7508c(i10, i11, i12, i13, i14, i15));
    }

    /* JADX INFO: renamed from: a */
    public boolean mo39821a() {
        return false;
    }

    public BNGLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f36090a = new ViewOnLayoutChangeListenerC7506a();
        this.f36091b = new WeakReference<>(this);
        this.f36102m = true;
        m39816k();
    }

    /* JADX INFO: renamed from: a */
    public void mo39819a(SurfaceTexture surfaceTexture) {
        C7512g c7512g = this.f36092c;
        if (c7512g != null) {
            c7512g.m39859i();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo39820a(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        C7512g c7512g = this.f36092c;
        if (c7512g != null) {
            c7512g.m39850a(i11, i12);
        }
    }

    public BNGLTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f36090a = new ViewOnLayoutChangeListenerC7506a();
        this.f36091b = new WeakReference<>(this);
        this.f36102m = true;
        m39816k();
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$f */
    public static class C7511f {

        /* JADX INFO: renamed from: a */
        private WeakReference<BNGLTextureView> f36116a;

        /* JADX INFO: renamed from: b */
        EGL10 f36117b;

        /* JADX INFO: renamed from: c */
        EGLDisplay f36118c;

        /* JADX INFO: renamed from: d */
        EGLSurface f36119d;

        /* JADX INFO: renamed from: e */
        EGLConfig f36120e;

        /* JADX INFO: renamed from: f */
        EGLContext f36121f;

        public C7511f(WeakReference<BNGLTextureView> weakReference) {
            this.f36116a = weakReference;
        }

        /* JADX INFO: renamed from: g */
        private void m39835g() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f36119d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f36117b.eglMakeCurrent(this.f36118c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            BNGLTextureView bNGLTextureView = this.f36116a.get();
            if (bNGLTextureView != null) {
                bNGLTextureView.f36097h.destroySurface(this.f36117b, this.f36118c, this.f36119d);
            }
            this.f36119d = null;
        }

        /* JADX INFO: renamed from: h */
        private boolean m39836h() {
            BNGLTextureView bNGLTextureView;
            WeakReference<BNGLTextureView> weakReference = this.f36116a;
            return (weakReference == null || (bNGLTextureView = weakReference.get()) == null || !bNGLTextureView.mo39821a()) ? false : true;
        }

        /* JADX INFO: renamed from: a */
        public GL m39837a() {
            GL gl2 = this.f36121f.getGL();
            BNGLTextureView bNGLTextureView = this.f36116a.get();
            if (bNGLTextureView == null) {
                return gl2;
            }
            if (bNGLTextureView.f36098i != null) {
                gl2 = bNGLTextureView.f36098i.wrap(gl2);
            }
            if ((bNGLTextureView.f36099j & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (bNGLTextureView.f36099j & 1) == 0 ? 0 : 1, (bNGLTextureView.f36099j & 2) != 0 ? new C7514i() : null);
            }
            return gl2;
        }

        /* JADX INFO: renamed from: b */
        public boolean m39838b() {
            if (m39836h()) {
                LogUtil.m37974e("BNGLTextureView", "EglHelper createSurface()  tid=" + Thread.currentThread().getId());
            }
            if (this.f36117b == null) {
                C3552j.m15396a("egl not initialized");
                return false;
            }
            if (this.f36118c == null) {
                C3552j.m15396a("eglDisplay not initialized");
                return false;
            }
            if (this.f36120e == null) {
                C3552j.m15396a("mEglConfig not initialized");
                return false;
            }
            m39835g();
            BNGLTextureView bNGLTextureView = this.f36116a.get();
            if (bNGLTextureView != null) {
                this.f36119d = bNGLTextureView.f36097h.createWindowSurface(this.f36117b, this.f36118c, this.f36120e, bNGLTextureView.getSurfaceTexture());
            } else {
                this.f36119d = null;
            }
            EGLSurface eGLSurface = this.f36119d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f36117b.eglGetError() == 12299) {
                    LogUtil.m37974e("BNGLTextureView", "EglHelper createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f36117b.eglMakeCurrent(this.f36118c, eGLSurface, eGLSurface, this.f36121f)) {
                return true;
            }
            m39833a("EGLHelper", "eglMakeCurrent", this.f36117b.eglGetError());
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m39839c() {
            if (m39836h()) {
                LogUtil.m37974e("BNGLTextureView", "EglHelper destroySurface()  tid=" + Thread.currentThread().getId());
            }
            m39835g();
        }

        /* JADX INFO: renamed from: d */
        public void m39840d() {
            if (m39836h()) {
                LogUtil.m37974e("BNGLTextureView", "EglHelper finish() tid=" + Thread.currentThread().getId());
            }
            if (this.f36121f != null) {
                BNGLTextureView bNGLTextureView = this.f36116a.get();
                if (bNGLTextureView != null) {
                    bNGLTextureView.f36096g.destroyContext(this.f36117b, this.f36118c, this.f36121f);
                }
                this.f36121f = null;
            }
            EGLDisplay eGLDisplay = this.f36118c;
            if (eGLDisplay != null) {
                this.f36117b.eglTerminate(eGLDisplay);
                this.f36118c = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m39841e() {
            if (m39836h()) {
                LogUtil.m37974e("BNGLTextureView", "EglHelper start() tid=" + Thread.currentThread().getId());
            }
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f36117b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f36118c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                C3552j.m15396a("eglGetDisplay failed");
                return;
            }
            if (!this.f36117b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                C3552j.m15396a("eglInitialize failed");
                return;
            }
            BNGLTextureView bNGLTextureView = this.f36116a.get();
            if (bNGLTextureView == null) {
                this.f36120e = null;
                this.f36121f = null;
            } else {
                this.f36120e = bNGLTextureView.f36095f.chooseConfig(this.f36117b, this.f36118c);
                this.f36121f = bNGLTextureView.f36096g.createContext(this.f36117b, this.f36118c, this.f36120e);
            }
            EGLContext eGLContext = this.f36121f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f36121f = null;
                m39832a("createContext");
                throw null;
            }
            if (m39836h()) {
                LogUtil.m37974e("BNGLTextureView", "EglHelper createContext " + this.f36121f + " tid=" + Thread.currentThread().getId());
            }
            this.f36119d = null;
        }

        /* JADX INFO: renamed from: f */
        public int m39842f() {
            if (this.f36117b.eglSwapBuffers(this.f36118c, this.f36119d)) {
                return 12288;
            }
            return this.f36117b.eglGetError();
        }

        /* JADX INFO: renamed from: a */
        public static void m39833a(String str, String str2, int i10) {
        }

        /* JADX INFO: renamed from: a */
        private void m39832a(String str) {
            m39834b(str, this.f36117b.eglGetError());
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static String m39831a(String str, int i10) {
            return str + " EGL failed code: " + i10;
        }

        /* JADX INFO: renamed from: b */
        public static void m39834b(String str, int i10) {
            throw new RuntimeException(m39831a(str, i10));
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$c */
    public class C7508c extends AbstractC7507b {

        /* JADX INFO: renamed from: c */
        private int[] f36106c;

        /* JADX INFO: renamed from: d */
        protected int f36107d;

        /* JADX INFO: renamed from: e */
        protected int f36108e;

        /* JADX INFO: renamed from: f */
        protected int f36109f;

        /* JADX INFO: renamed from: g */
        protected int f36110g;

        /* JADX INFO: renamed from: h */
        protected int f36111h;

        /* JADX INFO: renamed from: i */
        protected int f36112i;

        /* JADX INFO: renamed from: j */
        protected int f36113j;

        public C7508c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12338, i16, 12337, i17, 12344});
            this.f36106c = new int[1];
            this.f36107d = i10;
            this.f36108e = i11;
            this.f36109f = i12;
            this.f36110g = i13;
            this.f36111h = i14;
            this.f36112i = i15;
            this.f36113j = i17;
        }

        @Override // com.baidu.nplatform.comapi.map.BNGLTextureView.AbstractC7507b
        /* JADX INFO: renamed from: a */
        public EGLConfig mo39829a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i10 = 0;
            while (i10 < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i10];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM39830a = m39830a(egl11, eGLDisplay2, eGLConfig2, 12325, 0);
                int iM39830a2 = m39830a(egl11, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iM39830a >= this.f36111h && iM39830a2 >= this.f36112i) {
                    int iM39830a3 = m39830a(egl11, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iM39830a4 = m39830a(egl11, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iM39830a5 = m39830a(egl11, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iM39830a6 = m39830a(egl11, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iM39830a3 == this.f36107d && iM39830a4 == this.f36108e && iM39830a5 == this.f36109f && iM39830a6 == this.f36110g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (m39830a(egl11, eGLDisplay2, eGLConfig2, 12337, 0) == this.f36113j) {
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

        public C7508c(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12344});
            this.f36106c = new int[1];
            this.f36107d = i10;
            this.f36108e = i11;
            this.f36109f = i12;
            this.f36110g = i13;
            this.f36111h = i14;
            this.f36112i = i15;
        }

        /* JADX INFO: renamed from: a */
        private int m39830a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f36106c) ? this.f36106c[0] : i11;
        }
    }

    /* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.BNGLTextureView$g */
    public static class C7512g extends Thread {

        /* JADX INFO: renamed from: a */
        private volatile boolean f36122a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f36123b;

        /* JADX INFO: renamed from: c */
        private boolean f36124c;

        /* JADX INFO: renamed from: d */
        private volatile boolean f36125d;

        /* JADX INFO: renamed from: e */
        private boolean f36126e;

        /* JADX INFO: renamed from: f */
        private boolean f36127f;

        /* JADX INFO: renamed from: g */
        private volatile boolean f36128g;

        /* JADX INFO: renamed from: h */
        private boolean f36129h;

        /* JADX INFO: renamed from: i */
        private boolean f36130i;

        /* JADX INFO: renamed from: j */
        private boolean f36131j;

        /* JADX INFO: renamed from: o */
        private volatile boolean f36136o;

        /* JADX INFO: renamed from: r */
        private C7511f f36139r;

        /* JADX INFO: renamed from: s */
        private WeakReference<BNGLTextureView> f36140s;

        /* JADX INFO: renamed from: p */
        private ArrayList<Runnable> f36137p = new ArrayList<>();

        /* JADX INFO: renamed from: q */
        private boolean f36138q = true;

        /* JADX INFO: renamed from: k */
        private int f36132k = 0;

        /* JADX INFO: renamed from: l */
        private int f36133l = 0;

        /* JADX INFO: renamed from: n */
        private volatile boolean f36135n = true;

        /* JADX INFO: renamed from: m */
        private int f36134m = 1;

        public C7512g(WeakReference<BNGLTextureView> weakReference) {
            this.f36140s = weakReference;
            if (m39853c()) {
                LogUtil.m37974e("BNGLTextureView", "GLThread: init<>");
            }
        }

        /* JADX INFO: renamed from: k */
        private String m39844k() {
            BNGLTextureView bNGLTextureView = this.f36140s.get();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(bNGLTextureView != null ? bNGLTextureView.getName() : "");
            sb2.append("GL");
            sb2.append(getId());
            return sb2.toString();
        }

        /* JADX WARN: Code duplicated, block: B:216:0x04ad  */
        /* JADX WARN: Code duplicated, block: B:218:0x04b1  */
        /* JADX INFO: renamed from: l */
        private void m39845l() throws InterruptedException {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            BNGLTextureView bNGLTextureView;
            this.f36139r = new C7511f(this.f36140s);
            this.f36129h = false;
            this.f36130i = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            boolean z20 = false;
            boolean z21 = false;
            int i10 = 0;
            int i11 = 0;
            boolean z22 = false;
            GL10 gl10 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (BNGLTextureView.f36089q) {
                            while (true) {
                                if (this.f36122a) {
                                    synchronized (BNGLTextureView.f36089q) {
                                        m39848o();
                                        m39847n();
                                    }
                                    return;
                                }
                                if (!this.f36137p.isEmpty()) {
                                    runnableRemove = this.f36137p.remove(0);
                                    z10 = false;
                                    break;
                                }
                                boolean z23 = this.f36125d;
                                boolean z24 = this.f36124c;
                                if (z23 != z24) {
                                    this.f36125d = z24;
                                    BNGLTextureView.f36089q.notifyAll();
                                    if (BNGLTextureView.f36087o) {
                                        z12 = z24;
                                        LogUtil.m37974e("BNGLTextureView", "GLThread mPaused is now " + this.f36125d + " tid=" + getId());
                                    } else {
                                        z12 = z24;
                                    }
                                } else {
                                    z12 = false;
                                }
                                if (this.f36131j) {
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread releasing EGL context because asked to tid=" + getId());
                                    }
                                    m39848o();
                                    m39847n();
                                    this.f36131j = false;
                                    z22 = true;
                                }
                                if (z15 != 0) {
                                    m39848o();
                                    m39847n();
                                    z13 = false;
                                } else {
                                    z13 = z15;
                                }
                                if (z12 && this.f36130i) {
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread releasing EGL surface because paused tid=" + getId());
                                    }
                                    m39848o();
                                } else {
                                    z13 = z13;
                                }
                                if (z12 && this.f36129h && ((bNGLTextureView = this.f36140s.get()) == null || !bNGLTextureView.f36101l || BNGLTextureView.f36089q.m39864a())) {
                                    m39847n();
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread releasing EGL context because paused tid=" + getId());
                                    }
                                }
                                if (z12 && BNGLTextureView.f36089q.m39866b()) {
                                    this.f36139r.m39840d();
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread terminating EGL because paused tid=" + getId());
                                    }
                                }
                                if (!this.f36126e && !this.f36128g) {
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread noticed surfaceView surface lost tid=" + getId());
                                    }
                                    if (this.f36130i) {
                                        m39848o();
                                    }
                                    this.f36128g = true;
                                    this.f36127f = false;
                                    BNGLTextureView.f36089q.notifyAll();
                                }
                                if (this.f36126e && this.f36128g) {
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread noticed surfaceView surface acquired tid=" + getId());
                                    }
                                    this.f36128g = false;
                                    BNGLTextureView.f36089q.notifyAll();
                                }
                                if (z16 != 0) {
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread sending render notification tid=" + getId());
                                    }
                                    this.f36136o = true;
                                    BNGLTextureView.f36089q.notifyAll();
                                    z14 = false;
                                    z21 = false;
                                } else {
                                    z14 = z16;
                                }
                                if (m39846m()) {
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "GLThread readyToDraw noticing that we want render notification tid=" + getId() + "mHaveEglContext：" + this.f36129h + "askedToReleaseEglContext:" + z22);
                                    }
                                    if (!this.f36129h) {
                                        if (z22) {
                                            z22 = false;
                                        } else if (BNGLTextureView.f36089q.m39867c(this)) {
                                            try {
                                                this.f36139r.m39841e();
                                                if (m39853c()) {
                                                    LogUtil.m37974e("BNGLTextureView", "GLThread readyToDraw tid=" + getId() + ",tryAcquireEglContextLocked");
                                                }
                                                this.f36129h = true;
                                                BNGLTextureView.f36089q.notifyAll();
                                                z17 = true;
                                            } catch (RuntimeException e10) {
                                                BNGLTextureView.f36089q.m39862a(this);
                                                throw e10;
                                            }
                                        } else if (m39853c()) {
                                            LogUtil.m37974e("BNGLTextureView", "GLThread readyToDraw tid=" + getId() + ",tryAcquireEglContextLocked else");
                                        }
                                    }
                                    if (this.f36129h && !this.f36130i) {
                                        this.f36130i = true;
                                        if (m39853c()) {
                                            LogUtil.m37974e("BNGLTextureView", "GLThread noticing that we want render notification tid=" + getId() + "mHaveEglContext：" + this.f36129h + ", mHaveEglSurface:" + this.f36130i);
                                        }
                                        z18 = true;
                                        z19 = true;
                                        z20 = true;
                                    }
                                    if (this.f36130i) {
                                        if (m39853c()) {
                                            LogUtil.m37974e("BNGLTextureView", "GLThread noticing that we want render notification tid=" + getId() + "mHaveEglSurface:" + this.f36130i);
                                        }
                                        if (this.f36138q) {
                                            i10 = this.f36132k;
                                            i11 = this.f36133l;
                                            if (m39853c()) {
                                                LogUtil.m37974e("BNGLTextureView", "GLThread noticing that we want render notification tid=" + getId());
                                            }
                                            this.f36138q = false;
                                            z18 = true;
                                            z20 = true;
                                            z21 = true;
                                        }
                                        z10 = false;
                                        this.f36135n = false;
                                        BNGLTextureView.f36089q.notifyAll();
                                        z16 = z14;
                                        z15 = z13;
                                        break;
                                    }
                                } else {
                                    z14 = z14;
                                    if (m39853c()) {
                                        LogUtil.m37974e("BNGLTextureView", "readyToDraw false tid: " + getId());
                                    }
                                }
                                if (m39853c()) {
                                    LogUtil.m37974e("BNGLTextureView", "GLThread waiting tid=" + getId() + " mHaveEglContext: " + this.f36129h + " mHaveEglSurface: " + this.f36130i + " mPaused: " + this.f36125d + " mHasSurface: " + this.f36126e + " mSurfaceIsBad: " + this.f36127f + " mWaitingForSurface: " + this.f36128g + " mWidth: " + this.f36132k + " mHeight: " + this.f36133l + " mRequestRender: " + this.f36135n + " mRenderMode: " + this.f36134m);
                                }
                                BNGLTextureView.f36089q.wait();
                                z16 = z14;
                                z15 = z13;
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z18) {
                            if (m39853c()) {
                                LogUtil.m37974e("BNGLTextureView", "GLThread egl createSurface");
                            }
                            if (this.f36139r.m39838b()) {
                                z18 = z10;
                            } else {
                                synchronized (BNGLTextureView.f36089q) {
                                    this.f36127f = true;
                                    BNGLTextureView.f36089q.notifyAll();
                                }
                            }
                        }
                        if (z19) {
                            GL10 gl11 = (GL10) this.f36139r.m39837a();
                            BNGLTextureView.f36089q.m39863a(gl11);
                            z19 = z10;
                            gl10 = gl11;
                        }
                        if (z17) {
                            if (BNGLTextureView.f36088p) {
                                LogUtil.m37974e("BNGLTextureView", "GLThread onSurfaceCreated");
                            }
                            BNGLTextureView bNGLTextureView2 = this.f36140s.get();
                            if (bNGLTextureView2 != null) {
                                bNGLTextureView2.f36093d.onSurfaceCreated(gl10, this.f36139r.f36120e);
                            }
                            z17 = z10;
                        }
                        if (z20) {
                            if (BNGLTextureView.f36088p) {
                                LogUtil.m37974e("BNGLTextureView", "GLThread onSurfaceChanged(" + i10 + ", " + i11 + ")");
                            }
                            BNGLTextureView bNGLTextureView3 = this.f36140s.get();
                            if (bNGLTextureView3 != null) {
                                bNGLTextureView3.f36093d.onSurfaceChanged(gl10, i10, i11);
                            }
                            z20 = z10;
                        }
                        if (m39853c()) {
                            LogUtil.m37974e("BNGLTextureView", "GLThread onDrawFrame tid=" + getId());
                        }
                        BNGLTextureView bNGLTextureView4 = this.f36140s.get();
                        if (bNGLTextureView4 != null) {
                            bNGLTextureView4.f36093d.onDrawFrame(gl10);
                        }
                        int iM39842f = this.f36139r.m39842f();
                        if (iM39842f != 12288) {
                            if (iM39842f != 12302) {
                                C7511f.m39833a("BNGLTextureViewGLThread", "eglSwapBuffers", iM39842f);
                                synchronized (BNGLTextureView.f36089q) {
                                    z11 = true;
                                    this.f36127f = true;
                                    BNGLTextureView.f36089q.notifyAll();
                                }
                            } else {
                                z11 = true;
                                if (m39853c()) {
                                    LogUtil.m37974e("BNGLTextureView", "GLThread egl context lost tid=" + getId());
                                }
                                z15 = true;
                            }
                            if (z21) {
                                z16 = z11;
                            } else {
                                z16 = z16;
                            }
                        } else {
                            z11 = true;
                        }
                        z15 = z15;
                        if (z21) {
                            z16 = z11;
                        } else {
                            z16 = z16;
                        }
                    } catch (Throwable th2) {
                        synchronized (BNGLTextureView.f36089q) {
                            m39848o();
                            m39847n();
                            throw th2;
                        }
                    }
                }
                runnableRemove.run();
            }
        }

        /* JADX INFO: renamed from: m */
        private boolean m39846m() {
            if (this.f36125d || !this.f36126e || this.f36127f || this.f36132k <= 0 || this.f36133l <= 0) {
                return false;
            }
            return this.f36135n || this.f36134m == 1;
        }

        /* JADX INFO: renamed from: n */
        private void m39847n() {
            if (this.f36129h) {
                this.f36139r.m39840d();
                this.f36129h = false;
                BNGLTextureView.f36089q.m39862a(this);
            }
        }

        /* JADX INFO: renamed from: o */
        private void m39848o() {
            if (this.f36130i) {
                this.f36130i = false;
                this.f36139r.m39839c();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m39850a(int i10, int i11) {
            synchronized (BNGLTextureView.f36089q) {
                this.f36132k = i10;
                this.f36133l = i11;
                this.f36138q = true;
                this.f36135n = true;
                this.f36136o = false;
                BNGLTextureView.f36089q.notifyAll();
                while (!this.f36123b && !this.f36125d && !this.f36136o && m39851a()) {
                    if (m39853c()) {
                        LogUtil.m37974e("BNGLTextureView", "Main thread onWindowResize waiting for render complete from tid=" + getId());
                    }
                    try {
                        BNGLTextureView.f36089q.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public int m39852b() {
            int i10;
            synchronized (BNGLTextureView.f36089q) {
                i10 = this.f36134m;
            }
            return i10;
        }

        /* JADX INFO: renamed from: c */
        public boolean m39853c() {
            BNGLTextureView bNGLTextureView;
            WeakReference<BNGLTextureView> weakReference = this.f36140s;
            return (weakReference == null || (bNGLTextureView = weakReference.get()) == null || !bNGLTextureView.mo39821a()) ? false : true;
        }

        /* JADX INFO: renamed from: d */
        public void m39854d() {
            synchronized (BNGLTextureView.f36089q) {
                try {
                    if (BNGLTextureView.f36087o) {
                        LogUtil.m37974e("BNGLTextureView", "GLThread onPause tid=" + getId());
                    }
                    this.f36124c = true;
                    BNGLTextureView.f36089q.notifyAll();
                    while (!this.f36123b && !this.f36125d) {
                        if (BNGLTextureView.f36087o) {
                            LogUtil.m37974e("BNGLTextureView", "Main thread onPause waiting for mPaused.");
                        }
                        try {
                            BNGLTextureView.f36089q.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public void m39855e() {
            synchronized (BNGLTextureView.f36089q) {
                try {
                    if (BNGLTextureView.f36087o) {
                        LogUtil.m37974e("BNGLTextureView", "GLThread onResume tid=" + getId());
                    }
                    this.f36124c = false;
                    this.f36135n = true;
                    this.f36136o = false;
                    BNGLTextureView.f36089q.notifyAll();
                    while (!this.f36123b && this.f36125d && !this.f36136o) {
                        if (BNGLTextureView.f36087o) {
                            LogUtil.m37974e("BNGLTextureView", "Main thread onResume waiting for !mPaused.");
                        }
                        try {
                            BNGLTextureView.f36089q.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m39856f() {
            synchronized (BNGLTextureView.f36089q) {
                try {
                    this.f36122a = true;
                    BNGLTextureView.f36089q.notifyAll();
                    if (m39853c()) {
                        LogUtil.m37974e("BNGLTextureView", "requestExitAndWait");
                    }
                    while (!this.f36123b) {
                        try {
                            BNGLTextureView.f36089q.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public void m39857g() {
            this.f36131j = true;
            BNGLTextureView.f36089q.notifyAll();
        }

        /* JADX INFO: renamed from: h */
        public void m39858h() {
            synchronized (BNGLTextureView.f36089q) {
                this.f36135n = true;
                BNGLTextureView.f36089q.notifyAll();
            }
        }

        /* JADX INFO: renamed from: i */
        public void m39859i() {
            synchronized (BNGLTextureView.f36089q) {
                try {
                    if (m39853c()) {
                        LogUtil.m37974e("BNGLTextureView", "GLThread surfaceCreated tid=" + getId());
                    }
                    this.f36126e = true;
                    BNGLTextureView.f36089q.notifyAll();
                    while (this.f36128g && !this.f36123b) {
                        try {
                            BNGLTextureView.f36089q.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public void m39860j() {
            synchronized (BNGLTextureView.f36089q) {
                try {
                    if (m39853c()) {
                        LogUtil.m37974e("BNGLTextureView", "GLThread surfaceDestroyed tid=" + getId());
                    }
                    this.f36126e = false;
                    BNGLTextureView.f36089q.notifyAll();
                    while (!this.f36128g && !this.f36123b) {
                        try {
                            BNGLTextureView.f36089q.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setName(m39844k());
            if (m39853c()) {
                LogUtil.m37974e("BNGLTextureView", "GLThread starting tid=" + getId());
            }
            try {
                m39845l();
            } catch (InterruptedException unused) {
            } finally {
                BNGLTextureView.f36089q.m39865b(this);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m39851a() {
            return this.f36129h && this.f36130i && m39846m();
        }

        /* JADX INFO: renamed from: a */
        public void m39849a(int i10) {
            if (i10 >= 0 && i10 <= 1) {
                synchronized (BNGLTextureView.f36089q) {
                    this.f36134m = i10;
                    BNGLTextureView.f36089q.notifyAll();
                }
                return;
            }
            C16412h0.m82600a("renderMode");
        }
    }
}
