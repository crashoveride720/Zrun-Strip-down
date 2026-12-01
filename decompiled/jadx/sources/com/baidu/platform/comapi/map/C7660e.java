package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;
import android.opengl.GLDebugHelper;
import android.opengl.GLException;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_bt_ota.constant.ErrorCode;
import java.io.Writer;
import java.lang.ref.WeakReference;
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

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.e */
/* JADX INFO: loaded from: classes3.dex */
class C7660e implements InterfaceSurfaceHolderCallback2C7673r {

    /* JADX INFO: renamed from: a */
    private static final k f37076a = new k();

    /* JADX INFO: renamed from: b */
    private WeakReference<SurfaceView> f37077b;

    /* JADX INFO: renamed from: c */
    private int f37078c = 60;

    /* JADX INFO: renamed from: d */
    private final WeakReference<C7660e> f37079d = new WeakReference<>(this);

    /* JADX INFO: renamed from: e */
    private j f37080e;

    /* JADX INFO: renamed from: f */
    private SurfaceRenderer f37081f;

    /* JADX INFO: renamed from: g */
    private boolean f37082g;

    /* JADX INFO: renamed from: h */
    private f f37083h;

    /* JADX INFO: renamed from: i */
    private g f37084i;

    /* JADX INFO: renamed from: j */
    private h f37085j;

    /* JADX INFO: renamed from: k */
    private l f37086k;

    /* JADX INFO: renamed from: l */
    private int f37087l;

    /* JADX INFO: renamed from: m */
    private int f37088m;

    /* JADX INFO: renamed from: n */
    private boolean f37089n;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$b */
    public abstract class b implements f {

        /* JADX INFO: renamed from: a */
        protected int[] f37090a;

        public b(int[] iArr) {
            this.f37090a = m40856a(iArr);
        }

        /* JADX INFO: renamed from: a */
        private int[] m40856a(int[] iArr) {
            if (C7660e.this.f37088m != 2 && C7660e.this.f37088m != 3) {
                return iArr;
            }
            int length = iArr.length;
            int[] iArr2 = new int[length + 2];
            int i10 = length - 1;
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            iArr2[i10] = 12352;
            if (C7660e.this.f37088m == 2) {
                iArr2[length] = 4;
            } else {
                iArr2[length] = 64;
            }
            iArr2[length + 1] = 12344;
            return iArr2;
        }

        /* JADX INFO: renamed from: a */
        public abstract EGLConfig mo40857a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr);

