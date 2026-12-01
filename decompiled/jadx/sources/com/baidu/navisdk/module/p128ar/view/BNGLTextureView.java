package com.baidu.navisdk.module.p128ar.view;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLDebugHelper;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import com.baidu.navisdk.module.p128ar.util.C4954a;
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

/* JADX INFO: loaded from: classes2.dex */
public class BNGLTextureView extends TextureView implements TextureView.SurfaceTextureListener {

    /* JADX INFO: renamed from: n */
    private static final C4962h f23738n = new C4962h(null);

    /* JADX INFO: renamed from: a */
    private final View.OnLayoutChangeListener f23739a;

    /* JADX INFO: renamed from: b */
    private final WeakReference<BNGLTextureView> f23740b;

    /* JADX INFO: renamed from: c */
    private C4961g f23741c;

    /* JADX INFO: renamed from: d */
    private GLSurfaceView.Renderer f23742d;

    /* JADX INFO: renamed from: e */
    private boolean f23743e;

    /* JADX INFO: renamed from: f */
    private GLSurfaceView.EGLConfigChooser f23744f;

    /* JADX INFO: renamed from: g */
    private GLSurfaceView.EGLContextFactory f23745g;

    /* JADX INFO: renamed from: h */
    private GLSurfaceView.EGLWindowSurfaceFactory f23746h;

    /* JADX INFO: renamed from: i */
    private GLSurfaceView.GLWrapper f23747i;

    /* JADX INFO: renamed from: j */
    private int f23748j;

    /* JADX INFO: renamed from: k */
    private int f23749k;

    /* JADX INFO: renamed from: l */
    private boolean f23750l;

    /* JADX INFO: renamed from: m */
    private boolean f23751m;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$a */
    public class ViewOnLayoutChangeListenerC4955a implements View.OnLayoutChangeListener {
        public ViewOnLayoutChangeListenerC4955a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            BNGLTextureView bNGLTextureView = BNGLTextureView.this;
            bNGLTextureView.onSurfaceTextureSizeChanged(bNGLTextureView.getSurfaceTexture(), i12 - i10, i13 - i11);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$b */
    public abstract class AbstractC4956b implements GLSurfaceView.EGLConfigChooser {

        /* JADX INFO: renamed from: a */
        protected int[] f23753a;

        public AbstractC4956b(int[] iArr) {
            this.f23753a = m22685a(iArr);
        }

        /* JADX INFO: renamed from: a */
        private int[] m22685a(int[] iArr) {
            if (BNGLTextureView.this.f23749k != 2) {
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
        public abstract EGLConfig mo22686a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // android.opengl.GLSurfaceView.EGLConfigChooser
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f23753a, null, 0, iArr)) {
                C16412h0.m82600a("eglChooseConfig failed");
                return null;
            }
            int i10 = iArr[0];
            if (i10 <= 0) {
                C16412h0.m82600a("No configs match configSpec");
                return null;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f23753a, eGLConfigArr, i10, iArr)) {
                C16412h0.m82600a("eglChooseConfig#2 failed");
                return null;
            }
            EGLConfig eGLConfigMo22686a = mo22686a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo22686a != null) {
                return eGLConfigMo22686a;
            }
            C16412h0.m82600a("No config chosen");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$i */
    public static class C4963i extends Writer {

        /* JADX INFO: renamed from: a */
        private StringBuilder f23797a = new StringBuilder();

