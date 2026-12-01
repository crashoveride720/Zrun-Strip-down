package p469m0;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.lifecycle.C1061w;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p425k0.InterfaceC15128c0;
import p614rp.C18248r0;
import p630t1.C18595i;
import p742y.C20286d0;
import p742y.C20303h1;

/* JADX INFO: renamed from: m0.d */
/* JADX INFO: loaded from: classes.dex */
public final class C15842d {

    /* JADX INFO: renamed from: a */
    public static final int[] f84091a = {12344};

    /* JADX INFO: renamed from: b */
    public static final int[] f84092b = {12445, 13632, 12344};

    /* JADX INFO: renamed from: c */
    public static final String f84093c;

    /* JADX INFO: renamed from: d */
    public static final String f84094d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC15128c0 f84095e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC15128c0 f84096f;

    /* JADX INFO: renamed from: g */
    public static final InterfaceC15128c0 f84097g;

    /* JADX INFO: renamed from: h */
    public static final float[] f84098h;

    /* JADX INFO: renamed from: i */
    public static final FloatBuffer f84099i;

    /* JADX INFO: renamed from: j */
    public static final float[] f84100j;

    /* JADX INFO: renamed from: k */
    public static final FloatBuffer f84101k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC15845g f84102l;

    /* JADX INFO: renamed from: m0.d$a */
    public class a implements InterfaceC15128c0 {
        @Override // p425k0.InterfaceC15128c0
        /* JADX INFO: renamed from: a */
        public String mo78216a(String str, String str2) {
            return String.format(Locale.US, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 %s;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nvoid main() {\n    vec4 src = texture2D(%s, %s);\n    gl_FragColor = vec4(src.rgb, src.a * uAlphaScale);\n}\n", str2, str, str, str2);
        }
    }

