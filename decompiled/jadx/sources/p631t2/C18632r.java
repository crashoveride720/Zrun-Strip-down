package p631t2;

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLU;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import com.baidu.p055ar.C3091e0;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.p259uc.crashsdk.export.LogType;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: t2.r */
/* JADX INFO: loaded from: classes.dex */
public final class C18632r {

    /* JADX INFO: renamed from: a */
    public static final int[] f94518a = {12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: b */
    public static final int[] f94519b = {12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};

    /* JADX INFO: renamed from: c */
    public static final int[] f94520c = {12445, 13120, 12344, 12344};

    /* JADX INFO: renamed from: d */
    public static final int[] f94521d = {12445, 13632, 12344, 12344};

    /* JADX INFO: renamed from: e */
    public static final int[] f94522e = {12344};

    /* JADX INFO: renamed from: t2.r$a */
    public static final class a extends Exception {
        public a(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: A */
    public static void m90271A(EGLDisplay eGLDisplay, EGLContext eGLContext) throws a {
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            return;
        }
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
        m90293c("Error releasing context");
        if (eGLContext != null && !eGLContext.equals(EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglDestroyContext(eGLDisplay, eGLContext);
            m90293c("Error destroying context");
        }
        EGL14.eglReleaseThread();
        m90293c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        m90293c("Error terminating display");
    }

    /* JADX INFO: renamed from: B */
    public static void m90272B(EGLDisplay eGLDisplay, EGLSurface eGLSurface) throws a {
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY) || eGLSurface == null || eGLSurface.equals(EGL14.EGL_NO_SURFACE)) {
            return;
        }
        EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
        m90293c("Error destroying surface");
    }

    /* JADX INFO: renamed from: C */
    public static void m90273C(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i10, int i11) throws a {
        m90275E(eGLDisplay, eGLContext, eGLSurface, 0, i10, i11);
    }

    /* JADX INFO: renamed from: D */
    public static void m90274D(int i10, int i11, int i12) throws a {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(36006, iArr, 0);
        if (iArr[0] != i10) {
            GLES20.glBindFramebuffer(36160, i10);
        }
        m90294d();
        GLES20.glViewport(0, 0, i11, i12);
        m90294d();
    }

    /* JADX INFO: renamed from: E */
    public static void m90275E(EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, int i10, int i11, int i12) throws a {
        EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, eGLContext);
        m90293c("Error making context current");
        m90274D(i10, i11, i12);
    }

    /* JADX INFO: renamed from: F */
    public static int m90276F() throws a {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m90294d();
        return iArr[0];
    }

    /* JADX INFO: renamed from: G */
    public static long m90277G() throws a {
        int[] iArr = new int[1];
        EGL14.eglQueryContext(EGL14.eglGetDisplay(0), EGL14.eglGetCurrentContext(), 12440, iArr, 0);
        m90294d();
        return iArr[0];
    }

    /* JADX INFO: renamed from: H */
    public static EGLContext m90278H() {
        return EGL14.eglGetCurrentContext();
    }

    /* JADX INFO: renamed from: I */
    public static EGLDisplay m90279I() throws a {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        m90295e(!eGLDisplayEglGetDisplay.equals(EGL14.EGL_NO_DISPLAY), "No EGL display.");
        m90295e(EGL14.eglInitialize(eGLDisplayEglGetDisplay, new int[1], 0, new int[1], 0), "Error in eglInitialize.");
        m90294d();
        return eGLDisplayEglGetDisplay;
    }

    /* JADX INFO: renamed from: J */
    public static EGLConfig m90280J(EGLDisplay eGLDisplay, int[] iArr) throws a {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, iArr, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        throw new a("eglChooseConfig failed.");
    }

    /* JADX INFO: renamed from: K */
    public static float[] m90281K() {
        return new float[]{-1.0f, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, -1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f, -1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, 1.0f, LlmConfig.TEMPERATURE_MIN, 1.0f};
    }

    /* JADX INFO: renamed from: L */
    public static boolean m90282L() throws a {
        return m90285O("EGL_EXT_gl_colorspace_bt2020_hlg");
    }

    /* JADX INFO: renamed from: M */
    public static boolean m90283M() throws a {
        return Build.VERSION.SDK_INT >= 33 && m90285O("EGL_EXT_gl_colorspace_bt2020_pq");
    }

    /* JADX INFO: renamed from: N */
    public static boolean m90284N(int i10) throws a {
        if (i10 == 6) {
            return m90283M();
        }
        if (i10 == 7) {
            return m90282L();
        }
        return true;
    }

    /* JADX INFO: renamed from: O */
    public static boolean m90285O(String str) throws a {
        String strEglQueryString = EGL14.eglQueryString(m90279I(), 12373);
        return strEglQueryString != null && strEglQueryString.contains(str);
    }