        /* JADX INFO: renamed from: a */
        private void m22719a() {
            if (this.f23797a.length() > 0) {
                StringBuilder sb2 = this.f23797a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m22719a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m22719a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                char c10 = cArr[i10 + i12];
                if (c10 == '\n') {
                    m22719a();
                } else {
                    this.f23797a.append(c10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$j */
    public class C4964j extends C4957c {
        public C4964j(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0);
        }
    }

    public BNGLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23739a = new ViewOnLayoutChangeListenerC4955a();
        this.f23740b = new WeakReference<>(this);
        this.f23751m = true;
        m22676d();
    }

    /* JADX INFO: renamed from: c */
    private void m22674c() {
        if (this.f23741c == null) {
            return;
        }
        C18248r0.m88772a("setRenderer has already been called for this instance.");
    }

    /* JADX INFO: renamed from: d */
    private void m22676d() {
        setSurfaceTextureListener(this);
        addOnLayoutChangeListener(this.f23739a);
    }

    /* JADX INFO: renamed from: a */
    public void m22681a(SurfaceTexture surfaceTexture) {
        C4961g c4961g = this.f23741c;
        if (c4961g != null) {
            c4961g.m22710e();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m22684b(SurfaceTexture surfaceTexture) {
        C4961g c4961g = this.f23741c;
        if (c4961g != null) {
            c4961g.m22711f();
        }
    }

    public void finalize() throws Throwable {
        try {
            C4961g c4961g = this.f23741c;
            if (c4961g != null) {
                c4961g.m22708c();
            }
        } finally {
            super.finalize();
        }
    }

    public int getDebugFlags() {
        return this.f23748j;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f23750l;
    }

    public int getRenderMode() {
        return this.f23741c.m22707b();
    }

    @Override // android.view.TextureView, android.view.View
    public void onAttachedToWindow() {
        boolean z10;
        super.onAttachedToWindow();
        if (this.f23743e && this.f23742d != null) {
            C4961g c4961g = this.f23741c;
            int iM22707b = c4961g != null ? c4961g.m22707b() : 1;
            if (this.f23741c == null || m22683a()) {
                this.f23741c = new C4961g(this.f23740b);
                z10 = true;
            } else {
                z10 = false;
            }
            if (iM22707b != 1) {
                this.f23741c.m22704a(iM22707b);
            }
            if (z10) {
                this.f23741c.start();
            }
        }
        this.f23743e = false;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        C4961g c4961g;
        if (m22683a() && (c4961g = this.f23741c) != null) {
            c4961g.m22708c();
        }
        this.f23743e = true;
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        m22681a(surfaceTexture);
        m22682a(surfaceTexture, 0, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        m22684b(surfaceTexture);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        m22682a(surfaceTexture, 0, i10, i11);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public void setDebugFlags(int i10) {
        this.f23748j = i10;
    }

    public void setEGLConfigChooser(boolean z10) {
        setEGLConfigChooser(new C4964j(z10));
    }

    public void setEGLContextClientVersion(int i10) {
        m22674c();
        this.f23749k = i10;
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        m22674c();
        this.f23745g = eGLContextFactory;
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        m22674c();
        this.f23746h = eGLWindowSurfaceFactory;
    }

    public void setGLWrapper(GLSurfaceView.GLWrapper gLWrapper) {
        this.f23747i = gLWrapper;
    }

    public void setPreserveEGLContextOnPause(boolean z10) {
        this.f23750l = z10;
    }

    public void setRenderMode(int i10) {
        this.f23741c.m22704a(i10);
    }

    public void setRenderer(GLSurfaceView.Renderer renderer) {
        m22674c();
        if (this.f23744f == null) {
            this.f23744f = new C4964j(true);
        }
        ViewOnLayoutChangeListenerC4955a viewOnLayoutChangeListenerC4955a = null;
        if (this.f23745g == null) {
            this.f23745g = new C4958d(this, viewOnLayoutChangeListenerC4955a);
        }
        if (this.f23746h == null) {
            this.f23746h = new C4959e(viewOnLayoutChangeListenerC4955a);
        }
        this.f23742d = renderer;
        C4961g c4961g = new C4961g(this.f23740b);
        this.f23741c = c4961g;
        c4961g.start();
    }

    public void setRestartGLThreadOnAttach(boolean z10) {
        this.f23751m = z10;
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(SurfaceTexture surfaceTexture) {
        super.setSurfaceTexture(surfaceTexture);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$e */
    public static class C4959e implements GLSurfaceView.EGLWindowSurfaceFactory {
        private C4959e() {
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                C4954a.m22668a(e10.toString(), e10);
                return null;
            }
        }

        @Override // android.opengl.GLSurfaceView.EGLWindowSurfaceFactory
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }

        public /* synthetic */ C4959e(ViewOnLayoutChangeListenerC4955a viewOnLayoutChangeListenerC4955a) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$h */
    public static class C4962h {

        /* JADX INFO: renamed from: g */
        private static final Class f23789g;

        /* JADX INFO: renamed from: h */
        private static final Method f23790h;

        /* JADX INFO: renamed from: a */
        private boolean f23791a;

        /* JADX INFO: renamed from: b */
        private int f23792b;

        /* JADX INFO: renamed from: c */
        private boolean f23793c;

        /* JADX INFO: renamed from: d */
        private boolean f23794d;

        /* JADX INFO: renamed from: e */
        private boolean f23795e;

        /* JADX INFO: renamed from: f */
        private C4961g f23796f;

        static {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                f23789g = cls;
                Method declaredMethod = cls.getDeclaredMethod("getInt", String.class, Integer.TYPE);
                f23790h = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (Exception e10) {
                C3573d.m15456a(e10);
            }
        }

        private C4962h() {
        }

        /* JADX INFO: renamed from: c */
        private void m22712c() {
            if (this.f23791a) {
                return;
            }
            try {
                this.f23792b = ((Integer) f23790h.invoke(null, "ro.opengles.version", 0)).intValue();
            } catch (Exception unused) {
                this.f23792b = 65536;
            }
            if (this.f23792b >= 131072) {
                this.f23794d = true;
            }
            this.f23791a = true;
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m22714a(GL10 gl10) {
            try {
                if (!this.f23793c) {
                    m22712c();
                    String strGlGetString = gl10.glGetString(7937);
                    if (this.f23792b < 131072) {
                        this.f23794d = !strGlGetString.startsWith("Q3Dimension MSM7500 ");
                        notifyAll();
                    }
                    this.f23795e = !this.f23794d;
                    this.f23793c = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m22716b(C4961g c4961g) {
            try {
                c4961g.f23771b = true;
                if (this.f23796f == c4961g) {
                    this.f23796f = null;
                }
                notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public /* synthetic */ C4962h(ViewOnLayoutChangeListenerC4955a viewOnLayoutChangeListenerC4955a) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public synchronized boolean m22717b() {
            m22712c();
            return !this.f23794d;
        }

        /* JADX INFO: renamed from: a */
        public synchronized boolean m22715a() {
            return this.f23795e;
        }

        /* JADX INFO: renamed from: c */
        public boolean m22718c(C4961g c4961g) {
            C4961g c4961g2 = this.f23796f;
            if (c4961g2 != c4961g && c4961g2 != null) {
                m22712c();
                if (this.f23794d) {
                    return true;
                }
                C4961g c4961g3 = this.f23796f;
                if (c4961g3 == null) {
                    return false;
                }
                c4961g3.m22709d();
                return false;
            }
            this.f23796f = c4961g;
            notifyAll();
            return true;
        }

        /* JADX INFO: renamed from: a */
        public void m22713a(C4961g c4961g) {
            if (this.f23796f == c4961g) {
                this.f23796f = null;
            }
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$d */
    public class C4958d implements GLSurfaceView.EGLContextFactory {
        private C4958d() {
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {12440, BNGLTextureView.this.f23749k, 12344};
            if (BNGLTextureView.this.f23749k == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // android.opengl.GLSurfaceView.EGLContextFactory
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            C4960f.m22691b("eglDestroyContex", egl10.eglGetError());
            throw null;
        }

        public /* synthetic */ C4958d(BNGLTextureView bNGLTextureView, ViewOnLayoutChangeListenerC4955a viewOnLayoutChangeListenerC4955a) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22682a(SurfaceTexture surfaceTexture, int i10, int i11, int i12) {
        C4961g c4961g = this.f23741c;
        if (c4961g != null) {
            c4961g.m22705a(i11, i12);
        }
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        m22674c();
        this.f23744f = eGLConfigChooser;
    }

    /* JADX INFO: renamed from: a */
    public boolean m22683a() {
        return this.f23751m;
    }

    public BNGLTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f23739a = new ViewOnLayoutChangeListenerC4955a();
        this.f23740b = new WeakReference<>(this);
        this.f23751m = true;
        m22676d();
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$g */
    public static class C4961g extends Thread {

        /* JADX INFO: renamed from: a */
        private volatile boolean f23770a;

        /* JADX INFO: renamed from: b */
        private volatile boolean f23771b;

        /* JADX INFO: renamed from: c */
        private boolean f23772c;

        /* JADX INFO: renamed from: d */
        private volatile boolean f23773d;

        /* JADX INFO: renamed from: e */
        private boolean f23774e;

        /* JADX INFO: renamed from: f */
        private boolean f23775f;

        /* JADX INFO: renamed from: g */
        private volatile boolean f23776g;

        /* JADX INFO: renamed from: h */
        private boolean f23777h;

        /* JADX INFO: renamed from: i */
        private boolean f23778i;

        /* JADX INFO: renamed from: j */
        private boolean f23779j;

        /* JADX INFO: renamed from: o */
        private volatile boolean f23784o;

        /* JADX INFO: renamed from: r */
        private C4960f f23787r;

        /* JADX INFO: renamed from: s */
        private WeakReference<BNGLTextureView> f23788s;

        /* JADX INFO: renamed from: p */
        private ArrayList<Runnable> f23785p = new ArrayList<>();

        /* JADX INFO: renamed from: q */
        private boolean f23786q = true;

        /* JADX INFO: renamed from: k */
        private int f23780k = 0;

        /* JADX INFO: renamed from: l */
        private int f23781l = 0;

        /* JADX INFO: renamed from: n */
        private volatile boolean f23783n = true;

        /* JADX INFO: renamed from: m */
        private int f23782m = 1;

        public C4961g(WeakReference<BNGLTextureView> weakReference) {
            this.f23788s = weakReference;
        }

        /* JADX INFO: renamed from: g */
        private void m22700g() throws InterruptedException {
            boolean z10;
            boolean z11;
            BNGLTextureView bNGLTextureView;
            this.f23787r = new C4960f(this.f23788s);
            this.f23777h = false;
            this.f23778i = false;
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
                        synchronized (BNGLTextureView.f23738n) {
                            while (true) {
                                if (this.f23770a) {
                                    synchronized (BNGLTextureView.f23738n) {
                                        m22703j();
                                        m22702i();
                                    }
                                    return;
                                }
                                if (!this.f23785p.isEmpty()) {
                                    runnableRemove = this.f23785p.remove(0);
                                    z10 = false;
                                    break;
                                }
                                boolean z20 = this.f23773d;
                                boolean z21 = this.f23772c;
                                if (z20 != z21) {
                                    this.f23773d = z21;
                                    BNGLTextureView.f23738n.notifyAll();
                                } else {
                                    z21 = false;
                                }
                                if (this.f23779j) {
                                    m22703j();
                                    m22702i();
                                    this.f23779j = false;
                                    z14 = true;
                                }
                                if (z12) {
                                    m22703j();
                                    m22702i();
                                    z12 = false;
                                }
                                if (z21 && this.f23778i) {
                                    m22703j();
                                }
                                if (z21 && this.f23777h && ((bNGLTextureView = this.f23788s.get()) == null || !bNGLTextureView.f23750l || BNGLTextureView.f23738n.m22715a())) {
                                    m22702i();
                                }
                                if (z21 && BNGLTextureView.f23738n.m22717b()) {
                                    this.f23787r.m22696d();
                                }
                                if (!this.f23774e && !this.f23776g) {
                                    if (this.f23778i) {
                                        m22703j();
                                    }
                                    this.f23776g = true;
                                    this.f23775f = false;
                                    BNGLTextureView.f23738n.notifyAll();
                                }
                                if (this.f23774e && this.f23776g) {
                                    this.f23776g = false;
                                    BNGLTextureView.f23738n.notifyAll();
                                }
                                if (z13) {
                                    this.f23784o = true;
                                    BNGLTextureView.f23738n.notifyAll();
                                    z13 = false;
                                    z19 = false;
                                }
                                if (m22701h()) {
                                    if (!this.f23777h) {
                                        if (z14) {
                                            z14 = false;
                                        } else if (BNGLTextureView.f23738n.m22718c(this)) {
                                            try {
                                                this.f23787r.m22697e();
                                                this.f23777h = true;
                                                BNGLTextureView.f23738n.notifyAll();
                                                z15 = true;
                                            } catch (RuntimeException e10) {
                                                BNGLTextureView.f23738n.m22713a(this);
                                                throw e10;
                                            }
                                        }
                                    }
                                    if (this.f23777h && !this.f23778i) {
                                        this.f23778i = true;
                                        z16 = true;
                                        z17 = true;
                                        z18 = true;
                                    }
                                    if (this.f23778i) {
                                        if (this.f23786q) {
                                            i10 = this.f23780k;
                                            i11 = this.f23781l;
                                            z10 = false;
                                            this.f23786q = false;
                                            z16 = true;
                                            z18 = true;
                                            z19 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        this.f23783n = z10;
                                        BNGLTextureView.f23738n.notifyAll();
                                        break;
                                    }
                                }
                                BNGLTextureView.f23738n.wait();
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z16) {
                            if (this.f23787r.m22694b()) {
                                z16 = z10;
                            } else {
                                synchronized (BNGLTextureView.f23738n) {
                                    this.f23775f = true;
                                    BNGLTextureView.f23738n.notifyAll();
                                }
                            }
                        }
                        if (z17) {
                            GL10 gl11 = (GL10) this.f23787r.m22693a();
                            BNGLTextureView.f23738n.m22714a(gl11);
                            gl10 = gl11;
                            z17 = z10;
                        }
                        if (z15) {
                            BNGLTextureView bNGLTextureView2 = this.f23788s.get();
                            if (bNGLTextureView2 != null) {
                                bNGLTextureView2.f23742d.onSurfaceCreated(gl10, this.f23787r.f23768e);
                            }
                            z15 = z10;
                        }
                        if (z18) {
                            BNGLTextureView bNGLTextureView3 = this.f23788s.get();
                            if (bNGLTextureView3 != null) {
                                bNGLTextureView3.f23742d.onSurfaceChanged(gl10, i10, i11);
                            }
                            z18 = z10;
                        }
                        BNGLTextureView bNGLTextureView4 = this.f23788s.get();
                        if (bNGLTextureView4 != null) {
                            bNGLTextureView4.f23742d.onDrawFrame(gl10);
                        }
                        int iM22698f = this.f23787r.m22698f();
                        if (iM22698f == 12288) {
                            z11 = true;
                        } else if (iM22698f != 12302) {
                            C4960f.m22690a("GLThread", "eglSwapBuffers", iM22698f);
                            synchronized (BNGLTextureView.f23738n) {
                                z11 = true;
                                this.f23775f = true;
                                BNGLTextureView.f23738n.notifyAll();
                            }
                        } else {
                            z11 = true;
                            z12 = true;
                        }
                        if (z19) {
                            z13 = z11;
                        }
                    } catch (Throwable th2) {
                        synchronized (BNGLTextureView.f23738n) {
                            m22703j();
                            m22702i();
                            throw th2;
                        }
                    }
                }
                runnableRemove.run();
            }
        }

        /* JADX INFO: renamed from: h */
        private boolean m22701h() {
            if (this.f23773d || !this.f23774e || this.f23775f || this.f23780k <= 0 || this.f23781l <= 0) {
                return false;
            }
            return this.f23783n || this.f23782m == 1;
        }

        /* JADX INFO: renamed from: i */
        private void m22702i() {
            if (this.f23777h) {
                this.f23787r.m22696d();
                this.f23777h = false;
                BNGLTextureView.f23738n.m22713a(this);
            }
        }

        /* JADX INFO: renamed from: j */
        private void m22703j() {
            if (this.f23778i) {
                this.f23778i = false;
                this.f23787r.m22695c();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m22705a(int i10, int i11) {
            synchronized (BNGLTextureView.f23738n) {
                this.f23780k = i10;
                this.f23781l = i11;
                this.f23786q = true;
                this.f23783n = true;
                this.f23784o = false;
                BNGLTextureView.f23738n.notifyAll();
                while (!this.f23771b && !this.f23773d && !this.f23784o && m22706a()) {
                    try {
                        BNGLTextureView.f23738n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public int m22707b() {
            int i10;
            synchronized (BNGLTextureView.f23738n) {
                i10 = this.f23782m;
            }
            return i10;
        }

        /* JADX INFO: renamed from: c */
        public void m22708c() {
            synchronized (BNGLTextureView.f23738n) {
                this.f23770a = true;
                BNGLTextureView.f23738n.notifyAll();
                while (!this.f23771b) {
                    try {
                        BNGLTextureView.f23738n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m22709d() {
            this.f23779j = true;
            BNGLTextureView.f23738n.notifyAll();
        }

        /* JADX INFO: renamed from: e */
        public void m22710e() {
            synchronized (BNGLTextureView.f23738n) {
                this.f23774e = true;
                BNGLTextureView.f23738n.notifyAll();
                while (this.f23776g && !this.f23771b) {
                    try {
                        BNGLTextureView.f23738n.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m22711f() {
            synchronized (BNGLTextureView.f23738n) {
                this.f23774e = false;
                BNGLTextureView.f23738n.notifyAll();
                while (!this.f23776g && !this.f23771b) {
                    try {
                        BNGLTextureView.f23738n.wait();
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
                m22700g();
            } catch (InterruptedException unused) {
            } finally {
                BNGLTextureView.f23738n.m22716b(this);
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m22706a() {
            return this.f23777h && this.f23778i && m22701h();
        }

        /* JADX INFO: renamed from: a */
        public void m22704a(int i10) {
            if (i10 >= 0 && i10 <= 1) {
                synchronized (BNGLTextureView.f23738n) {
                    this.f23782m = i10;
                    BNGLTextureView.f23738n.notifyAll();
                }
                return;
            }
            C16412h0.m82600a("renderMode");
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$f */
    public static class C4960f {

        /* JADX INFO: renamed from: a */
        private WeakReference<BNGLTextureView> f23764a;

        /* JADX INFO: renamed from: b */
        EGL10 f23765b;

        /* JADX INFO: renamed from: c */
        EGLDisplay f23766c;

        /* JADX INFO: renamed from: d */
        EGLSurface f23767d;

        /* JADX INFO: renamed from: e */
        EGLConfig f23768e;

        /* JADX INFO: renamed from: f */
        EGLContext f23769f;

        public C4960f(WeakReference<BNGLTextureView> weakReference) {
            this.f23764a = weakReference;
        }

        /* JADX INFO: renamed from: g */
        private void m22692g() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f23767d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f23765b.eglMakeCurrent(this.f23766c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            BNGLTextureView bNGLTextureView = this.f23764a.get();
            if (bNGLTextureView != null) {
                bNGLTextureView.f23746h.destroySurface(this.f23765b, this.f23766c, this.f23767d);
            }
            this.f23767d = null;
        }

        /* JADX INFO: renamed from: a */
        public GL m22693a() {
            GL gl2 = this.f23769f.getGL();
            BNGLTextureView bNGLTextureView = this.f23764a.get();
            if (bNGLTextureView == null) {
                return gl2;
            }
            if (bNGLTextureView.f23747i != null) {
                gl2 = bNGLTextureView.f23747i.wrap(gl2);
            }
            if ((bNGLTextureView.f23748j & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (bNGLTextureView.f23748j & 1) == 0 ? 0 : 1, (bNGLTextureView.f23748j & 2) != 0 ? new C4963i() : null);
            }
            return gl2;
        }

        /* JADX INFO: renamed from: b */
        public boolean m22694b() {
            if (this.f23765b == null) {
                C3552j.m15396a("egl not initialized");
                return false;
            }
            if (this.f23766c == null) {
                C3552j.m15396a("eglDisplay not initialized");
                return false;
            }
            if (this.f23768e == null) {
                C3552j.m15396a("mEglConfig not initialized");
                return false;
            }
            m22692g();
            BNGLTextureView bNGLTextureView = this.f23764a.get();
            if (bNGLTextureView != null) {
                this.f23767d = bNGLTextureView.f23746h.createWindowSurface(this.f23765b, this.f23766c, this.f23768e, bNGLTextureView.getSurfaceTexture());
            } else {
                this.f23767d = null;
            }
            EGLSurface eGLSurface = this.f23767d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f23765b.eglGetError() == 12299) {
                    C4954a.m22669a("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f23765b.eglMakeCurrent(this.f23766c, eGLSurface, eGLSurface, this.f23769f)) {
                return true;
            }
            m22690a("EGLHelper", "eglMakeCurrent", this.f23765b.eglGetError());
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m22695c() {
            m22692g();
        }

        /* JADX INFO: renamed from: d */
        public void m22696d() {
            if (this.f23769f != null) {
                BNGLTextureView bNGLTextureView = this.f23764a.get();
                if (bNGLTextureView != null) {
                    bNGLTextureView.f23745g.destroyContext(this.f23765b, this.f23766c, this.f23769f);
                }
                this.f23769f = null;
            }
            EGLDisplay eGLDisplay = this.f23766c;
            if (eGLDisplay != null) {
                this.f23765b.eglTerminate(eGLDisplay);
                this.f23766c = null;
            }
        }

        /* JADX INFO: renamed from: e */
        public void m22697e() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f23765b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f23766c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                C3552j.m15396a("eglGetDisplay failed");
                return;
            }
            if (!this.f23765b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                C3552j.m15396a("eglInitialize failed");
                return;
            }
            BNGLTextureView bNGLTextureView = this.f23764a.get();
            if (bNGLTextureView == null) {
                this.f23768e = null;
                this.f23769f = null;
            } else {
                this.f23768e = bNGLTextureView.f23744f.chooseConfig(this.f23765b, this.f23766c);
                this.f23769f = bNGLTextureView.f23745g.createContext(this.f23765b, this.f23766c, this.f23768e);
            }
            EGLContext eGLContext = this.f23769f;
            if (eGLContext != null && eGLContext != EGL10.EGL_NO_CONTEXT) {
                this.f23767d = null;
            } else {
                this.f23769f = null;
                m22689a("createContext");
                throw null;
            }
        }

        /* JADX INFO: renamed from: f */
        public int m22698f() {
            if (this.f23765b.eglSwapBuffers(this.f23766c, this.f23767d)) {
                return 12288;
            }
            return this.f23765b.eglGetError();
        }

        /* JADX INFO: renamed from: a */
        public static void m22690a(String str, String str2, int i10) {
        }

        /* JADX INFO: renamed from: a */
        private void m22689a(String str) {
            m22691b(str, this.f23765b.eglGetError());
            throw null;
        }

        /* JADX INFO: renamed from: a */
        public static String m22688a(String str, int i10) {
            return str + " EGL failed code: " + i10;
        }

        /* JADX INFO: renamed from: b */
        public static void m22691b(String str, int i10) {
            throw new RuntimeException(m22688a(str, i10));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.ar.view.BNGLTextureView$c */
    public class C4957c extends AbstractC4956b {

        /* JADX INFO: renamed from: c */
        private int[] f23755c;

        /* JADX INFO: renamed from: d */
        protected int f23756d;

        /* JADX INFO: renamed from: e */
        protected int f23757e;

        /* JADX INFO: renamed from: f */
        protected int f23758f;

        /* JADX INFO: renamed from: g */
        protected int f23759g;

        /* JADX INFO: renamed from: h */
        protected int f23760h;

        /* JADX INFO: renamed from: i */
        protected int f23761i;

        public C4957c(int i10, int i11, int i12, int i13, int i14, int i15) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12344});
            this.f23755c = new int[1];
            this.f23756d = i10;
            this.f23757e = i11;
            this.f23758f = i12;
            this.f23759g = i13;
            this.f23760h = i14;
            this.f23761i = i15;
        }

        @Override // com.baidu.navisdk.module.p128ar.view.BNGLTextureView.AbstractC4956b
        /* JADX INFO: renamed from: a */
        public EGLConfig mo22686a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            int i10 = 0;
            while (i10 < length) {
                EGLConfig eGLConfig = eGLConfigArr[i10];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM22687a = m22687a(egl11, eGLDisplay2, eGLConfig, 12325, 0);
                int iM22687a2 = m22687a(egl11, eGLDisplay2, eGLConfig, 12326, 0);
                if (iM22687a >= this.f23760h && iM22687a2 >= this.f23761i) {
                    int iM22687a3 = m22687a(egl11, eGLDisplay2, eGLConfig, 12324, 0);
                    int iM22687a4 = m22687a(egl11, eGLDisplay2, eGLConfig, 12323, 0);
                    int iM22687a5 = m22687a(egl11, eGLDisplay2, eGLConfig, 12322, 0);
                    int iM22687a6 = m22687a(egl11, eGLDisplay2, eGLConfig, 12321, 0);
                    if (iM22687a3 == this.f23756d && iM22687a4 == this.f23757e && iM22687a5 == this.f23758f && iM22687a6 == this.f23759g) {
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
        private int m22687a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f23755c) ? this.f23755c[0] : i11;
        }
    }
}
