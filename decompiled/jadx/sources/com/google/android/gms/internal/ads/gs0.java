package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.util.Log;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.zijun.voicelib.llm.LlmConfig;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import p657ud.C19070s;
import p680vd.C19327a0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class gs0 extends Thread implements SurfaceTexture.OnFrameAvailableListener, es0 {

    /* JADX INFO: renamed from: B */
    public static final float[] f48496B = {-1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f};

    /* JADX INFO: renamed from: A */
    public volatile boolean f48497A;

    /* JADX INFO: renamed from: a */
    public final fs0 f48498a;

    /* JADX INFO: renamed from: b */
    public final float[] f48499b;

    /* JADX INFO: renamed from: c */
    public final float[] f48500c;

    /* JADX INFO: renamed from: d */
    public final float[] f48501d;

    /* JADX INFO: renamed from: e */
    public final float[] f48502e;

    /* JADX INFO: renamed from: f */
    public final float[] f48503f;

    /* JADX INFO: renamed from: g */
    public final float[] f48504g;

    /* JADX INFO: renamed from: h */
    public final float[] f48505h;

    /* JADX INFO: renamed from: i */
    public float f48506i;

    /* JADX INFO: renamed from: j */
    public float f48507j;

    /* JADX INFO: renamed from: k */
    public float f48508k;

    /* JADX INFO: renamed from: l */
    public int f48509l;

    /* JADX INFO: renamed from: m */
    public int f48510m;

    /* JADX INFO: renamed from: n */
    public SurfaceTexture f48511n;

    /* JADX INFO: renamed from: o */
    public SurfaceTexture f48512o;

    /* JADX INFO: renamed from: p */
    public int f48513p;

    /* JADX INFO: renamed from: q */
    public int f48514q;

    /* JADX INFO: renamed from: r */
    public int f48515r;

    /* JADX INFO: renamed from: s */
    public final FloatBuffer f48516s;

    /* JADX INFO: renamed from: t */
    public final CountDownLatch f48517t;

    /* JADX INFO: renamed from: u */
    public final Object f48518u;

    /* JADX INFO: renamed from: v */
    public EGL10 f48519v;

    /* JADX INFO: renamed from: w */
    public EGLDisplay f48520w;

    /* JADX INFO: renamed from: x */
    public EGLContext f48521x;

    /* JADX INFO: renamed from: y */
    public EGLSurface f48522y;

    /* JADX INFO: renamed from: z */
    public volatile boolean f48523z;

    public gs0(Context context) {
        super("SphericalVideoProcessor");
        float[] fArr = f48496B;
        int length = fArr.length;
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(48).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.f48516s = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(fArr).position(0);
        this.f48499b = new float[9];
        this.f48500c = new float[9];
        this.f48501d = new float[9];
        this.f48502e = new float[9];
        this.f48503f = new float[9];
        this.f48504g = new float[9];
        this.f48505h = new float[9];
        this.f48506i = Float.NaN;
        fs0 fs0Var = new fs0(context);
        this.f48498a = fs0Var;
        fs0Var.m49436d(this);
        this.f48517t = new CountDownLatch(1);
        this.f48518u = new Object();
    }

    /* JADX INFO: renamed from: g */
    public static final void m49857g(String str) {
        int iGlGetError = GLES20.glGetError();
        if (iGlGetError != 0) {
            StringBuilder sb2 = new StringBuilder(str.length() + 10 + String.valueOf(iGlGetError).length());
            sb2.append(str);
            sb2.append(": glError ");
            sb2.append(iGlGetError);
            Log.e("SphericalVideoRenderer", sb2.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m49858h(float[] fArr, float[] fArr2, float[] fArr3) {
        float f10 = fArr2[0] * fArr3[0];
        float f11 = fArr2[1];
        float f12 = fArr3[3];
        float f13 = fArr2[2];
        float f14 = fArr3[6];
        fArr[0] = f10 + (f11 * f12) + (f13 * f14);
        float f15 = fArr2[0];
        float f16 = fArr3[1] * f15;
        float f17 = fArr3[4];
        float f18 = fArr3[7];
        fArr[1] = f16 + (f11 * f17) + (f13 * f18);
        float f19 = f15 * fArr3[2];
        float f20 = fArr2[1];
        float f21 = fArr3[5];
        float f22 = fArr3[8];
        fArr[2] = f19 + (f20 * f21) + (f13 * f22);
        float f23 = fArr2[3];
        float f24 = fArr3[0];
        float f25 = fArr2[4];
        float f26 = fArr2[5];
        fArr[3] = (f23 * f24) + (f12 * f25) + (f26 * f14);
        float f27 = fArr2[3];
        float f28 = fArr3[1];
        fArr[4] = (f27 * f28) + (f25 * f17) + (f26 * f18);
        float f29 = fArr3[2];
        fArr[5] = (f27 * f29) + (fArr2[4] * f21) + (f26 * f22);
        float f30 = fArr2[6] * f24;
        float f31 = fArr2[7];
        float f32 = fArr3[3] * f31;
        float f33 = fArr2[8];
        fArr[6] = f30 + f32 + (f14 * f33);
        float f34 = fArr2[6];
        fArr[7] = (f28 * f34) + (f31 * fArr3[4]) + (f18 * f33);
        fArr[8] = (f34 * f29) + (fArr2[7] * fArr3[5]) + (f33 * f22);
    }

    /* JADX INFO: renamed from: i */
    public static final void m49859i(float[] fArr, float f10) {
        fArr[0] = 1.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
        fArr[3] = 0.0f;
        double d10 = f10;
        fArr[4] = (float) Math.cos(d10);
        fArr[5] = (float) (-Math.sin(d10));
        fArr[6] = 0.0f;
        fArr[7] = (float) Math.sin(d10);
        fArr[8] = (float) Math.cos(d10);
    }

    /* JADX INFO: renamed from: j */
    public static final void m49860j(float[] fArr, float f10) {
        double d10 = f10;
        fArr[0] = (float) Math.cos(d10);
        fArr[1] = (float) (-Math.sin(d10));
        fArr[2] = 0.0f;
        fArr[3] = (float) Math.sin(d10);
        fArr[4] = (float) Math.cos(d10);
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
        fArr[8] = 1.0f;
    }

    /* JADX INFO: renamed from: l */
    public static final int m49861l(int i10, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i10);
        m49857g("createShader");
        if (iGlCreateShader != 0) {
            GLES20.glShaderSource(iGlCreateShader, str);
            m49857g("shaderSource");
            GLES20.glCompileShader(iGlCreateShader);
            m49857g("compileShader");
            int[] iArr = new int[1];
            GLES20.glGetShaderiv(iGlCreateShader, 35713, iArr, 0);
            m49857g("getShaderiv");
            if (iArr[0] == 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
                sb2.append("Could not compile shader ");
                sb2.append(i10);
                sb2.append(SystemInfoUtil.COLON);
                Log.e("SphericalVideoRenderer", sb2.toString());
                Log.e("SphericalVideoRenderer", GLES20.glGetShaderInfoLog(iGlCreateShader));
                GLES20.glDeleteShader(iGlCreateShader);
                m49857g("deleteShader");
                return 0;
            }
        }
        return iGlCreateShader;
    }

    /* JADX INFO: renamed from: a */
    public final void m49862a(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f48510m = i10;
        this.f48509l = i11;
        this.f48512o = surfaceTexture;
    }

    /* JADX INFO: renamed from: b */
    public final void m49863b(int i10, int i11) {
        Object obj = this.f48518u;
        synchronized (obj) {
            this.f48510m = i10;
            this.f48509l = i11;
            this.f48523z = true;
            obj.notifyAll();
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m49864c() {
        Object obj = this.f48518u;
        synchronized (obj) {
            this.f48497A = true;
            this.f48512o = null;
            obj.notifyAll();
        }
    }

    /* JADX INFO: renamed from: d */
    public final SurfaceTexture m49865d() {
        if (this.f48512o == null) {
            return null;
        }
        try {
            this.f48517t.await();
        } catch (InterruptedException unused) {
        }
        return this.f48511n;
    }

    /* JADX INFO: renamed from: e */
    public final void m49866e(float f10, float f11) {
        int i10 = this.f48510m;
        int i11 = this.f48509l;
        if (i10 <= i11) {
            i10 = i11;
        }
        float f12 = i10;
        this.f48507j -= (f10 * 1.7453293f) / f12;
        float f13 = this.f48508k - ((f11 * 1.7453293f) / f12);
        this.f48508k = f13;
        if (f13 < -1.5707964f) {
            this.f48508k = -1.5707964f;
            f13 = -1.5707964f;
        }
        if (f13 > 1.5707964f) {
            this.f48508k = 1.5707964f;
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m49867f() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = this.f48522y;
        boolean zEglDestroyContext = false;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            zEglDestroyContext = this.f48519v.eglDestroySurface(this.f48520w, this.f48522y) | this.f48519v.eglMakeCurrent(this.f48520w, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.f48522y = null;
        }
        EGLContext eGLContext = this.f48521x;
        if (eGLContext != null) {
            zEglDestroyContext |= this.f48519v.eglDestroyContext(this.f48520w, eGLContext);
            this.f48521x = null;
        }
        EGLDisplay eGLDisplay = this.f48520w;
        if (eGLDisplay == null) {
            return zEglDestroyContext;
        }
        boolean zEglTerminate = this.f48519v.eglTerminate(eGLDisplay) | zEglDestroyContext;
        this.f48520w = null;
        return zEglTerminate;
    }

    @Override // com.google.android.gms.internal.ads.es0
    /* JADX INFO: renamed from: k */
    public final void mo48832k() {
        Object obj = this.f48518u;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.f48515r++;
        Object obj = this.f48518u;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z10;
        int iGlCreateProgram;
        if (this.f48512o == null) {
            int i10 = C21183m1.f102850b;
            C0195o.m904c("SphericalVideoProcessor started with no output texture.");
            this.f48517t.countDown();
            return;
        }
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f48519v = egl10;
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.f48520w = eGLDisplayEglGetDisplay;
        if (eGLDisplayEglGetDisplay != EGL10.EGL_NO_DISPLAY && this.f48519v.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
            int[] iArr = new int[1];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            EGLConfig eGLConfig = (this.f48519v.eglChooseConfig(this.f48520w, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12325, 16, 12344}, eGLConfigArr, 1, iArr) && iArr[0] > 0) ? eGLConfigArr[0] : null;
            if (eGLConfig == null) {
                z10 = false;
            } else {
                EGL10 egl11 = this.f48519v;
                EGLDisplay eGLDisplay = this.f48520w;
                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                EGLContext eGLContextEglCreateContext = egl11.eglCreateContext(eGLDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
                this.f48521x = eGLContextEglCreateContext;
                if (eGLContextEglCreateContext == null || eGLContextEglCreateContext == eGLContext) {
                    z10 = false;
                } else {
                    EGLSurface eGLSurfaceEglCreateWindowSurface = this.f48519v.eglCreateWindowSurface(this.f48520w, eGLConfig, this.f48512o, null);
                    this.f48522y = eGLSurfaceEglCreateWindowSurface;
                    if (eGLSurfaceEglCreateWindowSurface == null || eGLSurfaceEglCreateWindowSurface == EGL10.EGL_NO_SURFACE || !this.f48519v.eglMakeCurrent(this.f48520w, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, this.f48521x)) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                }
            }
        } else {
            z10 = false;
        }
        s30 s30Var = b40.f43849d2;
        int iM49861l = m49861l(35633, !((String) C19327a0.m93451c().m58502d(s30Var)).equals(s30Var.m55432f()) ? (String) C19327a0.m93451c().m58502d(s30Var) : "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}");
        if (iM49861l == 0) {
            iGlCreateProgram = 0;
        } else {
            s30 s30Var2 = b40.f43867e2;
            int iM49861l2 = m49861l(35632, !((String) C19327a0.m93451c().m58502d(s30Var2)).equals(s30Var2.m55432f()) ? (String) C19327a0.m93451c().m58502d(s30Var2) : "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}");
            if (iM49861l2 == 0) {
                iGlCreateProgram = 0;
            } else {
                iGlCreateProgram = GLES20.glCreateProgram();
                m49857g("createProgram");
                if (iGlCreateProgram != 0) {
                    GLES20.glAttachShader(iGlCreateProgram, iM49861l);
                    m49857g("attachShader");
                    GLES20.glAttachShader(iGlCreateProgram, iM49861l2);
                    m49857g("attachShader");
                    GLES20.glLinkProgram(iGlCreateProgram);
                    m49857g("linkProgram");
                    int[] iArr2 = new int[1];
                    GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr2, 0);
                    m49857g("getProgramiv");
                    if (iArr2[0] != 1) {
                        Log.e("SphericalVideoRenderer", "Could not link program: ");
                        Log.e("SphericalVideoRenderer", GLES20.glGetProgramInfoLog(iGlCreateProgram));
                        GLES20.glDeleteProgram(iGlCreateProgram);
                        m49857g("deleteProgram");
                        iGlCreateProgram = 0;
                    } else {
                        GLES20.glValidateProgram(iGlCreateProgram);
                        m49857g("validateProgram");
                    }
                }
            }
        }
        this.f48513p = iGlCreateProgram;
        GLES20.glUseProgram(iGlCreateProgram);
        m49857g("useProgram");
        int iGlGetAttribLocation = GLES20.glGetAttribLocation(this.f48513p, "aPosition");
        GLES20.glVertexAttribPointer(iGlGetAttribLocation, 3, 5126, false, 12, (Buffer) this.f48516s);
        m49857g("vertexAttribPointer");
        GLES20.glEnableVertexAttribArray(iGlGetAttribLocation);
        m49857g("enableVertexAttribArray");
        int[] iArr3 = new int[1];
        GLES20.glGenTextures(1, iArr3, 0);
        m49857g("genTextures");
        int i11 = iArr3[0];
        GLES20.glBindTexture(36197, i11);
        m49857g("bindTextures");
        GLES20.glTexParameteri(36197, BmLocated.HALF_RIGHT_BOTTOM, 9729);
        m49857g("texParameteri");
        GLES20.glTexParameteri(36197, 10241, 9729);
        m49857g("texParameteri");
        GLES20.glTexParameteri(36197, 10242, 33071);
        m49857g("texParameteri");
        GLES20.glTexParameteri(36197, 10243, 33071);
        m49857g("texParameteri");
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.f48513p, "uVMat");
        this.f48514q = iGlGetUniformLocation;
        GLES20.glUniformMatrix3fv(iGlGetUniformLocation, 1, false, new float[]{1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f}, 0);
        int i12 = this.f48513p;
        if (!z10 || i12 == 0) {
            String strValueOf = String.valueOf(GLUtils.getEGLErrorString(this.f48519v.eglGetError()));
            int i13 = C21183m1.f102850b;
            String strConcat = "EGL initialization failed: ".concat(strValueOf);
            C0195o.m904c(strConcat);
            C19070s.m92446l().m57511l(new Throwable(strConcat), "SphericalVideoProcessor.run.1");
            m49867f();
            this.f48517t.countDown();
            return;
        }
        SurfaceTexture surfaceTexture = new SurfaceTexture(i11);
        this.f48511n = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(this);
        this.f48517t.countDown();
        fs0 fs0Var = this.f48498a;
        fs0Var.m49434b();
        try {
            try {
                try {
                    this.f48523z = true;
                    while (!this.f48497A) {
                        while (this.f48515r > 0) {
                            this.f48511n.updateTexImage();
                            this.f48515r--;
                        }
                        float[] fArr = this.f48499b;
                        if (fs0Var.m49437e(fArr)) {
                            if (Float.isNaN(this.f48506i)) {
                                float[] fArr2 = {LlmConfig.TEMPERATURE_MIN, 1.0f, LlmConfig.TEMPERATURE_MIN};
                                float f10 = fArr[0];
                                float f11 = fArr2[0];
                                float f12 = fArr[1];
                                float f13 = fArr2[1];
                                float[] fArr3 = {(f10 * f11) + (f12 * f13) + (fArr[2] * LlmConfig.TEMPERATURE_MIN), (fArr[3] * f11) + (fArr[4] * f13) + (fArr[5] * LlmConfig.TEMPERATURE_MIN), (fArr[6] * f11) + (fArr[7] * f13) + (fArr[8] * LlmConfig.TEMPERATURE_MIN)};
                                this.f48506i = -(((float) Math.atan2(fArr3[1], fArr3[0])) - 1.5707964f);
                            }
                            m49860j(this.f48504g, this.f48506i + this.f48507j);
                        } else {
                            m49859i(fArr, -1.5707964f);
                            m49860j(this.f48504g, this.f48507j);
                        }
                        float[] fArr4 = this.f48500c;
                        m49859i(fArr4, 1.5707964f);
                        float[] fArr5 = this.f48501d;
                        m49858h(fArr5, this.f48504g, fArr4);
                        float[] fArr6 = this.f48502e;
                        m49858h(fArr6, fArr, fArr5);
                        float[] fArr7 = this.f48503f;
                        m49859i(fArr7, this.f48508k);
                        float[] fArr8 = this.f48505h;
                        m49858h(fArr8, fArr7, fArr6);
                        GLES20.glUniformMatrix3fv(this.f48514q, 1, false, fArr8, 0);
                        GLES20.glDrawArrays(5, 0, 4);
                        m49857g("drawArrays");
                        GLES20.glFinish();
                        this.f48519v.eglSwapBuffers(this.f48520w, this.f48522y);
                        if (this.f48523z) {
                            GLES20.glViewport(0, 0, this.f48510m, this.f48509l);
                            m49857g("viewport");
                            int iGlGetUniformLocation2 = GLES20.glGetUniformLocation(this.f48513p, "uFOVx");
                            int iGlGetUniformLocation3 = GLES20.glGetUniformLocation(this.f48513p, "uFOVy");
                            int i14 = this.f48510m;
                            int i15 = this.f48509l;
                            if (i14 > i15) {
                                GLES20.glUniform1f(iGlGetUniformLocation2, 0.87266463f);
                                GLES20.glUniform1f(iGlGetUniformLocation3, (this.f48509l * 0.87266463f) / this.f48510m);
                            } else {
                                GLES20.glUniform1f(iGlGetUniformLocation2, (i14 * 0.87266463f) / i15);
                                GLES20.glUniform1f(iGlGetUniformLocation3, 0.87266463f);
                            }
                            this.f48523z = false;
                        }
                        try {
                            Object obj = this.f48518u;
                            synchronized (obj) {
                                try {
                                    if (!this.f48497A && !this.f48523z && this.f48515r == 0) {
                                        obj.wait();
                                    }
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (IllegalStateException unused2) {
                    int i16 = C21183m1.f102850b;
                    C0195o.m907f("SphericalVideoProcessor halted unexpectedly.");
                }
            } catch (Throwable th3) {
                int i17 = C21183m1.f102850b;
                C0195o.m905d("SphericalVideoProcessor died.", th3);
                C19070s.m92446l().m57511l(th3, "SphericalVideoProcessor.run.2");
            }
            this.f48498a.m49435c();
            this.f48511n.setOnFrameAvailableListener(null);
            this.f48511n = null;
            m49867f();
        } catch (Throwable th4) {
            this.f48498a.m49435c();
            this.f48511n.setOnFrameAvailableListener(null);
            this.f48511n = null;
            m49867f();
            throw th4;
        }
    }
}