    /* JADX INFO: renamed from: m0.d$b */
    public class b implements InterfaceC15128c0 {
        @Override // p425k0.InterfaceC15128c0
        /* JADX INFO: renamed from: a */
        public String mo78216a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nuniform samplerExternalOES %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvoid main() {\n  vec4 src = texture(%s, %s);\n  outColor = vec4(src.rgb, src.a * uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: renamed from: m0.d$c */
    public class c implements InterfaceC15128c0 {
        @Override // p425k0.InterfaceC15128c0
        /* JADX INFO: renamed from: a */
        public String mo78216a(String str, String str2) {
            return String.format(Locale.US, "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision mediump float;\nuniform __samplerExternal2DY2YEXT %s;\nuniform float uAlphaScale;\nin vec2 %s;\nout vec4 outColor;\n\nvec3 yuvToRgb(vec3 yuv) {\n  const vec3 yuvOffset = vec3(0.0625, 0.5, 0.5);\n  const mat3 yuvToRgbColorMat = mat3(\n    1.1689f, 1.1689f, 1.1689f,\n    0.0000f, -0.1881f, 2.1502f,\n    1.6853f, -0.6530f, 0.0000f\n  );\n  return clamp(yuvToRgbColorMat * (yuv - yuvOffset), 0.0, 1.0);\n}\n\nvoid main() {\n  vec3 srcYuv = texture(%s, %s).xyz;\n  vec3 srcRgb = yuvToRgb(srcYuv);\n  outColor = vec4(srcRgb, uAlphaScale);\n}", str, str2, str, str2);
        }
    }

    /* JADX INFO: renamed from: m0.d$d */
    public static class d extends f {
        public d() {
            super("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
        }
    }

    /* JADX INFO: renamed from: m0.d$e */
    public enum e {
        UNKNOWN,
        DEFAULT,
        YUV
    }

    /* JADX INFO: renamed from: m0.d$f */
    public static abstract class f {

        /* JADX INFO: renamed from: a */
        public int f84107a;

        /* JADX INFO: renamed from: b */
        public int f84108b = -1;

        /* JADX INFO: renamed from: c */
        public int f84109c = -1;

        /* JADX INFO: renamed from: d */
        public int f84110d = -1;

        /* JADX WARN: Code duplicated, block: B:32:0x0075  */
        /* JADX WARN: Code duplicated, block: B:34:0x007a  */
        /* JADX WARN: Code duplicated, block: B:36:0x007f  */
        public f(String str, String str2) throws Throwable {
            int iM81028y;
            int iM81028y2;
            int iGlCreateProgram;
            try {
                iM81028y = C15842d.m81028y(35633, str);
                try {
                    iM81028y2 = C15842d.m81028y(35632, str2);
                    try {
                        iGlCreateProgram = GLES20.glCreateProgram();
                        try {
                            C15842d.m81010g("glCreateProgram");
                            GLES20.glAttachShader(iGlCreateProgram, iM81028y);
                            C15842d.m81010g("glAttachShader");
                            GLES20.glAttachShader(iGlCreateProgram, iM81028y2);
                            C15842d.m81010g("glAttachShader");
                            GLES20.glLinkProgram(iGlCreateProgram);
                            int[] iArr = new int[1];
                            GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
                            if (iArr[0] == 1) {
                                this.f84107a = iGlCreateProgram;
                                m81032c();
                            } else {
                                throw new IllegalStateException("Could not link program: " + GLES20.glGetProgramInfoLog(iGlCreateProgram));
                            }
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                            if (iM81028y != -1) {
                                GLES20.glDeleteShader(iM81028y);
                            }
                            if (iM81028y2 != -1) {
                                GLES20.glDeleteShader(iM81028y2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        } catch (IllegalStateException e11) {
                            e = e11;
                            if (iM81028y != -1) {
                                GLES20.glDeleteShader(iM81028y);
                            }
                            if (iM81028y2 != -1) {
                                GLES20.glDeleteShader(iM81028y2);
                            }
                            if (iGlCreateProgram != -1) {
                                GLES20.glDeleteProgram(iGlCreateProgram);
                            }
                            throw e;
                        }
                    } catch (IllegalArgumentException | IllegalStateException e12) {
                        e = e12;
                        iGlCreateProgram = -1;
                    }
                } catch (IllegalArgumentException | IllegalStateException e13) {
                    e = e13;
                    iM81028y2 = -1;
                    iGlCreateProgram = iM81028y2;
                    if (iM81028y != -1) {
                        GLES20.glDeleteShader(iM81028y);
                    }
                    if (iM81028y2 != -1) {
                        GLES20.glDeleteShader(iM81028y2);
                    }
                    if (iGlCreateProgram != -1) {
                        GLES20.glDeleteProgram(iGlCreateProgram);
                    }
                    throw e;
                }
            } catch (IllegalArgumentException | IllegalStateException e14) {
                e = e14;
                iM81028y = -1;
                iM81028y2 = -1;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m81032c() {
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f84107a, "aPosition");
            this.f84110d = iGlGetAttribLocation;
            C15842d.m81013j(iGlGetAttribLocation, "aPosition");
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f84107a, "uTransMatrix");
            this.f84108b = iGlGetUniformLocation;
            C15842d.m81013j(iGlGetUniformLocation, "uTransMatrix");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f84107a, "uAlphaScale");
            this.f84109c = iGlGetUniformLocation2;
            C15842d.m81013j(iGlGetUniformLocation2, "uAlphaScale");
        }

        /* JADX INFO: renamed from: b */
        public void m81033b() {
            GLES20.glDeleteProgram(this.f84107a);
        }

        /* JADX INFO: renamed from: d */
        public void m81034d(float f10) {
            GLES20.glUniform1f(this.f84109c, f10);
            C15842d.m81010g("glUniform1f");
        }

        /* JADX INFO: renamed from: e */
        public void m81035e(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f84108b, 1, false, fArr, 0);
            C15842d.m81010g("glUniformMatrix4fv");
        }

        /* JADX INFO: renamed from: f */
        public void mo81036f() {
            GLES20.glUseProgram(this.f84107a);
            C15842d.m81010g("glUseProgram");
            GLES20.glEnableVertexAttribArray(this.f84110d);
            C15842d.m81010g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f84110d, 2, 5126, false, 0, (Buffer) C15842d.f84099i);
            C15842d.m81010g("glVertexAttribPointer");
            m81035e(C15842d.m81015l());
            m81034d(1.0f);
        }
    }

    static {
        Locale locale = Locale.US;
        f84093c = String.format(locale, "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 %s;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f84094d = String.format(locale, "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 %s;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  %s = (uTexMatrix * aTextureCoord).xy;\n}\n", "vTextureCoord", "vTextureCoord");
        f84095e = new a();
        f84096f = new b();
        f84097g = new c();
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        f84098h = fArr;
        f84099i = m81016m(fArr);
        float[] fArr2 = {LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, 1.0f, 1.0f};
        f84100j = fArr2;
        f84101k = m81016m(fArr2);
        f84102l = AbstractC15845g.m81044d(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    /* JADX INFO: renamed from: e */
    public static void m81008e(String str) {
        try {
            m81009f(str);
        } catch (IllegalStateException e10) {
            C20303h1.m95787d("GLUtils", e10.toString(), e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m81009f(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }

    /* JADX INFO: renamed from: g */
    public static void m81010g(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(iGlGetError));
    }

    /* JADX INFO: renamed from: h */
    public static void m81011h(Thread thread) {
        C18595i.m90010j(thread == Thread.currentThread(), "Method call must be called on the GL thread.");
    }

    /* JADX INFO: renamed from: i */
    public static void m81012i(AtomicBoolean atomicBoolean, boolean z10) {
        C18595i.m90010j(z10 == atomicBoolean.get(), z10 ? "OpenGlRenderer is not initialized" : "OpenGlRenderer is already initialized");
    }

    /* JADX INFO: renamed from: j */
    public static void m81013j(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        C1061w.m5370a("Unable to locate '", str, "' in program");
    }

    /* JADX INFO: renamed from: k */
    public static int[] m81014k(String str, C20286d0 c20286d0) {
        int[] iArr = f84091a;
        if (c20286d0.m95756b() == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return f84092b;
            }
            C20303h1.m95795l("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public static float[] m81015l() {
        float[] fArr = new float[16];
        Matrix.setIdentityM(fArr, 0);
        return fArr;
    }

    /* JADX INFO: renamed from: m */
    public static FloatBuffer m81016m(float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(fArr.length * 4);
        byteBufferAllocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer floatBufferAsFloatBuffer = byteBufferAllocateDirect.asFloatBuffer();
        floatBufferAsFloatBuffer.put(fArr);
        floatBufferAsFloatBuffer.position(0);
        return floatBufferAsFloatBuffer;
    }

    /* JADX INFO: renamed from: n */
    public static EGLSurface m81017n(EGLDisplay eGLDisplay, EGLConfig eGLConfig, int i10, int i11) {
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, i10, 12374, i11, 12344}, 0);
        m81009f("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            return eGLSurfaceEglCreatePbufferSurface;
        }
        C18248r0.m88772a("surface was null");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static Map<e, f> m81018o(C20286d0 c20286d0, Map<e, InterfaceC15128c0> map) {
        Object gVar;
        e eVar;
        HashMap map2 = new HashMap();
        e[] eVarArrValues = e.values();
        int length = eVarArrValues.length;
        for (int i10 = 0; i10 < length; i10++) {
            e eVar2 = eVarArrValues[i10];
            InterfaceC15128c0 interfaceC15128c0 = map.get(eVar2);
            if (interfaceC15128c0 != null) {
                gVar = new g(c20286d0, interfaceC15128c0);
            } else if (eVar2 == e.YUV || eVar2 == (eVar = e.DEFAULT)) {
                gVar = new g(c20286d0, eVar2);
            } else {
                C18595i.m90010j(eVar2 == e.UNKNOWN, "Unhandled input format: " + eVar2);
                if (c20286d0.m95757d()) {
                    gVar = new d();
                } else {
                    InterfaceC15128c0 interfaceC15128c1 = map.get(eVar);
                    gVar = interfaceC15128c1 != null ? new g(c20286d0, interfaceC15128c1) : new g(c20286d0, eVar);
                }
            }
            Log.d("GLUtils", "Shader program for input format " + eVar2 + " created: " + gVar);
            map2.put(eVar2, gVar);
        }
        return map2;
    }

    /* JADX INFO: renamed from: p */
    public static int m81019p() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m81010g("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        m81010g("glBindTexture " + i10);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        m81010g("glTexParameter");
        return i10;
    }

    /* JADX INFO: renamed from: q */
    public static EGLSurface m81020q(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        m81009f("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        C18248r0.m88772a("surface was null");
        return null;
    }

    /* JADX INFO: renamed from: r */
    public static void m81021r(int i10) {
        GLES20.glDeleteFramebuffers(1, new int[]{i10}, 0);
        m81010g("glDeleteFramebuffers");
    }

    /* JADX INFO: renamed from: s */
    public static void m81022s(int i10) {
        GLES20.glDeleteTextures(1, new int[]{i10}, 0);
        m81010g("glDeleteTextures");
    }

    /* JADX INFO: renamed from: t */
    public static int m81023t() {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        m81010g("glGenFramebuffers");
        return iArr[0];
    }

    /* JADX INFO: renamed from: u */
    public static int m81024u() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        m81010g("glGenTextures");
        return iArr[0];
    }

    /* JADX INFO: renamed from: v */
    public static String m81025v(InterfaceC15128c0 interfaceC15128c0) {
        try {
            String strMo78216a = interfaceC15128c0.mo78216a("sTexture", "vTextureCoord");
            if (strMo78216a != null && strMo78216a.contains("vTextureCoord") && strMo78216a.contains("sTexture")) {
                return strMo78216a;
            }
            throw new IllegalArgumentException("Invalid fragment shader");
        } catch (Throwable th2) {
            if (th2 instanceof IllegalArgumentException) {
                throw th2;
            }
            throw new IllegalArgumentException("Unable retrieve fragment shader source", th2);
        }
    }

    /* JADX INFO: renamed from: w */
    public static String m81026w() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (!matcher.find()) {
            return "0.0";
        }
        return ((String) C18595i.m90007g(matcher.group(1))) + "." + ((String) C18595i.m90007g(matcher.group(2)));
    }

    /* JADX INFO: renamed from: x */
    public static Size m81027x(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        return new Size(m81029z(eGLDisplay, eGLSurface, 12375), m81029z(eGLDisplay, eGLSurface, 12374));
    }

    /* JADX INFO: renamed from: y */
    public static int m81028y(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        m81010g("glCreateShader type=" + i10);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return iGlCreateShader;
        }
        C20303h1.m95795l("GLUtils", "Could not compile shader: " + str);
        GLES20.glDeleteShader(iGlCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + SystemInfoUtil.COLON + GLES20.glGetShaderInfoLog(iGlCreateShader));
    }

    /* JADX INFO: renamed from: z */
    public static int m81029z(EGLDisplay eGLDisplay, EGLSurface eGLSurface, int i10) {
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(eGLDisplay, eGLSurface, i10, iArr, 0);
        return iArr[0];
    }

    /* JADX INFO: renamed from: m0.d$g */
    public static class g extends f {

        /* JADX INFO: renamed from: e */
        public int f84111e;

        /* JADX INFO: renamed from: f */
        public int f84112f;

        /* JADX INFO: renamed from: g */
        public int f84113g;

        public g(C20286d0 c20286d0, InterfaceC15128c0 interfaceC15128c0) {
            super(c20286d0.m95757d() ? C15842d.f84094d : C15842d.f84093c, C15842d.m81025v(interfaceC15128c0));
            this.f84111e = -1;
            this.f84112f = -1;
            this.f84113g = -1;
            m81038c();
        }

        /* JADX INFO: renamed from: g */
        public static InterfaceC15128c0 m81037g(C20286d0 c20286d0, e eVar) {
            if (!c20286d0.m95757d()) {
                return C15842d.f84095e;
            }
            C18595i.m90002b(eVar != e.UNKNOWN, "No default sampler shader available for" + eVar);
            return eVar == e.YUV ? C15842d.f84097g : C15842d.f84096f;
        }

        /* JADX INFO: renamed from: c */
        public final void m81038c() {
            m81032c();
            int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f84107a, "sTexture");
            this.f84111e = iGlGetUniformLocation;
            C15842d.m81013j(iGlGetUniformLocation, "sTexture");
            int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f84107a, "aTextureCoord");
            this.f84113g = iGlGetAttribLocation;
            C15842d.m81013j(iGlGetAttribLocation, "aTextureCoord");
            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f84107a, "uTexMatrix");
            this.f84112f = iGlGetUniformLocation2;
            C15842d.m81013j(iGlGetUniformLocation2, "uTexMatrix");
        }

        @Override // p469m0.C15842d.f
        /* JADX INFO: renamed from: f */
        public void mo81036f() {
            super.mo81036f();
            GLES20.glUniform1i(this.f84111e, 0);
            GLES20.glEnableVertexAttribArray(this.f84113g);
            C15842d.m81010g("glEnableVertexAttribArray");
            GLES20.glVertexAttribPointer(this.f84113g, 2, 5126, false, 0, (Buffer) C15842d.f84101k);
            C15842d.m81010g("glVertexAttribPointer");
        }

        /* JADX INFO: renamed from: h */
        public void m81039h(float[] fArr) {
            GLES20.glUniformMatrix4fv(this.f84112f, 1, false, fArr, 0);
            C15842d.m81010g("glUniformMatrix4fv");
        }

        public g(C20286d0 c20286d0, e eVar) {
            this(c20286d0, m81037g(c20286d0, eVar));
        }
    }
}