        @Override // com.baidu.platform.comapi.map.C7660e.f
        public EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay) {
            int[] iArr = new int[1];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f37090a, null, 0, iArr)) {
                C16412h0.m82600a("eglChooseConfig failed");
                return null;
            }
            int i10 = iArr[0];
            if (i10 <= 0) {
                C16412h0.m82600a("No configs match configSpec");
                return null;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[i10];
            if (!egl10.eglChooseConfig(eGLDisplay, this.f37090a, eGLConfigArr, i10, iArr)) {
                C16412h0.m82600a("eglChooseConfig#2 failed");
                return null;
            }
            EGLConfig eGLConfigMo40857a = mo40857a(egl10, eGLDisplay, eGLConfigArr);
            if (eGLConfigMo40857a != null) {
                return eGLConfigMo40857a;
            }
            C16412h0.m82600a("No config chosen");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$d */
    public class d implements g {

        /* JADX INFO: renamed from: a */
        private int f37102a;

        private d() {
            this.f37102a = 12440;
        }

        @Override // com.baidu.platform.comapi.map.C7660e.g
        public EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig) {
            int[] iArr = {this.f37102a, C7660e.this.f37088m, 12344};
            if (C7660e.this.f37088m == 0) {
                iArr = null;
            }
            return egl10.eglCreateContext(eGLDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, iArr);
        }

        @Override // com.baidu.platform.comapi.map.C7660e.g
        public void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext) {
            if (eGLContext == null || eGLDisplay == null) {
                return;
            }
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
            if (egl10.eglDestroyContext(eGLDisplay, eGLContext)) {
                return;
            }
            Log.e("DefaultContextFactory", "display:" + eGLDisplay + " context: " + eGLContext);
            i.m40864b("eglDestroyContex", egl10.eglGetError());
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$e */
    public static class e implements h {
        private e() {
        }

        @Override // com.baidu.platform.comapi.map.C7660e.h
        public EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
            try {
                return egl10.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, null);
            } catch (IllegalArgumentException e10) {
                Log.e("GLRenderControl", "eglCreateWindowSurface", e10);
                return null;
            }
        }

        @Override // com.baidu.platform.comapi.map.C7660e.h
        public void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
            egl10.eglDestroySurface(eGLDisplay, eGLSurface);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$f */
    public interface f {
        EGLConfig chooseConfig(EGL10 egl10, EGLDisplay eGLDisplay);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$g */
    public interface g {
        EGLContext createContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig);

        void destroyContext(EGL10 egl10, EGLDisplay eGLDisplay, EGLContext eGLContext);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$h */
    public interface h {
        EGLSurface createWindowSurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj);

        void destroySurface(EGL10 egl10, EGLDisplay eGLDisplay, EGLSurface eGLSurface);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$k */
    public static class k {
        private k() {
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m40890a(j jVar) {
            notifyAll();
        }

        /* JADX INFO: renamed from: b */
        public synchronized void m40891b(j jVar) {
            jVar.f37111b = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$l */
    public interface l {
        /* JADX INFO: renamed from: a */
        GL m40892a(GL gl2);
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$m */
    public static class m extends Writer {

        /* JADX INFO: renamed from: a */
        private StringBuilder f37135a = new StringBuilder();

        /* JADX INFO: renamed from: a */
        private void m40893a() {
            if (this.f37135a.length() > 0) {
                Log.v("GLSurfaceView26", this.f37135a.toString());
                StringBuilder sb2 = this.f37135a;
                sb2.delete(0, sb2.length());
            }
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            m40893a();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            m40893a();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i10, int i11) {
            for (int i12 = 0; i12 < i11; i12++) {
                char c10 = cArr[i10 + i12];
                if (c10 == '\n') {
                    m40893a();
                } else {
                    this.f37135a.append(c10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$n */
    public class n extends c {
        public n(boolean z10) {
            super(8, 8, 8, 0, z10 ? 16 : 0, 0, 0, 0);
        }
    }

    public C7660e(SurfaceView surfaceView) {
        this.f37077b = new WeakReference<>(surfaceView);
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m40835a(int i10, int i11, int i12, int i13, GL10 gl10, Bitmap.Config config) {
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
            return m40846a(config == null ? Bitmap.createBitmap(iArr2, i12, i13, Bitmap.Config.ARGB_8888) : Bitmap.createBitmap(iArr2, i12, i13, config));
        } catch (GLException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m40839b() {
        if (this.f37080e == null) {
            return;
        }
        C18248r0.m88772a("setRenderer has already been called for this instance.");
    }

    /* JADX INFO: renamed from: c */
    public int m40853c() {
        SurfaceView surfaceView = this.f37077b.get();
        if (surfaceView != null) {
            return surfaceView.getHeight();
        }
        return 0;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public Bitmap captureImageFromSurface(int i10, int i11, int i12, int i13, Object obj, Bitmap.Config config) {
        return m40835a(i10, i11, i12, i13, (GL10) obj, config);
    }

    /* JADX INFO: renamed from: d */
    public SurfaceHolder m40854d() {
        SurfaceView surfaceView = this.f37077b.get();
        if (surfaceView != null) {
            return surfaceView.getHolder();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public int m40855e() {
        SurfaceView surfaceView = this.f37077b.get();
        if (surfaceView != null) {
            return surfaceView.getWidth();
        }
        return 0;
    }

    public void finalize() throws Throwable {
        try {
            j jVar = this.f37080e;
            if (jVar != null) {
                jVar.m40886g();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public int getDebugFlags() {
        return this.f37087l;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public int getFPS() {
        return this.f37078c;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public int getRenderMode() {
        return this.f37080e.m40882b();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public C7674s.a getViewType() {
        return C7674s.a.OPENGL_ES;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void onAttachedToWindow() {
        if (this.f37082g && this.f37081f != null) {
            j jVar = this.f37080e;
            int iM40882b = jVar != null ? jVar.m40882b() : 1;
            j jVar2 = new j(this.f37079d);
            this.f37080e = jVar2;
            if (iM40882b != 1) {
                jVar2.m40878a(iM40882b);
            }
            this.f37080e.start();
        }
        this.f37082g = false;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void onDetachedFromWindow() {
        j jVar = this.f37080e;
        if (jVar != null) {
            jVar.m40886g();
        }
        this.f37082g = true;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void onPause() {
        this.f37080e.m40884d();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void onResume() {
        this.f37080e.m40885e();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void queueEvent(Runnable runnable) {
        this.f37080e.m40880a(runnable);
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void requestRender() {
        this.f37080e.m40887h();
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void setDebugFlags(int i10) {
        this.f37087l = i10;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void setFPS(int i10) {
        if (i10 <= 0) {
            return;
        }
        if (i10 > 60) {
            i10 = 60;
        }
        this.f37078c = i10;
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void setRenderMode(int i10) {
        this.f37080e.m40878a(i10);
    }

    @Override // com.baidu.platform.comapi.map.InterfaceSurfaceHolderCallback2C7673r
    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        m40839b();
        if (this.f37083h == null) {
            this.f37083h = new n(true);
        }
        if (this.f37084i == null) {
            this.f37084i = new d();
        }
        if (this.f37085j == null) {
            this.f37085j = new e();
        }
        this.f37081f = surfaceRenderer;
        j jVar = new j(this.f37079d);
        this.f37080e = jVar;
        jVar.start();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.f37080e.m40879a(i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f37080e.m40888k();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f37080e.m40889l();
    }

    @Override // android.view.SurfaceHolder.Callback2
    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @Override // android.view.SurfaceHolder.Callback2
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        j jVar = this.f37080e;
        if (jVar != null) {
            jVar.m40883b(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m40852b(boolean z10) {
        this.f37089n = z10;
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$j */
    public static class j extends Thread {

        /* JADX INFO: renamed from: a */
        private boolean f37110a;

        /* JADX INFO: renamed from: b */
        private boolean f37111b;

        /* JADX INFO: renamed from: c */
        private boolean f37112c;

        /* JADX INFO: renamed from: d */
        private boolean f37113d;

        /* JADX INFO: renamed from: e */
        private boolean f37114e;

        /* JADX INFO: renamed from: f */
        private boolean f37115f;

        /* JADX INFO: renamed from: g */
        private boolean f37116g;

        /* JADX INFO: renamed from: h */
        private boolean f37117h;

        /* JADX INFO: renamed from: i */
        private boolean f37118i;

        /* JADX INFO: renamed from: j */
        private boolean f37119j;

        /* JADX INFO: renamed from: k */
        private boolean f37120k;

        /* JADX INFO: renamed from: q */
        private boolean f37126q;

        /* JADX INFO: renamed from: u */
        private i f37130u;

        /* JADX INFO: renamed from: v */
        private long f37131v;

        /* JADX INFO: renamed from: w */
        private long f37132w;

        /* JADX INFO: renamed from: y */
        private WeakReference<C7660e> f37134y;

        /* JADX INFO: renamed from: r */
        private ArrayList<Runnable> f37127r = new ArrayList<>();

        /* JADX INFO: renamed from: s */
        private boolean f37128s = true;

        /* JADX INFO: renamed from: t */
        private Runnable f37129t = null;

        /* JADX INFO: renamed from: x */
        private int f37133x = 60;

        /* JADX INFO: renamed from: l */
        private int f37121l = 0;

        /* JADX INFO: renamed from: m */
        private int f37122m = 0;

        /* JADX INFO: renamed from: o */
        private boolean f37124o = true;

        /* JADX INFO: renamed from: n */
        private int f37123n = 1;

        /* JADX INFO: renamed from: p */
        private boolean f37125p = false;

        public j(WeakReference<C7660e> weakReference) {
            this.f37134y = weakReference;
            setPriority(10);
        }

        /* JADX WARN: Code duplicated, block: B:114:0x017f A[Catch: all -> 0x0144, TryCatch #3 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cb, B:130:0x01dc, B:132:0x01e5, B:133:0x01ec, B:135:0x01ee, B:146:0x0214, B:150:0x0222, B:151:0x022d, B:166:0x024d, B:168:0x025f, B:169:0x0263, B:175:0x026f, B:176:0x0270, B:158:0x023c, B:144:0x0211, B:121:0x01b3, B:122:0x01ba, B:183:0x0298, B:118:0x0195, B:98:0x0157, B:99:0x0160, B:129:0x01d5, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:181:0x028d, B:180:0x0282, B:153:0x022f, B:154:0x0238, B:137:0x01fc, B:139:0x0205, B:142:0x020c, B:107:0x016c, B:108:0x0177, B:170:0x0264, B:171:0x026b), top: B:198:0x001f, inners: #0, #1, #2, #7, #8, #9, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:116:0x018b A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #3 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cb, B:130:0x01dc, B:132:0x01e5, B:133:0x01ec, B:135:0x01ee, B:146:0x0214, B:150:0x0222, B:151:0x022d, B:166:0x024d, B:168:0x025f, B:169:0x0263, B:175:0x026f, B:176:0x0270, B:158:0x023c, B:144:0x0211, B:121:0x01b3, B:122:0x01ba, B:183:0x0298, B:118:0x0195, B:98:0x0157, B:99:0x0160, B:129:0x01d5, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:181:0x028d, B:180:0x0282, B:153:0x022f, B:154:0x0238, B:137:0x01fc, B:139:0x0205, B:142:0x020c, B:107:0x016c, B:108:0x0177, B:170:0x0264, B:171:0x026b), top: B:198:0x001f, inners: #0, #1, #2, #7, #8, #9, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:123:0x01bb  */
        /* JADX WARN: Code duplicated, block: B:125:0x01c3  */
        /* JADX WARN: Code duplicated, block: B:127:0x01cb A[Catch: all -> 0x0144, TRY_LEAVE, TryCatch #3 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cb, B:130:0x01dc, B:132:0x01e5, B:133:0x01ec, B:135:0x01ee, B:146:0x0214, B:150:0x0222, B:151:0x022d, B:166:0x024d, B:168:0x025f, B:169:0x0263, B:175:0x026f, B:176:0x0270, B:158:0x023c, B:144:0x0211, B:121:0x01b3, B:122:0x01ba, B:183:0x0298, B:118:0x0195, B:98:0x0157, B:99:0x0160, B:129:0x01d5, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:181:0x028d, B:180:0x0282, B:153:0x022f, B:154:0x0238, B:137:0x01fc, B:139:0x0205, B:142:0x020c, B:107:0x016c, B:108:0x0177, B:170:0x0264, B:171:0x026b), top: B:198:0x001f, inners: #0, #1, #2, #7, #8, #9, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:139:0x0205 A[Catch: all -> 0x020a, TryCatch #9 {all -> 0x020a, blocks: (B:137:0x01fc, B:139:0x0205, B:142:0x020c), top: B:208:0x01fc, outer: #3 }] */
        /* JADX WARN: Code duplicated, block: B:145:0x0212  */
        /* JADX WARN: Code duplicated, block: B:148:0x021e  */
        /* JADX WARN: Code duplicated, block: B:150:0x0222 A[Catch: all -> 0x0144, TryCatch #3 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cb, B:130:0x01dc, B:132:0x01e5, B:133:0x01ec, B:135:0x01ee, B:146:0x0214, B:150:0x0222, B:151:0x022d, B:166:0x024d, B:168:0x025f, B:169:0x0263, B:175:0x026f, B:176:0x0270, B:158:0x023c, B:144:0x0211, B:121:0x01b3, B:122:0x01ba, B:183:0x0298, B:118:0x0195, B:98:0x0157, B:99:0x0160, B:129:0x01d5, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:181:0x028d, B:180:0x0282, B:153:0x022f, B:154:0x0238, B:137:0x01fc, B:139:0x0205, B:142:0x020c, B:107:0x016c, B:108:0x0177, B:170:0x0264, B:171:0x026b), top: B:198:0x001f, inners: #0, #1, #2, #7, #8, #9, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:152:0x022e  */
        /* JADX WARN: Code duplicated, block: B:159:0x023d  */
        /* JADX WARN: Code duplicated, block: B:160:0x0241  */
        /* JADX WARN: Code duplicated, block: B:162:0x0244  */
        /* JADX WARN: Code duplicated, block: B:168:0x025f A[Catch: all -> 0x0144, TryCatch #3 {all -> 0x0144, blocks: (B:4:0x001f, B:5:0x0023, B:89:0x013e, B:93:0x0149, B:95:0x0151, B:96:0x0155, B:103:0x0165, B:104:0x0166, B:105:0x016a, B:112:0x017c, B:114:0x017f, B:116:0x018b, B:119:0x01aa, B:127:0x01cb, B:130:0x01dc, B:132:0x01e5, B:133:0x01ec, B:135:0x01ee, B:146:0x0214, B:150:0x0222, B:151:0x022d, B:166:0x024d, B:168:0x025f, B:169:0x0263, B:175:0x026f, B:176:0x0270, B:158:0x023c, B:144:0x0211, B:121:0x01b3, B:122:0x01ba, B:183:0x0298, B:118:0x0195, B:98:0x0157, B:99:0x0160, B:129:0x01d5, B:6:0x0024, B:8:0x0028, B:19:0x003c, B:21:0x0044, B:87:0x013b, B:22:0x0050, B:24:0x0056, B:26:0x0061, B:28:0x0065, B:30:0x0071, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0087, B:43:0x0099, B:41:0x0093, B:44:0x009c, B:46:0x00a0, B:48:0x00a4, B:50:0x00a8, B:51:0x00ab, B:52:0x00b8, B:54:0x00bc, B:56:0x00c0, B:58:0x00cc, B:59:0x00da, B:61:0x00de, B:62:0x00e2, B:64:0x00e8, B:68:0x00f0, B:70:0x00f6, B:72:0x0102, B:73:0x0109, B:74:0x010a, B:76:0x010e, B:78:0x0112, B:79:0x0118, B:81:0x011c, B:83:0x0120, B:84:0x012c, B:181:0x028d, B:180:0x0282, B:153:0x022f, B:154:0x0238, B:137:0x01fc, B:139:0x0205, B:142:0x020c, B:107:0x016c, B:108:0x0177, B:170:0x0264, B:171:0x026b), top: B:198:0x001f, inners: #0, #1, #2, #7, #8, #9, #10, #11 }] */
        /* JADX WARN: Code duplicated, block: B:192:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:196:0x01d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:201:0x029e A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:208:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:212:0x0264 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX INFO: renamed from: c */
        private void m40874c() throws InterruptedException {
            boolean z10;
            long jCurrentTimeMillis;
            C7660e c7660e;
            int fps;
            int iM40871g;
            boolean z11;
            long jCurrentTimeMillis2;
            C7660e c7660e2;
            C7660e c7660e3;
            this.f37130u = new i(this.f37134y);
            this.f37117h = false;
            this.f37118i = false;
            this.f37125p = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            int i10 = 0;
            int i11 = 0;
            Runnable runnable = null;
            GL10 gl10 = null;
            while (true) {
                Runnable runnableRemove = null;
                while (true) {
                    try {
                        synchronized (C7660e.f37076a) {
                            while (true) {
                                if (this.f37110a) {
                                    synchronized (C7660e.f37076a) {
                                        m40877j();
                                        m40876i();
                                    }
                                    return;
                                }
                                if (!this.f37127r.isEmpty()) {
                                    runnableRemove = this.f37127r.remove(0);
                                    break;
                                }
                                boolean z20 = this.f37113d;
                                boolean z21 = this.f37112c;
                                if (z20 != z21) {
                                    this.f37113d = z21;
                                    C7660e.f37076a.notifyAll();
                                } else {
                                    z21 = false;
                                }
                                if (this.f37120k) {
                                    m40877j();
                                    m40876i();
                                    this.f37120k = false;
                                    z14 = true;
                                }
                                if (z12) {
                                    m40877j();
                                    m40876i();
                                    z12 = false;
                                }
                                if (z21 && this.f37118i) {
                                    m40877j();
                                }
                                if (z21 && this.f37117h) {
                                    C7660e c7660e4 = this.f37134y.get();
                                    if (!(c7660e4 == null ? false : c7660e4.f37089n)) {
                                        m40876i();
                                    }
                                }
                                if (!this.f37114e && !this.f37116g) {
                                    if (this.f37118i) {
                                        m40877j();
                                    }
                                    this.f37116g = true;
                                    this.f37115f = false;
                                    C7660e.f37076a.notifyAll();
                                }
                                if (this.f37114e && this.f37116g) {
                                    this.f37116g = false;
                                    C7660e.f37076a.notifyAll();
                                }
                                if (z13) {
                                    this.f37125p = false;
                                    this.f37126q = true;
                                    C7660e.f37076a.notifyAll();
                                    z13 = false;
                                }
                                Runnable runnable2 = this.f37129t;
                                if (runnable2 != null) {
                                    this.f37129t = null;
                                    runnable = runnable2;
                                }
                                if (m40875f()) {
                                    if (!this.f37117h) {
                                        if (z14) {
                                            z14 = false;
                                        } else {
                                            try {
                                                this.f37130u.m40870f();
                                                this.f37117h = true;
                                                C7660e.f37076a.notifyAll();
                                                z15 = true;
                                            } catch (RuntimeException e10) {
                                                C7660e.f37076a.m40890a(this);
                                                throw e10;
                                            }
                                        }
                                    }
                                    if (this.f37117h && !this.f37118i) {
                                        this.f37118i = true;
                                        z16 = true;
                                        z17 = true;
                                        z18 = true;
                                    }
                                    if (this.f37118i) {
                                        if (this.f37128s) {
                                            i10 = this.f37121l;
                                            i11 = this.f37122m;
                                            this.f37125p = true;
                                            this.f37128s = false;
                                            z16 = true;
                                            z18 = true;
                                        }
                                        this.f37124o = false;
                                        C7660e.f37076a.notifyAll();
                                        if (!this.f37125p) {
                                            break;
                                        }
                                        z19 = true;
                                        break;
                                    }
                                } else if (runnable != null) {
                                    Log.w("GLRenderControl", "Warning, !readyToDraw() but waiting for draw finished! Early reporting draw finished.");
                                    runnable.run();
                                    runnable = null;
                                }
                                C7660e.f37076a.wait();
                            }
                        }
                        if (runnableRemove != null) {
                            break;
                        }
                        if (z16) {
                            if (this.f37130u.m40867b()) {
                                synchronized (C7660e.f37076a) {
                                    this.f37119j = true;
                                    C7660e.f37076a.notifyAll();
                                }
                                z16 = false;
                                if (z17) {
                                    gl10 = (GL10) this.f37130u.m40866a();
                                    z17 = false;
                                }
                                if (z15) {
                                    c7660e3 = this.f37134y.get();
                                    if (c7660e3 != null) {
                                        z10 = false;
                                        c7660e3.f37081f.onSurfaceCreated(null, c7660e3.m40855e(), c7660e3.m40853c(), 0);
                                        Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                    } else {
                                        z10 = false;
                                    }
                                    z15 = z10;
                                } else {
                                    z12 = z12;
                                    z13 = z13;
                                    z10 = false;
                                }
                                if (z18) {
                                    c7660e2 = this.f37134y.get();
                                    if (c7660e2 != null) {
                                        c7660e2.f37081f.onSurfaceChanged(i10, i11);
                                        Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                    }
                                    z18 = z10;
                                }
                                jCurrentTimeMillis = System.currentTimeMillis();
                                c7660e = this.f37134y.get();
                                if (c7660e != null) {
                                    c7660e.f37081f.onDrawFrame(gl10);
                                    if (runnable != null) {
                                        runnable.run();
                                        runnable = null;
                                    }
                                    fps = c7660e.getFPS();
                                } else {
                                    fps = 60;
                                }
                                iM40871g = this.f37130u.m40871g();
                                if (iM40871g != 12288) {
                                    z11 = true;
                                } else if (iM40871g != 12302) {
                                    i.m40862a("GLThread", "eglSwapBuffers", iM40871g);
                                    synchronized (C7660e.f37076a) {
                                        z11 = true;
                                        this.f37115f = true;
                                        C7660e.f37076a.notifyAll();
                                    }
                                } else {
                                    z11 = true;
                                    z12 = true;
                                }
                                if (z19) {
                                    z13 = z11;
                                    z19 = false;
                                }
                                if (fps <= 60) {
                                    jCurrentTimeMillis2 = ((long) (1000 / fps)) - (System.currentTimeMillis() - jCurrentTimeMillis);
                                    if (jCurrentTimeMillis2 > 1) {
                                        synchronized (C7660e.f37076a) {
                                            C7660e.f37076a.wait(jCurrentTimeMillis2);
                                        }
                                    }
                                }
                                m40872a(System.currentTimeMillis() - jCurrentTimeMillis);
                                z13 = z13;
                                z12 = z12;
                            } else {
                                synchronized (C7660e.f37076a) {
                                    this.f37119j = true;
                                    this.f37115f = true;
                                    C7660e.f37076a.notifyAll();
                                }
                            }
                            synchronized (C7660e.f37076a) {
                                m40877j();
                                m40876i();
                                throw th;
                            }
                        }
                        if (z17) {
                            gl10 = (GL10) this.f37130u.m40866a();
                            z17 = false;
                        }
                        if (z15) {
                            c7660e3 = this.f37134y.get();
                            if (c7660e3 != null) {
                                try {
                                    z10 = false;
                                    c7660e3.f37081f.onSurfaceCreated(null, c7660e3.m40855e(), c7660e3.m40853c(), 0);
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                } catch (Throwable th2) {
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceCreated");
                                    throw th2;
                                }
                            } else {
                                z10 = false;
                            }
                            z15 = z10;
                        } else {
                            z12 = z12;
                            z13 = z13;
                            z10 = false;
                        }
                        if (z18) {
                            c7660e2 = this.f37134y.get();
                            if (c7660e2 != null) {
                                try {
                                    c7660e2.f37081f.onSurfaceChanged(i10, i11);
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                } catch (Throwable th3) {
                                    Log.d("GLRenderControl", "mRenderer.onSurfaceChanged");
                                    throw th3;
                                }
                            }
                            z18 = z10;
                        }
                        jCurrentTimeMillis = System.currentTimeMillis();
                        c7660e = this.f37134y.get();
                        if (c7660e != null) {
                            try {
                                c7660e.f37081f.onDrawFrame(gl10);
                                if (runnable != null) {
                                    runnable.run();
                                    runnable = null;
                                }
                                fps = c7660e.getFPS();
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        } else {
                            fps = 60;
                        }
                        iM40871g = this.f37130u.m40871g();
                        if (iM40871g != 12288) {
                            z11 = true;
                        } else if (iM40871g != 12302) {
                            i.m40862a("GLThread", "eglSwapBuffers", iM40871g);
                            synchronized (C7660e.f37076a) {
                                z11 = true;
                                this.f37115f = true;
                                C7660e.f37076a.notifyAll();
                            }
                        } else {
                            z11 = true;
                            z12 = true;
                        }
                        if (z19) {
                            z13 = z11;
                            z19 = false;
                        }
                        if (fps <= 60 && fps > 0) {
                            jCurrentTimeMillis2 = ((long) (1000 / fps)) - (System.currentTimeMillis() - jCurrentTimeMillis);
                            if (jCurrentTimeMillis2 > 1) {
                                synchronized (C7660e.f37076a) {
                                    C7660e.f37076a.wait(jCurrentTimeMillis2);
                                }
                            }
                        }
                        m40872a(System.currentTimeMillis() - jCurrentTimeMillis);
                        z13 = z13;
                        z12 = z12;
                    } catch (Throwable th5) {
                        synchronized (C7660e.f37076a) {
                            m40877j();
                            m40876i();
                            throw th5;
                        }
                    }
                }
                runnableRemove.run();
            }
        }

        /* JADX INFO: renamed from: f */
        private boolean m40875f() {
            if (this.f37113d || !this.f37114e || this.f37115f || this.f37121l <= 0 || this.f37122m <= 0) {
                return false;
            }
            return this.f37124o || this.f37123n == 1;
        }

        /* JADX INFO: renamed from: i */
        private void m40876i() {
            if (this.f37117h) {
                this.f37130u.m40869e();
                this.f37117h = false;
                C7660e.f37076a.m40890a(this);
            }
        }

        /* JADX INFO: renamed from: j */
        private void m40877j() {
            if (this.f37118i) {
                this.f37118i = false;
                this.f37130u.m40868c();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m40879a(int i10, int i11) {
            synchronized (C7660e.f37076a) {
                try {
                    this.f37121l = i10;
                    this.f37122m = i11;
                    this.f37128s = true;
                    this.f37124o = true;
                    this.f37126q = false;
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    C7660e.f37076a.notifyAll();
                    while (!this.f37111b && !this.f37113d && !this.f37126q && m40881a()) {
                        try {
                            C7660e.f37076a.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m40883b(Runnable runnable) {
            synchronized (C7660e.f37076a) {
                try {
                    if (Thread.currentThread() == this) {
                        return;
                    }
                    this.f37125p = true;
                    this.f37124o = true;
                    this.f37126q = false;
                    this.f37129t = runnable;
                    C7660e.f37076a.notifyAll();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m40884d() {
            synchronized (C7660e.f37076a) {
                this.f37112c = true;
                C7660e.f37076a.notifyAll();
                while (!this.f37111b && !this.f37113d) {
                    try {
                        C7660e.f37076a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public void m40885e() {
            synchronized (C7660e.f37076a) {
                this.f37112c = false;
                this.f37124o = true;
                this.f37126q = false;
                C7660e.f37076a.notifyAll();
                while (!this.f37111b && this.f37113d && !this.f37126q) {
                    try {
                        C7660e.f37076a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public void m40886g() {
            synchronized (C7660e.f37076a) {
                this.f37110a = true;
                C7660e.f37076a.notifyAll();
                while (!this.f37111b) {
                    try {
                        C7660e.f37076a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: h */
        public void m40887h() {
            synchronized (C7660e.f37076a) {
                this.f37124o = true;
                C7660e.f37076a.notifyAll();
            }
        }

        /* JADX INFO: renamed from: k */
        public void m40888k() {
            synchronized (C7660e.f37076a) {
                this.f37114e = true;
                this.f37119j = false;
                C7660e.f37076a.notifyAll();
                while (this.f37116g && !this.f37119j && !this.f37111b) {
                    try {
                        C7660e.f37076a.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        /* JADX INFO: renamed from: l */
        public void m40889l() {
            synchronized (C7660e.f37076a) {
                this.f37114e = false;
                C7660e.f37076a.notifyAll();
                while (!this.f37116g && !this.f37111b) {
                    try {
                        C7660e.f37076a.wait();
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
                m40874c();
            } catch (InterruptedException unused) {
            } finally {
                C7660e.f37076a.m40891b(this);
            }
        }

        /* JADX INFO: renamed from: b */
        public int m40882b() {
            int i10;
            synchronized (C7660e.f37076a) {
                i10 = this.f37123n;
            }
            return i10;
        }

        /* JADX INFO: renamed from: a */
        private void m40872a(long j10) {
            long j11 = this.f37131v + 1;
            this.f37131v = j11;
            long j12 = this.f37132w + j10;
            this.f37132w = j12;
            if (j11 >= 10) {
                int i10 = (int) (j12 / j11);
                if (i10 > 0) {
                    this.f37133x = (this.f37133x + (1000 / i10)) / 2;
                    this.f37131v = 0L;
                    this.f37132w = 0L;
                } else {
                    this.f37131v = 0L;
                    this.f37132w = 0L;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m40881a() {
            return this.f37117h && this.f37118i && m40875f();
        }

        /* JADX INFO: renamed from: a */
        public void m40878a(int i10) {
            if (i10 < 0 || i10 > 1) {
                C16412h0.m82600a("renderMode");
                return;
            }
            synchronized (C7660e.f37076a) {
                this.f37123n = i10;
                C7660e.f37076a.notifyAll();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m40880a(Runnable runnable) {
            if (runnable == null) {
                C16412h0.m82600a("r must not be null");
                return;
            }
            synchronized (C7660e.f37076a) {
                this.f37127r.add(runnable);
                C7660e.f37076a.notifyAll();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$i */
    public static class i {

        /* JADX INFO: renamed from: a */
        private WeakReference<C7660e> f37104a;

        /* JADX INFO: renamed from: b */
        EGL10 f37105b;

        /* JADX INFO: renamed from: c */
        EGLDisplay f37106c;

        /* JADX INFO: renamed from: d */
        EGLSurface f37107d;

        /* JADX INFO: renamed from: e */
        EGLConfig f37108e;

        /* JADX INFO: renamed from: f */
        EGLContext f37109f;

        public i(WeakReference<C7660e> weakReference) {
            this.f37104a = weakReference;
        }

        /* JADX INFO: renamed from: a */
        private static String m40859a(int i10) {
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
                    return m40863b(i10);
            }
        }

        /* JADX INFO: renamed from: d */
        private void m40865d() {
            EGLSurface eGLSurface;
            EGLSurface eGLSurface2 = this.f37107d;
            if (eGLSurface2 == null || eGLSurface2 == (eGLSurface = EGL10.EGL_NO_SURFACE)) {
                return;
            }
            this.f37105b.eglMakeCurrent(this.f37106c, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            C7660e c7660e = this.f37104a.get();
            if (c7660e != null) {
                c7660e.f37085j.destroySurface(this.f37105b, this.f37106c, this.f37107d);
            }
            this.f37107d = null;
        }

        /* JADX INFO: renamed from: b */
        public boolean m40867b() {
            if (this.f37105b == null) {
                C3552j.m15396a("egl not initialized");
                return false;
            }
            if (this.f37106c == null) {
                C3552j.m15396a("eglDisplay not initialized");
                return false;
            }
            if (this.f37108e == null) {
                C3552j.m15396a("mEglConfig not initialized");
                return false;
            }
            m40865d();
            C7660e c7660e = this.f37104a.get();
            if (c7660e != null) {
                this.f37107d = c7660e.f37085j.createWindowSurface(this.f37105b, this.f37106c, this.f37108e, c7660e.m40854d());
            } else {
                this.f37107d = null;
            }
            EGLSurface eGLSurface = this.f37107d;
            if (eGLSurface == null || eGLSurface == EGL10.EGL_NO_SURFACE) {
                if (this.f37105b.eglGetError() == 12299) {
                    Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                }
                return false;
            }
            if (this.f37105b.eglMakeCurrent(this.f37106c, eGLSurface, eGLSurface, this.f37109f)) {
                return true;
            }
            m40862a("EGLHelper", "eglMakeCurrent", this.f37105b.eglGetError());
            return false;
        }

        /* JADX INFO: renamed from: c */
        public void m40868c() {
            m40865d();
        }

        /* JADX INFO: renamed from: e */
        public void m40869e() {
            if (this.f37109f != null) {
                C7660e c7660e = this.f37104a.get();
                if (c7660e != null) {
                    c7660e.f37084i.destroyContext(this.f37105b, this.f37106c, this.f37109f);
                }
                this.f37109f = null;
            }
            EGLDisplay eGLDisplay = this.f37106c;
            if (eGLDisplay != null) {
                this.f37105b.eglTerminate(eGLDisplay);
                this.f37106c = null;
            }
        }

        /* JADX INFO: renamed from: f */
        public void m40870f() {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f37105b = egl10;
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f37106c = eGLDisplayEglGetDisplay;
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                C3552j.m15396a("eglGetDisplay failed");
                return;
            }
            if (!this.f37105b.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                C3552j.m15396a("eglInitialize failed");
                return;
            }
            C7660e c7660e = this.f37104a.get();
            if (c7660e == null) {
                this.f37108e = null;
                this.f37109f = null;
            } else {
                try {
                    this.f37108e = c7660e.f37083h.chooseConfig(this.f37105b, this.f37106c);
                    this.f37109f = c7660e.f37084i.createContext(this.f37105b, this.f37106c, this.f37108e);
                } catch (IllegalArgumentException e10) {
                    e10.printStackTrace();
                    return;
                }
            }
            EGLContext eGLContext = this.f37109f;
            if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
                this.f37109f = null;
                m40861a("createContext");
            }
            this.f37107d = null;
        }

        /* JADX INFO: renamed from: g */
        public int m40871g() {
            if (this.f37105b.eglSwapBuffers(this.f37106c, this.f37107d)) {
                return 12288;
            }
            return this.f37105b.eglGetError();
        }

        /* JADX INFO: renamed from: a */
        private void m40861a(String str) {
            m40864b(str, this.f37105b.eglGetError());
        }

        /* JADX INFO: renamed from: a */
        public static void m40862a(String str, String str2, int i10) {
            Log.w(str, m40860a(str2, i10));
        }

        /* JADX INFO: renamed from: a */
        public static String m40860a(String str, int i10) {
            return str + " failed: " + m40859a(i10);
        }

        /* JADX INFO: renamed from: a */
        public GL m40866a() {
            GL gl2 = this.f37109f.getGL();
            C7660e c7660e = this.f37104a.get();
            if (c7660e == null) {
                return gl2;
            }
            if (c7660e.f37086k != null) {
                gl2 = c7660e.f37086k.m40892a(gl2);
            }
            if ((c7660e.f37087l & 3) != 0) {
                return GLDebugHelper.wrap(gl2, (c7660e.f37087l & 1) == 0 ? 0 : 1, (c7660e.f37087l & 2) != 0 ? new m() : null);
            }
            return gl2;
        }

        /* JADX INFO: renamed from: b */
        public static void m40864b(String str, int i10) {
            throw new RuntimeException(m40860a(str, i10));
        }

        /* JADX INFO: renamed from: b */
        private static String m40863b(int i10) {
            return "0x" + Integer.toHexString(i10);
        }
    }

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.e$c */
    public class c extends b {

        /* JADX INFO: renamed from: c */
        private int[] f37092c;

        /* JADX INFO: renamed from: d */
        protected int f37093d;

        /* JADX INFO: renamed from: e */
        protected int f37094e;

        /* JADX INFO: renamed from: f */
        protected int f37095f;

        /* JADX INFO: renamed from: g */
        protected int f37096g;

        /* JADX INFO: renamed from: h */
        protected int f37097h;

        /* JADX INFO: renamed from: i */
        protected int f37098i;

        /* JADX INFO: renamed from: j */
        protected int f37099j;

        /* JADX INFO: renamed from: k */
        protected int f37100k;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            super(new int[]{12324, i10, 12323, i11, 12322, i12, 12321, i13, 12325, i14, 12326, i15, 12338, i16, 12337, i17, 12344});
            this.f37092c = new int[1];
            this.f37093d = i10;
            this.f37094e = i11;
            this.f37095f = i12;
            this.f37096g = i13;
            this.f37097h = i14;
            this.f37098i = i15;
            this.f37099j = i16;
            this.f37100k = i17;
        }

        @Override // com.baidu.platform.comapi.map.C7660e.b
        /* JADX INFO: renamed from: a */
        public EGLConfig mo40857a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArr) {
            int length = eGLConfigArr.length;
            EGLConfig eGLConfig = null;
            int i10 = 0;
            while (i10 < length) {
                EGLConfig eGLConfig2 = eGLConfigArr[i10];
                EGL10 egl11 = egl10;
                EGLDisplay eGLDisplay2 = eGLDisplay;
                int iM40858a = m40858a(egl11, eGLDisplay2, eGLConfig2, 12325, 0);
                int iM40858a2 = m40858a(egl11, eGLDisplay2, eGLConfig2, 12326, 0);
                if (iM40858a >= this.f37097h && iM40858a2 >= this.f37098i) {
                    int iM40858a3 = m40858a(egl11, eGLDisplay2, eGLConfig2, 12324, 0);
                    int iM40858a4 = m40858a(egl11, eGLDisplay2, eGLConfig2, 12323, 0);
                    int iM40858a5 = m40858a(egl11, eGLDisplay2, eGLConfig2, 12322, 0);
                    int iM40858a6 = m40858a(egl11, eGLDisplay2, eGLConfig2, 12321, 0);
                    if (iM40858a3 == this.f37093d && iM40858a4 == this.f37094e && iM40858a5 == this.f37095f && iM40858a6 == this.f37096g) {
                        if (eGLConfig == null) {
                            eGLConfig = eGLConfig2;
                        }
                        if (m40858a(egl11, eGLDisplay2, eGLConfig2, 12337, 0) == this.f37100k) {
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

        /* JADX INFO: renamed from: a */
        private int m40858a(EGL10 egl10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
            return egl10.eglGetConfigAttrib(eGLDisplay, eGLConfig, i10, this.f37092c) ? this.f37092c[0] : i11;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m40850a(g gVar) {
        m40839b();
        this.f37084i = gVar;
    }

    /* JADX INFO: renamed from: a */
    public void m40849a(f fVar) {
        m40839b();
        this.f37083h = fVar;
    }

    /* JADX INFO: renamed from: a */
    public void m40851a(boolean z10) {
        m40849a(new n(z10));
    }

    /* JADX INFO: renamed from: a */
    public void m40848a(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        m40849a(new c(i10, i11, i12, i13, i14, i15, i16, i17));
    }

    /* JADX INFO: renamed from: a */
    public void m40847a(int i10) {
        m40839b();
        this.f37088m = i10;
    }

    /* JADX INFO: renamed from: a */
    public Bitmap m40846a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        int i10 = width * height;
        int[] iArr = new int[i10];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = (iArr[i11] & 16777215) | (-16777216);
        }
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return bitmapCreateBitmap;
    }
}