    /* JADX INFO: renamed from: P */
    public static boolean m90286P(Context context) throws a {
        return m90285O("EGL_EXT_protected_content");
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m90287Q() throws a {
        return m90285O("EGL_KHR_surfaceless_context");
    }

    /* JADX INFO: renamed from: R */
    public static boolean m90288R() {
        String strGlGetString;
        if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
            try {
                EGLDisplay eGLDisplayM90279I = m90279I();
                EGLContext eGLContextM90301k = m90301k(eGLDisplayM90279I);
                m90305o(eGLContextM90301k, eGLDisplayM90279I);
                strGlGetString = GLES20.glGetString(7939);
                m90271A(eGLDisplayM90279I, eGLContextM90301k);
            } catch (a unused) {
                return false;
            }
        } else {
            strGlGetString = GLES20.glGetString(7939);
        }
        return strGlGetString != null && strGlGetString.contains("GL_EXT_YUV_target");
    }

    /* JADX INFO: renamed from: S */
    public static void m90289S(int i10, Bitmap bitmap) throws a {
        m90291a(bitmap.getWidth(), bitmap.getHeight());
        m90292b(3553, i10, 9729);
        GLUtils.texImage2D(3553, 0, bitmap, 0);
        m90294d();
    }

    /* JADX INFO: renamed from: T */
    public static void m90290T(float[] fArr) {
        Matrix.setIdentityM(fArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public static void m90291a(int i10, int i11) throws a {
        int[] iArr = new int[1];
        GLES20.glGetIntegerv(3379, iArr, 0);
        int i12 = iArr[0];
        C18598a.m90019h(i12 > 0, "Create a OpenGL context first or run the GL methods on an OpenGL thread.");
        if (i10 < 0 || i11 < 0) {
            throw new a("width or height is less than 0");
        }
        if (i10 > i12 || i11 > i12) {
            throw new a("width or height is greater than GL_MAX_TEXTURE_SIZE " + i12);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m90292b(int i10, int i11, int i12) throws a {
        GLES20.glBindTexture(i10, i11);
        m90294d();
        GLES20.glTexParameteri(i10, BmLocated.HALF_RIGHT_BOTTOM, i12);
        m90294d();
        GLES20.glTexParameteri(i10, 10241, i12);
        m90294d();
        GLES20.glTexParameteri(i10, 10242, 33071);
        m90294d();
        GLES20.glTexParameteri(i10, 10243, 33071);
        m90294d();
    }

    /* JADX INFO: renamed from: c */
    public static void m90293c(String str) throws a {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new a(str + ", error code: 0x" + Integer.toHexString(iEglGetError));
    }

    /* JADX INFO: renamed from: d */
    public static void m90294d() throws a {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = false;
        while (true) {
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError == 0) {
                break;
            }
            if (z10) {
                sb2.append('\n');
            }
            String strGluErrorString = GLU.gluErrorString(iGlGetError);
            if (strGluErrorString == null) {
                strGluErrorString = "error code: 0x" + Integer.toHexString(iGlGetError);
            }
            sb2.append("glError: ");
            sb2.append(strGluErrorString);
            z10 = true;
        }
        if (z10) {
            throw new a(sb2.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m90295e(boolean z10, String str) throws a {
        if (!z10) {
            throw new a(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m90296f() throws a {
        GLES20.glClearColor(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
        GLES20.glClearDepthf(1.0f);
        GLES20.glClear(LogType.UNEXP_RESTART);
        m90294d();
    }

    /* JADX INFO: renamed from: g */
    public static float[] m90297g() {
        float[] fArr = new float[16];
        m90290T(fArr);
        return fArr;
    }

    /* JADX INFO: renamed from: h */
    public static FloatBuffer m90298h(int i10) {
        return ByteBuffer.allocateDirect(i10 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
    }

    /* JADX INFO: renamed from: i */
    public static FloatBuffer m90299i(float[] fArr) {
        return (FloatBuffer) m90298h(fArr.length).put(fArr).flip();
    }

    /* JADX INFO: renamed from: j */
    public static EGLContext m90300j(EGLContext eGLContext, EGLDisplay eGLDisplay, int i10, int[] iArr) throws a {
        boolean z10 = true;
        C18598a.m90012a(Arrays.equals(iArr, f94518a) || Arrays.equals(iArr, f94519b));
        if (i10 != 2 && i10 != 3) {
            z10 = false;
        }
        C18598a.m90012a(z10);
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, m90280J(eGLDisplay, iArr), eGLContext, new int[]{12440, i10, 12344}, 0);
        if (eGLContextEglCreateContext != null && !eGLContextEglCreateContext.equals(EGL14.EGL_NO_CONTEXT)) {
            m90294d();
            return eGLContextEglCreateContext;
        }
        EGL14.eglTerminate(eGLDisplay);
        throw new a("eglCreateContext() failed to create a valid context. The device may not support EGL version " + i10);
    }

    /* JADX INFO: renamed from: k */
    public static EGLContext m90301k(EGLDisplay eGLDisplay) throws a {
        return m90300j(EGL14.EGL_NO_CONTEXT, eGLDisplay, 2, f94518a);
    }

    /* JADX INFO: renamed from: l */
    public static EGLSurface m90302l(EGLDisplay eGLDisplay, Object obj, int i10, boolean z10) throws a {
        int[] iArr;
        int[] iArr2;
        if (i10 == 3 || i10 == 10) {
            iArr = f94518a;
            iArr2 = f94522e;
        } else {
            if (i10 != 7 && i10 != 6) {
                C3091e0.m13616a("Unsupported color transfer: ", i10);
                return null;
            }
            iArr = f94519b;
            if (z10) {
                iArr2 = f94522e;
            } else if (i10 == 6) {
                if (!m90283M()) {
                    throw new a("BT.2020 PQ OpenGL output isn't supported.");
                }
                iArr2 = f94520c;
            } else {
                if (!m90282L()) {
                    throw new a("BT.2020 HLG OpenGL output isn't supported.");
                }
                iArr2 = f94521d;
            }
        }
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, m90280J(eGLDisplay, iArr), obj, iArr2, 0);
        m90293c("Error creating a new EGL surface");
        return eGLSurfaceEglCreateWindowSurface;
    }

    /* JADX INFO: renamed from: m */
    public static int m90303m() throws a {
        int iM90276F = m90276F();
        m90292b(36197, iM90276F, 9729);
        return iM90276F;
    }

    /* JADX INFO: renamed from: n */
    public static int m90304n(int i10) throws a {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        m90294d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        m90294d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i10, 0);
        m90294d();
        return iArr[0];
    }

    /* JADX INFO: renamed from: o */
    public static EGLSurface m90305o(EGLContext eGLContext, EGLDisplay eGLDisplay) throws a {
        EGLSurface eGLSurfaceM90307q = m90287Q() ? EGL14.EGL_NO_SURFACE : m90307q(eGLDisplay, 1, 1, f94518a);
        m90273C(eGLDisplay, eGLContext, eGLSurfaceM90307q, 1, 1);
        return eGLSurfaceM90307q;
    }

    /* JADX INFO: renamed from: p */
    public static long m90306p() throws a {
        if (m90277G() < 3) {
            return 0L;
        }
        long jGlFenceSync = GLES30.glFenceSync(37143, 0);
        m90294d();
        GLES20.glFlush();
        m90294d();
        return jGlFenceSync;
    }

    /* JADX INFO: renamed from: q */
    public static EGLSurface m90307q(EGLDisplay eGLDisplay, int i10, int i11, int[] iArr) throws a {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, m90280J(eGLDisplay, iArr), new int[]{12375, i10, 12374, i11, 12344}, 0);
        m90293c("Error creating a new EGL Pbuffer surface");
        return eGLSurfaceEglCreatePbufferSurface;
    }

    /* JADX INFO: renamed from: r */
    public static int m90308r(int i10, int i11, boolean z10) throws a {
        return z10 ? m90310t(i10, i11, 34842, 5131) : m90310t(i10, i11, 6408, 5121);
    }

    /* JADX INFO: renamed from: s */
    public static int m90309s(Bitmap bitmap) throws a {
        int iM90276F = m90276F();
        m90289S(iM90276F, bitmap);
        return iM90276F;
    }

    /* JADX INFO: renamed from: t */
    public static int m90310t(int i10, int i11, int i12, int i13) throws a {
        m90291a(i10, i11);
        int iM90276F = m90276F();
        m90292b(3553, iM90276F, 9729);
        GLES20.glTexImage2D(3553, 0, i12, i10, i11, 0, 6408, i13, null);
        m90294d();
        return iM90276F;
    }

    /* JADX INFO: renamed from: u */
    public static float[] m90311u(List<float[]> list) {
        float[] fArr = new float[list.size() * 4];
        for (int i10 = 0; i10 < list.size(); i10++) {
            System.arraycopy(list.get(i10), 0, fArr, i10 * 4, 4);
        }
        return fArr;
    }

    /* JADX INFO: renamed from: v */
    public static void m90312v(int i10) throws a {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        m90294d();
    }

    /* JADX INFO: renamed from: w */
    public static void m90313w(int i10) throws a {
        GLES20.glDeleteRenderbuffers(1, new int[]{i10}, 0);
        m90294d();
    }

    /* JADX INFO: renamed from: x */
    public static void m90314x(long j10) throws a {
        m90315y(j10);
        m90294d();
    }

    /* JADX INFO: renamed from: y */
    public static void m90315y(long j10) {
        GLES30.glDeleteSync(j10);
    }

    /* JADX INFO: renamed from: z */
    public static void m90316z(int i10) throws a {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        m90294d();
    }
}
